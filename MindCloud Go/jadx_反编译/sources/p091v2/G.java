package p091v2;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class G extends p0 implements ListIterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final I f8909m;

    public G(I i4, int i5) {
        int size = i4.size();
        a.r(i5, size);
        this.f8907k = size;
        this.f8908l = i5;
        this.f8909m = i4;
    }

    public final Object a(int i4) {
        return this.f8909m.get(i4);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f8908l < this.f8907k;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f8908l > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f8908l;
        this.f8908l = i4 + 1;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f8908l;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f8908l - 1;
        this.f8908l = i4;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f8908l - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
