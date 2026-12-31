package p091v2;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;
import p087u2.d;

/* JADX INFO: loaded from: classes.dex */
public final class T extends AbstractSequentialList implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f8930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f8931l;

    public T(List list, d dVar) {
        list.getClass();
        this.f8930k = list;
        this.f8931l = dVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f8930k.isEmpty();
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        return new Q(this, this.f8930k.listIterator(i4), 1);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i5) {
        this.f8930k.subList(i4, i5).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8930k.size();
    }
}
