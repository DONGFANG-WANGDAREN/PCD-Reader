package p075r3;

import d4.a;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8340a;

    public k(boolean z4) {
        this.f8340a = z4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.m(d.h(Boolean.valueOf(this.f8340a)), d.h(Boolean.valueOf(((k) obj).f8340a)));
    }

    public final int hashCode() {
        return d.h(Boolean.valueOf(this.f8340a)).hashCode();
    }

    public final String toString() {
        return "IsPlayingStateEvent(isPlaying=" + this.f8340a + ")";
    }
}
