package I0;

import U.E;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public final class c implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f565a;

    public c(long j4) {
        this.f565a = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && c.class == obj.getClass() && this.f565a == ((c) obj).f565a;
    }

    public final int hashCode() {
        return d.g(this.f565a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.f565a;
    }
}
