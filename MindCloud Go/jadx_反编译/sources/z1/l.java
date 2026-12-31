package z1;

import E.h0;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p095w1.b f9429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f9430b;

    public l(p095w1.b bVar, h0 h0Var) {
        K3.i.e(h0Var, "_windowInsetsCompat");
        this.f9429a = bVar;
        this.f9430b = h0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!l.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        K3.i.c(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        l lVar = (l) obj;
        return K3.i.a(this.f9429a, lVar.f9429a) && K3.i.a(this.f9430b, lVar.f9430b);
    }

    public final int hashCode() {
        return this.f9430b.hashCode() + (this.f9429a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f9429a + ", windowInsetsCompat=" + this.f9430b + ')';
    }
}
