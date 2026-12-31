package p049m;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f7322k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7323l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f f7324m;

    public d(f fVar) {
        this.f7324m = fVar;
    }

    @Override // p049m.e
    public final void a(c cVar) {
        c cVar2 = this.f7322k;
        if (cVar == cVar2) {
            c cVar3 = cVar2.n;
            this.f7322k = cVar3;
            this.f7323l = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f7323l) {
            return this.f7324m.f7325k != null;
        }
        c cVar = this.f7322k;
        return (cVar == null || cVar.f7321m == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f7323l) {
            this.f7323l = false;
            this.f7322k = this.f7324m.f7325k;
        } else {
            c cVar = this.f7322k;
            this.f7322k = cVar != null ? cVar.f7321m : null;
        }
        return this.f7322k;
    }
}
