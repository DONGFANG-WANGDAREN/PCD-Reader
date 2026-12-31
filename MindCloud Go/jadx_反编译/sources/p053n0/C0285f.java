package p053n0;

import A2.c;
import U.C0093s;
import X.G;
import android.os.Handler;
import d4.a;
import io.sentry.util.b;
import p104z0.l;
import v0.k;

/* JADX INFO: renamed from: n0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0285f implements k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7399k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final w f7400l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f7401m;
    public final n n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final InterfaceC0283d f7403p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public InterfaceC0284e f7404q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0286g f7405r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public l f7406s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f7407t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile long f7408v;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Handler f7402o = G.o(null);
    public volatile long u = -9223372036854775807L;

    public C0285f(int i4, w wVar, b bVar, n nVar, InterfaceC0283d interfaceC0283d) {
        this.f7399k = i4;
        this.f7400l = wVar;
        this.f7401m = bVar;
        this.n = nVar;
        this.f7403p = interfaceC0283d;
    }

    @Override // v0.k
    public final void e() {
        this.f7407t = true;
    }

    @Override // v0.k
    public final void load() {
        if (this.f7407t) {
            this.f7407t = false;
        }
        try {
            if (this.f7404q == null) {
                InterfaceC0284e interfaceC0284eB = this.f7403p.b(this.f7399k);
                this.f7404q = interfaceC0284eB;
                this.f7402o.post(new c(this, interfaceC0284eB.c(), this.f7404q, 11));
                InterfaceC0284e interfaceC0284e = this.f7404q;
                interfaceC0284e.getClass();
                this.f7406s = new l(interfaceC0284e, 0L, -1L);
                C0286g c0286g = new C0286g(this.f7400l.f7492a, this.f7399k);
                this.f7405r = c0286g;
                c0286g.e(this.n);
            }
            while (!this.f7407t) {
                if (this.u != -9223372036854775807L) {
                    C0286g c0286g2 = this.f7405r;
                    c0286g2.getClass();
                    c0286g2.a(this.f7408v, this.u);
                    this.u = -9223372036854775807L;
                }
                C0286g c0286g3 = this.f7405r;
                c0286g3.getClass();
                l lVar = this.f7406s;
                lVar.getClass();
                if (c0286g3.d(lVar, new C0093s()) == -1) {
                    break;
                }
            }
            this.f7407t = false;
        } finally {
            InterfaceC0284e interfaceC0284e2 = this.f7404q;
            interfaceC0284e2.getClass();
            if (interfaceC0284e2.t()) {
                a.c(this.f7404q);
                this.f7404q = null;
            }
        }
    }
}
