package Y2;

import C1.l;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class i implements h3.f, j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FlutterJNI f3154k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f3155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f3156m;
    public final Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AtomicBoolean f3157o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final HashMap f3158p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3159q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final k f3160r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final WeakHashMap f3161s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final l f3162t;

    public i(FlutterJNI flutterJNI) {
        l lVar = new l(29, false);
        lVar.f215l = (ExecutorService) C1.i.O().n;
        this.f3155l = new HashMap();
        this.f3156m = new HashMap();
        this.n = new Object();
        this.f3157o = new AtomicBoolean(false);
        this.f3158p = new HashMap();
        this.f3159q = 1;
        this.f3160r = new k();
        this.f3161s = new WeakHashMap();
        this.f3154k = flutterJNI;
        this.f3162t = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [Y2.c] */
    public final void a(final String str, final f fVar, final ByteBuffer byteBuffer, final int i4, final long j4) {
        e eVar = fVar != null ? fVar.f3147b : null;
        String strA = p092v3.a.a("PlatformChannel ScheduleHandler on " + str);
        if (Build.VERSION.SDK_INT >= 29) {
            p068q1.a.a(i4, V.i.M(strA));
        } else {
            String strM = V.i.M(strA);
            try {
                if (V.i.d == null) {
                    V.i.d = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                }
                V.i.d.invoke(null, Long.valueOf(V.i.f2438b), strM, Integer.valueOf(i4));
            } catch (Exception e5) {
                V.i.r("asyncTraceBegin", e5);
            }
        }
        ?? r4 = new Runnable() { // from class: Y2.c
            @Override // java.lang.Runnable
            public final void run() {
                long j5 = j4;
                FlutterJNI flutterJNI = this.f3138k.f3154k;
                StringBuilder sb = new StringBuilder("PlatformChannel ScheduleHandler on ");
                String str2 = str;
                sb.append(str2);
                String strA2 = p092v3.a.a(sb.toString());
                int i5 = Build.VERSION.SDK_INT;
                int i6 = i4;
                if (i5 >= 29) {
                    p068q1.a.b(i6, V.i.M(strA2));
                } else {
                    String strM2 = V.i.M(strA2);
                    try {
                        if (V.i.f2440e == null) {
                            V.i.f2440e = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                        }
                        V.i.f2440e.invoke(null, Long.valueOf(V.i.f2438b), strM2, Integer.valueOf(i6));
                    } catch (Exception e6) {
                        V.i.r("asyncTraceEnd", e6);
                    }
                }
                try {
                    p092v3.a.b("DartMessenger#handleMessageFromDart on " + str2);
                    f fVar2 = fVar;
                    ByteBuffer byteBuffer2 = byteBuffer;
                    try {
                        if (fVar2 != null) {
                            try {
                                try {
                                    fVar2.f3146a.p(byteBuffer2, new g(flutterJNI, i6));
                                } catch (Exception e7) {
                                    Log.e("DartMessenger", "Uncaught exception in binary message listener", e7);
                                    flutterJNI.invokePlatformMessageEmptyResponseCallback(i6);
                                }
                            } catch (Error e8) {
                                Thread threadCurrentThread = Thread.currentThread();
                                if (threadCurrentThread.getUncaughtExceptionHandler() == null) {
                                    throw e8;
                                }
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, e8);
                            }
                        } else {
                            flutterJNI.invokePlatformMessageEmptyResponseCallback(i6);
                        }
                        if (byteBuffer2 != null && byteBuffer2.isDirect()) {
                            byteBuffer2.limit(0);
                        }
                        Trace.endSection();
                        flutterJNI.cleanupMessageData(j5);
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    flutterJNI.cleanupMessageData(j5);
                    throw th3;
                }
            }
        };
        e eVar2 = eVar;
        if (eVar == null) {
            eVar2 = this.f3160r;
        }
        eVar2.a(r4);
    }

    @Override // h3.f
    public final void b(String str, h3.d dVar) {
        e(str, dVar, null);
    }

    @Override // h3.f
    public final L1.g c(h3.k kVar) {
        l lVar = this.f3162t;
        lVar.getClass();
        h hVar = new h((ExecutorService) lVar.f215l);
        L1.g gVar = new L1.g();
        this.f3161s.put(gVar, hVar);
        return gVar;
    }

    @Override // h3.f
    public final void d(String str, ByteBuffer byteBuffer) {
        f(str, byteBuffer, null);
    }

    @Override // h3.f
    public final void e(String str, h3.d dVar, L1.g gVar) {
        e eVar;
        if (dVar == null) {
            synchronized (this.n) {
                this.f3155l.remove(str);
            }
            return;
        }
        if (gVar != null) {
            eVar = (e) this.f3161s.get(gVar);
            if (eVar == null) {
                throw new IllegalArgumentException("Unrecognized TaskQueue, use BinaryMessenger to create your TaskQueue (ex makeBackgroundTaskQueue).");
            }
        } else {
            eVar = null;
        }
        synchronized (this.n) {
            try {
                this.f3155l.put(str, new f(dVar, eVar));
                List<d> list = (List) this.f3156m.remove(str);
                if (list == null) {
                    return;
                }
                for (d dVar2 : list) {
                    a(str, (f) this.f3155l.get(str), dVar2.f3143a, dVar2.f3144b, dVar2.f3145c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h3.f
    public final void f(String str, ByteBuffer byteBuffer, h3.e eVar) {
        p092v3.a.b("DartMessenger#send on " + str);
        try {
            int i4 = this.f3159q;
            this.f3159q = i4 + 1;
            if (eVar != null) {
                this.f3158p.put(Integer.valueOf(i4), eVar);
            }
            FlutterJNI flutterJNI = this.f3154k;
            if (byteBuffer == null) {
                flutterJNI.dispatchEmptyPlatformMessage(str, i4);
            } else {
                flutterJNI.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i4);
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
