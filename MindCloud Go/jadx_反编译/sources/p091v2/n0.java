package p091v2;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends M {
    public final transient Object n;

    public n0(Object obj) {
        obj.getClass();
        this.n = obj;
    }

    @Override // p091v2.M, p091v2.D
    public final I a() {
        return I.n(this.n);
    }

    @Override // p091v2.D
    public final int b(int i4, Object[] objArr) {
        objArr[i4] = this.n;
        return i4 + 1;
    }

    @Override // p091v2.D, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.n.equals(obj);
    }

    @Override // p091v2.D
    public final boolean f() {
        return false;
    }

    @Override // p091v2.D
    /* JADX INFO: renamed from: g */
    public final p0 iterator() {
        return new P(this.n);
    }

    @Override // p091v2.M, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.n.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.n.toString() + ']';
    }
}
