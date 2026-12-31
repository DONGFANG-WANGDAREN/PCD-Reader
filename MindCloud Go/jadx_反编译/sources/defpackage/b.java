package defpackage;

import d4.a;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f3942a;

    public b(Boolean bool) {
        this.f3942a = bool;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.n(d.h(this.f3942a), d.h(((b) obj).f3942a));
    }

    public final int hashCode() {
        return d.h(this.f3942a).hashCode();
    }

    public final String toString() {
        return "ToggleMessage(enable=" + this.f3942a + ")";
    }
}
