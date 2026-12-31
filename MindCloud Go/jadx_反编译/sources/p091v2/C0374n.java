package p091v2;

import V.i;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: v2.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0374n extends AbstractCollection {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8986k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f8987l;

    public /* synthetic */ C0374n(int i4, Serializable serializable) {
        this.f8986k = i4;
        this.f8987l = serializable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f8986k) {
            case 0:
                ((W) this.f8987l).f();
                break;
            case 1:
                ((C0381v) this.f8987l).clear();
                break;
            default:
                ((AbstractMap) this.f8987l).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f8986k) {
            case 0:
                return ((W) this.f8987l).b(obj);
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((AbstractMap) this.f8987l).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f8986k) {
            case 2:
                return ((AbstractMap) this.f8987l).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f8986k) {
            case 0:
                return new C0361a((W) this.f8987l);
            case 1:
                C0381v c0381v = (C0381v) this.f8987l;
                Map mapC = c0381v.c();
                return mapC != null ? mapC.values().iterator() : new C0378s(c0381v, 2);
            default:
                return new U(((AbstractMap) this.f8987l).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f8986k) {
            case 2:
                AbstractMap abstractMap = (AbstractMap) this.f8987l;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (i.h(obj, entry.getValue())) {
                            abstractMap.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f8986k) {
            case 2:
                AbstractMap abstractMap = (AbstractMap) this.f8987l;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f8986k) {
            case 2:
                AbstractMap abstractMap = (AbstractMap) this.f8987l;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f8986k) {
            case 0:
                return ((W) this.f8987l).f8933o;
            case 1:
                return ((C0381v) this.f8987l).size();
            default:
                return ((AbstractMap) this.f8987l).size();
        }
    }

    public C0374n(AbstractMap abstractMap) {
        this.f8986k = 2;
        this.f8987l = abstractMap;
    }
}
