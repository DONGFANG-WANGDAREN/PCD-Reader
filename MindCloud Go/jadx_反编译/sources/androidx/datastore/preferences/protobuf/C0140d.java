package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0140d implements Iterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3709k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3710l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0143g f3711m;

    public C0140d(C0143g c0143g) {
        this.f3711m = c0143g;
        this.f3710l = c0143g.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3709k < this.f3710l;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f3709k;
        if (i4 >= this.f3710l) {
            throw new NoSuchElementException();
        }
        this.f3709k = i4 + 1;
        return Byte.valueOf(this.f3711m.f(i4));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
