package p072r0;

import p006b0.O;
import p006b0.P;
import p006b0.o0;
import p086u0.r;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements InterfaceC0338z, InterfaceC0337y {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC0338z f8250k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f8251l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public InterfaceC0337y f8252m;

    public i0(InterfaceC0338z interfaceC0338z, long j4) {
        this.f8250k = interfaceC0338z;
        this.f8251l = j4;
    }

    @Override // p072r0.InterfaceC0338z
    public final long b(long j4, o0 o0Var) {
        long j5 = this.f8251l;
        return this.f8250k.b(j4 - j5, o0Var) + j5;
    }

    @Override // p072r0.e0
    public final boolean c() {
        return this.f8250k.c();
    }

    @Override // p072r0.InterfaceC0337y
    public final void e(InterfaceC0338z interfaceC0338z) {
        InterfaceC0337y interfaceC0337y = this.f8252m;
        interfaceC0337y.getClass();
        interfaceC0337y.e(this);
    }

    @Override // p072r0.e0
    public final long i() {
        long jI = this.f8250k.i();
        if (jI == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jI + this.f8251l;
    }

    @Override // p072r0.InterfaceC0338z
    public final long j() {
        long j4 = this.f8250k.j();
        if (j4 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j4 + this.f8251l;
    }

    @Override // p072r0.InterfaceC0338z
    public final k0 l() {
        return this.f8250k.l();
    }

    @Override // p072r0.InterfaceC0338z
    public final void m(InterfaceC0337y interfaceC0337y, long j4) {
        this.f8252m = interfaceC0337y;
        this.f8250k.m(this, j4 - this.f8251l);
    }

    @Override // p072r0.InterfaceC0338z
    public final long n(r[] rVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j4) {
        c0[] c0VarArr2 = new c0[c0VarArr.length];
        int i4 = 0;
        while (true) {
            c0 c0Var = null;
            if (i4 >= c0VarArr.length) {
                break;
            }
            h0 h0Var = (h0) c0VarArr[i4];
            if (h0Var != null) {
                c0Var = h0Var.f8246k;
            }
            c0VarArr2[i4] = c0Var;
            i4++;
        }
        InterfaceC0338z interfaceC0338z = this.f8250k;
        long j5 = this.f8251l;
        long jN = interfaceC0338z.n(rVarArr, zArr, c0VarArr2, zArr2, j4 - j5);
        for (int i5 = 0; i5 < c0VarArr.length; i5++) {
            c0 c0Var2 = c0VarArr2[i5];
            if (c0Var2 == null) {
                c0VarArr[i5] = null;
            } else {
                c0 c0Var3 = c0VarArr[i5];
                if (c0Var3 == null || ((h0) c0Var3).f8246k != c0Var2) {
                    c0VarArr[i5] = new h0(c0Var2, j5);
                }
            }
        }
        return jN + j5;
    }

    @Override // p072r0.d0
    public final void p(e0 e0Var) {
        InterfaceC0337y interfaceC0337y = this.f8252m;
        interfaceC0337y.getClass();
        interfaceC0337y.p(this);
    }

    @Override // p072r0.e0
    public final long q() {
        long jQ = this.f8250k.q();
        if (jQ == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jQ + this.f8251l;
    }

    @Override // p072r0.InterfaceC0338z
    public final void r() {
        this.f8250k.r();
    }

    @Override // p072r0.e0
    public final boolean s(P p2) {
        O o4 = new O();
        long j4 = p2.f4086a;
        o4.f4084b = p2.f4087b;
        o4.f4085c = p2.f4088c;
        o4.f4083a = j4 - this.f8251l;
        return this.f8250k.s(new P(o4));
    }

    @Override // p072r0.InterfaceC0338z
    public final long t(long j4) {
        long j5 = this.f8251l;
        return this.f8250k.t(j4 - j5) + j5;
    }

    @Override // p072r0.InterfaceC0338z
    public final void v(long j4) {
        this.f8250k.v(j4 - this.f8251l);
    }

    @Override // p072r0.e0
    public final void x(long j4) {
        this.f8250k.x(j4 - this.f8251l);
    }
}
