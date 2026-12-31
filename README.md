# PCD-Reader

一份 2203 万点的点云（`Map/map.pcd`，252 MB）的两种查看方案：**PCD1（体素网格）** 与 **PCD2（八叉树，仿 MindCloud Go）**，各配有 **安卓 App** 与 **电脑网页查看器**，服务端只负责发文件。

详细设计与实现见 [`PCD1_PCD2_说明.md`](PCD1_PCD2_说明.md)。

---

## 数据流（一句话）

**全量接收原始 `.pcd` → 本地建索引 → 本地渲染**。手机/网页从服务器下载原始 pcd（或从本地导入 pcd），之后所有建索引、查询、渲染、交互都在本地完成，渲染阶段不再请求服务端。

```
                  ┌── 服务器：GET /files/<name>/pcd（252MB 原始 pcd）
数据源（二选一）──┤
                  └── 本地导入：用户选 .pcd（手机 PCD/map.pcd，网页本地文件）
                         │
         ┌───────────────┴───────────────┐
         │ PCD1                          │ PCD2
         ▼                               ▼
  本地体素化（3 级体素）            本地建八叉树（800 节点，6 级 LOD）
  手机 local_pcdi.cpp              手机 local_build.cpp
  网页 pcdi_build.js               网页 octree_build.js
         │                               │
         ▼                               ▼
  整屏统一 LOD 渲染              每节点 SSE + 密度 + 预算 查询 → 渲染
```

## PCD1 vs PCD2

| | PCD1 | PCD2 |
| --- | --- | --- |
| 核心思想 | 体素网格：4800 / 2400 / 1200 mm 三级，每体素 K=2/3/5 个抖动点 | 八叉树：maxDepth=4、basePoints=2000，每节点 6 级 LOD |
| 索引结构 | `.pcdi`（约 4.8 MB） | `index.bin`（800 节点 × 72B）+ `nodes.bin`（约 496 MB） |
| 选层 | 整屏统一 LOD（按相机距离） | 每节点独立 LOD：视锥 + SSE + 屏幕密度上限 + 预算 |
| 预算 | 无（全量） | 网页与手机一致，40 万点（点径同为 `clamp(W/1080*1.1*dotScale, 0.5, 4.5)`） |
| 标点拾取 | 体素网格 | 八叉树点集（手机）/ 本地查询点集（网页） |
| 观感 | 均匀、点阵感、满 | 真实点云、细节多、局部颗粒感 |
| 手机建索引耗时 | 体素化瞬时 | 约 21 秒（22M 点 / 800 节点 / 496 MB） |

**体素 vs 八叉树（一句话）**：体素把空间切成规则小方块、每块放固定几个点（质心+抖动）→ 点阵感、均匀、满，但丢失原始细节；八叉树按空间递归切 8 叉、节点保留真实点、每个节点独立 LOD → 真实点云、细节多，代价是建树慢（手机约 21 秒）、节点文件大（496MB）、**硬件要求更高**（内存/磁盘/CPU/GPU 都更吃，建议中高端设备）。详细异同见 [`PCD1_PCD2_说明.md`](PCD1_PCD2_说明.md) 的「体素风格 vs 八叉树：异同」一节。

## 目录结构

```
PCD-Reader/
├── Map/map.pcd                 共用点云（2203 万点，252 MB，x/y/z f32，无颜色）
├── PCD1/
│   ├── server/                 server.py、viewer.html、control.html、pcdi_build.js、pcd_index.cpp
│   ├── android/                安卓 App（com.pcdreader.viewer）
│   └── cache/                  .pcdi 缓存（自动生成，已忽略）
├── PCD2/
│   ├── server/                 server.py、viewer.html、control.html、octree_build.js、octree_index.cpp
│   ├── android/                安卓 App（com.pcdreader.viewer2）
│   └── octree_cache_root/      八叉树缓存（自动生成，已忽略）
├── MindCloud Go/               参考 APK 反编译产物与《数据策略》分析文档
├── PCD1_PCD2_说明.md           详细说明文档（分「手机 APP」与「网页 APP」两大部分）
└── README.md
```

## 快速开始

### 服务端

```bash
# PCD1（端口 8770）
python3 PCD1/server/server.py --port 8770 --dir Map --cache PCD1/cache

# PCD2（端口 8782）
python3 PCD2/server/server.py --port 8782 --dir Map --cache PCD2/octree_cache_root
```

- **控制页 / 开关**：`http://<电脑IP>:8770/`、`http://<电脑IP>:8782/`
- **网页查看器**：`http://<电脑IP>:8770/viewer`、`http://<电脑IP>:8782/viewer`
- 服务端接口只有：`/files/<name>/pcd`（发原始 pcd，支持 Range）、`/files`、`/api/*`、网页与静态资源；**不做任何压缩/建树**。

### 安卓 App

| App | 包名 | 默认服务器端口 |
| --- | --- | --- |
| PCD 查看器（PCD1） | `com.pcdreader.viewer` | 8770 |
| PCD 查看器 #2（PCD2） | `com.pcdreader.viewer2` | 8782 |

- 打开 App 默认黑色空白界面。
- 点「服务器地址」→ 输入电脑 IP/端口确认 → **只保存地址**（不自动加载）。
- 点「全量下载」→ 下载原始 `map.pcd`（252 MB）→ 手机本地建索引（体素/八叉树）。
- 点「服务器处理后下载」→ 服务器直接发处理好的数据（PCD1 约 4.8MB 的 `.pcdi`；PCD2 就是按需下发：加载什么就下载什么，每批几十 MB）→ 手机直接用，不建索引。
- 「取消加载」：无论服务器下载还是本地导入，点击即**强制取消**当前加载。
- 点「导入 pcd」→ 从手机文件管理选（默认 `PCD/` 目录下的 `map.pcd`）。
- 「重新加载」只重载**本次会话中上次选择的数据**；本次会话没选过（含重新打开 App）会提示「无上一次外部数据记录」。
- 进度显示 `下载 pcd… 45% (120.3/252.2 MB) · 1.2 MB/s`；右上角显示 `map.pcd  (252MB)`。

### 网页

- 打开 `/viewer` 只拉取文件列表、**不自动下载**；点「全量下载」（原始 252MB，浏览器本地建索引）或「处理后下载」（PCD1 预生成 `.pcdi` 4.8MB；PCD2 按视锥按需下发，看多少下多少）才开始；也可点「导入 pcd 文件」本地导入。
- 按钮：**服务器地址**（只保存地址）、**全量下载**（原始 pcd，本地建索引）、**处理后下载**（PCD1 预生成 `.pcdi`；PCD2 按需下发八叉树，看多少下多少，不建索引）、**取消加载**（强中断下载/建索引）。
- 页面 HUD 显示 `[数据源:服务器全量]` / `[数据源:服务器处理后]` / `[数据源:本地导入]`。

## 交互

- 单指拖动旋转、双指捏合缩放 / 平移、双击复位
- X / Y / Z 截面
- 点大小滑条（0.1× ~ 2.0×）
- 点击「标点」→ 点选位置 → 填名称/描述 → 保存；支持清点、导出/导入点位
- 配色：白为主、黄为辅，按高度 + 2m 网格密度计算

## 构建

```bash
# 编译安卓 APK（需要 Android SDK + NDK）
cd PCD1/android && ./gradlew assembleDebug
cd PCD2/android && ./gradlew assembleDebug
```

- 原生渲染库：`PCD1/android/app/src/main/jni/pcd_render.cpp`、`PCD2/android/app/src/main/jni/pcd_render.cpp`
- 本地建索引：`PCD1/.../jni/local_pcdi.cpp`、`PCD2/.../jni/local_build.cpp`
- 网页本地建索引：`PCD1/server/pcdi_build.js`、`PCD2/server/octree_build.js`

## 注意事项

- **大文件走 Git LFS**：`Map/map.pcd`（252 MB）、`MindCloud Go/MindCloudGo_V1.6.12.apk`（121 MB）、所有 `*.so`（含 `libmcg_engine.so` 63 MB）。克隆前请安装 git-lfs：`git lfs install && git clone ...`。
- `PCD1/cache/`、`PCD2/octree_cache_root/`、`build/`、`*.apk`（除 MindCloud Go 的）等自动生成内容已加入 `.gitignore`。
- 带宽说明：服务端本机发文件可达 600 MB/s；手机 Wi-Fi 实测约 1.3 MB/s（瓶颈在 Wi-Fi 空口）；USB（adb）约 26 MB/s。

## 许可证

本项目采用 [Apache License 2.0](LICENSE)。

### 八叉树硬件要求 & 检测 App

八叉树（PCD2）对手机要求更高：建议 **6GB+ 内存**、中端以上 CPU；原始 pcd 252MB + 节点 ~500MB，手机本地建树约 21 秒、每帧渲染 40 万点。低配机建议用 PCD1（体素，~4.8MB 索引）。

`PCD HardTest/android` 是「PCD 硬件检测」App：**不需要 pcd 文件**，测内存/应用堆、CPU 单/多线程、40 万点渲染一帧耗时、50 万点建树推算 2203 万点耗时，只给出结论 **PCD2（八叉树）** 或 **PCD1（体素）**。判定：内存吃紧（总<4GB / 可用<1.2GB / 应用堆<320MB）、渲染>150ms、建树>60s、CPU 单线程<30、综合<55，任一命中 → PCD1。
