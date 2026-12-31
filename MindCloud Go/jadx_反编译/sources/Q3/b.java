package Q3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, L3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1415m;
    public int n;

    public b(int i4, int i5, int i6) {
        this.f1413k = i6;
        this.f1414l = i5;
        boolean z4 = false;
        if (i6 <= 0 ? i4 >= i5 : i4 <= i5) {
            z4 = true;
        }
        this.f1415m = z4;
        this.n = z4 ? i4 : i5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1415m;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i4 = this.n;
        if (i4 != this.f1414l) {
            this.n = this.f1413k + i4;
            return i4;
        }
        if (!this.f1415m) {
            throw new NoSuchElementException();
        }
        this.f1415m = false;
        return i4;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
