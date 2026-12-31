package p060o2;

import d4.a;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class r extends q {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final r f7788o = new r(0, new Object[0]);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final transient Object[] f7789m;
    public final transient int n;

    public r(int i4, Object[] objArr) {
        this.f7789m = objArr;
        this.n = i4;
    }

    @Override // p060o2.n
    public final Object[] a() {
        return this.f7789m;
    }

    @Override // p060o2.n
    public final int b() {
        return 0;
    }

    @Override // p060o2.n
    public final int c() {
        return this.n;
    }

    @Override // p060o2.n
    public final boolean d() {
        return false;
    }

    @Override // p060o2.q, p060o2.n
    public final int e(Object[] objArr) {
        Object[] objArr2 = this.f7789m;
        int i4 = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i4);
        return i4;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a.Z(i4, this.n);
        Object obj = this.f7789m[i4];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
