package p006b0;

import T2.d;
import U.C0090o;
import U.C0091p;
import U.T;
import p000a.a;
import p001a0.f;
import p011c0.m;
import p072r0.B;
import p072r0.c0;
import p086u0.p;

/* JADX INFO: renamed from: b0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0166a implements h0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public B f4137A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public p f4138B;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4140l;
    public l0 n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4142o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public m f4143p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public X.B f4144q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4145r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c0 f4146s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0091p[] f4147t;
    public long u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f4148v;
    public boolean x;
    public boolean y;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f4139k = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f4141m = new d(27, false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f4149w = Long.MIN_VALUE;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public T f4150z = T.f2116a;

    public AbstractC0166a(int i4) {
        this.f4140l = i4;
    }

    public static int f(int i4, int i5, int i6, int i7) {
        return i4 | i5 | i6 | 128 | i7;
    }

    public static boolean n(int i4, boolean z4) {
        int i5 = i4 & 7;
        if (i5 != 4) {
            return z4 && i5 == 3;
        }
        return true;
    }

    public final void A(C0091p[] c0091pArr, c0 c0Var, long j4, long j5, B b5) {
        a.u(!this.x);
        this.f4146s = c0Var;
        this.f4137A = b5;
        if (this.f4149w == Long.MIN_VALUE) {
            this.f4149w = j4;
        }
        this.f4147t = c0091pArr;
        this.u = j5;
        w(c0091pArr, j4, j5, b5);
    }

    public final void B(long j4, boolean z4, boolean z5) {
        this.x = false;
        this.f4148v = j4;
        this.f4149w = j4;
        if (!z5) {
            c0 c0Var = this.f4146s;
            c0Var.getClass();
            z5 = c0Var.o(j4 - this.u) != 0;
        }
        r(j4, z4, z5);
    }

    public abstract int D(C0091p c0091p);

    public int E() {
        return 0;
    }

    public boolean F(long j4) {
        return false;
    }

    public final C0175j g(Exception exc, C0091p c0091p, boolean z4, int i4) {
        int iD;
        if (c0091p == null || this.y) {
            iD = 4;
        } else {
            this.y = true;
            try {
                iD = D(c0091p) & 7;
                this.y = false;
            } catch (C0175j unused) {
                this.y = false;
                iD = 4;
            } catch (Throwable th) {
                this.y = false;
                throw th;
            }
        }
        return new C0175j(1, exc, i4, k(), this.f4142o, c0091p, c0091p == null ? 4 : iD, this.f4137A, z4);
    }

    public long i(long j4, long j5) {
        if (this.f4145r == 1) {
            return (o() || m()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public Q j() {
        return null;
    }

    public abstract String k();

    public final boolean l() {
        return this.f4149w == Long.MIN_VALUE;
    }

    public abstract boolean m();

    public abstract boolean o();

    public abstract void p();

    public abstract void r(long j4, boolean z4, boolean z5);

    public final int y(d dVar, f fVar, int i4) {
        c0 c0Var = this.f4146s;
        c0Var.getClass();
        int iF = c0Var.f(dVar, fVar, i4);
        if (iF == -4) {
            if (fVar.d(4)) {
                this.f4149w = Long.MIN_VALUE;
                return this.x ? -4 : -3;
            }
            long j4 = fVar.f3328q + this.u;
            fVar.f3328q = j4;
            this.f4149w = Math.max(this.f4149w, j4);
            return iF;
        }
        if (iF == -5) {
            C0091p c0091p = (C0091p) dVar.f2006m;
            c0091p.getClass();
            long j5 = c0091p.f2270s;
            if (j5 != Long.MAX_VALUE) {
                C0090o c0090oA = c0091p.a();
                c0090oA.f2234r = j5 + this.u;
                dVar.f2006m = new C0091p(c0090oA);
            }
        }
        return iF;
    }

    public abstract void z(long j4, long j5);

    public void h() {
    }

    public void s() {
    }

    public void t() {
    }

    public void u() {
    }

    public void v() {
    }

    public void x() {
    }

    public void C(float f3, float f5) {
    }

    @Override // p006b0.h0
    public void b(int i4, Object obj) {
    }

    public void q(boolean z4, boolean z5) {
    }

    public void w(C0091p[] c0091pArr, long j4, long j5, B b5) {
    }
}
