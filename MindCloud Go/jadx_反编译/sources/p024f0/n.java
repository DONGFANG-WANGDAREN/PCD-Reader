package p024f0;

import X.G;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends s {
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f5298f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f5299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f5300i;

    public n(j jVar, long j4, long j5, long j6, long j7, List list, long j8, long j9, long j10) {
        super(jVar, j4, j5);
        this.d = j6;
        this.f5297e = j7;
        this.f5298f = list;
        this.f5300i = j8;
        this.g = j9;
        this.f5299h = j10;
    }

    public final long b(long j4, long j5) {
        long jD = d(j4);
        return jD != -1 ? jD : (int) (f((j5 - this.f5299h) + this.f5300i, j4) - c(j4, j5));
    }

    public final long c(long j4, long j5) {
        long jD = d(j4);
        long j6 = this.d;
        if (jD == -1) {
            long j7 = this.g;
            if (j7 != -9223372036854775807L) {
                return Math.max(j6, f((j5 - this.f5299h) - j7, j4));
            }
        }
        return j6;
    }

    public abstract long d(long j4);

    public final long e(long j4, long j5) {
        long j6 = this.f5309b;
        long j7 = this.d;
        List list = this.f5298f;
        if (list != null) {
            return (((q) list.get((int) (j4 - j7))).f5306b * 1000000) / j6;
        }
        long jD = d(j5);
        return (jD == -1 || j4 != (j7 + jD) - 1) ? (this.f5297e * 1000000) / j6 : j5 - g(j4);
    }

    public final long f(long j4, long j5) {
        long jD = d(j5);
        long j6 = this.d;
        if (jD != 0) {
            if (this.f5298f != null) {
                long j7 = (jD + j6) - 1;
                long j8 = j6;
                while (j8 <= j7) {
                    long j9 = ((j7 - j8) / 2) + j8;
                    long jG = g(j9);
                    if (jG < j4) {
                        j8 = j9 + 1;
                    } else {
                        if (jG <= j4) {
                            return j9;
                        }
                        j7 = j9 - 1;
                    }
                }
                return j8 == j6 ? j8 : j7;
            }
            long j10 = (j4 / ((this.f5297e * 1000000) / this.f5309b)) + j6;
            if (j10 >= j6) {
                return jD == -1 ? j10 : Math.min(j10, (j6 + jD) - 1);
            }
        }
        return j6;
    }

    public final long g(long j4) {
        long j5 = this.d;
        List list = this.f5298f;
        long j6 = list != null ? ((q) list.get((int) (j4 - j5))).f5305a - this.f5310c : (j4 - j5) * this.f5297e;
        String str = G.f2730a;
        return G.U(j6, 1000000L, this.f5309b, RoundingMode.DOWN);
    }

    public abstract j h(k kVar, long j4);

    public boolean i() {
        return this.f5298f != null;
    }
}
