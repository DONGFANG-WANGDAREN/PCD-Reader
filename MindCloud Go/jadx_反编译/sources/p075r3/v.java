package p075r3;

import d4.a;
import java.util.List;
import p100x3.h;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8360b;

    public v(long j4, long j5) {
        this.f8359a = j4;
        this.f8360b = j5;
    }

    public final List a() {
        return h.o(Long.valueOf(this.f8359a), Long.valueOf(this.f8360b));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.m(a(), ((v) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "TexturePlayerIds(playerId=" + this.f8359a + ", textureId=" + this.f8360b + ")";
    }
}
