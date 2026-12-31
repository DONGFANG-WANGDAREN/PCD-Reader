// octree_index.cpp — PCD#2: 八叉树分块索引生成器
// 移植 MindCloud Go 策略: 点云按空间切成八叉树节点, 每节点独立文件 + 每级 LOD (逐步抽稀),
// 显示时按视锥 + 距离选节点/层级, 只读需要的块 (非全量加载).
//
// 用法: octree_index <input.pcd> <out_dir> [maxDepth=4] [basePoints=2000]
// 输出:
//   <out_dir>/index.bin     八叉树索引 (节点包围盒 / 每级点文件偏移和数量)
//   <out_dir>/nodes.bin     每点 8 字节: u16 dx,dy,dz (相对节点 bbox min, 0..65535) + u16 rgb565; 每节点按 LOD0..LODn 连续存
//
// 骨架先快速落地:
//   - 由粗到细递归细分: 一个节点的点数 > basePoints 且 深度 < maxDepth 时细分 8 子节点
//   - 每个节点保存 "代表点集" (完整点) 及多级抽稀版本 (LOD): 层级 l 保留代表点集里每 2^l 抽 1 个(随机/空间采样)
//   - 空间查询: 视锥选节点, 距离 LOD
//
// 索引格式 (小端):
//   char[4] magic "OCT2"
//   u32 version=1
//   f32 minX,minY,minZ,maxX,maxY,maxZ  (m)
//   u32 levelCount (LOD 层数)
//   u32 nodeCount
//   NodeMeta[nodeCount] (每 56 字节):
//     f32 minX,minY,minZ,maxX,maxY,maxZ  (m)
//     u32 depth
//     u32 child[8]        (下标, 0xFFFFFFFF 空)
//     u32 offset          (在 nodes.bin 内的字节偏移)
//     u32 count           (该节点全部点数)
//     u32 lodCount        (该节点实际 LOD 层数 = min(levelCount, 可抽稀次数+1))
//     u32 lodOffset[8]    (LOD 层 l 的起点, 单位: 点; l=0 全量, l 越大越稀)
//     u32 lodCount2[8]    (LOD 层 l 的计数) —— 会超 56 字节, 改为 每节点固定 8 层总长
//
// 为简化: 节点 meta 固定 96 字节:
//   f32 bbox[6]=24B, u32 depth=4B, u32 child[8]=32B, u32 offset=4B, u32 count=4B, u32 lodCount=4B, u32 lodStart[8]=32B? 超了.
// 简化设计: LOD 层 = 每节点按固定因子分 4 级: LOD0=100%, LOD1=50%, LOD2=25%, LOD3=12.5%.
//   节点点集在 nodes.bin 里连续存放: [LD0 | LD1 | LD2 | LD3] (每级是上一级的前半段/抽稀)
//   meta 存: bbox(24) depth(4) child[8](32) offset(4) count(4) lodCount(4) = 72B
//   进入节点后 lod l 的起点 = offset + (count * (1 - 1/2^l))? 不是前缀. 需要 count[l] 数组.
//   改: 每节点最多 6 层 LOD: count_l = count >> l (l=0 全量; 但抽稀按空间取样集合: nodes.bin 里
//      存 [LOD0 points(count)] [LOD1 points(count>>1)] [LOD2 (count>>2)] ...
//   meta: bbox24 + depth4 + child32 + offset4 + count4 + lodCount4 = 72B; 各 LOD 的 count 按 count>>l 计算

#include <cstdio>
#include <cstdint>
#include <cstring>
#include <cstdlib>
#include <cmath>
#include <vector>
#include <string>
#include <algorithm>
#include <chrono>
#include <unordered_map>

struct Vec3 { float x, y, z; };
static inline float clampf(float v, float a, float b) { return v < a ? a : (v > b ? b : v); }

static void splitWs(const std::string& s, std::vector<std::string>& out) {
    out.clear(); std::string t;
    for (char c : s) { if (c==' '||c=='\t'||c=='\n'||c=='\r') { if(!t.empty()){out.push_back(t);t.clear();} } else t += c; }
    if (!t.empty()) out.push_back(t);
}

struct Pt { float x, y, z; uint16_t rgb; };

static uint16_t to565(uint8_t r, uint8_t g, uint8_t b) {
    return (uint16_t)(((r >> 3) << 11) | ((g >> 2) << 5) | (b >> 3));
}

// 读取 PCD -> 点数组 (只 x y z)
static bool readPcd(const char* path, std::vector<Vec3>& pts) {
    FILE* f = fopen(path, "rb");
    if (!f) { fprintf(stderr, "无法打开 %s\n", path); return false; }
    char line[2048]; uint64_t points = 0, offset = 0;
    std::string fields, types, sizes, counts, mode;
    while (fgets(line, sizeof line, f)) {
        offset += strlen(line);
        std::string s(line);
        auto st=[&](const char* k){return s.rfind(k,0)==0;};
        if (st("FIELDS")) fields = s.substr(7);
        else if (st("SIZE")) sizes = s.substr(5);
        else if (st("TYPE")) types = s.substr(5);
        else if (st("COUNT")) counts = s.substr(6);
        else if (st("POINTS")) points = strtoull(s.c_str()+7, nullptr, 10);
        else if (st("DATA")) { mode = s.substr(5); break; }
    }
    while (!mode.empty() && (mode.back()=='\n'||mode.back()=='\r'||mode.back()==' ')) mode.pop_back();
    std::vector<std::string> fn, fz, ft, fc;
    splitWs(fields, fn); splitWs(sizes, fz); splitWs(types, ft); splitWs(counts, fc);
    int ix=-1, iy=-1, iz=-1, stride=0;
    struct Fd { int off, sz, cnt; char ty; };
    std::vector<Fd> fs;
    for (size_t i=0;i<fn.size();i++) {
        int sz = i<fz.size()? atoi(fz[i].c_str()):4;
        int cn = i<fc.size()? atoi(fc[i].c_str()):1;
        char ty = i<ft.size()? ft[i][0]:'F';
        if (fn[i]=="x"&&ix<0) ix=stride;
        if (fn[i]=="y"&&iy<0) iy=stride;
        if (fn[i]=="z"&&iz<0) iz=stride;
        fs.push_back({stride, sz, cn, ty});
        stride += sz*cn;
    }
    if (ix<0||iy<0||iz<0) { fclose(f); fprintf(stderr, "缺少 x/y/z\n"); return false; }
    auto getF = [&](const uint8_t* p, const Fd& fd) -> float {
        if (fd.ty=='F' && fd.sz==4) { float v; memcpy(&v, p+fd.off, 4); return v; }
        if (fd.ty=='F' && fd.sz==8) { double v; memcpy(&v, p+fd.off, 8); return (float)v; }
        return NAN;
    };
    if (mode.rfind("binary",0)!=0) { fclose(f); fprintf(stderr, "只支持 binary\n"); return false; }
    fseek(f, 0, SEEK_END); long fsz = ftell(f);
    uint64_t need = offset + points*(uint64_t)stride;
    if (need > (uint64_t)fsz) points = ((uint64_t)fsz - offset)/(uint64_t)stride;
    fseek(f, (long)offset, SEEK_SET);
    const uint64_t CH = 1<<16;
    std::vector<uint8_t> buf(CH*stride);
    pts.reserve(points);
    uint64_t done=0;
    while (done < points) {
        uint64_t m = std::min<uint64_t>(CH, points-done);
        if (fread(buf.data(), stride, m, f) != (size_t)m) break;
        for (uint64_t i=0;i<m;i++) {
            const uint8_t* p = buf.data() + i*stride;
            float x=NAN,y=NAN,z=NAN;
            for (auto& fd : fs) {
                if (fd.off==ix) x=getF(p,fd);
                if (fd.off==iy) y=getF(p,fd);
                if (fd.off==iz) z=getF(p,fd);
            }
            if (std::isfinite(x) && std::isfinite(y) && std::isfinite(z))
                pts.push_back({x,y,z});
        }
        done += m;
    }
    fclose(f);
    return true;
}

// 颜色: 与 pcd1 相同的"白为主黄为辅"按高度+密度算 (这里只用高度, 简化)
static uint16_t colorFor(float h, float dens) {
    // 与 1 号(pcd_index)完全一致的公式: h 0..1 -> 白->金黄; dens -> 明暗压暗
    float w = clampf((h - 0.08f) / 0.5f, 0, 1);
    float r = 250 - 4*w, g = 244 - 56*w, b = 228 - 198*w;
    float br = 0.56f + 0.44f * clampf(dens, 0, 1);
    r *= br; g *= br; b *= br;
    return to565((uint8_t)clampf(r + 0.5f, 0, 255), (uint8_t)clampf(g + 0.5f, 0, 255), (uint8_t)clampf(b + 0.5f, 0, 255));
}

// ---------------- 八叉树 ----------------
struct Node {
    float mnx, mny, mnz, mxx, mxy, mxz;      // 节点包围盒 (m)
    uint32_t depth;
    uint32_t child[8];
    std::vector<Pt> pts;                      // 节点代表点 (LOD0 全量)
    uint32_t lodCount;                        // LOD 层数 (<=6)
    uint32_t offset;                          // nodes.bin 偏移 (字节)
    uint32_t count;                           // 节点点数
};

static inline int octantOf(float x, float y, float z, float cx, float cy, float cz) {
    return ((x >= cx) ? 4 : 0) | ((y >= cy) ? 2 : 0) | ((z >= cz) ? 1 : 0);
}

// 对节点点集做 LOD 抽稀(空间网格采样): 保留 target 个点; 这里简单做 "随机稳定抽稀": 按坐标排序后等距取样
static std::vector<Pt> subsample(const std::vector<Pt>& in, size_t target) {
    std::vector<Pt> out;
    if (target >= in.size()) return in;
    if (target == 0) return out;
    size_t n = in.size();
    // 等距抽取 + 网格哈希去重保证分布均匀
    uint64_t step = n / target;
    if (step < 1) step = 1;
    out.reserve(target);
    for (size_t i = 0; i < n && out.size() < target; i += step) out.push_back(in[i]);
    return out;
}

// 稳定哈希: 按 (x,y,z) 排序后再等距取样, 保证每次运行结果一致
static void sortPts(std::vector<Pt>& v) {
    std::sort(v.begin(), v.end(), [](const Pt& a, const Pt& b) {
        if (a.x != b.x) return a.x < b.x;
        if (a.y != b.y) return a.y < b.y;
        return a.z < b.z;
    });
}

int main(int argc, char** argv) {
    if (argc < 3) { fprintf(stderr, "用法: %s <input.pcd> <out_dir> [maxDepth=4] [basePoints=2000]\n", argv[0]); return 2; }
    const int maxDepth = argc >= 4 ? atoi(argv[3]) : 4;
    const int basePoints = argc >= 5 ? atoi(argv[4]) : 2000;
    auto t0 = std::chrono::steady_clock::now();
    std::vector<Vec3> pts;
    if (!readPcd(argv[1], pts)) return 1;
    size_t n = pts.size();
    fprintf(stderr, "读取 %zu 点, %.1fs\n", n, std::chrono::duration<double>(std::chrono::steady_clock::now()-t0).count());
    if (n == 0) return 1;
    // 全局包围盒
    float mnx=1e30f,mny=1e30f,mnz=1e30f,mxx=-1e30f,mxy=-1e30f,mxz=-1e30f;
    for (auto& p : pts) { mnx=std::min(mnx,p.x); mxx=std::max(mxx,p.x); mny=std::min(mny,p.y); mxy=std::max(mxy,p.y); mnz=std::min(mnz,p.z); mxz=std::max(mxz,p.z); }
    // 根 / 递归构建: 用迭代队列
    struct Job { int nodeIdx; std::vector<Pt> pts; };
    std::vector<Node> nodes;
    nodes.reserve(1024);
    // 根节点: z 颜色按高度
    auto makeNode = [&](float x0,float x1,float y0,float y1,float z0,float z1, uint32_t depth) -> int {
        int idx = (int)nodes.size();
        Node nd; nd.mnx=x0; nd.mxx=x1; nd.mny=y0; nd.mxy=y1; nd.mnz=z0; nd.mxz=z1; nd.depth=depth;
        for (int i=0;i<8;i++) nd.child[i]=0xFFFFFFFFu;
        nd.lodCount = 0; nd.offset = 0; nd.count = 0;
        nodes.push_back(std::move(nd));
        return idx;
    };
    std::vector<Vec3> rootPts;
    rootPts.reserve(n);
    for (auto& v : pts) rootPts.push_back(v);
    int root = makeNode(mnx, mxx, mny, mxy, mnz, mxz, 0);
    {
        // 2m 网格统计局部密度 -> 亮度层次 (与 1 号的 dens 思路一致)
        const float gs = 2.0f;
        std::unordered_map<long long, uint32_t> cellCnt;
        cellCnt.reserve(n / 4);
        auto cellKey = [&](float x, float y, float z) -> long long {
            long long ix = (long long)std::floor(x / gs), iy = (long long)std::floor(y / gs), iz = (long long)std::floor(z / gs);
            return (ix * 73856093LL) ^ (iy * 19349663LL) ^ (iz * 83492791LL);
        };
        for (auto& v : rootPts) cellCnt[cellKey(v.x, v.y, v.z)]++;
        // 全部点设给 root (拆分时再移动)
        nodes[root].pts.reserve(n);
        for (auto& v : rootPts) {
            float dens = std::min(1.0f, std::log2((float)cellCnt[cellKey(v.x, v.y, v.z)] + 1.0f) / 8.0f);
            nodes[root].pts.push_back({v.x, v.y, v.z, colorFor((v.z - mnz) / std::max(1e-3f, mxz - mnz), dens)});
        }
    }
    std::vector<Vec3>().swap(rootPts);
    // 递归细分 (用栈)
    std::vector<int> stack; stack.push_back(root);
    int leafNodes = 0;
    while (!stack.empty()) {
        int ni = stack.back(); stack.pop_back();
        Node& nd = nodes[ni];
        if ((int)nd.pts.size() <= basePoints || (int)nd.depth >= maxDepth) {
            if (nd.pts.size() > 0) leafNodes++;
            continue;
        }
        float cx = (nd.mnx + nd.mxx) * 0.5f, cy = (nd.mny + nd.mxy) * 0.5f, cz = (nd.mnz + nd.mxz) * 0.5f;
        // 分 8 桶
        std::vector<Pt> buckets[8];
        for (auto& p : nd.pts) buckets[octantOf(p.x,p.y,p.z,cx,cy,cz)].push_back(p);
        std::vector<Pt> keep; // 父节点保留一半作为 "代表" (避免上层空)
        // 建子节点
        for (int o=0;o<8;o++) {
            if (buckets[o].empty()) continue;
            float x0 = nd.mnx + ((o&4)? (nd.mxx-nd.mnx)*0.5f:0), x1 = nd.mnx + ((o&4)? (nd.mxx-nd.mnx):(nd.mxx-nd.mnx)*0.5f);
            float y0 = nd.mny + ((o&2)? (nd.mxy-nd.mny)*0.5f:0), y1 = nd.mny + ((o&2)? (nd.mxy-nd.mny):(nd.mxy-nd.mny)*0.5f);
            float z0 = nd.mnz + ((o&1)? (nd.mxz-nd.mnz)*0.5f:0), z1 = nd.mnz + ((o&1)? (nd.mxz-nd.mnz):(nd.mxz-nd.mnz)*0.5f);
            int ci = makeNode(x0,x1,y0,y1,z0,z1, nd.depth+1);
            nodes[ci].pts = std::move(buckets[o]);
            nodes[ni].child[o] = (uint32_t)ci;
            stack.push_back(ci);
        }
        // 父节点保留自己的点集 (在数据文件里也要能单独显示, 这里保留原全部点? 空间大, 保留全部作为节点代表)
        // 为了不重复太多, 父节点保留 1/8 抽稀点
        sortPts(nd.pts);
        keep = subsample(nd.pts, std::max<size_t>(256, nd.pts.size() / 8));
        nodes[ni].pts = std::move(keep);
    }
    auto t1 = std::chrono::steady_clock::now();
    fprintf(stderr, "八叉树: %zu 节点 (叶 %d), 深度 %d, %.1fs\n", nodes.size(), leafNodes, maxDepth, std::chrono::duration<double>(t1-t0).count());

    // 为每节点生成 LOD 层: 按空间抽稀, LOD l 的点数 = count >> l (至少 1), 存段连续
    // 同时把 node.pts 排序, 写入 nodes.bin
    std::string outDir = argv[2];
    std::string binPath = outDir + "/nodes.bin";
    std::string idxPath = outDir + "/index.bin";
    FILE* fb = fopen(binPath.c_str(), "wb");
    if (!fb) { fprintf(stderr, "无法写 %s\n", binPath.c_str()); return 1; }
    const uint32_t MAXLOD = 6;
    uint64_t offset = 0;
    for (auto& nd : nodes) {
        sortPts(nd.pts);
        nd.count = (uint32_t)nd.pts.size();
        nd.lodCount = 0;
        if (nd.count > 0) {
            uint32_t lc = 1;
            while (lc < MAXLOD && (nd.count >> lc) >= 1) lc++;
            nd.lodCount = lc;
        }
        nd.offset = (uint32_t)offset;
        // 紧凑编码 (每点 8 字节): 相对节点包围盒最小角: dx,dy,dz 量化到 uint16 (0..65535 -> 节点尺寸)
        // 颜色 rgb565 (2B)  — 12B? 3*u16=6B + 2B = 8B 刚好 (fits)
        // 注意 node bbox 可能是 0 尺寸轴 (退化) 时按 1 处理
        auto enc = [&](const Pt& p) -> uint64_t {
            float sx = (nd.mxx - nd.mnx) > 1e-4f ? (nd.mxx - nd.mnx) : 1e-4f;
            float sy = (nd.mxy - nd.mny) > 1e-4f ? (nd.mxy - nd.mny) : 1e-4f;
            float sz = (nd.mxz - nd.mnz) > 1e-4f ? (nd.mxz - nd.mnz) : 1e-4f;
            uint32_t dx = (uint32_t)clampf((p.x - nd.mnx) / sx * 65535.0f + 0.5f, 0, 65535);
            uint32_t dy = (uint32_t)clampf((p.y - nd.mny) / sy * 65535.0f + 0.5f, 0, 65535);
            uint32_t dz = (uint32_t)clampf((p.z - nd.mnz) / sz * 65535.0f + 0.5f, 0, 65535);
            return ((uint64_t)dx << 48) | ((uint64_t)dy << 32) | ((uint64_t)dz << 16) | p.rgb;
        };
        // 写 LOD0 = 全部点
        for (auto& p : nd.pts) { uint64_t e = enc(p); fwrite(&e, 8, 1, fb); offset += 8; }
        // LOD1.. : 从 LOD0 等距抽稀 (count>>l)
        for (uint32_t l = 1; l < nd.lodCount; l++) {
            uint32_t target = nd.count >> l; if (target < 1) target = 1;
            uint32_t step = std::max(1u, nd.count / target);
            uint32_t written = 0;
            for (uint32_t i = 0; i < nd.count && written < target; i += step) {
                uint64_t e = enc(nd.pts[i]); fwrite(&e, 8, 1, fb); offset += 8; written++;
            }
        }
    }
    fclose(fb);
    // 写 index.bin
    FILE* fi = fopen(idxPath.c_str(), "wb");
    if (!fi) { fprintf(stderr, "无法写 %s\n", idxPath.c_str()); return 1; }
    {
        char magic[4] = {'O','C','T','2'};
        fwrite(magic, 1, 4, fi);
        uint32_t ver = 1, lc = MAXLOD;
        fwrite(&ver, 4, 1, fi);
        float bb[6] = {mnx,mny,mnz,mxx,mxy,mxz};
        fwrite(bb, 4, 6, fi);
        fwrite(&lc, 4, 1, fi);
        uint32_t nc = (uint32_t)nodes.size();
        fwrite(&nc, 4, 1, fi);
        for (auto& nd : nodes) {
            float bb2[6] = {nd.mnx,nd.mny,nd.mnz,nd.mxx,nd.mxy,nd.mxz};
            fwrite(bb2, 4, 6, fi);
            fwrite(&nd.depth, 4, 1, fi);
            fwrite(nd.child, 4, 8, fi);
            fwrite(&nd.offset, 4, 1, fi);
            fwrite(&nd.count, 4, 1, fi);
            fwrite(&nd.lodCount, 4, 1, fi);
        }
    }
    fclose(fi);
    auto t2 = std::chrono::steady_clock::now();
    fprintf(stderr, "完成: 节点 %zu, nodes.bin %.1fMB, %.1fs\n", nodes.size(), (double)offset/1048576.0, std::chrono::duration<double>(t2-t0).count());
    return 0;
}
