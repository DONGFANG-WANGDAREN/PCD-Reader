package p058o0;

import X.G;
import X.r;
import X.s;
import java.math.RoundingMode;
import p053n0.C0290k;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0290k f7681k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f7682l = new r();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f7683m;
    public final int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f7684o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f7685p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f7686q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public F f7687r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f7688s;

    public a(C0290k c0290k) {
        this.f7681k = c0290k;
        this.f7683m = c0290k.f7433b;
        String str = (String) c0290k.d.get("mode");
        str.getClass();
        if (k2.a.p(str, "AAC-hbr")) {
            this.n = 13;
            this.f7684o = 3;
        } else {
            if (!k2.a.p(str, "AAC-lbr")) {
                throw new UnsupportedOperationException("AAC mode not supported");
            }
            this.n = 6;
            this.f7684o = 2;
        }
        this.f7685p = this.f7684o + this.n;
    }

    @Override // p058o0.i
    public final void a(long j4, long j5) {
        this.f7686q = j4;
        this.f7688s = j5;
    }

    @Override // p058o0.i
    public final void b(q qVar, int i4) {
        F fU = qVar.u(i4, 1);
        this.f7687r = fU;
        fU.a(this.f7681k.f7434c);
    }

    @Override // p058o0.i
    public final void c(long j4) {
        this.f7686q = j4;
    }

    @Override // p058o0.i
    public final void d(s sVar, long j4, int i4, boolean z4) {
        this.f7687r.getClass();
        short sW = sVar.w();
        int i5 = sW / this.f7685p;
        long jG0 = p000a.a.g0(this.f7688s, this.f7683m, j4, this.f7686q);
        r rVar = this.f7682l;
        rVar.o(sVar);
        int i6 = this.f7684o;
        int i7 = this.n;
        if (i5 == 1) {
            int i8 = rVar.i(i7);
            rVar.t(i6);
            this.f7687r.e(sVar.a(), sVar);
            if (z4) {
                this.f7687r.g(jG0, 1, i8, 0, null);
                return;
            }
            return;
        }
        sVar.N((sW + 7) / 8);
        long jU = jG0;
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = rVar.i(i7);
            rVar.t(i6);
            this.f7687r.e(i10, sVar);
            this.f7687r.g(jU, 1, i10, 0, null);
            jU += G.U(i5, 1000000L, this.f7683m, RoundingMode.DOWN);
        }
    }
}
