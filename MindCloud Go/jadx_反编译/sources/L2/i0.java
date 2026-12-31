package L2;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.example.mindcloudgo.UsbBridge;
import com.mindcloudgo.go.MainActivity;
import com.mindcloudgo.go.McgNative;
import com.mindcloudgo.go.OdinCaptureService;
import io.sentry.TransactionOptions;
import io.sentry.protocol.SentryThread;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static volatile long f1093B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static volatile MainActivity f1094C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static volatile int f1095D;
    public static volatile boolean g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f1102i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile int f1104k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static JSONObject f1108p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f1109q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile boolean f1110r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile boolean f1111s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f1112t;
    public static boolean u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static volatile boolean f1113v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f1114w;
    public static long x;
    public static long y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static volatile boolean f1115z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f1096a = new i0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ScheduledExecutorService f1097b = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ExecutorService f1098c = Executors.newSingleThreadExecutor();
    public static final ReentrantReadWriteLock d = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f1099e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Handler f1100f = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile String f1101h = "idle";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile String f1103j = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile String f1105l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile String f1106m = "";
    public static volatile String n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile String f1107o = "";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static volatile String f1092A = "";

    public static void a() {
        ReentrantReadWriteLock reentrantReadWriteLock = d;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i4 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i5 = 0; i5 < readHoldCount; i5++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (!c() && f1094C == null && g) {
                McgNative.nativeDestroy();
                g = false;
                while (i4 < readHoldCount) {
                    lock.lock();
                    i4++;
                }
                return;
            }
            while (i4 < readHoldCount) {
                lock.lock();
                i4++;
            }
        } finally {
            while (i4 < readHoldCount) {
                lock.lock();
                i4++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:122:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:124:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:132:0x0207  */
    /* JADX WARN: Code duplicated, block: B:135:0x020e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0220  */
    /* JADX WARN: Code duplicated, block: B:141:0x022a  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void b(String str, String str2) throws Throwable {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String str3;
        String str4;
        String str5;
        JSONObject jSONObject4;
        String str6;
        String str7;
        Handler handler;
        D d5;
        JSONObject jSONObject5;
        boolean z4;
        String str8;
        String str9;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        if (c()) {
            f1101h = "stopping";
            f1103j = "正在保存，请勿拔线";
            Object obj = OdinCaptureService.f4682o;
            L1.g.p(f1103j);
            String str10 = f1092A;
            String str11 = str10.length() == 0 ? str : str10;
            int i4 = 2;
            try {
                try {
                    if (f1113v || McgNative.nativeIsDeviceConnected() == 1 || McgNative.nativeIsDeviceConnecting() == 1) {
                        McgNative.nativeDisconnectDevice();
                    }
                    String strNativeGetOdinRecordingStatus = McgNative.nativeGetOdinRecordingStatus();
                    if (strNativeGetOdinRecordingStatus == null) {
                        strNativeGetOdinRecordingStatus = "{}";
                    }
                    JSONObject jSONObject8 = new JSONObject(strNativeGetOdinRecordingStatus);
                    String str12 = str11;
                    if (f1104k != 0) {
                        str12 = f1092A;
                    }
                    String str13 = str12;
                    if (jSONObject8.optInt(SentryThread.JsonKeys.STATE) == 2) {
                        str13 = str12;
                        if (f1104k == 0) {
                            String strOptString = jSONObject8.optString("error");
                            K3.i.d(strOptString, "optString(...)");
                            str13 = strOptString;
                        }
                    }
                    long[] jArrNativeGetPointCloudCounts = McgNative.nativeGetPointCloudCounts();
                    if (f1114w && McgNative.nativeCloseProject() != 0) {
                        throw new IllegalStateException("工程收尾失败");
                    }
                    if (f1108p != null) {
                        String str14 = str13;
                        if (!f1109q) {
                            int length = str13.length();
                            str14 = str13;
                            if (length == 0) {
                                str14 = "未确认原始数据录制";
                            }
                        }
                        File file = new File(f1105l);
                        try {
                            if (f1110r) {
                                jSONObject6 = null;
                            } else {
                                if (f1109q) {
                                    jSONObject7 = null;
                                } else {
                                    int length2 = jArrNativeGetPointCloudCounts.length;
                                    jSONObject6 = null;
                                    jSONObject7 = null;
                                    jSONObject7 = null;
                                    jSONObject7 = null;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < length2) {
                                            try {
                                                if (jArrNativeGetPointCloudCounts[i5] <= 0) {
                                                    i5++;
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                jSONObject2 = jSONObject7;
                                                jSONObject4 = jSONObject2;
                                                Log.e("OdinCapture", "Finalization failed", e);
                                                f1104k = 0;
                                                str6 = "保存失败：" + e.getMessage();
                                                f1108p = jSONObject4;
                                                f1113v = false;
                                                f1114w = false;
                                                if (str6.length() == 0) {
                                                    str7 = ((Object) (str2.length() != 0 ? str2 : "扫描结束")) + "，已保存";
                                                } else {
                                                    str7 = str6;
                                                }
                                                f1103j = str7;
                                                f1101h = str6.length() != 0 ? "incomplete" : "saved";
                                                Object obj2 = OdinCaptureService.f4682o;
                                                handler = OdinCaptureService.f4684q;
                                                d5 = new D(i4);
                                            } catch (Throwable th) {
                                                th = th;
                                                str5 = str14;
                                                jSONObject = jSONObject7;
                                                str3 = str5;
                                                jSONObject3 = jSONObject;
                                                f1108p = jSONObject3;
                                                f1113v = false;
                                                f1114w = false;
                                                if (str3.length() == 0) {
                                                    str4 = ((Object) (str2.length() != 0 ? str2 : "扫描结束")) + "，已保存";
                                                } else {
                                                    str4 = str3;
                                                }
                                                f1103j = str4;
                                                f1101h = str3.length() != 0 ? "incomplete" : "saved";
                                                Object obj3 = OdinCaptureService.f4682o;
                                                OdinCaptureService.f4684q.post(new D(i4));
                                                e();
                                                throw th;
                                            }
                                        }
                                    }
                                }
                                int length3 = str14.length();
                                str14 = str14;
                                if (length3 == 0) {
                                    String strJ = k2.a.j(file);
                                    if (strJ == null) {
                                        strJ = "";
                                    }
                                    str14 = strJ;
                                }
                                k2.a.Y(file);
                                JSONObject jSONObject9 = f1108p;
                                K3.i.b(jSONObject9);
                                z4 = false;
                                jSONObject9.put("endTime", k2.a.Q()).put("saveState", str14.length() == 0 ? "complete" : "incomplete").put("saveError", str14).put("tempCount", jArrNativeGetPointCloudCounts.length > 0 ? jArrNativeGetPointCloudCounts[0] : 0L).put("octreeCount", 1 < jArrNativeGetPointCloudCounts.length ? jArrNativeGetPointCloudCounts[1] : 0L).put("renderingCount", 2 < jArrNativeGetPointCloudCounts.length ? jArrNativeGetPointCloudCounts[2] : 0L);
                                JSONObject jSONObject10 = f1108p;
                                K3.i.b(jSONObject10);
                                k2.a.W(file, jSONObject10);
                                str8 = str14;
                                jSONObject5 = jSONObject7;
                            }
                            z4 = false;
                            int length4 = str14.length();
                            String str15 = str14;
                            if (length4 == 0) {
                                str15 = "已取消";
                            }
                            JSONObject jSONObject11 = f1108p;
                            K3.i.b(jSONObject11);
                            jSONObject11.put("saveState", "discarded").put("saveError", str15);
                            JSONObject jSONObject12 = f1108p;
                            K3.i.b(jSONObject12);
                            k2.a.W(file, jSONObject12);
                            str8 = str15;
                            jSONObject5 = jSONObject6;
                        } catch (Exception e6) {
                            e = e6;
                            jSONObject4 = str;
                            Log.e("OdinCapture", "Finalization failed", e);
                            f1104k = 0;
                            str6 = "保存失败：" + e.getMessage();
                            f1108p = jSONObject4;
                            f1113v = false;
                            f1114w = false;
                            if (str6.length() == 0) {
                                if (str2.length() != 0) {
                                }
                                str7 = ((Object) (str2.length() != 0 ? str2 : "扫描结束")) + "，已保存";
                            } else {
                                str7 = str6;
                            }
                            f1103j = str7;
                            f1101h = str6.length() != 0 ? "incomplete" : "saved";
                            Object obj4 = OdinCaptureService.f4682o;
                            handler = OdinCaptureService.f4684q;
                            d5 = new D(i4);
                        }
                    } else {
                        jSONObject5 = null;
                        z4 = false;
                        str8 = str13;
                    }
                    f1108p = jSONObject5;
                    f1113v = z4;
                    f1114w = z4;
                    if (str8.length() == 0) {
                        str9 = ((Object) (str2.length() != 0 ? str2 : "扫描结束")) + "，已保存";
                    } else {
                        str9 = str8;
                    }
                    f1103j = str9;
                    f1101h = str8.length() != 0 ? "incomplete" : "saved";
                    Object obj5 = OdinCaptureService.f4682o;
                    handler = OdinCaptureService.f4684q;
                    d5 = new D(i4);
                } catch (Throwable th2) {
                    th = th2;
                    str3 = str11;
                    jSONObject3 = str;
                    f1108p = jSONObject3;
                    f1113v = false;
                    f1114w = false;
                    if (str3.length() == 0) {
                        if (str2.length() != 0) {
                        }
                        str4 = ((Object) (str2.length() != 0 ? str2 : "扫描结束")) + "，已保存";
                    } else {
                        str4 = str3;
                    }
                    f1103j = str4;
                    f1101h = str3.length() != 0 ? "incomplete" : "saved";
                    Object obj6 = OdinCaptureService.f4682o;
                    OdinCaptureService.f4684q.post(new D(i4));
                    e();
                    throw th;
                }
            } catch (Exception e7) {
                e = e7;
                jSONObject2 = null;
            } catch (Throwable th3) {
                th = th3;
                jSONObject = null;
                str5 = str11;
            }
            handler.post(d5);
            e();
        }
    }

    public static boolean c() {
        return p100x3.f.q(new String[]{"starting", "recording", "stopping"}).contains(f1101h);
    }

    public static void e() {
        if (f1094C != null || c()) {
            return;
        }
        UsbBridge.INSTANCE.release();
        f1097b.execute(new D(1));
    }

    public static Map f() {
        Map<String, Object> mapSnapshot = UsbBridge.INSTANCE.snapshot();
        return p100x3.r.q(new p097w3.c(SentryThread.JsonKeys.STATE, f1101h), new p097w3.c("message", f1103j), new p097w3.c("errorCode", Integer.valueOf(f1104k)), new p097w3.c("projectPath", f1105l), new p097w3.c("projectName", f1106m), new p097w3.c("usb", mapSnapshot), new p097w3.c("startedAtMs", Long.valueOf(f1093B)), new p097w3.c("identity", K3.i.a(f1107o, mapSnapshot.get("key")) ? n : ""));
    }

    public static Map g(String str, String str2, String str3) {
        Map mapF;
        ReentrantReadWriteLock.ReadLock lock = d.readLock();
        lock.lock();
        try {
            synchronized (f1096a) {
                if (c()) {
                    throw new IllegalStateException("正在采集或收尾，请稍候");
                }
                if (str3.length() <= 0 || !str3.equals(UsbBridge.INSTANCE.snapshot().get("key"))) {
                    throw new IllegalStateException("设备已更换或断开");
                }
                if (!str3.equals(f1107o)) {
                    throw new IllegalStateException("请先确认当前设备身份");
                }
                Pattern patternCompile = Pattern.compile("[A-Za-z0-9_-]{1,100}");
                K3.i.d(patternCompile, "compile(...)");
                if (!patternCompile.matcher(str2).matches()) {
                    throw new IllegalStateException("工程名称不合法");
                }
                f1101h = "starting";
                f1103j = "正在初始化设备";
                f1102i = false;
                f1115z = false;
                f1092A = "";
                f1104k = 0;
                f1109q = false;
                f1110r = false;
                f1111s = false;
                u = false;
                f1112t = 0;
                f1106m = str2;
                f1093B = System.currentTimeMillis();
                f1105l = "";
                f1108p = null;
                f1113v = false;
                f1114w = false;
                long jElapsedRealtime = SystemClock.elapsedRealtime() + TransactionOptions.DEFAULT_DEADLINE_TIMEOUT_AUTO_TRANSACTION;
                long j4 = y + 1;
                y = j4;
                f1100f.postDelayed(new g0(j4, 1), TransactionOptions.DEFAULT_DEADLINE_TIMEOUT_AUTO_TRANSACTION);
                f1097b.execute(new RunnableC0074z(str, str3, str2, jElapsedRealtime));
                mapF = f();
            }
            lock.unlock();
            return mapF;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public final synchronized void d(long j4) {
        if (!K3.i.a(f1101h, "starting") || f1102i || SystemClock.elapsedRealtime() >= j4) {
            throw new IllegalStateException("初始化已取消或超时");
        }
        f1101h = "recording";
        f1103j = "正在采集，支持后台和锁屏录制";
    }

    public final synchronized void h(String str) {
        try {
            K3.i.e(str, "failure");
            if (c()) {
                if (K3.i.a(f1101h, "starting")) {
                    f1110r = true;
                }
                if (str.length() > 0) {
                    f1092A = str;
                }
                f1102i = true;
                f1101h = "stopping";
                f1103j = "正在保存，请勿拔线";
                Object obj = OdinCaptureService.f4682o;
                L1.g.p(f1103j);
                f1097b.execute(new g0(y, 0));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
