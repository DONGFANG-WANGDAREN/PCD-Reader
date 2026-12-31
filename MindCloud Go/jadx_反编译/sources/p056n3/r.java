package p056n3;

import k2.a;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f7638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Double f7639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7640c;

    public r(Double d, Double d5, long j4) {
        this.f7638a = d;
        this.f7639b = d5;
        this.f7640c = j4;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(r.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        r rVar = (r) obj;
        return a.k(this.f7638a, rVar.f7638a) && a.k(this.f7639b, rVar.f7639b) && a.k(Long.valueOf(this.f7640c), Long.valueOf(rVar.f7640c));
    }

    public final int hashCode() {
        return a.l(Long.valueOf(this.f7640c)) + ((a.l(this.f7639b) + ((a.l(this.f7638a) + (r.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ImageSelectionOptions(maxWidth=" + this.f7638a + ", maxHeight=" + this.f7639b + ", quality=" + this.f7640c + ")";
    }
}
