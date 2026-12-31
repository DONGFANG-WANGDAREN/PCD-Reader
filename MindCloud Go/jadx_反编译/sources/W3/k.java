package W3;

import U3.j0;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class k extends Z3.r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f2715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f2716f;

    public k(long j4, k kVar, c cVar, int i4) {
        super(j4, kVar, i4);
        this.f2715e = cVar;
        this.f2716f = new AtomicReferenceArray(e.f2695b * 2);
    }

    @Override // Z3.r
    public final int f() {
        return e.f2695b;
    }

    @Override // Z3.r
    public final void g(int i4, p106z3.h hVar) {
        c cVar;
        int i5 = e.f2695b;
        boolean z4 = i4 >= i5;
        if (z4) {
            i4 -= i5;
        }
        this.f2716f.get(i4 * 2);
        while (true) {
            Object objK = k(i4);
            boolean z5 = objK instanceof j0;
            cVar = this.f2715e;
            if (z5 || (objK instanceof t)) {
                if (j(i4, objK, z4 ? e.f2701j : e.f2702k)) {
                    m(i4, null);
                    l(i4, !z4);
                    if (z4) {
                        K3.i.b(cVar);
                        return;
                    }
                    return;
                }
            } else {
                if (objK == e.f2701j || objK == e.f2702k) {
                    break;
                }
                if (objK != e.g && objK != e.f2698f) {
                    if (objK == e.f2700i || objK == e.d || objK == e.f2703l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objK).toString());
                }
            }
        }
        m(i4, null);
        if (z4) {
            K3.i.b(cVar);
        }
    }

    public final boolean j(int i4, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i5 = (i4 * 2) + 1;
        do {
            atomicReferenceArray = this.f2716f;
            if (atomicReferenceArray.compareAndSet(i5, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i5) == obj);
        return false;
    }

    public final Object k(int i4) {
        return this.f2716f.get((i4 * 2) + 1);
    }

    public final void l(int i4, boolean z4) {
        if (z4) {
            c cVar = this.f2715e;
            K3.i.b(cVar);
            cVar.C((this.f3310c * ((long) e.f2695b)) + ((long) i4));
        }
        h();
    }

    public final void m(int i4, Object obj) {
        this.f2716f.set(i4 * 2, obj);
    }

    public final void n(int i4, Object obj) {
        this.f2716f.set((i4 * 2) + 1, obj);
    }
}
