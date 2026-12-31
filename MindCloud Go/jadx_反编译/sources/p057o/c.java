package p057o;

import K3.i;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7656k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7657l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7658m;
    public final /* synthetic */ e n;

    public c(e eVar) {
        this.n = eVar;
        this.f7656k = eVar.f7677m - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f7658m) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i4 = this.f7657l;
        e eVar = this.n;
        return i.a(key, eVar.e(i4)) && i.a(entry.getValue(), eVar.h(this.f7657l));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f7658m) {
            return this.n.e(this.f7657l);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f7658m) {
            return this.n.h(this.f7657l);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7657l < this.f7656k;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f7658m) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i4 = this.f7657l;
        e eVar = this.n;
        Object objE = eVar.e(i4);
        Object objH = eVar.h(this.f7657l);
        return (objE == null ? 0 : objE.hashCode()) ^ (objH != null ? objH.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f7657l++;
        this.f7658m = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f7658m) {
            throw new IllegalStateException();
        }
        this.n.f(this.f7657l);
        this.f7657l--;
        this.f7656k--;
        this.f7658m = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f7658m) {
            return this.n.g(this.f7657l, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
