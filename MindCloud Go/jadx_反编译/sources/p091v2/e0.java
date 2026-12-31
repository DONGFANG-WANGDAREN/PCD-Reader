package p091v2;

import java.util.Objects;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends I {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final transient Object[] f8957m;
    public final transient int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final transient int f8958o;

    public e0(Object[] objArr, int i4, int i5) {
        this.f8957m = objArr;
        this.n = i4;
        this.f8958o = i5;
    }

    @Override // p091v2.D
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a.o(i4, this.f8958o);
        Object obj = this.f8957m[(i4 * 2) + this.n];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8958o;
    }
}
