package U;

/* JADX INFO: renamed from: U.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0094t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2279a;

    static {
        new C0094t(new C0093s());
        X.G.G(0);
        X.G.G(1);
        X.G.G(2);
        X.G.G(3);
        X.G.G(4);
        X.G.G(5);
        X.G.G(6);
        X.G.G(7);
    }

    public C0094t(C0093s c0093s) {
        String str = X.G.f2730a;
        this.f2279a = c0093s.f2278a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0094t)) {
            return false;
        }
        C0094t c0094t = (C0094t) obj;
        c0094t.getClass();
        return this.f2279a == c0094t.f2279a;
    }

    public final int hashCode() {
        long j4 = this.f2279a;
        return ((((int) 0) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 923521;
    }
}
