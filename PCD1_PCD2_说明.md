# PCD1 / PCD2 说明文档

同一份点云 `Map/map.pcd`（约 2203 万点，252 MB）的两种查看方案。文档分**手机 APP**与**网页 APP**两大部分，每部分说明 PCD1 与 PCD2 的数据获取 → 处理 → 显示策略。

---

## 〇、一图流：PCD1 与 PCD2 的一句话

| | PCD1 | PCD2 |
| --- | --- | --- |
| 核心思想 | **体素网格**：整屏统一 LOD 的规则点阵 | **八叉树**：按空间切块 + 每节点独立 LOD（仿 MindCloud Go） |
| 数据来源（3 种） | **① 全量下载**：`GET /files/<name>/pcd` 发原始 `map.pcd`（252MB）→ 客户端本地体素化为 `.pcdi`；**② 处理后下载**：`GET /files/<name>/pcdi2` 直接发服务端预生成 `.pcdi`（约 4.8MB）→ 客户端直接用，不做体素化；**③ 本地导入**：选手机/电脑里的 `.pcd` 文件，客户端本地体素化 | **① 全量下载**：`GET /files/<name>/pcd` 发原始 `map.pcd`（252MB）→ 客户端本地建八叉树（手机 native 约 21s / 网页 JS 约 110s）；**② 处理后下载**：服务端处理好的八叉树——**手机**按视锥按需下发（`info` → `query` → `nodes_batch`，**加载什么就下载什么**，每批几十 MB）；**网页**同样按视锥按需下发（`info` → `query` → `nodes_batch`，看多少下多少，一次仅几百 KB~几 MB）；**③ 本地导入**：选本地 `.pcd`，客户端本地建八叉树 |
| 数据在谁手里 | 全量下载/本地导入：全量拿到原始 pcd 后在本地建索引，之后渲染不再联网；处理后下载：客户端直接拿现成索引，不建索引 | 全量下载/本地导入：原始 pcd 在本地建树，之后渲染不再联网；处理后下载：手机不落盘、每次只下视野内节点（渲染期间仍按需请求服务端）；网页一次拿完整包后本地查询 |
| 服务端 | 只发文件（`/files/<name>/pcd`、`/pcdi2`）+ 网页查看器/控制页；不做压缩/建树 | 只发文件（`/files/<name>/pcd`）+ 八叉树缓存接口（`/octree/<name>/info|query|nodes_batch|pack`）+ 网页查看器/控制页；不建树（只读 `octree_cache_root` 预生成缓存） |
| 观感 | 均匀、点阵感、满 | 真实点云、细节多、有颗粒感 |

**一句话**：默认路径是「**全量接收原始 pcd → 本地建索引 → 本地渲染**」（全量下载）；也可走「**处理后下载**」拿服务端已建好的索引直接用。PCD1 与 PCD2 的区别在索引结构（体素 vs 八叉树）和选层策略（整屏统一 LOD vs 每节点 SSE/密度/预算），以及手机/网页上的运行载体（native C++ / 浏览器 JS）。

---

## ★ 体素风格 vs 八叉树：异同

### 一句话

- **体素风格（PCD1）**：把空间切成规则小方块（体素），每块只放固定几个点 → **点阵感、均匀、满**，看整体轮廓。
- **八叉树（PCD2）**：把原始点云按空间递归切成 8 叉的树，每个节点保留**真实点**、各自有 LOD 等级 → **真实点云、细节多**，按视野只取需要的节点。

### 详细对比

| 维度 | 体素风格（PCD1） | 八叉树（PCD2） |
| --- | --- | --- |
| 底层数据结构 | 固定大小的立方格网格（3 级：4800 / 2400 / 1200 mm） | 递归八叉树（maxDepth=4，800 节点），每个节点是一个空间盒子 |
| 每格/节点放什么 | 每格固定 K 个点（K=2/3/5）：**质心 + 抖动** | 节点内保存**原始点**；LOD 级是等距抽稀的子集 |
| 点坐标 | 体素质心（立方格中心）+ 随机抖动（半径 0.3 格） | 原始测量坐标 |
| 着色 | 按体素质心高度 + 格内点数 | 按每个原始点高度 + 2m 网格密度 |
| LOD 方式 | 3 级格子，**整屏统一**一个 LOD（按相机距离切） | 每个节点**独立** 6 级 LOD（视锥 + SSE + 屏幕密度 + 预算各自选层） |
| 加载方式 | 建好整个 `.pcdi`（4.8MB）全量给渲染器 | 索引 57KB + 节点 496MB（全量建好），**查询时按视锥读可见部分**（几十万点） |
| 点数 | 约 9.4 万主点 × K，均匀 | 每节点几十点~63 万点，按屏幕面积给 `want`；网页与手机预算都是 40 万点（实际显示随视角/屏幕面积，约 10~40 万） |
| 建索引耗时 | 体素化瞬时（毫秒级） | 建 800 节点树：手机 native 约 21 秒；纯 JS 约 110 秒 |
| 硬件要求 | 低：内存/磁盘占用小（索引 4.8MB），低配手机也能流畅打开 | **高**：内存/磁盘占用大（节点 496MB），建树吃 CPU、渲染吃 GPU/带宽，需中高端设备 |
| 主要优点 | 简单、快、内存小（4.8MB）、均匀好看 | 保留真实细节、可局部细看、可扩展到大点云/多文件 |
| 主要缺点 | 丢失原始细节、规则点阵感、无局部加密 | 建树慢、内存/磁盘大（496MB）、**硬件门槛高**、实现复杂 |

### 视觉与使用上的异同

1. **观感**：体素是“均匀铺满的一层点阵”；八叉树是“真实点云”，带原始噪声、孔洞、细节。
2. **细节**：镜头拉近时，体素版看不到比格子更细的结构（最细 1.2m 格）；八叉树版保留真实点（节点 LOD0 全量）。
3. **稀疏/密**：体素每格固定 K 点，格子稀疏处会“空”但均匀；八叉树细长结构（杆、墙沿）可能被等距抽稀抽掉，局部颗粒不均。
4. **速度**：体素版打开快（体素化瞬时）；八叉树版初次建树要约 20 秒（手机）。
5. **体积**：体素索引 4.8MB；八叉树 `index.bin` 57KB + `nodes.bin` 496MB。
6. **同源**：两者都从同一份 `Map/map.pcd` 出发，配色公式相同（白主黄辅），交互（旋转/缩放/截面/标点/点大小）相同，都走“全量接收 → 本地建索引 → 本地渲染”。
7. **硬件要求（重要）**：八叉树的硬件门槛比体素高，选型时要考虑——
   - **内存/磁盘**：八叉树节点文件约 496MB（体素索引仅 4.8MB），低存储/低内存手机会吃力或被系统杀进程；体素无此压力。
   - **CPU**：八叉树建树要遍历全部 2203 万点、递归切 800 节点并做 6 级 LOD 编码，手机 native 约 21 秒、网页纯 JS 约 110 秒，期间明显发热、卡顿；体素化瞬时完成（毫秒级）。
   - **GPU/带宽**：八叉树查询时每帧要按视锥/SSE 选节点、解码多节点点集（网页与手机预算一致，均 40 万点），对 GPU 填充和内存带宽要求更高；体素是固定小索引、渲染负载平稳。

### 为什么两种都做

- **PCD1（体素）**：原版方案——简单、快、观感“满”，适合只求看整体轮廓。
- **PCD2（八叉树）**：仿 MindCloud Go——保留真实点 + 按需加载 + 局部 LOD，代价是建树慢、数据大。

> 直观对比：**体素 = 均匀但失真的规则网格**（每个格子都“铺”点，所以看着满）；**八叉树 = 保留真实细节、按需加载**（真实点，局部会不均、颗粒感强）。

### 数据源只有两种（手机与网页一致）

| 来源 | 手机 APP | 网页 APP |
| --- | --- | --- |
| **① 服务器** | 手机连电脑服务（8770 / 8782）：点「服务器地址」只保存地址；点「全量下载」`GET /files/<name>/pcd`（252MB，本地建索引）；点「服务器处理后下载」= 服务端处理好的数据（PCD1 `/files/<name>/pcdi2` 4.8MB；PCD2 按需 `info/query/nodes_batch` 每批几十 MB）；「取消加载」可强中断 | 打开 `/viewer` **只拉文件列表、不自动下载**；点「全量下载」= 原始 `Map/map.pcd`（浏览器本地建索引）；点「处理后下载」= 服务端处理好的数据（PCD1 `/files/<name>/pcdi2` 4.8MB；PCD2 按需 `info/query/nodes_batch`，看多少下多少）；「取消加载」可强中断 |
| **② 本地导入** | 点「导入 pcd」从手机文件管理选（默认定位 `PCD/` 目录，即 `PCD/map.pcd`） | 点「导入 pcd 文件」选本地文件（默认选项目 `Map/map.pcd`） |

### 全量下载 vs 处理后下载：三端硬件 / 网络要求（写在一起）

「全量下载」= 下载原始 `.pcd`（252MB），**客户端本地建索引**；「处理后下载」= 下载**服务端已处理好的结果**，客户端直接用（不建索引）。三者：**客户端（手机 App / 网页浏览器）**、**服务端（电脑）**、**网络**。

#### 一张总表（PCD1 / PCD2 × 全量 / 处理后 × 三端）

| 要求 | PCD1 全量下载 | PCD1 处理后下载 | PCD2 全量下载 | PCD2 处理后下载 |
| --- | --- | --- | --- | --- |
| **网络**·下载内容 | 原始 `map.pcd` | 预生成 `.pcdi` | 原始 `map.pcd` | 按需节点（每次 `nodes_batch`，看多少下多少） |
| **网络**·单次总量 | **252 MB** | **约 4.8 MB** | **252 MB** | 首次视野 **几十 MB**，之后按视角增量 |
| **网络**·带宽要求 | 高：需稳定带宽，Wi-Fi 约 1.3MB/s（~3 分钟）；USB/adb 约 26MB/s | 极低：4.8MB 秒级完成 | 高：需稳定带宽，Wi-Fi 约 1.3MB/s（~3 分钟）；USB/adb 约 26MB/s | **中**：首次几十 MB，之后增量；弱网也能看 |
| **客户端**·本地建索引 | 是（体素化，毫秒级） | **否** | 是（建八叉树：手机 native ~21s / 网页 JS ~110s） | **否**（服务端已建好） |
| **客户端**·内存峰值 | 低（252MB 原始 + 4.8MB 索引） | 极低（~4.8MB） | **高**（252MB + 496MB 节点） | 低（只缓存可见节点，几十 MB） |
| **客户端**·磁盘占用 | 252MB + 4.8MB | ~4.8MB | 252MB + 496MB | 不落盘 500MB（网页）/ 按需内存（手机） |
| **客户端**·CPU/GPU | 低（体素化瞬时） | 最低 | **高**（建树吃 CPU、渲染吃 GPU/带宽） | 中（每帧查询选层 + 解码节点） |
| **客户端**·适合设备 | 低配手机/浏览器 | 低配手机/浏览器 | 中高端设备 | 中端及以上（跳过建树，比全量省 CPU/内存/磁盘） |
| **服务端**·准备 | 只需 `Map/map.pcd`（252MB）；缓存可选（首次启动会自动转一份 `.pcdi` 供网页旧接口用） | 需预生成 `PCD1/cache/{md5(name)}_<name>.pcdi`（4.8MB）与同名 `.json` 元数据；由 `pcd_index` 生成（服务端启动时自动补齐） | 只需 `Map/map.pcd`（252MB） | 需预生成 `PCD2/octree_cache_root/oct_<md5前8位>/{index.bin,nodes.bin}`（57KB + 496MB）与 `source.stamp`，由 `octree_index` 生成；手机/网页处理后下载都按需读这两个文件 |
| **服务端**·CPU/内存 | 低：只做顺序读盘 + socket 发送（4MB `SO_SNDBUF`、`TCP_NODELAY`、1MB 分块），单核即可；内存约 252MB 文件缓冲（页缓存） | 极低：`.pcdi` 4.8MB 常驻内存；每次只读内存发 4.8MB | 低：同样只做顺序读盘 + socket 发送（4MB `SO_SNDBUF`、`TCP_NODELAY`、1MB 分块），单核即可 | **中**：`query` 每次做 800 节点视锥/SSE/预算计算（纯 Python，毫秒~数十毫秒）；`nodes_batch` 按需读 `nodes.bin` 节点段并解码为 `fffBBBB`（16B/点）；`pack` 流式读 500MB 文件 |
| **服务端**·磁盘 | 252MB（原始 pcd）；`PCD1/cache` 另存 4.8MB（含 `.DS_Store` 等忽略） | 252MB + 4.8MB（缓存） | 252MB（原始 pcd）；`octree_cache_root` 另存约 496MB（index.bin 57KB + nodes.bin 496MB） | 252MB + 496MB 缓存；`nodes.bin` 需可随机读（按节点 `offset` seek） |
| **服务端**·带宽（每次） | 252MB（大头，约 3 分钟/设备 @Wi-Fi 1.3MB/s） | 极小：4.8MB（秒级） | 252MB | 手机按需：每批 `nodes_batch` 几十 MB（约 0.4MB/批×多批，随视野）；网页 `pack`：约 500MB 流式一次 |

#### 分端说明

**① 客户端（手机 App / 网页浏览器）**
- 全量下载：客户端要**下载 252MB + 本地建索引**。PCD1 体素化瞬时、内存/磁盘小，低配也能用；PCD2 建树耗 CPU（手机约 21 秒、网页纯 JS 约 110 秒）、内存峰值高（252MB+496MB）、磁盘占用大，建议中高端设备。
- 处理后下载：客户端**不建索引**、不落盘大文件、内存低、CPU 低，低配设备也能用；PCD2 按需下发时仍要按视野解码节点（GPU 与八叉树渲染要求相同）。
- 网页端特有：刷新页面后**必须点击「全量下载 / 处理后下载」才开始**（不会自动下载）。

**② 服务端（电脑）**
- **准备**：全量下载只需放好 `Map/map.pcd`（252MB）；处理后下载需预生成缓存——PCD1 `PCD1/cache/{md5(name)}_<name>.pcdi`（4.8MB）+ `.json`（`pcd_index` 生成，启动时自动补齐）；PCD2 `PCD2/octree_cache_root/oct_<md5前8位>/{index.bin,nodes.bin}`（57KB + 496MB，`octree_index` 生成）。缓存不存在时处理后的接口返回 404/需先生成。
- **CPU/内存**：两种下载的服务端都很轻。全量下载是顺序读盘 + 发送（`TCP_NODELAY`、4MB `SO_SNDBUF`、1MB 分块、256KB 读缓冲），单核即可；处理后下载 PCD1 只是把 4.8MB `.pcdi` 从内存发出；PCD2 每次 `query` 要遍历 800 个节点做视锥/SSE/密度/预算计算（纯 Python，毫秒~数十毫秒级），`nodes_batch` 按节点 `offset` seek 读点并解码成 `fffBBBB` 16B/点（结果缓存到内存）。`pack` 是流式读 500MB 文件（不整包进内存）。
- **磁盘**：全量下载只占 252MB 文件；处理后下载 PCD1 多 4.8MB、PCD2 多 496MB（`nodes.bin` 需支持随机读，不能放只读压缩盘）。网页旧接口 `/files/<name>/meta|points`、`/octree/<name>/info|query|nodes` 只读这些缓存，不建树。
- **带宽**：全量下载每次 252MB；处理后下载 PCD1 每次 4.8MB；PCD2 手机按需每批几十 MB（单批约 0.4MB × 多批，随视野增量）、网页 `pack` 一次约 500MB（流式）。

**③ 网络**
- 全量下载 = 每次 252MB：Wi-Fi 约 1.3 MB/s 时约 3 分钟，USB/adb 约 26 MB/s；大量设备同时下载会占满带宽。
- 处理后下载 = 小数据：PCD1 一次 4.8MB 秒级；PCD2 首次视野几十 MB、之后按视角增量，弱网可用。
- 取消加载：手机/网页都可随时中断当前下载（下载线程或 `AbortController` 中断，临时文件删除）。

> 一句话：**全量下载** = 省服务端、费客户端（CPU/内存/磁盘）和网络（252MB）；**处理后下载** = 省客户端和网络，但服务端要预生成缓存（PCD2 单次视野仍有几十 MB）。

---

# 一、PCD1 和 PCD2 手机 APP

## 1. 共同点

| 项目 | 说明 |
| --- | --- |
| 包名 | PCD1 `com.pcdreader.viewer` / PCD2 `com.pcdreader.viewer2`（两个独立 App，私有目录互不可见） |
| 服务端口 | 8770（PCD1）/ 8782（PCD2） |
| 数据源 | 服务器（`Map/map.pcd`，含 **全量下载** / **服务器处理后下载** 两种方式）或本地导入（`PCD/map.pcd`） |
| 按钮 | 「服务器地址」（填写 IP:端口，确认后**只保存地址**，不自动加载）、「全量下载」、「服务器处理后下载」、「取消加载」、重新加载、导入 pcd |
| 取消加载 | 无论服务器下载还是本地导入，点「取消加载」都**强制取消**当前下载/建树/复制（下载线程 `interrupt()` + 取消信号，HTTP 断开、临时文件删除） |
| 初始状态 | **默认黑色背景、不显示任何文字**；点「重新加载」或有历史时才加载 |
| 「重新加载」 | **只加载本次会话中选择过的外部数据**（上次是服务器就重连服务器、上次是导入就重载该本地文件）；**本次会话没选过（含刚重新打开 App）→ 只 toast「无上一次外部数据记录，请点「导入 pcd」或选择服务器文件」，不自动走服务器** |
| 启动后 | 每次重新打开 App 都没有上一次记录（会话内存态，不写 SharedPreferences） |
| 右上角文件名 | 按钮列顶部的 spinner 显示当前文件：服务器 `map.pcd  (252MB)`，本地导入 `map.pcd  (252MB)`（同样带大小） |
| 进度提示 | 状态栏显示 `服务器：下载原始点云 pcd… 45% (120.3/252.2 MB) · 1.2 MB/s`；本地导入显示 `本地导入：复制 map.pcd… 45% (…)`；建树/体素化显示百分比与 MB |
| 渲染 | 纯 CPU 软光栅 + z-buffer，32 位颜色缓冲 + 深度缓冲；点 = 屏幕像素方块 splat |
| 交互 | 单指拖拽旋转、双指捏合缩放/平移、双击复位；X/Y/Z 截面；点大小滑条 0.1×~2.0×；标点（点击拾取最近点 → 填名称/描述 → 保存）；点位保存/清点 |
| 配色 | 白为主黄为辅，`w=clamp((h-0.08)/0.5,0,1)`, `r=250-4w, g=244-56w, b=228-198w`，再乘亮度 `br=0.56+0.44*dens`（dens 由 2m 网格密度决定） |
| 坐标 | 索引以 m 存储，渲染换算 mm 投影 |
| 初始视距 | `dist = 最大边长 × 1.25`，`el = 1.35`（「重置」同值） |
| 点大小 | native `dotPx = clamp(W/1080*1.1*dotScale, 0.5, 4.5)`，`<0.6` 时单像素单点 |
| 标点拾取 | native `nativePick`：把已加载点投影到屏幕，取像素容差 14px 内**深度最近**的点 |

## 2. PCD1 手机 APP 策略

### 获取数据
- 点「服务器地址」→ 输入 IP:端口 → 点「确定」→ **只保存地址**（不自动加载，toast 提示已保存）。
- 点「全量下载」→ 刷新文件列表 → 默认选第一个（`map.pcd`）→ **`GET /files/<name>/pcd` 全量下载原始 252MB pcd**（`PcdServerClient.downloadPcd`，每次真实下载、不复用旧缓存，带 `BytesListener` 回调：已下载字节/总量/实时速度）→ 手机本地体素化。可随时点「取消加载」强中断。
- 点「服务器处理后下载」→ 刷新文件列表 → **`GET /files/<name>/pcdi2` 直接下载服务端预生成的 `.pcdi`（约 4.8MB）**（`PcdServerClient.downloadPcdi2`，同样带 MB/速度进度）→ `nativeLoadIndex` 直接用，**不做体素化**。可随时点「取消加载」强中断。
- 点「导入 pcd」→ 系统文件选择器（默认定位 `PCD` 目录）→ 复制到私有目录 `files/import_<name>` → 统计总量 `OpenableColumns.SIZE` → 同样带 MB/速度进度。
- 下载的原始 pcd 存 `files/src_<name>`。

### 处理数据
- 本地**体素化**：`nativeBuildPcdiLocal`（`jni/local_pcdi.cpp`，移植 `pcd_index.cpp`）：
  1. 读原始点，算包围盒；
  2. 3 级体素网格：`cell = 1200mm << l`（LOD0 粗 ~ LOD2 细；即 4800 / 2400 / 1200 mm）；
  3. 每体素求质心做主点，输出 K 个点（LOD0=2 / LOD1=3 / LOD2=5，主点 + 绕主点随机方向抖动点，半径 0.3 格）— 形成点团；
  4. 颜色按共用公式（质心高度 + 体素内点数密度）；
  5. 写 `.pcdi`（头 + 每级 `u16 grid[]` 指向主节点 + `NodePacked[]`，10 字节/点：i16 dx,dy,dz + u16 rgb565 + u16 flags）。
- 产物 `files/import_index.pcdi` / `files/src_<name>.pcdi`，native `nativeLoadIndex` 读入内存。

### 显示数据
- 整屏统一 LOD：`nativeSetLodByDistance` / 网页 `pickLod()`：`n = dist/ext`，`n>4.5` 用最粗、`n>3.0` 用中间、否则最细。
- 渲染：遍历当前 LOD 网格每个非空体素 → 读 K 个点 → 截面过滤 → 投影 → z-buffer → 方形 splat 写像素。
- 点大小滑条 `dotSeek`，范围 0.1×~2.0×。
- 耗时参考：导入体素化瞬时完成；首次服务器下载 252MB 受 Wi-Fi 限速（实测 1.3 MB/s 量级，约 3 分钟；USB adb 直连可到 26 MB/s）。

## 3. PCD2 手机 APP 策略

### 获取数据
- 默认模式 `MODE_BUILD_ON_PHONE`（还有 `MODE_LOCAL_OCT` / `MODE_SERVER` 兼容路径，界面不暴露）。
- 点「服务器地址」→ 输入 IP:端口 → 点「确定」→ **只保存地址**（不自动加载）。
- 点「全量下载」→ 刷新文件列表 → 默认第一个文件 → **`GET /files/<name>/pcd` 全量下载原始 252MB pcd**（每次真实下载，不复用，带 MB/速度进度）→ 手机本地建八叉树。
- 点「服务器处理后下载」→ **就是一开始的按需下发方式**：`GET /octree/<name>/info` 取八叉树结构（约 57KB）→ 相机变化时 `POST /octree/<name>/query`（视锥 + SSE + 预算）→ `POST /octree/<name>/nodes_batch` **只下载当前视野需要的节点数据（加载什么就下载什么，每批几十 MB）** → `nativeOctAddNodes` 直接渲染；**不建树、不落盘 500MB**。
- 点「取消加载」：无论服务器下载（全量/处理后）还是本地导入，都强制取消当前下载/建树/复制。
- 点「导入 pcd」→ 文件选择器（`INITIAL_URI` 定位 `primary:PCD`）→ 复制到 `files/import_<name>`（带 MB/速度进度）。
- 源文件存 `files/src_<name>` 或 `files/import_<name>`；`srcFileBytes` 记大小。

### 处理数据
- **手机本地建八叉树**：`nativeBuildLocal`（`jni/local_build.cpp`，移植 `octree_index.cpp`），参数 `maxDepth=4`、`basePoints=2000`：
  1. 读 2203 万点（0.5s），2m 网格密度着色（共用公式）；
  2. 递归 8 叉细分：节点点数 > 2000 且深度 < 4 时切 8 子节点；父节点保留 1/8 抽稀代表点；
  3. 每节点 6 级 LOD：LOD l 点数 `max(1, count>>l)`，LOD0=全量 → LOD5≈1/32；
  4. 每点 8 字节（u16 dx,dy,dz 相对节点 bbox + rgb565），按 LOD 连续写 `nodes.bin`；
  5. `index.bin` 每节点 72 字节（bbox 6f + depth + child[8] + offset + count + lodCount）。
- 实测：**22M 点 / 800 节点（叶 665）/ 496MB `nodes.bin` / 约 20~21 秒**，`index.bin` 与服务器 `octree_index` 产物字节一致。
- 产物存 `files/oct_<name>/{index.bin, nodes.bin}`（导入为 `files/oct_import/`）；`LocalOctree.java` 解析索引并 `mmap` 节点文件。

### 显示数据
- `requestLocalQuery`（手机本地，不请求服务端）：
  1. 视锥投影叶子节点包围盒 8 角点 → 屏幕包围盒/投影面积 `area`；
  2. **SSE 选层**：`need = (P*sse_factor/sse)^2`，取 `count>>l` 满足的最粗 l（sse 默认 2.0）；
  3. **屏幕密度上限**：`density = 0.075 * (2/sse)^2`，取 `l = max(l_sse, l_den)`；`want = area*density*kpx`，`kpx = clamp(W*H/(1600*857), 0.2, 1.15)`；
  4. **预算截断**：预算 **40 万点**，超预算时按「点数/面积比」最高节点逐级加粗；
  5. 从 mmap 读节点点（每批 ≤40000 点）→ `nativeOctAddNodes` 批量 JNI 上传 → `nativeOctKeep` 清不可见节点。
- 触摸交互中不查询，松手 220ms 后查；`want` 变化 <15% 沿用旧节点。
- 实测：一次本地查询约 **7~48ms** 计算 + **68~174ms** 读点（570~627 节点 / 35~40 万点）。
- 渲染：`renderOctreeFrame()` 遍历 `g_octNodes`（`uint8` 颜色省内存），投影 + z-buffer + 方形点 + 截面 + 点位标记；增量重绘（相机不变只画新增节点）。
- 标点：`nativePick` 的**八叉树分支**（`g_octMode` 时遍历 `g_octNodes` 点集拾取，容差 14px、取最近深度），不在体素索引里找（八叉树模式 `g_idx.levels` 为空）。
- 缓存：再次打开直接加载本地 `oct_<name>` 缓存，不重建。

## 4. 手机端 PCD1 vs PCD2 对比

| 维度 | PCD1 | PCD2 |
| --- | --- | --- |
| 索引结构 | `.pcdi`（约 4.8MB）：3 级体素网格 + 每体素 K 点 | `index.bin`（57KB）+ `nodes.bin`（496MB） |
| 建索引耗时 | 体素化瞬时（几十 ms） | 建树 ~20~21 秒 |
| 选层 | 整屏统一 LOD（3 级） | 每节点独立 LOD（6 级），SSE + 密度 + 预算 |
| 查询 | 不需要（全量在本地） | 本地查询 7~48ms + 读点 68~174ms / 次 |
| 数据量（内存） | ~4.8MB | ~496MB mmap 文件 |
| 渲染点数 | 约 9.4 万主点×K | 35~40 万点（预算上限 40 万） |
| 标点拾取 | 体素网格（g_idx.levels） | 八叉树点集（g_octNodes） |
| 观感 | 均匀点阵感 | 真实点云、细节多 |

---

# 二、PCD1 和 PCD2 网页 APP

## 1. 共同点

| 项目 | 说明 |
| --- | --- |
| 入口 | PCD1 `http://<ip>:8770/viewer`，PCD2 `http://<ip>:8782/viewer`（服务开关页在 `/`，页面里显示本机地址、**局域网其他电脑访问地址** `lanUrl`、手机 App 连接地址） |
| 数据源 | **① 服务器**（自动 `/files` → `Map/map.pcd`，默认全量下载；也可点「服务器2」切到服务端处理后下载） / **② 本地导入**（「导入 pcd 文件」选本地 pcd） |
| 按钮 | 「服务器地址」（只保存地址）、「全量下载」（原始 pcd，浏览器本地建索引）、「处理后下载」（服务端预生成索引/按需下发八叉树）、「取消加载」（强中断下载/建索引）；下拉换文件不自动下载 |
| 数据流 | **全量接收原始 pcd → 浏览器本地建索引 → 浏览器本地渲染**，服务端只发文件不参与处理 |
| HUD 标签 | `[数据源:服务器...]` / `[数据源:本地导入...]`，带文件大小 `(252.2 MB)` |
| 渲染 | 浏览器 Canvas + `ImageData` 软光栅（`Uint32` 视图交换 RGBA 写回）、z-buffer、方形 splat |
| 交互 | 单指拖动旋转、双指缩放/平移、双击复位、X/Y/Z 截面、点大小滑条、点击标点（弹窗填名称/描述）、导出/导入点位（localStorage） |
| 配色 | 与手机端同样的白主黄辅公式 |
| 服务端 | 只发文件 + 控制页/开关/文件列表；**不做任何压缩/建树/体素化** |
| 首次打开 | 页面打开**只拉文件列表**（`boot()` → `/files`），**不自动下载**；HUD 显示「未加载 · 点「全量下载」或「处理后下载」开始」，必须点按钮才下载 |

## 2. PCD1 网页策略

- **数据**：`loadFile(nm)` → `GET /files/<name>/pcd` **全量下载原始 252MB**（流式 `getReader()` 读，进度显示下载 MB/总 MB）→ 本地体素化（`pcdi_build.js` 的 `buildPcdiFromPcd`，移植 `pcd_index.cpp`，与手机 `local_pcdi.cpp` 同算法：3 级体素 4800/2400/1200mm、每体素 K=2/3/5 点抖动团）→ `parsePcdi()` 解析 → 整屏统一 LOD 渲染。
- **处理后下载**：点「处理后下载」→ `GET /files/<name>/pcdi2` **直接下载服务端预生成的 `.pcdi`（约 4.8MB）** → `parsePcdi()` 直接用，**不做体素化**（HUD 标 `[数据源:服务器处理后]`）。
- **本地导入**：`importPcdFile(file)` → `file.arrayBuffer()` → 同一个 `buildPcdiFromPcd` → `parsePcdi` → 渲染。
- **选层/渲染**：`pickLod()` 按相机距离（`n=dist/ext`）选整屏 LOD；渲染遍历当前 LOD 非空体素画 K 个点，z-buffer。
- **标点/截面/点大小**：全在本地；点位存 localStorage（`pcd_marks_v1`）。
- **小优化**：`render()` 有渲染签名快速路径（相机/截面/点大小/视口都没变时跳过整屏重绘，但会先 `updateLabels(); updateHud();` 更新标签与 HUD）。

## 3. PCD2 网页策略

- **数据**：`loadFile(nm)` → `GET /files/<name>/pcd` **全量下载原始 252MB** → **浏览器本地建八叉树**（`octree_build.js` 的 `buildOctreeFromPcd`，与手机 `local_build.cpp` 同算法：2m 密度着色 → 递归 8 叉 maxDepth=4/basePoints=2000 → 每节点 6 级 LOD 编码）→ `applyLocalIndex()` 设置 `localMode=true` → `localQuery()` 本地查询。
- **处理后下载（按需下发，与手机一致）**：`GET /octree/<name>/info` 取八叉树结构（约 240KB）→ 相机变化时 `POST /octree/<name>/query`（视锥 + SSE + 预算）→ `POST /octree/<name>/nodes_batch` **只下载当前视野需要的节点**（每批几分~几十 KB，随视野增量），**不下载 500MB、不建树**；HUD 标 `[数据源:服务器处理后·按需下发]` 并显示「已下发 N 点」。
- **本地导入**：`importPcdFile(file)` 同理。
- **本地查询** `localQuery(cv)`（不调服务端）：
  1. 视锥投影叶子节点 AABB → 面积 `area`；
  2. SSE 选层（sse=2.0）；屏幕密度上限 `dens = 0.075*(2/sse)^2`，`kpx = clamp(W*H/(1600*857),0.2,1.15)`；`want = area*dens*kpx`；
  3. 预算 **40 万点** 截断（与手机 App 的 `budget=400000` 一致）；
  4. 本地 `localReadNode()` 从内存 `Uint8Array` 解码（u16 dxyz + rgb565），每批 ≤40000 点，边读边画。
- **渲染**：`rebuildDraw()` 把已加载节点合成连续 `Float32Array xyz + Uint8Array rgb`；`render()` 遍历投影 + z-buffer + 方形点（点径 `clamp(W/1080*1.1*dotScale,0.5,4.5)`，预算 40 万点，与手机 native 一致）；`Uint32` 写像素；渲染签名快速路径（不变则只 `updateLabels(); updateHud()`）。
- **标点**：`pickPoint()` 遍历 `drawPts` 投影找 18px 容差内最近深度点 → 弹框填名称/描述 → 保存 → 标签（`#labels` 容器里的 `.marker-label` div，`const labels=[]` 数组管理）。
- 网页版建树实测很慢：22M 点纯 JS 单线程在 Mac 上 **约 110 秒**（Node 同算法：建八叉树 76s + LOD 编码 27s），因为 JS 单线程 + 大数据；手机 native C++ 建树只要 ~21 秒。这是浏览器 JS 的限制（不是浏览器性能差），可通过优化算法/Web Worker/WASM 改善。

## 4. 网页端 PCD1 vs PCD2 对比

| 维度 | PCD1 网页 | PCD2 网页 |
| --- | --- | --- |
| 浏览器端建索引 | `pcdi_build.js`：体素化（快，瞬时） | `octree_build.js`：建八叉树（纯 JS 约 110 秒） |
| 索引结构 | 3 级体素（4800/2400/1200mm） | 800 节点八叉树，6 级 LOD |
| 选层 | 整屏统一 LOD（`pickLod` 按距离） | 每节点 SSE + 密度 + 预算（40 万点） |
| 数据流 | 全量 252MB → 本地处理 | 全量 252MB → 本地处理 |
| 渲染量 | ~9.4 万主点 × K | 预算 40 万点（随视角/屏幕面积，约 10~40 万） |
| 点大小 | `rad = clamp(W/1080*1.1*dotScale, 0.5, 4.5)`（与手机 native 相同） | `rad = clamp(W/1080*1.1*dotScale, 0.5, 4.5)`（与手机 native 相同） |
| 标点 | 点击拾取（本地点集） | `localQuery` 加载的点集拾取，标签可点编辑 |
| 观感 | 均匀点阵感 | 真实点云、细节更多 |

---

## 三、服务端（两边一样，只发文件）

| 接口 | 用途 |
| --- | --- |
| `GET /`、`/viewer`、`/control`、`/api/server-info`、`/api/config`、`/api/shutdown`、`/desktop` | 控制页、查看器、开关、文件列表/配置 |
| `GET /files` | 文件列表（`Map` 目录下 `*.pcd`） |
| `GET /files/<name>/pcd` | **发原始 `.pcd`**（252MB，支持 Range，1MB 分块，`TCP_NODELAY`+4MB send buf）——全量下载用 |
| `GET /files/<name>/pcdi2`（PCD1 新增） | **服务器处理后下载**：发预生成 `.pcdi`（约 4.8MB，读 `PCD1/cache`），支持 Range |
| `GET /octree/<name>/info`、`POST /octree/<name>/query`、`POST /octree/<name>/nodes_batch` | **PCD2 处理后下载（按需下发）**：手机与网页都用这套；`info` 取结构，`query` 视锥选层，`nodes_batch` 只发视野内节点（看多少下多少） |
| `GET /octree/<name>/pack`（PCD2 备用） | 整包流式发预打包八叉树 `OCP2`（header+index+u64+u64+nodes.bin）——仅备用，手机/网页当前不走 |
| `GET /pcdi_build.js`（PCD1）/ `GET /octree_build.js`（PCD2） | 网页本地建索引脚本 |
| `GET /progress` | 转换进度 JSON |
| 旧接口（保留，网页已不走）：PCD1 `/files/<name>/pcdi|meta|points`；PCD2 `/octree/<name>/info|query|nodes|nodes_batch|progress` | 只读预生成缓存/兼容 |

- 服务参数：PCD1 `--port 8770 --dir Map --cache PCD1/cache`；PCD2 `--port 8782 --dir Map --cache PCD2/octree_cache_root`。
- `octree_cache_root/oct_<hash>/` 里预生成的 `index.bin`+`nodes.bin` 仅供旧路径/兼容，手机和网页都不依赖它（手机/网页已改成自己本地建树）。
- 带宽：服务端本机 localhost 发文件可达 600MB/s；手机 Wi-Fi 实测 ~1.3MB/s（瓶颈在 Wi-Fi 空口，不是服务端）；USB adb 直连 ~26MB/s。

---

## 四、目录与主要文件

```
PCD-Reader/
├── Map/map.pcd                 共用点云（2203 万点，约 252MB）
├── PCD1/                       PCD1
│   ├── server/{server.py, viewer.html, pcdi_build.js, control.html, pcd_index.cpp, pcd_index}
│   ├── android/                手机 App（com.pcdreader.viewer）
│   │   └── app/src/main/{java/.../{MainActivity,PcdServerClient}.java, jni/{pcd_render.cpp, local_pcdi.cpp}}
│   └── cache/                  .pcdi 索引缓存
├── PCD2/                       PCD2
│   ├── server/{server.py, viewer.html, octree_build.js, control.html, octree_index.cpp, octree_index}
│   ├── android/                手机 App（com.pcdreader.viewer2）
│   │   └── app/src/main/{java/.../{MainActivity,LocalOctree,PcdServerClient}.java, jni/{pcd_render.cpp, local_build.cpp}}
│   └── octree_cache_root/      八叉树缓存（index.bin + nodes.bin）
├── MindCloud Go/               参考 APK 反编译产物与《MindCloudGo_数据策略.md》
├── other/                      截图与 .miora 文件
├── PCD1_PCD2_说明.md           本文档
└── .workbuddy/                 项目记忆日志
```

- 桌面入口：`PCD服务开关.app`、`PCD查看器.app`、`PCD#2服务开关.app`、`PCD#2查看器.app`。
- 可调环境变量：`PCD2_DENSITY`（默认 0.075，屏幕密度上限）。

---

## 五、问题调查记录（2026-12-31）

> 以下为**已验证**结论；当时只查不改代码，记录在此备查。

### 1. PCD2 手机 App 运行中闪退（native crash）

**现象**：PCD2 手机 App 运行一会儿闪退（PCD1 不闪退）。

**证据**
- `adb logcat -b crash` 抓到：`Fatal signal 11 (SIGSEGV), code 1 (SEGV_MAPERR), fault addr 0x74d4decdac`，栈顶 `Java_com_pcdreader_viewer2_MainActivity_nativeRender__nativeRender+2100` → `nativeRender`。
- 反汇编 `libpcdrender.so`（arm64）确认 `0x1aec4` 是 `str w24, [x8, w11, uxtw #2]`：写 `g_cbuf[(size_t)yy*W + xx] = c1`。
- 对应源码 `PCD2/android/app/src/main/jni/pcd_render.cpp` 的 `renderOctreeFrame()` 里**标记点十字线**循环（约 329-333 行）：
  ```cpp
  for (int k = -rr; k <= rr; k++) {
      int x1 = sx + k, y1 = sy; if (x1 >= 0 && x1 < W) g_cbuf[(size_t)y1 * W + x1] = c1;  // y1 没检查
      int x2 = sx, y2 = sy + k; if (y2 >= 0 && y2 < H) g_cbuf[(size_t)y2 * W + x2] = c1;  // x2 没检查
  }
  ```
  而 `sx, sy` 只做了宽松判断（`sx/sy ∈ [-30, W+30]`），所以 `y1=sy` 或 `x2=sx` 可以越出 `[0,W)`/`[0,H)`；`g_cbuf` 只按 `W*H` 分配，越界写到相邻内存 → SIGSEGV。
- 触发条件：设备上存有标点（`files/markers.json` 现有 3 个点位），`renderOctreeFrame` 每帧都画标记；十字线 k 到 ±rr（rr≥6），当标记投影靠近/越出屏幕边缘时必然越界。
- 同函数里另一处十字循环（`x1 = sx+k, y1 = sy`）也有同样的 `y1` 未检查问题；`renderFrame()`（体素模式 PCD1）的标记绘制有 `yy` 检查，所以 PCD1 不崩。
- 设备环境：Redmi cannon（Android 12, arm64, 1080×2340, ~7.7GB 内存），非内存不足（`dumpsys meminfo` 无异常）。

**结论**：闪退是 `pcd_render.cpp` `renderOctreeFrame()` 标记点十字线的边界检查缺失（`y1` / `x2` 未判），与网络/内存无关。**修法**：两行分别补 `y1 >= 0 && y1 < H`、`x2 >= 0 && x2 < W` 的完整判断。

### 2. PCD2 手机显示效果为什么比网页好（同一份八叉树数据）

两边算法一致（视锥 + SSE=2.0 + 密度 0.075 + 预算截断），但实测渲染像素不同：

| 项 | 手机 App（native） | 网页（Canvas） |
| --- | --- | --- |
| 每帧点数预算 | **400,000**（`requestLocalQuery` 里 `budget = 400000`） | **1,500,000**（`BUDGET = 1500000`） |
| 点径 | `dotPx = W/1080 * 1.1 * dotScale`（W=1080 → **1.1px**） | `rad = clamp(W/1080*0.75*(1+(dist/ext-1)*0.06), 0.55, 1.3) * dotScale`（1600 宽 → 约 1.1px，但随距离放大到 1.3） |
| 视口尺寸 | `Wv = min(w,1080)`，`Hv = h/scale` | `W = cssW * min(dpr,2)` |

**实测对比**（同视角、同为"全量下载/本地建树"）：
- 手机截图（1080×2340）与网页截图（1400×757）放大单点区后，手机点更小更实、颗粒清晰（亮点密度比 0.554）；网页点略大略糊（亮点密度比 0.512、点团更连片）。
- 原因核心：**网页点径随相机距离放大系数 0.06 额外增大且上限 1.3px，且网页每帧预算 150 万点（比手机多 3.75 倍）**；手机 40 万点配上 1.1px 小点，单点更独立、细节更锐利。
- 另一因素：网页 `dpr` 上限 2，高分屏上 `W` 更大但 `rad` 按 `W/1080` 计算被 `min(1.3)` 封顶，点相对更小/更糊；手机是等比例 `Wv=1080` 固定缓冲。

**结论**：不是数据/算法差异，是**点径公式与每帧点数预算**不同——手机点更细（1.1px 固定、预算 40 万），网页点更粗（距离放大到 1.3px、预算 150 万）。可统一两边的 `dotPx`/`BUDGET` 来对齐观感。

**已修复（2026-12-31 晚，已上线；下表为修复前的实测值，保留作为对照）**
- 闪退：`pcd_render.cpp` 的标记十字线两处补上完整边界检查（`x1/y1`、`x2/y2` 都判 `0..W/H-1`），PCD1/PCD2 的 native 均已修，NDK 重编三架构 `libpcdrender.so` 并重装 APK。
- 观感对齐：网页 `BUDGET` 150 万 → **40 万**；点径改为与手机相同 `clamp(W/1080*1.1*dotScale, 0.5, 4.5)`（不再随距离放大），PCD1/PCD2 两个 `viewer.html` 都改了。
- 验证：手机（竖屏 1080×2340）与网页（同样竖屏比例打开）处理后下载均为白主黄辅、点径一致；网页横屏时因视口面积小、want 少而天然点数少（正常）。

---

## 六、八叉树对手机的硬件要求 & 「PCD 硬件检测」App

八叉树（PCD2）比体素（PCD1）吃硬件，主要体现在 **内存、CPU、GPU/内存带宽、磁盘** 四方面。按实测（`Map/map.pcd` 2203 万点、800 节点八叉树、6 级 LOD、每帧预算 40 万点）给出参考门槛：

| 维度 | PCD1（体素） | PCD2（八叉树） |
| --- | --- | --- |
| 内存 | ~4.8MB 索引，JVM 堆余量很小 | **建议 6GB+ 总内存**：原始 pcd（252MB）+ 节点（~500MB）+ 解码/渲染缓冲；低内存机（<4GB）易 OOM/被杀 |
| CPU | 体素化毫秒级，几乎不挑 | **全量下载后手机本地建树 ~21 秒**（8 核）；单帧查询（视锥+SSE+密度+预算）约 7~48ms，纯 Java |
| GPU / 内存带宽 | 渲染 ~9 万主点×K，负载低 | 每帧 **40 万点** 软件渲染（手机是 CPU 画像素）；点径 1.1px；内存带宽 ~1.8GB/s 的机器能跑但帧率一般 |
| 磁盘 | 252MB（原文件）+ 4.8MB | 252MB + ~500MB 节点（或处理后下载按需不落盘） |
| 适用设备 | 低配手机流畅 | **中高端**（内存 ≥6GB、CPU 中端以上）；低配建议用 PCD1，或用 PCD2 的「处理后下载」（免建树） |

### 「PCD 硬件检测」App（`PCD HardTest/Android`）

- 目的：**不用任何 pcd 文件**也能判断这台手机更适合 PCD1 还是 PCD2。
- 位置：`PCD HardTest/android`（包名 `com.pcdreader.hardtest`，标签「PCD 硬件检测」）。界面只有一个「开始检测」按钮，结果只显示 **PCD2（八叉树）** 或 **PCD1（体素）**。
- 测什么/怎么判：
  - **内存**：总内存（`/proc/meminfo`）、可用内存、应用堆上限（`ActivityManager.getMemoryClass`）。
  - **CPU**：单线程/多线程整数运算（Mops/s）。
  - **渲染**：复用 `libpcdrender.so` 的八叉树渲染器，在 1280×2400 视口跑 **40 万点（= PCD2 每帧预算）**，native 内计时一帧。
  - **建树**：用 50 万点合成 pcd 现场建一次八叉树，按线性比例推算 2203 万点（= `map.pcd`）的建树时间。
- 判定（任一命中 → **PCD1**，全部通过 → **PCD2**）：
  - 内存吃紧：总 < 4GB、或可用 < 1.2GB、或 **应用堆 < 320MB**（PCD2 节点 ~500MB + 原始 252MB，堆小的机子会被系统杀/OOM）
  - 渲染 40 万点一帧 > 150ms（掉帧/卡顿）
  - 建树推算 2203 万点 > 60 秒
  - CPU 单线程 < 30 Mops/s，或综合分 < 55
- 实测这台手机（Xiaomi M2007J22C / Android 12 / 8 核 / 7.6GB）：应用堆仅 256MB、内存可用 ~2.9GB → **判 PCD1（体素）**；与此前 PCD2 手机卡顿闪退的实际情况一致（闪退主因就是内存/堆吃紧 + 每帧 40 万点）。
