package T0;

import U.C0091p;
import X.G;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f1872a;
    public A d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f1875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1876f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1878i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0091p f1879j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1882m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f1873b = new z();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X.s f1874c = new X.s();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final X.s f1880k = new X.s(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final X.s f1881l = new X.s();

    public n(F f3, A a4, k kVar, C0091p c0091p) {
        this.f1872a = f3;
        this.d = a4;
        this.f1875e = kVar;
        this.f1879j = c0091p;
        this.d = a4;
        this.f1875e = kVar;
        f3.a(c0091p);
        e();
    }

    public final int a() {
        int i4;
        if (this.f1882m) {
            i4 = this.f1873b.f1985j[this.f1876f] ? 1 : 0;
        } else {
            i4 = this.d.g[this.f1876f];
        }
        return b() != null ? i4 | 1073741824 : i4;
    }

    public final y b() {
        if (this.f1882m) {
            z zVar = this.f1873b;
            k kVar = zVar.f1978a;
            String str = G.f2730a;
            int i4 = kVar.f1865a;
            y yVar = zVar.f1988m;
            if (yVar == null) {
                y[] yVarArr = this.d.f1827a.f1973l;
                yVar = yVarArr == null ? null : yVarArr[i4];
            }
            if (yVar != null && yVar.f1974a) {
                return yVar;
            }
        }
        return null;
    }

    public final boolean c() {
        this.f1876f++;
        if (!this.f1882m) {
            return false;
        }
        int i4 = this.g + 1;
        this.g = i4;
        int[] iArr = this.f1873b.g;
        int i5 = this.f1877h;
        if (i4 != iArr[i5]) {
            return true;
        }
        this.f1877h = i5 + 1;
        this.g = 0;
        return false;
    }

    public final int d(int i4, int i5) {
        X.s sVar;
        y yVarB = b();
        if (yVarB == null) {
            return 0;
        }
        int length = yVarB.d;
        z zVar = this.f1873b;
        if (length != 0) {
            sVar = zVar.n;
        } else {
            byte[] bArr = yVarB.f1977e;
            String str = G.f2730a;
            int length2 = bArr.length;
            X.s sVar2 = this.f1881l;
            sVar2.K(bArr, length2);
            length = bArr.length;
            sVar = sVar2;
        }
        boolean z4 = zVar.f1986k && zVar.f1987l[this.f1876f];
        boolean z5 = z4 || i5 != 0;
        X.s sVar3 = this.f1880k;
        sVar3.f2798a[0] = (byte) ((z5 ? 128 : 0) | length);
        sVar3.M(0);
        F f3 = this.f1872a;
        f3.c(sVar3, 1, 1);
        f3.c(sVar, length, 1);
        if (!z5) {
            return length + 1;
        }
        X.s sVar4 = this.f1874c;
        if (!z4) {
            sVar4.J(8);
            byte[] bArr2 = sVar4.f2798a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = (byte) 0;
            bArr2[3] = (byte) (i5 & 255);
            bArr2[4] = (byte) ((i4 >> 24) & 255);
            bArr2[5] = (byte) ((i4 >> 16) & 255);
            bArr2[6] = (byte) ((i4 >> 8) & 255);
            bArr2[7] = (byte) (i4 & 255);
            f3.c(sVar4, 8, 1);
            return length + 9;
        }
        X.s sVar5 = zVar.n;
        int iG = sVar5.G();
        sVar5.N(-2);
        int i6 = (iG * 6) + 2;
        if (i5 != 0) {
            sVar4.J(i6);
            byte[] bArr3 = sVar4.f2798a;
            sVar5.k(bArr3, 0, i6);
            int i7 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i5;
            bArr3[2] = (byte) ((i7 >> 8) & 255);
            bArr3[3] = (byte) (i7 & 255);
        } else {
            sVar4 = sVar5;
        }
        f3.c(sVar4, i6, 1);
        return length + 1 + i6;
    }

    public final void e() {
        z zVar = this.f1873b;
        zVar.d = 0;
        zVar.f1990p = 0L;
        zVar.f1991q = false;
        zVar.f1986k = false;
        zVar.f1989o = false;
        zVar.f1988m = null;
        this.f1876f = 0;
        this.f1877h = 0;
        this.g = 0;
        this.f1878i = 0;
        this.f1882m = false;
    }
}
