package com.pcdreader.hardtest;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.io.File;
import java.util.Locale;

/**
 * PCD硬件检测: 不用任何 pcd 文件, 纯靠本机性能基准来判断该用 PCD1(体素) 还是 PCD2(八叉树)。
 * 测: CPU 单线程/多线程、内存带宽、磁盘读写、GPU 渲染能力 (软件渲染一帧 40 万点的量级)、内存容量。
 * 最后给出「PCD1」或「PCD2」结论。
 */
public class MainActivity extends Activity {
    static { System.loadLibrary("pcdrender"); }

    private native void nativeSetViewport(int w, int h);
    private native void nativeOctSetup(float[] bounds);
    private native int nativeOctAddNodes(int[] ids, int[] lods, int[] counts, int[] starts, float[] xyzAll, int[] rgbAll);
    private native void nativeRender();
    private native int nativeDrawn();
    private native float[] nativeBounds();

    private Handler ui = new Handler(Looper.getMainLooper());
    private TextView tvRec, tvDevice, tvDetail;
    private Button btnRun;
    private boolean running = false;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        buildUi();
        detect();
    }

    private int dp(float v) { return Math.round(getResources().getDisplayMetrics().density * v); }

    private Button makeBtn(String text) {
        Button bt = new Button(this);
        bt.setText(text);
        bt.setTextColor(0xFFCFE3FF);
        bt.setTextSize(16);
        bt.setAllCaps(false);
        bt.setBackgroundResource(R.drawable.btn_base);
        bt.setPadding(0, 0, 0, 0);
        return bt;
    }

    private void buildUi() {
        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0xFF0B0F14);
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(dp(14), dp(30), dp(14), dp(12));

        TextView title = new TextView(this);
        title.setText("PCD 硬件检测");
        title.setTextColor(0xFFFFFFFF);
        title.setTextSize(22);
        col.addView(title);

        tvDevice = new TextView(this);
        tvDevice.setTextColor(0xFF9FB3CC);
        tvDevice.setTextSize(12);
        tvDevice.setPadding(0, dp(4), 0, dp(8));
        col.addView(tvDevice);

        btnRun = makeBtn("开始检测");
        btnRun.setOnClickListener(v -> runAll());
        col.addView(btnRun, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(50)));

        tvRec = new TextView(this);
        tvRec.setTextColor(0xFFFFD54A);
        tvRec.setTextSize(19);
        tvRec.setGravity(Gravity.CENTER);
        tvRec.setPadding(dp(8), dp(14), dp(8), dp(14));
        tvRec.setBackgroundColor(0xFF141D2A);
        tvRec.setText("点击「开始检测」");
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp.topMargin = dp(10);
        col.addView(tvRec, rlp);

        tvDetail = new TextView(this);
        tvDetail.setTextColor(0xFFB8C6DA);
        tvDetail.setTextSize(12);
        tvDetail.setPadding(0, dp(10), 0, dp(24));
        tvDetail.setText("检测项：CPU 单线程 / 多线程、内存带宽与容量、磁盘读写。\n不需要 pcd 文件，按本机性能判断更适合 PCD1 还是 PCD2。");
        col.addView(tvDetail);

        ScrollView sv = new ScrollView(this);
        sv.addView(col);
        root.addView(sv, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        setContentView(root);
    }

    private void detect() {
        tvDevice.setText(String.format(Locale.US, "%s %s · Android %s · %s · %d 核 · 内存 %d MB · 存储 %d MB",
                Build.MANUFACTURER, Build.MODEL, Build.VERSION.RELEASE, Build.BOARD,
                Runtime.getRuntime().availableProcessors(), totalMemMB(), availStorageMB()));
    }

    private void runAll() {
        if (running) return;
        running = true;
        btnRun.setEnabled(false);
        tvRec.setText("检测中…");
        tvDetail.setText("");
        new Thread(() -> {
            try {
                Bench.Result rCpu1 = Bench.cpuSingle(1);
                Bench.Result rCpuN = Bench.cpuMulti(Runtime.getRuntime().availableProcessors());
                Bench.Result rMem = Bench.memBandwidth();
                Bench.Result rDisk = Bench.diskSpeed(new File(getCacheDir(), "ht"));
                // 渲染能力: 用软件渲染器跑 40 万点一帧 (PCD2 每帧预算) 测耗时
                double renderMs = 0;
                try {
                    int n = 400000;
                    float[] xyz = new float[n * 3];
                    int[] rgb = new int[n * 3];
                    java.util.Random rnd = new java.util.Random(7);
                    for (int i = 0; i < n; i++) {
                        xyz[i * 3] = (float) (rnd.nextDouble() - 0.5) * 2000;
                        xyz[i * 3 + 1] = (float) (rnd.nextDouble() - 0.5) * 2000;
                        xyz[i * 3 + 2] = (float) (rnd.nextDouble() - 0.5) * 1000;
                        rgb[i * 3] = 240; rgb[i * 3 + 1] = 230; rgb[i * 3 + 2] = 210;
                    }
                    nativeSetViewport(1080, 2340);
                    nativeOctSetup(new float[]{-12, -12, -6, 12, 12, 6});
                    int[] ids = {0}, lods = {0}, counts = {n}, starts = {0};
                    nativeOctAddNodes(ids, lods, counts, starts, xyz, rgb);
                    long t0 = System.nanoTime();
                    nativeRender();
                    renderMs = (System.nanoTime() - t0) / 1e6;
                } catch (Throwable t) { renderMs = 0; }
                double sCpu1 = rCpu1.score, sCpuN = rCpuN.score, sMem = rMem.score, sDisk = rDisk.score;
                double sRender = renderMs > 0 ? scoreInverse(renderMs, 60, 600) : 50;
                long memMB = totalMemMB();
                boolean okMem = memMB >= 6144;      // PCD2 需 6GB+ (原始 252MB + 节点 ~500MB + Java 开销)
                boolean okCpu = sCpu1 >= 45 || sCpuN >= 50;
                double total = 0.20 * sCpu1 + 0.15 * sCpuN + 0.15 * sMem + 0.10 * sDisk + 0.15 * sRender + 0.25 * (okMem ? 100 : 0);
                String rec;
                if (okMem && okCpu && total >= 55) rec = "PCD2（八叉树）";
                else rec = "PCD1（体素）";
                String detail = String.format(Locale.US,
                        "CPU 单线程: %.1f Mops/s (%.0f分)\nCPU 多线程: %.1f Mops/s (%.0f分)\n内存带宽: %.0f MB/s (%.0f分)\n磁盘读写: %.0f MB/s (%.0f分)\n渲染 40 万点一帧: %.0f ms (%.0f分)\n内存: %d MB (%s)\n",
                        rCpu1.value, sCpu1, rCpuN.value, sCpuN, rMem.value, sMem, rDisk.value, sDisk,
                        renderMs, sRender, memMB, okMem ? "≥6GB" : "<6GB");
                ui.post(() -> {
                    tvRec.setText(rec);
                    tvDetail.setText(detail);
                    running = false; btnRun.setEnabled(true);
                });
            } catch (Exception e) {
                ui.post(() -> { tvRec.setText("检测失败"); running = false; btnRun.setEnabled(true); });
            }
        }).start();
    }

    static double scoreInverse(double v, double best, double worst) {
        if (v <= best) return 100;
        if (v >= worst) return 0;
        return (1 - (v - best) / (worst - best)) * 100;
    }

    private static long totalMemMB() {
        try (java.io.BufferedReader r = new java.io.BufferedReader(new java.io.FileReader("/proc/meminfo"))) {
            String l;
            while ((l = r.readLine()) != null) {
                if (l.startsWith("MemTotal:")) return Long.parseLong(l.replaceAll("[^0-9]", "")) / 1024;
            }
        } catch (Exception ignored) { }
        return 0;
    }

    private static long availStorageMB() {
        try {
            android.os.StatFs sf = new android.os.StatFs(android.os.Environment.getDataDirectory().getPath());
            return sf.getAvailableBytes() / 1048576;
        } catch (Exception e) { return 0; }
    }
}
