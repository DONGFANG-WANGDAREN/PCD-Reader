package Q3;

/* JADX INFO: loaded from: classes.dex */
public final class f extends d {
    public static final f n = new f(1, 0);

    public f(long j4, long j5) {
        super(j4, j5, 1L);
    }

    @Override // Q3.d
    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (isEmpty() && ((f) obj).isEmpty()) {
            return true;
        }
        f fVar = (f) obj;
        return this.f1416k == fVar.f1416k && this.f1417l == fVar.f1417l;
    }

    @Override // Q3.d
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j4 = this.f1416k;
        long j5 = ((long) 31) * (j4 ^ (j4 >>> 32));
        long j6 = this.f1417l;
        return (int) (j5 + (j6 ^ (j6 >>> 32)));
    }

    @Override // Q3.d
    public final boolean isEmpty() {
        return this.f1416k > this.f1417l;
    }

    @Override // Q3.d
    public final String toString() {
        return this.f1416k + ".." + this.f1417l;
    }
}
