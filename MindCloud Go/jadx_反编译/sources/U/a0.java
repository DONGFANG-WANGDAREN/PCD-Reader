package U;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f2170b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p091v2.I f2171a;

    static {
        p091v2.G g = p091v2.I.f8912l;
        f2170b = new a0(p091v2.a0.f8942o);
        X.G.G(0);
    }

    public a0(p091v2.a0 a0Var) {
        this.f2171a = p091v2.I.j(a0Var);
    }

    public final boolean a(int i4) {
        int i5 = 0;
        while (true) {
            p091v2.I i6 = this.f2171a;
            if (i5 >= i6.size()) {
                return false;
            }
            Z z4 = (Z) i6.get(i5);
            for (boolean z5 : z4.f2163e) {
                if (z5) {
                    if (z4.f2161b.f2119c != i4) {
                        break;
                    }
                    return true;
                }
            }
            i5++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a0.class != obj.getClass()) {
            return false;
        }
        return this.f2171a.equals(((a0) obj).f2171a);
    }

    public final int hashCode() {
        return this.f2171a.hashCode();
    }
}
