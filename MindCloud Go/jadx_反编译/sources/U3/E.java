package U3;

/* JADX INFO: loaded from: classes.dex */
public final class E implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2344a;

    public E(boolean z4) {
        this.f2344a = z4;
    }

    @Override // U3.L
    public final boolean a() {
        return this.f2344a;
    }

    @Override // U3.L
    public final Y d() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f2344a ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
