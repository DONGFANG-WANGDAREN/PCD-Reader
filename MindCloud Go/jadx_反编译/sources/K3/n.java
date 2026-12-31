package K3;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends c implements R3.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f896q;

    public n(Object obj, Class cls, String str, String str2, int i4) {
        super(obj, cls, str, str2, (i4 & 1) == 1);
        this.f896q = false;
    }

    public final R3.a d() {
        if (this.f896q) {
            return this;
        }
        R3.a aVar = this.f885k;
        if (aVar != null) {
            return aVar;
        }
        R3.a aVarB = b();
        this.f885k = aVarB;
        return aVarB;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            return c().equals(nVar.c()) && this.n.equals(nVar.n) && this.f888o.equals(nVar.f888o) && i.a(this.f886l, nVar.f886l);
        }
        if (obj instanceof R3.d) {
            return obj.equals(d());
        }
        return false;
    }

    public final int hashCode() {
        return this.f888o.hashCode() + ((this.n.hashCode() + (c().hashCode() * 31)) * 31);
    }

    public final String toString() {
        R3.a aVarD = d();
        return aVarD != this ? aVarD.toString() : p066q.a.f(new StringBuilder("property "), this.n, " (Kotlin reflection is not available)");
    }
}
