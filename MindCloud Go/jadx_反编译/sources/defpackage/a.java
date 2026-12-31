package defpackage;

import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f3316a;

    public a(Boolean bool) {
        this.f3316a = bool;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return d4.a.n(d.h(this.f3316a), d.h(((a) obj).f3316a));
    }

    public final int hashCode() {
        return d.h(this.f3316a).hashCode();
    }

    public final String toString() {
        return "IsEnabledMessage(enabled=" + this.f3316a + ")";
    }
}
