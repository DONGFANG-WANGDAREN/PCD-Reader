package p006b0;

import U.T;
import X.AbstractC0126a;
import android.os.Looper;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f4239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f4240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4241c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Looper f4242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4243f;

    public i0(g0 g0Var, h0 h0Var, T t4, int i4, Looper looper) {
        this.f4240b = g0Var;
        this.f4239a = h0Var;
        this.f4242e = looper;
    }

    public final synchronized void a(boolean z4) {
        notifyAll();
    }

    public final void b() {
        a.u(!this.f4243f);
        this.f4243f = true;
        L l3 = (L) this.f4240b;
        if (!l3.f4044T && l3.f4075t.getThread().isAlive()) {
            l3.f4073r.a(14, this).b();
        } else {
            AbstractC0126a.s("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
