package L2;

import android.os.SystemClock;
import android.util.Log;
import com.example.mindcloudgo.UsbBridge;
import com.mindcloudgo.go.MainActivity;
import com.mindcloudgo.go.McgNative;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.capture.SessionCaptureStrategy;
import io.sentry.protocol.SentryThread;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;
import p042k.W0;

/* JADX INFO: renamed from: L2.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0074z implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1185k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f1186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1187m;
    public final /* synthetic */ Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f1188o;

    public /* synthetic */ RunnableC0074z(SessionCaptureStrategy sessionCaptureStrategy, Function2 function2, long j4, ScreenshotRecorderConfig screenshotRecorderConfig) {
        this.f1187m = sessionCaptureStrategy;
        this.n = function2;
        this.f1186l = j4;
        this.f1188o = screenshotRecorderConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String message;
        switch (this.f1185k) {
            case 0:
                W0 w4 = (W0) this.f1187m;
                long j4 = this.f1186l;
                MainActivity mainActivity = (MainActivity) this.n;
                M2.f fVar = (M2.f) this.f1188o;
                MainActivity.Companion companion = MainActivity.f4623n0;
                mainActivity.runOnUiThread(new I(fVar, w4.n(j4), 2));
                return;
            case 1:
                String str = (String) this.f1187m;
                String str2 = (String) this.n;
                String str3 = (String) this.f1188o;
                long j5 = this.f1186l;
                i0 i0Var = i0.f1096a;
                ReentrantReadWriteLock.ReadLock lock = i0.d.readLock();
                lock.lock();
                try {
                    try {
                        if (!i0.g) {
                            throw new IllegalStateException("引擎未就绪");
                        }
                        if (i0.f1102i) {
                            throw new IllegalStateException("已取消");
                        }
                        if (McgNative.nativeIsDeviceConnected() == 1 || McgNative.nativeIsDeviceConnecting() == 1) {
                            Log.w("OdinCapture", "Residual device session before start, resetting");
                            try {
                                McgNative.nativeDisconnectDevice();
                            } catch (Exception e5) {
                                Log.e("OdinCapture", "Residual session cleanup failed", e5);
                            }
                            long jElapsedRealtime = SystemClock.elapsedRealtime() + 3000;
                            while (SystemClock.elapsedRealtime() < jElapsedRealtime && (McgNative.nativeIsDeviceConnected() == 1 || McgNative.nativeIsDeviceConnecting() == 1)) {
                                Thread.sleep(100L);
                            }
                            break;
                        }
                        if (McgNative.nativeIsDeviceConnected() != 0 || McgNative.nativeIsDeviceConnecting() != 0) {
                            throw new IllegalStateException("引擎已连接其他设备");
                        }
                        File file = new File(str);
                        file.mkdirs();
                        if (!file.canWrite()) {
                            throw new IllegalStateException("项目目录不可写");
                        }
                        if (((Number) p100x3.r.m("availableBytes", k2.a.P(str))).longValue() < 2147483648L) {
                            throw new IllegalStateException("手机剩余空间不足 2 GiB，请清理后重试");
                        }
                        if (McgNative.nativeCloseProject() != 0) {
                            throw new IllegalStateException("旧工程收尾失败");
                        }
                        if (i0.f1102i || !str2.equals(UsbBridge.INSTANCE.snapshot().get("key"))) {
                            throw new IllegalStateException("设备已断开或已取消");
                        }
                        if (McgNative.nativeCreateProject(str, str3) != 0) {
                            throw new IllegalStateException("创建工程失败");
                        }
                        i0.f1114w = true;
                        String absolutePath = new File(str, str3).getAbsolutePath();
                        K3.i.d(absolutePath, "getAbsolutePath(...)");
                        i0.f1105l = absolutePath;
                        i0.f1108p = new JSONObject().put("projectName", str3).put("projectPath", "projects/" + str3).put("startTime", k2.a.Q()).put("endTime", k2.a.Q()).put("captureModel", "Odin1").put("captureModelSource", "temporary_override").put("saveState", "recording").put("saveError", "采集未正常结束");
                        File file2 = new File(i0.f1105l);
                        JSONObject jSONObject = i0.f1108p;
                        K3.i.b(jSONObject);
                        k2.a.W(file2, jSONObject);
                        i0.f1095D = 0;
                        if (McgNative.nativeOpenProject(i0.f1105l) != 0) {
                            throw new IllegalStateException("打开新工程失败");
                        }
                        while (i0.f1095D < 100) {
                            if (i0.f1095D < 0) {
                                throw new IllegalStateException("工程初始化失败");
                            }
                            if (i0.f1102i || SystemClock.elapsedRealtime() >= j5) {
                                throw new IllegalStateException("已取消或初始化超时");
                            }
                            Thread.sleep(50L);
                        }
                        if (i0.f1095D != 100) {
                            throw new IllegalStateException("工程初始化失败");
                        }
                        if (i0.f1102i || !str2.equals(UsbBridge.INSTANCE.snapshot().get("key"))) {
                            throw new IllegalStateException("设备已断开或已取消");
                        }
                        i0.f1113v = true;
                        if (McgNative.nativeConnectOdin() != 0) {
                            throw new IllegalStateException("设备初始化失败");
                        }
                        while (McgNative.nativeIsDeviceConnected() == 0) {
                            if (i0.f1102i || !str2.equals(UsbBridge.INSTANCE.snapshot().get("key"))) {
                                throw new IllegalStateException("连接已取消或 USB 已断开");
                            }
                            if (SystemClock.elapsedRealtime() >= j5) {
                                throw new IllegalStateException("初始化超时，请检查 USB-C 连接后重试");
                            }
                            Thread.sleep(100L);
                        }
                        if (i0.f1102i || !str2.equals(UsbBridge.INSTANCE.snapshot().get("key"))) {
                            throw new IllegalStateException("连接已取消或 USB 已断开");
                        }
                        if (SystemClock.elapsedRealtime() >= j5) {
                            throw new IllegalStateException("设备初始化超时");
                        }
                        if (i0.f1102i) {
                            throw new IllegalStateException("采集已取消");
                        }
                        String strNativeGetOdinRecordingStatus = McgNative.nativeGetOdinRecordingStatus();
                        if (strNativeGetOdinRecordingStatus == null) {
                            strNativeGetOdinRecordingStatus = "{}";
                        }
                        i0.f1109q = new JSONObject(strNativeGetOdinRecordingStatus).optInt(SentryThread.JsonKeys.STATE) == 1;
                        i0.x = SystemClock.elapsedRealtime();
                        i0.f1111s = true;
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() + 15000;
                        while (!i0.f1102i && str2.equals(UsbBridge.INSTANCE.snapshot().get("key"))) {
                            if (McgNative.nativeIsDeviceConnected() != 1) {
                                throw new IllegalStateException("设备连接已断开，请重新连接 USB-C 线");
                            }
                            if (SystemClock.elapsedRealtime() >= jElapsedRealtime2) {
                                throw new IllegalStateException("初始化超时，请检查 USB-C 连接后重试");
                            }
                            long[] jArrNativeGetPointCloudCounts = McgNative.nativeGetPointCloudCounts();
                            if ((jArrNativeGetPointCloudCounts.length > 0 ? jArrNativeGetPointCloudCounts[0] : 0L) + (1 < jArrNativeGetPointCloudCounts.length ? jArrNativeGetPointCloudCounts[1] : 0L) > 0) {
                                i0Var.d(jElapsedRealtime2);
                                i0.f1097b.schedule(new b0(1, str2), 1L, TimeUnit.SECONDS);
                                lock.unlock();
                                return;
                            }
                            Thread.sleep(100L);
                        }
                        throw new IllegalStateException("连接已取消或 USB 已断开");
                    } catch (Exception e6) {
                        i0.f1110r = true;
                        Log.e("OdinCapture", "Capture failed", e6);
                        if (i0.f1115z) {
                            message = "设备初始化超时，请检查 USB-C 连接后重试";
                        } else {
                            message = e6.getMessage();
                            if (message == null) {
                                message = "采集失败";
                            }
                        }
                        i0.b(message, "");
                    }
                } catch (Throwable th) {
                    lock.unlock();
                    throw th;
                }
                break;
            default:
                SessionCaptureStrategy.onScreenshotRecorded$lambda$3((SessionCaptureStrategy) this.f1187m, (Function2) this.n, this.f1186l, (ScreenshotRecorderConfig) this.f1188o);
                return;
        }
    }

    public /* synthetic */ RunnableC0074z(String str, String str2, String str3, long j4) {
        this.f1187m = str;
        this.n = str2;
        this.f1188o = str3;
        this.f1186l = j4;
    }

    public /* synthetic */ RunnableC0074z(W0 w4, long j4, MainActivity mainActivity, M2.f fVar) {
        this.f1187m = w4;
        this.f1186l = j4;
        this.n = mainActivity;
        this.f1188o = fVar;
    }
}
