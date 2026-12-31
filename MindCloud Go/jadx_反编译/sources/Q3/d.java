package Q3;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class d implements Iterable, L3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f1416k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f1417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f1418m;

    public d(long j4, long j5, long j6) {
        if (j6 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j6 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.f1416k = j4;
        if (j6 > 0) {
            if (j4 < j5) {
                long j7 = j5 % j6;
                long j8 = j4 % j6;
                long j9 = ((j7 < 0 ? j7 + j6 : j7) - (j8 < 0 ? j8 + j6 : j8)) % j6;
                j5 -= j9 < 0 ? j9 + j6 : j9;
            }
        } else {
            if (j6 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (j4 > j5) {
                long j10 = -j6;
                long j11 = j4 % j10;
                long j12 = j5 % j10;
                long j13 = ((j11 < 0 ? j11 + j10 : j11) - (j12 < 0 ? j12 + j10 : j12)) % j10;
                j5 += j13 < 0 ? j13 + j10 : j13;
            }
        }
        this.f1417l = j5;
        this.f1418m = j6;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        return this.f1416k == dVar.f1416k && this.f1417l == dVar.f1417l && this.f1418m == dVar.f1418m;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j4 = 31;
        long j5 = this.f1416k;
        long j6 = this.f1417l;
        long j7 = (((j5 ^ (j5 >>> 32)) * j4) + (j6 ^ (j6 >>> 32))) * j4;
        long j8 = this.f1418m;
        return (int) (j7 + (j8 ^ (j8 >>> 32)));
    }

    public boolean isEmpty() {
        long j4 = this.f1418m;
        long j5 = this.f1417l;
        long j6 = this.f1416k;
        if (j4 > 0) {
            return j6 > j5;
        }
        return j6 < j5;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e(this.f1416k, this.f1417l, this.f1418m);
    }

    public String toString() {
        StringBuilder sb;
        long j4 = this.f1418m;
        long j5 = this.f1417l;
        long j6 = this.f1416k;
        if (j4 > 0) {
            sb = new StringBuilder();
            sb.append(j6);
            sb.append("..");
            sb.append(j5);
            sb.append(" step ");
            sb.append(j4);
        } else {
            sb = new StringBuilder();
            sb.append(j6);
            sb.append(" downTo ");
            sb.append(j5);
            sb.append(" step ");
            sb.append(-j4);
        }
        return sb.toString();
    }
}
