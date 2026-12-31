package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements Iterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3696k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Iterator f3698m;
    public final /* synthetic */ X n;

    public Z(X x) {
        this.n = x;
    }

    public final Iterator a() {
        if (this.f3698m == null) {
            this.f3698m = this.n.f3690l.entrySet().iterator();
        }
        return this.f3698m;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4 = this.f3696k + 1;
        X x = this.n;
        return i4 < x.f3689k.size() || (!x.f3690l.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f3697l = true;
        int i4 = this.f3696k + 1;
        this.f3696k = i4;
        X x = this.n;
        return i4 < x.f3689k.size() ? (Map.Entry) x.f3689k.get(this.f3696k) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f3697l) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f3697l = false;
        int i4 = X.f3688p;
        X x = this.n;
        x.b();
        if (this.f3696k >= x.f3689k.size()) {
            a().remove();
            return;
        }
        int i5 = this.f3696k;
        this.f3696k = i5 - 1;
        x.h(i5);
    }
}
