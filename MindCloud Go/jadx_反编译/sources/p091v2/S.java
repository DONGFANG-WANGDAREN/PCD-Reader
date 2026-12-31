package p091v2;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p087u2.d;

/* JADX INFO: loaded from: classes.dex */
public final class S extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f8928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f8929l;

    public S(List list, d dVar) {
        list.getClass();
        this.f8928k = list;
        this.f8929l = dVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        return this.f8929l.apply(this.f8928k.get(i4));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f8928k.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        return new Q(this, this.f8928k.listIterator(i4), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        return this.f8929l.apply(this.f8928k.remove(i4));
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i5) {
        this.f8928k.subList(i4, i5).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8928k.size();
    }
}
