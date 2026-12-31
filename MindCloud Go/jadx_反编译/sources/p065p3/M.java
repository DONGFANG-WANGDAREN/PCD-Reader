package p065p3;

import d4.a;
import p100x3.h;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f7880b;

    public M(String str, K k4) {
        this.f7879a = str;
        this.f7880b = k4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof M)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        M m4 = (M) obj;
        return a.l(h.o(this.f7879a, this.f7880b), h.o(m4.f7879a, m4.f7880b));
    }

    public final int hashCode() {
        return h.o(this.f7879a, this.f7880b).hashCode();
    }

    public final String toString() {
        return "StringListResult(jsonEncodedValue=" + this.f7879a + ", type=" + this.f7880b + ")";
    }
}
