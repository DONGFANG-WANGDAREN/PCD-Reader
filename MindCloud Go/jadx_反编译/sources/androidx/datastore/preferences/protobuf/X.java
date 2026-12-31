package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class X extends AbstractMap {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f3688p = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f3689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Map f3690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3691m;
    public volatile a0 n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map f3692o;

    public static X f() {
        X x = new X();
        x.f3689k = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        x.f3690l = map;
        x.f3692o = map;
        return x;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int a(Comparable comparable) {
        int i4;
        int i5;
        int i6;
        int iCompareTo;
        int size = this.f3689k.size();
        int i7 = size - 1;
        if (i7 < 0) {
            i4 = 0;
            while (i4 <= i7) {
                i6 = (i4 + i7) / 2;
                iCompareTo = comparable.compareTo(((Y) this.f3689k.get(i6)).f3693k);
                if (iCompareTo < 0) {
                    i7 = i6 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i6;
                    }
                    i4 = i6 + 1;
                }
            }
            i5 = i4 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((Y) this.f3689k.get(i7)).f3693k);
            if (iCompareTo2 > 0) {
                i5 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i7;
                }
                i4 = 0;
                while (i4 <= i7) {
                    i6 = (i4 + i7) / 2;
                    iCompareTo = comparable.compareTo(((Y) this.f3689k.get(i6)).f3693k);
                    if (iCompareTo < 0) {
                        i7 = i6 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i6;
                        }
                        i4 = i6 + 1;
                    }
                }
                i5 = i4 + 1;
            }
        }
        return -i5;
    }

    public final void b() {
        if (this.f3691m) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i4) {
        return (Map.Entry) this.f3689k.get(i4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f3689k.isEmpty()) {
            this.f3689k.clear();
        }
        if (this.f3690l.isEmpty()) {
            return;
        }
        this.f3690l.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f3690l.containsKey(comparable);
    }

    public final Set d() {
        return this.f3690l.isEmpty() ? Collections.EMPTY_SET : this.f3690l.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f3690l.isEmpty() && !(this.f3690l instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f3690l = treeMap;
            this.f3692o = treeMap.descendingMap();
        }
        return (SortedMap) this.f3690l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.n == null) {
            this.n = new a0(0, this);
        }
        return this.n;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return super.equals(obj);
        }
        X x = (X) obj;
        int size = size();
        if (size == x.size()) {
            int size2 = this.f3689k.size();
            if (size2 != x.f3689k.size()) {
                return ((AbstractSet) entrySet()).equals(x.entrySet());
            }
            for (int i4 = 0; i4 < size2; i4++) {
                if (c(i4).equals(x.c(i4))) {
                }
            }
            if (size2 != size) {
                return this.f3690l.equals(x.f3690l);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((Y) this.f3689k.get(iA)).setValue(obj);
        }
        b();
        if (this.f3689k.isEmpty() && !(this.f3689k instanceof ArrayList)) {
            this.f3689k = new ArrayList(16);
        }
        int i4 = -(iA + 1);
        if (i4 >= 16) {
            return e().put(comparable, obj);
        }
        if (this.f3689k.size() == 16) {
            Y y = (Y) this.f3689k.remove(15);
            e().put(y.f3693k, y.f3694l);
        }
        this.f3689k.add(i4, new Y(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((Y) this.f3689k.get(iA)).f3694l : this.f3690l.get(comparable);
    }

    public final Object h(int i4) {
        b();
        Object obj = ((Y) this.f3689k.remove(i4)).f3694l;
        if (!this.f3690l.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f3689k;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new Y(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f3689k.size();
        int iHashCode = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iHashCode += ((Y) this.f3689k.get(i4)).hashCode();
        }
        return this.f3690l.size() > 0 ? this.f3690l.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return h(iA);
        }
        if (this.f3690l.isEmpty()) {
            return null;
        }
        return this.f3690l.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f3690l.size() + this.f3689k.size();
    }
}
