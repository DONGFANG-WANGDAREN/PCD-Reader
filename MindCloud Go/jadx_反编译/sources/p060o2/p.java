package p060o2;

import d4.a;

/* JADX INFO: loaded from: classes.dex */
public final class p extends q {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final transient int f7785m;
    public final transient int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ q f7786o;

    public p(q qVar, int i4, int i5) {
        this.f7786o = qVar;
        this.f7785m = i4;
        this.n = i5;
    }

    @Override // p060o2.n
    public final Object[] a() {
        return this.f7786o.a();
    }

    @Override // p060o2.n
    public final int b() {
        return this.f7786o.b() + this.f7785m;
    }

    @Override // p060o2.n
    public final int c() {
        return this.f7786o.b() + this.f7785m + this.n;
    }

    @Override // p060o2.n
    public final boolean d() {
        return true;
    }

    @Override // p060o2.q, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final q subList(int i4, int i5) {
        a.a0(i4, i5, this.n);
        int i6 = this.f7785m;
        return this.f7786o.subList(i4 + i6, i5 + i6);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a.Z(i4, this.n);
        return this.f7786o.get(i4 + this.f7785m);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
