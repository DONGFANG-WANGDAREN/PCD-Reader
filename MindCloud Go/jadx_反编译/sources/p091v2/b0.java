package p091v2;

import java.util.AbstractMap;
import java.util.Objects;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends I {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c0 f8945m;

    public b0(c0 c0Var) {
        this.f8945m = c0Var;
    }

    @Override // p091v2.D
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        c0 c0Var = this.f8945m;
        a.o(i4, c0Var.f8950p);
        Object[] objArr = c0Var.f8949o;
        int i5 = i4 * 2;
        Object obj = objArr[i5];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i5 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8945m.f8950p;
    }
}
