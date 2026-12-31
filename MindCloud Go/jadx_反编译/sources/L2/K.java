package L2;

import android.util.Log;
import com.example.mindcloudgo.UsbBridge;
import com.mindcloudgo.go.MainActivity;
import com.mindcloudgo.go.McgNative;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.SentryThread;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ M2.f f988l;

    public /* synthetic */ K(M2.f fVar, int i4) {
        this.f987k = i4;
        this.f988l = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f987k) {
            case 0:
                M2.f fVar = this.f988l;
                MainActivity.Companion companion = MainActivity.f4623n0;
                fVar.c(Boolean.FALSE);
                return;
            case 1:
                M2.f fVar2 = this.f988l;
                MainActivity.Companion companion2 = MainActivity.f4623n0;
                fVar2.c(0);
                return;
            case 2:
                M2.f fVar3 = this.f988l;
                MainActivity.Companion companion3 = MainActivity.f4623n0;
                fVar3.c(p100x3.r.q(new p097w3.c("success", Boolean.FALSE), new p097w3.c("statusCode", -1), new p097w3.c(SentryLogEvent.JsonKeys.BODY, null), new p097w3.c("error", "无法获取蜂窝网络")));
                return;
            case 3:
                M2.f fVar4 = this.f988l;
                MainActivity.Companion companion4 = MainActivity.f4623n0;
                fVar4.c(p100x3.r.q(new p097w3.c("success", Boolean.FALSE), new p097w3.c("statusCode", -1), new p097w3.c("error", "无法获取蜂窝网络")));
                return;
            case 4:
                M2.f fVar5 = this.f988l;
                MainActivity.Companion companion5 = MainActivity.f4623n0;
                fVar5.c(p100x3.r.q(new p097w3.c("success", Boolean.FALSE), new p097w3.c("statusCode", -1), new p097w3.c(SentryLogEvent.JsonKeys.BODY, null), new p097w3.c("error", "无法获取蜂窝网络")));
                return;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                M2.f fVar6 = this.f988l;
                MainActivity.Companion companion6 = MainActivity.f4623n0;
                fVar6.c(p100x3.r.q(new p097w3.c("success", Boolean.FALSE), new p097w3.c("statusCode", -1), new p097w3.c(SentryLogEvent.JsonKeys.BODY, null), new p097w3.c("error", "无法获取蜂窝网络")));
                return;
            default:
                final M2.f fVar7 = this.f988l;
                try {
                    try {
                        UsbBridge usbBridge = UsbBridge.INSTANCE;
                        Object obj = usbBridge.snapshot().get("key");
                        ReentrantReadWriteLock.ReadLock lock = i0.d.readLock();
                        lock.lock();
                        try {
                            if (!i0.g) {
                                throw new IllegalStateException("引擎未就绪");
                            }
                            i0 i0Var = i0.f1096a;
                            if (i0.c()) {
                                throw new IllegalStateException("采集中不查询固件");
                            }
                            final String strNativeGetOdinDeviceInfo = McgNative.nativeGetOdinDeviceInfo();
                            if (strNativeGetOdinDeviceInfo == null) {
                                throw new IllegalStateException("身份查询失败");
                            }
                            lock.unlock();
                            final boolean zA = K3.i.a(obj, usbBridge.snapshot().get("key"));
                            if (zA && K3.i.a(new JSONObject(strNativeGetOdinDeviceInfo).optString(SentryThread.JsonKeys.STATE), "ready")) {
                                i0.n = strNativeGetOdinDeviceInfo;
                                String str = obj instanceof String ? (String) obj : null;
                                if (str == null) {
                                    str = "";
                                }
                                i0.f1107o = str;
                            }
                            i0.f1100f.post(new Runnable() { // from class: L2.h0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fVar7.c(zA ? strNativeGetOdinDeviceInfo : "{\"state\":\"not_ready\"}");
                                }
                            });
                            i0.f1099e.set(false);
                            return;
                        } catch (Throwable th) {
                            lock.unlock();
                            throw th;
                        }
                    } catch (Exception e5) {
                        Log.e("OdinCapture", "Identity query failed", e5);
                        i0.f1100f.post(new N(fVar7, e5, 1));
                    }
                } catch (Throwable th2) {
                    i0.f1099e.set(false);
                    throw th2;
                }
                break;
        }
    }
}
