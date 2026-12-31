package p006b0;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l0 f4262c = new l0(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4264b;

    public l0(int i4, boolean z4) {
        this.f4263a = i4;
        this.f4264b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l0.class != obj.getClass()) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return this.f4263a == l0Var.f4263a && this.f4264b == l0Var.f4264b;
    }

    public final int hashCode() {
        return (this.f4263a << 1) + (this.f4264b ? 1 : 0);
    }
}
