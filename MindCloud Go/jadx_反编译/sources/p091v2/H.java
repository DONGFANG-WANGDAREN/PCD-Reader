package p091v2;

import java.util.Iterator;
import java.util.ListIterator;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class H extends I {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final transient int f8910m;
    public final transient int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ I f8911o;

    public H(I i4, int i5, int i6) {
        this.f8911o = i4;
        this.f8910m = i5;
        this.n = i6;
    }

    @Override // p091v2.D
    public final Object[] c() {
        return this.f8911o.c();
    }

    @Override // p091v2.D
    public final int d() {
        return this.f8911o.e() + this.f8910m + this.n;
    }

    @Override // p091v2.D
    public final int e() {
        return this.f8911o.e() + this.f8910m;
    }

    @Override // p091v2.D
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a.o(i4, this.n);
        return this.f8911o.get(i4 + this.f8910m);
    }

    @Override // p091v2.I, p091v2.D, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // p091v2.I, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p091v2.I, java.util.List
    /* JADX INFO: renamed from: q */
    public final I subList(int i4, int i5) {
        a.s(i4, i5, this.n);
        int i6 = this.f8910m;
        return this.f8911o.subList(i4 + i6, i5 + i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }

    @Override // p091v2.I, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i4) {
        return listIterator(i4);
    }
}
