package p104z0;

import X.G;

/* JADX INFO: renamed from: z0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0397g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9339c;
    public long d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9341f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9342h;

    public C0397g(long j4, long j5, long j6, long j7, long j8, long j9) {
        this.f9337a = j4;
        this.f9338b = j5;
        this.f9340e = j6;
        this.f9341f = j7;
        this.g = j8;
        this.f9339c = j9;
        this.f9342h = a(j5, 0L, j6, j7, j8, j9);
    }

    public static long a(long j4, long j5, long j6, long j7, long j8, long j9) {
        if (j7 + 1 >= j8 || j5 + 1 >= j6) {
            return j7;
        }
        long j10 = (long) ((j4 - j5) * ((j8 - j7) / (j6 - j5)));
        return G.k(((j10 + j7) - j9) - (j10 / 20), j7, j8 - 1);
    }
}
