package p091v2;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends M {
    public final transient f0 n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final transient Object[] f8949o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final transient int f8950p;

    public c0(f0 f0Var, Object[] objArr, int i4) {
        this.n = f0Var;
        this.f8949o = objArr;
        this.f8950p = i4;
    }

    @Override // p091v2.D
    public final int b(int i4, Object[] objArr) {
        return a().b(i4, objArr);
    }

    @Override // p091v2.D, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.n.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p091v2.D
    public final boolean f() {
        return true;
    }

    @Override // p091v2.D
    /* JADX INFO: renamed from: g */
    public final p0 iterator() {
        return a().listIterator(0);
    }

    @Override // p091v2.M
    public final I k() {
        return new b0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f8950p;
    }
}
