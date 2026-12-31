package z1;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p095w1.b f9409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f9411c;

    public c(p095w1.b bVar, b bVar2, b bVar3) {
        int i4 = bVar.f9048b;
        this.f9409a = bVar;
        this.f9410b = bVar2;
        this.f9411c = bVar3;
        int i5 = bVar.f9049c;
        int i6 = bVar.f9047a;
        if (i5 - i6 == 0 && bVar.d - i4 == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (i6 != 0 && i4 != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        K3.i.c(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        c cVar = (c) obj;
        return K3.i.a(this.f9409a, cVar.f9409a) && K3.i.a(this.f9410b, cVar.f9410b) && K3.i.a(this.f9411c, cVar.f9411c);
    }

    public final int hashCode() {
        return this.f9411c.hashCode() + ((this.f9410b.hashCode() + (this.f9409a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return c.class.getSimpleName() + " { " + this.f9409a + ", type=" + this.f9410b + ", state=" + this.f9411c + " }";
    }
}
