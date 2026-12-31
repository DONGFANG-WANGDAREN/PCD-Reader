package p072r0;

import C1.i;
import X.G;
import p006b0.P;
import p006b0.o0;
import p086u0.r;

/* JADX INFO: renamed from: r0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0333u implements InterfaceC0338z, InterfaceC0337y {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final B f8288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f8289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f8290m;
    public AbstractC0314a n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public InterfaceC0338z f8291o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public InterfaceC0337y f8292p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f8293q = -9223372036854775807L;

    public C0333u(B b5, i iVar, long j4) {
        this.f8288k = b5;
        this.f8290m = iVar;
        this.f8289l = j4;
    }

    public final void a(B b5) {
        long j4 = this.f8293q;
        if (j4 == -9223372036854775807L) {
            j4 = this.f8289l;
        }
        AbstractC0314a abstractC0314a = this.n;
        abstractC0314a.getClass();
        InterfaceC0338z interfaceC0338zB = abstractC0314a.b(b5, this.f8290m, j4);
        this.f8291o = interfaceC0338zB;
        if (this.f8292p != null) {
            interfaceC0338zB.m(this, j4);
        }
    }

    @Override // p072r0.InterfaceC0338z
    public final long b(long j4, o0 o0Var) {
        InterfaceC0338z interfaceC0338z = this.f8291o;
        String str = G.f2730a;
        return interfaceC0338z.b(j4, o0Var);
    }

    @Override // p072r0.e0
    public final boolean c() {
        InterfaceC0338z interfaceC0338z = this.f8291o;
        return interfaceC0338z != null && interfaceC0338z.c();
    }

    @Override // p072r0.InterfaceC0337y
    public final void e(InterfaceC0338z interfaceC0338z) {
        InterfaceC0337y interfaceC0337y = this.f8292p;
        String str = G.f2730a;
        interfaceC0337y.e(this);
    }

    @Override // p072r0.e0
    public final long i() {
        InterfaceC0338z interfaceC0338z = this.f8291o;
        String str = G.f2730a;
        return interfaceC0338z.i();
    }

    @Override // p072r0.InterfaceC0338z
    public final long j() {
        InterfaceC0338z interfaceC0338z = this.f8291o;
        String str = G.f2730a;
        return interfaceC0338z.j();
    }

    @Override // p072r0.InterfaceC0338z
    public final k0 l() {
        InterfaceC0338z interfaceC0338z = this.f8291o;
        String str = G.f2730a;
        return interfaceC0338z.l();
    }

    @Override // p072r0.InterfaceC0338z
    public final void m(InterfaceC0337y interfaceC0337y, long j4) {
        this.f8292p = interfaceC0337y;
        InterfaceC0338z interfaceC0338z = this.f8291o;
        if (interfaceC0338z != null) {
            long j5 = this.f8293q;
            if (j5 == -9223372036854775807L) {
                j5 = this.f8289l;
            }
            interfaceC0338z.m(this, j5);
        }
    }

    @Override // p072r0.InterfaceC0338z
    public final long n(r[] rVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j4) {
        long j5 = this.f8293q;
        long j6 = (j5 == -9223372036854775807L || j4 != this.f8289l) ? j4 : j5;
        this.f8293q = -9223372036854775807L;
        InterfaceC0338z interfaceC0338z = this.f8291o;
        String str = G.f2730a;
        return interfaceC0338z.n(rVarArr, zArr, c0VarArr, zArr2, j6);
    }

    @Override // p072r0.d0
    public final void p(e0 e0Var) {
        InterfaceC0337y interfaceC0337y = this.f8292p;
        String str = G.f2730a;
        interfaceC0337y.p(this);
    }

    @Override // p072r0.e0
    public final long q() {
        InterfaceC0338z interfaceC0338z = this.f8291o;
        String str = G.f2730a;
        return interfaceC0338z.q();
    }

    @Override // p072r0.InterfaceC0338z
    public final void r() {
        InterfaceC0338z interfaceC0338z = this.f8291o;
        if (interfaceC0338z != null) {
            interfaceC0338z.r();
            return;
        }
        AbstractC0314a abstractC0314a = this.n;
        if (abstractC0314a != null) {
            abstractC0314a.m();
        }
    }

    @Override // p072r0.e0
    public final boolean s(P p2) {
        InterfaceC0338z interfaceC0338z = this.f8291o;
        return interfaceC0338z != null && interfaceC0338z.s(p2);
    }

    @Override // p072r0.InterfaceC0338z
    public final long t(long j4) {
        InterfaceC0338z interfaceC0338z = this.f8291o;
        String str = G.f2730a;
        return interfaceC0338z.t(j4);
    }

    @Override // p072r0.InterfaceC0338z
    public final void v(long j4) {
        InterfaceC0338z interfaceC0338z = this.f8291o;
        String str = G.f2730a;
        interfaceC0338z.v(j4);
    }

    @Override // p072r0.e0
    public final void x(long j4) {
        InterfaceC0338z interfaceC0338z = this.f8291o;
        String str = G.f2730a;
        interfaceC0338z.x(j4);
    }
}
