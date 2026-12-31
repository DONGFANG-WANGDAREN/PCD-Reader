package com.pcdreader.hardtest;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.StatFs;
import android.os.SystemClock;

import java.io.File;
import java.io.RandomAccessFile;

/**
 * 硬件基准测试内核 (纯 Java + native):
 *   1) CPU 单线程整数 (万点体素化一帧的量级)
 *   2) CPU 多线程整数 (nproc 并行)
 *   3) 内存带宽 (顺序读写 32MB)
 *   4) 磁盘顺序写/读 64MB
 * 结果：单项 ns/op 或 MB/s，以及 0~100 分。
 */
public class Bench {
    public static class Result {
        public String key, label, unit;
        public double value;      // 原始测量值 (越大越好 或 越小越好, 见 lowerBetter)
        public boolean lowerBetter;
        public double score;      // 0..100
    }

    public static Result cpuSingle(int threads) {
        // 2000 万次 32-bit 乘加 (单线程), 得到 ms
        long t0 = System.nanoTime();
        int h = 0x12345678;
        final int N = 20_000_000;
        for (int i = 0; i < N; i++) {
            h = (h * 1103515245 + 12345) ^ (h >>> 7);
            h = h * 2654435761L > 0 ? h : h + 1;
        }
        long dt = System.nanoTime() - t0;
        Result r = new Result();
        r.key = "cpuSingle"; r.label = "CPU 单线程（整数运算）"; r.unit = "Mops/s"; r.lowerBetter = false;
        r.value = N / 1e6 / (dt / 1e9);
        r.score = score(r.value, 35, 160);   // 中低端 ~40-60, 高端 ~150
        if (h == 42) System.out.print("");
        return r;
    }

    public static Result cpuMulti(int threads) {
        final int N = 20_000_000;
        final int T = Math.max(1, threads);
        final Thread[] th = new Thread[T];
        final long[] ns = new long[T];
        long t0 = System.nanoTime();
        for (int k = 0; k < T; k++) {
            final int kk = k;
            th[k] = new Thread(() -> {
                int h = 0x12345678 + kk;
                long s = System.nanoTime();
                for (int i = 0; i < N; i++) {
                    h = (h * 1103515245 + 12345) ^ (h >>> 7);
                    h = h * 2654435761L > 0 ? h : h + 1;
                }
                ns[kk] = System.nanoTime() - s;
                if (h == 42) System.out.print("");
            });
            th[k].start();
        }
        for (Thread t : th) {
            try { t.join(); } catch (InterruptedException e) { }
        }
        long dt = System.nanoTime() - t0;
        Result r = new Result();
        r.key = "cpuMulti"; r.label = "CPU 多线程（" + T + " 核并行）"; r.unit = "Mops/s"; r.lowerBetter = false;
        r.value = (double) N * T / 1e6 / (dt / 1e9);
        r.score = score(r.value, 60, 260);
        return r;
    }

    public static Result memBandwidth() {
        // 顺序 读+写 32MB (float/int 数组), 得到 MB/s
        final int N = 8 * 1024 * 1024;   // 32MB int[]
        int[] a = new int[N];
        int[] b = new int[N];
        for (int i = 0; i < N; i++) a[i] = i * 31 + 7;
        long t0 = System.nanoTime();
        for (int rep = 0; rep < 4; rep++) {
            for (int i = 0; i < N; i++) b[i] = a[i] * 3 + (b[i] & 7);
        }
        long dt = System.nanoTime() - t0;
        double bytes = (double) N * 4 * 2 * 4;   // 4 reps, 读+写
        Result r = new Result();
        r.key = "mem"; r.label = "内存带宽（顺序读写）"; r.unit = "MB/s"; r.lowerBetter = false;
        r.value = bytes / 1048576.0 / (dt / 1e9);
        r.score = score(r.value, 1200, 6000);
        if (b[N - 1] == 42) System.out.print("");
        return r;
    }

    public static Result diskSpeed(File dir) {
        // 64MB 顺序写 + 读, MB/s
        dir.mkdirs();
        final int SZ = 64 * 1024 * 1024;
        byte[] buf = new byte[1 << 20];
        for (int i = 0; i < buf.length; i++) buf[i] = (byte) (i * 7);
        File f = new File(dir, "bench_disk.tmp");
        double writeMBs, readMBs;
        try {
            long t0 = System.nanoTime();
            try (java.io.FileOutputStream o = new java.io.FileOutputStream(f)) {
                for (int i = 0; i < SZ / buf.length; i++) o.write(buf);
            }
            long t1 = System.nanoTime();
            try (java.io.FileInputStream in = new java.io.FileInputStream(f)) {
                int n, tot = 0;
                byte[] rb = new byte[1 << 20];
                while ((n = in.read(rb)) > 0) tot += n;
            }
            long t2 = System.nanoTime();
            writeMBs = 64.0 / ((t1 - t0) / 1e9);
            readMBs = 64.0 / ((t2 - t1) / 1e9);
        } catch (Exception e) {
            writeMBs = 0; readMBs = 0;
        }
        f.delete();
        Result r = new Result();
        r.key = "disk"; r.label = "磁盘顺序读写（64MB）"; r.unit = "MB/s"; r.lowerBetter = false;
        r.value = (writeMBs + readMBs) / 2;
        r.score = score(r.value, 80, 700);
        return r;
    }

    /** 线性映射 score: value<=lo -> 0, value>=hi -> 100, 中间线性 */
    static double score(double v, double lo, double hi) {
        if (hi <= lo) return 0;
        double s = (v - lo) / (hi - lo) * 100.0;
        return Math.max(0, Math.min(100, s));
    }

    public static Result launch(File cacheDir) {
        return null;
    }
}
