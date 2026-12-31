package T0;

import X.G;

/* JADX INFO: loaded from: classes.dex */
public final class d implements U0.g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1847k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f1848l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f1849m;
    public Object n;

    public d(long j4, int i4) {
        p000a.a.u(((v0.a) this.f1849m) == null);
        this.f1847k = j4;
        this.f1848l = j4 + ((long) i4);
    }

    @Override // U0.g
    public p104z0.y f() {
        p000a.a.u(this.f1847k != -1);
        return new B0.b((p104z0.s) this.f1849m, this.f1847k, 1);
    }

    @Override // U0.g
    public long j(p104z0.p pVar) {
        long j4 = this.f1848l;
        if (j4 < 0) {
            return -1L;
        }
        long j5 = -(j4 + 2);
        this.f1848l = -1L;
        return j5;
    }

    @Override // U0.g
    public void n(long j4) {
        long[] jArr = (long[]) ((p053n0.n) this.n).f7454k;
        this.f1848l = jArr[G.f(jArr, j4, true)];
    }

    public d(String str, byte[] bArr, long j4, long j5) {
        this.f1849m = str;
        this.n = bArr;
        this.f1847k = j4;
        this.f1848l = j5;
    }
}
