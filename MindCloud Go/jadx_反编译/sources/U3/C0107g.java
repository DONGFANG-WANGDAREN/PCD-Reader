package U3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: U3.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0107g extends A implements InterfaceC0105e, B3.d, j0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2375p = AtomicIntegerFieldUpdater.newUpdater(C0107g.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2376q = AtomicReferenceFieldUpdater.newUpdater(C0107g.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2377r = AtomicReferenceFieldUpdater.newUpdater(C0107g.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final p106z3.c n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p106z3.h f2378o;

    public C0107g(int i4, p106z3.c cVar) {
        super(i4);
        this.n = cVar;
        this.f2378o = cVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0102b.f2369a;
    }

    public static Object B(a0 a0Var, Object obj, int i4, J3.o oVar) {
        if (obj instanceof C0115o) {
            return obj;
        }
        if (i4 != 1 && i4 != 2) {
            return obj;
        }
        if (oVar != null || (a0Var instanceof D)) {
            return new C0114n(obj, a0Var instanceof D ? (D) a0Var : null, oVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void w(a0 a0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + a0Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, int i4, J3.o oVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2376q;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof a0)) {
                if (obj2 instanceof C0108h) {
                    C0108h c0108h = (C0108h) obj2;
                    c0108h.getClass();
                    if (C0108h.f2380c.compareAndSet(c0108h, 0, 1)) {
                        if (oVar != null) {
                            l(oVar, c0108h.f2391a, obj);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objB = B((a0) obj2, obj, i4, oVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objB)) {
                    if (!v()) {
                        o();
                    }
                    p(i4);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // U3.j0
    public final void a(Z3.r rVar, int i4) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        do {
            atomicIntegerFieldUpdater = f2375p;
            i5 = atomicIntegerFieldUpdater.get(this);
            if ((i5 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, ((i5 >> 29) << 29) + i4));
        u(rVar);
    }

    @Override // U3.A
    public final void b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2376q;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof a0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C0115o) {
                return;
            }
            if (!(obj instanceof C0114n)) {
                cancellationException2 = cancellationException;
                C0114n c0114n = new C0114n(obj, (D) null, (J3.o) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0114n)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C0114n c0114n2 = (C0114n) obj;
            if (c0114n2.f2389e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C0114n c0114nA = C0114n.a(c0114n2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0114nA)) {
                    D d = c0114n2.f2387b;
                    if (d != null) {
                        j(d);
                    }
                    J3.o oVar = c0114n2.f2388c;
                    if (oVar != null) {
                        l(oVar, cancellationException, c0114n2.f2386a);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
            cancellationException2 = cancellationException;
            cancellationException = cancellationException2;
        }
    }

    @Override // U3.A
    public final p106z3.c c() {
        return this.n;
    }

    @Override // B3.d
    public final B3.d d() {
        p106z3.c cVar = this.n;
        if (cVar instanceof B3.d) {
            return (B3.d) cVar;
        }
        return null;
    }

    @Override // U3.A
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // U3.A
    public final Object f(Object obj) {
        return obj instanceof C0114n ? ((C0114n) obj).f2386a : obj;
    }

    @Override // p106z3.c
    public final p106z3.h getContext() {
        return this.f2378o;
    }

    @Override // U3.InterfaceC0105e
    public final Y.a h(Object obj, J3.o oVar) {
        Y.a aVar = AbstractC0121v.f2401a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2376q;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof a0)) {
                return null;
            }
            Object objB = B((a0) obj2, obj, this.f2341m, oVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objB)) {
                    if (!v()) {
                        o();
                    }
                    return aVar;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // U3.A
    public final Object i() {
        return f2376q.get(this);
    }

    public final void j(D d) {
        try {
            d.f2343a.b();
        } catch (Throwable th) {
            AbstractC0121v.e(new Q1.a("Exception in invokeOnCancellation handler for " + this, th), this.f2378o);
        }
    }

    @Override // U3.InterfaceC0105e
    public final void k(Object obj) {
        p(this.f2341m);
    }

    public final void l(J3.o oVar, Throwable th, Object obj) {
        p106z3.h hVar = this.f2378o;
        try {
            oVar.invoke(th, obj, hVar);
        } catch (Throwable th2) {
            AbstractC0121v.e(new Q1.a("Exception in resume onCancellation handler for " + this, th2), hVar);
        }
    }

    public final void m(Z3.r rVar, Throwable th) {
        p106z3.h hVar = this.f2378o;
        int i4 = f2375p.get(this) & 536870911;
        if (i4 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            rVar.g(i4, hVar);
        } catch (Throwable th2) {
            AbstractC0121v.e(new Q1.a("Exception in invokeOnCancellation handler for " + this, th2), hVar);
        }
    }

    public final void n(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2376q;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof a0)) {
                return;
            }
            C0108h c0108h = new C0108h(this, th, (obj instanceof D) || (obj instanceof Z3.r));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0108h)) {
                    a0 a0Var = (a0) obj;
                    if (a0Var instanceof D) {
                        j((D) obj);
                    } else if (a0Var instanceof Z3.r) {
                        m((Z3.r) obj, th);
                    }
                    if (!v()) {
                        o();
                    }
                    p(this.f2341m);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final void o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2377r;
        C c5 = (C) atomicReferenceFieldUpdater.get(this);
        if (c5 == null) {
            return;
        }
        c5.b();
        atomicReferenceFieldUpdater.set(this, Z.f2367a);
    }

    public final void p(int i4) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        do {
            atomicIntegerFieldUpdater = f2375p;
            i5 = atomicIntegerFieldUpdater.get(this);
            int i6 = i5 >> 29;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z4 = i4 == 4;
                p106z3.c cVar = this.n;
                if (!z4 && (cVar instanceof Z3.f)) {
                    boolean z5 = i4 == 1 || i4 == 2;
                    int i7 = this.f2341m;
                    if (z5 == (i7 == 1 || i7 == 2)) {
                        Z3.f fVar = (Z3.f) cVar;
                        r rVar = fVar.n;
                        p106z3.h context = fVar.f3291o.getContext();
                        if (rVar.e(context)) {
                            rVar.d(context, this);
                            return;
                        }
                        H hA = f0.a();
                        if (hA.f2349m >= 4294967296L) {
                            p100x3.e eVar = hA.f2350o;
                            if (eVar == null) {
                                eVar = new p100x3.e();
                                hA.f2350o = eVar;
                            }
                            eVar.addLast(this);
                            return;
                        }
                        hA.k(true);
                        try {
                            AbstractC0121v.i(this, cVar, true);
                            do {
                            } while (hA.n());
                        } catch (Throwable th) {
                            try {
                                g(th);
                            } finally {
                                hA.h(true);
                            }
                        }
                        return;
                    }
                }
                AbstractC0121v.i(this, cVar, z4);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 1073741824 + (536870911 & i5)));
    }

    public Throwable q(X x) {
        return x.w();
    }

    public final Object r() throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        O o4;
        boolean zV = v();
        do {
            atomicIntegerFieldUpdater = f2375p;
            i4 = atomicIntegerFieldUpdater.get(this);
            int i5 = i4 >> 29;
            if (i5 != 0) {
                if (i5 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zV) {
                    y();
                }
                Object obj = f2376q.get(this);
                if (obj instanceof C0115o) {
                    throw ((C0115o) obj).f2391a;
                }
                int i6 = this.f2341m;
                if ((i6 != 1 && i6 != 2) || (o4 = (O) this.f2378o.c(C0118s.f2397l)) == null || o4.a()) {
                    return f(obj);
                }
                CancellationException cancellationExceptionW = ((X) o4).w();
                b(cancellationExceptionW);
                throw cancellationExceptionW;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 536870912 + (536870911 & i4)));
        if (((C) f2377r.get(this)) == null) {
            t();
        }
        if (zV) {
            y();
        }
        return A3.a.f67k;
    }

    @Override // p106z3.c
    public final void resumeWith(Object obj) {
        Throwable thA = p097w3.e.a(obj);
        if (thA != null) {
            obj = new C0115o(thA, false);
        }
        A(obj, this.f2341m, null);
    }

    public final void s() {
        C cT = t();
        if (cT == null || (f2376q.get(this) instanceof a0)) {
            return;
        }
        cT.b();
        f2377r.set(this, Z.f2367a);
    }

    public final C t() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        O o4 = (O) this.f2378o.c(C0118s.f2397l);
        if (o4 == null) {
            return null;
        }
        C cF = AbstractC0121v.f(o4, true, new C0109i(0, this));
        do {
            atomicReferenceFieldUpdater = f2377r;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, cF)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return cF;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(x());
        sb.append('(');
        sb.append(AbstractC0121v.k(this.n));
        sb.append("){");
        Object obj = f2376q.get(this);
        if (obj instanceof a0) {
            str = "Active";
        } else {
            str = obj instanceof C0108h ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(AbstractC0121v.c(this));
        return sb.toString();
    }

    public final void u(a0 a0Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2376q;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0102b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if ((obj instanceof D) || (obj instanceof Z3.r)) {
                w(a0Var, obj);
                throw null;
            }
            if (obj instanceof C0115o) {
                C0115o c0115o = (C0115o) obj;
                c0115o.getClass();
                if (!C0115o.f2390b.compareAndSet(c0115o, 0, 1)) {
                    w(a0Var, obj);
                    throw null;
                }
                if (obj instanceof C0108h) {
                    if (obj == null) {
                        c0115o = null;
                    }
                    Throwable th = c0115o != null ? c0115o.f2391a : null;
                    if (a0Var instanceof D) {
                        j((D) a0Var);
                        return;
                    } else {
                        m((Z3.r) a0Var, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C0114n)) {
                if (a0Var instanceof Z3.r) {
                    return;
                }
                C0114n c0114n = new C0114n(obj, (D) a0Var, (J3.o) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0114n)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C0114n c0114n2 = (C0114n) obj;
            if (c0114n2.f2387b != null) {
                w(a0Var, obj);
                throw null;
            }
            if (a0Var instanceof Z3.r) {
                return;
            }
            D d = (D) a0Var;
            if (c0114n2.f2389e != null) {
                j(d);
                return;
            }
            C0114n c0114nA = C0114n.a(c0114n2, d, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0114nA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    public final boolean v() {
        if (this.f2341m != 2) {
            return false;
        }
        p106z3.c cVar = this.n;
        K3.i.c(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return Z3.f.f3290r.get((Z3.f) cVar) != null;
    }

    public String x() {
        return "CancellableContinuation";
    }

    public final void y() {
        p106z3.c cVar = this.n;
        Throwable th = null;
        Z3.f fVar = cVar instanceof Z3.f ? (Z3.f) cVar : null;
        if (fVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Z3.f.f3290r;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(fVar);
                Y.a aVar = Z3.a.f3282c;
                if (obj != aVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(fVar, aVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(fVar) == aVar);
            }
            if (th == null) {
                return;
            }
            o();
            n(th);
        }
    }

    public final void z(Object obj, J3.o oVar) {
        A(obj, this.f2341m, oVar);
    }
}
