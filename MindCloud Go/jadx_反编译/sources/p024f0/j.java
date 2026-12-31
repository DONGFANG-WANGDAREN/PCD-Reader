package p024f0;

import X.AbstractC0126a;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5289c;
    public int d;

    public j(long j4, long j5, String str) {
        this.f5289c = str == null ? "" : str;
        this.f5287a = j4;
        this.f5288b = j5;
    }

    public final j a(j jVar, String str) {
        j jVar2;
        long j4;
        String strP = AbstractC0126a.p(str, this.f5289c);
        if (jVar != null) {
            long j5 = jVar.f5288b;
            if (strP.equals(AbstractC0126a.p(str, jVar.f5289c))) {
                long j6 = this.f5288b;
                if (j6 != -1) {
                    j4 = j5;
                    long j7 = this.f5287a;
                    jVar2 = null;
                    if (j7 + j6 == jVar.f5287a) {
                        return new j(j7, j4 != -1 ? j6 + j4 : -1L, strP);
                    }
                } else {
                    jVar2 = null;
                    j4 = j5;
                }
                if (j4 == -1) {
                    return jVar2;
                }
                long j8 = jVar.f5287a;
                if (j8 + j4 == this.f5287a) {
                    return new j(j8, j6 != -1 ? j4 + j6 : -1L, strP);
                }
                return jVar2;
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (this.f5287a == jVar.f5287a && this.f5288b == jVar.f5288b && this.f5289c.equals(jVar.f5289c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.d == 0) {
            this.d = this.f5289c.hashCode() + ((((527 + ((int) this.f5287a)) * 31) + ((int) this.f5288b)) * 31);
        }
        return this.d;
    }

    public final String toString() {
        return "RangedUri(referenceUri=" + this.f5289c + ", start=" + this.f5287a + ", length=" + this.f5288b + ")";
    }
}
