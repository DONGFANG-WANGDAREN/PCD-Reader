package G2;

import C1.i;
import M.j;
import U.Q;
import U.T;
import X.C0128c;
import X.C0131f;
import X.D;
import X.G;
import X.RunnableC0127b;
import X.o;
import X.q;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRouting;
import android.media.MediaFormat;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import com.mindcloudgo.go.MainActivity;
import io.sentry.ILogger;
import io.sentry.SentryLockReason;
import io.sentry.android.core.anr.AnrProfileManager;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.vendor.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import p006b0.B;
import p006b0.C0167b;
import p006b0.C0168c;
import p006b0.C0185u;
import p006b0.E;
import p006b0.I;
import p006b0.SurfaceHolderCallbackC0190z;
import p006b0.e0;
import p006b0.k0;
import p011c0.l;
import p015d0.C0192b;
import p015d0.C0194d;
import p015d0.u;
import p015d0.x;
import p032h0.k;
import p032h0.r;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f451m;

    public /* synthetic */ b(int i4, Object obj, Object obj2) {
        this.f449k = i4;
        this.f450l = obj;
        this.f451m = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:148:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:149:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:151:0x0303  */
    /* JADX WARN: Code duplicated, block: B:152:0x0305  */
    /* JADX WARN: Code duplicated, block: B:153:0x0307  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        a aVar;
        J2.e eVar;
        PowerManager.WakeLock wakeLock;
        WifiManager.WifiLock wifiLock;
        int i4;
        long j4;
        boolean z4;
        C0194d c0194d;
        int i5 = 0;
        int i6 = 1;
        switch (this.f449k) {
            case 0:
                f fVar = (f) this.f450l;
                fVar.f465s.add((e) this.f451m);
                if (fVar.f467v >= 0) {
                    fVar.e();
                    return;
                }
                return;
            case 1:
                J2.f fVar2 = (J2.f) this.f450l;
                CountDownLatch countDownLatch = (CountDownLatch) this.f451m;
                try {
                    p097w3.c cVarD = p000a.a.D(fVar2.f668a, fVar2);
                    aVar = (a) cVarD.f9080k;
                    eVar = new J2.e(fVar2.f668a, (MediaFormat) cVarD.f9081l);
                    try {
                        eVar.f666l.startRecording();
                        try {
                            try {
                                aVar.c();
                                fVar2.f673h = eVar;
                                fVar2.b();
                                countDownLatch.countDown();
                                while (fVar2.a()) {
                                    if (fVar2.g != null && fVar2.d.get()) {
                                        fVar2.f669b.f655a.Z(I2.d.PAUSE);
                                        fVar2.f671e.acquire();
                                    } else {
                                        byte[] bArrA = eVar.a();
                                        if (bArrA.length != 0) {
                                            aVar.b(bArrA);
                                        }
                                    }
                                }
                            } catch (Exception e5) {
                                e = e5;
                                fVar2.f669b.a(e);
                            }
                        } catch (Throwable th) {
                            th = th;
                            countDownLatch.countDown();
                            fVar2.f673h = null;
                            fVar2.c(eVar, aVar);
                            throw th;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        aVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar = null;
                        countDownLatch.countDown();
                        fVar2.f673h = null;
                        fVar2.c(eVar, aVar);
                        throw th;
                    }
                    break;
                } catch (Exception e7) {
                    e = e7;
                    aVar = null;
                    eVar = null;
                } catch (Throwable th3) {
                    th = th3;
                    aVar = null;
                    eVar = null;
                }
                countDownLatch.countDown();
                fVar2.f673h = null;
                fVar2.c(eVar, aVar);
                return;
            case 2:
                T2.d dVar = (T2.d) this.f450l;
                Exception exc = (Exception) this.f451m;
                h3.g gVar = (h3.g) dVar.f2005l;
                if (gVar != null) {
                    gVar.b("-1", exc.getMessage(), exc);
                    return;
                }
                return;
            case 3:
                T2.d dVar2 = (T2.d) this.f450l;
                byte[] bArr = (byte[]) this.f451m;
                h3.g gVar2 = (h3.g) dVar2.f2005l;
                if (gVar2 != null) {
                    gVar2.c(bArr);
                    return;
                }
                return;
            case 4:
                i iVar = (i) this.f450l;
                I2.d dVar3 = (I2.d) this.f451m;
                h3.g gVar3 = (h3.g) iVar.f205l;
                if (gVar3 != null) {
                    gVar3.c(Integer.valueOf(dVar3.f628k));
                    return;
                }
                return;
            case j.STRING_FIELD_NUMBER /* 5 */:
                i iVar2 = (i) this.f450l;
                Exception exc2 = (Exception) this.f451m;
                h3.g gVar4 = (h3.g) iVar2.f205l;
                if (gVar4 != null) {
                    gVar4.b("-1", exc2.getMessage(), exc2);
                    return;
                }
                return;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                M2.f fVar3 = (M2.f) this.f450l;
                String str = (String) this.f451m;
                MainActivity.Companion companion = MainActivity.f4623n0;
                fVar3.c(str);
                return;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                ((N2.b) this.f450l).f1301l.c((ArrayList) this.f451m);
                return;
            case 8:
                Context context = (Context) this.f450l;
                C0131f c0131f = (C0131f) this.f451m;
                V.i.f2437a = (AudioManager) context.getSystemService("audio");
                c0131f.c();
                return;
            case 9:
                C0128c c0128c = (C0128c) this.f450l;
                Object objApply = ((C0185u) this.f451m).apply(c0128c.f2756f);
                c0128c.f2756f = objApply;
                RunnableC0127b runnableC0127b = new RunnableC0127b(c0128c, objApply, i6);
                D d = (D) c0128c.f2754c;
                if (d.f2726a.getLooper().getThread().isAlive()) {
                    d.c(runnableC0127b);
                    return;
                }
                return;
            case 10:
                q qVar = (q) this.f450l;
                Context context2 = (Context) this.f451m;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context2.registerReceiver(new S2.d(i6, qVar), intentFilter);
                return;
            case 11:
                S2.d dVar4 = (S2.d) this.f450l;
                Context context3 = (Context) this.f451m;
                q qVar2 = (q) dVar4.f1813b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context3.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            i5 = 1;
                        } else {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i5 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case j.STRING_FIELD_NUMBER /* 5 */:
                                    case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                    case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case SentryLockReason.ANY /* 15 */:
                                    case 17:
                                        i5 = 4;
                                        break;
                                    case 13:
                                        i5 = 5;
                                        break;
                                    case 16:
                                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                                    default:
                                        i5 = 6;
                                        break;
                                    case 18:
                                        i5 = 2;
                                        break;
                                    case 20:
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            i5 = 9;
                                        }
                                        break;
                                }
                            } else if (type == 1) {
                                i5 = 2;
                            } else if (type == 4 || type == 5) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i5 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case j.STRING_FIELD_NUMBER /* 5 */:
                                    case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                    case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case SentryLockReason.ANY /* 15 */:
                                    case 17:
                                        i5 = 4;
                                        break;
                                    case 13:
                                        i5 = 5;
                                        break;
                                    case 16:
                                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                                    default:
                                        i5 = 6;
                                        break;
                                    case 18:
                                        i5 = 2;
                                        break;
                                    case 20:
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            i5 = 9;
                                        }
                                        break;
                                }
                            } else if (type != 6) {
                                i5 = type != 9 ? 8 : 7;
                            } else {
                                i5 = 5;
                            }
                        }
                    } catch (SecurityException unused) {
                    }
                }
                if (Build.VERSION.SDK_INT < 31 || i5 != 5) {
                    qVar2.c(i5);
                    return;
                }
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context3.getSystemService("phone");
                    telephonyManager.getClass();
                    o oVar = new o(qVar2);
                    telephonyManager.registerTelephonyCallback(qVar2.f2788a, oVar);
                    telephonyManager.unregisterTelephonyCallback(oVar);
                    return;
                } catch (RuntimeException unused2) {
                    qVar2.c(5);
                    return;
                }
            case 12:
                R1.c cVar = (R1.c) this.f450l;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f451m;
                T2.d dVar5 = (T2.d) cVar.d;
                dVar5.getClass();
                if (atomicBoolean.get()) {
                    new Thread(new b(13, dVar5, atomicBoolean), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 13:
                T2.d dVar6 = (T2.d) this.f450l;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.f451m;
                synchronized (dVar6) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) dVar6.f2005l) != null) {
                        wakeLock.release();
                    }
                    break;
                }
                return;
            case 14:
                R1.c cVar2 = (R1.c) this.f450l;
                AtomicBoolean atomicBoolean3 = (AtomicBoolean) this.f451m;
                T2.d dVar7 = (T2.d) cVar2.d;
                dVar7.getClass();
                if (atomicBoolean3.get()) {
                    new Thread(new b(15, dVar7, atomicBoolean3), "ExoPlayer:WifiLockManager").start();
                    return;
                }
                return;
            case SentryLockReason.ANY /* 15 */:
                T2.d dVar8 = (T2.d) this.f450l;
                AtomicBoolean atomicBoolean4 = (AtomicBoolean) this.f451m;
                synchronized (dVar8) {
                    if (atomicBoolean4.get() && (wifiLock = (WifiManager.WifiLock) dVar8.f2005l) != null) {
                        wifiLock.release();
                    }
                    break;
                }
                return;
            case 16:
                E e8 = (E) this.f450l;
                I i7 = (I) this.f451m;
                int i8 = e8.f3962J - i7.f4013a;
                e8.f3962J = i8;
                if (i7.f4015c) {
                    e8.f3963K = i7.d;
                    e8.L = true;
                }
                if (i8 == 0) {
                    T t4 = ((e0) i7.f4016e).f4197a;
                    int iO = -1;
                    if (!e8.f3991i0.f4197a.p() && t4.p()) {
                        e8.f3993j0 = -1;
                        e8.f3995k0 = 0L;
                    }
                    if (!t4.p()) {
                        List listAsList = Arrays.asList(((k0) t4).f4258h);
                        p000a.a.u(listAsList.size() == e8.f4000q.size());
                        for (int i9 = 0; i9 < listAsList.size(); i9++) {
                            ((B) e8.f4000q.get(i9)).f3949b = (T) listAsList.get(i9);
                        }
                    }
                    long j5 = -9223372036854775807L;
                    if (e8.L) {
                        boolean z5 = ((e0) i7.f4016e).f4197a.p() && e8.f3991i0.f4197a.p();
                        boolean zEquals = ((e0) i7.f4016e).f4198b.equals(e8.f3991i0.f4198b);
                        boolean z6 = ((e0) i7.f4016e).d == e8.f3991i0.f4212s;
                        if (z5 || (zEquals && z6)) {
                            i6 = 0;
                        }
                        if (i6 != 0) {
                            iO = e8.o();
                            if (t4.p() || ((e0) i7.f4016e).f4198b.b()) {
                                j5 = ((e0) i7.f4016e).d;
                            } else {
                                e0 e0Var = (e0) i7.f4016e;
                                p072r0.B b5 = e0Var.f4198b;
                                long j6 = e0Var.d;
                                Object obj = b5.f8058a;
                                Q q4 = e8.f3999p;
                                t4.g(obj, q4);
                                j5 = j6 + q4.f2099e;
                            }
                        }
                        i4 = iO;
                        j4 = j5;
                        z4 = i6;
                    } else {
                        i4 = -1;
                        j4 = -9223372036854775807L;
                        z4 = 0;
                    }
                    e8.L = false;
                    e8.L((e0) i7.f4016e, 1, z4, e8.f3963K, j4, i4);
                    return;
                }
                return;
            case 17:
                ((l) this.f450l).d.reportTrackChangeEvent((TrackChangeEvent) this.f451m);
                return;
            case 18:
                ((l) this.f450l).d.reportNetworkEvent((NetworkEvent) this.f451m);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((l) this.f450l).d.reportPlaybackErrorEvent((PlaybackErrorEvent) this.f451m);
                return;
            case 20:
                ((l) this.f450l).d.reportPlaybackMetrics((PlaybackMetrics) this.f451m);
                return;
            case 21:
                ((l) this.f450l).d.reportPlaybackStateEvent((PlaybackStateEvent) this.f451m);
                return;
            case 22:
                p015d0.o oVar2 = (p015d0.o) this.f450l;
                C0167b c0167b = (C0167b) this.f451m;
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z = oVar2.f4866b;
                String str2 = G.f2730a;
                T2.d.d(surfaceHolderCallbackC0190z.f4322k.f3959G, c0167b);
                return;
            case 23:
                p015d0.o oVar3 = (p015d0.o) this.f450l;
                synchronized (((C0168c) this.f451m)) {
                }
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z2 = oVar3.f4866b;
                String str3 = G.f2730a;
                p011c0.f fVar4 = surfaceHolderCallbackC0190z2.f4322k.f4003t;
                fVar4.L(fVar4.I((p072r0.B) fVar4.d.f4420e), 1013, new p011c0.c(21));
                return;
            case 24:
                B2.b bVar = (B2.b) this.f450l;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.f451m;
                if (((u) bVar.f164o) == null || (c0194d = ((x) ((p004a3.b) bVar.f163m).f3376l).f4908h) == null || audioDeviceInfo.equals(c0194d.f4825h)) {
                    return;
                }
                c0194d.f4825h = audioDeviceInfo;
                c0194d.a(C0192b.b(c0194d.f4820a, c0194d.f4826i, audioDeviceInfo));
                return;
            case 25:
                B2.b bVar2 = (B2.b) this.f450l;
                AudioDeviceInfo routedDevice = ((AudioRouting) this.f451m).getRoutedDevice();
                if (routedDevice != null) {
                    ((Handler) bVar2.n).post(new b(24, bVar2, routedDevice));
                    return;
                }
                return;
            case 26:
                ((p035i0.b) ((p032h0.l) ((r) this.f450l).f5909m.f5707l).f5841l.n.get(((k) this.f451m).f5831w)).c(true);
                return;
            case 27:
                p035i0.b bVar3 = (p035i0.b) this.f450l;
                Uri uri = (Uri) this.f451m;
                bVar3.f6032s = false;
                bVar3.f(uri);
                return;
            case 28:
                ((AnrProfilingIntegration) this.f450l).lambda$close$1((AnrProfileManager) this.f451m);
                return;
            default:
                ((SentryFrameMetricsCollector) this.f450l).lambda$new$1((ILogger) this.f451m);
                return;
        }
    }
}
