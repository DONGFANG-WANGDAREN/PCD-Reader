package I0;

import U.E;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public final class b implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f563c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f564e;

    public b(long j4, long j5, long j6, long j7, long j8) {
        this.f561a = j4;
        this.f562b = j5;
        this.f563c = j6;
        this.d = j7;
        this.f564e = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f561a == bVar.f561a && this.f562b == bVar.f562b && this.f563c == bVar.f563c && this.d == bVar.d && this.f564e == bVar.f564e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return d.g(this.f564e) + ((d.g(this.d) + ((d.g(this.f563c) + ((d.g(this.f562b) + ((d.g(this.f561a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f561a + ", photoSize=" + this.f562b + ", photoPresentationTimestampUs=" + this.f563c + ", videoStartPosition=" + this.d + ", videoSize=" + this.f564e;
    }
}
