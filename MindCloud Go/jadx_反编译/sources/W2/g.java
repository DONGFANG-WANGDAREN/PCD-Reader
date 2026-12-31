package W2;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f2611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public X2.c f2612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f2613c;
    public io.flutter.plugin.platform.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p011c0.k f2614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2615f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f2617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f2618j = new e(0, this);
    public boolean g = false;

    public g(d dVar) {
        this.f2611a = dVar;
    }

    public final void a(X2.h hVar) {
        String strC = this.f2611a.c();
        if (strC == null || strC.isEmpty()) {
            strC = (String) ((C1.i) ((p009b3.c) C1.i.O().f205l).f4362e).f206m;
        }
        Y2.a aVar = new Y2.a(strC, this.f2611a.e());
        String strF = this.f2611a.f();
        if (strF == null) {
            d dVar = this.f2611a;
            dVar.getClass();
            strF = d(dVar.getIntent());
            if (strF == null) {
                strF = "/";
            }
        }
        hVar.n = aVar;
        hVar.f2954o = strF;
        hVar.f2955p = (List) this.f2611a.getIntent().getSerializableExtra("dart_entrypoint_args");
    }

    public final void b() {
        if (this.f2611a.i()) {
            throw new AssertionError("The internal FlutterEngine created by " + this.f2611a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
        }
        d dVar = this.f2611a;
        dVar.getClass();
        Log.w("FlutterActivity", "FlutterActivity " + dVar + " connection to the engine " + dVar.f2607l.f2612b + " evicted by another attaching activity");
        g gVar = dVar.f2607l;
        if (gVar != null) {
            gVar.e();
            dVar.f2607l.f();
        }
    }

    public final void c() {
        if (this.f2611a == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    public final String d(Intent intent) {
        boolean z4;
        Uri data;
        d dVar = this.f2611a;
        dVar.getClass();
        try {
            Bundle bundleG = dVar.g();
            z4 = (bundleG == null || !bundleG.containsKey("flutter_deeplinking_enabled")) ? true : bundleG.getBoolean("flutter_deeplinking_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            z4 = false;
        }
        if (!z4 || (data = intent.getData()) == null) {
            return null;
        }
        return data.toString();
    }

    public final void e() {
        c();
        n nVar = this.f2613c;
        if (nVar != null) {
            nVar.a();
            n nVar2 = this.f2613c;
            nVar2.f2649o.remove(this.f2618j);
        }
    }

    public final void f() {
        if (this.f2616h) {
            c();
            this.f2611a.getClass();
            this.f2611a.getClass();
            d dVar = this.f2611a;
            dVar.getClass();
            if (dVar.isChangingConfigurations()) {
                X2.d dVar2 = this.f2612b.d;
                if (dVar2.f()) {
                    p092v3.a.b("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
                    try {
                        dVar2.f2929a = true;
                        Iterator it = ((HashMap) dVar2.f2931c).values().iterator();
                        while (it.hasNext()) {
                            ((p022e3.a) it.next()).onDetachedFromActivityForConfigChanges();
                        }
                        dVar2.d();
                        Trace.endSection();
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
                }
            } else {
                this.f2612b.d.c();
            }
            io.flutter.plugin.platform.f fVar = this.d;
            if (fVar != null) {
                ((p017d2.j) fVar.n).f4966m = null;
                this.d = null;
            }
            p011c0.k kVar = this.f2614e;
            if (kVar != null) {
                ((p004a3.b) kVar.f4443m).f3376l = null;
                kVar.f4442l = null;
                this.f2614e = null;
            }
            this.f2611a.getClass();
            X2.c cVar = this.f2612b;
            if (cVar != null) {
                p030g3.c cVar2 = cVar.g;
                cVar2.e(1, cVar2.f5662c);
            }
            if (this.f2611a.i()) {
                X2.c cVar3 = this.f2612b;
                FlutterJNI flutterJNI = cVar3.f2910a;
                Iterator it2 = cVar3.f2927v.iterator();
                while (it2.hasNext()) {
                    ((X2.b) it2.next()).a();
                }
                X2.d dVar3 = cVar3.d;
                dVar3.e();
                HashMap map = (HashMap) dVar3.f2930b;
                for (Class cls : new HashSet(map.keySet())) {
                    p018d3.b bVar = (p018d3.b) map.get(cls);
                    if (bVar != null) {
                        p092v3.a.b("FlutterEngineConnectionRegistry#remove ".concat(cls.getSimpleName()));
                        try {
                            if (bVar instanceof p022e3.a) {
                                if (dVar3.f()) {
                                    ((p022e3.a) bVar).onDetachedFromActivity();
                                }
                                ((HashMap) dVar3.f2931c).remove(cls);
                            }
                            bVar.onDetachedFromEngine((p018d3.a) dVar3.f2933f);
                            map.remove(cls);
                            Trace.endSection();
                        } catch (Throwable th3) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    }
                }
                map.clear();
                io.flutter.plugin.platform.s sVar = cVar3.f2925s;
                SparseArray sparseArray = sVar.f6385v;
                while (sparseArray.size() > 0) {
                    sVar.f6375G.T(sparseArray.keyAt(0));
                }
                io.flutter.plugin.platform.r rVar = cVar3.f2926t;
                SparseArray sparseArray2 = rVar.f6363s;
                while (sparseArray2.size() > 0) {
                    rVar.f6355A.T(sparseArray2.keyAt(0));
                }
                cVar3.f2912c.f3133k.setPlatformMessageHandler(null);
                flutterJNI.removeEngineLifecycleListener(cVar3.x);
                flutterJNI.setDeferredComponentManager(null);
                flutterJNI.detachFromNativeAndReleaseResources();
                C1.i.O().getClass();
                X2.c.f2909z.remove(Long.valueOf(cVar3.f2928w));
                if (this.f2611a.d() != null) {
                    if (X2.j.f2958c == null) {
                        X2.j.f2958c = new X2.j(1);
                    }
                    X2.j jVar = X2.j.f2958c;
                    jVar.f2959a.remove(this.f2611a.d());
                }
                this.f2612b = null;
            }
            this.f2616h = false;
        }
    }
}
