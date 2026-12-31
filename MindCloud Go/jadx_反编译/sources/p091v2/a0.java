package p091v2;

import java.util.Objects;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends I {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a0 f8942o = new a0(0, new Object[0]);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final transient Object[] f8943m;
    public final transient int n;

    public a0(int i4, Object[] objArr) {
        this.f8943m = objArr;
        this.n = i4;
    }

    @Override // p091v2.I, p091v2.D
    public final int b(int i4, Object[] objArr) {
        Object[] objArr2 = this.f8943m;
        int i5 = this.n;
        System.arraycopy(objArr2, 0, objArr, i4, i5);
        return i4 + i5;
    }

    @Override // p091v2.D
    public final Object[] c() {
        return this.f8943m;
    }

    @Override // p091v2.D
    public final int d() {
        return this.n;
    }

    @Override // p091v2.D
    public final int e() {
        return 0;
    }

    @Override // p091v2.D
    public final boolean f() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a.o(i4, this.n);
        Object obj = this.f8943m[i4];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
