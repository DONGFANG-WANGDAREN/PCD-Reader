package X;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f2801c = new t(-1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2803b;

    static {
        new t(0, 0);
        G.G(0);
        G.G(1);
    }

    public t(int i4, int i5) {
        p000a.a.i((i4 == -1 || i4 >= 0) && (i5 == -1 || i5 >= 0));
        this.f2802a = i4;
        this.f2803b = i5;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f2802a == tVar.f2802a && this.f2803b == tVar.f2803b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f2802a;
        return ((i4 >>> 16) | (i4 << 16)) ^ this.f2803b;
    }

    public final String toString() {
        return this.f2802a + "x" + this.f2803b;
    }
}
