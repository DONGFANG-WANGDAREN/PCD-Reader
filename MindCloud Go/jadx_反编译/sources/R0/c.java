package R0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f1496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f1497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f1498m;

    public c(long j4, long j5, long j6) {
        this.f1496k = j4;
        this.f1497l = j5;
        this.f1498m = j6;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f1496k, ((c) obj).f1496k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f1496k == cVar.f1496k && this.f1497l == cVar.f1497l && this.f1498m == cVar.f1498m;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f1496k), Long.valueOf(this.f1497l), Long.valueOf(this.f1498m));
    }
}
