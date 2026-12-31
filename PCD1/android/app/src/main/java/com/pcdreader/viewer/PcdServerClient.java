package com.pcdreader.viewer;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * 电脑端 PCD 分发服务的客户端（见 server/server.py）。
 * 所有网络请求都在后台线程执行，回调通过 callback 回主线程。
 */
public class PcdServerClient {

    public interface Callback<T> {
        void onSuccess(T result);
        void onError(Throwable e);
        void onProgress(int percent); // 可选，默认不调用
    }

    public static class FileInfo {
        public String name;
        public long size;
    }

    public static class IndexMeta {
        public String name;
        public long pointCount;
        public long pcdiBytes;
        public float[] bounds; // minX,minY,minZ,maxX,maxY,maxZ (米)
        public int[] lodCellMm;
        public int[] lodNodes;
        public int[][] lodGrid;
        public String rawJson;
    }

    private static String enc(String s) {
        try { return URLEncoder.encode(s, "UTF-8").replace("+", "%20"); } catch (Exception e) { return s; }
    }

    public static List<FileInfo> listFiles(String host, int port) throws Exception {
        String body = getString("http://" + host + ":" + port + "/files");
        JSONArray arr = new JSONArray(body);
        List<FileInfo> out = new ArrayList<>();
        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.getJSONObject(i);
            FileInfo fi = new FileInfo();
            fi.name = o.getString("name");
            fi.size = o.getLong("size");
            out.add(fi);
        }
        return out;
    }

    public static IndexMeta getMeta(String host, int port, String name) throws Exception {
        String body = getString("http://" + host + ":" + port + "/files/" + enc(name) + "/meta");
        return parseMeta(new JSONObject(body));
    }

    public static IndexMeta parseMeta(JSONObject o) throws Exception {
        IndexMeta m = new IndexMeta();
        m.rawJson = o.toString();
        String name = o.optString("name", "");
        m.name = o.optString("name", name);
        m.pointCount = o.optLong("pointCount");
        m.pcdiBytes = o.optLong("pcdiBytes");
        JSONArray b = o.getJSONArray("bounds");
        m.bounds = new float[6];
        for (int i = 0; i < 6; i++) m.bounds[i] = (float) b.getDouble(i);
        JSONArray lc = o.getJSONArray("lodCellMm");
        m.lodCellMm = new int[lc.length()];
        for (int i = 0; i < m.lodCellMm.length; i++) m.lodCellMm[i] = lc.getInt(i);
        JSONArray ln = o.getJSONArray("lodNodes");
        m.lodNodes = new int[ln.length()];
        for (int i = 0; i < m.lodNodes.length; i++) m.lodNodes[i] = ln.getInt(i);
        JSONArray lg = o.getJSONArray("lodGrid");
        m.lodGrid = new int[lg.length()][];
        for (int i = 0; i < lg.length(); i++) {
            JSONArray row = lg.getJSONArray(i);
            m.lodGrid[i] = new int[]{row.getInt(0), row.getInt(1), row.getInt(2)};
        }
        return m;
    }

    /** 下载原始 .pcd 到 dest (全量接收; 每次都真实下载, 不复用旧文件); onPercent 0..100 */
    public static void downloadPcd(String host, int port, String name, File dest,
                                   ProgressListener listener) throws Exception {
        downloadPcd(host, port, name, dest, listener, null);
    }

    public static void downloadPcd(String host, int port, String name, File dest,
                                   ProgressListener listener, BytesListener blistener) throws Exception {
        downloadPcd(host, port, name, dest, listener, blistener, null);
    }

    /** 可取消版: cancel != null 时, 线程被中断 (cancel.cancel() -> Thread.interrupt()) 会立刻抛 CancelledException */
    public static void downloadPcd(String host, int port, String name, File dest,
                                   ProgressListener listener, BytesListener blistener,
                                   CancelSignal cancel) throws Exception {
        URL url = new URL("http://" + host + ":" + port + "/files/" + enc(name) + "/pcd");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(8000);
        conn.setReadTimeout(300000);
        int code = conn.getResponseCode();
        if (code != 200) throw new IOException("HTTP " + code);
        long total = conn.getContentLengthLong();
        File tmp = new File(dest.getParentFile(), dest.getName() + ".part");
        try (InputStream in = conn.getInputStream(); FileOutputStream out = new FileOutputStream(tmp)) {
            byte[] buf = new byte[256 * 1024];
            long done = 0;
            int n;
            int lastPct = -1;
            long t0 = System.currentTimeMillis(), lastCb = 0;
            while ((n = in.read(buf)) > 0) {
                if (cancel != null && cancel.isCancelled()) throw new CancelledException();
                out.write(buf, 0, n);
                done += n;
                int pct = total > 0 ? (int) (done * 100 / total) : 0;
                if (pct != lastPct) { lastPct = pct; if (listener != null) listener.onPercent(pct); }
                if (blistener != null) {
                    long now = System.currentTimeMillis();
                    if (now - lastCb >= 200 || (total > 0 && done >= total)) {
                        lastCb = now;
                        double sec = Math.max(0.001, (now - t0) / 1000.0);
                        blistener.onProgress(done, total, done / sec);
                    }
                }
            }
        } catch (java.io.InterruptedIOException ie) {
            tmp.delete();
            throw new CancelledException();
        } catch (Exception e) {
            tmp.delete();
            if (cancel != null && cancel.isCancelled()) throw new CancelledException();
            throw e;
        }
        if (dest.exists()) dest.delete();
        if (!tmp.renameTo(dest)) throw new IOException("无法保存 pcd 文件");
    }

    /** 服务器2: 下载服务端预生成好的 .pcdi (约 4.8MB, 客户端直接用, 不做体素化);
     *  支持字节进度 + 实时速度回调 (每 ~200ms 一次) */
    public static void downloadPcdi2(String host, int port, String name, File dest,
                                     ProgressListener listener, BytesListener blistener) throws Exception {
        downloadPcdi2(host, port, name, dest, listener, blistener, null);
    }

    public static void downloadPcdi2(String host, int port, String name, File dest,
                                     ProgressListener listener, BytesListener blistener,
                                     CancelSignal cancel) throws Exception {
        URL url = new URL("http://" + host + ":" + port + "/files/" + enc(name) + "/pcdi2");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(8000);
        conn.setReadTimeout(120000);
        int code = conn.getResponseCode();
        if (code != 200) throw new IOException("HTTP " + code);
        long total = conn.getContentLengthLong();
        File tmp = new File(dest.getParentFile(), dest.getName() + ".part");
        try (InputStream in = conn.getInputStream(); FileOutputStream out = new FileOutputStream(tmp)) {
            byte[] buf = new byte[256 * 1024];
            long done = 0;
            int n, lastPct = -1;
            long t0 = System.currentTimeMillis(), lastCb = 0;
            while ((n = in.read(buf)) > 0) {
                if (cancel != null && cancel.isCancelled()) throw new CancelledException();
                out.write(buf, 0, n);
                done += n;
                int pct = total > 0 ? (int) (done * 100 / total) : 0;
                if (pct != lastPct) { lastPct = pct; if (listener != null) listener.onPercent(pct); }
                if (blistener != null) {
                    long now = System.currentTimeMillis();
                    if (now - lastCb >= 200 || (total > 0 && done >= total)) {
                        lastCb = now;
                        double sec = Math.max(0.001, (now - t0) / 1000.0);
                        blistener.onProgress(done, total, done / sec);
                    }
                }
            }
        } catch (java.io.InterruptedIOException ie) {
            tmp.delete();
            throw new CancelledException();
        } catch (Exception e) {
            tmp.delete();
            if (cancel != null && cancel.isCancelled()) throw new CancelledException();
            throw e;
        }
        if (dest.exists()) dest.delete();
        if (!tmp.renameTo(dest)) throw new IOException("无法保存 pcdi 文件");
    }

    /** 下载 .pcdi 到 dest；onPercent 在后台线程回调 0..100 */
    public static void downloadIndex(String host, int port, String name, File dest,
                                     ProgressListener listener) throws Exception {
        URL url = new URL("http://" + host + ":" + port + "/files/" + enc(name) + "/pcdi");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(8000);
        conn.setReadTimeout(120000);
        int code = conn.getResponseCode();
        if (code != 200) throw new IOException("HTTP " + code);
        long total = conn.getContentLengthLong();
        File tmp = new File(dest.getParentFile(), dest.getName() + ".part");
        try (InputStream in = conn.getInputStream(); FileOutputStream out = new FileOutputStream(tmp)) {
            byte[] buf = new byte[256 * 1024];
            long done = 0;
            int n;
            int lastPct = -1;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
                done += n;
                int pct = total > 0 ? (int) (done * 100 / total) : 0;
                if (pct != lastPct) { lastPct = pct; if (listener != null) listener.onPercent(pct); }
            }
        }
        if (dest.exists()) dest.delete();
        if (!tmp.renameTo(dest)) throw new IOException("无法保存索引文件");
    }

    /** 取消信号: 外部置 cancelled + 中断下载线程 (Thread.interrupt) 时, read 立刻抛 InterruptedIOException */
    public static class CancelSignal {
        private volatile boolean cancelled;
        private volatile Thread thread;
        public void attach(Thread t) { thread = t; }
        public boolean isCancelled() { return cancelled; }
        public void cancel() {
            cancelled = true;
            Thread t = thread;
            if (t != null) t.interrupt();
        }
    }

    /** 下载/建索引被用户取消 */
    public static class CancelledException extends Exception {
        public CancelledException() { super("已取消"); }
    }

    public interface ProgressListener { void onPercent(int percent); }
    /** 下载字节回调: 已下载 done / 总量 total(可能<=0 表示未知) / 实时速度 bytesPerSec */
    public interface BytesListener { void onProgress(long done, long total, double bytesPerSec); }

    private static String getString(String url) throws Exception {
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(8000);
        int code = conn.getResponseCode();
        if (code != 200) throw new IOException("HTTP " + code);
        StringBuilder sb = new StringBuilder();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) sb.append(line);
        }
        return sb.toString();
    }
}
