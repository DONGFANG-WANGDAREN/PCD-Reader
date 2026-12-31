package com.pcdreader.hardtest;

import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 手机本地八叉树: 把原来在服务端做的「视锥查询 + SSE 选层 + 密度上限 + 预算截断 + 节点点读取」
 * 全部搬到手机本地。服务端只下发一次 index.bin (~56KB) 与 nodes.bin (520MB, 只读 mmap)。
 *
 * index.bin 格式与 server/octree_index.cpp 一致:
 *   char[4] "OCT2"; u32 version; f32 bounds[6](m); u32 levelCount; u32 nodeCount;
 *   NodeMeta[nodeCount] (72B): f32 bbox[6]; u32 depth; u32 child[8]; u32 offset;
 *   u32 count; u32 lodCount
 * nodes.bin: 每点 8 字节 u16 dx,dy,dz (相对节点 bbox 归一 0..65535) + u16 rgb565;
 *   每节点按 LOD0..LODn 连续存放, LOD l 的点数 = count >> l, 起点 = offset + sum_{k<l} (count>>k)*8
 */
public class LocalOctree {
    public static final int NO_CHILD = 0xFFFFFFFF;

    public static class Node {
        public float[] bbox = new float[6];
        public int depth, offset, count, lodCount;
        public int[] children = new int[8];
        public boolean leaf;
    }

    public static class QNode {
        public int i, lod, count, want;
    }

    public static class QueryResult {
        public List<QNode> nodes = new ArrayList<>();
        public int used, visible, totalNodes, visN;
        public float sse;
        public long queryMs, readMs;
    }

    public static class NodePts {
        public int id, lod, count;
        public float[] xyz;   // 3*count (m)
        public int[] rgb;     // 3*count (0..255)
    }

    public float[] bounds = new float[6];
    public int levelCount, nodeCount;
    public Node[] nodes;
    public int[] leafIds;
    private MappedByteBuffer nb;
    private long nodesBytes;

    /** 可选: 调试/测试用, 注入参数 */
    public float density = 0.075f;
    public static final float K_MIN = 0.2f, K_MAX = 1.15f;
    public static final float SSE_DEFAULT = 2.0f;

    public boolean load(byte[] indexBytes, String nodesPath) throws Exception {
        ByteBuffer bb = ByteBuffer.wrap(indexBytes).order(ByteOrder.LITTLE_ENDIAN);
        if (bb.remaining() < 40) throw new Exception("index 太小");
        if (bb.get(0) != 'O' || bb.get(1) != 'C' || bb.get(2) != 'T' || bb.get(3) != '2') throw new Exception("index 魔数不对");
        bb.position(8);
        for (int i = 0; i < 6; i++) bounds[i] = bb.getFloat();
        levelCount = bb.getInt();
        nodeCount = bb.getInt();
        nodes = new Node[nodeCount];
        for (int i = 0; i < nodeCount; i++) {
            Node nd = new Node();
            for (int k = 0; k < 6; k++) nd.bbox[k] = bb.getFloat();
            nd.depth = bb.getInt();
            boolean leaf = true;
            for (int k = 0; k < 8; k++) {
                nd.children[k] = bb.getInt();
                if (nd.children[k] != NO_CHILD) leaf = false;
            }
            nd.offset = bb.getInt();
            nd.count = bb.getInt();
            nd.lodCount = bb.getInt();
            nd.leaf = leaf;
            nodes[i] = nd;
        }
        int nl = 0;
        for (int i = 0; i < nodeCount; i++) if (nodes[i].leaf) nl++;
        leafIds = new int[nl];
        nl = 0;
        for (int i = 0; i < nodeCount; i++) if (nodes[i].leaf) leafIds[nl++] = i;

        // mmap nodes.bin (只读, 不占 Java 堆)
        RandomAccessFile raf = new RandomAccessFile(nodesPath, "r");
        nodesBytes = raf.length();
        MappedByteBuffer m = raf.getChannel().map(FileChannel.MapMode.READ_ONLY, 0, nodesBytes);
        m.order(ByteOrder.LITTLE_ENDIAN);
        nb = m;
        raf.close();
        return true;
    }

    /** 原生层(JNI)可用指针: 返回 mmap 起始地址; 未加载返回 0 */
    public long nodesAddress() {
        if (nb == null) return 0;
        try {
            java.lang.reflect.Method m = java.nio.Buffer.class.getDeclaredMethod("address");
            m.setAccessible(true);
            return ((Long) m.invoke(nb)).longValue();
        } catch (Throwable t) {
            return 0;
        }
    }
    public long nodesBytes() { return nodesBytes; }

    public boolean loaded() { return nb != null; }

    /**
     * 本地视锥查询 + SSE 选层 + 密度上限 + 预算截断 (与服务端 query_nodes 等价)。
     * cam 字段: pos[3](m), dir[3], up[3], fov, vpW, vpH, sse, budget
     */
    public QueryResult query(float[] pos, float[] dir, float[] up, float fov, float vpW, float vpH, float sse, int budget) {
        QueryResult res = new QueryResult();
        long t0 = System.nanoTime();
        res.totalNodes = nodeCount;
        if (sse < 0.25f) sse = 0.25f;
        if (sse > 16.0f) sse = 16.0f;
        res.sse = sse;

        // 相机基向量: F(前) / R(右) / U(上)
        float Fx = dir[0], Fy = dir[1], Fz = dir[2];
        float Ux = up[0], Uy = up[1], Uz = up[2];
        float Rx = Fy * Uz - Fz * Uy, Ry = Fz * Ux - Fx * Uz, Rz = Fx * Uy - Fy * Ux;
        float cpx = pos[0], cpy = pos[1], cpz = pos[2];

        float W = vpW > 0 ? vpW : 1600f, H = vpH > 0 ? vpH : 857f;
        float kpx = Math.max(K_MIN, Math.min(K_MAX, (W * H) / (1600f * 857f)));
        float Wm = Math.min(W, 4000f), Hm = Math.min(H, 4000f);
        float fpx = 0.5f * Hm / (float) Math.tan(Math.toRadians(fov) * 0.5);
        float sxh = Wm * 0.5f, syh = Hm * 0.5f;
        float dens = density * (float) Math.pow(2.0 / sse, 2);

        // 视锥平面: 相机矩形 4 角射线前后平面 + 近/远 (与 Python _frustum_planes 等价: near 0.05, far 1e9)
        // Python 的 6 平面 = 左右上下 4 平面 + near + far(无限远)
        float tx = fpx / sxh, ty = fpx / syh;
        // 各平面法向 (n·p + d >= 0 为内侧), 与 Python 构造方式一致:
        //   left/right: (±fpx/F?) 见下: 取相机局部坐标 (ax·R, ax·U, ax·F)
        // 简化: 对 AABB 8 角点做 屏幕投影 判定是否在视口内, 不用 6 平面判断 (等价且更简单)
        int visN = 0;
        // 临时数组: [node, area, lod, want]
        float[] va = new float[leafIds.length];
        int[] vl = new int[leafIds.length];
        int[] vw = new int[leafIds.length];
        int[] vi = new int[leafIds.length];

        for (int li = 0; li < leafIds.length; li++) {
            int ni = leafIds[li];
            Node nd = nodes[ni];
            float[] bb = nd.bbox;
            float minx = Float.MAX_VALUE, miny = Float.MAX_VALUE, maxx = -Float.MAX_VALUE, maxy = -Float.MAX_VALUE;
            float zmin = Float.MAX_VALUE, zmax = -Float.MAX_VALUE;
            boolean anyFront = false;
            // 8 角投影
            for (int c = 0; c < 8; c++) {
                float x = (c & 1) != 0 ? bb[3] : bb[0];
                float y = (c & 2) != 0 ? bb[4] : bb[1];
                float z = (c & 4) != 0 ? bb[5] : bb[2];
                float ax = x - cpx, ay = y - cpy, az = z - cpz;
                float zc = ax * Fx + ay * Fy + az * Fz;
                if (zc < 0.05f) continue;
                anyFront = true;
                float inv = fpx / zc;
                float sx = sxh + (ax * Rx + ay * Ry + az * Rz) * inv;
                float sy = syh - (ax * Ux + ay * Uy + az * Uz) * inv;
                if (sx < minx) minx = sx;
                if (sx > maxx) maxx = sx;
                if (sy < miny) miny = sy;
                if (sy > maxy) maxy = sy;
                if (zc < zmin) zmin = zc;
                if (zc > zmax) zmax = zc;
            }
            if (!anyFront) continue;
            if (maxx < 0 || maxy < 0 || minx > Wm || miny > Hm) continue;
            float cw = Math.min(Wm, maxx) - Math.max(0f, minx);
            float ch = Math.min(Hm, maxy) - Math.max(0f, miny);
            if (cw <= 0 || ch <= 0) continue;
            float area = Math.max(1f, cw * ch);

            float bbx = Math.max(bb[3] - bb[0], Math.max(bb[4] - bb[1], bb[5] - bb[2]));
            float projected = bbx * 0.5f * fpx / Math.max(0.05f, zmin);
            int lc = Math.max(1, Math.min(nd.lodCount, 6));

            // SSE 选层: 屏幕误差 ≈ 节点屏幕尺寸 P / sqrt(点数量); 要求 count>>l >= (P/sse)^2
            int lSse = 0;
            if (nd.count > 1) {
                float need = Math.max(1.0f, (projected * 2.0f / sse) * (projected * 2.0f / sse));
                int k = 0;
                while (k < lc - 1 && (nd.count >> (k + 1)) >= need) k++;
                lSse = k;
            }
            // 密度上限: 点数/面积 <= density (不糊成白块), 取更粗者
            int lDen = lc - 1;
            for (int k2 = 0; k2 < lc; k2++) {
                int pts = Math.max(1, nd.count >> k2);
                if (pts / area <= dens) { lDen = k2; break; }
            }
            int l = Math.max(lSse, lDen);

            // 目标点数 = 面积 * 密度 * kpx
            int want = (int) Math.round(area * dens);
            want = Math.max(1, (int) Math.round(want * kpx));
            want = Math.max(1, Math.min(want, 4000000));

            vi[visN] = ni; va[visN] = area; vl[visN] = l; vw[visN] = want;
            visN++;
        }

        // 预算截断: 超预算时把点数/面积比最高的节点逐级加粗 (与服务端一致)
        long total = 0;
        for (int j = 0; j < visN; j++) total += finalCount(nodes[vi[j]], vl[j], vw[j]);
        while (total > budget) {
            int best = -1;
            float bestV = 0f;
            for (int j = 0; j < visN; j++) {
                Node nd = nodes[vi[j]];
                int lc = Math.max(1, Math.min(nd.lodCount, 6));
                if (vl[j] >= lc - 1) continue;
                float v = (float) finalCount(nd, vl[j], vw[j]) / va[j];
                if (v > bestV) { bestV = v; best = j; }
            }
            if (best < 0) break;
            Node nd = nodes[vi[best]];
            int lc = Math.max(1, Math.min(nd.lodCount, 6));
            int nl = Math.min(vl[best] + 1, lc - 1);
            if (nl == vl[best]) continue;
            total += finalCount(nd, nl, vw[best]) - finalCount(nd, vl[best], vw[best]);
            vl[best] = nl;
        }

        int used = 0;
        for (int j = 0; j < visN; j++) {
            Node nd = nodes[vi[j]];
            int c = finalCount(nd, vl[j], vw[j]);
            if (used + c > budget && !res.nodes.isEmpty()) continue;
            QNode qn = new QNode();
            qn.i = vi[j]; qn.lod = vl[j]; qn.count = c; qn.want = vw[j];
            res.nodes.add(qn);
            used += c;
        }
        res.visN = visN;
        res.used = used;
        res.visible = visN;
        res.queryMs = (System.nanoTime() - t0) / 1000000;
        return res;
    }

    private static int finalCount(Node nd, int l, int want) {
        int base = Math.max(1, nd.count >> l);
        return Math.max(1, Math.min(base, want));
    }

    /** 本地读取一个节点某 LOD 层的点 (等距抽稀到 <= want 点)。 */
    public NodePts readNode(int nodeIdx, int lod, int want) {
        Node nd = nodes[nodeIdx];
        int k = Math.min(lod, nd.lodCount - 1);
        int cnt = nd.count >> k;
        if (cnt < 1) cnt = 1;
        int startPt = 0;
        for (int l = 0; l < k; l++) startPt += Math.max(1, nd.count >> l);
        int n = cnt, step = 1;
        if (want > 0 && n > want) step = (n + want - 1) / want;
        int outN = (n + step - 1) / step;
        NodePts out = new NodePts();
        out.id = nodeIdx; out.lod = k; out.count = outN;
        out.xyz = new float[outN * 3];
        out.rgb = new int[outN * 3];
        float[] bb = nd.bbox;
        float x0 = bb[0], y0 = bb[1], z0 = bb[2];
        float sx = (bb[3] - bb[0]) != 0 ? (bb[3] - bb[0]) : 1e-4f;
        float sy = (bb[4] - bb[1]) != 0 ? (bb[4] - bb[1]) : 1e-4f;
        float sz = (bb[5] - bb[2]) != 0 ? (bb[5] - bb[2]) : 1e-4f;
        long base = (long) nd.offset + (long) startPt * 8;
        int o = 0;
        for (int i = 0; i < n; i += step) {
            long off = base + (long) i * 8;
            int e1 = nb.getInt((int) off);      // little endian: bits 0..31 = dx(16)<<16|dy(16)? 读 u64 分两半
            int e2 = nb.getInt((int) off + 4);
            // 8 字节 u64: bits: dx[48..63] dy[32..47] dz[16..31] rgb[0..15]
            // 小端: 低 32 位在 e1 (offset), 高 32 位在 e2 (offset+4)
            int rgb = e1 & 0xFFFF;
            int dz = (e1 >>> 16) & 0xFFFF;
            int dy = e2 & 0xFFFF;
            int dx = (e2 >>> 16) & 0xFFFF;
            out.xyz[o * 3] = x0 + (dx / 65535.0f) * sx;
            out.xyz[o * 3 + 1] = y0 + (dy / 65535.0f) * sy;
            out.xyz[o * 3 + 2] = z0 + (dz / 65535.0f) * sz;
            out.rgb[o * 3] = ((rgb >> 11) & 31) * 255 / 31;
            out.rgb[o * 3 + 1] = ((rgb >> 5) & 63) * 255 / 63;
            out.rgb[o * 3 + 2] = (rgb & 31) * 255 / 31;
            o++;
        }
        out.count = o;
        return out;
    }
}
