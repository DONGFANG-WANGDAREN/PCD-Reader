package h1;

import T0.h;
import U.C0090o;
import U.C0091p;
import U.G;
import U.H;
import java.math.RoundingMode;
import p104z0.F;
import p104z0.p;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f5946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f5947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f5948c;
    public final C0091p d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5950f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5951h;

    public c(q qVar, F f3, h hVar, String str, int i4) throws H {
        this.f5946a = qVar;
        this.f5947b = f3;
        this.f5948c = hVar;
        int i5 = hVar.f1856a;
        int i6 = hVar.f1857b;
        int i7 = (hVar.d * i5) / 8;
        int i8 = hVar.f1858c;
        if (i8 != i7) {
            throw H.a(null, "Expected block size: " + i7 + "; got: " + i8);
        }
        int i9 = i6 * i7;
        int i10 = i9 * 8;
        int iMax = Math.max(i7, i9 / 10);
        this.f5949e = iMax;
        C0090o c0090o = new C0090o();
        c0090o.f2229l = G.n("audio/wav");
        c0090o.f2230m = G.n(str);
        c0090o.f2225h = i10;
        c0090o.f2226i = i10;
        c0090o.n = iMax;
        c0090o.f2211E = i5;
        c0090o.f2212F = i6;
        c0090o.f2213G = i4;
        this.d = new C0091p(c0090o);
    }

    @Override // h1.b
    public final void a(long j4, int i4) {
        g gVar = new g(this.f5948c, 1, i4, j4);
        this.f5946a.o(gVar);
        C0091p c0091p = this.d;
        F f3 = this.f5947b;
        f3.a(c0091p);
        f3.f(gVar.f5964e);
    }

    @Override // h1.b
    public final void b(long j4) {
        this.f5950f = j4;
        this.g = 0;
        this.f5951h = 0L;
    }

    @Override // h1.b
    public final boolean c(p pVar, long j4) {
        int i4;
        int i5;
        long j5 = j4;
        while (j5 > 0 && (i4 = this.g) < (i5 = this.f5949e)) {
            int iB = this.f5947b.b(pVar, (int) Math.min(i5 - i4, j5), true);
            if (iB == -1) {
                j5 = 0;
            } else {
                this.g += iB;
                j5 -= (long) iB;
            }
        }
        h hVar = this.f5948c;
        int i6 = hVar.f1858c;
        int i7 = this.g / i6;
        if (i7 > 0) {
            long j6 = this.f5950f;
            long j7 = this.f5951h;
            long j8 = hVar.f1857b;
            String str = X.G.f2730a;
            long jU = j6 + X.G.U(j7, 1000000L, j8, RoundingMode.DOWN);
            int i8 = i7 * i6;
            int i9 = this.g - i8;
            this.f5947b.g(jU, 1, i8, i9, null);
            this.f5951h += (long) i7;
            this.g = i9;
        }
        return j5 <= 0;
    }
}
