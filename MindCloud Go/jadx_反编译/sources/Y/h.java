package Y;

import U.E;

/* JADX INFO: loaded from: classes.dex */
public final class h implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3029c;

    public h(long j4, long j5, long j6) {
        this.f3027a = j4;
        this.f3028b = j5;
        this.f3029c = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f3027a == hVar.f3027a && this.f3028b == hVar.f3028b && this.f3029c == hVar.f3029c;
    }

    public final int hashCode() {
        return p092v3.d.g(this.f3029c) + ((p092v3.d.g(this.f3028b) + ((p092v3.d.g(this.f3027a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.f3027a + ", modification time=" + this.f3028b + ", timescale=" + this.f3029c;
    }
}
