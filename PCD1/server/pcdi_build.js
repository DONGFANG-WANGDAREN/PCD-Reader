// pcdi_build.js — PCD1 网页本地体素索引构建器 (浏览器端, 无服务端参与)
// 移植自 server/pcd_index.cpp: 读 pcd(binary) -> 3 级体素网格 + 每体素 K 点(抖动团) -> PCDI 二进制
//   点坐标 = 体素最小角 + (dx,dy,dz)/1000 ; 每级 K: LOD0=2, LOD1=3, LOD2=5
// 输出与 server/pcd_index.cpp 生成的 .pcdi 完全同一格式, 可直接喂 parsePcdi(buf)
(function (global) {
  'use strict';

  const clampf = (v, a, b) => (v < a ? a : (v > b ? b : v));
  const clamp8 = v => (v < 0 ? 0 : (v > 255 ? 255 : (v + 0.5) | 0));
  const to565 = (r, g, b) => (((r >> 3) << 11) | ((g >> 2) << 5) | (b >> 3)) & 0xFFFF;

  function parsePcdHeader(buf) {
    const u8 = new Uint8Array(buf);
    let p = 0, lineStart = 0;
    let fields = '', sizes = '', types = '', counts = '', points = 0, mode = '';
    while (p < u8.length) {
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

  // 3D 体素键的散列 (与 C++ VoxelMap 相同的 key 打包: vx<<42 | vy<<21 | vz)
  function packKey(vx, vy, vz) {
    // JS 位移只有 32 位, 用乘法拼 bigint 会慢; 改用字符串键 vx,vy,vz
    return vx + ',' + vy + ',' + vz;
  }

  /**
   * 浏览器端构建 PCDI 索引 (与 pcd_index.cpp 输出一致)
   * @param {ArrayBuffer} buf pcd 文件
   * @param {(pct:number,msg:string)=>void} [progress]
   * @returns {ArrayBuffer} PCDI 二进制
   */
  function buildPcdi(buf, progress) {
    const dv = new DataView(buf);
    const m = parsePcdHeader(buf);
    const fsz = buf.byteLength;
    let n = m.points;
    const need = m.dataOffset + n * m.stride;
    if (need > fsz) n = Math.floor((fsz - m.dataOffset) / m.stride);
    if (n <= 0) throw new Error('pcd 没有有效点');

    progress && progress(2, '读取点云…');
    const xs = new Float32Array(n), ys = new Float32Array(n), zs = new Float32Array(n);
    let cnt = 0;
    let minX = Infinity, minY = Infinity, minZ = Infinity, maxX = -Infinity, maxY = -Infinity, maxZ = -Infinity;
    for (let i = 0; i < n; i++) {
      const off = m.dataOffset + i * m.stride;
      const x = d2f(dv, off + m.offX, m.sizeX, m.tyX);
      const y = d2f(dv, off + m.offY, m.sizeY, m.tyY);
      const z = d2f(dv, off + m.offZ, m.sizeZ, m.tyZ);
      if (isNaN(x) || isNaN(y) || isNaN(z) || !isFinite(x) || !isFinite(y) || !isFinite(z)) continue;
      xs[cnt] = x; ys[cnt] = y; zs[cnt] = z; cnt++;
      if (x < minX) minX = x; if (x > maxX) maxX = x;
      if (y < minY) minY = y; if (y > maxY) maxY = y;
      if (z < minZ) minZ = z; if (z > maxZ) maxZ = z;
      if ((i & 0xFFFFF) === 0) progress && progress(2 + Math.floor(i / n * 18), '读取点云…');
    }
    n = cnt;
    const total = n;

    const baseMm = 1200;
    const LEVELS = 3;
    const levelOrder = [2, 1, 0];   // 从粗到细写入
    const metas = [null, null, null];
    const levelGrids = [null, null, null];
    const levelNodes = [null, null, null];
    const Klist = [2, 3, 5];

    for (let l = 0; l < LEVELS; l++) {
      progress && progress(22 + l * 22, '体素化 LOD' + l + '…');
      const K = Klist[l];
      const cell = baseMm << l;
      const nx = Math.floor((maxX - minX) * 1000.0 / cell) + 1;
      const ny = Math.floor((maxY - minY) * 1000.0 / cell) + 1;
      const nz = Math.floor((maxZ - minZ) * 1000.0 / cell) + 1;
      const gridN = nx * ny * nz;
      // 占用体素表: key -> index
      const occ = new Map();
      const accSx = [], accSy = [], accSz = [], accCnt = [];
      const slotKey = [];   // 存 key (重建体素坐标)
      const addPoint = (x, y, z) => {
        const vx = Math.floor((x - minX) * 1000.0 / cell);
        const vy = Math.floor((y - minY) * 1000.0 / cell);
        const vz = Math.floor((z - minZ) * 1000.0 / cell);
        if (vx < 0 || vy < 0 || vz < 0 || vx >= nx || vy >= ny || vz >= nz) return;
        const key = packKey(vx, vy, vz);
        const ci = occ.get(key);
        if (ci === undefined) {
          const idx = slotKey.length;
          occ.set(key, idx);
          slotKey.push([vx, vy, vz]);
          accSx.push(x); accSy.push(y); accSz.push(z); accCnt.push(1);
        } else {
          accSx[ci] += x; accSy[ci] += y; accSz[ci] += z; accCnt[ci]++;
        }
      };
      for (let i = 0; i < n; i++) addPoint(xs[i], ys[i], zs[i]);

      const nodesOut = slotKey.length;
      if (nodesOut > 65534) throw new Error('体素过多 ' + nodesOut + ' > 65534');

      // 按 key 排序 (空间局部一致): 用 vx,vy,vz 排序
      const order = new Int32Array(nodesOut);
      for (let i = 0; i < nodesOut; i++) order[i] = i;
      const cmp = (a, b) => {
        const ka = slotKey[a], kb = slotKey[b];
        if (ka[0] !== kb[0]) return ka[0] - kb[0];
        if (ka[1] !== kb[1]) return ka[1] - kb[1];
        return ka[2] - kb[2];
      };
      // 用 Array.prototype.sort (Int32Array 的 sort 不支持 cmp)
      const ord = Array.from(order).sort(cmp);

      const grid = new Uint16Array(gridN).fill(0xFFFF);
      const nodesBuf = new Uint8Array(nodesOut * K * 10);
      const ndv = new DataView(nodesBuf.buffer);
      let mainCount = 0;
      let nodeWrite = 0;
      for (let oi = 0; oi < ord.length; oi++) {
        const ci = ord[oi];
        const vx = slotKey[ci][0], vy = slotKey[ci][1], vz = slotKey[ci][2];
        const g = vx + nx * (vy + ny * vz);
        const cx = accSx[ci] / accCnt[ci], cy = accSy[ci] / accCnt[ci], cz = accSz[ci] / accCnt[ci];
        const ox = minX + vx * cell / 1000.0, oy = minY + vy * cell / 1000.0, oz = minZ + vz * cell / 1000.0;
        const dx = Math.max(0, Math.min(cell, Math.round((cx - ox) * 1000.0)));
        const dy = Math.max(0, Math.min(cell, Math.round((cy - oy) * 1000.0)));
        const dz = Math.max(0, Math.min(cell, Math.round((cz - oz) * 1000.0)));
        const h = (cz - minZ) / Math.max(1e-3, maxZ - minZ);
        const dens = Math.min(1, Math.log(accCnt[ci] + 1) / Math.LN2 / 8);
        const w = Math.min(1, Math.max(0, (h - 0.08) / 0.5));
        const r = 250 - 4 * w, gg = 244 - (244 - 188) * w, bb = 228 - (228 - 30) * w;
        const br = 0.56 + 0.44 * dens;
        const rgb = to565(clamp8(r * br), clamp8(gg * br), clamp8(bb * br));
        const jr = cell * 0.30;
        const seedH = (Math.imul(vx, 73856093) ^ Math.imul(vy, 19349663) ^ Math.imul(vz, 83492791)) >>> 0;
        const mainIdx = mainCount++;
        grid[g] = mainIdx;
        for (let k = 0; k < K; k++) {
          let px = dx, py = dy, pz = dz;
          if (k > 0) {
            const t = (k - 1) / Math.max(1, K - 2) * 6.28318 + (seedH % 360) * 0.01745;
            const rr = jr * (l === 2 ? 1.0 : 0.6) * (0.55 + 0.45 * ((seedH >> (k * 3)) & 7) / 7.0);
            px = Math.max(0, Math.min(cell, dx + Math.round(Math.cos(t) * rr)));
            py = Math.max(0, Math.min(cell, dy + Math.round(Math.sin(t) * rr)));
            pz = Math.max(0, Math.min(cell, dz + Math.round(Math.sin(t * 2.3) * rr * 0.6)));
          }
          const o = nodeWrite * 10;
          ndv.setInt16(o, px, true); ndv.setInt16(o + 2, py, true); ndv.setInt16(o + 4, pz, true);
          ndv.setUint16(o + 6, rgb, true); ndv.setUint16(o + 8, 0, true);
          nodeWrite++;
        }
      }
      metas[l] = { cell, nx, ny, nz, nodeCount: nodeWrite, flatColor: 0.0, reserved: K };
      levelGrids[l] = grid;
      levelNodes[l] = nodesBuf;
      occ.clear();
    }

    // 写 PCDI 二进制
    progress && progress(86, '写 PCDI…');
    // 先算大小
    let totalBytes = 52;
    for (let i = 0; i < LEVELS; i++) {
      const l = levelOrder[i];
      totalBytes += 28;
      totalBytes += levelGrids[l].length * 2;
      totalBytes += levelNodes[l].length;
    }
    totalBytes += 4; // checksum
    const out = new ArrayBuffer(totalBytes);
    const odv = new DataView(out);
    const u8 = new Uint8Array(out);
    // header
    u8[0] = 0x50; u8[1] = 0x43; u8[2] = 0x44; u8[3] = 0x49; // "PCDI"
    odv.setUint32(4, 1, true);          // version
    odv.setUint32(8, 6, true);          // cellCount
    odv.setFloat32(12, minX, true); odv.setFloat32(16, minY, true); odv.setFloat32(20, minZ, true);
    odv.setFloat32(24, maxX, true); odv.setFloat32(28, maxY, true); odv.setFloat32(32, maxZ, true);
    odv.setUint32(36, baseMm, true);
    odv.setUint32(40, LEVELS, true);
    odv.setBigUint64(44, BigInt(total), true);
    let off = 52;
    let csum = 0;
    const mix = (bytes) => {
      let x = csum;
      for (let i = 0; i < bytes.length; i++) x = (Math.imul(x, 31) ^ bytes[i]) >>> 0;
      csum = x;
    };
    for (let i = 0; i < LEVELS; i++) {
      const l = levelOrder[i], mt = metas[l];
      odv.setUint32(off, mt.cell, true); odv.setUint32(off + 4, mt.nx, true);
      odv.setUint32(off + 8, mt.ny, true); odv.setUint32(off + 12, mt.nz, true);
      odv.setUint32(off + 16, mt.nodeCount, true);
      odv.setFloat32(off + 20, mt.flatColor, true); odv.setFloat32(off + 24, mt.reserved, true);
      off += 28;
    }
    for (let i = 0; i < LEVELS; i++) {
      const l = levelOrder[i];
      const g = levelGrids[l];
      const gb = new Uint8Array(g.buffer, g.byteOffset, g.byteLength);
      u8.set(gb, off);
      mix(gb);
      off += gb.length;
      const nb = levelNodes[l];
      u8.set(nb, off);
      mix(nb);
      off += nb.length;
    }
    odv.setUint32(off, csum, true);
    progress && progress(95, '完成');
    return out;
  }

  global.buildPcdiFromPcd = buildPcdi;
  global.PcdiBuilder = { build: buildPcdi, parsePcdHeader };
})(window);
