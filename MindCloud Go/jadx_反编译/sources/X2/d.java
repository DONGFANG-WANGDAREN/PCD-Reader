package X2;

import L2.RunnableC0051b;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import androidx.lifecycle.s;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import io.flutter.plugin.platform.r;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2931c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f2933f;
    public Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2934h;

    public d(AssetManager assetManager, Executor executor, p047l1.c cVar, String str, File file) {
        byte[] bArr;
        this.f2929a = false;
        this.f2930b = executor;
        this.f2931c = cVar;
        this.f2933f = str;
        this.f2932e = file;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 31) {
            switch (i4) {
                case 24:
                case 25:
                    bArr = p047l1.d.f7299h;
                    break;
                case 26:
                    bArr = p047l1.d.g;
                    break;
                case 27:
                    bArr = p047l1.d.f7298f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = p047l1.d.f7297e;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = p047l1.d.d;
        }
        this.d = bArr;
    }

    public void a(p018d3.b bVar) {
        HashMap map = (HashMap) this.f2930b;
        p092v3.a.b("FlutterEngineConnectionRegistry#add ".concat(bVar.getClass().getSimpleName()));
        try {
            if (map.containsKey(bVar.getClass())) {
                Log.w("FlutterEngineCxnRegstry", "Attempted to register plugin (" + bVar + ") but it was already registered with this FlutterEngine (" + ((c) this.d) + ").");
                Trace.endSection();
                return;
            }
            bVar.toString();
            map.put(bVar.getClass(), bVar);
            bVar.onAttachedToEngine((p018d3.a) this.f2933f);
            if (bVar instanceof p022e3.a) {
                p022e3.a aVar = (p022e3.a) bVar;
                ((HashMap) this.f2931c).put(bVar.getClass(), aVar);
                if (f()) {
                    aVar.onAttachedToActivity((W0) this.f2934h);
                }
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

    public void b(W2.d dVar, s sVar) {
        W0 w4 = new W0();
        w4.f7005m = new HashSet();
        w4.n = new HashSet();
        w4.f7006o = new HashSet();
        w4.f7007p = new HashSet();
        new HashSet();
        w4.f7008q = new HashSet();
        w4.f7003k = dVar;
        w4.f7004l = new HiddenLifecycleReference(sVar);
        this.f2934h = w4;
        Intent intent = dVar.getIntent();
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("enable-software-rendering", false) : false;
        if (booleanExtra) {
            String str = f.f2943h.f2936b;
        } else {
            booleanExtra = ((p009b3.c) this.f2932e).f4359a;
        }
        c cVar = (c) this.d;
        cVar.f2925s.f6374F = booleanExtra;
        p017d2.j jVar = cVar.u;
        io.flutter.embedding.engine.renderer.j jVar2 = cVar.f2911b;
        Y2.b bVar = cVar.f2912c;
        io.flutter.plugin.platform.s sVar2 = (io.flutter.plugin.platform.s) jVar.f4965l;
        if (sVar2.f6378m != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        sVar2.f6378m = dVar;
        sVar2.f6380p = jVar2;
        sVar2.f6382r = new p017d2.j(bVar, 13);
        r rVar = (r) jVar.f4966m;
        if (rVar.f6358m != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        rVar.f6358m = dVar;
        p017d2.j jVar3 = new p017d2.j(bVar, 12);
        rVar.f6361q = jVar3;
        jVar3.f4966m = rVar.f6355A;
        sVar2.f6382r.f4966m = jVar;
        for (p022e3.a aVar : ((HashMap) this.f2931c).values()) {
            if (this.f2929a) {
                aVar.onReattachedToActivityForConfigChanges((W0) this.f2934h);
            } else {
                aVar.onAttachedToActivity((W0) this.f2934h);
            }
        }
        this.f2929a = false;
    }

    public void c() {
        if (!f()) {
            Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            return;
        }
        p092v3.a.b("FlutterEngineConnectionRegistry#detachFromActivity");
        try {
            Iterator it = ((HashMap) this.f2931c).values().iterator();
            while (it.hasNext()) {
                ((p022e3.a) it.next()).onDetachedFromActivity();
            }
            d();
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

    public void d() {
        c cVar = (c) this.d;
        io.flutter.plugin.platform.s sVar = cVar.f2925s;
        p017d2.j jVar = sVar.f6382r;
        if (jVar != null) {
            jVar.f4966m = null;
        }
        sVar.c();
        sVar.f6382r = null;
        sVar.f6378m = null;
        sVar.f6380p = null;
        r rVar = cVar.f2926t;
        p017d2.j jVar2 = rVar.f6361q;
        if (jVar2 != null) {
            jVar2.f4966m = null;
        }
        Surface surface = rVar.x;
        if (surface != null) {
            surface.release();
            rVar.x = null;
            rVar.y = null;
        }
        rVar.f6361q = null;
        rVar.f6358m = null;
        this.g = null;
        this.f2934h = null;
    }

    public void e() {
        if (f()) {
            c();
        }
    }

    public boolean f() {
        return ((W2.g) this.g) != null;
    }

    public FileInputStream g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e5) {
            String message = e5.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((p047l1.c) this.f2931c).k();
            return null;
        }
    }

    public void h(int i4, Serializable serializable) {
        ((Executor) this.f2930b).execute(new RunnableC0051b(this, i4, serializable, 3));
    }

    public d(Context context, c cVar, p009b3.c cVar2) {
        this.f2930b = new HashMap();
        this.f2931c = new HashMap();
        this.f2929a = false;
        new HashMap();
        new HashMap();
        new HashMap();
        this.d = cVar;
        this.f2932e = cVar2;
        this.f2933f = new p018d3.a(context, cVar.f2912c, cVar.f2911b, cVar.f2925s.f6376k, new C1.l(26, cVar2));
    }
}
