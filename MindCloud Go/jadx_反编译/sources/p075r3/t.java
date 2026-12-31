package p075r3;

import d4.a;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public final class t extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f8357a;

    public t(o oVar) {
        this.f8357a = oVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.m(d.h(this.f8357a), d.h(((t) obj).f8357a));
    }

    public final int hashCode() {
        return d.h(this.f8357a).hashCode();
    }

    public final String toString() {
        return "PlaybackStateChangeEvent(state=" + this.f8357a + ")";
    }
}
