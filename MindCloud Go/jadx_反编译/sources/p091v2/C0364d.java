package p091v2;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: renamed from: v2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0364d extends AbstractMap {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient C0362b f8951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient C0374n f8952l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final transient Map f8953m;
    public final /* synthetic */ W n;

    public C0364d(W w4, Map map) {
        this.n = w4;
        this.f8953m = map;
    }

    public final E a(Map.Entry entry) {
        Object key = entry.getKey();
        List list = (List) ((Collection) entry.getValue());
        boolean z4 = list instanceof RandomAccess;
        W w4 = this.n;
        return new E(key, z4 ? new C0368h(w4, key, list, null) : new C0372l(w4, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        W w4 = this.n;
        if (this.f8953m == w4.n) {
            w4.f();
            return;
        }
        C0363c c0363c = new C0363c(this);
        while (c0363c.hasNext()) {
            c0363c.next();
            c0363c.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f8953m;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0362b c0362b = this.f8951k;
        if (c0362b != null) {
            return c0362b;
        }
        C0362b c0362b2 = new C0362b(this);
        this.f8951k = c0362b2;
        return c0362b2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f8953m.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f8953m;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z4 = list instanceof RandomAccess;
        W w4 = this.n;
        return z4 ? new C0368h(w4, obj, list, null) : new C0372l(w4, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f8953m.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.n.e();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f8953m.remove(obj);
        if (collection == null) {
            return null;
        }
        W w4 = this.n;
        Collection collectionG = w4.g();
        collectionG.addAll(collection);
        w4.f8933o -= collection.size();
        collection.clear();
        return collectionG;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f8953m.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f8953m.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0374n c0374n = this.f8952l;
        if (c0374n != null) {
            return c0374n;
        }
        C0374n c0374n2 = new C0374n(this);
        this.f8952l = c0374n2;
        return c0374n2;
    }
}
