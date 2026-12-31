package p072r0;

import U.C0091p;
import X.G;
import p006b0.P;
import p006b0.o0;
import p086u0.r;

/* JADX INFO: renamed from: r0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0317d implements InterfaceC0338z, InterfaceC0337y {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC0338z f8214k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InterfaceC0337y f8215l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0316c[] f8216m = new C0316c[0];
    public long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f8217o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f8218p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f8219q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0320g f8220r;

    public C0317d(InterfaceC0338z interfaceC0338z, boolean z4, long j4, long j5) {
        this.f8214k = interfaceC0338z;
        this.n = z4 ? j4 : -9223372036854775807L;
        this.f8217o = -9223372036854775807L;
        this.f8218p = j4;
        this.f8219q = j5;
    }

    public final boolean a() {
        return this.n != -9223372036854775807L;
    }

    @Override // p072r0.InterfaceC0338z
    public final long b(long j4, o0 o0Var) {
        long j5 = this.f8218p;
        if (j4 == j5) {
            return j5;
        }
        long jK = G.k(o0Var.f4294a, 0L, j4 - j5);
        long j6 = o0Var.f4295b;
        long j7 = this.f8219q;
        long jK2 = G.k(j6, 0L, j7 == Long.MIN_VALUE ? Long.MAX_VALUE : j7 - j4);
        if (jK != o0Var.f4294a || jK2 != o0Var.f4295b) {
            o0Var = new o0(jK, jK2);
        }
        return this.f8214k.b(j4, o0Var);
    }

    @Override // p072r0.e0
    public final boolean c() {
        return this.f8214k.c();
    }

    @Override // p072r0.InterfaceC0337y
    public final void e(InterfaceC0338z interfaceC0338z) {
        if (this.f8220r != null) {
            return;
        }
        InterfaceC0337y interfaceC0337y = this.f8215l;
        interfaceC0337y.getClass();
        interfaceC0337y.e(this);
    }

    @Override // p072r0.e0
    public final long i() {
        long jI = this.f8214k.i();
        if (jI != Long.MIN_VALUE) {
            long j4 = this.f8219q;
            if (j4 == Long.MIN_VALUE || jI < j4) {
                return jI;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p072r0.InterfaceC0338z
    public final long j() {
        if (a()) {
            long j4 = this.n;
            this.n = -9223372036854775807L;
            this.f8217o = j4;
            long j5 = j();
            return j5 != -9223372036854775807L ? j5 : j4;
        }
        long j6 = this.f8214k.j();
        if (j6 != -9223372036854775807L) {
            long j7 = this.f8218p;
            long j8 = this.f8219q;
            long jMax = Math.max(j6, j7);
            if (j8 != Long.MIN_VALUE) {
                jMax = Math.min(jMax, j8);
            }
            if (jMax != this.f8217o) {
                this.f8217o = jMax;
                return jMax;
            }
        }
        return -9223372036854775807L;
    }

    @Override // p072r0.InterfaceC0338z
    public final k0 l() {
        return this.f8214k.l();
    }

    @Override // p072r0.InterfaceC0338z
    public final void m(InterfaceC0337y interfaceC0337y, long j4) {
        this.f8215l = interfaceC0337y;
        this.f8214k.m(this, j4);
    }

    @Override // p072r0.InterfaceC0338z
    public final long n(r[] rVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j4) {
        long j5;
        this.f8216m = new C0316c[c0VarArr.length];
        c0[] c0VarArr2 = new c0[c0VarArr.length];
        for (int i4 = 0; i4 < c0VarArr.length; i4++) {
            C0316c[] c0316cArr = this.f8216m;
            C0316c c0316c = (C0316c) c0VarArr[i4];
            c0316cArr[i4] = c0316c;
            c0VarArr2[i4] = c0316c != null ? c0316c.f8211k : null;
        }
        long jN = this.f8214k.n(rVarArr, zArr, c0VarArr2, zArr2, j4);
        long j6 = this.f8219q;
        long jMax = Math.max(jN, j4);
        if (j6 != Long.MIN_VALUE) {
            jMax = Math.min(jMax, j6);
        }
        if (a()) {
            if (jN >= j4) {
                if (jN != 0) {
                    int length = rVarArr.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 < length) {
                            r rVar = rVarArr[i5];
                            if (rVar != null) {
                                C0091p c0091pK = rVar.k();
                                if (!U.G.a(c0091pK.n, c0091pK.f2263k)) {
                                }
                            }
                            i5++;
                        }
                    }
                }
                j5 = -9223372036854775807L;
            }
            j5 = jMax;
        } else {
            j5 = -9223372036854775807L;
        }
        this.n = j5;
        for (int i6 = 0; i6 < c0VarArr.length; i6++) {
            c0 c0Var = c0VarArr2[i6];
            if (c0Var == null) {
                this.f8216m[i6] = null;
            } else {
                C0316c[] c0316cArr2 = this.f8216m;
                C0316c c0316c2 = c0316cArr2[i6];
                if (c0316c2 == null || c0316c2.f8211k != c0Var) {
                    c0316cArr2[i6] = new C0316c(this, c0Var);
                }
            }
            c0VarArr[i6] = this.f8216m[i6];
        }
        return jMax;
    }

    @Override // p072r0.d0
    public final void p(e0 e0Var) {
        InterfaceC0337y interfaceC0337y = this.f8215l;
        interfaceC0337y.getClass();
        interfaceC0337y.p(this);
    }

    @Override // p072r0.e0
    public final long q() {
        long jQ = this.f8214k.q();
        if (jQ != Long.MIN_VALUE) {
            long j4 = this.f8219q;
            if (j4 == Long.MIN_VALUE || jQ < j4) {
                return jQ;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p072r0.InterfaceC0338z
    public final void r() throws C0320g {
        C0320g c0320g = this.f8220r;
        if (c0320g != null) {
            throw c0320g;
        }
        this.f8214k.r();
    }

    @Override // p072r0.e0
    public final boolean s(P p2) {
        return this.f8214k.s(p2);
    }

    @Override // p072r0.InterfaceC0338z
    public final long t(long j4) {
        this.n = -9223372036854775807L;
        for (C0316c c0316c : this.f8216m) {
            if (c0316c != null) {
                c0316c.f8212l = false;
            }
        }
        long jT = this.f8214k.t(j4);
        long j5 = this.f8218p;
        long j6 = this.f8219q;
        long jMax = Math.max(jT, j5);
        return j6 != Long.MIN_VALUE ? Math.min(jMax, j6) : jMax;
    }

    @Override // p072r0.InterfaceC0338z
    public final void v(long j4) {
        this.f8214k.v(j4);
    }

    @Override // p072r0.e0
    public final void x(long j4) {
        this.f8214k.x(j4);
    }
}
