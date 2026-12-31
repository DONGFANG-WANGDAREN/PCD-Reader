package p075r3;

import d4.a;
import java.util.List;
import p100x3.h;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8339c;
    public final long d;

    public j(long j4, long j5, long j6, long j7) {
        this.f8337a = j4;
        this.f8338b = j5;
        this.f8339c = j6;
        this.d = j7;
    }

    public final List a() {
        return h.o(Long.valueOf(this.f8337a), Long.valueOf(this.f8338b), Long.valueOf(this.f8339c), Long.valueOf(this.d));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.m(a(), ((j) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "InitializationEvent(duration=" + this.f8337a + ", width=" + this.f8338b + ", height=" + this.f8339c + ", rotationCorrection=" + this.d + ")";
    }
}
