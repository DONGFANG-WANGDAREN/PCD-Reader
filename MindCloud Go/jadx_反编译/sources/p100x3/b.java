package p100x3;

import A2.j;
import java.util.List;
import java.util.RandomAccess;
import p093w.k;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c implements RandomAccess {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f9248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9249l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f9250m;

    public b(c cVar, int i4, int i5) {
        this.f9248k = cVar;
        this.f9249l = i4;
        k.a(i4, i5, cVar.a());
        this.f9250m = i5 - i4;
    }

    @Override // p100x3.c
    public final int a() {
        return this.f9250m;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        int i5 = this.f9250m;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(j.h(i4, i5, "index: ", ", size: "));
        }
        return this.f9248k.get(this.f9249l + i4);
    }

    @Override // p100x3.c, java.util.List
    public final List subList(int i4, int i5) {
        k.a(i4, i5, this.f9250m);
        int i6 = this.f9249l;
        return new b(this.f9248k, i4 + i6, i6 + i5);
    }
}
