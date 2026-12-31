package X;

/* JADX INFO: loaded from: classes.dex */
public final class A extends IllegalStateException {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2721k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2722l;

    /* JADX WARN: Illegal instructions before constructor call */
    public A(int i4, int i5) {
        String strJ;
        if (i4 == 0) {
            strJ = A2.j.j("Player stuck buffering and not loading for ", i5, " ms");
        } else if (i4 == 1) {
            strJ = A2.j.j("Player stuck buffering with no progress for ", i5, " ms");
        } else if (i4 == 2) {
            strJ = A2.j.j("Player stuck playing with no progress for ", i5, " ms");
        } else if (i4 == 3) {
            strJ = A2.j.j("Player stuck playing without ending for ", i5, " ms");
        } else {
            if (i4 != 4) {
                throw new IllegalStateException();
            }
            strJ = A2.j.j("Player stuck suppressed for ", i5, " ms");
        }
        super(strJ);
        this.f2721k = i4;
        this.f2722l = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || A.class != obj.getClass()) {
            return false;
        }
        A a4 = (A) obj;
        return this.f2721k == a4.f2721k && this.f2722l == a4.f2722l;
    }

    public final int hashCode() {
        return ((527 + this.f2721k) * 31) + this.f2722l;
    }
}
