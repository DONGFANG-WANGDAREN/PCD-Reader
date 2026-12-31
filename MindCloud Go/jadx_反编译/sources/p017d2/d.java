package p017d2;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import k2.a;
import p021e2.C;
import p021e2.C0207d;
import p021e2.h;
import p021e2.i;
import p021e2.j;
import p029g2.c;
import p052m2.e;
import p057o.f;
import p084t2.g;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Handler.Callback {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static d f4949B;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4952l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f4953m;
    public c n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Context f4954o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p008b2.d f4955p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final j f4956q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicInteger f4957r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicInteger f4958s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ConcurrentHashMap f4959t;
    public final f u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final f f4960v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final p052m2.f f4961w;
    public volatile boolean x;
    public static final Status y = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Status f4950z = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Object f4948A = new Object();

    public d(Context context, Looper looper) {
        p008b2.d dVar = p008b2.d.f4338c;
        this.f4951k = 10000L;
        this.f4952l = false;
        this.f4957r = new AtomicInteger(1);
        this.f4958s = new AtomicInteger(0);
        this.f4959t = new ConcurrentHashMap(5, 0.75f, 1);
        this.u = new f(0);
        this.f4960v = new f(0);
        this.x = true;
        this.f4954o = context;
        p052m2.f fVar = new p052m2.f(looper, this);
        Looper.getMainLooper();
        this.f4961w = fVar;
        this.f4955p = dVar;
        this.f4956q = new j(5);
        PackageManager packageManager = context.getPackageManager();
        if (a.g == null) {
            a.g = Boolean.valueOf(Build.VERSION.SDK_INT >= 26 && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (a.g.booleanValue()) {
            this.x = false;
        }
        fVar.sendMessage(fVar.obtainMessage(6));
    }

    public static Status c(b bVar, p008b2.a aVar) {
        return new Status(17, "API: " + ((String) bVar.f4942b.f2006m) + " is not available on this device. Connection failed with: " + String.valueOf(aVar), aVar.f4330m, aVar);
    }

    public static d f(Context context) {
        d dVar;
        HandlerThread handlerThread;
        synchronized (f4948A) {
            if (f4949B == null) {
                synchronized (C.g) {
                    try {
                        handlerThread = C.f5149i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            C.f5149i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = C.f5149i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = p008b2.d.f4337b;
                f4949B = new d(applicationContext, looper);
            }
            dVar = f4949B;
        }
        return dVar;
    }

    public final boolean a() {
        if (this.f4952l) {
            return false;
        }
        i iVar = (i) h.b().f5186a;
        if (iVar != null && !iVar.f5188l) {
            return false;
        }
        int i4 = ((SparseIntArray) this.f4956q.f4965l).get(203400000, -1);
        return i4 == -1 || i4 == 0;
    }

    public final boolean b(p008b2.a aVar, int i4) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        p008b2.d dVar = this.f4955p;
        Context context = this.f4954o;
        dVar.getClass();
        synchronized (a.class) {
            try {
                Context applicationContext = context.getApplicationContext();
                Context context2 = a.f7261a;
                if (context2 == null || (bool = a.f7262b) == null || context2 != applicationContext) {
                    a.f7262b = null;
                    if (Build.VERSION.SDK_INT >= 26) {
                        a.f7262b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
                    } else {
                        try {
                            context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                            a.f7262b = Boolean.TRUE;
                        } catch (ClassNotFoundException unused) {
                            a.f7262b = Boolean.FALSE;
                        }
                    }
                    a.f7261a = applicationContext;
                    zBooleanValue = a.f7262b.booleanValue();
                } else {
                    zBooleanValue = bool.booleanValue();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!zBooleanValue) {
            int i5 = aVar.f4329l;
            if ((i5 == 0 || aVar.f4330m == null) ? false : true) {
                activity = aVar.f4330m;
            } else {
                Intent intentA = dVar.a(context, i5, null);
                activity = intentA != null ? PendingIntent.getActivity(context, 0, intentA, 201326592) : null;
            }
            if (activity != null) {
                int i6 = aVar.f4329l;
                int i7 = GoogleApiActivity.f4579l;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i4);
                intent.putExtra("notify_manager", true);
                dVar.f(context, i6, PendingIntent.getActivity(context, 0, intent, e.f7335a | 134217728));
                return true;
            }
        }
        return false;
    }

    public final m d(p013c2.f fVar) {
        b bVar = fVar.f4529e;
        ConcurrentHashMap concurrentHashMap = this.f4959t;
        m mVar = (m) concurrentHashMap.get(bVar);
        if (mVar == null) {
            mVar = new m(this, fVar);
            concurrentHashMap.put(bVar, mVar);
        }
        if (mVar.f4969c.l()) {
            this.f4960v.add(bVar);
        }
        mVar.m();
        return mVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    public final void e(p084t2.d dVar, int i4, p013c2.f fVar) {
        r rVar;
        d dVar2;
        if (i4 != 0) {
            b bVar = fVar.f4529e;
            if (a()) {
                i iVar = (i) h.b().f5186a;
                boolean z4 = true;
                if (iVar != null) {
                    if (iVar.f5188l) {
                        boolean z5 = iVar.f5189m;
                        m mVar = (m) this.f4959t.get(bVar);
                        if (mVar != null) {
                            p013c2.c cVar = mVar.f4969c;
                            if (cVar instanceof com.google.android.gms.common.internal.a) {
                                com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) cVar;
                                if (aVar.f4591E == null || aVar.f()) {
                                    z4 = z5;
                                } else {
                                    C0207d c0207dE = r.e(mVar, aVar, i4);
                                    if (c0207dE != null) {
                                        mVar.f4977m++;
                                        z4 = c0207dE.f5161m;
                                    }
                                }
                            }
                        } else {
                            z4 = z5;
                        }
                    }
                    rVar = null;
                    dVar2 = this;
                }
                dVar2 = this;
                rVar = new r(dVar2, i4, bVar, z4 ? System.currentTimeMillis() : 0L, z4 ? SystemClock.elapsedRealtime() : 0L);
            } else {
                rVar = null;
                dVar2 = this;
            }
            if (rVar != null) {
                p084t2.i iVar2 = dVar.f8525a;
                p052m2.f fVar2 = dVar2.f4961w;
                fVar2.getClass();
                A.d dVar3 = new A.d(fVar2, 2);
                iVar2.getClass();
                iVar2.f8532b.f(new g(dVar3, rVar));
                iVar2.f();
            }
        }
    }

    public final void g(p008b2.a aVar, int i4) {
        if (b(aVar, i4)) {
            return;
        }
        p052m2.f fVar = this.f4961w;
        fVar.sendMessage(fVar.obtainMessage(5, i4, 0, aVar));
    }

    /* JADX WARN: Code duplicated, block: B:172:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:174:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:176:0x03da  */
    /* JADX WARN: Code duplicated, block: B:178:0x03e4  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v6 d2.m, still in use, count: 2, list:
          (r2v6 d2.m) from 0x03a0: IGET (r2v6 d2.m) A[WRAPPED] (LINE:929) d2.m.h int
          (r2v6 d2.m) from 0x03a6: PHI (r2 I:??) = (r2v3 d2.m), (r2v6 d2.m) binds: [B:170:0x03a5, B:228:0x03a6] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r13) {
        /*
            Method dump skipped, instruction units count: 1218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p017d2.d.handleMessage(android.os.Message):boolean");
    }
}
