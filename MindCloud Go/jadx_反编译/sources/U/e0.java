package U;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    public static final e0 d = new e0(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2182c;

    static {
        X.G.G(0);
        X.G.G(1);
        X.G.G(3);
    }

    public e0(int i4, int i5) {
        this(1.0f, i4, i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            if (this.f2180a == e0Var.f2180a && this.f2181b == e0Var.f2181b && this.f2182c == e0Var.f2182c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f2182c) + ((((217 + this.f2180a) * 31) + this.f2181b) * 31);
    }

    public e0(float f3, int i4, int i5) {
        this.f2180a = i4;
        this.f2181b = i5;
        this.f2182c = f3;
    }
}
