package p058o0;

import X.G;
import X.r;
import X.s;
import p000a.a;
import p053n0.C0290k;
import p104z0.AbstractC0392b;
import p104z0.C0393c;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0290k f7689k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public F f7691m;
    public int n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f7693p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f7694q;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f7690l = new r();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f7692o = -9223372036854775807L;

    public b(C0290k c0290k) {
        this.f7689k = c0290k;
    }

    @Override // p058o0.i
    public final void a(long j4, long j5) {
        this.f7692o = j4;
        this.f7694q = j5;
    }

    @Override // p058o0.i
    public final void b(q qVar, int i4) {
        F fU = qVar.u(i4, 1);
        this.f7691m = fU;
        fU.a(this.f7689k.f7434c);
    }

    @Override // p058o0.i
    public final void c(long j4) {
        a.u(this.f7692o == -9223372036854775807L);
        this.f7692o = j4;
    }

    @Override // p058o0.i
    public final void d(s sVar, long j4, int i4, boolean z4) {
        int iZ = sVar.z() & 3;
        int iZ2 = sVar.z() & 255;
        long jG0 = a.g0(this.f7694q, this.f7689k.f7433b, j4, this.f7692o);
        if (iZ != 0) {
            if (iZ == 1 || iZ == 2) {
                int i5 = this.n;
                if (i5 > 0) {
                    F f3 = this.f7691m;
                    String str = G.f2730a;
                    f3.g(this.f7693p, 1, i5, 0, null);
                    this.n = 0;
                }
            } else if (iZ != 3) {
                throw new IllegalArgumentException(String.valueOf(iZ));
            }
            int iA = sVar.a();
            F f5 = this.f7691m;
            f5.getClass();
            f5.e(iA, sVar);
            int i6 = this.n + iA;
            this.n = i6;
            this.f7693p = jG0;
            if (z4 && iZ == 3) {
                F f6 = this.f7691m;
                String str2 = G.f2730a;
                f6.g(jG0, 1, i6, 0, null);
                this.n = 0;
                return;
            }
            return;
        }
        int i7 = this.n;
        if (i7 > 0) {
            F f7 = this.f7691m;
            String str3 = G.f2730a;
            f7.g(this.f7693p, 1, i7, 0, null);
            this.n = 0;
        }
        if (iZ2 == 1) {
            int iA2 = sVar.a();
            F f8 = this.f7691m;
            f8.getClass();
            f8.e(iA2, sVar);
            F f9 = this.f7691m;
            String str4 = G.f2730a;
            f9.g(jG0, 1, iA2, 0, null);
            return;
        }
        byte[] bArr = sVar.f2798a;
        r rVar = this.f7690l;
        rVar.getClass();
        rVar.p(bArr, bArr.length);
        rVar.u(2);
        long j5 = jG0;
        for (int i8 = 0; i8 < iZ2; i8++) {
            C0393c c0393cQ = AbstractC0392b.q(rVar);
            int i9 = c0393cQ.d;
            F f10 = this.f7691m;
            f10.getClass();
            f10.e(i9, sVar);
            F f11 = this.f7691m;
            String str5 = G.f2730a;
            f11.g(j5, 1, c0393cQ.d, 0, null);
            j5 += ((long) (c0393cQ.f9315e / c0393cQ.f9313b)) * 1000000;
            rVar.u(i9);
        }
    }
}
