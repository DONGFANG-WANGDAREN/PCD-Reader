package com.pcdreader.viewer2;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputType;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * PCD 点云查看器（单文件页面逻辑）。
 *
 * 功能：
 *  - 从电脑端服务（server/server.py）拉取 .pcdi 索引并本地渲染（native 软光栅）
 *  - 单指拖动旋转、双指捏合缩放、双指拖动平移、双击复位
 *  - 截面：按 X/Y/Z 轴切开，拖动滑块移动切面，保留一侧
 *
 * 原生渲染在 jni/pcd_render.cpp，索引格式与 server/pcd_index.cpp 一致。
 */
public class MainActivity extends Activity {

    static {
        System.loadLibrary("pcdrender");
    }

    // ---- native ----
    private native boolean nativeLoadIndex(String path);
    private native void nativeFree();
    private native void nativeSetViewport(int w, int h);
    private native void nativeSetCamera(float cx, float cy, float cz, float az, float el, float dist, float fov);
    private native float[] nativeCam();
    private native void nativeSetSectionAxis(boolean enabled, int axis, float posMm, boolean flip);
    private native void nativeSetDotScale(float scale);
    private native void nativeFitToView(int w, int h);
    private native int nativeSetLod(int lod);
    private native void nativeSetLodByDistance(float distMm);
    private native void nativeRender();
    private native void nativeCopyPixels(int[] arr);
    private native int nativeDrawnPoints();
    private native float[] nativeBounds();
    private native float[] nativePick(float px, float py);
    private native void nativeSetMarkers(float[] xyz, int sel);
    // PCD#2 八叉树按需: 设置八叉树包围盒 + 清空已加载点
    private native void nativeOctInit(float[] bounds);
    private native void nativeOctClear();
    // 追加一个节点 LOD 层的点 (xyz m, rgb 0..255), 返回当前总点数
    private native int nativeOctAddNode(int nodeId, float[] xyz, int[] rgb, int count);
    private native int nativeOctAddNodes(int[] ids, int[] lods, int[] counts, int[] starts, float[] xyzAll, int[] rgbAll);
    // 移除不在 keepSet 里的节点
    private native void nativeOctKeep(int[] keepIds);
    private native int nativeLod();
    private native int nativeLodCount();
    // 手机本地建树 (native C++, 仿 MindCloud Go): 读 pcd -> 写 outDir/index.bin + nodes.bin
    private native boolean nativeBuildLocal(String pcdPath, String outDir, int maxDepth, int basePoints, Object cb);

    // ---- 状态 ----
    private PcdServerClient.IndexMeta meta;
    private String fileName = "";
    private final ArrayList<String> fileNames = new ArrayList<>();
    private boolean indexLoaded = false;

    private PcdRenderView renderView;
    private Bitmap frameBitmap;
    private int[] framePixels;
    private TextView hudView;
    private TextView statusView;
    private Spinner fileSpinner;
    private Button btnSection, btnTop, btnReset, btnServer, btnReload, btnImportPcd, btnFull, btnProcessed, btnCancelLoad;
    private String loadMode = "full";          // "full" 全量下载(发原始pcd,手机建树) | "processed" 服务器处理后下载(直接发预打包八叉树)
    private PcdServerClient.CancelSignal cancelSig = null;   // 取消加载信号
    private boolean indexLoading = false;
    private boolean suppressSpinnerLoad = false;
    private long spinnerAdapterSetAt = 0;   // 最近一次 setAdapter 的时间: 之后短时间内的 onItemSelected 是程序触发的, 不加载
    private LinearLayout sectionPanel;
    private SeekBar secSeek, secFlip;
    private final Button[] axisBtns = new Button[3];

    // 点位 (标记) —— 本地保存: name|x|y|z|note 每行一条
    private final ArrayList<Marker> markers = new ArrayList<>();
    private boolean markMode = false;
    private Button btnMark, btnClearMarks;
    private SeekBar dotSeek;
    private float dotScale = 1.0f;

    private static class Marker {
        String name, note;
        float x, y, z; // mm 世界坐标
    }

    private boolean secOn = false;
    private int secAxis = 1;       // 0=x 1=y 2=z
    private float secPosNorm = 0.5f;
    private boolean secFlipOn = false;

    private String host = "172.168.1.247";
    private int port = 8782;   // PCD#2 八叉树服务端口

    // ---- PCD#2 八叉树按需加载状态 ----
    private PcdServerClient.OctInfo octInfo;
    private final java.util.HashMap<String, Boolean> octLoaded = new java.util.HashMap<>(); // "id:lod:want" -> loaded
    private int octQueryLod = 0, octQueryUsed = 0, octQueryVisible = 0, octLoadedCount = 0, octLocalQueryLod = -1;
    private float octSse = 2.0f;
    private boolean octQuerying = false;
    private int octCamKey = 0;
    private boolean octInteracting = false;   // 触摸拖动/缩放中不查询, 松手后再查
    // ---- 手机本地切割 (原服务端 query+选层+读点全部搬到本地) ----
    private LocalOctree localOct = null;
    private boolean importedSource = false;   // 当前数据源是导入文件
    private String importedName = "";
    private String lastSource = "server";     // 上次加载方式: server / import (重新加载沿用)
    private File lastImportFile = null;       // 上次导入的本地副本 (重新加载沿用)
    private static final String PREF = "pcd", K_SRC = "lastSource", K_IMP_PATH = "lastImportPath", K_IMP_NAME = "lastImportName", K_SRV = "lastServerFile";
    private long srcFileBytes = 0;            // 当前原始 pcd 文件大小 (字节)
    // 三种模式: BUILD_ON_PHONE(仿MindCloudGo: 服务器发原始pcd, 手机本地建树+查询), LOCAL_OCT(服务端建树后传nodes.bin), SERVER(旧: 服务端算节点下发)
    private static final int MODE_BUILD_ON_PHONE = 0, MODE_LOCAL_OCT = 1, MODE_SERVER = 2;
    private int octModeSel = MODE_BUILD_ON_PHONE;
    private boolean octLocalMode = false;     // 兼容旧引用: 本地八叉树(非服务端下发)
    private boolean octLocalLoading = false;
    private int octLocalPct = 0;
    private long octLastQueryMs = 0, octLastReadMs = 0, octLastNeed = 0;   // 本地切割耗时 (ms) / 本次需读节点数

    private final Handler ui = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SharedPreferences sp = getSharedPreferences("pcd", MODE_PRIVATE);
        String savedHost = sp.getString("host", host);
        if (!savedHost.isEmpty()) host = savedHost;
        port = sp.getInt("port", port);

        loadMarkers();
        buildUi();
        nativeSetDotScale(dotScale);
        // 每次重新打开 App 都没有"上一次选择的数据": 记录只存在本次会话里 (不持久化)
        clearLastExternal();
        // 初次打开: 只保留黑色背景, 不显示任何文字
    }

    // ===== 上一次选择的外部数据 (只存在本次会话, 每次重新打开 App 都清空) =====
    private String lastServerFile = "";   // 本次会话上次选的服务器文件
    private String lastLoadMode = "full"; // 上次选的下载方式: full / processed (重新加载沿用)
    private boolean lastWasImport = false; // 本次会话上次选的是本地导入

    private void clearLastExternal() {
        lastSource = "";
        lastServerFile = "";
        lastLoadMode = "full";
        lastImportFile = null;
        importedName = "";
        lastWasImport = false;
    }

    private void saveLastImport(File f, String name) {
        lastSource = "import"; lastWasImport = true;
        lastImportFile = f; importedName = name;
    }

    private void saveLastServer(String name) {
        lastSource = "server"; lastWasImport = false;
        lastServerFile = name;
        lastLoadMode = loadMode;   // 记住这次是 全量下载 还是 服务器处理后下载
    }

    // ===== 点位存取 =====
    private File markersFile() { return new File(getFilesDir(), "markers.json"); }

    private void loadMarkers() {
        markers.clear();
        try {
            File f = markersFile();
            if (!f.exists()) return;
            // v2: 清掉之前测试残留的点位文件（只有字段不完整时才忽略）
            org.json.JSONArray arr = new org.json.JSONArray(readText(f));
            for (int i = 0; i < arr.length(); i++) {
                org.json.JSONObject o = arr.getJSONObject(i);
                Marker m = new Marker();
                m.name = o.optString("name"); m.note = o.optString("note", "");
                m.x = (float) o.optDouble("x"); m.y = (float) o.optDouble("y"); m.z = (float) o.optDouble("z");
                markers.add(m);
            }
        } catch (Exception ignored) { }
    }

    private void saveMarkers() {
        try {
            org.json.JSONArray arr = new org.json.JSONArray();
            for (Marker m : markers) {
                org.json.JSONObject o = new org.json.JSONObject();
                o.put("name", m.name); o.put("note", m.note); o.put("x", m.x); o.put("y", m.y); o.put("z", m.z);
                arr.put(o);
            }
            writeText(markersFile(), arr.toString());
        } catch (Exception ignored) { }
    }

    private static String readText(File f) throws Exception {
        try (java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream();
             java.io.FileInputStream in = new java.io.FileInputStream(f)) {
            byte[] b = new byte[8192]; int n;
            while ((n = in.read(b)) > 0) bo.write(b, 0, n);
            return bo.toString("UTF-8");
        }
    }

    private static void writeText(File f, String s) throws Exception {
        try (java.io.FileOutputStream out = new java.io.FileOutputStream(f)) {
            out.write(s.getBytes("UTF-8"));
        }
    }

    // 点击模型建点位: 弹出对话框填写名称与说明
    private void onModelClick(final float viewX, final float viewY) {
        if (!indexLoaded) return;
        if (!markMode) { toast("先点「标点」再选位置"); return; }
        final float px = viewX * renderView.getScaleXToPix();
        final float py = viewY * renderView.getScaleYToPix();
        final float[] pt = nativePick(px, py);
        if (pt == null) { toast("这里没有点云，换个位置点"); return; }
        final float wx = pt[0], wy = pt[1], wz = pt[2];
        final boolean editing = false;
        buildMarkerDialog(-1, wx, wy, wz, editing);
    }

    // 弹出点位信息编辑框; idx=-1 表示新建
    private void buildMarkerDialog(final int idx, final float wx, final float wy, final float wz, boolean editing) {
        final Marker exist = (idx >= 0 && idx < markers.size()) ? markers.get(idx) : null;
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(10), dp(20), 0);
        box.setBackgroundColor(0xFF12202E);

        TextView tvPos = new TextView(this);
        tvPos.setTextColor(0xFF9CC2F2);
        tvPos.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        tvPos.setText(String.format(Locale.US, "坐标  X=%.1f  Y=%.1f  Z=%.1f  (m)", wx / 1000f, wy / 1000f, wz / 1000f));
        tvPos.setPadding(0, 0, 0, dp(6));
        box.addView(tvPos);

        final EditText etName = new EditText(this);
        etName.setHint("点位名称，如 1号门 / 充电桩");
        etName.setTextColor(0xFFE6F2FF);
        etName.setHintTextColor(0xFF6A8DBA);
        if (exist != null) etName.setText(exist.name);
        box.addView(etName);

        final EditText etNote = new EditText(this);
        etNote.setHint("详细描述（可选）：朝向、高度、用途…");
        etNote.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        etNote.setMinLines(2);
        etNote.setTextColor(0xFFE6F2FF);
        etNote.setHintTextColor(0xFF6A8DBA);
        if (exist != null) etNote.setText(exist.note);
        box.addView(etNote);

        new AlertDialog.Builder(this)
                .setTitle(exist != null ? "编辑点位" : "新建点位")
                .setView(box)
                .setPositiveButton("保存", (d, w) -> {
                    String name = etName.getText().toString().trim();
                    String note = etNote.getText().toString().trim();
                    if (name.isEmpty()) name = String.format(Locale.US, "点位%d", markers.size() + 1);
                    Marker m = exist != null ? exist : new Marker();
                    m.name = name; m.note = note; m.x = wx; m.y = wy; m.z = wz;
                    if (exist == null) markers.add(m);
                    saveMarkers();
                    renderView.requestRender();
                    updateHud();
                    toast("已保存点位: " + name);
                })
                .setNeutralButton(exist != null ? "删除" : "取消", (d, w) -> {
                    if (exist != null) {
                        markers.remove(idx);
                        saveMarkers();
                        renderView.requestRender();
                        updateHud();
                        toast("已删除点位");
                    }
                })
                .setNegativeButton(exist != null ? "取消" : null, null)
                .show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (indexLoaded) nativeFree();
    }

    // =====================================================================
    // UI
    // =====================================================================
    private int dp(float v) {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v, getResources().getDisplayMetrics()));
    }

    private void buildUi() {
        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0xFF0B0F14);

        renderView = new PcdRenderView(this);
        root.addView(renderView, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        // 顶部栏: 左 HUD + 右按钮列 (线性排布, 互不遮挡)
        LinearLayout topBar = new LinearLayout(this);
        topBar.setOrientation(LinearLayout.HORIZONTAL);
        topBar.setGravity(Gravity.TOP);
        FrameLayout.LayoutParams tblp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT, Gravity.TOP);
        tblp.setMargins(dp(8), dp(8), dp(8), dp(8));
        root.addView(topBar, tblp);

        hudView = new TextView(this);
        hudView.setTextColor(0xFFCFE3FF);
        hudView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        hudView.setLineSpacing(0, 1.25f);
        hudView.setBackgroundColor(0xB30A1018);
        hudView.setPadding(dp(10), dp(6), dp(10), dp(6));
        LinearLayout.LayoutParams hlp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        hlp.rightMargin = dp(8);
        topBar.addView(hudView, hlp);
        // 初次打开: HUD 留空, 不显示文字

        // 右侧按钮列
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setGravity(Gravity.END);
        topBar.addView(panel, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        fileSpinner = new Spinner(this);
        fileSpinner.setBackgroundColor(0xDD14202E);
        fileSpinner.setPadding(dp(6), dp(4), dp(6), dp(4));
        fileSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // 只有用户下拉手动选文件才加载; 程序 setAdapter (保存地址后刷新列表等) 触发的回调一律不加载
                if (suppressSpinnerLoad) return;
                if (indexLoading || octLocalLoading) return;
                if (System.currentTimeMillis() - spinnerAdapterSetAt < 1500) return;
                if (fileName == null || fileName.isEmpty()) return;   // 未点下载按钮前不自动加载
                if (position >= 0 && position < fileNames.size()) {
                    String f = fileNames.get(position);
                    if (!f.equals(fileName)) loadFile(f);
                }
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
        panel.addView(fileSpinner, lp(dp(150), dp(44), dp(3)));

        // 两列网格: 服务器地址 | 俯视 | 截面 | 重置 | 标点 | 清点
        btnServer = makeBtn("服务器地址");
        btnServer.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        btnServer.setOnClickListener(v -> showServerDialog());
        btnTop = makeBtn("俯视");
        btnTop.setOnClickListener(v -> { setTopView(); });
        btnSection = makeBtn("截面");
        btnSection.setOnClickListener(v -> toggleSection());
        btnReset = makeBtn("重置");
        btnReset.setOnClickListener(v -> resetView());
        btnMark = makeBtn("标点");
        btnMark.setOnClickListener(v -> {
            markMode = !markMode;
            btnMark.setSelected(markMode);
            toast(markMode ? "点位模式: 点击模型上的点建点位" : "已退出点位模式");
            if (markMode) sectionPanel.setVisibility(View.GONE);
        });
        btnClearMarks = makeBtn("清点");
        btnClearMarks.setOnClickListener(v -> {
            if (markers.isEmpty()) { toast("还没有点位"); return; }
            new AlertDialog.Builder(this).setMessage("删除全部 " + markers.size() + " 个点位？")
                    .setPositiveButton("删除", (d, w) -> { markers.clear(); saveMarkers(); renderView.requestRender(); updateHud(); })
                    .setNegativeButton("取消", null).show();
        });
        // 重新加载服务器数据: 清掉当前显示, 重新向服务器拉取文件和索引
        btnReload = makeBtn("重新加载");
        btnReload.setOnClickListener(v -> reloadFromServer());
        LinearLayout rowA = new LinearLayout(this);
        rowA.setOrientation(LinearLayout.HORIZONTAL);
        rowA.addView(btnServer, lp(dp(68), dp(40), dp(3)));
        rowA.addView(btnTop, lp(dp(68), dp(40), dp(3)));
        panel.addView(rowA, new LinearLayout.LayoutParams(dp(150), dp(43)));
        LinearLayout rowB = new LinearLayout(this);
        rowB.setOrientation(LinearLayout.HORIZONTAL);
        rowB.addView(btnSection, lp(dp(68), dp(40), dp(3)));
        rowB.addView(btnReset, lp(dp(68), dp(40), dp(3)));
        panel.addView(rowB, new LinearLayout.LayoutParams(dp(150), dp(43)));
        LinearLayout rowC = new LinearLayout(this);
        rowC.setOrientation(LinearLayout.HORIZONTAL);
        rowC.addView(btnMark, lp(dp(68), dp(40), dp(3)));
        rowC.addView(btnClearMarks, lp(dp(68), dp(40), dp(3)));
        panel.addView(rowC, new LinearLayout.LayoutParams(dp(150), dp(43)));
        btnImportPcd = makeBtn("导入 pcd");
        btnImportPcd.setOnClickListener(v -> pickPcdFile());
        LinearLayout rowD = new LinearLayout(this);
        rowD.setOrientation(LinearLayout.HORIZONTAL);
        rowD.addView(btnReload, lp(dp(68), dp(40), dp(3)));
        rowD.addView(btnImportPcd, lp(dp(68), dp(40), dp(3)));
        panel.addView(rowD, new LinearLayout.LayoutParams(dp(150), dp(43)));
        // 全量下载(原始 pcd, 手机建树) | 服务器处理后下载(预打包八叉树)
        btnFull = makeBtn("全量下载");
        btnFull.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        btnFull.setOnClickListener(v -> startLoadMode("full"));
        btnProcessed = makeBtn("处理后下载");
        btnProcessed.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        btnProcessed.setOnClickListener(v -> startLoadMode("processed"));
        LinearLayout rowE = new LinearLayout(this);
        rowE.setOrientation(LinearLayout.HORIZONTAL);
        rowE.addView(btnFull, lp(dp(68), dp(40), dp(3)));
        rowE.addView(btnProcessed, lp(dp(68), dp(40), dp(3)));
        panel.addView(rowE, new LinearLayout.LayoutParams(dp(150), dp(43)));
        btnCancelLoad = makeBtn("取消加载");
        btnCancelLoad.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        btnCancelLoad.setOnClickListener(v -> cancelLoading());
        panel.addView(btnCancelLoad, lp(dp(150), dp(30), dp(3)));
        btnFull.setSelected(true);

        // 点大小滑条 0.3x ~ 2.0x
        LinearLayout dotRow = new LinearLayout(this);
        dotRow.setOrientation(LinearLayout.HORIZONTAL);
        dotRow.setGravity(Gravity.CENTER_VERTICAL);
        dotRow.setBackgroundColor(0xCC0A1018);
        TextView dotLbl = new TextView(this);
        dotLbl.setText("点大小");
        dotLbl.setTextColor(0xFF9CC2F2);
        dotLbl.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        dotLbl.setPadding(dp(4), 0, 0, 0);
        dotRow.addView(dotLbl, lp(dp(36), dp(36), 0));
        dotSeek = new SeekBar(this);
        dotSeek.setMax(190);      // 0.1x ~ 2.0x  => scale = 0.1 + p/100 (0.1x = 1 像素最小点)
        dotSeek.setProgress(90);  // 1.0x
        dotSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (!fromUser) return;
                dotScale = 0.1f + progress / 100f;
                nativeSetDotScale(dotScale);
                renderView.requestRender();
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        dotRow.addView(dotSeek, new LinearLayout.LayoutParams(dp(106), dp(36)));
        panel.addView(dotRow, lp(dp(150), dp(38), dp(3)));
        for (Button b : new Button[]{btnServer, btnFull, btnProcessed, btnCancelLoad, btnTop, btnSection, btnReset, btnMark, btnClearMarks, btnReload, btnImportPcd}) b.setPadding(0, 0, 0, 0);

        // 底部截面面板
        sectionPanel = new LinearLayout(this);
        sectionPanel.setOrientation(LinearLayout.VERTICAL);
        sectionPanel.setBackgroundColor(0xD90A1018);
        sectionPanel.setPadding(dp(12), dp(8), dp(12), dp(10));
        sectionPanel.setVisibility(View.GONE);

        LinearLayout axisRow = new LinearLayout(this);
        axisRow.setOrientation(LinearLayout.HORIZONTAL);
        String[] names = {"X", "Y", "Z"};
        for (int i = 0; i < 3; i++) {
            final int ax = i;
            final Button b = new Button(this);
            b.setText(names[i]);
            b.setTextColor(0xFFCFE3FF);
            b.setBackgroundResource(R.drawable.btn_base);
            b.setOnClickListener(v -> { secAxis = ax; updateAxisButtons(); applySection(); updateHud(); });
            axisBtns[i] = b;
            axisRow.addView(b, lp(dp(64), dp(44), dp(6)));
        }
        sectionPanel.addView(axisRow);

        TextView tvPos = new TextView(this);
        tvPos.setText("截面位置");
        tvPos.setTextColor(0xFF9CC2F2);
        tvPos.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        sectionPanel.addView(tvPos);

        secSeek = new SeekBar(this);
        secSeek.setMax(1000);
        secSeek.setProgress(500);
        secSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            // 始终按用户拖动处理，保证拖动即刷新
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (!fromUser) return;
                secPosNorm = progress / 1000f;
                applySection();
                updateHud();
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        sectionPanel.addView(secSeek, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(44)));

        TextView tvFlip = new TextView(this);
        tvFlip.setText("反向（保留另一侧）");
        tvFlip.setTextColor(0xFF9CC2F2);
        tvFlip.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        sectionPanel.addView(tvFlip);

        secFlip = new SeekBar(this);
        secFlip.setMax(1);
        secFlip.setProgress(0);
        secFlip.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (!fromUser) return;
                secFlipOn = progress == 1;
                applySection();
                updateHud();
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        sectionPanel.addView(secFlip, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(44)));

        FrameLayout.LayoutParams slp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.BOTTOM);
        slp.setMargins(dp(8), 0, dp(8), dp(8));
        sectionPanel.setElevation(dp(6));
        // 注意：必须最后添加到 root，才能盖在渲染视图之上接收触摸
        updateAxisButtons();

        // 加载/状态文字（居中偏下）
        statusView = new TextView(this);
        statusView.setTextColor(0xFFBFD6F2);
        statusView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        statusView.setGravity(Gravity.CENTER);
        statusView.setBackgroundColor(0xCC0A1018);
        statusView.setPadding(dp(14), dp(10), dp(14), dp(10));
        statusView.setVisibility(View.GONE);
        FrameLayout.LayoutParams stlp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.CENTER);
        root.addView(statusView, stlp);

        root.addView(sectionPanel, slp);
        setContentView(root);
    }

    private Button makeBtn(String text) {
        Button b = new Button(this);
        b.setClickable(true);
        b.setFocusable(true);
        b.setText(text);
        b.setTextColor(0xFFCFE3FF);
        b.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        b.setBackgroundResource(R.drawable.btn_base);
        b.setPadding(0, 0, 0, 0);
        b.setAllCaps(false);
        return b;
    }

    private LinearLayout.LayoutParams lp(int w, int h, int marginBottom) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(w, h);
        p.bottomMargin = marginBottom;
        return p;
    }

    // =====================================================================
    // 服务器 / 文件
    // =====================================================================
    private void toast(String s) {
        Toast.makeText(this, s, Toast.LENGTH_SHORT).show();
    }

    // 取消加载: 强制中断当前下载/建树/解包/导入复制 (无论服务器下载还是本地导入)
    private void cancelLoading() {
        if (cancelSig != null) cancelSig.cancel();
        indexLoading = false;
        octLocalLoading = false;
        if (btnReload != null) btnReload.setEnabled(true);
        hideStatus();
        if (!indexLoaded) { clearDisplay(); }
        toast("已取消加载");
    }

    // 全量/服务器处理后下载: 先确认文件 (刷新文件列表后按 loadMode 加载首个文件)
    private void startLoadCurrent() {
        if (indexLoading || octLocalLoading) { toast("正在加载中…"); return; }
        indexLoading = true;
        if (btnReload != null) btnReload.setEnabled(false);
        refreshFiles(true);
    }

    // 点 全量下载 / 服务器处理后下载: 切到该下载方式并立即加载当前文件 (没有文件名则先拉文件列表)
    private void startLoadMode(String mode) {
        loadMode = mode;
        if (btnFull != null) btnFull.setSelected("full".equals(mode));
        if (btnProcessed != null) btnProcessed.setSelected("processed".equals(mode));
        if (octInfo != null && !"processed".equals(mode)) {
            // 当前是按需下发已加载完成(非加载中): 允许直接切到全量下载
            octInfo = null; octLoaded.clear(); octLoadedCount = 0; octQuerying = false; octCamKey = 0;
            octModeSel = MODE_BUILD_ON_PHONE; octLocalLoading = false; indexLoading = false;
        }
        if (indexLoading || octLocalLoading) { toast("正在加载中…"); return; }
        if ("full".equals(mode) && octInfo != null) {
            // 当前处于按需下发模式: 清掉 octInfo, 走全量下载覆盖
            octInfo = null; octLoaded.clear(); octLoadedCount = 0;
            localOct = null; octModeSel = MODE_BUILD_ON_PHONE; octQuerying = false; octCamKey = 0;
        }
        String nm = !lastServerFile.isEmpty() ? lastServerFile : fileName;
        if (nm != null && !nm.isEmpty()) {
            reloadCurrentFile();
        } else {
            startLoadCurrent();
        }
    }

    // 按当前下载方式重载当前文件
    private void reloadCurrentFile() {
        String nm = lastServerFile.isEmpty() ? fileName : lastServerFile;
        if (nm == null || nm.isEmpty()) return;
        indexLoading = true;
        octLocalLoading = false;
        if (btnReload != null) btnReload.setEnabled(false);
        octCamKey = 0; localOct = null; octInfo = null; octInteracting = false; octQuerying = false;
        clearDisplay();
        fileName = nm;
        loadFromNetwork(nm);
    }

    // 服务器处理后下载: 服务端处理好的八叉树, 客户端按视锥"加载什么就下载什么"
    //   (旧方式: GET /octree/<name>/info -> /query -> /nodes_batch 只下当前视野需要的节点, 每批几十 MB; 不落盘 500MB)
    private void loadProcessedPack(final String name) { loadServerProcessed(name); }

    private void loadServerProcessed(final String name) {
        if (octLocalLoading) return;
        octLocalLoading = true;
        final PcdServerClient.CancelSignal sig = new PcdServerClient.CancelSignal();
        cancelSig = sig;
        showStatus("服务器处理后下载：获取八叉树索引 " + name + " …", true);
        new Thread(() -> {
            sig.attach(Thread.currentThread());
            try {
                final PcdServerClient.OctInfo info = PcdServerClient.octInfo(host, port, name);
                if (sig.isCancelled()) throw new PcdServerClient.CancelledException();
                ui.post(() -> {
                    if (sig.isCancelled()) { if (cancelSig == sig) cancelSig = null; return; }
                    localOct = null; octLocalLoading = false;
                    indexLoading = false;   // octLocalLoading 期间 finishLoading 未复位 indexLoading 时兜底
                    octModeSel = MODE_SERVER;
                    octInfo = info;
                    octLoaded.clear(); octLoadedCount = 0;
                    octQueryLod = 0; octQueryUsed = 0; octQueryVisible = 0;
                    float[] b = new float[6];
                    for (int i = 0; i < 6; i++) b[i] = (float) info.bounds[i];
                    nativeOctInit(b);     // 八叉树包围盒 + octMode(服务端按需下发)
                    indexLoaded = true;
                    meta = null;
                    octCamKey = 0;        // 强制触发一次视锥查询
                    importedSource = false; importedName = "";
                    fileName = name;
                    lastSource = "server";
                    saveLastServer(name);
                    renderView.onIndexLoaded();
                    updateHud();
                    hideStatus();
                    finishLoading();
                });
            } catch (PcdServerClient.CancelledException ce) {
                octLocalLoading = false;
                ui.post(() -> { if (cancelSig == sig) { cancelSig = null; showStatus("已取消加载", false); finishLoading(); } });
            } catch (Exception e) {
                octLocalLoading = false;
                ui.post(() -> { if (sig.isCancelled()) { showStatus("已取消加载", false); } else { showStatus("加载失败: " + e.getMessage(), false); } finishLoading(); });
            }
        }).start();
    }

    private void showServerDialog() {
        EditText et = new EditText(this);
        et.setInputType(InputType.TYPE_CLASS_TEXT);
        et.setText(host + ":" + port);
        et.setSelectAllOnFocus(true);
        LinearLayout box = new LinearLayout(this);
        box.setPadding(dp(20), dp(8), dp(20), 0);
        box.addView(et, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        new AlertDialog.Builder(this)
                .setTitle("服务器地址（IP:端口）")
                .setView(box)
                .setPositiveButton("确定", (d, w) -> {
                    String s = et.getText().toString().trim();
                    int idx = s.lastIndexOf(':');
                    if (idx > 0) {
                        host = s.substring(0, idx);
                        try { port = Integer.parseInt(s.substring(idx + 1)); } catch (Exception ignored) { }
                    } else if (!s.isEmpty()) host = s;
                    getSharedPreferences("pcd", MODE_PRIVATE).edit()
                            .putString("host", host).putInt("port", port).apply();
                    toast("服务器地址已保存: " + host + ":" + port);
                    refreshFiles(false);   // 只刷新文件列表, 不自动加载
                })
                .setNegativeButton("取消", null)
                .show();
    }

    // 清空当前显示, 回到空白状态
    private void clearDisplay() {
        if (indexLoaded) { nativeFree(); indexLoaded = false; }
        importedSource = false; importedName = ""; srcFileBytes = 0;
        meta = null;
        fileName = "";
        fileNames.clear();
        if (fileSpinner != null) { spinnerAdapterSetAt = System.currentTimeMillis(); fileSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, new ArrayList<String>())); }
        if (renderView != null) {
            renderView.clearImage();
            renderView.invalidate();
        }
        hudView.setText("");
        updateHud();
    }

    // ---- 导入外部 pcd 文件 (数据源换成手机里的文件, 其余同样在手机本地建树/查询/渲染) ----
    private static final int REQ_IMPORT_PCD = 0x5C01;
    private void pickPcdFile() {
        if (octLocalLoading) { toast("正在加载中…"); return; }
        Intent it = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        it.addCategory(Intent.CATEGORY_OPENABLE);
        it.setType("*/*");
        it.putExtra(Intent.EXTRA_MIME_TYPES, new String[]{"application/octet-stream", "*/*"});
        // 默认定位到文件管理里的 PCD 目录 (/sdcard/PCD, 里面有 map.pcd)
        try {
            Uri doc = android.provider.DocumentsContract.buildDocumentUri(
                    "com.android.externalstorage.documents", "primary:PCD");
            it.putExtra("android.provider.extra.INITIAL_URI", doc);
        } catch (Exception ignore) { }
        try { startActivityForResult(it, REQ_IMPORT_PCD); }
        catch (Exception e) { toast("无法打开文件选择: " + e.getMessage()); }
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req != REQ_IMPORT_PCD) return;
        if (res != RESULT_OK || data == null || data.getData() == null) return;
        final Uri uri = data.getData();
        importPcdFromUri(uri);
    }

    // 把用户选的 pcd 复制到私有目录 -> nativeBuildLocal 建树 -> LocalOctree 查询
    private void importPcdFromUri(final Uri uri) {
        if (octLocalLoading) return;
        octLocalLoading = true;
        final PcdServerClient.CancelSignal sig = new PcdServerClient.CancelSignal();
        cancelSig = sig;
        clearDisplay();
        showStatus("本地导入：读取文件…", true);
        new Thread(() -> {
            sig.attach(Thread.currentThread());
            try {
                String display = "导入.pcd";
                String real = null;
                try (android.database.Cursor c = getContentResolver().query(uri, null, null, null, null)) {
                    if (c != null && c.moveToFirst()) {
                        int ti = c.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME);
                        if (ti >= 0) real = c.getString(ti);
                    }
                } catch (Exception ignore) { }
                if (real != null && !real.isEmpty()) display = real;
                // 复制到私有目录 (native 需要文件路径); 统计 已读/总量 MB
                File dst = new File(getFilesDir(), "import_" + display.replaceAll("[^A-Za-z0-9._-]", "_"));
                long totalBytes = -1;
                try (android.database.Cursor c2 = getContentResolver().query(uri, new String[]{android.provider.OpenableColumns.SIZE}, null, null, null)) {
                    if (c2 != null && c2.moveToFirst()) totalBytes = c2.getLong(0);
                } catch (Exception ignore) { }
                final long totalB = totalBytes;
                final String fName = display;
                ui.post(() -> showStatus(String.format(java.util.Locale.US, "本地导入：复制 %s…", fName), true));
                try (java.io.InputStream in = getContentResolver().openInputStream(uri);
                     java.io.FileOutputStream out = new java.io.FileOutputStream(dst)) {
                    byte[] buf = new byte[256 * 1024]; int n;
                    long doneB = 0, lastCb = 0, t0 = System.currentTimeMillis();
                    while ((n = in.read(buf)) > 0) {
                        if (sig.isCancelled()) throw new PcdServerClient.CancelledException();
                        out.write(buf, 0, n);
                        doneB += n;
                        long now = System.currentTimeMillis();
                        if (now - lastCb >= 200 || (totalB > 0 && doneB >= totalB)) {
                            lastCb = now;
                            final long fd = doneB;
                            double sec = Math.max(0.001, (now - t0) / 1000.0);
                            final double fb = doneB / sec;
                            ui.post(() -> updateStatusBytes(fd, totalB, fb));
                        }
                    }
                }
                final String srcName = display;
                srcFileBytes = dst.length();
                if (sig.isCancelled()) throw new PcdServerClient.CancelledException();
                runImportBuild(dst, srcName, sig);
            } catch (PcdServerClient.CancelledException ce) {
                octLocalLoading = false;
                ui.post(() -> { if (cancelSig == sig) { cancelSig = null; showStatus("已取消加载", false); finishLoading(); } });
            } catch (Exception e) {
                octLocalLoading = false;
                ui.post(() -> { if (sig.isCancelled()) { showStatus("已取消加载", false); } else { showStatus("导入失败: " + e.getMessage(), false); } finishLoading(); });
            }
        }).start();
    }

    private void runImportBuild(final File src, final String displayName) {
        runImportBuild(src, displayName, null);
    }

    private void runImportBuild(final File src, final String displayName, final PcdServerClient.CancelSignal cSig) {
        final PcdServerClient.CancelSignal sig = cSig != null ? cSig : new PcdServerClient.CancelSignal();
        if (cSig == null) cancelSig = sig;
        srcFileBytes = src.length();
        final File dir = octDir("import");
        final File idxF = new File(dir, "index.bin");
        final File nodesF = new File(dir, "nodes.bin");
        // 清掉旧的导入八叉树
        if (idxF.exists()) idxF.delete();
        if (nodesF.exists()) nodesF.delete();
        ui.post(() -> showStatus(String.format(java.util.Locale.US,
                "本地导入：手机本地建树 %s（%.1f MB）…", displayName, src.length() / 1048576.0), true));
        new Thread(() -> {
            try {
                boolean ok = nativeBuildLocal(src.getAbsolutePath(), dir.getAbsolutePath(), 4, 2000, this);
                if (sig.isCancelled()) throw new PcdServerClient.CancelledException();
                if (!ok) throw new Exception("导入文件建树失败");
                LocalOctree lo = new LocalOctree();
                lo.load(PcdServerClient.ByteArrayUtil.readAll(idxF.getAbsolutePath()), nodesF.getAbsolutePath());
                final LocalOctree flo = lo;
                ui.post(() -> {
                    if (sig.isCancelled()) { if (cancelSig == sig) cancelSig = null; return; }
                    localOct = flo;
                    octLocalLoading = false;
                    octInfo = null;
                    octModeSel = MODE_BUILD_ON_PHONE;
                    octLoaded.clear(); octLoadedCount = 0;
                    octQueryLod = 0; octQueryUsed = 0; octQueryVisible = 0;
                    float[] b = new float[6];
                    for (int i = 0; i < 6; i++) b[i] = flo.bounds[i];
                    nativeOctInit(b);
                    indexLoaded = true;
                    meta = null;
                    octCamKey = 0;
                    importedSource = true;
                    importedName = displayName;
                    fileName = displayName;
                    lastSource = "import";
                    lastImportFile = src;
                    saveLastImport(src, displayName);
                    showImportNameInSpinner(displayName);
                    renderView.onIndexLoaded();
                    updateHud();
                    hideStatus();
                    finishLoading();
                });
            } catch (PcdServerClient.CancelledException ce) {
                octLocalLoading = false;
                ui.post(() -> { if (cancelSig == sig) { cancelSig = null; showStatus("已取消加载", false); finishLoading(); } });
            } catch (Exception e) {
                octLocalLoading = false;
                ui.post(() -> { if (sig.isCancelled()) { showStatus("已取消加载", false); } else { showStatus("导入失败: " + e.getMessage(), false); } finishLoading(); });
            }
        }).start();
    }



    // 重新加载: 只加载"本次会话中选择过的外部数据"(导入文件 或 服务器文件);
    // 没选过(含刚重新打开 App) -> toast, 不自动走服务器
    private void reloadFromServer() {
        if (indexLoading) { toast("正在加载中…"); return; }
        if (lastWasImport) {
            if (lastImportFile == null || !lastImportFile.exists()) {
                toast("无上一次外部数据记录，请点「导入 pcd」或选择服务器文件");
                return;
            }
            indexLoading = true;
            btnReload.setEnabled(false);
            octCamKey = 0;
            localOct = null;
            octInteracting = false;
            octQuerying = false;
            final String nm = importedNameForReload();
            clearDisplay();
            runImportBuild(lastImportFile, nm);
            return;
        }
        if (!lastServerFile.isEmpty()) {
            indexLoading = true;
            btnReload.setEnabled(false);
            octCamKey = 0;
            localOct = null;
            octInteracting = false;
            octQuerying = false;
            loadMode = lastLoadMode;     // 重新加载沿用上次的 全量下载/服务器处理后下载
            if (btnFull != null) btnFull.setSelected("full".equals(loadMode));
            if (btnProcessed != null) btnProcessed.setSelected("processed".equals(loadMode));
            clearDisplay();
            fileName = lastServerFile;
            loadFromNetwork(lastServerFile);
            return;
        }
        toast("无上一次外部数据记录，请点「导入 pcd」或选择服务器文件");
    }

    /** 右上角 spinner 显示"本地导入"的文件名 + 文件大小 (与服务器模式同格式 "name  (xxMB)", 不触发 loadFile) */
    private void showImportNameInSpinner(String name) {
        if (fileSpinner == null || name == null) return;
        long bytes = srcFileBytes > 0 ? srcFileBytes : 0;
        String label = bytes > 0 ? (name + "  (" + (bytes / 1048576) + "MB)") : name;
        fileNames.clear();
        fileNames.add(name);
        ArrayAdapter<String> ad = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, new ArrayList<String>());
        ad.add(label);
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAdapterSetAt = System.currentTimeMillis();
        fileSpinner.setAdapter(ad);
    }

    private String importedNameForReload() {
        String n = importedName;
        return (n == null || n.isEmpty()) ? "导入.pcd" : n;
    }

    /** native 建树进度回调 (local_build.cpp pushProgress -> 此方法, 已在线程中) */
    public void onBuildProgress(final int pct, final String msg) {
        // 建树阶段同样显示 已处理 MB/总量 MB (按 pct 估算, 总量取当前原始 pcd 大小)
        final long total = srcFileBytes > 0 ? srcFileBytes : 0;
        ui.post(() -> {
            if (statusBase == null) return;
            if (total > 0) updateStatusBytes(total * pct / 100, total, -1);
            else updateStatusProgress(pct);
        });
    }

    private void finishLoading() {
        indexLoading = false;
        if (btnReload != null) btnReload.setEnabled(true);
    }

    private void refreshFiles(boolean autoLoad) {
        showStatus("服务器：连接 " + host + ":" + port + " …", false);
        new Thread(() -> {
            try {
                List<PcdServerClient.FileInfo> list = PcdServerClient.listFiles(host, port);
                ui.post(() -> {
                    suppressSpinnerLoad = true;
                    if (!autoLoad) fileName = "";   // 只刷新列表: 之后点下载按钮再确定具体文件
                    fileNames.clear();
                    ArrayAdapter<String> ad = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, new ArrayList<String>());
                    for (PcdServerClient.FileInfo fi : list) {
                        fileNames.add(fi.name);
                        ad.add(fi.name + "  (" + (fi.size / 1048576) + "MB)");
                    }
                    ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinnerAdapterSetAt = System.currentTimeMillis();
                    fileSpinner.setAdapter(ad);
                    fileSpinner.post(() -> suppressSpinnerLoad = false);
                    if (list.isEmpty()) {
                        showStatus("服务器上没有 .pcd 文件", false);
                        finishLoading();
                    } else {
                        hideStatus();
                        if (autoLoad) {
                            suppressSpinnerLoad = true;
                            fileName = list.get(0).name; // 直接加载，避免 setSelection 触发二次加载
                            loadFile(list.get(0).name);
                            fileSpinner.post(() -> suppressSpinnerLoad = false);
                        } else {
                            // 只刷新了文件列表: 用户选了文件或点「全量下载 / 处理后下载」才加载
                            indexLoading = false;
                            if (btnReload != null) btnReload.setEnabled(true);
                        }
                    }
                });
            } catch (Exception e) {
                ui.post(() -> { showStatus("连接失败: " + e.getMessage() + "\n点右上角「服务器」改地址", false); finishLoading(); });
            }
        }).start();
    }

    private void loadFile(String name) {
        fileName = name;
        meta = null;
        importedSource = false; importedName = ""; srcFileBytes = 0;
        if (indexLoaded) { nativeFree(); indexLoaded = false; }
        // 一律从服务器请求（不再直接用本地缓存）—— 只有请求服务器成功才显示
        loadFromNetwork(name);
    }

    // 索引缓存文件名带版本号: 索引格式升级(多点团)后旧缓存自动失效
    private static final String INDEX_VER = "v2";
    private File indexFile(String name) {
        return new File(getFilesDir(), "index_" + INDEX_VER + "_" + name + ".pcdi");
    }

    private void loadFromNetwork(final String name) {
        if ("processed".equals(loadMode)) { loadProcessedPack(name); return; }   // 服务器处理后下载: 服务端按需下发节点 (加载什么下什么)
        octModeSel = MODE_BUILD_ON_PHONE;   // 全量下载: 必须走手机本地建树, 不能残留按需下发模式
        octInfo = null; octLoaded.clear(); octLoadedCount = 0; octQuerying = false; octCamKey = 0;
        if (octModeSel == MODE_BUILD_ON_PHONE) { loadBuildOnPhone(name); return; }
        if (octModeSel == MODE_LOCAL_OCT) { loadLocalOctree(name); return; }
        showStatus("服务器：查询 " + name + " …", false);
        new Thread(() -> {
            try {
                final PcdServerClient.OctInfo info = PcdServerClient.octInfo(host, port, name);
                ui.post(() -> {
                    octInfo = info;
                    octLoaded.clear(); octLoadedCount = 0;
                    octQueryLod = 0; octQueryUsed = 0; octQueryVisible = 0;
                    float[] b = new float[6];
                    for (int i = 0; i < 6; i++) b[i] = (float) info.bounds[i];
                    nativeOctInit(b);     // 设置八叉树包围盒 + octMode
                    indexLoaded = true;
                    meta = null;          // 八叉树没有 pcdi meta
                    octCamKey = 0;        // 重新加载后强制触发一次视锥查询
                    renderView.onIndexLoaded();
                    updateHud();
                    hideStatus();
                    finishLoading();
                });
            } catch (Exception e) {
                ui.post(() -> { showStatus("加载失败: " + e.getMessage(), false); finishLoading(); });
            }
        }).start();
    }

    // ---- 手机本地切割: 下载 index(56KB) + nodes.bin(520MB, 只下一次), 之后一切在手机本地算 ----
    private File nodesFile(String name) {
        return new File(getFilesDir(), "nodes_" + name + ".bin");
    }

    // ---- 手机本地建树 (仿 MindCloud Go): 服务器只发原始 pcd, 八叉树在手机里建 ----
    private File pcdFile(String name) { return new File(getFilesDir(), "src_" + name); }
    private File octDir(String name) { return new File(getFilesDir(), "oct_" + name); }

    private void loadBuildOnPhone(final String name) {
        if (octLocalLoading) return;
        octLocalLoading = true;
        final PcdServerClient.CancelSignal sig = new PcdServerClient.CancelSignal();
        cancelSig = sig;
        final File pf = pcdFile(name);
        final File dir = octDir(name);
        final File idxF = new File(dir, "index.bin");
        final File nodesF = new File(dir, "nodes.bin");
        showStatus("全量下载：下载原始点云 pcd…", true);
        new Thread(() -> {
            sig.attach(Thread.currentThread());
            try {
                // 1) 原始 pcd: 每次真实全量下载 (不跳过不复用)
                PcdServerClient.downloadPcd(host, port, name, pf, pct -> {
                    // 旧的百分比回调: 保持兼容 (字节回调会覆盖为更详细文本)
                }, (done, total, bps) -> {
                    ui.post(() -> updateStatusBytes(done, total, bps));
                }, sig);
                if (sig.isCancelled()) throw new PcdServerClient.CancelledException();
                srcFileBytes = pf.length();
                // 2) 手机本地重新建八叉树 (dowload 后 pcd 已更新, 不复用旧树)
                if (idxF.exists()) idxF.delete();
                if (nodesF.exists()) nodesF.delete();
                ui.post(() -> showStatus("全量下载：手机本地建八叉树（深度4/基准2000点）…", true));
                boolean ok = nativeBuildLocal(pf.getAbsolutePath(), dir.getAbsolutePath(), 4, 2000, this);
                if (sig.isCancelled()) throw new PcdServerClient.CancelledException();
                if (!ok) throw new Exception("本地建树失败");
                LocalOctree lo = new LocalOctree();
                lo.load(PcdServerClient.ByteArrayUtil.readAll(idxF.getAbsolutePath()), nodesF.getAbsolutePath());
                final LocalOctree flo = lo;
                ui.post(() -> {
                    if (sig.isCancelled()) { if (cancelSig == sig) cancelSig = null; return; }
                    localOct = flo;
                    octLocalLoading = false;
                    octInfo = null;
                    octModeSel = MODE_BUILD_ON_PHONE;
                    octLoaded.clear(); octLoadedCount = 0;
                    octQueryLod = 0; octQueryUsed = 0; octQueryVisible = 0;
                    float[] b = new float[6];
                    for (int i = 0; i < 6; i++) b[i] = flo.bounds[i];
                    nativeOctInit(b);
                    indexLoaded = true;
                    meta = null;
                    octCamKey = 0;
                    lastSource = "server";
                    saveLastServer(name);
                    renderView.onIndexLoaded();
                    updateHud();
                    hideStatus();
                    finishLoading();
                });
            } catch (PcdServerClient.CancelledException ce) {
                octLocalLoading = false;
                ui.post(() -> { if (cancelSig == sig) { cancelSig = null; showStatus("已取消加载", false); finishLoading(); } });
            } catch (Exception e) {
                octLocalLoading = false;
                ui.post(() -> { if (sig.isCancelled()) { showStatus("已取消加载", false); } else { showStatus("加载失败: " + e.getMessage(), false); } finishLoading(); });
            }
        }).start();
    }

    /** nodes 下载进度 (读取 /octree/<name>/progress) 用; 简化为本地文件大小判断 */
    private void loadLocalOctree(final String name) {
        if (octLocalLoading) return;
        octLocalLoading = true;
        final File nf = nodesFile(name);
        showStatus("服务器：拉取索引 + 节点数据（仅首次 520 MB）…", true);
        new Thread(() -> {
            try {
                // 1) index.bin (~56KB)
                final byte[] idxBytes = PcdServerClient.octIndex(host, port, name);
                // 2) nodes.bin (已存在则跳过; 否则下载, 期间更新百分比)
                final boolean needNodes = !(nf.exists() && nf.length() > 0);
                if (needNodes) {
                    PcdServerClient.downloadNodes(host, port, name, nf, pct -> {
                        octLocalPct = pct;
                        ui.post(() -> updateStatusProgress(pct));
                    });
                }
                // 3) mmap + 解析
                final LocalOctree lo = new LocalOctree();
                lo.load(idxBytes, nf.getAbsolutePath());
                ui.post(() -> {
                    localOct = lo;
                    octLocalLoading = false;
                    octInfo = null;
                    octLoaded.clear(); octLoadedCount = 0;
                    octQueryLod = 0; octQueryUsed = 0; octQueryVisible = 0;
                    float[] b = new float[6];
                    for (int i = 0; i < 6; i++) b[i] = lo.bounds[i];
                    nativeOctInit(b);
                    indexLoaded = true;
                    meta = null;
                    octCamKey = 0;
                    lastSource = "server";
                    renderView.onIndexLoaded();
                    updateHud();
                    hideStatus();
                    finishLoading();
                });
            } catch (Exception e) {
                octLocalLoading = false;
                ui.post(() -> { showStatus("加载失败: " + e.getMessage(), false); finishLoading(); });
            }
        }).start();
    }

    // ---- 八叉树按需查询: 相机变化时调用 ----
    // 返回相机 JSON: {pos(m), dir, up, fov, aspect, dist(m), near, far, budget}
    private org.json.JSONObject buildOctCam() {
        float[] c = nativeCam(); // cx,cy,cz(mm), az, el, dist(mm), fov
        double cx = c[0], cy = c[1], cz = c[2], az = c[3], el = c[4], dist = c[5], fov = c[6];
        double ce = Math.cos(el), se = Math.sin(el), ca = Math.cos(az), sa = Math.sin(az);
        // 与 native 相机一致的 F(前向): 相机位置 = center - F*dist
        double[] F = {ce * sa, ce * ca, -se};
        double[] pos = {(cx - F[0] * dist) / 1000.0, (cy - F[1] * dist) / 1000.0, (cz - F[2] * dist) / 1000.0};
        // right = normalize(cross(F, up0))
        double rx = F[1], ry = -F[0], rz = 0;
        double rl = Math.hypot(rx, ry); if (rl < 1e-5) { rx = 1; ry = 0; rl = 1; }
        rx /= rl; ry /= rl;
        double[] U = {ry * F[2] - rz * F[1], rz * F[0] - rx * F[2], rx * F[1] - ry * F[0]};
        float[] b = nativeBounds();
        double ext = Math.max(b[3] - b[0], Math.max(b[4] - b[1], b[5] - b[2])) / 1000.0;
        try {
            org.json.JSONObject o = new org.json.JSONObject();
            o.put("pos", new org.json.JSONArray(new double[]{pos[0], pos[1], pos[2]}));
            o.put("dir", new org.json.JSONArray(new double[]{F[0], F[1], F[2]}));
            o.put("up", new org.json.JSONArray(new double[]{U[0], U[1], U[2]}));
            o.put("fov", fov);
            int w = renderView.getWidth(), h = renderView.getHeight();
            o.put("aspect", h > 0 ? (double) w / h : 1.0);
            // 传视口像素尺寸, 服务端按此归一化屏幕密度 (否则手机默认按 1600x857 算, 点数偏少)
            o.put("vpW", w > 0 ? w : 1080);
            o.put("vpH", h > 0 ? h : 2340);
            o.put("dist", dist / 1000.0);
            o.put("near", 0.3);
            o.put("far", Math.max(2.0, dist / 1000.0 * 6 + ext * 2));
            o.put("budget", 400000);
            return o;
        } catch (Exception e) {
            return null;
        }
    }

    // 触发一次按需查询 (后台线程)。相机没变则跳过。
    private void requestOctreeQuery() {
        if (octModeSel != MODE_SERVER) { requestLocalQuery(); return; }
        if (octInfo == null || octQuerying || octInteracting) return;
        float[] c = nativeCam();
        int key = (int) (c[0] / 500) * 73856093 ^ (int) (c[1] / 500) * 19349663 ^ (int) (c[2] / 500) * 83492791
                ^ (int) (c[3] * 1000) * 31 ^ (int) (c[4] * 1000) * 17 ^ (int) (c[5] / 500);
        if (key == octCamKey) return;
        octCamKey = key;
        final org.json.JSONObject camJson = buildOctCam();
        if (camJson == null) return;
        octQuerying = true;
        new Thread(() -> {
            try {
                PcdServerClient.OctQuery q = PcdServerClient.octQuery(host, port, fileName, camJson);
                // 一次 nodes_batch 请求拿回所有缺失节点 (不同 lod/want 也能同批)
                // 已加载的 (id,lod) 若 want 相近(<15%) 直接沿用, 避免相机微动反复下载同一节点
                java.util.HashMap<String, Integer> haveWant = new java.util.HashMap<>();
                for (String kk : octLoaded.keySet()) {
                    int c1 = kk.indexOf(':'), c2 = kk.indexOf(':', c1 + 1);
                    if (c1 > 0 && c2 > c1) haveWant.put(kk.substring(0, c2), Integer.parseInt(kk.substring(c2 + 1)));
                }
                final java.util.ArrayList<int[]> need = new java.util.ArrayList<>(); // [id, lod, want]
                final java.util.HashSet<String> keepKeys = new java.util.HashSet<>();
                for (int i = 0; i < q.nodes.size(); i++) {
                    int[] n = q.nodes.get(i);
                    int want = i < q.wants.size() ? q.wants.get(i) : 0;
                    String il = n[0] + ":" + n[1];
                    Integer oldW = haveWant.get(il);
                    if (oldW != null && Math.abs(oldW - want) <= Math.max(1, (int)(want * 0.15))) {
                        keepKeys.add(il + ":" + oldW);
                        continue;
                    }
                    String nodeKey = il + ":" + want;
                    keepKeys.add(nodeKey);
                    if (!octLoaded.containsKey(nodeKey)) need.add(new int[]{n[0], n[1], want});
                }
                // 分批下载: 每批 <= 120 节点且 <= 40000 点 (约 0.4MB), 减少 HTTP 往返;
                // 同一批用一次 nativeOctAddNodes 批量上传 (1 次 JNI 代替几十次), 每批到达立刻刷新画面
                int bi = 0;
                while (bi < need.size()) {
                    java.util.ArrayList<int[]> part = new java.util.ArrayList<>();
                    int pts = 0;
                    while (bi < need.size() && part.size() < 120 && (pts == 0 || pts + Math.max(1, need.get(bi)[2]) <= 40000)) {
                        int[] x = need.get(bi++);
                        part.add(x); pts += Math.max(1, x[2]);
                    }
                    final PcdServerClient.OctPointBuf buf = PcdServerClient.octNodesBatch(host, port, fileName, part);
                    final java.util.ArrayList<int[]> fpart = part;
                    ui.post(() -> {
                        int nc = buf.nodeIds.length;
                        int[] ids2 = new int[nc], lods2 = new int[nc], counts2 = new int[nc], starts2 = new int[nc];
                        for (int k = 0; k < nc; k++) {
                            ids2[k] = buf.nodeIds[k]; lods2[k] = buf.nodeLods[k];
                            counts2[k] = buf.nodeCount[k]; starts2[k] = buf.nodeStart[k];
                        }
                        nativeOctAddNodes(ids2, lods2, counts2, starts2, buf.xyz, buf.rgb);
                        for (int k = 0; k < nc; k++) {
                            int id = buf.nodeIds[k], lod2 = buf.nodeLods[k];
                            int want = 0;
                            for (int[] p : fpart) if (p[0] == id && p[1] == lod2) { want = p[2]; break; }
                            octLoaded.put(id + ":" + lod2 + ":" + want, true);
                        }
                        octLoadedCount = octLoaded.size();
                        updateHud();
                        renderView.requestRender();
                    });
                }
                // 清理不在当前查询结果内的节点
                final int[] fkeep = new int[q.nodes.size()];
                for (int i = 0; i < fkeep.length; i++) fkeep[i] = q.nodes.get(i)[0];
                final java.util.HashSet<String> fkeepKeys = keepKeys;
                final int flod2 = q.lod, fused = q.used, fvis = q.visible; final float fsse = q.sse;
                ui.post(() -> {
                    nativeOctKeep(fkeep);
                    octLoaded.keySet().retainAll(fkeepKeys);
                    octLoadedCount = octLoaded.size();
                    octQueryLod = flod2; octQueryUsed = fused; octQueryVisible = fvis; octSse = fsse;
                    updateHud();
                    renderView.requestRender();
                });
            } catch (Exception e) {
                // 忽略单次查询失败
            } finally {
                octQuerying = false;
            }
        }).start();
    }

    // ---- 手机本地切割: 本机做 视锥查询 + SSE 选层 + 预算截断 + 读节点点 (不经过服务端) ----
    private void requestLocalQuery() {
        final LocalOctree lo = localOct;
        if (lo == null || !lo.loaded() || octQuerying || octInteracting) return;
        octLocalMode = true;
        float[] c = nativeCam();
        int key = (int) (c[0] / 500) * 73856093 ^ (int) (c[1] / 500) * 19349663 ^ (int) (c[2] / 500) * 83492791
                ^ (int) (c[3] * 1000) * 31 ^ (int) (c[4] * 1000) * 17 ^ (int) (c[5] / 500);
        if (key == octCamKey) return;
        octCamKey = key;
        // 相机参数 (与服务端 /query 传的 cam 一致)
        double cx = c[0], cy = c[1], cz = c[2], az = c[3], el = c[4], dist = c[5], fov = c[6];
        double ce = Math.cos(el), se = Math.sin(el), ca = Math.cos(az), sa = Math.sin(az);
        double Fx = ce * sa, Fy = ce * ca, Fz = -se;
        float[] pos = {(float) ((cx - Fx * dist) / 1000.0), (float) ((cy - Fy * dist) / 1000.0), (float) ((cz - Fz * dist) / 1000.0)};
        double rx = Fy, ry = -Fx, rl = Math.hypot(rx, ry);
        if (rl < 1e-5) { rx = 1; ry = 0; rl = 1; }
        rx /= rl; ry /= rl;
        float[] dir = {(float) Fx, (float) Fy, (float) Fz};
        float[] up = {(float) (ry * Fz), (float) (-rx * Fz), (float) (rx * Fy - ry * Fx)};
        int vw = renderView.getWidth(), vh = renderView.getHeight();
        float vpW = vw > 0 ? vw : 1080f, vpH = vh > 0 ? vh : 2340f;
        final float ffov = (float) fov;
        final int budget = 400000;
        final float fsseIn = 2.0f;
        octQuerying = true;
        new Thread(() -> {
            try {
                LocalOctree.QueryResult q = lo.query(pos, dir, up, ffov, vpW, vpH, fsseIn, budget);
                // 已加载 key "id:lod:want" -> 沿用 want 相近 (<15%) 的节点
                java.util.HashMap<String, Integer> haveWant = new java.util.HashMap<>();
                for (String kk : octLoaded.keySet()) {
                    int c1 = kk.indexOf(':'), c2 = kk.indexOf(':', c1 + 1);
                    if (c1 > 0 && c2 > c1) haveWant.put(kk.substring(0, c2), Integer.parseInt(kk.substring(c2 + 1)));
                }
                java.util.ArrayList<LocalOctree.QNode> need = new java.util.ArrayList<>();
                java.util.HashSet<String> keepKeys = new java.util.HashSet<>();
                for (LocalOctree.QNode n : q.nodes) {
                    String il = n.i + ":" + n.lod;
                    Integer oldW = haveWant.get(il);
                    if (oldW != null && Math.abs(oldW - n.want) <= Math.max(1, (int) (n.want * 0.15))) {
                        keepKeys.add(il + ":" + oldW);
                        continue;
                    }
                    keepKeys.add(il + ":" + n.want);
                    if (!octLoaded.containsKey(il + ":" + n.want)) need.add(n);
                }
                // 本地读点: 每批 <= 40000 点, 读完整批后一次 ui.post 更新 (减少主线程压力)
                long readT0 = System.nanoTime();
                int bi = 0;
                while (bi < need.size()) {
                    java.util.ArrayList<LocalOctree.NodePts> partPts = new java.util.ArrayList<>();
                    int pts = 0;
                    while (bi < need.size() && (pts == 0 || pts + need.get(bi).count <= 40000)) {
                        LocalOctree.QNode n = need.get(bi++);
                        LocalOctree.NodePts np = lo.readNode(n.i, n.lod, n.want);
                        pts += np.count;
                        partPts.add(np);
                    }
                    final LocalOctree.NodePts[] fps = partPts.toArray(new LocalOctree.NodePts[0]);
                    if (Thread.currentThread().isInterrupted()) break;
                    final long donePts = pts;
                    ui.post(() -> {
                        int nc = fps.length;
                        int[] ids2 = new int[nc], lods2 = new int[nc], counts2 = new int[nc], starts2 = new int[nc];
                        int total = 0;
                        for (int k = 0; k < nc; k++) { ids2[k] = fps[k].id; lods2[k] = fps[k].lod; counts2[k] = fps[k].count; starts2[k] = total; total += fps[k].count; }
                        float[] xyzAll = new float[total * 3];
                        int[] rgbAll = new int[total * 3];
                        for (int k = 0; k < nc; k++) {
                            System.arraycopy(fps[k].xyz, 0, xyzAll, starts2[k] * 3, fps[k].count * 3);
                            System.arraycopy(fps[k].rgb, 0, rgbAll, starts2[k] * 3, fps[k].count * 3);
                        }
                        nativeOctAddNodes(ids2, lods2, counts2, starts2, xyzAll, rgbAll);
                        for (int k = 0; k < nc; k++) {
                            int want = 0;
                            for (LocalOctree.QNode qn : need) if (qn.i == fps[k].id && qn.lod == fps[k].lod) { want = qn.want; break; }
                            octLoaded.put(fps[k].id + ":" + fps[k].lod + ":" + want, true);
                        }
                        octLoadedCount = octLoaded.size();
                        updateHud();
                        renderView.requestRender();
                    });
                }
                // 清理不在当前查询结果内的节点
                final int[] fkeep = new int[q.nodes.size()];
                for (int i = 0; i < fkeep.length; i++) fkeep[i] = q.nodes.get(i).i;
                final java.util.HashSet<String> fkeepKeys = keepKeys;
                final int fused = q.used, fvis = q.visible; final float fsse = q.sse;
                final long qms = q.queryMs, rms = (System.nanoTime() - readT0) / 1000000, nNeed = need.size();
                ui.post(() -> {
                    octLastQueryMs = qms; octLastReadMs = rms; octLastNeed = nNeed;
                    nativeOctKeep(fkeep);
                    octLoaded.keySet().retainAll(fkeepKeys);
                    octLoadedCount = octLoaded.size();
                    octLocalQueryLod = -1; octQueryUsed = fused; octQueryVisible = fvis; octSse = fsse;
                    updateHud();
                    renderView.requestRender();
                });
            } catch (Exception e) {
                // 忽略单次查询失败
            } finally {
                octQuerying = false;
            }
        }).start();
    }

    // =====================================================================
    // 状态文字 / HUD
    // =====================================================================
    private String statusBase;
    private boolean statusProgress;

    private void showStatus(String text, boolean progress) {
        statusBase = text; statusProgress = progress;
        statusView.setText(text);
        statusView.setVisibility(View.VISIBLE);
    }

    private void updateStatusProgress(int pct) {
        if (statusBase == null) return;
        statusView.setText(statusBase + "  " + pct + "%");
    }

    /** 带字节/速度的进度: "base 45% (120.3/252.2 MB) · 1.2 MB/s" */
    private void updateStatusBytes(long done, long total, double bps) {
        if (statusBase == null) return;
        int pct = total > 0 ? (int) Math.min(100, done * 100 / total) : 0;
        String txt = statusBase + "  " + pct + "%";
        if (total > 0) txt += String.format(java.util.Locale.US, " (%.1f/%.1f MB)", done / 1048576.0, total / 1048576.0);
        else txt += String.format(java.util.Locale.US, " (%.1f MB)", done / 1048576.0);
        if (bps >= 0) txt += String.format(java.util.Locale.US, " · %.1f MB/s", bps / 1048576.0);
        statusView.setText(txt);
    }

    private void hideStatus() { statusView.setVisibility(View.GONE); statusBase = null; }

    private void updateHud() {
        if (indexLoaded && octInfo != null) {
            // PCD#2 八叉树模式 HUD (服务端下发模式)
            hudView.setText(String.format(java.util.Locale.US,
                "PCD#2 %s\n数据源:%s\n节点 %d · 已载 %d · 显示 %d 点\n视锥内 %d · 已下发 %d\n距 %.0fm · SSE %.1f%s",
                fileName, "服务器处理后·按需下发",
                octInfo.nodes.size(), octLoadedCount, nativeDrawnPoints(),
                octQueryVisible, octQueryUsed, nativeCam()[5] / 1000f, octSse,
                secOn ? " · 截面 " + "XYZ".charAt(secAxis) : ""));
            return;
        }
        if (indexLoaded && localOct != null) {
            // PCD#2 手机本地切割模式 HUD
            String dn = "";
            if (importedName != null && !importedName.isEmpty()) dn = importedName;
            else if (fileName != null && !fileName.isEmpty()) dn = fileName;
            else if (lastImportFile != null) dn = lastImportFile.getName();
            final String dispName = dn;
            hudView.setText(String.format(java.util.Locale.US,
                "PCD#2 %s%s\n数据源:%s（%s）\n节点 %d · 已载 %d · 显示 %d 点\n视锥 %d · 本次读 %d 节点/%d 点\n查询 %dms 读点 %dms · 距 %.0fm · SSE %.1f%s",
                (dispName == null || dispName.isEmpty()) ? "" : dispName + " ",
                "",
                importedSource ? "本地导入" : ("processed".equals(loadMode) ? "服务器处理后·按需下发" : "服务器·本地建树"),
                srcFileBytes > 0 ? String.format(java.util.Locale.US, "%.1f MB", srcFileBytes / 1048576.0) : "--",
                localOct.nodeCount, octLoadedCount, nativeDrawnPoints(),
                octQueryVisible, octLastNeed, octQueryUsed,
                octLastQueryMs, octLastReadMs, nativeCam()[5] / 1000f, octSse,
                secOn ? " · 截面 " + "XYZ".charAt(secAxis) : ""));
            return;
        }
        if (!indexLoaded || meta == null) return;
        float[] b = nativeBounds();
        float extX = (b[3] - b[0]) / 1000f, extY = (b[4] - b[1]) / 1000f, extZ = (b[5] - b[2]) / 1000f;
        float[] c = nativeCam();
        int lod = nativeLod();
        int drawn = nativeDrawnPoints();
        String s = String.format("%s · 原始 %.0f 万点", meta.name, meta.pointCount / 1e4f);
        if (meta.lodCellMm != null && lod >= 0 && lod < meta.lodCellMm.length) {
            s += String.format("\nLOD%d 格 %dmm · 显示 %d 点 · 距 %.0fm", lod, meta.lodCellMm[lod], drawn, c[5] / 1000f);
        }
        s += String.format("\n包围盒 %.0f×%.0f×%.0f m", extX, extY, extZ);
        if (secOn) s += "\n截面 " + "XYZ".charAt(secAxis) + (secFlipOn ? "（反向）" : "");
        hudView.setText(s);
    }

    // =====================================================================
    // 相机操作
    // =====================================================================
    private void setTopView() {
        if (!indexLoaded) return;
        float[] c = nativeCam();
        nativeSetCamera(c[0], c[1], c[2], 0f, 1.50f, c[5], c[6]);
        renderView.requestRender();
    }

    private void resetView() {
        if (!indexLoaded) return;
        float[] b = nativeBounds();
        float cx = (b[0] + b[3]) / 2f, cy = (b[1] + b[4]) / 2f, cz = (b[2] + b[5]) / 2f;
        int pw = renderView.getWidth(), ph = renderView.getHeight();
        // 与 PCD1 一致: 初始视距 = 最大边 * 1.25 (竖屏 fit 会把地图缩得过小)
        float ext = Math.max(b[3] - b[0], Math.max(b[4] - b[1], b[5] - b[2]));
        nativeSetCamera(cx, cy, cz, 0f, 1.35f, ext * 1.25f, 55f);
        secPosNorm = 0.5f; secFlipOn = false;
        secSeek.setProgress(500); secFlip.setProgress(0);
        applySection();
        renderView.requestRender();
    }

    private void toggleSection() {
        secOn = !secOn;
        btnSection.setSelected(secOn);
        sectionPanel.setVisibility(secOn ? View.VISIBLE : View.GONE);
        applySection();
        updateHud();
        renderView.requestRender();
    }

    private void updateAxisButtons() {
        for (int i = 0; i < 3; i++) axisBtns[i].setSelected(i == secAxis);
    }

    private void applySection() {
        if (!indexLoaded) return;
        float[] b = nativeBounds();
        int ax = secAxis;
        float lo = ax == 0 ? b[0] : ax == 1 ? b[1] : b[2];
        float hi = ax == 0 ? b[3] : ax == 1 ? b[4] : b[5];
        float pos = lo + (hi - lo) * secPosNorm;
        nativeSetSectionAxis(secOn, ax, pos, secFlipOn);
        renderView.requestRender();
    }

    // =====================================================================
    // 渲染视图：手势 + 帧调度
    // =====================================================================
    private class PcdRenderView extends ImageView {
        private float[] camVals = new float[7];
        private boolean rendering = false;
        private int lastLod = -1;
        private int Wv = 1, Hv = 1;
        private float downX, downY, lastX, lastY;
        private float lastTouchX, lastTouchY;
        private float pinchDist = 0, pinchCx = 0, pinchCy = 0;
        private long lastTapTime = 0;
        private boolean moved = false;
        private float downAz, downEl;

        PcdRenderView(Context ctx) {
            super(ctx);
            setScaleType(ScaleType.FIT_XY);
            setBackgroundColor(0xFF0B0F14);
        }

        void onIndexLoaded() {
            lastLod = -1;
            syncMarkers();
            // 不再 fitToView (竖屏下会把地图缩得过小); nativeOctInit 已把相机设为与 PCD1 相同 (dist=ext*1.25, el=1.35)
            requestRender();
            // 加载完成后立即触发一次视锥查询, 不等用户拖动
            ui.postDelayed(() -> { if (octInfo != null || localOct != null) requestOctreeQuery(); }, 50);
        }

        // 清空显示: 置空白位图 + 清掉 native 里的点位标记
        void clearImage() {
            if (octInfo != null || localOct != null) { nativeOctClear(); octInfo = null; localOct = null; }
            if (frameBitmap != null) {
                int w = frameBitmap.getWidth(), h = frameBitmap.getHeight();
                frameBitmap.eraseColor(0xFF0B0F14);
                if (framePixels != null) java.util.Arrays.fill(framePixels, 0xFF0B0F14);
            }
            MainActivity.this.nativeSetMarkers(null, -1);
            if (frameBitmap != null) setImageBitmap(frameBitmap);
        }

        float getScaleXToPix() { return Wv / (float) Math.max(1, getWidth()); }
        float getScaleYToPix() { return Hv / (float) Math.max(1, getHeight()); }

        void syncMarkers() {
            float[] arr = new float[markers.size() * 3];
            for (int i = 0; i < markers.size(); i++) {
                arr[i * 3] = markers.get(i).x; arr[i * 3 + 1] = markers.get(i).y; arr[i * 3 + 2] = markers.get(i).z;
            }
            MainActivity.this.nativeSetMarkers(arr, -1);
        }

        // 把世界点投影成视图坐标 (与 native 相机数学一致)
        private boolean project(float wx, float wy, float wz, float[] out) {
            float[] c = nativeCam();
            float az = c[3], el = c[4], dist = c[5], fov = c[6];
            float ce = (float) Math.cos(el), se = (float) Math.sin(el), ca = (float) Math.cos(az), sa = (float) Math.sin(az);
            float Fx = ce * sa, Fy = ce * ca, Fz = -se;
            float Rx = Fy, Ry = -Fx; float rl = (float) Math.hypot(Rx, Ry); if (rl < 1e-5f) { Rx = 1; Ry = 0; rl = 1; }
            Rx /= rl; Ry /= rl;
            float Ux = Ry * Fz, Uy = -Rx * Fz, Uz = Rx * Fy - Ry * Fx;
            float camx = c[0] - Fx * dist, camy = c[1] - Fy * dist, camz = c[2] - Fz * dist;
            float ax = wx - camx, ay = wy - camy, az2 = wz - camz;
            float zc = ax * Fx + ay * Fy + az2 * Fz;
            if (zc < 200) return false;
            float xc = ax * Rx + ay * Ry;
            float yc = ax * Ux + ay * Uy + az2 * Uz;
            float f = (Hv * 0.5f) / (float) Math.tan(fov * 0.5 * Math.PI / 180.0);
            float inv = f / zc;
            out[0] = Wv * 0.5f + xc * inv; out[1] = Hv * 0.5f - yc * inv;
            return true;
        }

        int hitMarker(float vx, float vy) {
            float[] pr = new float[2];
            int best = -1; float bestD = 48f * 48f;
            for (int i = 0; i < markers.size(); i++) {
                Marker mk = markers.get(i);
                if (!project(mk.x, mk.y, mk.z, pr)) continue;
                float d = (pr[0] - vx) * (pr[0] - vx) + (pr[1] - vy) * (pr[1] - vy);
                if (d < bestD) { bestD = d; best = i; }
            }
            return best;
        }

        void requestRender() {
            if (rendering) return;
            rendering = true;
            post(frameLoop);
        }

        private final Runnable frameLoop = new Runnable() {
            @Override public void run() {
                rendering = false;
                drawNow();
            }
        };

        @Override protected void onSizeChanged(int w, int h, int oldw, int oldh) {
            super.onSizeChanged(w, h, oldw, oldh);
            if (w <= 0 || h <= 0) return;
            int pw = Math.min(w, 1080);
            float scale = (float) w / pw;
            int ph = Math.max(1, (int) (h / scale));
            Wv = pw; Hv = ph;
            frameBitmap = Bitmap.createBitmap(Wv, Hv, Bitmap.Config.ARGB_8888);
            framePixels = new int[Wv * Hv];
            nativeSetViewport(Wv, Hv);
            setImageBitmap(frameBitmap);
            if (indexLoaded && octInfo == null && localOct == null) { nativeFitToView(Wv, Hv); requestRender(); }
            else if (indexLoaded) requestRender();
        }

        private void drawNow() {
            if (!indexLoaded || framePixels == null) return;
            syncMarkers();
            if (octInfo != null || localOct != null) requestOctreeQuery();   // 相机变化 -> 视锥查询/按需下载
            nativeRender();
            nativeCopyPixels(framePixels);
            frameBitmap.setPixels(framePixels, 0, Wv, 0, 0, Wv, Hv);
            invalidate();
            updateHud();
        }

        // ---- 手势 ----
        private float minDist() {
            if (!indexLoaded) return 2000f;
            float[] b = nativeBounds();
            float ext = Math.max(b[3] - b[0], Math.max(b[4] - b[1], b[5] - b[2]));
            return Math.max(ext * 0.08f, 800f);
        }

        private float maxDist() {
            if (!indexLoaded) return 1200000f;
            float[] b = nativeBounds();
            float ext = Math.max(b[3] - b[0], Math.max(b[4] - b[1], b[5] - b[2]));
            return ext * 6.0f;
        }

        private void panByPixels(float dx, float dy) {
            float[] c = nativeCam();
            float az = c[3], el = c[4], dist = c[5], fov = c[6];
            float ce = (float) Math.cos(el), se = (float) Math.sin(el);
            float ca = (float) Math.cos(az), sa = (float) Math.sin(az);
            float Fx = ce * sa, Fy = ce * ca, Fz = -se;
            float Rx = Fy, Ry = -Fx, Rz = 0;
            float rl = (float) Math.hypot(Rx, Ry);
            if (rl < 1e-5f) { Rx = 1; Ry = 0; rl = 1; }
            Rx /= rl; Ry /= rl;
            float Ux = Ry * Fz, Uy = -Rx * Fz, Uz = Rx * Fy - Ry * Fx;
            float f = (Hv * 0.5f) / (float) Math.tan(fov * 0.5 * Math.PI / 180.0);
            float wp = dist / f;
            float mx = (-dx * Rx + dy * Ux) * wp;
            float my = (-dx * Ry + dy * Uy) * wp;
            float mz = (0 * Rx + dy * Uz) * wp;
            nativeSetCamera(c[0] + mx, c[1] + my, c[2] + mz, c[3], c[4], c[5], c[6]);
        }

        private float angleOf(float x, float y) { return (float) Math.atan2(y - getHeight() / 2f, x - getWidth() / 2f); }
        private float radiusOf(float x, float y) { return (float) Math.hypot(x - getWidth() / 2f, y - getHeight() / 2f); }

        @Override
        public boolean onTouchEvent(MotionEvent e) {
            if (!indexLoaded) return super.onTouchEvent(e);
            int action = e.getActionMasked();
            if (action == MotionEvent.ACTION_DOWN || action == MotionEvent.ACTION_POINTER_DOWN) {
                octInteracting = true;
            } else if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
                // 松手 220ms 后再查询 (避免拖动过程中一直发请求/重排画面导致卡顿)
                ui.postDelayed(() -> {
                    octInteracting = false;
                    if (octInfo != null || localOct != null) requestOctreeQuery();
                }, 220);
            }
            switch (action) {
                case MotionEvent.ACTION_DOWN:
                    downX = lastX = lastTouchX = e.getX(); downY = lastY = lastTouchY = e.getY();
                    moved = false;
                    camVals = nativeCam();
                    downAz = camVals[3]; downEl = camVals[4];
                    break;
                case MotionEvent.ACTION_POINTER_DOWN:
                    if (e.getPointerCount() == 2) {
                        fitTwoFinger(e);
                    }
                    break;
                case MotionEvent.ACTION_MOVE:
                    if (e.getPointerCount() == 1) {
                        // 用历史采样拆成小步，避免 adb/快速滑动只给两三个大跳变点时丢角度
                        int hc = e.getHistorySize();
                        float px = lastTouchX, py = lastTouchY;
                        float[] c = nativeCam();
                        float az = c[3], el = c[4];
                        boolean any = false;
                        for (int h = 0; h < hc; h++) {
                            float hx = e.getHistoricalX(h), hy = e.getHistoricalY(h);
                            float dx = hx - px, dy = hy - py;
                            px = hx; py = hy;
                            if (Math.abs(dx) + Math.abs(dy) < 0.5f) continue;
                            az -= dx * 0.008f;
                            el = Math.max(-1.3f, Math.min(1.55f, el + dy * 0.008f));
                            any = true;
                        }
                        float x = e.getX(), y = e.getY();
                        float dx = x - px, dy = y - py;
                        if (Math.abs(dx) + Math.abs(dy) >= 0.5f) {
                            az -= dx * 0.008f;
                            el = Math.max(-1.3f, Math.min(1.55f, el + dy * 0.008f));
                            any = true;
                        }
                        lastTouchX = x; lastTouchY = y;
                        lastX = x; lastY = y;
                        if (Math.abs(x - downX) + Math.abs(y - downY) > 3) moved = true;
                        if (any) {
                            nativeSetCamera(c[0], c[1], c[2], az, el, c[5], c[6]);
                            requestRender();
                        }
                    } else if (e.getPointerCount() >= 2) {
                        float d = (float) Math.hypot(e.getX(0) - e.getX(1), e.getY(0) - e.getY(1));
                        float cx = (e.getX(0) + e.getX(1)) / 2f, cy = (e.getY(0) + e.getY(1)) / 2f;
                        float[] c = nativeCam();
                        float scale = d / Math.max(1f, pinchDist);
                        float ndist = c[5] / scale;
                        ndist = Math.max(minDist(), Math.min(maxDist(), ndist));
                        nativeSetCamera(c[0], c[1], c[2], c[3], c[4], ndist, c[6]);
                        panByPixels(cx - pinchCx, cy - pinchCy);
                        pinchDist = d; pinchCx = cx; pinchCy = cy;
                        lastTouchX = cx; lastTouchY = cy;
                        requestRender();
                    }
                    break;
                case MotionEvent.ACTION_POINTER_UP:
                    // 剩一根手指时重置基准
                    if (e.getPointerCount() == 2) {
                        int keep = e.getActionIndex() == 0 ? 1 : 0;
                        lastX = e.getX(keep); lastY = e.getY(keep);
                    }
                    break;
                case MotionEvent.ACTION_UP:
                    if (!moved) {
                        long now = System.currentTimeMillis();
                        boolean dbl = now - lastTapTime < 350;
                        lastTapTime = dbl ? 0 : now;
                        if (dbl) {
                            resetView();
                        } else {
                            // 单击: 标点模式下新建点位; 否则若点中已有标记则编辑
                            if (markMode) {
                                onModelClick(e.getX(), e.getY());
                            } else {
                                int hit = hitMarker(e.getX(), e.getY());
                                if (hit >= 0) {
                                    Marker mk = markers.get(hit);
                                    buildMarkerDialog(hit, mk.x, mk.y, mk.z, true);
                                }
                            }
                        }
                    }
                    break;
            }
            return true;
        }

        private void fitTwoFinger(MotionEvent e) {
            pinchDist = (float) Math.hypot(e.getX(0) - e.getX(1), e.getY(0) - e.getY(1));
            pinchCx = (e.getX(0) + e.getX(1)) / 2f;
            pinchCy = (e.getY(0) + e.getY(1)) / 2f;
        }
    }
}
