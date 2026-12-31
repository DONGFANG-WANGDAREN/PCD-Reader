package p058o0;

import A2.j;
import U.H;
import X.G;
import X.r;
import X.s;
import p000a.a;
import p053n0.C0288i;
import p053n0.C0290k;
import p091v2.f0;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class f implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0290k f7723k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f7724l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public F f7725m;
    public long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7726o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7727p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f7728q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f7729r;

    public f(C0290k c0290k) {
        this.f7723k = c0290k;
        try {
            this.f7724l = e(c0290k.d);
            this.n = -9223372036854775807L;
            this.f7726o = -1;
            this.f7727p = 0;
            this.f7728q = 0L;
            this.f7729r = -9223372036854775807L;
        } catch (H e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public static int e(f0 f0Var) throws H {
        String str = (String) f0Var.get("config");
        int i4 = 0;
        i4 = 0;
        if (str != null && str.length() % 2 == 0) {
            byte[] bArrT = G.t(str);
            r rVar = new r(bArrT, bArrT.length);
            int i5 = rVar.i(1);
            if (i5 != 0) {
                throw new H(j.i(i5, "unsupported audio mux version: "), null, true, 0);
            }
            a.h("Only supports allStreamsSameTimeFraming.", rVar.i(1) == 1);
            int i6 = rVar.i(6);
            a.h("Only suppors one program.", rVar.i(4) == 0);
            a.h("Only suppors one layer.", rVar.i(3) == 0);
            i4 = i6;
        }
        return i4 + 1;
    }

    @Override // p058o0.i
    public final void a(long j4, long j5) {
        this.n = j4;
        this.f7727p = 0;
        this.f7728q = j5;
    }

    @Override // p058o0.i
    public final void b(q qVar, int i4) {
        F fU = qVar.u(i4, 2);
        this.f7725m = fU;
        String str = G.f2730a;
        fU.a(this.f7723k.f7434c);
    }

    @Override // p058o0.i
    public final void c(long j4) {
        a.u(this.n == -9223372036854775807L);
        this.n = j4;
    }

    @Override // p058o0.i
    public final void d(s sVar, long j4, int i4, boolean z4) {
        this.f7725m.getClass();
        int iA = C0288i.a(this.f7726o);
        if (this.f7727p > 0 && iA < i4) {
            F f3 = this.f7725m;
            f3.getClass();
            f3.g(this.f7729r, 1, this.f7727p, 0, null);
            this.f7727p = 0;
            this.f7729r = -9223372036854775807L;
        }
        for (int i5 = 0; i5 < this.f7724l; i5++) {
            int i6 = 0;
            while (sVar.f2799b < sVar.f2800c) {
                int iZ = sVar.z();
                i6 += iZ;
                if (iZ != 255) {
                    break;
                }
            }
            this.f7725m.e(i6, sVar);
            this.f7727p += i6;
        }
        this.f7729r = a.g0(this.f7728q, this.f7723k.f7433b, j4, this.n);
        if (z4) {
            F f5 = this.f7725m;
            f5.getClass();
            f5.g(this.f7729r, 1, this.f7727p, 0, null);
            this.f7727p = 0;
            this.f7729r = -9223372036854775807L;
        }
        this.f7726o = i4;
    }
}
