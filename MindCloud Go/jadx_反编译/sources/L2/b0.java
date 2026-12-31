package L2;

import X.AbstractC0126a;
import X.C0128c;
import X.RunnableC0127b;
import android.content.Context;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.os.HandlerThread;
import android.os.StatFs;
import android.os.SystemClock;
import android.os.Trace;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.example.mindcloudgo.UsbBridge;
import com.mindcloudgo.go.McgNative;
import com.mindcloudgo.go.OdinCaptureService;
import io.flutter.embedding.engine.FlutterJNI;
import io.sentry.SentryLockReason;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.android.core.internal.modules.AssetsModulesLoader;
import io.sentry.android.ndk.NdkScopeObserver;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.RootViewsSpy;
import io.sentry.android.replay.screenshot.PixelCopyStrategy;
import io.sentry.logger.LoggerBatchProcessor;
import io.sentry.metrics.MetricsBatchProcessor;
import io.sentry.protocol.SentryThread;
import io.sentry.vendor.Base64;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;
import p006b0.C0175j;
import p088u3.C0343b;
import p088u3.C0344c;
import p088u3.C0346e;
import p088u3.C0349h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1045k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1046l;

    public /* synthetic */ b0(int i4, Object obj) {
        this.f1045k = i4;
        this.f1046l = obj;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005b A[Catch: all -> 0x0021, TryCatch #0 {, blocks: (B:6:0x0017, B:8:0x001b, B:15:0x0026, B:19:0x002c, B:25:0x0038, B:27:0x003c, B:29:0x0042, B:31:0x004c, B:33:0x0056, B:35:0x0067, B:34:0x005b, B:36:0x0069, B:38:0x007d, B:40:0x0084), top: B:48:0x0017 }] */
    private final void a() {
        String strS;
        TelephonyManager telephonyManager;
        X.p pVar = (X.p) this.f1046l;
        v0.f fVar = (v0.f) pVar.f2784a.get();
        if (fVar != null) {
            int iB = pVar.f2786c.b();
            v0.g gVar = fVar.f8846a;
            synchronized (gVar) {
                int i4 = gVar.n;
                if (i4 == 0 || gVar.f8856e) {
                    if (i4 != iB || gVar.f8864o == null) {
                        gVar.n = iB;
                        if (iB != 1 && iB != 0 && iB != 8) {
                            if (gVar.f8864o == null) {
                                Context context = gVar.f8853a;
                                String str = X.G.f2730a;
                                if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                                    strS = k2.a.S(Locale.getDefault().getCountry());
                                } else {
                                    String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                    if (TextUtils.isEmpty(networkCountryIso)) {
                                        strS = k2.a.S(Locale.getDefault().getCountry());
                                    } else {
                                        strS = k2.a.S(networkCountryIso);
                                    }
                                }
                                gVar.f8864o = strS;
                            }
                            gVar.f8862l = gVar.a(iB);
                            gVar.d.getClass();
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            gVar.b(gVar.g > 0 ? (int) (jElapsedRealtime - gVar.f8858h) : 0, gVar.f8859i, gVar.f8862l);
                            gVar.f8858h = jElapsedRealtime;
                            gVar.f8859i = 0L;
                            gVar.f8861k = 0L;
                            gVar.f8860j = 0L;
                            v0.s sVar = gVar.f8857f;
                            sVar.f8891a.clear();
                            sVar.f8893c = -1;
                            sVar.d = 0;
                            sVar.f8894e = 0;
                        }
                    }
                }
            }
        }
    }

    private final void b() {
        p006b0.i0 i0Var = (p006b0.i0) this.f1046l;
        try {
            synchronized (i0Var) {
            }
            try {
                i0Var.f4239a.b(i0Var.f4241c, i0Var.d);
            } finally {
                i0Var.a(true);
            }
        } catch (C0175j e5) {
            AbstractC0126a.f("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e5);
            throw new RuntimeException(e5);
        }
    }

    private final void c() {
        p043k0.f fVar = (p043k0.f) this.f1046l;
        synchronized (fVar.f7145a) {
            try {
                if (fVar.f7155m) {
                    return;
                }
                long j4 = fVar.f7154l - 1;
                fVar.f7154l = j4;
                if (j4 > 0) {
                    return;
                }
                if (j4 >= 0) {
                    fVar.a();
                    return;
                }
                IllegalStateException illegalStateException = new IllegalStateException();
                synchronized (fVar.f7145a) {
                    fVar.n = illegalStateException;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        long jLongValue;
        boolean zIsEmpty;
        int i4 = 7;
        int i5 = 1;
        boolean z4 = false;
        Object[] objArr = 0;
        switch (this.f1045k) {
            case 0:
                ((CountDownLatch) this.f1046l).countDown();
                return;
            case 1:
                String str = (String) this.f1046l;
                i0 i0Var = i0.f1096a;
                ReentrantReadWriteLock.ReadLock lock = i0.d.readLock();
                lock.lock();
                try {
                    if (K3.i.a(i0.f1101h, "recording")) {
                        try {
                            if (!str.equals(UsbBridge.INSTANCE.snapshot().get("key")) || McgNative.nativeIsDeviceConnected() != 1) {
                                throw new IllegalStateException("设备连接已断开，请重新连接 USB-C 线");
                            }
                            String strNativeGetOdinRecordingStatus = McgNative.nativeGetOdinRecordingStatus();
                            if (strNativeGetOdinRecordingStatus == null) {
                                throw new IllegalStateException("录制状态不可用");
                            }
                            JSONObject jSONObject = new JSONObject(strNativeGetOdinRecordingStatus);
                            if (new File(i0.f1105l, "preview_error.txt").exists()) {
                                throw new IllegalStateException("预览数据写盘失败");
                            }
                            if (jSONObject.getInt(SentryThread.JsonKeys.STATE) == 1) {
                                i0.f1109q = true;
                            }
                            if (jSONObject.getInt(SentryThread.JsonKeys.STATE) == 2) {
                                String strOptString = jSONObject.optString("error", "原始数据录制失败");
                                K3.i.d(strOptString, "optString(...)");
                                throw new IllegalStateException(strOptString.toString());
                            }
                            if (jSONObject.getInt(SentryThread.JsonKeys.STATE) != 1 && (i0.f1109q || SystemClock.elapsedRealtime() - i0.x >= 5000)) {
                                throw new IllegalStateException("原始数据录制未启动或已意外停止");
                            }
                            try {
                                String str2 = i0.f1105l;
                                K3.i.e(str2, "path");
                                StatFs statFs = new StatFs(str2);
                                Object objM = p100x3.r.m("availableBytes", p100x3.r.q(new p097w3.c("availableBytes", Long.valueOf(statFs.getAvailableBytes())), new p097w3.c("totalBytes", Long.valueOf(statFs.getTotalBytes()))));
                                ((Number) objM).longValue();
                                i0.f1112t = 0;
                                jLongValue = ((Number) objM).longValue();
                            } catch (Exception e5) {
                                Log.e("OdinCapture", "Storage query failed", e5);
                                int i6 = i0.f1112t + 1;
                                i0.f1112t = i6;
                                if (i6 >= 3) {
                                    throw new IllegalStateException("无法读取手机剩余空间，已停止采集");
                                }
                                i0.f1103j = "无法读取剩余空间，正在重试";
                                jLongValue = Long.MAX_VALUE;
                            }
                            if (jLongValue < 1073741824) {
                                i0.b("", "因空间不足已结束扫描");
                            } else {
                                if (jLongValue < 1610612736 && !i0.u) {
                                    i0.u = true;
                                    i0.f1103j = "存储空间不足，即将自动结束扫描";
                                    Object obj = OdinCaptureService.f4682o;
                                    L1.g.p(i0.f1103j);
                                }
                                i0.f1097b.schedule(new b0(i5, str), 1L, TimeUnit.SECONDS);
                            }
                        } catch (Exception e6) {
                            Log.e("OdinCapture", "Capture monitoring failed", e6);
                            String message = e6.getMessage();
                            if (message == null) {
                                message = "采集失败";
                            }
                            i0.b(message, "");
                        }
                        break;
                    }
                    lock.unlock();
                    return;
                } catch (Throwable th) {
                    lock.unlock();
                    throw th;
                }
            case 2:
                N2.b bVar = (N2.b) this.f1046l;
                h3.g gVar = bVar.f1301l;
                ConnectivityManager connectivityManager = (ConnectivityManager) bVar.f1300k.f215l;
                gVar.c(C1.l.j(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
                return;
            case 3:
                O.q qVar = (O.q) this.f1046l;
                synchronized (qVar.n) {
                    try {
                        if (qVar.f1340r == null) {
                            return;
                        }
                        try {
                            B.l lVarC = qVar.c();
                            int i7 = lVarC.f102f;
                            if (i7 == 2) {
                                synchronized (qVar.n) {
                                }
                            }
                            if (i7 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i7 + ")");
                            }
                            try {
                                int i8 = A.f.f3a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                p008b2.g gVar2 = qVar.f1336m;
                                Context context = qVar.f1334k;
                                gVar2.getClass();
                                B.l[] lVarArr = {lVarC};
                                p093w.j jVar = p093w.c.f9025a;
                                Trace.beginSection(V.i.M("TypefaceCompat.createFromFontInfo"));
                                try {
                                    Typeface typefaceF = p093w.c.f9025a.f(context, lVarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer mappedByteBufferI = p093w.k.i(qVar.f1334k, lVarC.f98a);
                                    if (mappedByteBufferI == null || typefaceF == null) {
                                        throw new RuntimeException("Unable to open file.");
                                    }
                                    try {
                                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                        B2.b bVar2 = new B2.b(typefaceF, k2.a.A(mappedByteBufferI));
                                        Trace.endSection();
                                        Trace.endSection();
                                        synchronized (qVar.n) {
                                            try {
                                                d4.a aVar = qVar.f1340r;
                                                if (aVar != null) {
                                                    aVar.C(bVar2);
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                            break;
                                        }
                                        qVar.a();
                                        return;
                                    } catch (Throwable th3) {
                                        int i9 = A.f.f3a;
                                        Trace.endSection();
                                        throw th3;
                                    }
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            } catch (Throwable th5) {
                                int i10 = A.f.f3a;
                                Trace.endSection();
                                throw th5;
                            }
                            break;
                        } catch (Throwable th6) {
                            synchronized (qVar.n) {
                                try {
                                    d4.a aVar2 = qVar.f1340r;
                                    if (aVar2 != null) {
                                        aVar2.B(th6);
                                    }
                                    qVar.a();
                                    return;
                                } catch (Throwable th7) {
                                    throw th7;
                                }
                            }
                        }
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 4:
                V.b bVar3 = (V.b) this.f1046l;
                ((Context) bVar3.f2415l).unregisterReceiver((V.a) bVar3.f2416m);
                return;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                V.a aVar3 = (V.a) this.f1046l;
                if (aVar3.f2413c.f2414k) {
                    aVar3.f2411a.f4322k.K(3, false);
                    return;
                }
                return;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                a();
                return;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                Y2.h hVar = (Y2.h) this.f1046l;
                ExecutorService executorService = hVar.f3151a;
                ConcurrentLinkedQueue concurrentLinkedQueue = hVar.f3152b;
                AtomicBoolean atomicBoolean = hVar.f3153c;
                if (atomicBoolean.compareAndSet(false, true)) {
                    try {
                        Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                        if (runnable != null) {
                            runnable.run();
                        }
                        if (zIsEmpty) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        atomicBoolean.set(false);
                        if (!concurrentLinkedQueue.isEmpty()) {
                            executorService.execute(new b0(i4, hVar));
                        }
                    }
                    break;
                }
                return;
            case 8:
                ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) this.f1046l;
                androidx.lifecycle.s sVar = processLifecycleOwner.f3792p;
                ProcessLifecycleOwner processLifecycleOwner2 = ProcessLifecycleOwner.f3787s;
                if (processLifecycleOwner.f3789l == 0) {
                    processLifecycleOwner.f3790m = true;
                    sVar.e(androidx.lifecycle.j.ON_PAUSE);
                }
                if (processLifecycleOwner.f3788k == 0 && processLifecycleOwner.f3790m) {
                    sVar.e(androidx.lifecycle.j.ON_STOP);
                    processLifecycleOwner.n = true;
                    return;
                }
                return;
            case 9:
                p006b0.E e7 = (p006b0.E) this.f1046l;
                C0128c c0128c = e7.f3956D;
                Context context2 = e7.f3985f;
                String str3 = X.G.f2730a;
                int iGenerateAudioSessionId = V.i.j(context2).generateAudioSessionId();
                if (iGenerateAudioSessionId == -1) {
                    iGenerateAudioSessionId = 0;
                }
                Integer numValueOf = Integer.valueOf(iGenerateAudioSessionId);
                c0128c.f2756f = numValueOf;
                RunnableC0127b runnableC0127b = new RunnableC0127b(c0128c, numValueOf, objArr == true ? 1 : 0);
                X.D d = (X.D) c0128c.f2754c;
                if (d.f2726a.getLooper().getThread().isAlive()) {
                    d.c(runnableC0127b);
                    return;
                }
                return;
            case 10:
                p011c0.f fVar = ((p006b0.L) this.f1046l).f4032G;
                fVar.L(fVar.G(), 1034, new p011c0.c(6));
                return;
            case 11:
                b();
                return;
            case 12:
                ((FlutterJNI) ((p009b3.a) this.f1046l).f4356b.f4363f).prefetchDefaultFontManager();
                return;
            case 13:
                p011c0.f fVar2 = (p011c0.f) this.f1046l;
                fVar2.L(fVar2.G(), 1028, new p011c0.c(14));
                fVar2.f4426f.d();
                return;
            case 14:
                ((X.n) this.f1046l).e(-1, new p011c0.d(8));
                return;
            case SentryLockReason.ANY /* 15 */:
                p015d0.G g = (p015d0.G) this.f1046l;
                if (g.f4750a0 >= 300000) {
                    ((p015d0.I) g.n.f3376l).f4782c1 = true;
                    g.f4750a0 = 0L;
                    return;
                }
                return;
            case 16:
                ((p030g3.n) this.f1046l).y();
                return;
            case 17:
                ((io.flutter.plugin.platform.s) this.f1046l).d(false);
                return;
            case 18:
                ((AnrProfilingIntegration) this.f1046l).lambda$new$0();
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((AssetsModulesLoader) this.f1046l).lambda$new$0();
                return;
            case 20:
                ((NdkScopeObserver) this.f1046l).lambda$clearAttachments$9();
                return;
            case 21:
                ReplayIntegration.finalizePreviousReplay$lambda$10((ReplayIntegration) this.f1046l);
                return;
            case 22:
                RootViewsSpy.Companion.install$lambda$1$lambda$0((RootViewsSpy) this.f1046l);
                return;
            case 23:
                PixelCopyStrategy.close$lambda$4((PixelCopyStrategy) this.f1046l);
                return;
            case 24:
                ((LoggerBatchProcessor) this.f1046l).lambda$close$0();
                return;
            case 25:
                ((MetricsBatchProcessor) this.f1046l).lambda$close$0();
                return;
            case 26:
                c();
                return;
            case 27:
                ((HandlerThread) this.f1046l).quit();
                return;
            case 28:
                ((p063p0.c) this.f1046l).y();
                return;
            default:
                C0344c c0344c = (C0344c) this.f1046l;
                if (c0344c.f8741j) {
                    return;
                }
                while (true) {
                    C0343b c0343b = (C0343b) c0344c.f8737e.poll();
                    if (c0343b == null) {
                        c0344c.g.postDelayed(c0344c.f8739h, c0344c.f8742k);
                        return;
                    }
                    HashMap map = c0344c.f8738f;
                    if (map instanceof L3.a) {
                        K3.u.e(map, "kotlin.collections.MutableMap");
                        throw null;
                    }
                    Long l3 = (Long) map.remove(c0343b);
                    if (l3 != null) {
                        c0344c.f8736c.remove(l3);
                        c0344c.d.remove(l3);
                        new B2.b(((C0346e) c0344c.f8734a.f8656a).f8746a, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", (h3.l) C0346e.f8745b.getValue(), (L1.g) null).n(p092v3.d.h(l3), new io.sentry.util.b(i4, new C0349h(l3.longValue())));
                    }
                }
                break;
        }
    }

    public /* synthetic */ b0(p006b0.L l3, int i4) {
        this.f1045k = 10;
        this.f1046l = l3;
    }

    public /* synthetic */ b0(p006b0.L l3, p006b0.i0 i0Var) {
        this.f1045k = 11;
        this.f1046l = i0Var;
    }
}
