// pcd_index: 把大 PCD 转成手机端直接可用的多级 LOD 体素索引 (.pcdi)
// 用法: pcd_index <input.pcd> <output.pcdi>
//
// 输出格式 (小端):
//   char[4]  magic  "PCDI"
//   u32      version = 1
//   u32      cellCount = 6           // 包围盒 6 面平面(浮点)
//   f32      minX,minY,minZ,maxX,maxY,maxZ
//   u32      cellMm                  // 基准体素 250mm
//   u64      totalPoints
//   u32      levelCount
//   LevelMeta[levelCount] (44 字节):
//     u32 cellMm; u32 nx, ny, nz; u32 nodeCount; f32 flatColor; f32 reserved
//   u16   grid[nx*ny*nz]             // 0xFFFF 空, 否则 node 下标(每级 node <= 65534)
//   NodePacked[nodeCount] (10 字节): i16 dx,dy,dz(毫米, 相对体素最小角, 0..cell) ; u16 rgb565 ; u16 flags
//   u32 checksum (所有 grid/node 数据的异或)
//
// 点坐标 = 体素最小角 + (dx,dy,dz)/1000。每级独立, 由大到小排列 (LOD3 最粗)。

#include <cstdio>
#include <cstdint>
#include <cstring>
#include <cstdlib>
#include <cmath>
#include <vector>
#include <string>
#include <algorithm>
#include <chrono>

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
static inline uint8_t clamp8(float v) {
    v = v < 0 ? 0 : (v > 255 ? 255 : v);
    return (uint8_t)(v + 0.5f);
}

static std::vector<std::string> splitWs(const std::string& s) {
    std::vector<std::string> out;
    std::string tmp;
    for (char c : s) {
        if (c == ' ' || c == '\t' || c == '\n' || c == '\r') {
            if (!tmp.empty()) { out.push_back(tmp); tmp.clear(); }
        } else tmp += c;
    }
    if (!tmp.empty()) out.push_back(tmp);
    return out;
}

static uint64_t nextPow2(uint64_t v) { uint64_t p = 16; while (p < v) p <<= 1; return p; }

// 读取 PCD 全部点为 xyz 扁平数组。支持 binary 与 ascii。
static bool readPcd(const char* path, std::vector<float>& xyz, uint64_t& total) {
    FILE* f = fopen(path, "rb");
    if (!f) { fprintf(stderr, "无法打开 %s\n", path); return false; }
    char line[2048];
    uint64_t points = 0, offset = 0;
    std::string fields, types, sizes, counts;
    std::string mode;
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
    auto fnames = splitWs(fields);
    auto fszs = splitWs(sizes);
    auto ftys = splitWs(types);
    auto fcnts = splitWs(counts);
    if (fnames.empty()) { fprintf(stderr, "PCD 头无 FIELDS\n"); fclose(f); return false; }

    int ix = -1, iy = -1, iz = -1;
    int stride = 0;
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
    if (ix < 0 || iy < 0 || iz < 0) { fprintf(stderr, "PCD 缺少 x/y/z\n"); fclose(f); return false; }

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

    xyz.clear();
    total = 0;
    if (mode.rfind("binary", 0) == 0) {
        fseek(f, 0, SEEK_END);
        long fsz = ftell(f);
        uint64_t need = offset + points * (uint64_t)stride;
        if (need > (uint64_t)fsz) {
            if (fsz <= (long)offset) { fprintf(stderr, "文件无数据\n"); fclose(f); return false; }
            fprintf(stderr, "警告: 文件被截断, 按实际大小读取\n");
            points = ((uint64_t)fsz - offset) / (uint64_t)stride;
        }
        fseek(f, (long)offset, SEEK_SET);
        xyz.resize(points * 3);
        const uint64_t CH = 1 << 16;
        std::vector<uint8_t> buf(CH * stride);
        uint64_t done = 0;
        while (done < points) {
            uint64_t m = std::min<uint64_t>(CH, points - done);
            if (fread(buf.data(), stride, m, f) != (size_t)m) { fprintf(stderr, "读取失败\n"); fclose(f); return false; }
            for (uint64_t i = 0; i < m; i++) {
                const uint8_t* p = buf.data() + i * stride;
                float x = getField(p, ix, fs[0].size, 'F', 1);
                float y = getField(p, iy, fs[0].size, 'F', 1);
                float z = getField(p, iz, fs[0].size, 'F', 1);
                // 通用: 根据实际字段属性读出
                for (auto& fd : fs) {
                    if (fd.off == ix) x = getField(p, fd.off, fd.size, fd.type, fd.count);
                    if (fd.off == iy) y = getField(p, fd.off, fd.size, fd.type, fd.count);
                    if (fd.off == iz) z = getField(p, fd.off, fd.size, fd.type, fd.count);
                }
                if (!std::isfinite(x) || !std::isfinite(y) || !std::isfinite(z)) { x = y = z = NAN; }
                else total++;
                xyz[(done + i) * 3 + 0] = x;
                xyz[(done + i) * 3 + 1] = y;
                xyz[(done + i) * 3 + 2] = z;
            }
            done += m;
        }
    } else if (mode == "ascii") {
        fseek(f, (long)offset, SEEK_SET);
        xyz.reserve(points * 3);
        std::vector<int> order; // 每个字段的 token 下标
        {
            int tok = 0;
            for (auto& fd : fs) { order.push_back(tok); tok += fd.count; }
        }
        (void)order;
        char lbuf[8192];
        uint64_t got = 0;
        while (fgets(lbuf, sizeof(lbuf), f) && got < points) {
            auto toks = splitWs(lbuf);
            if (toks.empty()) continue;
            // 字段位置: 逐字段累加 count
            int tokBase = 0;
            float x = NAN, y = NAN, z = NAN;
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
    } else {
        fprintf(stderr, "不支持的 DATA 模式: %s\n", mode.c_str());
        fclose(f);
        return false;
    }
    (void)total;
    fclose(f);
    return true;
}

struct VoxelMap {
    std::vector<int64_t> keys;
    std::vector<int32_t> vals;
    std::vector<uint8_t> used;
    size_t mask = 0;
    size_t usedCount = 0;
    void init(uint64_t expected) {
        uint64_t cap = nextPow2(std::max<uint64_t>(expected * 2, 1024));
        keys.assign(cap, 0);
        vals.assign(cap, 0);
        used.assign(cap, 0);
        mask = cap - 1;
        usedCount = 0;
    }
    // 扩容(负载 > 0.65), 保持 O(1) 均摊
    void grow() {
        size_t oldCap = used.size();
        std::vector<int64_t> ok = std::move(keys);
        std::vector<int32_t> ov = std::move(vals);
        std::vector<uint8_t> ou = std::move(used);
        size_t newCap = oldCap * 2;
        keys.assign(newCap, 0);
        vals.assign(newCap, 0);
        used.assign(newCap, 0);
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

int main(int argc, char** argv) {
    if (argc < 3) { fprintf(stderr, "用法: %s <input.pcd> <output.pcdi>\n", argv[0]); return 2; }
    auto t0 = std::chrono::steady_clock::now();
    std::vector<float> xyz;
    uint64_t total = 0;
    if (!readPcd(argv[1], xyz, total)) return 1;
    size_t n = xyz.size() / 3;
    auto now = [&]() { return std::chrono::duration<double>(std::chrono::steady_clock::now() - t0).count(); };
    fprintf(stderr, "读取 %zu 点 (有效 %llu), 用时 %.1fs\n", n, (unsigned long long)total, now());

    float minX = 1e30f, minY = 1e30f, minZ = 1e30f, maxX = -1e30f, maxY = -1e30f, maxZ = -1e30f;
    for (size_t i = 0; i < n; i++) {
        float x = xyz[i*3], y = xyz[i*3+1], z = xyz[i*3+2];
        if (std::isnan(x)) continue;
        if (x < minX) minX = x; if (x > maxX) maxX = x;
        if (y < minY) minY = y; if (y > maxY) maxY = y;
        if (z < minZ) minZ = z; if (z > maxZ) maxZ = z;
    }
    fprintf(stderr, "包围盒: x[%.2f,%.2f] y[%.2f,%.2f] z[%.2f,%.2f]\n", minX, maxX, minY, maxY, minZ, maxZ);

    // 每级 node <= 65534 (u16 网格); 体素数按包围盒体积密度自适应选 LOD:
    // map.pcd (~200x240x54m) => LOD0=1000mm 66k, LOD1=2000mm 17k, LOD2=4000mm 4k
    // 每级 node <= 65534 (u16 网格); 体素数自适应选 LOD:
    // map.pcd 体素密度 ~6.5e-5/m3 => 1200mm 约 38.5k <= 65534
    // 可由第 3 个参数覆盖基准格 (mm)
    uint32_t baseMm = 1200;
    if (argc >= 4) baseMm = (uint32_t)atoi(argv[3]);
    const uint32_t LEVELS = 3;
    const int levelOrder[LEVELS] = {2, 1, 0}; // 从粗到细写入
    std::vector<LevelMeta> metas(LEVELS);
    std::vector<std::vector<uint16_t>> levelGrids(LEVELS);
    std::vector<std::vector<NodePacked>> levelNodes(LEVELS);

    for (uint32_t l = 0; l < LEVELS; l++) {
        // 本层每体素输出点数 K: 最细层 5, 中间 3, 最粗 2
        const int K = (l == 2) ? 5 : ((l == 1) ? 3 : 2);
        uint32_t cell = baseMm << l;
        uint32_t nx = (uint32_t)std::floor((maxX - minX) * 1000.0f / cell) + 1;
        uint32_t ny = (uint32_t)std::floor((maxY - minY) * 1000.0f / cell) + 1;
        uint32_t nz = (uint32_t)std::floor((maxZ - minZ) * 1000.0f / cell) + 1;
        uint64_t gridN = (uint64_t)nx * ny * nz;
        fprintf(stderr, "LOD%u cell=%umm grid=%ux%ux%u (%llu)\n", l, cell, nx, ny, nz, (unsigned long long)gridN);

        // 1) 用"已占用体素"哈希表只存非空体素(稀疏, 不随包围盒体积膨胀)
        //    第一遍: 找所有非空体素键; 第二遍: 累加坐标。
        VoxelMap occ;
        occ.init(nextPow2(1 << 16));
        struct Slot { int64_t key; int32_t idx; };
        std::vector<Slot> slots;
        slots.reserve(1 << 16);
        std::vector<Accum> accs;
        // 为降低两遍读数据, 这里仍是两遍: 第一遍建表, 第二遍累加(点数据在内存里, 很快)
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
            } else {
                Accum& a = accs[ci];
                a.sx += x; a.sy += y; a.sz += z; a.count++;
            }
        };
        for (size_t i = 0; i < n; i++) {
            float x = xyz[i*3], y = xyz[i*3+1], z = xyz[i*3+2];
            if (std::isnan(x)) continue;
            addPoint(x, y, z);
        }
        fprintf(stderr, "  体素 %zu (%.1fs)\n", accs.size(), now());

        // 2) 按体素坐标排序, 生成网格下标(网格 uint16: 0xFFFF=空), 只写非空 node
        uint32_t nodesOut = (uint32_t)accs.size();
        if (nodesOut > 65534u) { fprintf(stderr, "体素过多 %u > 65534, 无法用 u16 网格\n", nodesOut); return 1; }
        (void)nodesOut;
        std::vector<uint16_t> grid(gridN, (uint16_t)0xFFFF);
        std::vector<NodePacked> nodes;
        uint32_t mainCount = 0;
        nodes.reserve(accs.size() * 5);
        // 排序 key, 让 node 顺序与空间局部一致(便于压缩/缓存)
        std::vector<int32_t> order(slots.size());
        for (size_t i = 0; i < order.size(); i++) order[i] = (int32_t)i;
        std::sort(order.begin(), order.end(), [&](int32_t a, int32_t b) { return slots[a].key < slots[b].key; });
        for (int32_t oi : order) {
            int64_t key = slots[oi].key;
            int32_t ci = slots[oi].idx;
            int64_t vx = (key >> 42) & 0x1FFFFF;
            int64_t vy = (key >> 21) & 0x1FFFFF;
            int64_t vz = key & 0x1FFFFF;
            uint64_t g = (uint64_t)vx + (uint64_t)nx * ((uint64_t)vy + (uint64_t)ny * (uint64_t)vz);
            const Accum& a = accs[ci];
            float cx = (float)(a.sx / a.count), cy = (float)(a.sy / a.count), cz = (float)(a.sz / a.count);
            float ox = minX + (float)vx * cell / 1000.0f, oy = minY + (float)vy * cell / 1000.0f, oz = minZ + (float)vz * cell / 1000.0f;
            int dx = std::max(0, std::min((int)cell, (int)std::lround((cx - ox) * 1000.0f)));
            int dy = std::max(0, std::min((int)cell, (int)std::lround((cy - oy) * 1000.0f)));
            int dz = std::max(0, std::min((int)cell, (int)std::lround((cz - oz) * 1000.0f)));
            // 颜色: 白为主、黄为辅 (按高度从白到金黄过渡 + 密度亮度)
            //   h=0(低处) 亮白 #F2F4F8 -> h=0.5 浅黄 #FFE9A8 -> h=1(高处) 金黄 #FFC02E
            float h = (cz - minZ) / std::max(1e-3f, maxZ - minZ);
            float dens = std::min(1.0f, std::log2((float)a.count + 1.0f) / 8.0f);
            // 颜色: 白为主, 黄为辅. 用 "高度 + 密度" 共同决定:
            //   密集区域(地面/墙体) = 亮白/淡黄, 稀疏或较高处 = 金黄->琥珀
            float r, gg, b;
            {
                // 暖度因子 w: 0=白, 1=金黄. 低处(地面)偏米白, 高处(墙/树冠)偏金黄
                // 用 h 的 0~0.6 段从"暖白"快速过渡到"金黄", 确保高处明显是黄色
                float w = std::min(1.0f, std::max(0.0f, (h - 0.08f) / 0.5f));
                r = 250 - 4 * w;
                gg = 244 - (244 - 188) * w;
                b = 228 - (228 - 30) * w;
            }
            // 亮度: 密集处接近满亮(白), 稀疏处压暗(灰黄)形成层次
            float br = 0.56f + 0.44f * dens;
            // 抖动团簇: 每个体素输出 K 个点 (主点 + K-1 个围绕中心的抖动点),
            // 细看时呈点团而不是单个大方块。K 按 LOD: LOD0=2, LOD1=3, LOD2=5。
            // 做法: 网格仍指向 "主节点" 下标, 主节点之后紧跟 K-1 个副节点; 网格里所有指向的
            // 都是主节点下标(通过 grid 表存主节点起点)。flags 存 K-1 (0..15)。
            float jr = (float)cell * 0.30f; // 抖动半径(mm), 0.3 格
            std::vector<PcdiTmp> tmpPts(K);
            tmpPts[0] = {(int)dx, (int)dy, (int)dz};
            uint32_t seedH = (uint32_t)(vx * 73856093u ^ vy * 19349663u ^ vz * 83492791u);
            for (int k = 1; k < K; k++) {
                // 伪随机方向 (LOD2 更散, LOD0 更集中)
                float t = (float)(k - 1) / (float)std::max(1, K - 2) * 6.28318f + (float)(seedH % 360) * 0.01745f;
                float rr = jr * (l == 2 ? 1.0f : 0.6f) * (0.55f + 0.45f * ((seedH >> (k * 3)) & 7) / 7.0f);
                int jx = std::max(0, std::min((int)cell, dx + (int)std::lround(std::cos(t) * rr)));
                int jy = std::max(0, std::min((int)cell, dy + (int)std::lround(std::sin(t) * rr)));
                int jz = std::max(0, std::min((int)cell, dz + (int)std::lround(std::sin(t * 2.3f) * rr * 0.6f)));
                tmpPts[k] = {jx, jy, jz};
            }
            // 约定: 每层 K 固定 (写入 LevelMeta.reserved), grid[g] 存 "主节点序号";
            // 第 i 个主节点在 nodes 中的下标 = i*K + k (k=0..K-1)。flags 全为 0, 不额外存。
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
        fprintf(stderr, "  node %u (%.1fs)\n", metas[l].nodeCount, now());
    }

    FILE* out = fopen(argv[2], "wb");
    if (!out) { fprintf(stderr, "无法写 %s\n", argv[2]); return 1; }
    Header h;
    memset(&h, 0, sizeof(h));
    memcpy(h.magic, "PCDI", 4);
    h.version = 1;
    h.cellCount = 6;
    h.minX = minX; h.minY = minY; h.minZ = minZ; h.maxX = maxX; h.maxY = maxY; h.maxZ = maxZ;
    h.cellMm = baseMm;
    h.totalPoints = total;
    h.levelCount = LEVELS;
    fwrite(&h, sizeof(h), 1, out);
    // 按粗->细写, 元数据里仍按 LOD 下标顺序; 这里直接把 meta 按 3,2,1,0 写出, 读取端按顺序遍历即可
    std::vector<LevelMeta> ordered(LEVELS);
    for (uint32_t i = 0; i < LEVELS; i++) ordered[i] = metas[levelOrder[i]];
    fwrite(ordered.data(), sizeof(LevelMeta), LEVELS, out);
    uint32_t csum = 0;
    auto mix = [&](const void* p, size_t bytes) {
        const uint8_t* b = (const uint8_t*)p;
        uint32_t x = csum;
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
    fprintf(stderr, "完成: 用时 %.1fs\n", now());
    return 0;
}
