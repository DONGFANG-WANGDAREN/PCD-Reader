// local_build.cpp — 手机本地八叉树构建器 (仿 MindCloud Go: 在手机里建树)
// 移植自 server/octree_index.cpp, 输出 index.bin + nodes.bin 与之一致.
// 在 Android 上必须用紧凑内存 (C++ 原生, 不建 Java 对象): 22M 点原文件仅 264MB, Java 对象要 1GB+ 会 OOM.
#include <cstdio>
#include <cstdlib>
#include <cstring>
#include <cmath>
#include <cstdint>
#include <vector>
#include <string>
#include <algorithm>
#include <chrono>
#include <unordered_map>
#include <sys/stat.h>
#include <sys/types.h>
#include <errno.h>
#include <jni.h>
#include <android/log.h>

#define LBTAG "LocalBuild"
#define LBLOGI(...) __android_log_print(ANDROID_LOG_INFO, LBTAG, __VA_ARGS__)

namespace {

struct Pt { float x, y, z; uint16_t rgb; };

static inline uint16_t to565(uint8_t r, uint8_t g, uint8_t b) {
    return (uint16_t)(((r >> 3) << 11) | ((g >> 2) << 5) | (b >> 3));
}
static inline float clampf(float v, float a, float b) { return v < a ? a : (v > b ? b : v); }

static uint16_t colorFor(float h, float dens) {
    float w = clampf((h - 0.08f) / 0.5f, 0, 1);
    float r = 250 - 4 * w, g = 244 - 56 * w, b = 228 - 198 * w;
    float br = 0.56f + 0.44f * clampf(dens, 0, 1);
    r *= br; g *= br; b *= br;
    return to565((uint8_t) clampf(r + 0.5f, 0, 255), (uint8_t) clampf(g + 0.5f, 0, 255), (uint8_t) clampf(b + 0.5f, 0, 255));
}

static void splitWs(const std::string& s, std::vector<std::string>& out) {
    out.clear(); std::string t;
    for (char c : s) { if (c == ' ' || c == '\t' || c == '\n' || c == '\r') { if (!t.empty()) { out.push_back(t); t.clear(); } } else t += c; }
    if (!t.empty()) out.push_back(t);
}

// 读取 PCD 二进制 x/y/z (与 server/octree_index.cpp readPcd 一致)
static bool readPcd(const char* path, std::vector<Pt>& pts) {
    FILE* f = fopen(path, "rb");
    if (!f) { LBLOGI("无法打开 %s", path); return false; }
    char line[2048];
    uint64_t points = 0, offset = 0;
    std::string fields, types, sizes, counts, mode;
    while (fgets(line, sizeof line, f)) {
        offset += strlen(line);
        std::string s(line);
        auto st = [&](const char* k) { return s.rfind(k, 0) == 0; };
        if (st("FIELDS")) fields = s.substr(7);
        else if (st("SIZE")) sizes = s.substr(5);
        else if (st("TYPE")) types = s.substr(5);
        else if (st("COUNT")) counts = s.substr(6);
        else if (st("POINTS")) points = strtoull(s.c_str() + 7, nullptr, 10);
        else if (st("DATA")) { mode = s.substr(5); break; }
    }
    while (!mode.empty() && (mode.back() == '\n' || mode.back() == '\r' || mode.back() == ' ')) mode.pop_back();
    std::vector<std::string> fn, fz, ft, fc;
    splitWs(fields, fn); splitWs(sizes, fz); splitWs(types, ft); splitWs(counts, fc);
    int ix = -1, iy = -1, iz = -1, stride = 0;
    struct Fd { int off, sz, cnt; char ty; };
    std::vector<Fd> fs;
    for (size_t i = 0; i < fn.size(); i++) {
        int sz = i < fz.size() ? atoi(fz[i].c_str()) : 4;
        int cn = i < fc.size() ? atoi(fc[i].c_str()) : 1;
        char ty = i < ft.size() ? ft[i][0] : 'F';
        if (fn[i] == "x" && ix < 0) ix = stride;
        if (fn[i] == "y" && iy < 0) iy = stride;
        if (fn[i] == "z" && iz < 0) iz = stride;
        fs.push_back({stride, sz, cn, ty});
        stride += sz * cn;
    }
    if (ix < 0 || iy < 0 || iz < 0) { fclose(f); return false; }
    auto getF = [&](const uint8_t* p, const Fd& fd) -> float {
        if (fd.ty == 'F' && fd.sz == 4) { float v; memcpy(&v, p + fd.off, 4); return v; }
        if (fd.ty == 'F' && fd.sz == 8) { double v; memcpy(&v, p + fd.off, 8); return (float) v; }
        return NAN;
    };
    if (mode.rfind("binary", 0) != 0) { fclose(f); return false; }
    fseek(f, 0, SEEK_END); long fsz = ftell(f);
    uint64_t need = offset + points * (uint64_t) stride;
    if (need > (uint64_t) fsz) points = ((uint64_t) fsz - offset) / (uint64_t) stride;
    fseek(f, (long) offset, SEEK_SET);
    const uint64_t CH = 1 << 16;
    std::vector<uint8_t> buf(CH * stride);
    pts.reserve(points);
    uint64_t done = 0;
    while (done < points) {
        uint64_t m = std::min<uint64_t>(CH, points - done);
        if (fread(buf.data(), stride, m, f) != (size_t) m) break;
        for (uint64_t i = 0; i < m; i++) {
            const uint8_t* p = buf.data() + i * stride;
            float x = NAN, y = NAN, z = NAN;
            for (auto& fd : fs) {
                if (fd.off == ix) x = getF(p, fd);
                if (fd.off == iy) y = getF(p, fd);
                if (fd.off == iz) z = getF(p, fd);
            }
            if (std::isfinite(x) && std::isfinite(y) && std::isfinite(z)) pts.push_back({x, y, z, 0});
        }
        done += m;
    }
    fclose(f);
    return true;
}

static inline int octantOf(float x, float y, float z, float cx, float cy, float cz) {
    return ((x >= cx) ? 4 : 0) | ((y >= cy) ? 2 : 0) | ((z >= cz) ? 1 : 0);
}

static std::vector<Pt> subsample(const std::vector<Pt>& in, size_t target) {
    std::vector<Pt> out;
    if (target >= in.size()) return in;
    if (target == 0) return out;
    size_t n = in.size();
    uint64_t step = n / target;
    if (step < 1) step = 1;
    out.reserve(target);
    for (size_t i = 0; i < n && out.size() < target; i += step) out.push_back(in[i]);
    return out;
}

static bool ptLess(const Pt& a, const Pt& b) {
    if (a.x != b.x) return a.x < b.x;
    if (a.y != b.y) return a.y < b.y;
    return a.z < b.z;
}

struct Node {
    float mnx, mny, mnz, mxx, mxy, mxz;
    uint32_t depth;
    uint32_t child[8];
    std::vector<Pt> pts;
    uint32_t lodCount;
    uint32_t offset;
    uint32_t count;
};

// 进度回调: callback(percent, msg) 通过 Java 全局引用回调到 MainActivity (由 Java 传入 MethodID)
struct JProgress {
    JNIEnv* env;
    jobject obj;
    jmethodID mid; // void onBuildProgress(int pct, String msg)
};

static void pushProgress(const JProgress* p, int pct, const char* msg) {
    if (!p || !p->env || !p->obj || !p->mid) return;
    jstring js = p->env->NewStringUTF(msg ? msg : "");
    p->env->CallVoidMethod(p->obj, p->mid, (jint) pct, js);
    if (js) p->env->DeleteLocalRef(js);
}

} // namespace

// 手机本地建树: 读 pcd -> 八叉树 -> 写 index.bin + nodes.bin 到 outDir.
// 返回 true 成功. 进度通过 cb (Java 对象的方法 onBuildProgress(int,String)) 回调.
extern "C" JNIEXPORT jboolean JNICALL
Java_com_pcdreader_hardtest_MainActivity_nativeBuildLocal(JNIEnv* env, jclass,
        jstring jpcd, jstring joutDir, jint maxDepth, jint basePoints, jobject jcb) {
    const char* pcd = env->GetStringUTFChars(jpcd, nullptr);
    const char* outDir = env->GetStringUTFChars(joutDir, nullptr);
    std::string pcdPath(pcd), outPath(outDir);
    env->ReleaseStringUTFChars(jpcd, pcd);
    env->ReleaseStringUTFChars(joutDir, outDir);

    JProgress prog{nullptr, nullptr, nullptr};
    if (jcb) {
        jclass cls = env->GetObjectClass(jcb);
        jmethodID mid = env->GetMethodID(cls, "onBuildProgress", "(ILjava/lang/String;)V");
        if (mid) { prog.env = env; prog.obj = jcb; prog.mid = mid; }
    }
    auto t0 = std::chrono::steady_clock::now();
    pushProgress(&prog, 1, "读取点云…");
    std::vector<Pt> pts;
    if (!readPcd(pcdPath.c_str(), pts)) { LBLOGI("readPcd failed"); return JNI_FALSE; }
    size_t n = pts.size();
    LBLOGI("读取 %zu 点, %.1fs", n, std::chrono::duration<double>(std::chrono::steady_clock::now() - t0).count());
    if (n == 0) return JNI_FALSE;
    pushProgress(&prog, 30, "建八叉树…");
    float mnx = 1e30f, mny = 1e30f, mnz = 1e30f, mxx = -1e30f, mxy = -1e30f, mxz = -1e30f;
    for (auto& p : pts) { mnx = std::min(mnx, p.x); mxx = std::max(mxx, p.x); mny = std::min(mny, p.y); mxy = std::max(mxy, p.y); mnz = std::min(mnz, p.z); mxz = std::max(mxz, p.z); }

    std::vector<Node> nodes;
    nodes.reserve(1024);
    auto makeNode = [&](float x0, float x1, float y0, float y1, float z0, float z1, uint32_t depth) -> int {
        int idx = (int) nodes.size();
        Node nd; nd.mnx = x0; nd.mxx = x1; nd.mny = y0; nd.mxy = y1; nd.mnz = z0; nd.mxz = z1; nd.depth = depth;
        for (int i = 0; i < 8; i++) nd.child[i] = 0xFFFFFFFFu;
        nd.lodCount = 0; nd.offset = 0; nd.count = 0;
        nodes.push_back(std::move(nd));
        return idx;
    };
    int root = makeNode(mnx, mxx, mny, mxy, mnz, mxz, 0);
    {
        const float gs = 2.0f;
        std::unordered_map<long long, uint32_t> cellCnt;
        cellCnt.reserve(n / 4);
        auto cellKey = [&](float x, float y, float z) -> long long {
            long long ix = (long long) std::floor(x / gs), iy = (long long) std::floor(y / gs), iz = (long long) std::floor(z / gs);
            return (ix * 73856093LL) ^ (iy * 19349663LL) ^ (iz * 83492791LL);
        };
        for (auto& v : pts) cellCnt[cellKey(v.x, v.y, v.z)]++;
        nodes[root].pts.reserve(n);
        for (auto& v : pts) {
            float dens = std::min(1.0f, std::log2((float) cellCnt[cellKey(v.x, v.y, v.z)] + 1.0f) / 8.0f);
            nodes[root].pts.push_back({v.x, v.y, v.z, colorFor((v.z - mnz) / std::max(1e-3f, mxz - mnz), dens)});
        }
        cellCnt.clear();
        std::unordered_map<long long, uint32_t>().swap(cellCnt);
    }
    std::vector<Pt>().swap(pts);   // 释放原始点 (已复制进 root)

    std::vector<int> stack; stack.push_back(root);
    int leafNodes = 0;
    while (!stack.empty()) {
        int ni = stack.back(); stack.pop_back();
        Node& nd = nodes[ni];
        if ((int) nd.pts.size() <= basePoints || (int) nd.depth >= maxDepth) {
            if (!nd.pts.empty()) leafNodes++;
            continue;
        }
        float cx = (nd.mnx + nd.mxx) * 0.5f, cy = (nd.mny + nd.mxy) * 0.5f, cz = (nd.mnz + nd.mxz) * 0.5f;
        std::vector<Pt> buckets[8];
        for (auto& p : nd.pts) buckets[octantOf(p.x, p.y, p.z, cx, cy, cz)].push_back(p);
        for (int o = 0; o < 8; o++) {
            if (buckets[o].empty()) continue;
            float x0 = nd.mnx + ((o & 4) ? (nd.mxx - nd.mnx) * 0.5f : 0);
            float x1 = nd.mnx + ((o & 4) ? (nd.mxx - nd.mnx) : (nd.mxx - nd.mnx) * 0.5f);
            float y0 = nd.mny + ((o & 2) ? (nd.mxy - nd.mny) * 0.5f : 0);
            float y1 = nd.mny + ((o & 2) ? (nd.mxy - nd.mny) : (nd.mxy - nd.mny) * 0.5f);
            float z0 = nd.mnz + ((o & 1) ? (nd.mxz - nd.mnz) * 0.5f : 0);
            float z1 = nd.mnz + ((o & 1) ? (nd.mxz - nd.mnz) : (nd.mxz - nd.mnz) * 0.5f);
            int ci = makeNode(x0, x1, y0, y1, z0, z1, nd.depth + 1);
            nodes[ci].pts = std::move(buckets[o]);
            nodes[ni].child[o] = (uint32_t) ci;
            stack.push_back(ci);
        }
        // 父节点保留 1/8 抽稀代表点
        std::sort(nd.pts.begin(), nd.pts.end(), ptLess);
        nd.pts = subsample(nd.pts, std::max<size_t>(256, nd.pts.size() / 8));
    }
    LBLOGI("八叉树: %zu 节点 (叶 %d), 深度 %d", nodes.size(), leafNodes, maxDepth);
    pushProgress(&prog, 70, "写八叉树索引…");

    // 确保输出目录存在 (native 线程里目录可能被提前清掉, 或首次创建失败)
    mkdir(outPath.c_str(), 0700);
    struct stat st{};
    if (stat(outPath.c_str(), &st) != 0 || !S_ISDIR(st.st_mode)) {
        LBLOGI("输出目录不存在: %s errno=%d", outPath.c_str(), errno);
        return JNI_FALSE;
    }
    std::string binPath = outPath + "/nodes.bin";
    std::string idxPath = outPath + "/index.bin";
    FILE* fb = fopen(binPath.c_str(), "wb");
    if (!fb) { LBLOGI("无法写 %s errno=%d (%s)", binPath.c_str(), errno, strerror(errno)); return JNI_FALSE; }
    static uint8_t fbuf[1 << 20];
    setvbuf(fb, (char*) fbuf, _IOFBF, sizeof fbuf);
    const uint32_t MAXLOD = 6;
    uint64_t offset = 0;
    int lastPct = -1;
    for (auto& nd : nodes) {
        std::sort(nd.pts.begin(), nd.pts.end(), ptLess);
        nd.count = (uint32_t) nd.pts.size();
        nd.lodCount = 0;
        if (nd.count > 0) {
            uint32_t lc = 1;
            while (lc < MAXLOD && (nd.count >> lc) >= 1) lc++;
            nd.lodCount = lc;
        }
        nd.offset = (uint32_t) offset;
        float sx = (nd.mxx - nd.mnx) > 1e-4f ? (nd.mxx - nd.mnx) : 1e-4f;
        float sy = (nd.mxy - nd.mny) > 1e-4f ? (nd.mxy - nd.mny) : 1e-4f;
        float sz = (nd.mxz - nd.mnz) > 1e-4f ? (nd.mxz - nd.mnz) : 1e-4f;
        auto enc = [&](const Pt& p) -> uint64_t {
            uint32_t dx = (uint32_t) clampf((p.x - nd.mnx) / sx * 65535.0f + 0.5f, 0, 65535);
            uint32_t dy = (uint32_t) clampf((p.y - nd.mny) / sy * 65535.0f + 0.5f, 0, 65535);
            uint32_t dz = (uint32_t) clampf((p.z - nd.mnz) / sz * 65535.0f + 0.5f, 0, 65535);
            return ((uint64_t) dx << 48) | ((uint64_t) dy << 32) | ((uint64_t) dz << 16) | p.rgb;
        };
        for (auto& p : nd.pts) { uint64_t e = enc(p); fwrite(&e, 8, 1, fb); offset += 8; }
        for (uint32_t l = 1; l < nd.lodCount; l++) {
            uint32_t target = nd.count >> l; if (target < 1) target = 1;
            uint32_t step = std::max(1u, nd.count / target);
            uint32_t written = 0;
            for (uint32_t i = 0; i < nd.count && written < target; i += step) {
                uint64_t e = enc(nd.pts[i]); fwrite(&e, 8, 1, fb); offset += 8; written++;
            }
        }
        int pct = 70 + (int) (offset * 20 / std::max<uint64_t>(1, (uint64_t) n * 8));
        if (pct != lastPct) { lastPct = pct; pushProgress(&prog, std::min(90, pct), "写入 nodes.bin…"); }
    }
    fclose(fb);

    FILE* fi = fopen(idxPath.c_str(), "wb");
    if (!fi) { LBLOGI("无法写 %s errno=%d (%s)", idxPath.c_str(), errno, strerror(errno)); return JNI_FALSE; }
    {
        char magic[4] = {'O', 'C', 'T', '2'};
        fwrite(magic, 1, 4, fi);
        uint32_t ver = 1, lc = MAXLOD;
        fwrite(&ver, 4, 1, fi);
        float bb[6] = {mnx, mny, mnz, mxx, mxy, mxz};
        fwrite(bb, 4, 6, fi);
        fwrite(&lc, 4, 1, fi);
        uint32_t nc = (uint32_t) nodes.size();
        fwrite(&nc, 4, 1, fi);
        for (auto& nd : nodes) {
            float bb2[6] = {nd.mnx, nd.mny, nd.mnz, nd.mxx, nd.mxy, nd.mxz};
            fwrite(bb2, 4, 6, fi);
            fwrite(&nd.depth, 4, 1, fi);
            fwrite(nd.child, 4, 8, fi);
            fwrite(&nd.offset, 4, 1, fi);
            fwrite(&nd.count, 4, 1, fi);
            fwrite(&nd.lodCount, 4, 1, fi);
        }
    }
    fclose(fi);
    double secs = std::chrono::duration<double>(std::chrono::steady_clock::now() - t0).count();
    LBLOGI("完成: 节点 %zu, nodes.bin %.1fMB, %.1fs", nodes.size(), (double) offset / 1048576.0, secs);
    pushProgress(&prog, 92, "加载索引…");
    return JNI_TRUE;
}
