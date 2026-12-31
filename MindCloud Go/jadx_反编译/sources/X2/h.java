package X2;

import U.J;
import X.B;
import p006b0.AbstractC0166a;
import p006b0.C0175j;
import p006b0.L;
import p006b0.Q;
import p006b0.p0;
import p015d0.I;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2952l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f2953m;
    public Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f2954o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object f2955p;

    public h(L l3, B b5) {
        this.n = l3;
        this.f2953m = new p0(b5);
        this.f2951k = true;
    }

    @Override // p006b0.Q
    public boolean a() {
        if (this.f2951k) {
            ((p0) this.f2953m).getClass();
            return false;
        }
        Q q4 = (Q) this.f2955p;
        q4.getClass();
        return q4.a();
    }

    public void b(AbstractC0166a abstractC0166a) {
        Q q4;
        Q qJ = abstractC0166a.j();
        if (qJ == null || qJ == (q4 = (Q) this.f2955p)) {
            return;
        }
        if (q4 != null) {
            throw new C0175j(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f2955p = qJ;
        this.f2954o = abstractC0166a;
        ((I) qJ).c(((p0) this.f2953m).f4302o);
    }

    @Override // p006b0.Q
    public void c(J j4) {
        Q q4 = (Q) this.f2955p;
        if (q4 != null) {
            q4.c(j4);
            j4 = ((Q) this.f2955p).d();
        }
        ((p0) this.f2953m).c(j4);
    }

    @Override // p006b0.Q
    public J d() {
        Q q4 = (Q) this.f2955p;
        return q4 != null ? q4.d() : ((p0) this.f2953m).f4302o;
    }

    @Override // p006b0.Q
    public long e() {
        if (this.f2951k) {
            return ((p0) this.f2953m).e();
        }
        Q q4 = (Q) this.f2955p;
        q4.getClass();
        return q4.e();
    }

    public h(W2.d dVar) {
        this.f2951k = true;
        this.f2952l = false;
        this.f2953m = dVar;
    }
}
