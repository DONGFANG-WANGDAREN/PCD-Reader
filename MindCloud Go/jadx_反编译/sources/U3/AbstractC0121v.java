package U3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: U3.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0121v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y.a f2401a = new Y.a("RESUME_TOKEN", 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y.a f2402b = new Y.a("CLOSED_EMPTY", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Y.a f2403c = new Y.a("COMPLETING_ALREADY", 1);
    public static final Y.a d = new Y.a("COMPLETING_WAITING_CHILDREN", 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Y.a f2404e = new Y.a("COMPLETING_RETRY", 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Y.a f2405f = new Y.a("TOO_LATE_TO_CANCEL", 1);
    public static final Y.a g = new Y.a("SEALED", 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final E f2406h = new E(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final E f2407i = new E(true);

    public static final Z3.c a(p106z3.h hVar) {
        if (hVar.c(C0118s.f2397l) == null) {
            hVar = hVar.l(new Q());
        }
        return new Z3.c(hVar);
    }

    public static final p106z3.h b(p106z3.h hVar, p106z3.h hVar2, boolean z4) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) hVar.i(bool, new C0116p(0))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) hVar2.i(bool, new C0116p(0))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return hVar.l(hVar2);
        }
        C0116p c0116p = new C0116p(1);
        p106z3.i iVar = p106z3.i.f9439k;
        p106z3.h hVar3 = (p106z3.h) hVar.i(iVar, c0116p);
        Object objI = hVar2;
        if (zBooleanValue2) {
            objI = hVar2.i(iVar, new C0116p(2));
        }
        return hVar3.l((p106z3.h) objI);
    }

    public static final String c(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final C0107g d(p106z3.c cVar) {
        C0107g c0107g;
        C0107g c0107g2;
        if (!(cVar instanceof Z3.f)) {
            return new C0107g(1, cVar);
        }
        Z3.f fVar = (Z3.f) cVar;
        Y.a aVar = Z3.a.f3282c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Z3.f.f3290r;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(fVar);
            c0107g = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(fVar, aVar);
                c0107g2 = null;
                break;
            }
            if (obj instanceof C0107g) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(fVar, obj, aVar)) {
                        c0107g2 = (C0107g) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(fVar) == obj);
            } else if (obj != aVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0107g2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0107g.f2376q;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0107g2);
            if (!(obj2 instanceof C0114n) || ((C0114n) obj2).d == null) {
                C0107g.f2375p.set(c0107g2, 536870911);
                atomicReferenceFieldUpdater2.set(c0107g2, C0102b.f2369a);
                c0107g = c0107g2;
            } else {
                c0107g2.o();
            }
            if (c0107g != null) {
                return c0107g;
            }
        }
        return new C0107g(2, cVar);
    }

    public static final void e(Throwable th, p106z3.h hVar) {
        try {
            V3.b bVar = (V3.b) hVar.c(C0118s.f2396k);
            if (bVar != null) {
                bVar.d(th);
            } else {
                Z3.a.d(th, hVar);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                p093w.j.a(runtimeException, th);
                th = runtimeException;
            }
            Z3.a.d(th, hVar);
        }
    }

    public static final C f(O o4, boolean z4, T t4) {
        if (o4 instanceof X) {
            return ((X) o4).D(z4, t4);
        }
        boolean zK = t4.k();
        S s4 = new S(1, t4, T.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 0);
        return ((X) o4).D(z4, zK ? new N(s4) : new C0109i(1, s4));
    }

    public static c0 g(InterfaceC0119t interfaceC0119t, p106z3.h hVar, Function2 function2, int i4) {
        if ((i4 & 1) != 0) {
            hVar = p106z3.i.f9439k;
        }
        EnumC0120u enumC0120u = EnumC0120u.f2398k;
        p106z3.h hVarB = b(interfaceC0119t.e(), hVar, true);
        b4.e eVar = B.f2342a;
        if (hVarB != eVar && hVarB.c(p106z3.d.f9438k) == null) {
            hVarB = hVarB.l(eVar);
        }
        EnumC0120u enumC0120u2 = EnumC0120u.f2398k;
        c0 c0Var = new c0(hVarB, true);
        c0Var.T(enumC0120u, c0Var, function2);
        return c0Var;
    }

    public static final Object h(Object obj) {
        return obj instanceof C0115o ? p095w1.g.e(((C0115o) obj).f2391a) : obj;
    }

    public static final void i(C0107g c0107g, p106z3.c cVar, boolean z4) {
        Object obj = C0107g.f2376q.get(c0107g);
        Throwable thE = c0107g.e(obj);
        Object objE = thE != null ? p095w1.g.e(thE) : c0107g.f(obj);
        if (!z4) {
            cVar.resumeWith(objE);
            return;
        }
        K3.i.c(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        Z3.f fVar = (Z3.f) cVar;
        B3.c cVar2 = fVar.f3291o;
        Object obj2 = fVar.f3293q;
        p106z3.h context = cVar2.getContext();
        Object objL = Z3.a.l(context, obj2);
        h0 h0VarM = objL != Z3.a.d ? m(cVar2, context, objL) : null;
        try {
            cVar2.resumeWith(objE);
        } finally {
            if (h0VarM == null || h0VarM.U()) {
                Z3.a.g(context, objL);
            }
        }
    }

    public static Object j(Function2 function2) throws Throwable {
        Thread threadCurrentThread = Thread.currentThread();
        H hA = f0.a();
        p106z3.h hVarB = b(p106z3.i.f9439k, hA, true);
        b4.e eVar = B.f2342a;
        if (hVarB != eVar && hVarB.c(p106z3.d.f9438k) == null) {
            hVarB = hVarB.l(eVar);
        }
        C0103c c0103c = new C0103c(hVarB, threadCurrentThread, hA);
        c0103c.T(EnumC0120u.f2398k, c0103c, function2);
        H h5 = c0103c.f2370o;
        if (h5 != null) {
            int i4 = H.f2348p;
            h5.k(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jM = h5 != null ? h5.m() : Long.MAX_VALUE;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X.f2365k;
                if (!(atomicReferenceFieldUpdater.get(c0103c) instanceof L)) {
                    if (h5 != null) {
                        int i5 = H.f2348p;
                        h5.h(false);
                    }
                    Object objL = l(atomicReferenceFieldUpdater.get(c0103c));
                    C0115o c0115o = objL instanceof C0115o ? (C0115o) objL : null;
                    if (c0115o == null) {
                        return objL;
                    }
                    throw c0115o.f2391a;
                }
                LockSupport.parkNanos(c0103c, jM);
            } catch (Throwable th) {
                if (h5 != null) {
                    int i6 = H.f2348p;
                    h5.h(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c0103c.o(interruptedException);
        throw interruptedException;
    }

    public static final String k(p106z3.c cVar) {
        Object objE;
        if (cVar instanceof Z3.f) {
            return ((Z3.f) cVar).toString();
        }
        try {
            objE = cVar + '@' + c(cVar);
        } catch (Throwable th) {
            objE = p095w1.g.e(th);
        }
        if (p097w3.e.a(objE) != null) {
            objE = cVar.getClass().getName() + '@' + c(cVar);
        }
        return (String) objE;
    }

    public static final Object l(Object obj) {
        L l3;
        M m4 = obj instanceof M ? (M) obj : null;
        return (m4 == null || (l3 = m4.f2353a) == null) ? obj : l3;
    }

    public static final h0 m(p106z3.c cVar, p106z3.h hVar, Object obj) {
        h0 h0Var = null;
        if ((cVar instanceof B3.d) && hVar.c(i0.f2384k) != null) {
            B3.d dVarD = (B3.d) cVar;
            while (!(dVarD instanceof C0125z) && (dVarD = dVarD.d()) != null) {
                if (dVarD instanceof h0) {
                    h0Var = (h0) dVarD;
                    break;
                }
            }
            if (h0Var != null) {
                h0Var.V(hVar, obj);
            }
        }
        return h0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object n(p106z3.h hVar, Function2 function2, B3.h hVar2) throws Throwable {
        Object objL;
        p106z3.h hVar3 = hVar2.f184l;
        K3.i.b(hVar3);
        p106z3.h hVarL = !((Boolean) hVar.i(Boolean.FALSE, new C0116p(0))).booleanValue() ? hVar3.l(hVar) : b(hVar3, hVar, false);
        O o4 = (O) hVarL.c(C0118s.f2397l);
        if (o4 != null && !o4.a()) {
            throw ((X) o4).w();
        }
        if (hVarL == hVar3) {
            Z3.q qVar = new Z3.q(hVar2, hVarL);
            objL = p000a.a.d0(qVar, qVar, function2);
        } else {
            p106z3.d dVar = p106z3.d.f9438k;
            if (K3.i.a(hVarL.c(dVar), hVar3.c(dVar))) {
                h0 h0Var = new h0(hVarL, hVar2);
                p106z3.h hVar4 = h0Var.f2368m;
                Object objL2 = Z3.a.l(hVar4, null);
                try {
                    Object objD0 = p000a.a.d0(h0Var, h0Var, function2);
                    Z3.a.g(hVar4, objL2);
                    objL = objD0;
                } catch (Throwable th) {
                    Z3.a.g(hVar4, objL2);
                    throw th;
                }
            } else {
                C0125z c0125z = new C0125z(hVar2, hVarL);
                try {
                    Z3.a.h(p097w3.h.f9088a, p000a.a.U(((B3.a) function2).c(c0125z, c0125z)));
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0125z.f2410o;
                    do {
                        int i4 = atomicIntegerFieldUpdater.get(c0125z);
                        if (i4 != 0) {
                            if (i4 != 2) {
                                throw new IllegalStateException("Already suspended");
                            }
                            objL = l(X.f2365k.get(c0125z));
                            if (objL instanceof C0115o) {
                                throw ((C0115o) objL).f2391a;
                            }
                        }
                    } while (!atomicIntegerFieldUpdater.compareAndSet(c0125z, 0, 1));
                    objL = A3.a.f67k;
                } catch (Throwable th2) {
                    c0125z.resumeWith(p095w1.g.e(th2));
                    throw th2;
                }
            }
        }
        A3.a aVar = A3.a.f67k;
        return objL;
    }
}
