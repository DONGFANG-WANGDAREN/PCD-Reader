// local_pcdi.cpp — PCD1 手机本地体素索引构建器 (浏览器/安卓通用算法, 另见 server/pcdi_build.js)
// 移植自 server/pcd_index.cpp: 读 pcd -> 3 级体素网格 + 每体素 K 点(抖动团) -> PCDI 二进制
#include <cstdio>
#include <cstdint>
#include <cstring>
#include <cstdlib>
#include <cmath>
#include <vector>
#include <string>
#include <algorithm>
#include <jni.h>
#include <android/log.h>

#define PITAG "LocalPcdi"
#define PILOGI(...) __android_log_print(ANDROID_LOG_INFO, PITAG, __VA_ARGS__)

namespace {

#pragma pack(push, 1)
struct Header {
    char magic[4];
    uint32_t version;
    uint32_t cellCount;
    float minX, minY, minZ, maxX, maxY, maxZ;
    uint32_t cellMm;
    uint32_t levelCount;
    uint64_t totalPoints;
};
struct LevelMeta {
    uint32_t cellMm;
    uint32_t nx, ny, nz;
    uint32_t nodeCount;
    float flatColor;
    float reserved;
};
struct NodePacked {
    int16_t dx, dy, dz;
    uint16_t rgb565;
    uint16_t flags;
};
#pragma pack(pop)

static inline uint16_t to565(uint8_t r, uint8_t g, uint8_t b) {
    return (uint16_t)(((r >> 3) << 11) | ((g >> 2) << 5) | (b >> 3));
}
static inline uint8_t clamp8(float v) { v = v < 0 ? 0 : (v > 255 ? 255 : v); return (uint8_t)(v + 0.5f); }

static std::vector<std::string> splitWs(const std::string& s) {
    std::vector<std::string> out; std::string tmp;
    for (char c : s) {
        if (c == ' ' || c == '\t' || c == '\n' || c == '\r') { if (!tmp.empty()) { out.push_back(tmp); tmp.clear(); } }
        else tmp += c;
    }
    if (!tmp.empty()) out.push_back(tmp);
    return out;
}

static uint64_t nextPow2(uint64_t v) { uint64_t p = 16; while (p < v) p <<= 1; return p; }

static bool readPcd(const char* path, std::vector<float>& xyz, uint64_t& total) {
    FILE* f = fopen(path, "rb");
    if (!f) { PILOGI("无法打开 %s", path); return false; }
    char line[2048];
    uint64_t points = 0, offset = 0;
    std::string fields, types, sizes, counts, mode;
    while (fgets(line, sizeof(line), f)) {
        offset += strlen(line);
        std::string s(line);
        auto starts = [&](const char* k) { return s.rfind(k, 0) == 0; };
        if (starts("FIELDS")) fields = s.substr(7);
        else if (starts("SIZE")) sizes = s.substr(5);
        else if (starts("TYPE")) types = s.substr(5);
        else if (starts("COUNT")) counts = s.substr(6);
        else if (starts("POINTS")) points = strtoull(s.c_str() + 7, nullptr, 10);
        else if (starts("DATA")) { mode = s.substr(5); break; }
    }
    while (!mode.empty() && (mode.back() == '\n' || mode.back() == '\r' || mode.back() == ' ')) mode.pop_back();
    auto fnames = splitWs(fields), fszs = splitWs(sizes), ftys = splitWs(types), fcnts = splitWs(counts);
    if (fnames.empty()) { fclose(f); return false; }
    int ix = -1, iy = -1, iz = -1, stride = 0;
    struct Field { int off; int size; char type; int count; };
    std::vector<Field> fs;
    for (size_t i = 0; i < fnames.size(); i++) {
        int sz = i < fszs.size() ? atoi(fszs[i].c_str()) : 4;
        int cn = i < fcnts.size() ? atoi(fcnts[i].c_str()) : 1;
        char ty = i < ftys.size() ? ftys[i][0] : 'F';
        if (fnames[i] == "x" && ix < 0) ix = stride;
        if (fnames[i] == "y" && iy < 0) iy = stride;
        if (fnames[i] == "z" && iz < 0) iz = stride;
        fs.push_back({stride, sz, ty, cn});
        stride += sz * cn;
    }
    if (ix < 0 || iy < 0 || iz < 0) { fclose(f); return false; }
    auto getField = [&](const uint8_t* base, int off, int sz, char ty, int cn) -> float {
        if (cn <= 0) return NAN;
        if (ty == 'F') {
            if (sz == 4) { float v; memcpy(&v, base + off, 4); return v; }
            if (sz == 8) { double v; memcpy(&v, base + off, 8); return (float)v; }
        } else if (ty == 'I') {
            if (sz == 1) return (float)*(int8_t*)(base + off);
            if (sz == 2) { int16_t v; memcpy(&v, base + off, 2); return (float)v; }
            if (sz == 4) { int32_t v; memcpy(&v, base + off, 4); return (float)v; }
        } else if (ty == 'U') {
            if (sz == 1) return (float)*(uint8_t*)(base + off);
            if (sz == 2) { uint16_t v; memcpy(&v, base + off, 2); return (float)v; }
            if (sz == 4) { uint32_t v; memcpy(&v, base + off, 4); return (float)v; }
        }
        return NAN;
    };
    xyz.clear(); total = 0;
    if (mode.rfind("binary", 0) == 0) {
        fseek(f, 0, SEEK_END); long fsz = ftell(f);
        uint64_t need = offset + points * (uint64_t)stride;
        if (need > (uint64_t)fsz) {
            if (fsz <= (long)offset) { fclose(f); return false; }
            points = ((uint64_t)fsz - offset) / (uint64_t)stride;
        }
        fseek(f, (long)offset, SEEK_SET);
        xyz.resize(points * 3);
        const uint64_t CH = 1 << 16;
        std::vector<uint8_t> buf(CH * stride);
        uint64_t done = 0;
        while (done < points) {
            uint64_t m = std::min<uint64_t>(CH, points - done);
            if (fread(buf.data(), stride, m, f) != (size_t)m) break;
            for (uint64_t i = 0; i < m; i++) {
                const uint8_t* p = buf.data() + i * stride;
                float x = NAN, y = NAN, z = NAN;
                for (auto& fd : fs) {
                    if (fd.off == ix) x = getField(p, fd.off, fd.size, fd.type, fd.count);
                    if (fd.off == iy) y = getField(p, fd.off, fd.size, fd.type, fd.count);
                    if (fd.off == iz) z = getField(p, fd.off, fd.size, fd.type, fd.count);
                }
                if (!std::isfinite(x) || !std::isfinite(y) || !std::isfinite(z)) { x = y = z = NAN; }
                else total++;
                xyz[(done + i) * 3 + 0] = x; xyz[(done + i) * 3 + 1] = y; xyz[(done + i) * 3 + 2] = z;
            }
            done += m;
        }
    } else if (mode == "ascii") {
        fseek(f, (long)offset, SEEK_SET);
        xyz.reserve(points * 3);
        char lbuf[8192];
        uint64_t got = 0;
        while (fgets(lbuf, sizeof(lbuf), f) && got < points) {
            auto toks = splitWs(lbuf);
            if (toks.empty()) continue;
            int tokBase = 0; float x = NAN, y = NAN, z = NAN;
            for (size_t i = 0; i < fs.size(); i++) {
                int cnt = fs[i].count;
                if (fs[i].off == ix) x = (float)atof(toks[tokBase].c_str());
                if (fs[i].off == iy) y = (float)atof(toks[tokBase].c_str());
                if (fs[i].off == iz) z = (float)atof(toks[tokBase].c_str());
                tokBase += cnt;
            }
            if (!std::isfinite(x) || !std::isfinite(y) || !std::isfinite(z)) { x = y = z = NAN; }
            else total++;
            xyz.push_back(x); xyz.push_back(y); xyz.push_back(z);
            got++;
        }
    } else { fclose(f); return false; }
    fclose(f);
    return true;
}

struct VoxelMap {
    std::vector<int64_t> keys; std::vector<int32_t> vals; std::vector<uint8_t> used;
    size_t mask = 0, usedCount = 0;
    void init(uint64_t expected) {
        uint64_t cap = nextPow2(std::max<uint64_t>(expected * 2, 1024));
        keys.assign(cap, 0); vals.assign(cap, 0); used.assign(cap, 0);
        mask = cap - 1; usedCount = 0;
    }
    void grow() {
        size_t oldCap = used.size();
        std::vector<int64_t> ok = std::move(keys); std::vector<int32_t> ov = std::move(vals); std::vector<uint8_t> ou = std::move(used);
        size_t newCap = oldCap * 2;
        keys.assign(newCap, 0); vals.assign(newCap, 0); used.assign(newCap, 0);
        mask = newCap - 1;
        for (size_t i = 0; i < oldCap; i++) {
            if (!ou[i]) continue;
            size_t j = h64(ok[i]) & mask;
            while (used[j]) j = (j + 1) & mask;
            used[j] = 1; keys[j] = ok[i]; vals[j] = ov[i];
        }
    }
    static inline uint64_t h64(int64_t k) {
        uint64_t x = (uint64_t)k;
        x ^= x >> 33; x *= 0xff51afd7ed558ccdULL; x ^= x >> 33; x *= 0xc4ceb9fe1a85ec53ULL; x ^= x >> 33;
        return x;
    }
    inline bool get(int64_t k, int32_t& v) const {
        size_t i = h64(k) & mask;
        while (used[i]) { if (keys[i] == k) { v = vals[i]; return true; } i = (i + 1) & mask; }
        return false;
    }
    inline void put(int64_t k, int32_t v) {
        if ((usedCount + 1) * 10 > used.size() * 6) grow();
        size_t i = h64(k) & mask;
        while (used[i]) { if (keys[i] == k) { vals[i] = v; return; } i = (i + 1) & mask; }
        used[i] = 1; keys[i] = k; vals[i] = v; usedCount++;
    }
};
static inline int64_t packKey(int64_t x, int64_t y, int64_t z) {
    return ((x & 0x1FFFFF) << 42) | ((y & 0x1FFFFF) << 21) | (z & 0x1FFFFF);
}
struct Accum { double sx, sy, sz; uint32_t count; };
struct PcdiTmp { int dx, dy, dz; };

} // namespace

// 本地建 PCDI: 读 pcd -> 体素 3 级 -> 写 output.pcdi. 返回 true 成功.
extern "C" JNIEXPORT jboolean JNICALL
Java_com_pcdreader_viewer_MainActivity_nativeBuildPcdiLocal(JNIEnv* env, jclass,
        jstring jin, jstring jout) {
    const char* inC = env->GetStringUTFChars(jin, nullptr);
    const char* outC = env->GetStringUTFChars(jout, nullptr);
    std::string inPath(inC), outPath(outC);
    env->ReleaseStringUTFChars(jin, inC);
    env->ReleaseStringUTFChars(jout, outC);

    std::vector<float> xyz;
    uint64_t total = 0;
    if (!readPcd(inPath.c_str(), xyz, total)) { PILOGI("readPcd failed"); return JNI_FALSE; }
    size_t n = xyz.size() / 3;
    if (n == 0) return JNI_FALSE;
    float minX = 1e30f, minY = 1e30f, minZ = 1e30f, maxX = -1e30f, maxY = -1e30f, maxZ = -1e30f;
    for (size_t i = 0; i < n; i++) {
        float x = xyz[i * 3], y = xyz[i * 3 + 1], z = xyz[i * 3 + 2];
        if (std::isnan(x)) continue;
        if (x < minX) minX = x; if (x > maxX) maxX = x;
        if (y < minY) minY = y; if (y > maxY) maxY = y;
        if (z < minZ) minZ = z; if (z > maxZ) maxZ = z;
    }
    uint32_t baseMm = 1200;
    const uint32_t LEVELS = 3;
    const int levelOrder[LEVELS] = {2, 1, 0};
    LevelMeta metas[LEVELS];
    std::vector<uint16_t> levelGrids[LEVELS];
    std::vector<NodePacked> levelNodes[LEVELS];
    const int Klist[3] = {2, 3, 5};
    for (uint32_t l = 0; l < LEVELS; l++) {
        const int K = Klist[l];
        uint32_t cell = baseMm << l;
        uint32_t nx = (uint32_t)std::floor((maxX - minX) * 1000.0f / cell) + 1;
        uint32_t ny = (uint32_t)std::floor((maxY - minY) * 1000.0f / cell) + 1;
        uint32_t nz = (uint32_t)std::floor((maxZ - minZ) * 1000.0f / cell) + 1;
        uint64_t gridN = (uint64_t)nx * ny * nz;
        VoxelMap occ; occ.init(nextPow2(1 << 16));
        struct Slot { int64_t key; int32_t idx; };
        std::vector<Slot> slots; slots.reserve(1 << 16);
        std::vector<Accum> accs;
        auto addPoint = [&](float x, float y, float z) {
            int64_t vx = (int64_t)std::floor((x - minX) * 1000.0f / (float)cell);
            int64_t vy = (int64_t)std::floor((y - minY) * 1000.0f / (float)cell);
            int64_t vz = (int64_t)std::floor((z - minZ) * 1000.0f / (float)cell);
            if (vx < 0 || vy < 0 || vz < 0 || vx >= (int64_t)nx || vy >= (int64_t)ny || vz >= (int64_t)nz) return;
            int64_t key = packKey(vx, vy, vz);
            int32_t ci;
            if (!occ.get(key, ci)) {
                ci = (int32_t)slots.size();
                slots.push_back({key, ci});
                accs.push_back({x, y, z, 1});
                occ.put(key, ci);
            } else { Accum& a = accs[ci]; a.sx += x; a.sy += y; a.sz += z; a.count++; }
        };
        for (size_t i = 0; i < n; i++) {
            float x = xyz[i * 3], y = xyz[i * 3 + 1], z = xyz[i * 3 + 2];
            if (std::isnan(x)) continue;
            addPoint(x, y, z);
        }
        uint32_t nodesOut = (uint32_t)accs.size();
        if (nodesOut > 65534u) { PILOGI("体素过多 %u > 65534", nodesOut); return JNI_FALSE; }
        std::vector<uint16_t> grid(gridN, (uint16_t)0xFFFF);
        std::vector<NodePacked> nodes; nodes.reserve(accs.size() * 5);
        std::vector<int32_t> order(slots.size());
        for (size_t i = 0; i < order.size(); i++) order[i] = (int32_t)i;
        std::sort(order.begin(), order.end(), [&](int32_t a, int32_t b) { return slots[a].key < slots[b].key; });
        uint32_t mainCount = 0;
        for (int32_t oi : order) {
            int64_t key = slots[oi].key; int32_t ci = slots[oi].idx;
            int64_t vx = (key >> 42) & 0x1FFFFF, vy = (key >> 21) & 0x1FFFFF, vz = key & 0x1FFFFF;
            uint64_t g = (uint64_t)vx + (uint64_t)nx * ((uint64_t)vy + (uint64_t)ny * (uint64_t)vz);
            const Accum& a = accs[ci];
            float cx = (float)(a.sx / a.count), cy = (float)(a.sy / a.count), cz = (float)(a.sz / a.count);
            float ox = minX + (float)vx * cell / 1000.0f, oy = minY + (float)vy * cell / 1000.0f, oz = minZ + (float)vz * cell / 1000.0f;
            int dx = std::max(0, std::min((int)cell, (int)std::lround((cx - ox) * 1000.0f)));
            int dy = std::max(0, std::min((int)cell, (int)std::lround((cy - oy) * 1000.0f)));
            int dz = std::max(0, std::min((int)cell, (int)std::lround((cz - oz) * 1000.0f)));
            float h = (cz - minZ) / std::max(1e-3f, maxZ - minZ);
            float dens = std::min(1.0f, std::log2((float)a.count + 1.0f) / 8.0f);
            float w = std::min(1.0f, std::max(0.0f, (h - 0.08f) / 0.5f));
            float r = 250 - 4 * w, gg = 244 - (244 - 188) * w, b = 228 - (228 - 30) * w;
            float br = 0.56f + 0.44f * dens;
            float jr = (float)cell * 0.30f;
            std::vector<PcdiTmp> tmpPts(K);
            tmpPts[0] = {dx, dy, dz};
            uint32_t seedH = (uint32_t)(vx * 73856093u ^ vy * 19349663u ^ vz * 83492791u);
            for (int k = 1; k < K; k++) {
                float t = (float)(k - 1) / (float)std::max(1, K - 2) * 6.28318f + (float)(seedH % 360) * 0.01745f;
                float rr = jr * (l == 2 ? 1.0f : 0.6f) * (0.55f + 0.45f * ((seedH >> (k * 3)) & 7) / 7.0f);
                int jx = std::max(0, std::min((int)cell, dx + (int)std::lround(std::cos(t) * rr)));
                int jy = std::max(0, std::min((int)cell, dy + (int)std::lround(std::sin(t) * rr)));
                int jz = std::max(0, std::min((int)cell, dz + (int)std::lround(std::sin(t * 2.3f) * rr * 0.6f)));
                tmpPts[k] = {jx, jy, jz};
            }
            uint16_t mainIdx = (uint16_t)(mainCount++);
            grid[g] = mainIdx;
            for (int k = 0; k < K; k++) {
                NodePacked nd;
                nd.dx = (int16_t)tmpPts[k].dx; nd.dy = (int16_t)tmpPts[k].dy; nd.dz = (int16_t)tmpPts[k].dz;
                nd.rgb565 = to565(clamp8(r * br), clamp8(gg * br), clamp8(b * br));
                nd.flags = 0;
                nodes.push_back(nd);
            }
        }
        metas[l] = {cell, nx, ny, nz, (uint32_t)nodes.size(), 0.0f, (float)K};
        levelGrids[l] = std::move(grid);
        levelNodes[l] = std::move(nodes);
    }
    FILE* out = fopen(outPath.c_str(), "wb");
    if (!out) { PILOGI("无法写 %s", outPath.c_str()); return JNI_FALSE; }
    Header h; memset(&h, 0, sizeof(h));
    memcpy(h.magic, "PCDI", 4);
    h.version = 1; h.cellCount = 6;
    h.minX = minX; h.minY = minY; h.minZ = minZ; h.maxX = maxX; h.maxY = maxY; h.maxZ = maxZ;
    h.cellMm = baseMm; h.totalPoints = total; h.levelCount = LEVELS;
    fwrite(&h, sizeof(h), 1, out);
    LevelMeta ordered[LEVELS];
    for (uint32_t i = 0; i < LEVELS; i++) ordered[i] = metas[levelOrder[i]];
    fwrite(ordered, sizeof(LevelMeta), LEVELS, out);
    uint32_t csum = 0;
    auto mix = [&](const void* p, size_t bytes) {
        const uint8_t* b = (const uint8_t*)p; uint32_t x = csum;
        for (size_t i = 0; i < bytes; i++) x = (x * 31u) ^ b[i];
        csum = x;
    };
    for (uint32_t i = 0; i < LEVELS; i++) {
        int l = levelOrder[i];
        fwrite(levelGrids[l].data(), 2, levelGrids[l].size(), out);
        mix(levelGrids[l].data(), levelGrids[l].size() * 2);
        fwrite(levelNodes[l].data(), sizeof(NodePacked), levelNodes[l].size(), out);
        mix(levelNodes[l].data(), levelNodes[l].size() * sizeof(NodePacked));
    }
    fwrite(&csum, 4, 1, out);
    fclose(out);
    PILOGI("完成: 点 %zu\n", n);
    return JNI_TRUE;
}
