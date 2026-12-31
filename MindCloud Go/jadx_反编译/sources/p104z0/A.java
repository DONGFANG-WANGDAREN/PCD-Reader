package p104z0;

import A2.j;
import U.C0090o;
import U.C0093s;
import U.G;
import X.s;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class A implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9277c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f9279f;
    public F g;

    public A(int i4, int i5, String str) {
        this.f9275a = i4;
        this.f9276b = i5;
        this.f9277c = str;
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        if (j4 == 0 || this.f9278e == 1) {
            this.f9278e = 1;
            this.d = 0;
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        int i4 = this.f9276b;
        int i5 = this.f9275a;
        a.u((i5 == -1 || i4 == -1) ? false : true);
        s sVar = new s(i4);
        ((l) pVar).y(sVar.f2798a, 0, i4, false);
        return sVar.G() == i5;
    }

    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) {
        int i4 = this.f9278e;
        if (i4 != 1) {
            if (i4 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        F f3 = this.g;
        f3.getClass();
        int iB = f3.b(pVar, 1024, true);
        if (iB != -1) {
            this.d += iB;
            return 0;
        }
        this.f9278e = 2;
        this.g.g(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f9279f = qVar;
        F fU = qVar.u(1024, 4);
        this.g = fU;
        C0090o c0090o = new C0090o();
        String str = this.f9277c;
        c0090o.f2229l = G.n(str);
        c0090o.f2230m = G.n(str);
        j.p(c0090o, fU);
        this.f9279f.f();
        this.f9279f.o(new B());
        this.f9278e = 1;
    }

    @Override // p104z0.o
    public final void release() {
    }
}
