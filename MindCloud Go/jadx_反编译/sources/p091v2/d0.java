package p091v2;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends M {
    public final transient f0 n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final transient e0 f8954o;

    public d0(f0 f0Var, e0 e0Var) {
        this.n = f0Var;
        this.f8954o = e0Var;
    }

    @Override // p091v2.M, p091v2.D
    public final I a() {
        return this.f8954o;
    }

    @Override // p091v2.D
    public final int b(int i4, Object[] objArr) {
        return this.f8954o.b(i4, objArr);
    }

    @Override // p091v2.D, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.n.get(obj) != null;
    }

    @Override // p091v2.D
    public final boolean f() {
        return true;
    }

    @Override // p091v2.D
    /* JADX INFO: renamed from: g */
    public final p0 iterator() {
        return this.f8954o.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.n.f8965p;
    }
}
