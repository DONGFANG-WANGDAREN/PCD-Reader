package p017d2;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4963b;

    public g(Object obj, String str) {
        this.f4962a = obj;
        this.f4963b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f4962a == gVar.f4962a && this.f4963b.equals(gVar.f4963b);
    }

    public final int hashCode() {
        return this.f4963b.hashCode() + (System.identityHashCode(this.f4962a) * 31);
    }
}
