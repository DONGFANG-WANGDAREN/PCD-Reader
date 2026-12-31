# MindCloud Go 获取 / 处理 / 显示数据 策略

> 说明：本文件基于对 `MindCloudGo_V1.6.12.apk`（v1.6.12）的反编译产物 `apktool_反编译`（smali + 资源 + 原生库）与 `jadx_反编译`（Java 反编译）以及 `libmcg_engine.so`（约 63MB 自研原生引擎）的静态分析整理，仅用于理解其技术策略，不涉及任何代码复用。

---

## 0. 应用总体架构

| 层 | 组成 | 职责 |
| --- | --- | --- |
| UI / 业务 | Flutter（`libflutter.so` + `libapp.so`），Dart 侧页面 | 项目列表、设置、设备连接、测量/标注、播放等 |
| 桥接 | `com.mindcloudgo.go.MainActivity` + `McgNative`（约 300 个 `native*` JNI 方法） | 接收 Flutter 方法通道调用，转发给原生引擎 |
| 原生引擎 | `libmcg_engine.so`：`CCloudRenderer`（渲染/相机/测量/裁剪）、`CPcManager`（八叉树与点云管理）、`CIBOctree`（八叉树树结构/查询/读写）、`COSGCloudNode`（OSG 场景节点）、`CPointCloudCropper`、`CMeshManager` 等 | 解析、建树、裁剪、调度、渲染 |
| 第三方/基础库 | OpenSceneGraph（OSG + osgDB + DatabasePager + PagedLOD）、GDAL/OGR（坐标系 EPSG 数据库）、PROJ、OpenCV、Draco（点云压缩）、LASlib/LAStools、libusb（Odin 设备）等 | 场景图/分页、投影转换、图像/网格处理、点云压缩、LAS 读写、设备通信 |

核心特点：**这是"实时采集 + 本机落盘 + 八叉树按需渲染"的全栈引擎**，不是简单的文件查看器。引擎同时支持：
- 实时扫描（Odin/Lidar 设备，`nativeConnectOdin`、`nativeStartLasSimulation`、`[Realtime]` 线程）产生点云帧并增量建树；
- 导入已有数据：`nativeLoadLAS`、`nativeLoadOctree`、`nativeImportLxProject`（LiveScan/Re3D LX 项目）；
- 项目化管理：`nativeCreateProject` / `nativeOpenProject` / `nativeCloseProject` / `nativeDeleteProject` / `nativeExportProjectCloud` / `nativeSaveCroppedProject`，项目目录持久化点云与标定。

> **一句话结论**：MindCloud Go 是 **先把外部数据（设备流 / LAS / 项目 / 八叉树文件）全量接收进手机，之后所有处理（建八叉树、落盘、视锥/SSE/预算选层、读节点、渲染、测量）都在 App 内完成**，服务器不参与点云处理（只辅助全景图/标定等少量内容）。PCD2 的手机端与网页端与它同构，只是数据源换成"从服务端一次性下载原始 `.pcd`（或本地导入）"。

---

## 一、获取数据（Ingest）策略

### 1. 数据来源

| 来源 | 入口 | 说明 |
| --- | --- | --- |
| 实时设备扫描 | `nativeConnectDevice*`、`nativeConnectOdin`、`nativeStartLasSimulation`、`nativeStartBagReplay`、`nativeLoadBagReplaySource` | Odin 等激光/全景设备，帧数据经 `TPointCloudFrame`（点云帧）进入 `CPcManager::SubmitBuildRequest` / `_BuildFromFrames` 增量建树；`[Realtime] Tree build` 线程负责实时建树 |
| LAS/LAZ | `nativeLoadLAS(path, octreePath)`、`nativeLoadLas` | `CIBOctree::readLASHeader` + `initFromLAS`，用 LASlib 读取，按 LAS 的 quadtree/octree 结构组织 |
| 已有八叉树 | `nativeLoadOctree(path)` → `CPcManager::LoadOctreeFile`、`LoadStaticDiskOctreeFile` | 直接加载 `.iboct` 八叉树文件（`MCG_IBOctree` 魔数/版本校验），秒开大场景 |
| 项目 | `nativeOpenProject` → `OpenProjectAsync` 异步加载（校验 `projectConfig.json`，自动加载 calib） | 项目目录内已持久化的点云/标定/标记 |
| LX 项目导入 | `nativeImportLxProject` | 解析标定文件、读取 `c.bin` 源记录、批量写入 |
| 调试/测试 | `nativeDebugLoadTree`、`nativeLoadTestConfig` | 调试用 |

### 2. 存储位置与文件组织

- 项目目录：`CreateProject(parentDir, projectName)` 创建，`projectConfig.json` 保存项目配置（体素大小 `voxelSize` 校验等）；关闭再打开即恢复。
- 临时/运行时目录：`nativeSetTempDir`；引擎运行期在项目/临时目录产生：
  - 八叉树文件：`.iboct`（静态磁盘八叉树，含 `MCG_IBOctree` 头）
  - 中间点文件：`.ibpts`（建树过程中的点临时文件）、`_lod.bin`（LOD 数据）
- 八叉树"内存 + 磁盘"两级：
  - `RAM octree`：实时帧构建、内存中的活动树（`SetRamOctreeMaxCount` 限数量，`SetRamOctreeMergeCount` 控制合并阈值）
  - `Disk octree` / `static Disk octree`：`_MergeToDiskOctree` / `MergeAllRamToDisk` 将 RAM 树异步落盘；`PromoteToStaticDiskOctrees` 提升为静态磁盘树；磁盘树加载走 `LoadStaticDiskOctreeFile`（加载成功/失败有日志）
  - `ClearPreview` 路径：`ConsolidatePreviewClearToDisk` 将预览数据合并落盘（downsample+denoise 后建树）
- 数据组织：按时间/片段拆成多棵树（diskOctree 列表），`CPcManager::GetDiskOctreeFilePaths()` 管理；空间大范围用多棵磁盘八叉树拼接。

### 3. 下载/网络与本地缓存

- 引擎本身以本地文件为主，但也有远程资源访问（OSG `FileCache`、`DatabasePager`、`requestNodeFile`，带远端资源缓存 TTL 配置）；
- `nativeLoadBagReplaySource`/`nativeStartBagReplay` 支持回放录制包；
- 全景图请求 `nativeRequestPanoImage` / `PanoPick` 按需拉取。

---

## 二、处理数据（Process）策略

### 1. 点云数据模型

- 点结构 `IBPoint`（`std::vector<IBPoint>`）：位置 + 颜色/强度/属性；
- 每帧为 `TPointCloudFrame`（含位姿 `TPose`），经 `CPcManager::_BuildFromFrames` 构建 RAM 八叉树；
- 异常点过滤：`invalid points (NaN/Inf or |coord|>1e6) before BuildTree`（建树前剔除 NaN/Inf/超大坐标）；
- 包围盒稳健化：`computeRobustBBox` + `applyRobustBBox`（剔除离群点后再定 bbox，避免离群点撑大范围）。

### 2. 八叉树构建（`CIBOctree`）

- 入口：`BuildTree(cloud, dir)` / `BuildTree(file, dir)`、`BuildTreeInMemory`、`buildTreeBottomUp`、`buildNodeRecursive(nodeIdx, depth, bbox, ...)`；
- 流程：
  1. `countPointsPerCell` 统计每格点数（决定细分）；
  2. `distributeCloudToMemory` / `distributePointsToMemory` 把点分发到子节点（8 叉递归细分），临时写入 `.ibpts` 文件；
  3. `buildLODData` / `buildLODDataInMemory` 为每节点构建多级 LOD 数据（`LOD data built`，LOD 数据存 `_lod.bin`），层级深度上限有自定义检查（"cells too high, clamping to 8"——LOD 深度封顶 8）；
  4. `mergeToFinalFile` 合并为最终 `.iboct` 文件（`MCG_IBOctree`）；
  5. 压缩开关：`CIBOctree::s_compressionEnabled`、`nativeEnablePointCloudCompress`（点云压缩，结合 Draco 编解码）。
- 裁剪/合并：`CPointCloudCropper`（`_CropFromOctree`、`_BuildAndWriteDiskTree`、`BuildAndWriteDiskTree`）按多边形/盒子裁剪并生成新的磁盘树；`_MergeDiskOctrees` 合并重叠磁盘树（`DiskMerge overlap downsample` 重叠区降采样）。

### 3. 降采样 / 去噪 / 体素化

- `nativeSetDownsampleResolution` / `nativeGetDownsampleResolution`、`McgEstimateDownsampledPointCount`（估算降采样后点数）；`PointCloudDownSample` / `PointCloudDownSampleDenoise`（体素网格降采样+去噪，`downsample+denoise` 日志）；
- `nativeSetVoxelSize` / `nativeGetVoxelSize`、`nativeSetBuildThreshold` / `nativeSetBuildTakeRatio`（建树阈值与取样比率：控制建树时的抽点/预算）；
- 半径滤波：`McgRadiusFilter::FilterInPlace`（离群点/半径滤波）；`_MergeToDiskOctree: filtered ...`；
- 高程范围：`nativeSetElevationRange` / `nativeSetMaxDisplayHeight`（按高程裁剪显示范围）；
- 切片/裁剪：CAD 模式 `nativeEnterCadMode` + `SetCadSlicePosition/Thickness`（截面）；`nativeEnableClipBox` / `nativeComputeCutaway`（裁剪盒/剖切）；`nativeCropPointCloud`（裁剪成新工程）。

### 4. 坐标系与几何

- 内置完整 EPSG 数据库（GDAL/OGR）与 PROJ 变换：`nativeProjectSurveyEnu`、`nativeExportSurveyCrs`、`McgCoordinateEnuToLla`、`McgCoordinateTransform*`（高斯/墨卡托/朗伯/斜方位投影等）、高程基准拟合（`SetHeightFittingMethod`）；
- 点云坐标转换 `nativeSetRtkInfo`、ENU/Lla 互转，支持测绘级 CRS。

### 5. 统计与查询

- `nativeGetPointCloudCounts` 返回 `[tempCount, octreeCount, renderingCount]`（临时点、八叉树点、渲染中点数，用于保存状态/性能面板）；
- `nativeGetCloudZRange`、`nativeGetMeshStats`、`nativeGetSystemUsage`（内存/CPU 统计）。

---

## 三、显示数据（Render）策略

### 1. 渲染框架

- 基于 **OpenSceneGraph**：`CCloudRenderer` 管理场景（`CloudRendererScene`）、相机（`SetFov`、`SetProjectionMode` 透视/正交、`SetViewOrientation`、`EnterTopOrthoView`）、事件（`MouseEvent`/`TouchEvent`/`ScrollEvent`）；
- 点云以 `COSGCloudNode` 挂到场景图（`buildGeometry`/`setPoints`），几何体用 `GL_VERTEX_PROGRAM_POINT_SIZE` 点精灵（点渲染 shader：`gl_PointSize = pointSize * u_xrayPointScale`，`gl_PointCoord` 圆形点）；
- 渲染线程 + 更新线程 + 加载线程 + 搜索线程分别独立（`_StateUpdateLoop`、`LoaderThreadFunc`、`SearchThreadFunc`、`UpdateThreadFunc`），事件用 `PostToRenderThread` 队列投递；
- EDL（Eye-Dome Lighting）深度轮廓增强：`SetEdlEnabled/Radius/Strength`（shader 里 `exp(-u_edlStrength * obs)`），让点云空间感/层次更明显。

### 2. 可见性、LOD 与预算（核心）

- **视锥查询**：`CPcManager::QueryFrustum(planes...)` → `CIBOctree::QueryFrustumNodes(planes, ...)` → `queryRecursive(...)` 递归遍历八叉树，只返回视锥内可见的节点列表；`CCloudRenderer::_ExtractFrustumPlanes` 从相机矩阵提取 6 平面；`augment: ComputeWorldFrustumPlanes failed, fallback no point cull / no octree query` 说明没有视锥时退化为不裁剪；
- **屏幕空间误差（SSE）选层**：`nativeSetSseThreshold` / `SetSseThreshold` / `CPcManager::_ApplySseToAll`——用屏幕空间误差阈值决定节点 LOD 级别（离得近细分、离得远用粗 LOD）；
- **点预算**：`nativeSetMaxPointBudget`（最大点数预算）/ `nativeGetMaxPointBudget`，**预算裁剪日志 `BudgetCutoff:`** 表示超出预算时截断（与 PCD2 的预算兜底类似）；
- **分层/增量加载**：`ReadNodeDataBatch(vector<CIBNode>)` 批量读节点数据（每批一个节点集合），异步获取后放入场景（`DatabasePager` / `PagedLOD` 机制，`PagedLOD` 子节点按距离切换）；
- **LOD 数据**：每个节点构建多级 LOD（`buildLODData`），渲染时按相机距离/SSE 选级；`LOD data built` 标志构建完成；
- **剔除**：OSG `CullVisitor` 视锥剔除 + `ExpirePagedLODsVisitor` 回收过期分页节点（`removeExpiredSubgraphs` 释放内存/显存）。

### 3. 着色与可视化模式

- `nativeSetRenderMode(mode, r, g, b)` → `CCloudRenderer::SetRenderMode(ERenderMode)`，shader 中的渲染分支：
  - 0 RGB（真彩色 `MCG_COLOR.rgb`）
  - 1 Gray（灰度）
  - 2 Intensity（强度 `MCG_COLOR.a` 映射到色带 `u_rampTex`）
  - 3 Elevation（按 Z 归一 `nz=(z-u_minZ)/(u_maxZ-u_minZ)` 映射色带，高程分层设色）
  - 4 SolidColor（单色 `u_solidColor`）
- `nativeSetElevationColorMap`、`nativeSetColorMap`（高程/强度色带纹理 `u_rampTex`）；
- X-Ray 透视模式：`SetXRayEnabled` + `SetXRayParams(range, whitePoint, contrast, pointScale)`，shader 里按距离衰减 `t = d/range`、对数色调映射、核函数 `exp(-u_xraySplatFalloff * r²)`，用于穿透看内部结构/管线；
- 透明与混合：`nativeSetAlpha`（点云整体透明度）；
- 点大小：`nativeSetPointSize`（默认 2.0），`nativeSetMagnifierMode`（放大镜）；EDL 增强；
- 背景色：`nativeSetBackgroundColor`。

### 4. 交互与测量叠加

- 拾取：`PanoPick`、`CRayPickAccumulator`（射线拾取累加器，多候选点按桶统计 + `FilterOutliers` 去离群）、`PanoPick octree fallback`（未命中时回退到八叉树查询）；
- 标注：控制点 `AddControlPoint`、全景标记 `AddPanoMark/SubMark`、森林标记 `AddForestMark`、视频测量点 `AddVideoMeasurePoint`、RTK 标记；均可点击定位/删除；
- 测量：`EnableMeasure(type/unit)`、`MeasureTool::_PickPoint`（点到点/点到面/面积/体积等，`CMeasureTool`）；`[ProjectWrite]` 线程异步写回项目；
- 轨迹/位姿回放：`StartPlayback`/`UpdatePlaybackPose`/`SeekPlayback`/`SetPlaybackSpeed`，设备模型位姿跟随（`SetFollowEnabled`、`SetFpvPitchAngle`）；
- 网格（Mesh）：`SetMeshVisible`、`SetMeshAlpha`、`SetMeshWireframe`、`nativeSetMeshWireframe`，TSDF 体素融合 `CTsdfVolume::IntegrateFrame`（扫描建网格）；
- 裁剪盒交互：`StartClipBoxEdit`/`EnterCropMode`（俯视多边形选择裁剪）。

### 5. 显示性能与内存

- 数据规模控制：`SetRamOctreeMaxCount`（内存树数量）、`SetMaxPreviewBuffer`/`GetRecommendedMaxPreviewBuffer`（预览缓冲）、`SetMaxPointBudget`（点数上限）、`SetPointSize`（点大小控制屏幕填充）；
- 过期回收：`removeExpiredSubgraphs`、`ExpirePagedLODsVisitor`、`unloaded=`/`loaded=` 统计，节点按距离出视锥后释放；
- 设备适配：`nativeInitRenderer`/`InitRendererMobile`/`InitRendererEmbedded` 不同初始化路径；`GetSystemUsage` 采集 CPU/内存；
- 降采样与顶点缓冲：`SetDownsampleResolution` 控制显示精度，`Allocating new glBufferData()` 管理显存缓冲。

---

## 四、与 PCD1 / PCD2 的对照

PCD1/PCD2 都是**全量接收原始 `.pcd` → 本地建索引 → 本地渲染**，服务端只负责发文件；PCD2 的手机端/网页端与 MindCloud Go 同构（只换了数据源），PCD1 是体素网格路线。

| 维度 | MindCloud Go | PCD1 | PCD2 |
| --- | --- | --- | --- |
| 定位 | 全功能采集/处理/查看商业引擎 | 极简查看器（体素网格） | 极简查看器（八叉树，仿 MindCloud Go） |
| 数据源 | 设备实时帧 / LAS / 项目 / 八叉树（手机本地） | 服务器 `GET /files/<name>/pcd` 全量原始 pcd 或本地导入 | 同左（服务器 `GET /files/<name>/pcd` 全量原始 pcd 或本地导入） |
| 建树位置 | 手机本地（`CIBOctree::BuildTree`，native） | 手机/网页本地体素化（`local_pcdi.cpp` / `pcdi_build.js`） | 手机/网页本地建八叉树（`local_build.cpp` / `octree_build.js`） |
| 结构 | 内存八叉树 + 磁盘八叉树（`.iboct`）多树拼接 | 三级体素 `.pcdi`（4800/2400/1200mm，每体素 K=2/3/5 点） | 800 节点八叉树（maxDepth=4, basePoints=2000），每节点 6 级 LOD |
| 选层 | SSE 屏幕误差阈值 + 点预算截断（`BudgetCutoff`）+ 视锥查询 | 整屏统一按距离 LOD | 每节点独立 LOD：视锥 + SSE + 屏幕密度上限 + 预算 |
| 渲染 | 引擎 shader 点精灵 + EDL + X-Ray + 5 种着色模式 | 浏览器/手机 CPU 软光栅 + z-buffer | 同左 |
| 预算 | `MaxPointBudget`、RAM 树数量、预览缓冲 | 无（全量） | 网页 150 万 / 安卓 40 万 + want |
| 交互 | 测量/标注/裁剪/切片/回放/网格 | 旋转、缩放、截面、标点 | 同左（标点拾取：手机八叉树点集、网页本地查询点集） |
| 工程化 | 项目目录 + `projectConfig.json` + 标定 + 坐标系 | 无（单文件） | 同左 |

**主要启发**：MindCloud Go 的八叉树按需核心（手机本地建树 + 视锥 + SSE + 预算 + 逐节点 LOD）在 PCD2 的手机端（`local_build.cpp` + `LocalOctree.java`）与网页端（`octree_build.js` + `localQuery`）都已实现，唯一的差别是数据源（MindCloud Go 从设备/本地导入，PCD2 从服务器或本地导入）。其额外的关键点是 **磁盘八叉树 `.iboct` 持久化**、**内存/磁盘两级树**、**EDL/X-Ray/高程色带** 等可视化增强，可作为后续 PCD2 演进的参考方向。

---

## 附：证据来源

- `jadx_反编译/sources/com/mindcloudgo/go/McgNative.java`：约 300 个 `native*` 接口清单（`nativeLoadOctree`、`nativeLoadLAS`、`nativeOpenProject`、`nativeSetMaxPointBudget`、`nativeSetSseThreshold`、`nativeSetPointSize`、`nativeSetRenderMode`、`nativeSetEdlEnabled`、`nativeSetXRayEnabled`、`nativeSetVoxelSize`、`nativeSetDownsampleResolution`、`nativeGetPointCloudCounts` 等）
- `jadx_反编译/sources/com/mindcloudgo/go/MainActivity.java`：方法通道分发、默认值（如 `setPointSize` 默认 2.0）
- `apktool_反编译/lib/arm64-v8a/libmcg_engine.so` 字符串与符号：`CPcManager`、`CIBOctree`、`CCloudRenderer`、`COSGCloudNode`、`CPointCloudCropper`、`CMeshManager`、`CRayPickAccumulator` 等类与方法名，以及运行时日志（`RAM octree`、`Disk octree`、`LOD data built`、`BudgetCutoff`、`LoadStaticDiskOctreeFile`、`MergeToDiskOctree`、`QueryFrustum`、`_ApplySseToAll`、`ReadNodeDataBatch`、`_lod.bin`、`.iboct`、`.ibpts` 等）
- `apktool_反编译/lib/arm64-v8a/libapp.so`（Flutter Dart 层）与 `assets/flutter_assets` 资源
