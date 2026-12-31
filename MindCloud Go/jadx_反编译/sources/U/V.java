package U;

import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f2121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p091v2.I f2122b;

    static {
        X.G.G(0);
        X.G.G(1);
    }

    public V(U u, int i4) {
        p091v2.a0 a0VarN = p091v2.I.n(Integer.valueOf(i4));
        if (!a0VarN.isEmpty() && (((Integer) Collections.min(a0VarN)).intValue() < 0 || ((Integer) Collections.max(a0VarN)).intValue() >= u.f2117a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f2121a = u;
        this.f2122b = p091v2.I.j(a0VarN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && V.class == obj.getClass()) {
            V v4 = (V) obj;
            if (this.f2121a.equals(v4.f2121a) && this.f2122b.equals(v4.f2122b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f2122b.hashCode() * 31) + this.f2121a.hashCode();
    }
}
