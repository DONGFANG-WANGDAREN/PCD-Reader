package com.pcdreader.viewer2;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileInputStream;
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

    // ---------- PCD#2 八叉树接口 ----------
    public static class OctNode {
        public float[] bbox; // 6
        public int depth, offset, count, lodCount;
        public int[] children;
    }
    public static class OctInfo {
        public int levelCount;
        public float[] bounds;
        public List<OctNode> nodes = new ArrayList<>();
    }
    public static class OctQuery {
        public int lod, used, visible, totalNodes;
        public float sse = 2.0f;
        public List<int[]> nodes = new ArrayList<>(); // [idx, lod, count]
        public List<Integer> wants = new ArrayList<>(); // 与 nodes 对齐: 每节点理想点数
    }
    public static class OctPointBuf {
        public int[] nodeIds;
        public int[] nodeLods;   // 每节点 lod (nodes_batch 用; 单 lod 请求时为 0)
        public float[] xyz;      // 3*n (m)
        public int[] rgb;        // 3*n
        public int[] nodeStart;  // 每节点在 xyz 中的起点(点)
        public int[] nodeCount;  // 每节点点数
        public int total;
    }

    /** 手机本地切割: 只下载 index.bin (~56KB)。nodes.bin 另行下载到本地只读。 */
    public static byte[] octIndex(String host, int port, String name) throws Exception {
        URL url = new URL("http://" + host + ":" + port + "/octree/" + enc(name) + "/index");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(8000); conn.setReadTimeout(120000);
        int code = conn.getResponseCode();
        if (code != 200) throw new IOException("HTTP " + code);
        try (InputStream in = conn.getInputStream(); java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream()) {
            byte[] b = new byte[65536]; int n; while ((n = in.read(b)) > 0) bo.write(b, 0, n);
            return bo.toByteArray();
        }
    }

    /** 下载原始 .pcd (全量接收; 每次都真实下载, 不复用旧文件) */
    public static void downloadPcd(String host, int port, String name, File dest,
                                   ProgressListener listener) throws Exception {
        downloadPcd(host, port, name, dest, listener, null);
    }

    /** 下载原始 .pcd, 带字节/速度回调 (每 ~200ms 回调一次) */
    public static void downloadPcd(String host, int port, String name, File dest,
                                   ProgressListener listener, BytesListener blistener) throws Exception {
        downloadPcd(host, port, name, dest, listener, blistener, null);
    }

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
        // 每次真实全量下载 (不复用旧文件)
        if (dest.exists()) dest.delete();
        try (InputStream in = conn.getInputStream(); FileOutputStream out = new FileOutputStream(dest)) {
            byte[] buf = new byte[256 * 1024];
            long done = 0, lastPct = -1;
            long t0 = System.currentTimeMillis(), lastCb = 0;
            int n;
            while ((n = in.read(buf)) > 0) {
                if (cancel != null && cancel.isCancelled()) throw new CancelledException();
                out.write(buf, 0, n);
                done += n;
                if (total > 0) {
                    long pct = done * 100 / total;
                    if (pct != lastPct) { lastPct = pct; if (listener != null) listener.onPercent((int) pct); }
                }
                if (blistener != null) {
                    long now = System.currentTimeMillis();
                    if (now - lastCb >= 200 || done == total) {
                        lastCb = now;
                        double sec = Math.max(0.001, (now - t0) / 1000.0);
                        blistener.onProgress(done, total, done / sec);
                    }
                }
            }
        } catch (java.io.InterruptedIOException ie) {
            if (dest.exists()) dest.delete();
            throw new CancelledException();
        } catch (Exception e) {
            if (cancel != null && cancel.isCancelled()) { if (dest.exists()) dest.delete(); throw new CancelledException(); }
            throw e;
        }
        if (total > 0 && dest.length() != total) { dest.delete(); throw new IOException("pcd 不完整"); }
    }

    /** 下载 nodes.bin 到 dest (本地切割模式: 只下一次, 后续所有查询/读点都在手机本地)。
     * onPercent 回调 0..100 (后台线程), 已下载且长度一致直接复用。 */
    public static void downloadNodes(String host, int port, String name, File dest,
                                     ProgressListener listener) throws Exception {
        URL url = new URL("http://" + host + ":" + port + "/octree/" + enc(name) + "/nodes_bin");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(8000);
        conn.setReadTimeout(300000);
        int code = conn.getResponseCode();
        if (code != 200) throw new IOException("HTTP " + code);
        long total = conn.getContentLengthLong();
        if (total > 0 && dest.exists() && dest.length() == total) {
            if (listener != null) listener.onPercent(100);
            return;
        }
        if (dest.exists()) dest.delete();
        try (InputStream in = conn.getInputStream(); FileOutputStream out = new FileOutputStream(dest)) {
            byte[] buf = new byte[256 * 1024];
            long done = 0, lastPct = -1;
            int n;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
                done += n;
                if (total > 0) {
                    long pct = done * 100 / total;
                    if (pct != lastPct) { lastPct = pct; if (listener != null) listener.onPercent((int) pct); }
                }
            }
        }
        if (total > 0 && dest.length() != total) throw new IOException("nodes.bin 不完整");
    }

    /** 服务器2: 下载服务端预打包好的八叉树 (header + nodes.bin 合一, 约 500MB), 客户端直接用; 带字节/速度回调 */
    public static void downloadOctPack(String host, int port, String name, File dest,
                                       BytesListener blistener) throws Exception {
        downloadOctPack(host, port, name, dest, blistener, null);
    }

    public static void downloadOctPack(String host, int port, String name, File dest,
                                       BytesListener blistener, CancelSignal cancel) throws Exception {
        URL url = new URL("http://" + host + ":" + port + "/octree/" + enc(name) + "/pack");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(8000);
        conn.setReadTimeout(600000);
        int code = conn.getResponseCode();
        if (code != 200) throw new IOException("HTTP " + code + "（服务器2需要该文件已有预生成八叉树缓存）");
        long total = conn.getContentLengthLong();
        File tmp = new File(dest.getParentFile(), dest.getName() + ".part");
        try (InputStream in = conn.getInputStream(); FileOutputStream out = new FileOutputStream(tmp)) {
            byte[] buf = new byte[256 * 1024];
            long done = 0;
            long t0 = System.currentTimeMillis(), lastCb = 0;
            int n;
            while ((n = in.read(buf)) > 0) {
                if (cancel != null && cancel.isCancelled()) throw new CancelledException();
                out.write(buf, 0, n);
                done += n;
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
        if (total > 0 && tmp.length() != total) { tmp.delete(); throw new IOException("八叉树包不完整"); }
        if (dest.exists()) dest.delete();
        if (!tmp.renameTo(dest)) throw new IOException("无法保存八叉树包");
    }

    public static OctInfo octInfo(String host, int port, String name) throws Exception {
        String body = getString("http://" + host + ":" + port + "/octree/" + enc(name) + "/info");
        JSONObject o = new JSONObject(body);
        if (o.has("error")) throw new IOException(o.getString("error"));
        OctInfo info = new OctInfo();
        info.levelCount = o.optInt("levelCount");
        JSONArray b = o.getJSONArray("bounds");
        info.bounds = new float[6];
        for (int i = 0; i < 6; i++) info.bounds[i] = (float) b.getDouble(i);
        JSONArray arr = o.getJSONArray("nodes");
        for (int i = 0; i < arr.length(); i++) {
            JSONObject n = arr.getJSONObject(i);
            OctNode nd = new OctNode();
            JSONArray bb = n.getJSONArray("bbox");
            nd.bbox = new float[6];
            for (int k = 0; k < 6; k++) nd.bbox[k] = (float) bb.getDouble(k);
            nd.depth = n.optInt("depth"); nd.offset = n.optInt("offset");
            nd.count = n.optInt("count"); nd.lodCount = n.optInt("lodCount");
            JSONArray ch = n.optJSONArray("children");
            if (ch != null) { nd.children = new int[ch.length()]; for (int k = 0; k < ch.length(); k++) nd.children[k] = ch.getInt(k); }
            info.nodes.add(nd);
        }
        return info;
    }

    public static OctQuery octQuery(String host, int port, String name, JSONObject cam) throws Exception {
        URL url = new URL("http://" + host + ":" + port + "/octree/" + enc(name) + "/query");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(8000); conn.setReadTimeout(120000);
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json");
        try (java.io.OutputStream os = conn.getOutputStream()) { os.write(cam.toString().getBytes("UTF-8")); }
        int code = conn.getResponseCode();
        if (code != 200) throw new IOException("HTTP " + code);
        StringBuilder sb = new StringBuilder();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            String line; while ((line = r.readLine()) != null) sb.append(line);
        }
        JSONObject o = new JSONObject(sb.toString());
        OctQuery q = new OctQuery();
        q.lod = o.optInt("lod"); q.used = o.optInt("used"); q.visible = o.optInt("visible"); q.totalNodes = o.optInt("totalNodes");
        q.sse = (float) o.optDouble("sse", 2.0);
        JSONArray arr = o.getJSONArray("nodes");
        for (int i = 0; i < arr.length(); i++) {
            JSONObject n = arr.getJSONObject(i);
            q.nodes.add(new int[]{n.getInt("i"), n.getInt("lod"), n.getInt("count")});
            q.wants.add(n.optInt("want", 0));
        }
        return q;
    }

    /** 批量取节点点数据; ids 为空返回空。服务端按 (ids, lod) 统一层读取。 */
    public static OctPointBuf octNodes(String host, int port, String name, int[] ids, int lod) throws Exception {
        return octNodes(host, port, name, ids, lod, null);
    }

    /** wants 与 ids 对齐，每节点理想点数 (0=不限制)；缺省为 null */
    public static OctPointBuf octNodes(String host, int port, String name, int[] ids, int lod, int[] wants) throws Exception {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ids.length; i++) { if (i > 0) sb.append(','); sb.append(ids[i]); }
        String u = "http://" + host + ":" + port + "/octree/" + enc(name) + "/nodes?ids=" + sb + "&lod=" + lod;
        if (wants != null && wants.length == ids.length) {
            StringBuilder w = new StringBuilder();
            for (int i = 0; i < wants.length; i++) { if (i > 0) w.append(','); w.append(wants[i]); }
            u += "&wants=" + w;
        }
        HttpURLConnection conn = (HttpURLConnection) new URL(u).openConnection();
        conn.setConnectTimeout(8000); conn.setReadTimeout(180000);
        if (conn.getResponseCode() != 200) throw new IOException("HTTP " + conn.getResponseCode());
        byte[] raw;
        try (InputStream in = conn.getInputStream(); java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream()) {
            byte[] b = new byte[65536]; int n; while ((n = in.read(b)) > 0) bo.write(b, 0, n); raw = bo.toByteArray();
        }
        java.nio.ByteBuffer bb = java.nio.ByteBuffer.wrap(raw).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        int cnt = bb.getInt();
        OctPointBuf out = new OctPointBuf();
        out.nodeIds = new int[cnt]; out.nodeLods = new int[cnt]; out.nodeStart = new int[cnt]; out.nodeCount = new int[cnt];
        int total = 0;
        for (int i = 0; i < cnt; i++) {
            out.nodeIds[i] = bb.getInt(); out.nodeCount[i] = bb.getInt(); out.nodeStart[i] = total; total += out.nodeCount[i];
        }
        out.total = total;
        out.xyz = new float[total * 3]; out.rgb = new int[total * 3];
        for (int i = 0; i < total; i++) {
            out.xyz[i * 3] = bb.getFloat(); out.xyz[i * 3 + 1] = bb.getFloat(); out.xyz[i * 3 + 2] = bb.getFloat();
            out.rgb[i * 3] = bb.get() & 0xFF; out.rgb[i * 3 + 1] = bb.get() & 0xFF; out.rgb[i * 3 + 2] = bb.get() & 0xFF; bb.get();
        }
        return out;
    }

    /** 批量取任意 (id, lod, want) 节点 (POST nodes_batch), 一次往返。
     *  (保留: 仅兼容服务端; 手机本地切割模式下改走 LocalOctree 本地读点) */
    public static OctPointBuf octNodesBatch(String host, int port, String name, List<int[]> nodes) throws Exception {
        StringBuilder js = new StringBuilder();
        js.append("{\"nodes\":[");
        for (int i = 0; i < nodes.size(); i++) {
            int[] n = nodes.get(i);
            if (i > 0) js.append(',');
            js.append("{\"i\":").append(n[0]).append(",\"lod\":").append(n[1]).append(",\"want\":").append(n[2]).append('}');
        }
        js.append("]}");
        HttpURLConnection conn = (HttpURLConnection) new URL("http://" + host + ":" + port + "/octree/" + enc(name) + "/nodes_batch").openConnection();
        conn.setConnectTimeout(8000); conn.setReadTimeout(180000);
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json");
        try (java.io.OutputStream os = conn.getOutputStream()) { os.write(js.toString().getBytes(StandardCharsets.UTF_8)); }
        if (conn.getResponseCode() != 200) throw new IOException("HTTP " + conn.getResponseCode());
        byte[] raw;
        try (InputStream in = conn.getInputStream(); java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream()) {
            byte[] b = new byte[65536]; int n; while ((n = in.read(b)) > 0) bo.write(b, 0, n); raw = bo.toByteArray();
        }
        java.nio.ByteBuffer bb = java.nio.ByteBuffer.wrap(raw).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        int cnt = bb.getInt();
        OctPointBuf out = new OctPointBuf();
        out.nodeIds = new int[cnt]; out.nodeLods = new int[cnt]; out.nodeStart = new int[cnt]; out.nodeCount = new int[cnt];
        int total = 0;
        for (int i = 0; i < cnt; i++) {
            out.nodeIds[i] = bb.getInt(); out.nodeLods[i] = bb.getInt(); out.nodeCount[i] = bb.getInt();
            out.nodeStart[i] = total; total += out.nodeCount[i];
        }
        out.total = total;
        out.xyz = new float[total * 3]; out.rgb = new int[total * 3];
        for (int i = 0; i < total; i++) {
            out.xyz[i * 3] = bb.getFloat(); out.xyz[i * 3 + 1] = bb.getFloat(); out.xyz[i * 3 + 2] = bb.getFloat();
            out.rgb[i * 3] = bb.get() & 0xFF; out.rgb[i * 3 + 1] = bb.get() & 0xFF; out.rgb[i * 3 + 2] = bb.get() & 0xFF; bb.get();
        }
        return out;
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

    /** 读取本地文件全部字节 */
    static class ByteArrayUtil {
        static byte[] readAll(String path) throws Exception {
            try (InputStream in = new FileInputStream(path); java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream()) {
                byte[] b = new byte[65536]; int n;
                while ((n = in.read(b)) > 0) bo.write(b, 0, n);
                return bo.toByteArray();
            }
        }
    }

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
