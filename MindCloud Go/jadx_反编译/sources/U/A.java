package U;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0098x f2026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0097w f2027c;
    public final D d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0095u f2028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0099y f2029f;

    static {
        C0093s c0093s = new C0093s();
        p091v2.G g = p091v2.I.f8912l;
        p091v2.a0 a0Var = p091v2.a0.f8942o;
        List list = Collections.EMPTY_LIST;
        p091v2.a0 a0Var2 = p091v2.a0.f8942o;
        C0096v c0096v = new C0096v();
        C0099y c0099y = C0099y.f2292a;
        c0093s.a();
        c0096v.a();
        D d = D.f2052B;
        A2.j.m(0, 1, 2, 3, 4);
        X.G.G(5);
    }

    public A(String str, C0095u c0095u, C0098x c0098x, C0097w c0097w, D d, C0099y c0099y) {
        this.f2025a = str;
        this.f2026b = c0098x;
        this.f2027c = c0097w;
        this.d = d;
        this.f2028e = c0095u;
        this.f2029f = c0099y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a4 = (A) obj;
        return Objects.equals(this.f2025a, a4.f2025a) && this.f2028e.equals(a4.f2028e) && Objects.equals(this.f2026b, a4.f2026b) && this.f2027c.equals(a4.f2027c) && Objects.equals(this.d, a4.d) && Objects.equals(this.f2029f, a4.f2029f);
    }

    public final int hashCode() {
        int iHashCode = this.f2025a.hashCode() * 31;
        C0098x c0098x = this.f2026b;
        int iHashCode2 = (this.d.hashCode() + ((this.f2028e.hashCode() + ((this.f2027c.hashCode() + ((iHashCode + (c0098x != null ? c0098x.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
        this.f2029f.getClass();
        return iHashCode2;
    }
}
