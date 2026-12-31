package p011c0;

import A0.a;
import U.A;
import U.C0079d;
import U.F;
import U.I;
import U.J;
import U.K;
import U.L;
import U.M;
import U.N;
import U.Q;
import U.S;
import U.T;
import U.a0;
import U.e0;
import W.c;
import X.B;
import X.D;
import X.G;
import X.k;
import X.n;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import p006b0.C0175j;
import p006b0.C0185u;
import p006b0.C0188x;
import p006b0.E;
import p058o0.g;
import p072r0.C0332t;
import p072r0.H;
import p091v2.f0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements L, H, p027g0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f4422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f4423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S f4424c;
    public final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f4425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f4426f;
    public N g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public D f4427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4428i;

    public f(B b5) {
        b5.getClass();
        this.f4422a = b5;
        String str = G.f2730a;
        Looper looperMyLooper = Looper.myLooper();
        this.f4426f = new n((looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper).getThread());
        Q q4 = new Q();
        this.f4423b = q4;
        this.f4424c = new S();
        this.d = new e(q4);
        this.f4425e = new SparseArray();
    }

    @Override // U.L
    public final void A(int i4, int i5) {
        L(K(), 24, new c(12));
    }

    @Override // U.L
    public final void B(I i4) {
        p072r0.B b5;
        L((!(i4 instanceof C0175j) || (b5 = ((C0175j) i4).f4248r) == null) ? G() : I(b5), 10, new c(2));
    }

    @Override // p072r0.H
    public final void C(int i4, p072r0.B b5, g gVar) {
        a aVarJ = J(i4, b5);
        L(aVarJ, 1004, new b(aVarJ, gVar));
    }

    @Override // U.L
    public final void D(U.D d) {
        L(G(), 14, new d(4));
    }

    @Override // U.L
    public final void E(K k4) {
        L(G(), 13, new d(7));
    }

    @Override // U.L
    public final void F(boolean z4) {
        L(G(), 7, new a(27));
    }

    public final a G() {
        return I((p072r0.B) this.d.d);
    }

    public final a H(T t4, int i4, p072r0.B b5) {
        p072r0.B b6 = t4.p() ? null : b5;
        this.f4422a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z4 = t4.equals(((E) this.g).s()) && i4 == ((E) this.g).o();
        long jZ = 0;
        if (b6 == null || !b6.b()) {
            if (z4) {
                E e5 = (E) this.g;
                e5.N();
                jZ = e5.l(e5.f3991i0);
            } else if (!t4.p()) {
                jZ = G.Z(t4.m(i4, this.f4424c, 0L).f2112l);
            }
        } else if (z4 && ((E) this.g).m() == b6.f8059b && ((E) this.g).n() == b6.f8060c) {
            jZ = ((E) this.g).q();
        }
        p072r0.B b7 = (p072r0.B) this.d.d;
        T tS = ((E) this.g).s();
        int iO = ((E) this.g).o();
        long jQ = ((E) this.g).q();
        E e6 = (E) this.g;
        e6.N();
        return new a(jElapsedRealtime, t4, i4, b6, jZ, tS, iO, b7, jQ, G.Z(e6.f3991i0.f4211r));
    }

    public final a I(p072r0.B b5) {
        this.g.getClass();
        T t4 = b5 == null ? null : (T) ((f0) this.d.f4419c).get(b5);
        if (b5 != null && t4 != null) {
            return H(t4, t4.g(b5.f8058a, this.f4423b).f2098c, b5);
        }
        int iO = ((E) this.g).o();
        T tS = ((E) this.g).s();
        if (iO >= tS.o()) {
            tS = T.f2116a;
        }
        return H(tS, iO, null);
    }

    public final a J(int i4, p072r0.B b5) {
        this.g.getClass();
        if (b5 != null) {
            return ((T) ((f0) this.d.f4419c).get(b5)) != null ? I(b5) : H(T.f2116a, i4, b5);
        }
        T tS = ((E) this.g).s();
        if (i4 >= tS.o()) {
            tS = T.f2116a;
        }
        return H(tS, i4, null);
    }

    public final a K() {
        return I((p072r0.B) this.d.f4421f);
    }

    public final void L(a aVar, int i4, k kVar) {
        this.f4425e.put(i4, aVar);
        this.f4426f.e(i4, kVar);
    }

    public final void M(E e5, Looper looper) {
        p000a.a.u(this.g == null || ((p091v2.I) this.d.f4418b).isEmpty());
        e5.getClass();
        this.g = e5;
        this.f4427h = this.f4422a.a(looper, null);
        n nVar = this.f4426f;
        b bVar = new b(this, e5);
        nVar.getClass();
        B b5 = this.f4422a;
        p000a.a.u(b5 != null);
        this.f4426f = new n(nVar.d, looper, looper.getThread(), b5, bVar, nVar.f2782i);
    }

    @Override // U.L
    public final void a(e0 e0Var) {
        a aVarK = K();
        L(aVarK, 25, new C0188x(aVarK, e0Var));
    }

    @Override // U.L
    public final void b(int i4) {
        L(G(), 6, new a(29));
    }

    @Override // U.L
    public final void c(int i4) {
        N n = this.g;
        n.getClass();
        e eVar = this.d;
        eVar.d = e.d(n, (p091v2.I) eVar.f4418b, (p072r0.B) eVar.f4420e, (Q) eVar.f4417a);
        eVar.i(((E) n).s());
        L(G(), 0, new a(21));
    }

    @Override // p072r0.H
    public final void e(int i4, p072r0.B b5, C0332t c0332t, g gVar, IOException iOException, boolean z4) {
        a aVarJ = J(i4, b5);
        L(aVarJ, 1003, new E0.a(aVarJ, c0332t, gVar, iOException, z4));
    }

    @Override // p072r0.H
    public final void f(int i4, p072r0.B b5, C0332t c0332t, g gVar) {
        L(J(i4, b5), 1001, new c(22));
    }

    @Override // U.L
    public final void g(int i4) {
        L(G(), 8, new c(29));
    }

    @Override // p072r0.H
    public final void h(int i4, p072r0.B b5, g gVar) {
        L(J(i4, b5), 1005, new d(0));
    }

    @Override // U.L
    public final void i(J j4) {
        L(G(), 12, new c(17));
    }

    @Override // U.L
    public final void j(boolean z4) {
        L(G(), 3, new d(5));
    }

    @Override // U.L
    public final void k(boolean z4) {
        L(K(), 23, new d(2));
    }

    @Override // U.L
    public final void l(List list) {
        L(G(), 27, new c(5));
    }

    @Override // U.L
    public final void m(a0 a0Var) {
        L(G(), 2, new c(26));
    }

    @Override // U.L
    public final void n(int i4, boolean z4) {
        L(G(), -1, new a(24));
    }

    @Override // p072r0.H
    public final void o(int i4, p072r0.B b5, C0332t c0332t, g gVar) {
        L(J(i4, b5), 1002, new c(20));
    }

    @Override // U.L
    public final void p(int i4, boolean z4) {
        L(G(), 5, new c(3));
    }

    @Override // U.L
    public final void q(float f3) {
        L(K(), 22, new c(16));
    }

    @Override // U.L
    public final void r(I i4) {
        p072r0.B b5;
        a aVarG = (!(i4 instanceof C0175j) || (b5 = ((C0175j) i4).f4248r) == null) ? G() : I(b5);
        L(aVarG, 10, new E0.a(aVarG, (Object) i4, 16));
    }

    @Override // U.L
    public final void s(A a4, int i4) {
        L(G(), 1, new a(22));
    }

    @Override // U.L
    public final void t(int i4) {
        L(K(), 21, new c(25));
    }

    @Override // U.L
    public final void u(int i4) {
        L(G(), 4, new c(7));
    }

    @Override // U.L
    public final void v(c cVar) {
        L(G(), 27, new d(3));
    }

    @Override // U.L
    public final void w(int i4, M m4, M m5) {
        if (i4 == 1) {
            this.f4428i = false;
        }
        N n = this.g;
        n.getClass();
        e eVar = this.d;
        eVar.d = e.d(n, (p091v2.I) eVar.f4418b, (p072r0.B) eVar.f4420e, (Q) eVar.f4417a);
        a aVarG = G();
        L(aVarG, 11, new C0185u(aVarG, i4, m4, m5));
    }

    @Override // U.L
    public final void x(F f3) {
        L(G(), 28, new a(26));
    }

    @Override // p072r0.H
    public final void y(int i4, p072r0.B b5, C0332t c0332t, g gVar, int i5) {
        L(J(i4, b5), 1000, new c(13));
    }

    @Override // U.L
    public final void z(C0079d c0079d) {
        L(K(), 20, new a(25));
    }

    @Override // U.L
    public final void d() {
    }
}
