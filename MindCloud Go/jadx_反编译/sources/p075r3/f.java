package p075r3;

import d4.a;
import java.util.List;
import java.util.Map;
import p100x3.h;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f8323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f8324c;
    public final String d;

    public f(String str, q qVar, Map map, String str2) {
        this.f8322a = str;
        this.f8323b = qVar;
        this.f8324c = map;
        this.d = str2;
    }

    public final List a() {
        return h.o(this.f8322a, this.f8323b, this.f8324c, this.d);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.m(a(), ((f) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "CreationOptions(uri=" + this.f8322a + ", formatHint=" + this.f8323b + ", httpHeaders=" + this.f8324c + ", userAgent=" + this.d + ")";
    }
}
