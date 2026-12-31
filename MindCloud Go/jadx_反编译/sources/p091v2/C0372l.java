package p091v2;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: v2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0372l extends AbstractCollection implements List {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f8981k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Collection f8982l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0372l f8983m;
    public final Collection n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ W f8984o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ W f8985p;

    public C0372l(W w4, Object obj, List list, C0372l c0372l) {
        this.f8985p = w4;
        this.f8984o = w4;
        this.f8981k = obj;
        this.f8982l = list;
        this.f8983m = c0372l;
        this.n = c0372l == null ? null : c0372l.f8982l;
    }

    public final void a() {
        C0372l c0372l = this.f8983m;
        if (c0372l != null) {
            c0372l.a();
        } else {
            this.f8984o.n.put(this.f8981k, this.f8982l);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        boolean zIsEmpty = this.f8982l.isEmpty();
        boolean zAdd = this.f8982l.add(obj);
        if (zAdd) {
            this.f8984o.f8933o++;
            if (zIsEmpty) {
                a();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f8982l.addAll(collection);
        if (zAddAll) {
            this.f8984o.f8933o += this.f8982l.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    public final void b() {
        Collection collection;
        C0372l c0372l = this.f8983m;
        if (c0372l != null) {
            c0372l.b();
            if (c0372l.f8982l != this.n) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f8982l.isEmpty() || (collection = (Collection) this.f8984o.n.get(this.f8981k)) == null) {
                return;
            }
            this.f8982l = collection;
        }
    }

    public final void c() {
        C0372l c0372l = this.f8983m;
        if (c0372l != null) {
            c0372l.c();
        } else if (this.f8982l.isEmpty()) {
            this.f8984o.n.remove(this.f8981k);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f8982l.clear();
        this.f8984o.f8933o -= size;
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        b();
        return this.f8982l.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        b();
        return this.f8982l.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.f8982l.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        b();
        return ((List) this.f8982l).get(i4);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        b();
        return this.f8982l.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return ((List) this.f8982l).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        b();
        return new C0363c(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return ((List) this.f8982l).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new C0371k(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        b();
        boolean zRemove = this.f8982l.remove(obj);
        if (zRemove) {
            this.f8984o.f8933o--;
            c();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f8982l.removeAll(collection);
        if (zRemoveAll) {
            this.f8984o.f8933o += this.f8982l.size() - size;
            c();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f8982l.retainAll(collection);
        if (zRetainAll) {
            this.f8984o.f8933o += this.f8982l.size() - size;
            c();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        b();
        return ((List) this.f8982l).set(i4, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        b();
        return this.f8982l.size();
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        b();
        List listSubList = ((List) this.f8982l).subList(i4, i5);
        C0372l c0372l = this.f8983m;
        if (c0372l == null) {
            c0372l = this;
        }
        boolean z4 = listSubList instanceof RandomAccess;
        W w4 = this.f8985p;
        Object obj = this.f8981k;
        return z4 ? new C0368h(w4, obj, listSubList, c0372l) : new C0372l(w4, obj, listSubList, c0372l);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.f8982l.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        b();
        return new C0371k(this, i4);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        b();
        Object objRemove = ((List) this.f8982l).remove(i4);
        this.f8985p.f8933o--;
        c();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        b();
        boolean zIsEmpty = this.f8982l.isEmpty();
        ((List) this.f8982l).add(i4, obj);
        this.f8985p.f8933o++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f8982l).addAll(i4, collection);
        if (zAddAll) {
            this.f8985p.f8933o += this.f8982l.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }
}
