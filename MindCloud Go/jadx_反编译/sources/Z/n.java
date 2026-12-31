package Z;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p091v2.k0;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Map {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f3245k;

    public n(Map map) {
        this.f3245k = map;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f3245k.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && this.f3245k.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Iterator it = ((k0) entrySet()).iterator();
        it.getClass();
        if (obj == null) {
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(((Map.Entry) it.next()).getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return p091v2.r.h(this.f3245k.entrySet(), new m(0));
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && p091v2.r.f(this, obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.f3245k.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return p091v2.r.k(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Map map = this.f3245k;
        return map.isEmpty() || (map.size() == 1 && map.containsKey(null));
    }

    @Override // java.util.Map
    public final Set keySet() {
        return p091v2.r.h(this.f3245k.keySet(), new m(1));
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f3245k.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f3245k.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f3245k.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        Map map = this.f3245k;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    public final String toString() {
        return this.f3245k.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f3245k.values();
    }
}
