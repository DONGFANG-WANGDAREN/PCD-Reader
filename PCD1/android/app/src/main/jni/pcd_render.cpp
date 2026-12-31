// pcd_render.cpp — 点云查看器的软件渲染器（无外部依赖，纯 CPU）
//
// 设计:
//   - PcdIndex 加载 .pcdi (与 server/pcd_index.cpp 输出一致)
//   - 体素节点(带格内偏移)作为渲染 "splat", 按相机投影成像素大小的方块
//   - 固定 150 万栅格 (hdrGrid: 宽度/高度随屏幕), 栅格每项存 "深度 | 颜色 | 格号"
//   - 渲染流程: 1) 清栅格 2) 按深度从近到远排序(按格排序保证由近填充) 3) 投影填像素
//     或 更简单: 用 z-buffer (每像素一个 float) 逐点比较。
//   - 截面: 保留 n·p > 0.000 的一侧; 截面处补画与截面平面的交面(可选)
//
// 坐标系: 世界 z 朝上, 单位 mm (索引坐标为米 * 1000 避免大整数). 内部全用 mm float.

#include <cstdio>
#include <cstdlib>
#include <cstring>
#include <cmath>
#include <vector>
#include <algorithm>
#include <unordered_map>

#ifdef UNIT_TEST
#define LOGI(...) do { printf(__VA_ARGS__); printf("\n"); } while (0)
#define LOGE(...) do { fprintf(stderr, __VA_ARGS__); fprintf(stderr, "\n"); } while (0)
#else
#include <jni.h>
#include <android/log.h>
#define LOG_TAG "PcdRender"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, LOG_TAG, __VA_ARGS__)
#endif

#pragma pack(push, 1)
struct PcdiHeader {
    char magic[4];
    uint32_t version;
    uint32_t cellCount;
    float minX, minY, minZ, maxX, maxY, maxZ;
    uint32_t cellMm;
    uint32_t levelCount;
    uint64_t totalPoints;
};
struct PcdiLevelMeta {
    uint32_t cellMm;
    uint32_t nx, ny, nz;
    uint32_t nodeCount;
    float flatColor;
    float reserved;
};
struct PcdiNode {
    int16_t dx, dy, dz;
    uint16_t rgb565;
    uint16_t flags;
};
#pragma pack(pop)

struct Level {
    uint32_t cellMm, nx, ny, nz, nodeCount;
    int kpt = 1;                  // 每体素点数 K (1=旧格式单点; K>1 主 idx*K+k)
    std::vector<uint16_t> grid;   // nx*ny*nz, 0xFFFF=空, 否则主节点序号
    std::vector<PcdiNode> nodes;
};

struct PcdIndex {
    bool loaded = false;
    float minX = 0, minY = 0, minZ = 0, maxX = 0, maxY = 0, maxZ = 0; // mm
    uint32_t cellMm = 0;
    uint64_t totalPoints = 0;
    uint32_t levelCount = 0;
    Level levels[8];
    int curLod = 0;
};

static inline uint8_t c565_r(uint16_t c) { return (uint8_t)((((c >> 11) & 31) * 255 + 15) / 31); }
static inline uint8_t c565_g(uint16_t c) { return (uint8_t)((((c >> 5) & 63) * 255 + 31) / 63); }
static inline uint8_t c565_b(uint16_t c) { return (uint8_t)(((c & 31) * 255 + 15) / 31); }

// 读取整个文件
static bool readFile(const char* path, std::vector<uint8_t>& out) {
    FILE* f = fopen(path, "rb");
    if (!f) return false;
    fseek(f, 0, SEEK_END);
    long sz = ftell(f);
    fseek(f, 0, SEEK_SET);
    if (sz <= 0) { fclose(f); return false; }
    out.resize((size_t)sz);
    size_t rd = fread(out.data(), 1, (size_t)sz, f);
    fclose(f);
    return rd == (size_t)sz;
}

static bool loadPcdi(PcdIndex* idx, const char* path) {
    std::vector<uint8_t> data;
    if (!readFile(path, data)) { LOGE("无法读取 %s", path); return false; }
    if (data.size() < sizeof(PcdiHeader) + 4) return false;
    PcdiHeader h;
    memcpy(&h, data.data(), sizeof(h));
    if (memcmp(h.magic, "PCDI", 4) != 0) { LOGE("magic 错误"); return false; }
    if (h.levelCount == 0 || h.levelCount > 8) return false;
    idx->minX = h.minX * 1000.0f; idx->minY = h.minY * 1000.0f; idx->minZ = h.minZ * 1000.0f;
    idx->maxX = h.maxX * 1000.0f; idx->maxY = h.maxY * 1000.0f; idx->maxZ = h.maxZ * 1000.0f;
    idx->cellMm = h.cellMm;
    idx->totalPoints = h.totalPoints;
    idx->levelCount = h.levelCount;
    size_t off = sizeof(PcdiHeader);
    std::vector<PcdiLevelMeta> metas(h.levelCount);
    memcpy(metas.data(), data.data() + off, sizeof(PcdiLevelMeta) * h.levelCount);
    off += sizeof(PcdiLevelMeta) * h.levelCount;
    for (uint32_t i = 0; i < h.levelCount; i++) {
        Level& L = idx->levels[i];
        L.cellMm = metas[i].cellMm; L.nx = metas[i].nx; L.ny = metas[i].ny; L.nz = metas[i].nz; L.nodeCount = metas[i].nodeCount;
        L.kpt = (metas[i].reserved >= 1.0f && metas[i].reserved <= 16.0f) ? (int)metas[i].reserved : 1;
        // 若 nodeCount 恰为 K 的整数倍, 与 reserved 一致即采用多点点团格式
        if (L.kpt > 1 && (L.nodeCount % (uint32_t)L.kpt) != 0) L.kpt = 1;
        if (L.nx == 0 || L.ny == 0 || L.nz == 0 || L.nx > 8192 || L.ny > 8192 || L.nz > 4096) { LOGE("非法尺寸 LOD%u", i); return false; }
        size_t gridN = (size_t)L.nx * L.ny * L.nz;
        size_t gridBytes = gridN * 2, nodeBytes = (size_t)L.nodeCount * sizeof(PcdiNode);
        if (off + gridBytes + nodeBytes > data.size()) { LOGE("文件截断 LOD%u", i); return false; }
        L.grid.resize(gridN);
        memcpy(L.grid.data(), data.data() + off, gridBytes);
        off += gridBytes;
        L.nodes.resize(L.nodeCount);
        memcpy(L.nodes.data(), data.data() + off, nodeBytes);
        off += nodeBytes;
        // 预转成染色用的颜色数组? 现场按需解码即可
        LOGI("LOD%u cell=%u grid=%ux%ux%u nodes=%u", i, L.cellMm, L.nx, L.ny, L.nz, L.nodeCount);
    }
    idx->curLod = (int)h.levelCount - 1;
    idx->loaded = true;
    return true;
}

struct Camera {
    float cx = 0, cy = 0, cz = 0;     // 注视点 (世界 mm)
    float az = 0.0f, el = 0.6f;       // 方位角/俯仰角 (rad)。az=0 时相机在 -Y 看向 +Y? 见下
    float dist = 200000.0f;           // 到注视点距离 mm
    float fov = 55.0f;                // 垂直视场角 (度)
    float near = 200.0f, far = 800000.0f;
};

struct Section {
    bool enabled = false;
    float nx = 1, ny = 0, nz = 0;     // 保留 n·p <= d 的一侧(即被切掉的是 n·p > d)
    float d = 0;                      // mm
};

static Camera g_cam;
static Section g_sec;
static PcdIndex g_idx;
static int g_gridW = 1, g_gridH = 1;
static std::vector<float> g_zbuf;
static std::vector<uint32_t> g_cbuf;
static std::vector<uint8_t> g_mask; // 1=本帧该像素已写
static int g_pointsDrawn = 0;
static float g_dotScale = 1.0f;   // 点大小倍率 (滑条)

// ---- 点位标记 (由 Java 设置, 渲染时画成十字+方框) ----
struct GMarker { float x, y, z; };
static std::vector<GMarker> g_markers;
static int g_selMarker = -1;

// 相机基向量: 位置 = 注视点 + dist * dir(由 az/el 决定)
// dir 指向相机: az=0,el=0 时相机在 -Y? 我们约定: 相机在 (cos el * sin az, -cos el * cos az, sin el) * dist
// 这样 az=0 时相机在 -Y 向 +Y 看, 屏幕右 = +X, 屏幕上 = +Z (俯视时).
static void camBasis(float outF[3], float outR[3], float outU[3]) {
    float ce = cosf(g_cam.el), se = sinf(g_cam.el);
    float ca = cosf(g_cam.az), sa = sinf(g_cam.az);
    // 相机在注视点 + dist*(−cos el*sin az, −cos el*cos az, sin el) 处, 看向注视点
    // az=0, el 接近 90° 时: 相机在正上方, 屏幕上方 = +Y? 我们希望俯视时屏幕上方 = +Y(北), 右 = +X
    // 俯视(相机在 +Z 看向 -Z): 右=+X, 上=+Y
    float px = ce * sa, py = -ce * ca, pz = se; // 指向相机的方向(从注视点出发)
    outF[0] = -px; outF[1] = -py; outF[2] = -pz;
    // 右 = normalize(cross(F, worldUp)) ; worldUp=(0,0,1)
    outR[0] = outF[1]; outR[1] = -outF[0]; outR[2] = 0;
    float rl = sqrtf(outR[0]*outR[0] + outR[1]*outR[1]);
    if (rl < 1e-5f) { // 正上方俯视: 右 = +X
        outR[0] = 1; outR[1] = 0; outR[2] = 0; rl = 1;
    }
    outR[0] /= rl; outR[1] /= rl; outR[2] /= rl;
    // U = cross(R, F)
    outU[0] = outR[1]*outF[2] - outR[2]*outF[1];
    outU[1] = outR[2]*outF[0] - outR[0]*outF[2];
    outU[2] = outR[0]*outF[1] - outR[1]*outF[0];
}

// ---------- 渲染 ----------
// 渲染一帧：
//   - 清 z-buffer 为 +inf, 颜色为背景(深色)
//   - 用当前 LOD 的网格, 遍历所有非空体素 node
//   - 每个 node 投影成像素方点(大小 = 远距/近距自适应: 1 像素起, 近处放大)
//   - 截面: node 中心在保留侧则画, 否则跳过; 若在边界附近(截面平面穿过体素) 以平面与体素相交色高亮
//     简化: 只要体素中心在保留侧就画; 这样截面处显示的是"半个体素"效果, 足够直观。
//   - 排序: 逐像素 z-buffer, 无需排序 (16 位精度)
static void renderFrame() {
    const int W = g_gridW, H = g_gridH;
    g_pointsDrawn = 0;
    if (!g_idx.loaded) return;
    for (size_t i = 0; i < g_zbuf.size(); i++) { g_zbuf[i] = 1e30f; }
    memset(g_cbuf.data(), 0, g_cbuf.size() * 4);
    for (size_t i = 0; i < g_cbuf.size(); i++) g_cbuf[i] = 0xFF0B1017u;

    float F[3], R[3], U[3];
    camBasis(F, R, U);
    const float cxp = W * 0.5f, cyp = H * 0.5f;
    const float f = (float)H * 0.5f / tanf(g_cam.fov * 0.5f * (float)M_PI / 180.0f);
    const float camx = g_cam.cx - F[0] * g_cam.dist;
    const float camy = g_cam.cy - F[1] * g_cam.dist;
    const float camz = g_cam.cz - F[2] * g_cam.dist;

    const Level& L = g_idx.levels[g_idx.curLod];
    const float cellM = (float)L.cellMm;
    // 各 LOD 统一最小点尺寸: 最细级半格 0.5*cell, 粗一级 0.85*cell, 最粗 1.1*cell
    const int lodCount = (int)g_idx.levelCount;
    const int lodIdx = g_idx.curLod;
    float splatK = 0.5f;
    if (lodIdx == 0 && lodCount > 1) splatK = 0.95f;       // 最粗层: 点稍大盖稀疏
    else if (lodIdx <= lodCount - 2) splatK = 0.70f;         // 中间层
    else splatK = 0.46f;                                      // 最细层: 保留细节
    if (L.kpt > 1) splatK = 0.78f;                            // 多点团簇时每点中等大小, 重叠成团
    const float cellMf = cellM / 1000.0f;
    const float mx = g_idx.minX / 1000.0f, my = g_idx.minY / 1000.0f, mz = g_idx.minZ / 1000.0f;
    const int nx = (int)L.nx, ny = (int)L.ny, nz = (int)L.nz;
    const float nearD = g_cam.near, farD = g_cam.far;
    const float ext = std::max(g_idx.maxX - g_idx.minX, std::max(g_idx.maxY - g_idx.minY, g_idx.maxZ - g_idx.minZ));
    // 每点屏幕尺寸(像素): 远处约等于体素投影, 近处封顶
    const float baseScale = f / cellM;

    const bool secOn = g_sec.enabled;
    const float snx = g_sec.nx, sny = g_sec.ny, snz = g_sec.nz, sd = g_sec.d;

    const int K = L.kpt > 0 ? L.kpt : 1;
    // 点大小: 每帧算一次; 最小档(0.1x) -> 1 像素单点快速路径
    float dotPx = (float)W / 1080.0f * 1.1f * g_dotScale;
    if (dotPx < 0.5f) dotPx = 0.5f;
    if (dotPx > 4.5f) dotPx = 4.5f;
    const bool tinyDot = dotPx < 0.6f;
    const float radPx = dotPx;
    // 相机基向量与部分常量提到循环外 (性能)
    const float cpx0 = cxp, cpy0 = cyp, fi = f;
    const float F0 = F[0], F1 = F[1], F2 = F[2], R0 = R[0], R1 = R[1], R2 = R[2], U0 = U[0], U1 = U[1], U2 = U[2];
    const float camx0 = camx, camy0 = camy, camz0 = camz;
    float* zb = g_zbuf.data();
    uint32_t* cb = g_cbuf.data();
    const int Wm1 = W - 1, Hm1 = H - 1;
    // 像参考图那样细颗粒: 每个点只画 1 个小点(1~2 像素), 不再按体素大小放大成块
    const float kScale = (K > 1) ? (0.62f / sqrtf((float)K / 2.0f)) : 1.0f;
    (void)kScale;

    for (int iz = 0; iz < nz; iz++) {
        const float wz0 = (mz + iz * cellMf) * 1000.0f;
        for (int iy = 0; iy < ny; iy++) {
            const float wy0 = (my + iy * cellMf) * 1000.0f;
            const size_t rowBase = ((size_t)iz * ny + iy) * nx;
            for (int ix = 0; ix < nx; ix++) {
                const uint16_t gi = L.grid[rowBase + ix];
                if (gi == 0xFFFF) continue;
                const float vx = (mx + ix * cellMf) * 1000.0f;
                const uint32_t baseNode = (uint32_t)gi * (uint32_t)K;
                if (baseNode + (uint32_t)K > L.nodeCount) continue;
                for (int k = 0; k < K; k++) {
                    const PcdiNode& nd = L.nodes[baseNode + k];
                    float wx = vx + nd.dx;
                    float wy = wy0 + nd.dy;
                    float wz = wz0 + nd.dz;
                    if (secOn) {
                        float dd = snx * wx + sny * wy + snz * wz;
                        if (dd > sd) continue;
                    }
                    float ax = wx - camx0, ay = wy - camy0, az = wz - camz0;
                    float zc = ax * F0 + ay * F1 + az * F2;
                    if (zc < nearD || zc > farD) continue;
                    float xc = ax * R0 + ay * R1 + az * R2;
                    float yc = ax * U0 + ay * U1 + az * U2;
                    float inv = fi / zc;
                    float sx = cpx0 + xc * inv, sy = cpy0 - yc * inv;
                    uint32_t col = 0xFF000000u | (uint32_t)c565_r(nd.rgb565) << 16 | (uint32_t)c565_g(nd.rgb565) << 8 | (uint32_t)c565_b(nd.rgb565);
                    if (secOn) {
                        float d2 = sd - (snx * wx + sny * wy + snz * wz);
                        if (d2 < cellM * 0.6f) col = 0xFFFF9A3Du;
                    }
                    if (tinyDot) {
                        int ix = (int)(sx + 0.5f), iy = (int)(sy + 0.5f);
                        if (ix < 0 || iy < 0 || ix > Wm1 || iy > Hm1) continue;
                        size_t ii = (size_t)iy * W + ix;
                        if (zc < zb[ii]) { zb[ii] = zc; cb[ii] = col; }
                        g_pointsDrawn++;
                        continue;
                    }
                    int x0 = (int)(sx - radPx + 0.5f), x1 = (int)(sx + radPx + 0.5f);
                    int y0 = (int)(sy - radPx + 0.5f), y1 = (int)(sy + radPx + 0.5f);
                    if (x0 < 0) x0 = 0; if (y0 < 0) y0 = 0;
                    if (x1 > Wm1) x1 = Wm1; if (y1 > Hm1) y1 = Hm1;
                    if (x0 > x1 || y0 > y1) continue;
                    for (int yy = y0; yy <= y1; yy++) {
                        size_t row = (size_t)yy * W;
                        for (int xx = x0; xx <= x1; xx++) {
                            size_t ii = row + xx;
                            if (zc < zb[ii]) { zb[ii] = zc; cb[ii] = col; }
                        }
                    }
                    g_pointsDrawn++;
                }
            }
        }
    }
    // ---- 绘制点位标记 (面向相机的十字+圆圈, 用橙色/选中用亮黄) ----
    if (!g_markers.empty()) {
        const int Wm = W - 1, Hm = H - 1;
        for (size_t mi = 0; mi < g_markers.size(); mi++) {
            const GMarker& mk = g_markers[mi];
            float ax = mk.x - camx, ay = mk.y - camy, az = mk.z - camz;
            float zc = ax * F[0] + ay * F[1] + az * F[2];
            if (zc < nearD || zc > farD) continue;
            float xc = ax * R[0] + ay * R[1] + az * R[2];
            float yc = ax * U[0] + ay * U[1] + az * U[2];
            float inv = f / zc;
            int sx = (int)(cxp + xc * inv + 0.5f), sy = (int)(cyp - yc * inv + 0.5f);
            if (sx < -30 || sx > W + 30 || sy < -30 || sy > H + 30) continue;
            uint32_t c1 = ((int)mi == g_selMarker) ? 0xFFFFE066u : 0xFFFF6B5Au;
            int R = 10; // 像素半径 (按屏幕缩放: W 约为 1080)
            int rr = R * W / 1080; if (rr < 6) rr = 6;
            // 外圈
            for (int a = 0; a < 720; a++) {
                float t = a * 0.0087266f * (float)M_PI / 180.0f * 2.0f; // 遍历一圈
                (void)t;
                break;
            }
            for (int ang = 0; ang < 360; ang += 3) {
                float t = ang * (float)M_PI / 180.0f;
                int xx = sx + (int)std::lround(cosf(t) * rr), yy = sy + (int)std::lround(sinf(t) * rr);
                if (xx >= 0 && xx < W && yy >= 0 && yy < H) { size_t ii = (size_t)yy * W + xx; g_cbuf[ii] = c1; g_zbuf[ii] = zc - 1e6f; }
            }
            // 圆点填充中心
            for (int dy = -2; dy <= 2; dy++) for (int dx = -2; dx <= 2; dx++) {
                int xx = sx + dx, yy = sy + dy;
                if (xx >= 0 && xx < W && yy >= 0 && yy < H) { size_t ii = (size_t)yy * W + xx; g_cbuf[ii] = c1; }
            }
            // 中心竖线/横线(十字)
            for (int k = -rr; k <= rr; k++) {
                int x1 = sx + k, y1 = sy;
                if (x1 >= 0 && x1 < W && y1 >= 0 && y1 < H) { size_t ii = (size_t)y1 * W + x1; g_cbuf[ii] = c1; }
                int x2 = sx, y2 = sy + k;
                if (x2 >= 0 && x2 < W && y2 >= 0 && y2 < H) { size_t ii = (size_t)y2 * W + x2; g_cbuf[ii] = c1; }
            }
        }
    }
    (void)baseScale; (void)ext;
}

// ---------- JNI ----------
#ifndef UNIT_TEST
extern "C" {

JNIEXPORT jboolean JNICALL Java_com_pcdreader_viewer_MainActivity_nativeLoadIndex(JNIEnv* env, jobject, jstring jpath) {
    const char* p = env->GetStringUTFChars(jpath, nullptr);
    bool ok = loadPcdi(&g_idx, p);
    env->ReleaseStringUTFChars(jpath, p);
    if (ok) {
        g_cam.cx = (g_idx.minX + g_idx.maxX) * 0.5f;
        g_cam.cy = (g_idx.minY + g_idx.maxY) * 0.5f;
        g_cam.cz = (g_idx.minZ + g_idx.maxZ) * 0.5f;
        float ext = std::max(g_idx.maxX - g_idx.minX, std::max(g_idx.maxY - g_idx.minY, g_idx.maxZ - g_idx.minZ));
        g_cam.dist = ext * 1.25f;
        g_cam.az = 0.0f; g_cam.el = 1.35f; // 接近俯视
        g_sec.enabled = false;
    }
    return ok ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT void JNICALL Java_com_pcdreader_viewer_MainActivity_nativeFree(JNIEnv*, jobject) {
    g_idx = PcdIndex();
    g_idx.loaded = false;
}

JNIEXPORT void JNICALL Java_com_pcdreader_viewer_MainActivity_nativeSetViewport(JNIEnv*, jobject, jint w, jint h) {
    if (w <= 0 || h <= 0) return;
    g_gridW = w; g_gridH = h;
    g_zbuf.assign((size_t)w * h, 1e30f);
    g_cbuf.assign((size_t)w * h, 0xFF10161Cu);
    g_mask.assign((size_t)w * h, 0);
}

JNIEXPORT void JNICALL Java_com_pcdreader_viewer_MainActivity_nativeSetCamera(JNIEnv*, jobject,
        jfloat cx, jfloat cy, jfloat cz, jfloat az, jfloat el, jfloat dist, jfloat fov) {
    g_cam.cx = cx; g_cam.cy = cy; g_cam.cz = cz;
    g_cam.az = az; g_cam.el = el; g_cam.dist = dist; g_cam.fov = fov;
}

JNIEXPORT jfloatArray JNICALL Java_com_pcdreader_viewer_MainActivity_nativeCam(JNIEnv* env, jobject) {
    jfloatArray arr = env->NewFloatArray(7);
    jfloat a[7] = {g_cam.cx, g_cam.cy, g_cam.cz, g_cam.az, g_cam.el, g_cam.dist, g_cam.fov};
    env->SetFloatArrayRegion(arr, 0, 7, a);
    return arr;
}

// 按轴切面: axis 0=x,1=y,2=z; pos 为世界坐标(mm); flip=false 保留 n·p <= pos, true 保留另一侧
JNIEXPORT void JNICALL Java_com_pcdreader_viewer_MainActivity_nativeSetDotScale(JNIEnv*, jobject, jfloat scale) {
    if (scale < 0.1f) scale = 0.1f;
    if (scale > 2.0f) scale = 2.0f;
    g_dotScale = scale;
}

JNIEXPORT void JNICALL Java_com_pcdreader_viewer_MainActivity_nativeSetSectionAxis(JNIEnv*, jobject,
        jboolean enabled, jint axis, jfloat posMm, jboolean flip) {
    g_sec.enabled = enabled;
    float nx = 0, ny = 0, nz = 0;
    if (axis == 0) nx = 1; else if (axis == 1) ny = 1; else nz = 1;
    g_sec.nx = nx; g_sec.ny = ny; g_sec.nz = nz;
    g_sec.d = flip ? -posMm : posMm;
}

// 自由截面: 保留 (nx,ny,nz)·p <= d 一侧(mm)
JNIEXPORT void JNICALL Java_com_pcdreader_viewer_MainActivity_nativeSetSection(JNIEnv*, jobject,
        jboolean enabled, jfloat nx, jfloat ny, jfloat nz, jfloat d) {
    g_sec.enabled = enabled;
    float l = sqrtf(nx*nx + ny*ny + nz*nz);
    if (l > 1e-6f) { nx /= l; ny /= l; nz /= l; }
    g_sec.nx = nx; g_sec.ny = ny; g_sec.nz = nz; g_sec.d = d;
}

JNIEXPORT jint JNICALL Java_com_pcdreader_viewer_MainActivity_nativeSetLod(JNIEnv*, jobject, jint lod) {
    if (!g_idx.loaded) return -1;
    if (lod < 0) lod = 0;
    if (lod >= (int)g_idx.levelCount) lod = (int)g_idx.levelCount - 1;
    g_idx.curLod = lod;
    return lod;
}

JNIEXPORT void JNICALL Java_com_pcdreader_viewer_MainActivity_nativeSetLodByDistance(JNIEnv*, jobject, jfloat distMm) {
    if (!g_idx.loaded) return;
    int lc = (int)g_idx.levelCount;
    // 距离越远用越粗的 LOD; 阈值按包围盒尺度
    float ext = std::max(g_idx.maxX - g_idx.minX, std::max(g_idx.maxY - g_idx.minY, g_idx.maxZ - g_idx.minZ));
    float norm = distMm / ext;
    int lod = 0;
    if (norm > 2.5f) lod = lc - 1;
    else if (norm > 1.2f) lod = lc / 2;
    else lod = 0;
    g_idx.curLod = lod;
}

// 按当前视口宽高比计算能完整容纳包围盒的距离
JNIEXPORT void JNICALL Java_com_pcdreader_viewer_MainActivity_nativeFitToView(JNIEnv*, jobject, jint w, jint h) {
    if (!g_idx.loaded) return;
    float cx = (g_idx.minX + g_idx.maxX) * 0.5f;
    float cy = (g_idx.minY + g_idx.maxY) * 0.5f;
    float cz = (g_idx.minZ + g_idx.maxZ) * 0.5f;
    float ex = g_idx.maxX - g_idx.minX, ey = g_idx.maxY - g_idx.minY, ez = g_idx.maxZ - g_idx.minZ;
    float radius = 0.5f * sqrtf(ex*ex + ey*ey + ez*ez);
    float aspect = (float)(w > 0 ? w : 1) / (float)(h > 0 ? h : 1);
    float fovY = 55.0f * (float)M_PI / 180.0f;
    float fovX = 2.0f * atanf(tanf(fovY * 0.5f) * aspect);
    float fMin = fminf(fovY, fovX);
    float dist = radius / sinf(fMin * 0.5f) * 0.88f;
    g_cam.cx = cx; g_cam.cy = cy; g_cam.cz = cz;
    g_cam.az = 0.0f; g_cam.el = 1.48f; g_cam.dist = dist; g_cam.fov = 55.0f;
}

JNIEXPORT void JNICALL Java_com_pcdreader_viewer_MainActivity_nativeRender(JNIEnv*, jobject) {
    renderFrame();
}

// 屏幕像素 (px,py 相对视图左上, 像素坐标与 z-buffer 一致) 处拾取一个 3D 点, 返回世界坐标 (mm): [x,y,z] 或 null
JNIEXPORT jfloatArray JNICALL Java_com_pcdreader_viewer_MainActivity_nativePick(JNIEnv* env, jobject, jfloat pxf, jfloat pyf) {
    if (!g_idx.loaded) return nullptr;
    float F[3], R[3], U[3];
    camBasis(F, R, U);
    const int W = g_gridW, H = g_gridH;
    const float cxp = W * 0.5f, cyp = H * 0.5f;
    const float f = (float)H * 0.5f / tanf(g_cam.fov * 0.5f * (float)M_PI / 180.0f);
    const float camx = g_cam.cx - F[0] * g_cam.dist;
    const float camy = g_cam.cy - F[1] * g_cam.dist;
    const float camz = g_cam.cz - F[2] * g_cam.dist;
    const Level& L = g_idx.levels[g_idx.curLod];
    const float cellM = (float)L.cellMm, cellMf = cellM / 1000.0f;
    const float mx = g_idx.minX / 1000.0f, my = g_idx.minY / 1000.0f, mz = g_idx.minZ / 1000.0f;
    const int nx = (int)L.nx, ny = (int)L.ny, nz = (int)L.nz;
    const int K = L.kpt > 0 ? L.kpt : 1;
    const float px = pxf, py = pyf;
    float bestD2 = 1e30f, bestX = 0, bestY = 0, bestZ = 0;
    float bestZc = 1e30f;
    const float tol = 14.0f; // 允许的最大像素偏差^2? 下面比较距离平方, 容差用 tol
    bool found = false;
    for (int iz = 0; iz < nz; iz++) {
        const float wz0 = (mz + iz * cellMf) * 1000.0f;
        for (int iy = 0; iy < ny; iy++) {
            const float wy0 = (my + iy * cellMf) * 1000.0f;
            const size_t rowBase = ((size_t)iz * ny + iy) * nx;
            for (int ix = 0; ix < nx; ix++) {
                const uint16_t gi = L.grid[rowBase + ix];
                if (gi == 0xFFFF) continue;
                const float vx = (mx + ix * cellMf) * 1000.0f;
                const uint32_t baseNode = (uint32_t)gi * (uint32_t)K;
                if (baseNode + (uint32_t)K > L.nodeCount) continue;
                for (int k = 0; k < K; k++) {
                    const PcdiNode& nd = L.nodes[baseNode + k];
                    float wx = vx + nd.dx, wy = wy0 + nd.dy, wz = wz0 + nd.dz;
                    float ax = wx - camx, ay = wy - camy, az = wz - camz;
                    float zc = ax * F[0] + ay * F[1] + az * F[2];
                    if (zc < g_cam.near) continue;
                    float xc = ax * R[0] + ay * R[1] + az * R[2];
                    float yc = ax * U[0] + ay * U[1] + az * U[2];
                    float inv = f / zc;
                    float sx = cxp + xc * inv, sy = cyp - yc * inv;
                    float ddx = sx - px, ddy = sy - py;
                    float d2 = ddx * ddx + ddy * ddy;
                    // 优先近的点: 在像素容差内取最近(深度最小); 同深度取像素距离最小
                    if (d2 <= tol * tol) {
                        if (!found || zc < bestZc || (fabsf(zc - bestZc) < 3000.0f && d2 < bestD2)) {
                            found = true; bestZc = zc; bestD2 = d2;
                            bestX = wx; bestY = wy; bestZ = wz;
                        }
                    }
                }
            }
        }
    }
    if (!found) return nullptr;
    jfloatArray arr = env->NewFloatArray(3);
    jfloat out[3] = {bestX, bestY, bestZ};
    env->SetFloatArrayRegion(arr, 0, 3, out);
    return arr;
}

// 拷贝到 Bitmap (int 数组, ARGB)
JNIEXPORT void JNICALL Java_com_pcdreader_viewer_MainActivity_nativeCopyPixels(JNIEnv* env, jobject, jintArray jarr) {
    if (g_cbuf.empty()) return;
    jint* p = env->GetIntArrayElements(jarr, nullptr);
    memcpy(p, g_cbuf.data(), g_cbuf.size() * 4);
    env->ReleaseIntArrayElements(jarr, p, 0);
}

// 数组 [x0,y0,z0, x1,y1,z1, ...] (mm, 世界坐标), sel 选中下标(-1 无)
JNIEXPORT void JNICALL Java_com_pcdreader_viewer_MainActivity_nativeSetMarkers(JNIEnv* env, jobject, jfloatArray jarr, jint sel) {
    g_selMarker = sel;
    g_markers.clear();
    if (jarr == nullptr) return;
    jsize n = env->GetArrayLength(jarr);
    std::vector<jfloat> tmp(n);
    env->GetFloatArrayRegion(jarr, 0, n, tmp.data());
    for (jsize i = 0; i + 2 < n; i += 3) {
        GMarker m{tmp[i], tmp[i + 1], tmp[i + 2]};
        g_markers.push_back(m);
    }
}

JNIEXPORT jint JNICALL Java_com_pcdreader_viewer_MainActivity_nativeDrawnPoints(JNIEnv*, jobject) {
    return g_pointsDrawn;
}

JNIEXPORT jfloatArray JNICALL Java_com_pcdreader_viewer_MainActivity_nativeBounds(JNIEnv* env, jobject) {
    jfloatArray arr = env->NewFloatArray(6);
    jfloat b[6] = {g_idx.minX, g_idx.minY, g_idx.minZ, g_idx.maxX, g_idx.maxY, g_idx.maxZ};
    env->SetFloatArrayRegion(arr, 0, 6, b);
    return arr;
}

JNIEXPORT jint JNICALL Java_com_pcdreader_viewer_MainActivity_nativeLod(JNIEnv*, jobject) { return g_idx.curLod; }
JNIEXPORT jint JNICALL Java_com_pcdreader_viewer_MainActivity_nativeLodCount(JNIEnv*, jobject) { return (jint)g_idx.levelCount; }

} // extern "C"
#endif
