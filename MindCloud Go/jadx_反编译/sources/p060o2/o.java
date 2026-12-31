package p060o2;

import d4.a;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class o implements ListIterator, Iterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7782k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7783l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f7784m;

    public o(q qVar, int i4) {
        int size = qVar.size();
        if (i4 < 0 || i4 > size) {
            throw new IndexOutOfBoundsException(a.b0(i4, size, "index"));
        }
        this.f7782k = size;
        this.f7783l = i4;
        this.f7784m = qVar;
    }

    public final Object a(int i4) {
        return this.f7784m.get(i4);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f7783l < this.f7782k;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f7783l > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f7783l;
        this.f7783l = i4 + 1;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f7783l;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f7783l - 1;
        this.f7783l = i4;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f7783l - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
