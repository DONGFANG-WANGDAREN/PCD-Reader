package p091v2;

import V.i;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: v2.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0379t extends AbstractSet {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8999k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0381v f9000l;

    public /* synthetic */ C0379t(C0381v c0381v, int i4) {
        this.f8999k = i4;
        this.f9000l = c0381v;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f8999k) {
            case 0:
                this.f9000l.clear();
                break;
            default:
                this.f9000l.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f8999k) {
            case 0:
                C0381v c0381v = this.f9000l;
                Map mapC = c0381v.c();
                if (mapC != null) {
                    return mapC.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iE = c0381v.e(entry.getKey());
                    if (iE != -1 && i.h(c0381v.k()[iE], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f9000l.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f8999k) {
            case 0:
                C0381v c0381v = this.f9000l;
                Map mapC = c0381v.c();
                return mapC != null ? mapC.entrySet().iterator() : new C0378s(c0381v, 1);
            default:
                C0381v c0381v2 = this.f9000l;
                Map mapC2 = c0381v2.c();
                return mapC2 != null ? mapC2.keySet().iterator() : new C0378s(c0381v2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f8999k) {
            case 0:
                C0381v c0381v = this.f9000l;
                Map mapC = c0381v.c();
                if (mapC != null) {
                    return mapC.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c0381v.g()) {
                        int iD = c0381v.d();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c0381v.f9005k;
                        Objects.requireNonNull(obj2);
                        int iO = r.o(key, value, iD, obj2, c0381v.i(), c0381v.j(), c0381v.k());
                        if (iO != -1) {
                            c0381v.f(iO, iD);
                            c0381v.f9009p--;
                            c0381v.f9008o += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                C0381v c0381v2 = this.f9000l;
                Map mapC2 = c0381v2.c();
                if (mapC2 != null) {
                    return mapC2.keySet().remove(obj);
                }
                return c0381v2.h(obj) != C0381v.f9004t;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f8999k) {
            case 0:
                break;
        }
        return this.f9000l.size();
    }
}
