package p049m;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f7316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f7317l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f7318m;

    public b(c cVar, c cVar2, int i4) {
        this.f7318m = i4;
        this.f7316k = cVar2;
        this.f7317l = cVar;
    }

    @Override // p049m.e
    public final void a(c cVar) {
        c cVar2;
        c cVarB = null;
        if (this.f7316k == cVar && cVar == this.f7317l) {
            this.f7317l = null;
            this.f7316k = null;
        }
        c cVar3 = this.f7316k;
        if (cVar3 == cVar) {
            switch (this.f7318m) {
                case 0:
                    cVar2 = cVar3.n;
                    break;
                default:
                    cVar2 = cVar3.f7321m;
                    break;
            }
            this.f7316k = cVar2;
        }
        c cVar4 = this.f7317l;
        if (cVar4 == cVar) {
            c cVar5 = this.f7316k;
            if (cVar4 != cVar5 && cVar5 != null) {
                cVarB = b(cVar4);
            }
            this.f7317l = cVarB;
        }
    }

    public final c b(c cVar) {
        switch (this.f7318m) {
            case 0:
                return cVar.f7321m;
            default:
                return cVar.n;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7317l != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f7317l;
        c cVar2 = this.f7316k;
        this.f7317l = (cVar == cVar2 || cVar2 == null) ? null : b(cVar);
        return cVar;
    }
}
