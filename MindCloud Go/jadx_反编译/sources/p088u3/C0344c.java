package p088u3;

import K3.i;
import L2.b0;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.WeakHashMap;
import u1.n;

/* JADX INFO: renamed from: u3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0344c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f8734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f8735b = new WeakHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f8736c = new HashMap();
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ReferenceQueue f8737e = new ReferenceQueue();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f8738f = new HashMap();
    public final Handler g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b0 f8739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f8740i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8741j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f8742k;

    public C0344c(n nVar) {
        this.f8734a = nVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.g = handler;
        b0 b0Var = new b0(29, this);
        this.f8739h = b0Var;
        this.f8740i = 65536L;
        this.f8742k = 3000L;
        handler.postDelayed(b0Var, 3000L);
    }

    public final void a(long j4, Object obj) {
        i.e(obj, "instance");
        f();
        c(j4, obj);
    }

    public final long b(Object obj) {
        i.e(obj, "instance");
        f();
        if (!d(obj)) {
            long j4 = this.f8740i;
            this.f8740i = 1 + j4;
            c(j4, obj);
            return j4;
        }
        throw new IllegalArgumentException(("Instance of " + obj.getClass() + " has already been added.").toString());
    }

    public final void c(long j4, Object obj) {
        if (j4 < 0) {
            throw new IllegalArgumentException(("Identifier must be >= 0: " + j4).toString());
        }
        Long lValueOf = Long.valueOf(j4);
        HashMap map = this.f8736c;
        if (map.containsKey(lValueOf)) {
            throw new IllegalArgumentException(("Identifier has already been added: " + j4).toString());
        }
        C0343b c0343b = new C0343b(obj, this.f8737e);
        this.f8735b.put(c0343b, Long.valueOf(j4));
        map.put(Long.valueOf(j4), c0343b);
        this.f8738f.put(c0343b, Long.valueOf(j4));
        this.d.put(Long.valueOf(j4), obj);
    }

    public final boolean d(Object obj) {
        f();
        if (obj != null) {
            return this.f8735b.containsKey(new C0343b(obj));
        }
        return false;
    }

    public final Object e(long j4) {
        f();
        C0343b c0343b = (C0343b) this.f8736c.get(Long.valueOf(j4));
        if (c0343b != null) {
            return c0343b.get();
        }
        return null;
    }

    public final void f() {
        if (this.f8741j) {
            Log.w("PigeonInstanceManager", "The manager was used after calls to the PigeonFinalizationListener has been stopped.");
        }
    }
}
