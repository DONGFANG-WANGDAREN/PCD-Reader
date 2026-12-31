package T0;

import X.G;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f1827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f1829c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f1831f;
    public final int[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f1832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f1833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1834j;

    public A(x xVar, long[] jArr, int[] iArr, int i4, long[] jArr2, int[] iArr2, int[] iArr3, boolean z4, long j4, int i5) {
        p000a.a.i(iArr.length == jArr2.length);
        p000a.a.i(jArr.length == jArr2.length);
        p000a.a.i(iArr2.length == jArr2.length);
        this.f1827a = xVar;
        this.f1829c = jArr;
        this.d = iArr;
        this.f1830e = i4;
        this.f1831f = jArr2;
        this.g = iArr2;
        this.f1832h = iArr3;
        this.f1834j = z4;
        this.f1833i = j4;
        this.f1828b = i5;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j4) {
        boolean z4 = this.f1834j;
        int i4 = 0;
        long[] jArr = this.f1831f;
        if (z4) {
            return G.f(jArr, j4, false);
        }
        int[] iArr = this.f1832h;
        int length = iArr.length - 1;
        int i5 = -1;
        while (i4 <= length) {
            int i6 = ((length - i4) / 2) + i4;
            if (jArr[iArr[i6]] <= j4) {
                i4 = i6 + 1;
                i5 = i6;
            } else {
                length = i6 - 1;
            }
        }
        if (i5 == -1) {
            return -1;
        }
        long j5 = jArr[iArr[i5]];
        if (j5 == j4) {
            while (i5 > 0 && jArr[iArr[i5 - 1]] == j5) {
                i5--;
            }
        }
        return iArr[i5];
    }

    public final int b(long j4) {
        boolean z4 = this.f1834j;
        long[] jArr = this.f1831f;
        if (z4) {
            return G.b(jArr, j4, true);
        }
        int[] iArr = this.f1832h;
        int length = iArr.length - 1;
        int i4 = 0;
        int i5 = -1;
        while (i4 <= length) {
            int i6 = ((length - i4) / 2) + i4;
            if (jArr[iArr[i6]] >= j4) {
                length = i6 - 1;
                i5 = i6;
            } else {
                i4 = i6 + 1;
            }
        }
        if (i5 == -1) {
            return -1;
        }
        long j5 = jArr[iArr[i5]];
        if (j5 == j4) {
            while (i5 < iArr.length - 1) {
                int i7 = i5 + 1;
                if (jArr[iArr[i7]] != j5) {
                    break;
                }
                i5 = i7;
            }
        }
        return iArr[i5];
    }
}
