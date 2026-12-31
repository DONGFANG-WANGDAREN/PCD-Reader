package S0;

import X.G;
import p104z0.x;
import p104z0.z;

/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1798c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f1800f;
    public final long[] g;

    public j(long j4, int i4, long j5, int i5, long j6, long[] jArr) {
        this.f1796a = j4;
        this.f1797b = i4;
        this.f1798c = j5;
        this.d = i5;
        this.f1799e = j6;
        this.g = jArr;
        this.f1800f = j6 != -1 ? j4 + j6 : -1L;
    }

    @Override // S0.h
    public final long a(long j4) {
        long j5 = j4 - this.f1796a;
        if (!d() || j5 <= this.f1797b) {
            return 0L;
        }
        long[] jArr = this.g;
        jArr.getClass();
        double d = (j5 * 256.0d) / this.f1799e;
        int iF = G.f(jArr, (long) d, true);
        long j6 = this.f1798c;
        long j7 = (((long) iF) * j6) / 100;
        long j8 = jArr[iF];
        int i4 = iF + 1;
        long j9 = (j6 * ((long) i4)) / 100;
        long j10 = iF == 99 ? 256L : jArr[i4];
        return Math.round((j8 == j10 ? 0.0d : (d - j8) / (j10 - j8)) * (j9 - j7)) + j7;
    }

    @Override // S0.h
    public final long b() {
        return this.f1800f;
    }

    @Override // p104z0.y
    public final boolean d() {
        return this.g != null;
    }

    @Override // p104z0.y
    public final x e(long j4) {
        double d;
        double d5;
        boolean zD = d();
        int i4 = this.f1797b;
        long j5 = this.f1796a;
        if (!zD) {
            z zVar = new z(0L, j5 + ((long) i4));
            return new x(zVar, zVar);
        }
        long jK = G.k(j4, 0L, this.f1798c);
        double d6 = (jK * 100.0d) / this.f1798c;
        double d7 = 0.0d;
        if (d6 <= 0.0d) {
            d = 256.0d;
        } else if (d6 >= 100.0d) {
            d = 256.0d;
            d7 = 256.0d;
        } else {
            int i5 = (int) d6;
            long[] jArr = this.g;
            jArr.getClass();
            double d8 = jArr[i5];
            if (i5 == 99) {
                d = 256.0d;
                d5 = 256.0d;
            } else {
                d = 256.0d;
                d5 = jArr[i5 + 1];
            }
            d7 = ((d5 - d8) * (d6 - ((double) i5))) + d8;
        }
        long j6 = this.f1799e;
        z zVar2 = new z(jK, j5 + G.k(Math.round((d7 / d) * j6), i4, j6 - 1));
        return new x(zVar2, zVar2);
    }

    @Override // S0.h
    public final int f() {
        return this.d;
    }

    @Override // p104z0.y
    public final long g() {
        return this.f1798c;
    }
}
