// octree_build.js — PCD2 网页本地八叉树构建器 (浏览器端, 无服务端参与)
// 移植自 server/octree_index.cpp: 读 pcd(binary) -> 加密着色 -> 递归 8 叉 -> 每节点 6 级 LOD
// 输出与原生/服务端产物结构一致:
//   index:{bounds,levelCount,nodes:[{bbox,depth,children,offset,count,lodCount}],leafIds}
//   nodes.bin 不过网络: 直接在浏览器内存里存 Uint8Array(每点 8B) 或 Int32Array
//
// 用法: window.buildOctreeFromPcd(arrayBuffer, onProgress) -> {bounds, levelCount, nodes, leafIds, data(Uint8Array)}
(function (global) {
  'use strict';

  const MAXLOD = 6;
  const clampf = (v, a, b) => (v < a ? a : (v > b ? b : v));
  const to565 = (r, g, b) => (((r >> 3) << 11) | ((g >> 2) << 5) | (b >> 3)) & 0xFFFF;

  // 与 octree_index.cpp 一致的着色 (白为主黄为辅, h=高度, dens=2m网格密度)
  function colorFor(h, dens) {
    const w = clampf((h - 0.08) / 0.5, 0, 1);
    let r = 250 - 4 * w, g = 244 - 56 * w, b = 228 - 198 * w;
    const br = 0.56 + 0.44 * clampf(dens, 0, 1);
    r *= br; g *= br; b *= br;
    return to565(clampf(r + 0.5, 0, 255) | 0, clampf(g + 0.5, 0, 255) | 0, clampf(b + 0.5, 0, 255) | 0);
  }

  // 解析 pcd 文本头 (binary): 返回 {stride, offX,offY,offZ, sizeX.., tyX.., dataOffset, points}
  function parsePcdHeader(buf) {
    const u8 = new Uint8Array(buf);
    // 找 "DATA " 行
    let p = 0;
    let fields = '', sizes = '', types = '', counts = '', points = 0, mode = '';
    let lineStart = 0;
    while (p < u8.length) {
      // 读一行
      while (p < u8.length && u8[p] !== 10) p++;
      let line = '';
      for (let i = lineStart; i < p; i++) line += String.fromCharCode(u8[i]);
      line = line.trim();
      lineStart = p + 1;
      if (line.startsWith('FIELDS')) fields = line.substring(6).trim();
      else if (line.startsWith('SIZE')) sizes = line.substring(4).trim();
      else if (line.startsWith('TYPE')) types = line.substring(4).trim();
      else if (line.startsWith('COUNT')) counts = line.substring(5).trim();
      else if (line.startsWith('POINTS')) points = parseInt(line.substring(6).trim(), 10) || 0;
      else if (line.startsWith('DATA')) { mode = line.substring(4).trim(); p++; break; }
      p++;
      if (p - lineStart > 200000) break;
    }
    if (!mode.startsWith('binary')) throw new Error('只支持 binary pcd');
    const fn = fields.split(/\s+/), fz = sizes.split(/\s+/), ft = types.split(/\s+/), fc = counts.split(/\s+/);
    const m = { stride: 0, offX: -1, offY: -1, offZ: -1, sizeX: 4, sizeY: 4, sizeZ: 4, tyX: 'F', tyY: 'F', tyZ: 'F', dataOffset: p, points };
    for (let i = 0; i < fn.length; i++) {
      const sz = i < fz.length ? parseInt(fz[i], 10) : 4;
      const cn = i < fc.length ? parseInt(fc[i], 10) : 1;
      const ty = i < ft.length ? ft[i][0] : 'F';
      if (fn[i] === 'x') { m.offX = m.stride; m.sizeX = sz; m.tyX = ty; }
      if (fn[i] === 'y') { m.offY = m.stride; m.sizeY = sz; m.tyY = ty; }
      if (fn[i] === 'z') { m.offZ = m.stride; m.sizeZ = sz; m.tyZ = ty; }
      m.stride += sz * cn;
    }
    if (m.offX < 0 || m.offY < 0 || m.offZ < 0) throw new Error('pcd 缺少 x/y/z');
    return m;
  }

  function d2f(dv, off, size, ty) {
    if (ty === 'F' && size === 4) return dv.getFloat32(off, true);
    if (ty === 'F' && size === 8) return dv.getFloat64(off, true);
    if (ty === 'I' && size === 4) return dv.getInt32(off, true);
    if (ty === 'U' && size === 4) return dv.getUint32(off, true);
    if (ty === 'I' && size === 2) return dv.getInt16(off, true);
    if (ty === 'U' && size === 2) return dv.getUint16(off, true);
    return NaN;
  }

  // 稳定排序 (按 x,y,z 字典序), 与 octree_index 的 sortPts 一致
  // 用索引数组的归并排序, 避免对 22M 个对象排序
  function sortIndices(order, xs, ys, zs, lo, hi, tmp) {
    if (hi - lo <= 1) return;
    const mid = (lo + hi) >> 1;
    sortIndices(order, xs, ys, zs, lo, mid, tmp);
    sortIndices(order, xs, ys, zs, mid, hi, tmp);
    let i = lo, j = mid, k = lo;
    while (i < mid && j < hi) {
      const a = order[i], b = order[j];
      const ax = xs[a], bx = xs[b];
      let le;
      if (ax !== bx) le = ax < bx;
      else if (ys[a] !== ys[b]) le = ys[a] < ys[b];
      else le = zs[a] <= zs[b];
      if (le) tmp[k++] = order[i++]; else tmp[k++] = order[j++];
    }
    while (i < mid) tmp[k++] = order[i++];
    while (j < hi) tmp[k++] = order[j++];
    for (let t = lo; t < hi; t++) order[t] = tmp[t];
  }

  /**
   * 浏览器端建八叉树。
   * @param {ArrayBuffer} buf  pcd 文件内容
   * @param {(pct:number,msg:string)=>void} [progress]
   * @returns {{bounds:number[], levelCount:number, nodes:Array, leafIds:number[], data:Uint8Array, nodesBytes:number, pointCount:number}}
   */
  function buildOctree(buf, progress) {
    const dv = new DataView(buf);
    const m = parsePcdHeader(buf);
    const fsz = buf.byteLength;
    let n = m.points;
    const need = m.dataOffset + n * m.stride;
    if (need > fsz) n = Math.floor((fsz - m.dataOffset) / m.stride);
    if (n <= 0) throw new Error('pcd 没有有效点');

    // 1) 读 x/y/z + 包围盒
    progress && progress(2, '读取点云…');
    let xs = new Float32Array(n), ys = new Float32Array(n), zs = new Float32Array(n);
    let cnt = 0;
    let mnx = Infinity, mny = Infinity, mnz = Infinity, mxx = -Infinity, mxy = -Infinity, mxz = -Infinity;
    for (let i = 0; i < n; i++) {
      const off = m.dataOffset + i * m.stride;
      const x = d2f(dv, off + m.offX, m.sizeX, m.tyX);
      const y = d2f(dv, off + m.offY, m.sizeY, m.tyY);
      const z = d2f(dv, off + m.offZ, m.sizeZ, m.tyZ);
      if (isNaN(x) || isNaN(y) || isNaN(z) || !isFinite(x) || !isFinite(y) || !isFinite(z)) continue;
      xs[cnt] = x; ys[cnt] = y; zs[cnt] = z; cnt++;
      if (x < mnx) mnx = x; if (x > mxx) mxx = x;
      if (y < mny) mny = y; if (y > mxy) mxy = y;
      if (z < mnz) mnz = z; if (z > mxz) mxz = z;
      if ((i & 0xFFFFF) === 0) progress && progress(2 + Math.floor(i / n * 18), '读取点云…');
    }
    if (cnt < n) { xs = xs.subarray(0, cnt); ys = ys.subarray(0, cnt); zs = zs.subarray(0, cnt); }
    n = cnt;

    // 2) 2m 网格密度 -> 着色
    progress && progress(22, '计算密度着色…');
    const cellKey = (x, y, z) => {
      const ix = Math.floor(x / 2.0), iy = Math.floor(y / 2.0), iz = Math.floor(z / 2.0);
      return (ix * 73856093) ^ (iy * 19349663) ^ (iz * 83492791);
    };
    // 用两个 Map: 计数 (数值 key 用字符串避免精度问题, 但这里用整数 hash 足够)
    const cellCnt = new Map();
    for (let i = 0; i < n; i++) {
      const k = cellKey(xs[i], ys[i], zs[i]);
      cellCnt.set(k, (cellCnt.get(k) || 0) + 1);
    }
    const rgb = new Uint16Array(n);
    const dzz = Math.max(1e-3, mxz - mnz);
    const log2 = Math.log(2);
    for (let i = 0; i < n; i++) {
      const dens = Math.min(1, Math.log(cellCnt.get(cellKey(xs[i], ys[i], zs[i])) + 1) / log2 / 8);
      rgb[i] = colorFor((zs[i] - mnz) / dzz, dens);
    }
    cellCnt.clear();

    // 3) 八叉树: 节点 = {box:[x0,x1,y0,y1,z0,z1], depth, child:[8], order:Int32Array(点下标)}
    progress && progress(30, '建八叉树…');
    const nodes = [];
    function newNode(x0, x1, y0, y1, z0, z1, depth) {
      const nd = { box: [x0, x1, y0, y1, z0, z1], depth, child: new Int32Array(8).fill(-1), order: null, count: 0, lodCount: 0, offset: 0 };
      nodes.push(nd);
      return nd;
    }
    const rootOrder = new Int32Array(n);
    for (let i = 0; i < n; i++) rootOrder[i] = i;
    const root = newNode(mnx, mxx, mny, mxy, mnz, mxz, 0);
    root.order = rootOrder;

    const basePoints = 2000, maxDepth = 4;
    // 显式栈深度优先: 先弹 7 号子节点最后建 → nodes 顺序 = 先序, 与 C++ 一致
    const stack = [root];
    let leafCount = 0;
    while (stack.length) {
      const nd = stack.pop();
      const ord = nd.order;
      if (ord.length <= basePoints || nd.depth >= maxDepth) { if (ord.length > 0) leafCount++; continue; }
      const cx = (nd.box[0] + nd.box[1]) * 0.5, cy = (nd.box[2] + nd.box[3]) * 0.5, cz = (nd.box[4] + nd.box[5]) * 0.5;
      // 分桶
      const cnts = new Int32Array(8);
      for (let i = 0; i < ord.length; i++) {
        const p = ord[i];
        const o = ((xs[p] >= cx) ? 4 : 0) | ((ys[p] >= cy) ? 2 : 0) | ((zs[p] >= cz) ? 1 : 0);
        cnts[o]++;
      }
      const buckets = [], fill = new Int32Array(8);
      let nonEmpty = 0;
      for (let o = 0; o < 8; o++) { if (cnts[o] > 0) { buckets[o] = new Int32Array(cnts[o]); nonEmpty++; } }
      for (let i = 0; i < ord.length; i++) {
        const p = ord[i];
        const o = ((xs[p] >= cx) ? 4 : 0) | ((ys[p] >= cy) ? 2 : 0) | ((zs[p] >= cz) ? 1 : 0);
        buckets[o][fill[o]++] = p;
      }
      // 建子节点
      const box = nd.box;
      for (let o = 0; o < 8; o++) {
        if (!buckets[o]) continue;
        const x0 = box[0] + ((o & 4) ? (box[1] - box[0]) * 0.5 : 0);
        const x1 = box[0] + ((o & 4) ? (box[1] - box[0]) : (box[1] - box[0]) * 0.5);
        const y0 = box[2] + ((o & 2) ? (box[3] - box[2]) * 0.5 : 0);
        const y1 = box[2] + ((o & 2) ? (box[3] - box[2]) : (box[3] - box[2]) * 0.5);
        const z0 = box[4] + ((o & 1) ? (box[5] - box[4]) * 0.5 : 0);
        const z1 = box[4] + ((o & 1) ? (box[5] - box[4]) : (box[5] - box[4]) * 0.5);
        const ci = nodes.length;
        const cn = newNode(x0, x1, y0, y1, z0, z1, nd.depth + 1);
        cn.order = buckets[o];
        nd.child[o] = ci;
      }
      // 反序压栈: 弹出顺序 = 0..7, nodes 顺序与 C++ 先序一致
      for (let o = 7; o >= 0; o--) if (nd.child[o] >= 0) stack.push(nodes[nd.child[o]]);
      // 父节点保留 1/8 抽稀代表点: 先排序, 再等距抽
      const tmp = new Int32Array(ord.length);
      sortIndices(ord, xs, ys, zs, 0, ord.length, tmp);
      const keepN = Math.max(256, ord.length >> 3);
      const keep = new Int32Array(keepN);
      const step = Math.max(1, Math.floor(ord.length / keepN));
      let k = 0;
      for (let i = 0; i < ord.length && k < keepN; i += step) keep[k++] = ord[i];
      nd.order = keep.subarray(0, k);
      progress && progress(30 + Math.min(40, Math.floor(30 + (nodes.length / 800) * 30)), '建八叉树…');
    }

    // 4) 写 nodes 数据 (每点 8B) + 每节点 6 级 LOD
    progress && progress(72, '生成 LOD 编码…');
    // 统计总点数 (含所有 LOD)
    let totalPts = 0;
    for (const nd of nodes) {
      const cnt = nd.order.length;
      nd.count = cnt;
      if (cnt > 0) { let lc = 1; while (lc < MAXLOD && (cnt >> lc) >= 1) lc++; nd.lodCount = lc; }
      totalPts += cnt;
      for (let l = 1; l < nd.lodCount; l++) totalPts += Math.max(1, cnt >> l);
    }
    const data = new Uint8Array(totalPts * 8);
    const outDv = new DataView(data.buffer);
    let offset = 0;
    for (const nd of nodes) {
      nd.offset = offset;
      // 排序 (LOD 抽稀基于排序后顺序)
      if (nd.count > 1) {
        const tmp = new Int32Array(nd.count);
        sortIndices(nd.order, xs, ys, zs, 0, nd.count, tmp);
      }
      const b = nd.box;
      const sx = (b[1] - b[0]) > 1e-4 ? (b[1] - b[0]) : 1e-4;
      const sy = (b[3] - b[2]) > 1e-4 ? (b[3] - b[2]) : 1e-4;
      const sz = (b[5] - b[4]) > 1e-4 ? (b[5] - b[4]) : 1e-4;
      const enc64 = (p) => {
        const dx = clampf((xs[p] - b[0]) / sx * 65535 + 0.5, 0, 65535) | 0;
        const dy = clampf((ys[p] - b[2]) / sy * 65535 + 0.5, 0, 65535) | 0;
        const dz = clampf((zs[p] - b[4]) / sz * 65535 + 0.5, 0, 65535) | 0;
        // hi = dx<<16 | dy ; lo = dz<<16 | rgb
        const hi = ((dx << 16) | dy) >>> 0;
        const lo = ((dz << 16) | rgb[p]) >>> 0;
        return [hi, lo];
      };
      const w = (p) => {
        const e = enc64(p);
        outDv.setUint32(offset, e[0], true);
        outDv.setUint32(offset + 4, e[1], true);
        offset += 8;
      };
      // LOD0 = 全部
      for (let i = 0; i < nd.count; i++) w(nd.order[i]);
      // LOD1..: 等距抽稀
      for (let l = 1; l < nd.lodCount; l++) {
        let target = nd.count >> l; if (target < 1) target = 1;
        const step = Math.max(1, Math.floor(nd.count / target));
        let written = 0;
        for (let i = 0; i < nd.count && written < target; i += step) { w(nd.order[i]); written++; }
      }
    }
    progress && progress(92, '完成');

    // 5) 组成查询结构
    const leafIds = [];
    for (let i = 0; i < nodes.length; i++) {
      let leaf = true;
      for (let k = 0; k < 8; k++) if (nodes[i].child[k] >= 0) { leaf = false; break; }
      if (leaf) leafIds.push(i);
    }
    return {
      bounds: [mnx, mny, mnz, mxx, mxy, mxz],
      levelCount: MAXLOD,
      nodes: nodes.map((nd) => ({
        // bbox 统一为 [minx,miny,minz,maxx,maxy,maxz], 与 octree_index.cpp / server.py / localReadNode 一致
        // (内部 box 是 [x0,x1,y0,y1,z0,z1], 这里转换)
        bbox: [nd.box[0], nd.box[2], nd.box[4], nd.box[1], nd.box[3], nd.box[5]],
        depth: nd.depth, children: Array.from(nd.child),
        offset: nd.offset, count: nd.count, lodCount: nd.lodCount
      })),
      leafIds, data, nodesBytes: data.length, pointCount: n
    };
  }

  global.buildOctreeFromPcd = buildOctree;
  global.OctreeBuilder = { build: buildOctree, parsePcdHeader, colorFor };
})(window);
