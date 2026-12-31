package p075r3;

import d4.a;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8354a;

    public r(long j4) {
        this.f8354a = j4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.m(d.h(Long.valueOf(this.f8354a)), d.h(Long.valueOf(((r) obj).f8354a)));
    }

    public final int hashCode() {
        return d.h(Long.valueOf(this.f8354a)).hashCode();
    }

    public final String toString() {
        return "PlatformVideoViewCreationParams(playerId=" + this.f8354a + ")";
    }
}
