package p065p3;

import d4.a;
import java.util.List;
import p100x3.h;

/* JADX INFO: renamed from: p3.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0307g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7892b;

    public C0307g(String str, boolean z4) {
        this.f7891a = str;
        this.f7892b = z4;
    }

    public final List a() {
        return h.o(this.f7891a, Boolean.valueOf(this.f7892b));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0307g)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.l(a(), ((C0307g) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "SharedPreferencesPigeonOptions(fileName=" + this.f7891a + ", useDataStore=" + this.f7892b + ")";
    }
}
