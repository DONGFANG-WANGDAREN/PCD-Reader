#!/usr/bin/env python3
"""PCD 分发服务：把大 .pcd 点云转成多级 LOD 索引(.pcdi)并分发给手机 App。

用法:
    python3 server/server.py [--port 8765] [--dir /path/to/pcd_dir] [--cache cache_dir] [--indexer ./pcd_index]

接口:
    GET /                        网页版查看器（任何浏览器都能用，手机上也可直接打开）
    GET /files                   文件列表 JSON
    GET /files/<name>/meta       元数据 JSON
    GET /files/<name>/pcd        下载原始 .pcd (全量接收, 客户端本地体素化; 支持 Range)
    GET /files/<name>/pcdi       下载多级 LOD 索引（约 4MB, 兼容旧客户端）
    GET /files/<name>/points?lod=0&x0=..&x1=..&y0=..&y1=..  异步拉取局部点云（精细模式）
    GET /progress                当前索引转化进度 JSON
    GET /api/config              {wsPort,...}
    WS  /ws                      {type:"progress", name, stage, percent}
"""
import argparse
import hashlib
import http.server
import json
import os
import socketserver
import struct
import subprocess
import sys
import threading
import time
import urllib.parse

ROOT = os.path.dirname(os.path.abspath(__file__))
_PCD1_ROOT = os.path.dirname(ROOT)
DEFAULT_DIR = os.path.join(os.path.dirname(_PCD1_ROOT), "Map")   # map.pcd 在 Map/
DEFAULT_CACHE = os.path.join(_PCD1_ROOT, "cache")

INDEXER = os.path.join(ROOT, "pcd_index")


class Registry:
    """扫描目录里的 *.pcd，懒加载/转索引，并保留进度。"""

    def __init__(self, pcd_dir, cache_dir, indexer):
        self.pcd_dir = pcd_dir
        self.cache_dir = cache_dir
        self.indexer = indexer
        os.makedirs(cache_dir, exist_ok=True)
        self.lock = threading.Lock()
        self.progress = {}  # name -> {stage, percent, msg}
        self.building = {}  # name -> threading.Event
        self._pcdi_cache = {}   # name -> bytes
        self._meta_cache = {}   # name -> (mtime, size, meta dict)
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

    def cache_path(self, name):
        safe = hashlib.md5(name.encode()).hexdigest()[:8]
        return os.path.join(self.cache_dir, f"{safe}_{name}.pcdi")

    def meta_path(self, name):
        return self.cache_path(name) + ".json"

    def pcdi_bytes(self, name, idx):
        hit = self._pcdi_cache.get(name)
        if hit is not None:
            return hit
        with open(idx, 'rb') as f:
            data = f.read()
        self._pcdi_cache[name] = data
        return data

    def ensure_index(self, name):
        p = self.find(name)
        idx = self.cache_path(name)
        mta = self.meta_path(name)
        mtime = int(self._files[name][0])
        size = self._files[name][1]
        hit = self._meta_cache.get(name)
        if hit and hit[0] == mtime and hit[1] == size and name in self._pcdi_cache:
            return idx, hit[2]
        if name in self._pcdi_cache and hit:
            return idx, hit[2]
        if os.path.isfile(idx) and os.path.isfile(mta):
            try:
                m = json.load(open(mta))
                if m.get("sourceMtime") == mtime and m.get("sourceSize") == size:
                    self._meta_cache[name] = (mtime, size, m)
                    self.pcdi_bytes(name, idx)
                    return idx, m
            except Exception:
                pass
        with self.lock:
            if name in self.building:
                ev = self.building[name]
                need_wait = True
            else:
                ev = threading.Event()
                self.building[name] = ev
                need_wait = False
        if need_wait:
            ev.wait()
            return idx, json.load(open(mta))
        try:
            self.progress[name] = {"stage": "indexing", "percent": 0, "msg": "构建多级 LOD 索引…"}
            t0 = time.time()
            cmd = [self.indexer, p, idx]
            proc = subprocess.run(cmd, stdout=subprocess.PIPE, stderr=subprocess.PIPE, text=True)
            if proc.returncode != 0:
                raise RuntimeError(proc.stderr[-2000:])
            # 解析 .pcdi 头部
            hdr = parse_pcdi_header(idx)
            m = {
                "name": name,
                "pointCount": hdr["totalPoints"],
                "sourceBytes": size,
                "sourceMtime": mtime,
                "pcdiBytes": os.path.getsize(idx),
                "md5": md5_file(idx),
                "bounds": hdr["bounds"],
                "lodCellMm": hdr["lodCellMm"],
                "lodNodes": hdr["lodNodes"],
                "lodGrid": hdr["lodGrid"],
                "buildSeconds": round(time.time() - t0, 2),
            }
            json.dump(m, open(mta, "w"), ensure_ascii=False, indent=1)
            self._meta_cache[name] = (mtime, size, m)
            self.progress[name] = {"stage": "ready", "percent": 100, "msg": "已就绪"}
            return idx, m
        except Exception as e:
            self.progress[name] = {"stage": "error", "percent": 100, "msg": str(e)[:300]}
            raise
        finally:
            ev.set()
            with self.lock:
                self.building.pop(name, None)

    def read_slice(self, name, lod, x0, x1, y0, y1, z0=None, z1=None, limit=60000):
        """在指定 LOD 网格上按体素范围扫描，返回密集点 (x,y,z,r,g,b)。"""
        p = self.find(name)
        idx = self.cache_path(name)
        if not os.path.isfile(idx):
            self.ensure_index(name)
        data = self.pcdi_bytes(name, idx)
        hdr = parse_pcdi_header_bytes(data)
        levels = hdr["levels"]
        if lod < 0 or lod >= len(levels):
            lod = 0
        lv = levels[lod]
        off = lv["gridOffset"]
        nx, ny, nz = lv["nx"], lv["ny"], lv["nz"]
        cell = lv["cellMm"] / 1000.0
        minx, miny, minz = hdr["bounds"][0], hdr["bounds"][1], hdr["bounds"][2]
        # 把世界坐标范围变成体素下标范围
        vx0 = max(0, int((x0 - minx) / cell)); vx1 = min(nx - 1, int((x1 - minx) / cell) + 0)
        vy0 = max(0, int((y0 - miny) / cell)); vy1 = min(ny - 1, int((y1 - miny) / cell) + 0)
        vz0 = 0 if z0 is None else max(0, int((z0 - minz) / cell))
        vz1 = nz - 1 if z1 is None else min(nz - 1, int((z1 - minz) / cell))
        if vx1 < vx0 or vy1 < vy0 or vz1 < vz0:
            return []
        out = []
        # 每行 2 字节, 行起始 = ((vz*ny + vy)*nx + vx0)*2
        import array as _arr
        for vz in range(vz0, vz1 + 1):
            base_z = (vz * ny) * nx
            for vy in range(vy0, vy1 + 1):
                ofs = off + (base_z + vy * nx + vx0) * 2
                row = data[ofs: ofs + (vx1 - vx0 + 1) * 2]
                g = _arr.array('H')
                g.frombytes(row)
                if sys.byteorder != 'little':
                    g.byteswap()
                K = lv.get('kpt', 1)
                for k, gi in enumerate(g):
                    if gi == 0xFFFF:
                        continue
                    vx = vx0 + k
                    for kk in range(K):
                        no = lv["nodesOffset"] + (gi * K + kk) * 10
                        dx, dy, dz, col = struct.unpack_from('<hhhH', data, no)
                        wx = minx + vx * cell + dx / 1000.0
                        wy = miny + vy * cell + dy / 1000.0
                        wz = minz + vz * cell + dz / 1000.0
                        r = ((col >> 11) & 31) * 255 // 31
                        gg = ((col >> 5) & 63) * 255 // 63
                        b = (col & 31) * 255 // 31
                        out.append((wx, wy, wz, r, gg, b))
                        if len(out) >= limit:
                            return out
        return out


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


def md5_file(path):
    h = hashlib.md5()
    with open(path, "rb") as f:
        for chunk in iter(lambda: f.read(1 << 20), b""):
            h.update(chunk)
    return h.hexdigest()


def parse_pcdi_header_bytes(data):
    (ver, cellCount) = struct.unpack_from('<II', data, 4)
    bounds = list(struct.unpack_from('<6f', data, 12))
    cellMm, levelCount, total = struct.unpack_from('<IIQ', data, 36)
    off = 52
    levels = []
    for i in range(levelCount):
        cm, nx, ny, nz, nc, _fc, rsv = struct.unpack_from('<IIIIIff', data, off + i * 28)
        kpt = int(rsv) if 1.0 <= rsv <= 16.0 else 1
        if kpt > 1 and nc % kpt != 0:
            kpt = 1
        levels.append({'cellMm': cm, 'nx': nx, 'ny': ny, 'nz': nz, 'nodeCount': nc, 'kpt': kpt})
    off += levelCount * 28
    for lv in levels:
        lv['gridOffset'] = off
        gridBytes = lv['nx'] * lv['ny'] * lv['nz'] * 2
        lv['nodesOffset'] = off + gridBytes
        off = lv['nodesOffset'] + lv['nodeCount'] * 10
    return {
        'version': ver, 'bounds': bounds, 'cellMm': cellMm, 'totalPoints': total,
        'levels': levels, 'lodCellMm': [l['cellMm'] for l in levels],
        'lodNodes': [l['nodeCount'] for l in levels],
        'lodGrid': [(l['nx'], l['ny'], l['nz']) for l in levels],
    }


def parse_pcdi_header(path):
    with open(path, 'rb') as f:
        head_len = 52 + 28 * 8
        data = f.read(head_len)
    ver, = struct.unpack_from('<I', data, 4)
    lc, = struct.unpack_from('<I', data, 40)
    data = data[:52 + 28 * lc]
    return parse_pcdi_header_bytes(data)


# ---------------- HTTP ----------------

class Handler(http.server.BaseHTTPRequestHandler):
    server_version = "PcdServer/1.0"
    # 大文件传输优化: 关 Nagle + 放大 socket 发送缓冲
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
    # 启动时读入内存, 避免请求时 open 被沙箱拦截
    control_bytes = None
    viewer_bytes = None
    pcdi_build_bytes = None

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

    def _send_range_file(self, path, start, end, size):
        """发送本地文件 [start,end] 区间 (支持 Range); 用于原始 pcd 与服务器2 的预生成索引"""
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
            with open(path, 'rb') as f:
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

    def do_OPTIONS(self):
        self.send_response(204)
        self.send_header('Access-Control-Allow-Origin', '*')
        self.send_header('Access-Control-Allow-Methods', 'GET, OPTIONS')
        self.send_header('Access-Control-Allow-Headers', '*')
        self.end_headers()

    def do_GET(self):
        parsed = urllib.parse.urlsplit(self.path)
        path = urllib.parse.unquote(parsed.path)
        qs = urllib.parse.parse_qs(parsed.query)
        try:
            if path == '/' or path == '/index.html' or path == '/control':
                html = Handler.control_bytes
                self.send_bytes(html, 'text/html; charset=utf-8')
                return
            if path == '/pcdi_build.js':
                try:
                    body = Handler.pcdi_build_bytes
                    if body is None:
                        body = open(os.path.join(ROOT, 'pcdi_build.js'), 'rb').read()
                        Handler.pcdi_build_bytes = body
                except Exception:
                    body = b''
                self.send_bytes(body, 'application/javascript; charset=utf-8')
                return
            if path == '/viewer':
                html = Handler.viewer_bytes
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
                html = Handler.viewer_bytes.replace(b"<head>", b"<head><script>window.__AUTO_FILE__='map.pcd';</script>", 1)
                self.send_bytes(html, 'text/html; charset=utf-8')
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
                if action == 'meta':
                    idx, m = self.registry.ensure_index(name)
                    self.send_json(m)
                    return
                if action == 'pcd':
                    # 全量接收原始 .pcd (手机/网页本地体素化); 支持 Range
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
                    self._send_range_file(p, start, end, size)
                    return
                if action == 'pcdi':
                    idx, m = self.registry.ensure_index(name)
                    body = self.registry.pcdi_bytes(name, idx)
                    self.send_bytes(body, 'application/octet-stream', {
                        'Content-Disposition': 'attachment; filename="%s.pcdi"' % name})
                    return
                if action == 'pcdi2':
                    # 服务器2: 直接发预生成好的 .pcdi (约 4.8MB, 服务端不做体素化)
                    # 只读 PCD1/cache/{md5(name)}_name.pcdi; 不存在返回 404
                    idx, m = self.registry.ensure_index(name)
                    fp = self.registry.cache_path(name)
                    size2 = os.path.getsize(fp)
                    start2, end2 = 0, size2 - 1
                    rng2 = self.headers.get('Range')
                    if rng2 and rng2.startswith('bytes='):
                        try:
                            a2, b2 = rng2[6:].split('-', 1)
                            start2 = int(a2) if a2 else 0
                            end2 = int(b2) if b2 else size2 - 1
                            if end2 >= size2: end2 = size2 - 1
                        except Exception:
                            start2, end2 = 0, size2 - 1
                    self._send_range_file(fp, start2, end2, size2)
                    return
                if action == 'points':
                    lod = int(qs.get('lod', ['0'])[0])
                    x0 = float(qs.get('x0', ['-1e9'])[0]); x1 = float(qs.get('x1', ['1e9'])[0])
                    y0 = float(qs.get('y0', ['-1e9'])[0]); y1 = float(qs.get('y1', ['1e9'])[0])
                    z0 = qs.get('z0', [None])[0]; z1 = qs.get('z1', [None])[0]
                    z0 = float(z0) if z0 is not None else None
                    z1 = float(z1) if z1 is not None else None
                    limit = int(qs.get('limit', ['60000'])[0])
                    pts = self.registry.read_slice(name, lod, x0, x1, y0, y1, z0, z1, limit)
                    # 二进制: 每点 12 字节: f32 x,y,z + u16 r,g,b,pad?
                    # 用 f32*3 + u8*4 = 16 字节简单; 手机端解码快
                    import array as _arr
                    a = _arr.array('f')
                    for (x, y, z, r, g, b) in pts:
                        a.extend((x, y, z))
                    hdr = struct.pack('<I', len(pts))
                    body = hdr + a.tobytes() + bytes(bytearray([0]))
                    # 颜色单独
                    col = bytearray()
                    for (x, y, z, r, g, b) in pts:
                        col += bytes((r, g, b, 255))
                    body = struct.pack('<I', len(pts)) + a.tobytes() + bytes(col)
                    self.send_bytes(body, 'application/octet-stream')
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
    ap.add_argument('--port', type=int, default=8765)
    ap.add_argument('--dir', default=DEFAULT_DIR, help='PCD 文件目录')
    ap.add_argument('--cache', default=DEFAULT_CACHE, help='索引缓存目录')
    ap.add_argument('--indexer', default=INDEXER, help='pcd_index 可执行文件')
    args = ap.parse_args()
    reg = Registry(args.dir, args.cache, args.indexer)
    Handler.registry = reg
    try:
        Handler.control_bytes = open(os.path.join(ROOT, 'control.html'), 'rb').read()
        Handler.viewer_bytes = open(os.path.join(ROOT, 'viewer.html'), 'rb').read()
        try:
            Handler.pcdi_build_bytes = open(os.path.join(ROOT, 'pcdi_build.js'), 'rb').read()
        except Exception as e2:
            print('预读 pcdi_build.js 失败:', e2)
    except Exception as e:
        print('预读 HTML 失败:', e)
    # 启动时把所有文件的 meta + pcdi 预读进内存 (避免请求时访问文件系统)
    for f in reg.files():
        try:
            idx, m = reg.ensure_index(f["name"])
            reg.pcdi_bytes(f["name"], idx)
        except Exception as e:
            print('预读索引失败:', f["name"], e)
    srv = ThreadingHTTPServer(('0.0.0.0', args.port), Handler)
    print(f'PCD 服务已启动: http://0.0.0.0:{args.port}/  (目录: {args.dir})')
    try:
        srv.serve_forever()
    except KeyboardInterrupt:
        pass


if __name__ == '__main__':
    main()
