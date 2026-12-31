package U0;

import X.G;
import java.io.EOFException;
import java.io.IOException;
import p104z0.p;
import p104z0.y;

/* JADX INFO: loaded from: classes.dex */
public final class b implements g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f2294k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f2295l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f2296m;
    public final i n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2297o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f2298p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f2299q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f2300r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f2301s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f2302t;
    public long u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f2303v;

    public b(i iVar, long j4, long j5, long j6, long j7, boolean z4) {
        p000a.a.i(j4 >= 0 && j5 > j4);
        this.n = iVar;
        this.f2295l = j4;
        this.f2296m = j5;
        if (j6 == j5 - j4 || z4) {
            this.f2298p = j7;
            this.f2297o = 4;
        } else {
            this.f2297o = 0;
        }
        this.f2294k = new f();
    }

    @Override // U0.g
    public final y f() {
        if (this.f2298p != 0) {
            return new a(this);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    @Override // U0.g
    public final long j(p pVar) throws IOException {
        long j4;
        long j5;
        long jK;
        int i4 = this.f2297o;
        long j6 = this.f2296m;
        f fVar = this.f2294k;
        if (i4 == 0) {
            j4 = 0;
            long position = pVar.getPosition();
            this.f2299q = position;
            this.f2297o = 1;
            long j7 = j6 - 65307;
            if (j7 > position) {
                return j7;
            }
        } else if (i4 != 1) {
            if (i4 == 2) {
                if (this.f2301s == this.f2302t) {
                    jK = -1;
                } else {
                    long position2 = pVar.getPosition();
                    if (fVar.b(pVar, this.f2302t)) {
                        fVar.a(pVar, false);
                        pVar.p();
                        long j8 = this.f2300r;
                        long j9 = fVar.f2313b;
                        long j10 = j8 - j9;
                        j5 = 2;
                        int i5 = fVar.d + fVar.f2315e;
                        if (0 > j10 || j10 >= 72000) {
                            if (j10 < 0) {
                                this.f2302t = position2;
                                this.f2303v = j9;
                            } else {
                                this.f2301s = pVar.getPosition() + ((long) i5);
                                this.u = fVar.f2313b;
                            }
                            long j11 = this.f2302t;
                            long j12 = this.f2301s;
                            if (j11 - j12 < 100000) {
                                this.f2302t = j12;
                                jK = j12;
                            } else {
                                long position3 = pVar.getPosition() - (((long) i5) * (j10 <= 0 ? 2L : 1L));
                                long j13 = this.f2302t;
                                long j14 = this.f2301s;
                                jK = G.k((((j13 - j14) * j10) / (this.f2303v - this.u)) + position3, j14, j13 - 1);
                            }
                        } else {
                            jK = -1;
                        }
                    } else {
                        jK = this.f2301s;
                        if (jK == position2) {
                            throw new IOException("No ogg page can be found.");
                        }
                    }
                    if (jK != -1) {
                        return jK;
                    }
                    this.f2297o = 3;
                }
                j5 = 2;
                if (jK != -1) {
                    return jK;
                }
                this.f2297o = 3;
            } else {
                if (i4 != 3) {
                    if (i4 == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                j5 = 2;
            }
            while (true) {
                fVar.b(pVar, -1L);
                fVar.a(pVar, false);
                if (fVar.f2313b > this.f2300r) {
                    pVar.p();
                    this.f2297o = 4;
                    return -(this.u + j5);
                }
                pVar.q(fVar.d + fVar.f2315e);
                this.f2301s = pVar.getPosition();
                this.u = fVar.f2313b;
            }
        } else {
            j4 = 0;
        }
        fVar.f2312a = 0;
        fVar.f2313b = j4;
        fVar.f2314c = 0;
        fVar.d = 0;
        fVar.f2315e = 0;
        if (!fVar.b(pVar, -1L)) {
            throw new EOFException();
        }
        fVar.a(pVar, false);
        pVar.q(fVar.d + fVar.f2315e);
        long j15 = fVar.f2313b;
        while ((fVar.f2312a & 4) != 4 && fVar.b(pVar, -1L) && pVar.getPosition() < j6 && fVar.a(pVar, true)) {
            try {
                pVar.q(fVar.d + fVar.f2315e);
                j15 = fVar.f2313b;
            } catch (EOFException unused) {
            }
        }
        this.f2298p = j15;
        this.f2297o = 4;
        return this.f2299q;
    }

    @Override // U0.g
    public final void n(long j4) {
        this.f2300r = G.k(j4, 0L, this.f2298p - 1);
        this.f2297o = 2;
        this.f2301s = this.f2295l;
        this.f2302t = this.f2296m;
        this.u = 0L;
        this.f2303v = this.f2298p;
    }
}
