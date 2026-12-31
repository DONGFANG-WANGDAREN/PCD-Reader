package p075r3;

import d4.a;
import java.util.List;
import p100x3.h;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8356b;

    public s(long j4, long j5) {
        this.f8355a = j4;
        this.f8356b = j5;
    }

    public final List a() {
        return h.o(Long.valueOf(this.f8355a), Long.valueOf(this.f8356b));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.m(a(), ((s) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "PlaybackState(playPosition=" + this.f8355a + ", bufferPosition=" + this.f8356b + ")";
    }
}
