#!/usr/bin/env python3
"""PCD 分发服务：只负责把原始 .pcd 文件发给手机 App（仿 MindCloud Go：一切处理都在手机端）。

用法:
    python3 server/server.py [--port 8782] [--dir /path/to/pcd_dir] [--cache cache_dir]

接口:
    GET /                        服务开关页（只显示开关和两个地址）
    GET /viewer                  网页版查看器（电脑浏览器用；仍走服务端按需下发）
    GET /files                   文件列表 JSON
    GET /files/<name>/pcd        下载原始 .pcd（手机本地建树用，只发一次；支持 Range）
    GET /api/server-info         端口/地址/文件列表
    GET /api/shutdown            停止服务
    GET /api/config              {name, files}
    GET /progress                转换进度 JSON（网页版建树时）

手机端（默认模式）只调用 /files/<name>/pcd：下载原始点云后自己建八叉树、自己查询、自己读点。
/octree/* 仅保留给网页查看器（电脑浏览器不落盘 500MB）:
  读取已缓存到 --cache 目录的 index.bin/nodes.bin (由 octree_index 预先生成),
  服务端不再负责建树/压缩; 缓存不存在时 /octree/info 返回 404。"""
import argparse
import hashlib
import http.server
import json
import os
import socketserver
import struct
import sys
import threading
import time
import urllib.parse

ROOT = os.path.dirname(os.path.abspath(__file__))
_PCD2_ROOT = os.path.dirname(ROOT)
_PCD_ROOT = os.path.dirname(_PCD2_ROOT)
DEFAULT_DIR = os.path.join(_PCD_ROOT, "Map")            # 共用 Map/map.pcd
DEFAULT_CACHE = os.path.join(_PCD2_ROOT, "octree_cache_root")




class Registry:
    """扫描目录里的 *.pcd，提供文件列表与原始文件发送。"""

    def __init__(self, pcd_dir, cache_dir=None):
        self.pcd_dir = pcd_dir
        self.cache_dir = cache_dir or DEFAULT_CACHE
        os.makedirs(self.cache_dir, exist_ok=True)
        self.lock = threading.Lock()
        self.progress = {}  # name -> {stage, percent, msg}
        self.building = {}  # name -> threading.Event
        self._idx_cache = {}   # name -> (mtime, bytes)  index.bin 原始内容
        self._nodes_cache = {} # name -> (mtime, bytes)  nodes.bin 原始内容
        self._stamp = None
        # 节点点数据缓存: name -> { (nodeIdx, lod, count): bytes(每点16B fffBBBB) }
        self._pt_cache = {}
        # octree_info 解析结果缓存: name -> dict
        self._info_cache = {}
        # 叶子节点列表缓存: name -> [nodeIdx...]
        self._leaf_cache = {}
        # 启动时扫描一次目录并记录 (mtime,size), 之后请求不再触碰文件系统
        self._files = {}
        try:
            for fn in sorted(os.listdir(pcd_dir)):
                if fn.lower().endswith(".pcd"):
                    fp = os.path.join(pcd_dir, fn)
                    self._files[fn] = (os.path.getmtime(fp), os.path.getsize(fp))
        except Exception as e:
            print('扫描目录失败:', e)

    def files(self):
        return [{"name": fn, "size": self._files[fn][1]} for fn in sorted(self._files)]

    def find(self, name):
        name = name.replace("\\", "/")
        if "/" in name or ".." in name:
            raise FileNotFoundError(name)
        if name not in self._files:
            raise FileNotFoundError(name)
        return os.path.join(self.pcd_dir, name)

    def octree_dir(self, name):
        safe = hashlib.md5(name.encode()).hexdigest()[:8]
        return os.path.join(self.cache_dir, "oct_" + safe)

    def _cached_file(self, cache, name, path):
        hit = cache.get(name)
        if hit is not None:
            return hit[1]
        with open(path, "rb") as f:
            data = f.read()
        cache[name] = (0, data)
        return data

    def octree_info(self, name):
        hit = self._info_cache.get(name)
        if hit is not None:
            return hit
        out = self.octree_dir(name)
        idxp = os.path.join(out, "index.bin")
        if not os.path.isfile(idxp):
            raise FileNotFoundError("octree cache not found for %s" % name)
        data = self._cached_file(self._idx_cache, name, idxp)
        if data[:4] != b"OCT2":
            raise RuntimeError("bad octree index")
        ver, = struct.unpack_from("<I", data, 4)
        bb = struct.unpack_from("<6f", data, 8)
        lc, nc = struct.unpack_from("<II", data, 32)
        nodes = []
        off = 40
        for i in range(nc):
            b = struct.unpack_from("<6f", data, off)
            depth, = struct.unpack_from("<I", data, off + 24)
            ch = struct.unpack_from("<8I", data, off + 28)
            o, c, l = struct.unpack_from("<III", data, off + 60)
            nodes.append({"i": i, "bbox": list(b), "depth": depth, "children": list(ch),
                          "offset": o, "count": c, "lodCount": l})
            off += 72
        res = {"version": ver, "bounds": list(bb), "levelCount": lc, "nodes": nodes,
               "nodesBytes": len(self._cached_file(self._nodes_cache, name, os.path.join(out, "nodes.bin"))),
               "buildSeconds": None}
        self._info_cache[name] = res
        self._leaf_cache[name] = [nd["i"] for nd in nodes if all(c == 0xFFFFFFFF for c in nd["children"])]
        return res

    def pack_octree_parts(self, name):
        """服务器2: 把预生成好的八叉树 (index.bin + nodes.bin) 打包成一个可直接使用的包。
        返回 (header_bytes, nodes_path, nodes_size, total_size), 由 Handler 流式发送 (不整块进内存)。
        格式: b'OCP2' + u32 节点数 n + n * 72B 节点记录(与 index.bin 同布局)
              + u64 nodesBytes + u64 pointCount + nodes.bin 原始字节。
        只读缓存目录, 不建树; 缓存不存在抛 FileNotFoundError。"""
        out = self.octree_dir(name)
        idxp = os.path.join(out, "index.bin")
        nodesp = os.path.join(out, "nodes.bin")
        if not os.path.isfile(idxp) or not os.path.isfile(nodesp):
            raise FileNotFoundError("octree cache not found for %s" % name)
        idx = self._cached_file(self._idx_cache, name, idxp)
        if idx[:4] != b"OCT2":
            raise RuntimeError("bad octree index")
        nc, = struct.unpack_from("<I", idx, 36)
        rec_end = 40 + nc * 72
        if len(idx) < rec_end:
            raise RuntimeError("bad octree index (truncated)")
        nodes_size = os.path.getsize(nodesp)
        # 原始点数: 各叶子节点 count 之和 (与本地 buildOctreeFromPcd 的 pointCount 同义)
        point_count = 0
        for i in range(nc):
            rec = 40 + i * 72
            ch_pos = rec + 28
            is_leaf = all(struct.unpack_from("<I", idx, ch_pos + k * 4)[0] == 0xFFFFFFFF for k in range(8))
            if is_leaf:
                point_count += struct.unpack_from("<I", idx, rec + 64)[0]
        head = bytearray()
        head += b"OCP2"
        head += struct.pack("<I", nc)
        head += idx[40:rec_end]
        head += struct.pack("<QQ", nodes_size, point_count)
        return bytes(head), nodesp, nodes_size, len(head) + nodes_size

    @staticmethod
    def _frustum_planes(cam):
        """相机参数 (位置, 朝向, fov, 宽高比) -> 6 个平面 (a,b,c,d): n·p + d >= 0 为内侧。
        cam 由前端给出: {pos:[x,y,z], dir:[x,y,z], up:[x,y,z], fov, aspect}"""
        import math
        px, py, pz = cam["pos"]
        dx, dy, dz = cam["dir"]
        ux, uy, uz = cam["up"]
        # 归一化
        def norm(v):
            l = math.sqrt(sum(x*x for x in v)) or 1
            return [x/l for x in v]
        F = norm([dx, dy, dz]); U = norm([ux, uy, uz])
        # R = F x U
        R = [F[1]*U[2]-F[2]*U[1], F[2]*U[0]-F[0]*U[2], F[0]*U[1]-F[1]*U[0]]
        R = norm(R)
        # 重新 U = R x F (保证正交)
        U = [R[1]*F[2]-R[2]*F[1], R[2]*F[0]-R[0]*F[2], R[0]*F[1]-R[1]*F[0]]
        tanH = math.tan(math.radians(cam.get("fov", 55.0)) * 0.5)
        aspect = cam.get("aspect", 1.0)
        tanW = tanH * aspect
        # 六个平面: 内法线朝内: n·(p-pos) <= 0 等价于 (-n)·(p-pos) >= 0? 我们用 n·p + d >= 0 内侧
        # 近平面: F·(p-pos) >= 0 -> n=F, d=-F·pos
        # 远平面: F·(p-pos) <= far -> n=-F, d=far+F·pos
        near = cam.get("near", 0.5)
        far = cam.get("far", 3000.0)
        planes = []
        # 近平面: F·p - (F·pos + near) >= 0
        planes.append((F[0], F[1], F[2], -(F[0]*px + F[1]*py + F[2]*pz + near)))
        planes.append((-F[0], -F[1], -F[2], (F[0]*px + F[1]*py + F[2]*pz) + far))  # far - F·(p-pos) >= 0
        # 右平面: (F*tanW - R)·(p-pos) >= 0  (在 F 方向投影到右边界内侧)
        rn = [F[0]*tanW - R[0], F[1]*tanW - R[1], F[2]*tanW - R[2]]
        planes.append((rn[0], rn[1], rn[2], -(rn[0]*px + rn[1]*py + rn[2]*pz)))
        # 左平面: (F*tanW + R)·(p-pos) >= 0
        ln = [F[0]*tanW + R[0], F[1]*tanW + R[1], F[2]*tanW + R[2]]
        planes.append((ln[0], ln[1], ln[2], -(ln[0]*px + ln[1]*py + ln[2]*pz)))
        # 上平面: (F*tanH - U)·(p-pos) >= 0
        tn = [F[0]*tanH - U[0], F[1]*tanH - U[1], F[2]*tanH - U[2]]
        planes.append((tn[0], tn[1], tn[2], -(tn[0]*px + tn[1]*py + tn[2]*pz)))
        # 下平面: (F*tanH + U)·(p-pos) >= 0
        bn = [F[0]*tanH + U[0], F[1]*tanH + U[1], F[2]*tanH + U[2]]
        planes.append((bn[0], bn[1], bn[2], -(bn[0]*px + bn[1]*py + bn[2]*pz)))
        return planes

    @staticmethod
    def _box_in_frustum(bbox, planes):
        """AABB 六角测试: 全部 8 角都在某平面外侧 -> 不可见; 否则可见。"""
        mnx, mny, mnz, mxx, mxy, mxz = bbox
        for (a, b, c, d) in planes:
            # 求最小/最大的 n·p (用符号选 min/max 角)
            pmin = max(0, a) * mnx if False else None
            # min corner: 对每个轴, 系数正取 min, 负取 max
            x0 = mnx if a >= 0 else mxx
            y0 = mny if b >= 0 else mxy
            z0 = mnz if c >= 0 else mxz
            x1 = mxx if a >= 0 else mnx
            y1 = mxy if b >= 0 else mny
            z1 = mxz if c >= 0 else mnz
            v_max = a * x1 + b * y1 + c * z1 + d
            if v_max < 0:
                return False  # 全部角都在外侧
        return True

    def query_nodes(self, name, cam, budget=2000000, progress_only=False):
        """progress_only=True 时只做视锥/SSE/密度计算, 不读节点点数据 (返回每节点 want 供渐进加载核对)。"""
        """视锥查询 + SSE 选层 + 预算截断 (仿 MindCloud Go 策略)。
        返回可见节点列表: 每节点 {i, lod, count, want}, 客户端按此增量加载。"""
        import math as _m
        info = self.octree_info(name)
        nodes = info["nodes"]
        leaf_ids = self._leaf_cache.get(name)
        if leaf_ids is None:
            leaf_ids = [nd["i"] for nd in nodes if all(c == 0xFFFFFFFF for c in nd["children"])]
            self._leaf_cache[name] = leaf_ids
        planes = self._frustum_planes(cam)
        camPos = cam["pos"]
        # 未显式传 budget 时用默认值 (调用方传 cam.get('budget'))
        pp = None  # 相机基向量: 前向 / 右 / 上
        F = cam["dir"]; U = cam["up"]
        R = [F[1]*U[2]-F[2]*U[1], F[2]*U[0]-F[0]*U[2], F[0]*U[1]-F[1]*U[0]]
        # 屏幕像素/世界比例 (基于相机距离: 以注视点平面为基准)
        W = float(cam.get("vpW") or 1600.0)
        H = float(cam.get("vpH") or 857.0)
        kpx = max(0.2, min(1.15, (W * H) / (1600.0 * 857.0)))   # 上限限制: 手机高像素不放大过密
        Wm = min(W, 4000.0); Hm = min(H, 4000.0)
        fpx = 0.5 * Hm / _m.tan(_m.radians(cam.get("fov", 55.0)) * 0.5)
        cpx, cpy, cpz = camPos
        dx, dy, dz = F
        upx, upy, upz = U
        rx, ry, rz = R
        # SSE 阈值 (屏幕空间误差, 像素): 越大越粗. 默认 2.0 px 误差
        sse = float(cam.get("sse", 2.0))
        sse = max(0.25, min(16.0, sse))
        # 每节点可见性 + 屏幕包围盒 + SSE 选层
        sxh = Wm * 0.5; syh = Hm * 0.5
        vis = []
        for ni in leaf_ids:
            nd = nodes[ni]
            bb = nd["bbox"]
            # 视锥 AABB 6 平面测试 (快速路径)
            ok = True
            for (a, b, c, d) in planes:
                x0 = bb[0] if a >= 0 else bb[3]
                y0 = bb[1] if b >= 0 else bb[4]
                z0 = bb[2] if c >= 0 else bb[5]
                if a * x0 + b * y0 + c * z0 + d < 0:
                    ok = False
                    break
            if not ok:
                continue
            # 8 角投影 -> 屏幕包围盒 (同时得最近/最远深度)
            minx = miny = 1e30; maxx = maxy = -1e30
            zmin = 1e30; zmax = -1e30
            for c_i in range(8):
                x = bb[0] if c_i & 1 else bb[3]
                y = bb[1] if c_i & 2 else bb[4]
                z = bb[2] if c_i & 4 else bb[5]
                ax, ay, az = x - cpx, y - cpy, z - cpz
                zc = ax * dx + ay * dy + az * dz
                if zc < 0.05:
                    continue
                inv = fpx / zc
                sx = sxh + (ax * rx + ay * ry + az * rz) * inv
                sy = syh - (ax * upx + ay * upy + az * upz) * inv
                if sx < minx: minx = sx
                if sx > maxx: maxx = sx
                if sy < miny: miny = sy
                if sy > maxy: maxy = sy
                if zc < zmin: zmin = zc
                if zc > zmax: zmax = zc
            if maxx < 0 or maxy < 0 or minx > Wm or miny > Hm:
                continue
            # 屏幕像素面积 (裁剪到视口)
            cw = min(Wm, maxx) - max(0.0, minx)
            ch = min(Hm, maxy) - max(0.0, miny)
            if cw <= 0 or ch <= 0:
                continue
            area = max(1.0, cw * ch)
            # SSE 选层 (屏幕空间误差):
            #   节点世界半径 r = max(bbox尺寸)/2, 投影半径 Rpx = r * fpx / zmin
            #   节点 LOD l 的几何误差 ~ Rpx / 2^l (每个子节点尺寸减半)
            #   取满足 Rpx/2^l <= sse 的最细 l; 若不满足则用最粗级
            bbx = max(bb[3] - bb[0], bb[4] - bb[1], bb[5] - bb[2])
            projected = bbx * 0.5 * fpx / max(0.05, zmin)
            lc = max(1, min(nd["lodCount"], 6))
            # SSE 选层 (正确方向): 屏幕误差 ≈ 节点屏幕尺寸 P / sqrt(点数量).
            # LOD l 的点数量 = count >> l; 要求误差 <= sse → count>>l >= (P/sse)^2
            # 取满足该条件的最粗 l (l 越大点越少); 若 count 本身不够 → l=0 (用全部点)
            density = float(os.environ.get('PCD2_DENSITY', '0.075')) * (2.0 / sse) ** 2
            l_sse = 0
            if nd["count"] > 1:
                need = max(1.0, (projected * 2.0 / sse) ** 2)   # P = 2*projected
                k = 0
                while k < lc - 1 and (nd["count"] >> (k + 1)) >= need:
                    k += 1
                l_sse = k
            # 密度上限: 保证点数/面积 <= density (不糊成白块), 与 SSE 结果取更粗者
            l_den = lc - 1
            for k2 in range(lc):
                pts = max(1, nd["count"] >> k2)
                if pts / area <= density:
                    l_den = k2
                    break
            l = max(l_sse, l_den)
            # 目标点数: 屏幕像素面积 * 密度 (sse 越大越稀), kpx 归一
            want = int(round(area * density))
            want = max(1, int(round(want * kpx)))
            want = max(1, min(want, 4000000))
            vis.append((nd, area, l, want))
        # 预算截断: 超预算时把点数/面积比最高的节点逐级加粗 (降级 LOD), 尽量不丢节点
        def final_count(nd, l, want):
            base = max(1, nd["count"] >> l)
            return max(1, min(base, want))
        total = sum(final_count(nd, l, w) for nd, a, l, w in vis)
        while total > budget:
            best_i = -1; best_v = 0.0
            for i2, (nd, a, l, w) in enumerate(vis):
                lc = max(1, min(nd["lodCount"], 6))
                if l >= lc - 1:
                    continue
                v = final_count(nd, l, w) / a
                if v > best_v:
                    best_v = v; best_i = i2
            if best_i < 0:
                break
            nd, a, l, w = vis[best_i]
            lc = max(1, min(nd["lodCount"], 6))
            nl = min(l + 1, lc - 1)
            if nl == l:
                continue
            total += final_count(nd, nl, w) - final_count(nd, l, w)
            vis[best_i] = (nd, a, nl, w)
        if progress_only:
            return {"nodes": [{"i": nd["i"], "lod": l, "want": w} for nd, a, l, w in vis],
                    "used": total, "visible": len(vis), "sse": sse}
        out = []
        used = 0
        for nd, a, l, w in vis:
            c = final_count(nd, l, w)
            if used + c > budget and out:
                continue
            out.append({"i": nd["i"], "lod": l, "count": c, "want": w})
            used += c
        return {"lod": -1, "nodes": out, "budget": budget, "used": used,
                "visible": len(vis), "totalNodes": len(nodes), "sse": sse}

    def read_node_points_bytes(self, name, nodeIdx, lod, maxCount=0):
        """读取节点某个 LOD 层的点 (二进制 fffBBBB 16B/点), 带缓存。
        返回 bytes; maxCount>0 时等距抽稀到最多 maxCount 点。结果缓存 key=(i,lod,count)。"""
        info = self.octree_info(name)
        nd = info["nodes"][nodeIdx]
        k = min(lod, nd["lodCount"] - 1)
        cnt = nd["count"] >> k
        if cnt < 1: cnt = 1
        start_pt = 0
        for l in range(k):
            start_pt += max(1, nd["count"] >> l)
        cache = self._pt_cache.setdefault(name, {})
        key = (nodeIdx, k, maxCount)
        hit = cache.get(key)
        if hit is not None:
            return hit
        blob = self._cached_file(self._nodes_cache, name, os.path.join(self.octree_dir(name), "nodes.bin"))
        base_off = nd["offset"] + start_pt * 8
        n = cnt
        step = 1
        if maxCount > 0 and n > maxCount:
            step = (n + maxCount - 1) // maxCount
        out_n = (n + step - 1) // step
        bb = nd["bbox"]
        x0, y0, z0 = bb[0], bb[1], bb[2]
        sx = (bb[3] - bb[0]) or 1e-4
        sy = (bb[4] - bb[1]) or 1e-4
        sz = (bb[5] - bb[2]) or 1e-4
        out = bytearray(out_n * 16)
        pack = struct.pack_into
        unpack = struct.unpack_from
        o = 0
        for i in range(0, n, step):
            e, = unpack("<Q", blob, base_off + i * 8)
            dx = (e >> 48) & 0xFFFF; dy = (e >> 32) & 0xFFFF; dz = (e >> 16) & 0xFFFF
            rgb = e & 0xFFFF
            x = x0 + dx / 65535.0 * sx
            y = y0 + dy / 65535.0 * sy
            z = z0 + dz / 65535.0 * sz
            r = ((rgb >> 11) & 31) * 255 // 31
            g = ((rgb >> 5) & 63) * 255 // 63
            b2 = (rgb & 31) * 255 // 31
            pack("<fffBBBB", out, o, x, y, z, r, g, b2, 255)
            o += 16
        res = bytes(out)
        cache[key] = res
        return res

    def build_nodes_body(self, name, ids, lod, wants=None):
        """把一批同 lod 节点的点拼成响应体:
        u32 n; [u32 idx, u32 count]*n; 每点 16B (fffBBBB)。"""
        pops = []
        lens = []
        for j, i in enumerate(ids):
            mc = wants[j] if wants and j < len(wants) else 0
            bts = self.read_node_points_bytes(name, i, lod, mc)
            pops.append(bts)
            lens.append((i, len(bts) // 16))
        out = bytearray()
        out += struct.pack('<I', len(pops))
        for idx, c in lens:
            out += struct.pack('<II', idx, c)
        for bts in pops:
            out += bts
        return bytes(out)

    def build_nodes_body_batch(self, name, wanted):
        """一次请求多个 (id, lod, want) 节点; 响应格式同 /nodes 但按组连续:
        u32 n; [u32 idx, u32 lod, u32 count]*n; 然后每节点 count*16B。"""
        pops = []
        metas = []
        for req in wanted:
            idx = int(req.get("i"))
            lod = int(req.get("lod", 0))
            mc = int(req.get("want", 0))
            bts = self.read_node_points_bytes(name, idx, lod, mc)
            pops.append(bts)
            metas.append((idx, lod, len(bts) // 16))
        out = bytearray()
        out += struct.pack('<I', len(pops))
        for idx, lod, c in metas:
            out += struct.pack('<III', idx, lod, c)
        for bts in pops:
            out += bts
        return bytes(out)

    def read_node_points(self, name, nodeIdx, lod, maxCount=0):
        """读取一个节点的某个 LOD 层返回点列表 [(x,y,z,r,g,b)...] (m) (老接口, 调试用)。"""
        raw = self.read_node_points_bytes(name, nodeIdx, lod, maxCount)
        n = len(raw) // 16
        res = []
        for i in range(n):
            x, y, z, r, g, b = struct.unpack_from("<fffBBB", raw, i * 16)
            res.append((x, y, z, r, g, b))
        return res


def lan_ip():
    """获取本机局域网 IP（手机连同一个 Wi-Fi 用的地址）"""
    import socket
    try:
        s = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
        s.connect(('8.8.8.8', 80))
        ip = s.getsockname()[0]
        s.close()
        return ip
    except Exception:
        try:
            for line in os.popen("ifconfig").read().splitlines():
                if 'inet ' in line and '127.0.0.1' not in line:
                    return line.split()[1]
        except Exception:
            pass
        return '127.0.0.1'


# ---------------- HTTP ----------------

class Handler(http.server.BaseHTTPRequestHandler):
    server_version = "PcdServer/1.0"
    # 大文件传输优化: 关 Nagle + 放大 socket 发送缓冲, 减少小包与等待
    disable_nagle_algorithm = True

    def setup(self):
        super().setup()
        try:
            import socket
            self.connection.setsockopt(socket.IPPROTO_TCP, socket.TCP_NODELAY, 1)
            self.connection.setsockopt(socket.SOL_SOCKET, socket.SO_SNDBUF, 4 * 1024 * 1024)
        except Exception:
            pass
    registry: Registry = None
    indexer_html = None
    # 启动时读入内存, 避免请求时反复打开文件 (某些沙箱环境会拦截后续 open)
    control_bytes = None
    viewer_bytes = None
    octree_build_bytes = None

    def log_message(self, fmt, *args):
        sys.stderr.write("[%s] %s\n" % (time.strftime('%H:%M:%S'), fmt % args))

    def send_json(self, obj, code=200):
        body = json.dumps(obj, ensure_ascii=False).encode()
        try:
            self.send_response(code)
            self.send_header('Content-Type', 'application/json; charset=utf-8')
            self.send_header('Content-Length', str(len(body)))
            self.send_header('Access-Control-Allow-Origin', '*')
            self.end_headers()
            self.wfile.write(body)
        except (BrokenPipeError, ConnectionResetError):
            pass

    def send_bytes(self, body, ctype='application/octet-stream', extra=None):
        try:
            self.send_response(200)
            self.send_header('Content-Type', ctype)
            self.send_header('Content-Length', str(len(body)))
            self.send_header('Access-Control-Allow-Origin', '*')
            self.send_header('Cache-Control', 'no-store')
            for k, v in (extra or {}).items():
                self.send_header(k, v)
            self.end_headers()
            self.wfile.write(body)
        except (BrokenPipeError, ConnectionResetError, TimeoutError):
            pass

    def do_OPTIONS(self):
        self.send_response(204)
        self.send_header('Access-Control-Allow-Origin', '*')
        self.send_header('Access-Control-Allow-Methods', 'GET, OPTIONS')
        self.send_header('Access-Control-Allow-Headers', '*')
        self.end_headers()

    def do_POST(self):
        parsed = urllib.parse.urlsplit(self.path)
        path = urllib.parse.unquote(parsed.path)
        try:
            if path.startswith('/octree/') and path.endswith('/progress'):
                name = path[len('/octree/'):-len('/progress')]
                n = int(self.headers.get('Content-Length') or 0)
                body = self.rfile.read(n) if n > 0 else b'{}'
                cam = json.loads(body.decode('utf-8') or '{}')
                q = self.registry.query_nodes(name, cam, int(cam.get('budget') or 2000000), progress_only=True)
                self.send_json(q)
                return
            if path.startswith('/octree/') and path.endswith('/nodes_batch'):
                name = path[len('/octree/'):-len('/nodes_batch')]
                n = int(self.headers.get('Content-Length') or 0)
                body = self.rfile.read(n) if n > 0 else b'{}'
                req = json.loads(body.decode('utf-8') or '{}')
                # req: {nodes:[{i,lod,want}...]}  一次返回所有节点的点, 减少往返
                wanted = req.get('nodes') or []
                self.send_bytes(self.registry.build_nodes_body_batch(name, wanted), 'application/octet-stream')
                return
            if path.startswith('/octree/') and path.endswith('/query'):
                name = path[len('/octree/'):-len('/query')]
                n = int(self.headers.get('Content-Length') or 0)
                body = self.rfile.read(n) if n > 0 else b'{}'
                cam = json.loads(body.decode('utf-8') or '{}')
                self.send_json(self.registry.query_nodes(name, cam, int(cam.get('budget', 2000000))))
                return
            self.send_json({'error': 'not found'}, 404)
        except Exception as e:
            self.send_json({'error': str(e)[:400]}, 500)

    def do_GET(self):
        parsed = urllib.parse.urlsplit(self.path)
        path = urllib.parse.unquote(parsed.path)
        qs = urllib.parse.parse_qs(parsed.query)
        try:
            if path == '/' or path == '/index.html' or path == '/control':
                html = Handler.control_bytes
                if html is None:
                    html = open(os.path.join(ROOT, 'control.html'), 'rb').read()
                    Handler.control_bytes = html
                self.send_bytes(html, 'text/html; charset=utf-8')
                return
            if path == '/octree_build.js':
                # 网页本地建树脚本 (浏览器端解析 pcd + 建八叉树)
                try:
                    body = Handler.octree_build_bytes
                    if body is None:
                        body = open(os.path.join(ROOT, 'octree_build.js'), 'rb').read()
                        Handler.octree_build_bytes = body
                except Exception:
                    body = b''
                self.send_bytes(body, 'application/javascript; charset=utf-8')
                return
            if path == '/viewer':
                html = Handler.viewer_bytes
                if html is None:
                    html = open(os.path.join(ROOT, 'viewer.html'), 'rb').read()
                    Handler.viewer_bytes = html
                self.send_bytes(html, 'text/html; charset=utf-8')
                return
            if path == '/api/server-info':
                self.send_json({
                    'port': self.server.server_port,
                    'localUrl': 'http://127.0.0.1:%d/viewer' % self.server.server_port,
                    'lanIp': lan_ip(),
                    'lanUrl': 'http://%s:%d/viewer' % (lan_ip(), self.server.server_port),
                    'appAddr': '%s:%d' % (lan_ip(), self.server.server_port),
                    'files': self.registry.files(),
                })
                return
            if path == '/api/shutdown':
                self.send_json({'ok': True, 'msg': '服务即将停止'})
                threading.Thread(target=self.server.shutdown, daemon=True).start()
                return
            if path == '/desktop':  # 桌面版入口: 若未指定文件, 自动打开 map.pcd
                html = open(os.path.join(ROOT, 'viewer.html'), 'rb').read().replace(b"<head>", b"<head><script>window.__AUTO_FILE__='map.pcd';</script>", 1)
                self.send_bytes(html, 'text/html; charset=utf-8')
                return
            if path.startswith('/octree/'):
                rest = path[len('/octree/'):]
                if '/' not in rest:
                    self.send_json({'error': 'bad path'}, 400); return
                name, action = rest.split('/', 1)
                if action == 'info':
                    self.send_json(self.registry.octree_info(name))
                    return
                if action == 'pack':
                    # 服务器2: 直接流式发预打包好的八叉树 (header + nodes.bin), 客户端直接用
                    head, nodesp, nodes_size, total = self.registry.pack_octree_parts(name)
                    self.send_response(200)
                    self.send_header('Content-Type', 'application/octet-stream')
                    self.send_header('Content-Length', str(total))
                    self.send_header('Access-Control-Allow-Origin', '*')
                    self.send_header('Cache-Control', 'no-store')
                    self.end_headers()
                    try:
                        self.wfile.write(head)
                        with open(nodesp, 'rb') as f:
                            left = nodes_size
                            while left > 0:
                                chunk = f.read(min(1024 * 1024, left))
                                if not chunk:
                                    break
                                self.wfile.write(chunk)
                                left -= len(chunk)
                    except (BrokenPipeError, ConnectionResetError, TimeoutError):
                        pass
                    return
                if action == 'nodes':
                    ids = [int(x) for x in qs.get('ids', [''])[0].split(',') if x.strip()]
                    lod = int(qs.get('lod', ['0'])[0])
                    # wants: 与 ids 对齐的每节点理想点数, 0/缺省=不限制 (兼容旧客户端)
                    wants = [int(x) for x in qs.get('wants', [''])[0].split(',') if x.strip()]
                    self.send_bytes(self.registry.build_nodes_body(name, ids, lod, wants), 'application/octet-stream')
                    return
            if path == '/api/config':
                self.send_json({'name': 'PcdServer', 'files': [f['name'] for f in self.registry.files()]})
                return
            if path == '/files':
                self.send_json(self.registry.files())
                return
            if path == '/progress':
                self.send_json(self.registry.progress)
                return
            if path.startswith('/files/'):
                rest = path[len('/files/'):]
                if '/' not in rest:
                    self.send_json({'error': 'bad path'}, 400); return
                name, action = rest.split('/', 1)
                if action == 'pcd':
                    # 手机本地建树模式 (仿 MindCloud Go): 只发原始点云 pcd (264MB, 支持 Range), 八叉树在手机本地构建
                    p = self.registry.find(name)
                    size = os.path.getsize(p)
                    start, end = 0, size - 1
                    rng = self.headers.get('Range')
                    if rng and rng.startswith('bytes='):
                        try:
                            a, b = rng[6:].split('-', 1)
                            start = int(a) if a else 0
                            end = int(b) if b else size - 1
                            if end >= size: end = size - 1
                        except Exception:
                            start, end = 0, size - 1
                    length = end - start + 1
                    self.send_response(206 if start > 0 else 200)
                    self.send_header('Content-Type', 'application/octet-stream')
                    self.send_header('Content-Length', str(length))
                    self.send_header('Accept-Ranges', 'bytes')
                    self.send_header('Access-Control-Allow-Origin', '*')
                    if start > 0 or end < size - 1:
                        self.send_header('Content-Range', 'bytes %d-%d/%d' % (start, end, size))
                    self.end_headers()
                    try:
                        with open(p, 'rb') as f:
                            f.seek(start)
                            left = length
                            while left > 0:
                                chunk = f.read(min(1024 * 1024, left))
                                if not chunk:
                                    break
                                self.wfile.write(chunk)
                                left -= len(chunk)
                    except (BrokenPipeError, ConnectionResetError, TimeoutError):
                        pass
                    return
            self.send_json({'error': 'not found', 'path': path}, 404)
        except FileNotFoundError:
            self.send_json({'error': 'file not found'}, 404)
        except Exception as e:
            self.send_json({'error': str(e)[:400]}, 500)


class ThreadingHTTPServer(socketserver.ThreadingMixIn, http.server.HTTPServer):
    daemon_threads = True
    allow_reuse_address = True


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--port', type=int, default=8782)
    ap.add_argument('--dir', default=DEFAULT_DIR, help='PCD 文件目录')
    ap.add_argument('--cache', default=DEFAULT_CACHE, help='索引缓存目录')
    args = ap.parse_args()
    reg = Registry(args.dir, args.cache)
    Handler.registry = reg
    try:
        Handler.control_bytes = open(os.path.join(ROOT, 'control.html'), 'rb').read()
        Handler.viewer_bytes = open(os.path.join(ROOT, 'viewer.html'), 'rb').read()
    except Exception as e:
        print('预读 HTML 失败:', e)
    try:
        Handler.octree_build_bytes = open(os.path.join(ROOT, 'octree_build.js'), 'rb').read()
    except Exception as e:
        print('预读 octree_build.js 失败:', e)
    srv = ThreadingHTTPServer(('0.0.0.0', args.port), Handler)
    print(f'PCD 服务已启动: http://0.0.0.0:{args.port}/  (目录: {args.dir})')
    try:
        srv.serve_forever()
    except KeyboardInterrupt:
        pass


if __name__ == '__main__':
    main()
