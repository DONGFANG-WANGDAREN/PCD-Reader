package p091v2;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: v2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0361a implements Iterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Iterator f8938k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f8939l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Collection f8940m = null;
    public Iterator n = O.f8922k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ W f8941o;

    public C0361a(W w4) {
        this.f8941o = w4;
        this.f8938k = w4.n.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8938k.hasNext() || this.n.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.n.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f8938k.next();
            this.f8939l = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f8940m = collection;
            this.n = collection.iterator();
        }
        return this.n.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.n.remove();
        Collection collection = this.f8940m;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f8938k.remove();
        }
        this.f8941o.f8933o--;
    }
}
