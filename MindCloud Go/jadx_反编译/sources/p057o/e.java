package p057o;

import K3.i;
import androidx.datastore.preferences.protobuf.a0;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j implements Map {
    public a0 n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public b f7660o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d f7661p;

    @Override // java.util.Map
    public final Set entrySet() {
        a0 a0Var = this.n;
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0Var2 = new a0(1, this);
        this.n = a0Var2;
        return a0Var2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i4 = this.f7677m;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i4 != this.f7677m;
    }

    @Override // java.util.Map
    public final Set keySet() {
        b bVar = this.f7660o;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(this);
        this.f7660o = bVar2;
        return bVar2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f7677m;
        int i4 = this.f7677m;
        int[] iArr = this.f7675k;
        if (iArr.length < size) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, size);
            i.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f7675k = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f7676l, size * 2);
            i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f7676l = objArrCopyOf;
        }
        if (this.f7677m != i4) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        d dVar = this.f7661p;
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d(this);
        this.f7661p = dVar2;
        return dVar2;
    }
}
