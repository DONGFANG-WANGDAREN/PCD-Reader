package com.pcdreader.hardtest;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Locale;

/**
 * PCD硬件检测: 不用任何 pcd 文件, 纯靠本机性能基准判断该用 PCD1(体素) 还是 PCD2(八叉树)。
 *
 * 测 5 项，全部按「实际用起来的体感」定权重：
 *  1) 内存余量  (ActivityManager.getMemoryClass + MemAvailable + 低内存标志)  —— 最重，PCD2 会 OOM/被系统杀
 *  2) CPU 单线程（查询/建树是单线程 Java/C++）
 *  3) CPU 多线程（建树并行度）
 *  4) 渲染一帧 40 万点（软件渲染，PCD2 每帧预算）
 *  5) 内存带宽（渲染扫描）
 *  磁盘不太影响体感（只影响加载），不作为 PCD2 的加分项。
 *
 * 判定：任何一项「硬伤」（内存不足 / 渲染过慢 / CPU 很弱）直接判 PCD1；否则 PCD2。
 */
public class MainActivity extends Activity {
    static { System.loadLibrary("pcdrender"); }

    private native void nativeSetViewport(int w, int h);
    private native void nativeOctSetup(float[] bounds);
    private native int nativeOctAddNodes(int[] ids, int[] lods, int[] counts, int[] starts, float[] xyzAll, int[] rgbAll);
    private native void nativeRender();
    private native int nativeDrawn();
    private native void nativeOctClear();
    private native double nativeRenderTimedMs();
    private native boolean nativeBuildLocal(String pcdPath, String outDir, int maxDepth, int basePoints, Object cb);
    public void onBuildProgress(int pct, String msg) { }

    private Handler ui = new Handler(Looper.getMainLooper());
    private TextView tvRec, tvDevice, tvDetail;
    private Button btnRun;
    private boolean running = false;
    private String renderWhy = null;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        buildUi();
        detect();
    }

    private int dp(float v) { return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v, getResources().getDisplayMetrics())); }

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
        tvRec.setTextSize(20);
        tvRec.setGravity(Gravity.CENTER);
        tvRec.setPadding(dp(8), dp(16), dp(8), dp(16));
        tvRec.setBackgroundColor(0xFF141D2A);
        tvRec.setText("点击「开始检测」");
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp.topMargin = dp(10);
        col.addView(tvRec, rlp);

        tvDetail = new TextView(this);
        tvDetail.setTextColor(0xFFB8C6DA);
        tvDetail.setTextSize(12);
        tvDetail.setPadding(0, dp(10), 0, dp(24));
        tvDetail.setText("检测项：内存余量、CPU 单/多线程、渲染 40 万点一帧耗时、内存带宽。\n不需要 pcd 文件。");
        col.addView(tvDetail);

        ScrollView sv = new ScrollView(this);
        sv.addView(col);
        root.addView(sv, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        setContentView(root);
    }

    private void detect() {
        tvDevice.setText(String.format(Locale.US, "%s %s · Android %s · %s · %d 核 · 内存 %d MB",
                Build.MANUFACTURER, Build.MODEL, Build.VERSION.RELEASE, Build.BOARD,
                Runtime.getRuntime().availableProcessors(), totalMemMB()));
    }

    private void runAll() {
        if (running) return;
        running = true;
        btnRun.setEnabled(false);
        tvRec.setText("检测中…");
        tvDetail.setText("");
        new Thread(() -> {
            try {
                // 1) 内存: 应用可用堆上限 + 系统 MemAvailable + 低内存标志
                ActivityManager am = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
                int memClass = am.getMemoryClass();               // MB
                boolean lowRam = am.isLowRamDevice();
                long memAvail = memAvailableMB();
                long memTotal = totalMemMB();
                // 软门槛: 应用堆 < 256MB 或 低内存设备 → 内存吃紧
                boolean memTight = lowRam || memClass < 256;
                // 硬门槛: 总内存 < 4GB 或 可用 < 1.2GB → 直接 PCD1 (PCD2 会 OOM/被杀)
                // 应用堆上限是系统给本 App 的硬上限, 最可靠; 2822MB 可用/7592 总 只是当时机器忙, 不作判据
                // 堆 < 320MB 视为吃紧: PCD2 节点 500MB + 原始 252MB + Java 缓冲, 堆小的机子会被系统杀
                boolean memHard = memTotal < 4096 || memClass < 320 || memAvail < 1200;

                Bench.Result rCpu1 = Bench.cpuSingle(1);
                Bench.Result rCpuN = Bench.cpuMulti(Runtime.getRuntime().availableProcessors());
                Bench.Result rMem = Bench.memBandwidth();
                // 磁盘只记录，不参与 PCD2 判定
                Bench.Result rDisk = Bench.diskSpeed(new File(getCacheDir(), "ht"));

                // 2) 渲染 40 万点一帧: 真实尺寸 (1280x2400, 与 PCD2 每帧预算同量级), 跑 3 帧取最快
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
                    nativeSetViewport(1280, 2400);
                    nativeOctSetup(new float[]{-12, -12, -6, 12, 12, 6});
                    int[] ids = {0}, lods = {0}, counts = {n}, starts = {0};
                    nativeOctAddNodes(ids, lods, counts, starts, xyz, rgb);
                    // 每次测之前 clear+重新 add, 强制全量重绘 (否则增量路径直接跳过, 计到 0)
                    double best = -1;
                    for (int rep = 0; rep < 3; rep++) {
                        nativeOctClear();
                        nativeOctSetup(new float[]{-12, -12, -6, 12, 12, 6});
                        nativeOctAddNodes(ids, lods, counts, starts, xyz, rgb);
                        double ms = nativeRenderTimedMs();
                        if (ms > 0 && (best < 0 || ms < best)) best = ms;
                    }
                    renderMs = best;
                    int drawn = nativeDrawn();
                    android.util.Log.i("HardTest", "renderMs=" + renderMs + " drawn=" + drawn);
                    if (drawn <= 0) renderWhy = "native 未画出点（drawn=0）";
                } catch (Throwable t) { renderMs = 0; }

                // 3) 建树速度: 用 50 万点 (PCD2 全量下载是 2203 万点, 同比例) 建一次八叉树, 换算到 2203 万点的时间
                double buildMs = 0;
                try {
                    int nPts = 500000;
                    File pcd = new File(getCacheDir(), "bench.pcd");
                    writeSyntheticPcd(pcd, nPts);
                    File outDir = new File(getCacheDir(), "bench_oct");
                    outDir.mkdirs();
                    new File(outDir, "index.bin").delete(); new File(outDir, "nodes.bin").delete();
                    long t0 = System.nanoTime();
                    nativeBuildLocal(pcd.getAbsolutePath(), outDir.getAbsolutePath(), 4, 2000, this);
                    buildMs = (System.nanoTime() - t0) / 1e6;
                    pcd.delete(); outDir.delete();
                } catch (Throwable t) { buildMs = 0; }
                // 换算: 50 万点耗时 * (2203/50) ≈ 22M 点建树耗时 (线性近似, 仅供参考)
                double build22Mms = buildMs * (2203.0 / 50.0);

                // ---- 评分 (0~100) ----
                double sCpu1 = rCpu1.score, sCpuN = rCpuN.score, sMem = rMem.score;
                double sHeap = score(memClass, 128, 512);
                double sRender = (renderMs > 0 && renderWhy == null) ? scoreInverse(renderMs, 80, 500) : 0;   // <=0 或未画出 = 不给分
                double sMemAvail = score(memAvail, 1500, 4000);   // 仅展示用

                // 综合分: 内存(可用+堆)权重最大
                double total = 0.30 * sHeap + 0.20 * sCpu1 + 0.25 * sRender + 0.10 * sCpuN + 0.15 * sMem;

                // ---- 硬伤判定: 任一硬伤 → PCD1 ----
                String why = null;
                if (memHard) why = String.format(Locale.US, "内存/堆不足（总 %dMB / 可用 %dMB / 应用堆 %dMB，<320MB 视为吃紧），PCD2 内存大户会被系统杀/OOM", memTotal, memAvail, memClass);
                else if (lowRam) why = "系统标记为低内存设备（isLowRamDevice）";
                else if (renderMs <= 0) why = "渲染测试未测出（无法跑完 40 万点一帧），不具备 PCD2 渲染条件";
                else if (renderMs > 150) why = String.format(Locale.US, "渲染 40 万点一帧 %.0f ms（>150ms 会明显掉帧/卡顿）", renderMs);
                else if (build22Mms > 60000) why = String.format(Locale.US, "按 50 万点实测 %.0f ms 推算 2203 万点建树约 %.0f 秒（>60 秒）", buildMs, build22Mms / 1000);
                else if (sCpu1 < 30) why = String.format(Locale.US, "CPU 单线程 %.0f Mops/s 偏弱，查询/建树会慢", rCpu1.value);
                else if (total < 55) why = String.format(Locale.US, "综合分 %.0f 未达 55，余量不够", total);

                String rec = (why == null) ? "PCD2（八叉树）" : "PCD1（体素）";

                StringBuilder sb = new StringBuilder();
                sb.append(String.format(Locale.US, "内存: 总 %dMB · 可用 %dMB · 应用堆 %dMB · 低内存=%s\n", memTotal, memAvail, memClass, lowRam ? "是" : "否"));
                sb.append(String.format(Locale.US, "CPU 单线程: %.0f Mops/s (%.0f分)\n", rCpu1.value, sCpu1));
                sb.append(String.format(Locale.US, "CPU 多线程: %.0f Mops/s (%.0f分)\n", rCpuN.value, sCpuN));
                sb.append(String.format(Locale.US, "渲染 40 万点一帧: %.1f ms (%.0f分)\n", renderMs, sRender));
                sb.append(String.format(Locale.US, "内存带宽: %.0f MB/s (%.0f分)\n", rMem.value, sMem));
                sb.append(String.format(Locale.US, "建树(50 万点): %.0f ms → 推算 2203 万点 ~%.0f 秒\n", buildMs, build22Mms / 1000));
                sb.append(String.format(Locale.US, "磁盘读写: %.0f MB/s（不参与判定）\n", rDisk.value));
                sb.append(String.format(Locale.US, "综合分: %.0f\n", total));
                if (why != null) sb.append("原因: ").append(why).append("\n");
                sb.append("\n判定规则: 内存吃紧(总<4GB 或 可用<1.2GB 或 应用堆<320MB)、渲染>150ms、建树>60s、CPU单线程<30、综合<55 —— 任一命中 → PCD1。\n");

                final String fRec = rec, fDet = sb.toString();
                ui.post(() -> {
                    tvRec.setText(fRec);
                    tvDetail.setText(fDet);
                    running = false; btnRun.setEnabled(true);
                });
            } catch (Exception e) {
                ui.post(() -> { tvRec.setText("检测失败"); running = false; btnRun.setEnabled(true); });
            }
        }).start();
    }

    /** 写一个合成 PCD (binary, xyz float32) 给建树测速用: 随机点 + 一个 2km 见方区域 */
    private static void writeSyntheticPcd(File f, int n) throws Exception {
        try (java.io.FileOutputStream o = new java.io.FileOutputStream(f)) {
            String hdr = "VERSION 0.7\nFIELDS x y z\nSIZE 4 4 4\nTYPE F F F\nCOUNT 1 1 1\nWIDTH " + n + "\nHEIGHT 1\nPOINTS " + n + "\nDATA binary\n";
            o.write(hdr.getBytes("US-ASCII"));
            java.nio.ByteBuffer bb = java.nio.ByteBuffer.allocate(1 << 20).order(java.nio.ByteOrder.LITTLE_ENDIAN);
            java.util.Random rnd = new java.util.Random(11);
            int left = n;
            while (left > 0) {
                bb.clear();
                int m = Math.min(left, 1 << 20 / 12);
                for (int i = 0; i < m; i++) {
                    bb.putFloat((float) (rnd.nextDouble() * 2000 - 1000));
                    bb.putFloat((float) (rnd.nextDouble() * 2000 - 1000));
                    bb.putFloat((float) (rnd.nextDouble() * 200 - 100));
                }
                o.write(bb.array(), 0, bb.position());
                left -= m;
            }
        }
    }

    static double score(double v, double lo, double hi) {
        if (hi <= lo) return 0;
        return Math.max(0, Math.min(100, (v - lo) / (hi - lo) * 100));
    }

    static double scoreInverse(double v, double best, double worst) {
        if (v <= best) return 100;
        if (v >= worst) return 0;
        return (1 - (v - best) / (worst - best)) * 100;
    }

    private static long totalMemMB() {
        try (BufferedReader r = new BufferedReader(new FileReader("/proc/meminfo"))) {
            String l;
            while ((l = r.readLine()) != null) {
                if (l.startsWith("MemTotal:")) return Long.parseLong(l.replaceAll("[^0-9]", "")) / 1024;
            }
        } catch (Exception ignored) { }
        return 0;
    }

    private static long memAvailableMB() {
        try (BufferedReader r = new BufferedReader(new FileReader("/proc/meminfo"))) {
            String l;
            while ((l = r.readLine()) != null) {
                if (l.startsWith("MemAvailable:")) return Long.parseLong(l.replaceAll("[^0-9]", "")) / 1024;
            }
        } catch (Exception ignored) { }
        return 0;
    }
}
