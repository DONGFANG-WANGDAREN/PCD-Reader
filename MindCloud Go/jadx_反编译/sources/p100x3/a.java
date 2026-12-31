package p100x3;

import A2.j;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends K3.a implements ListIterator {
    public final /* synthetic */ c n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, int i4) {
        super(1, cVar);
        this.n = cVar;
        int iA = cVar.a();
        if (i4 < 0 || i4 > iA) {
            throw new IndexOutOfBoundsException(j.h(i4, iA, "index: ", ", size: "));
        }
        this.f882l = i4;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f882l > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f882l;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f882l - 1;
        this.f882l = i4;
        return this.n.get(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f882l - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
