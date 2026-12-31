package p091v2;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0 implements Iterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Iterator f8991k;

    public o0(Iterator it) {
        it.getClass();
        this.f8991k = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8991k.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f8991k.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f8991k.remove();
    }
}
