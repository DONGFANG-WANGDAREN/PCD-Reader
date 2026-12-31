package p091v2;

import M.i;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p000a.a;
import p087u2.e;

/* JADX INFO: loaded from: classes.dex */
public final class N extends p0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8918k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f8919l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f8920m;
    public final Iterator n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f8921o;

    public N() {
        this.f8918k = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        a.u(this.f8918k != 4);
        int iA = i.a(this.f8918k);
        if (iA == 0) {
            return true;
        }
        if (iA != 2) {
            this.f8918k = 4;
            switch (this.f8920m) {
                case 0:
                    do {
                        Iterator it = this.n;
                        if (!it.hasNext()) {
                            this.f8918k = 3;
                            next = null;
                        } else {
                            next = it.next();
                        }
                        break;
                    } while (!((e) this.f8921o).apply(next));
                    break;
                default:
                    do {
                        Iterator it2 = this.n;
                        if (!it2.hasNext()) {
                            this.f8918k = 3;
                            next = null;
                        } else {
                            next = it2.next();
                        }
                        break;
                    } while (!((j0) this.f8921o).f8977l.contains(next));
                    break;
            }
            this.f8919l = next;
            if (this.f8918k != 3) {
                this.f8918k = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f8918k = 2;
        Object obj = this.f8919l;
        this.f8919l = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public N(Iterator it, e eVar) {
        this();
        this.f8920m = 0;
        this.n = it;
        this.f8921o = eVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public N(j0 j0Var) {
        this();
        this.f8920m = 1;
        this.f8921o = j0Var;
        this.n = j0Var.f8976k.iterator();
    }
}
