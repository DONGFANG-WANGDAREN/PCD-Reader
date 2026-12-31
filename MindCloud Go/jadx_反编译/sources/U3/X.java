package U3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public class X implements O, b0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2365k = AtomicReferenceFieldUpdater.newUpdater(X.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2366l = AtomicReferenceFieldUpdater.newUpdater(X.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public X(boolean z4) {
        this._state$volatile = z4 ? AbstractC0121v.f2407i : AbstractC0121v.f2406h;
    }

    public static C0111k H(Z3.j jVar) {
        while (jVar.i()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Z3.j.f3299b;
            Z3.j jVarF = jVar.f();
            if (jVarF == null) {
                Object obj = atomicReferenceFieldUpdater.get(jVar);
                while (true) {
                    jVar = (Z3.j) obj;
                    if (!jVar.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(jVar);
                }
            } else {
                jVar = jVarF;
            }
        }
        while (true) {
            jVar = jVar.h();
            if (!jVar.i()) {
                if (jVar instanceof C0111k) {
                    return (C0111k) jVar;
                }
                if (jVar instanceof Y) {
                    return null;
                }
            }
        }
    }

    public static String O(Object obj) {
        if (!(obj instanceof W)) {
            if (obj instanceof L) {
                return ((L) obj).a() ? "Active" : "New";
            }
            return obj instanceof C0115o ? "Cancelled" : "Completed";
        }
        W w4 = (W) obj;
        if (w4.e()) {
            return "Cancelling";
        }
        return W.f2362b.get(w4) != 0 ? "Completing" : "Active";
    }

    public boolean A(Throwable th) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [U3.T, U3.k, Z3.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [U3.C, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r5v8, types: [U3.Y, Z3.j] */
    public final void C(O o4) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        int iN;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2366l;
        Z z4 = Z.f2367a;
        if (o4 == null) {
            atomicReferenceFieldUpdater2.set(this, z4);
            return;
        }
        X x = (X) o4;
        do {
            atomicReferenceFieldUpdater = f2365k;
            iN = x.N(atomicReferenceFieldUpdater.get(x));
            if (iN == 0) {
                break;
            }
        } while (iN != 1);
        ?? c0111k = new C0111k(this);
        c0111k.d = x;
        loop1: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(x);
            if (!(obj instanceof E)) {
                Throwable thC = null;
                if (obj instanceof L) {
                    ?? D4 = ((L) obj).d();
                    if (D4 != 0) {
                        if (!D4.e(c0111k, 7)) {
                            boolean zE = D4.e(c0111k, 3);
                            Object obj2 = atomicReferenceFieldUpdater.get(x);
                            if (obj2 instanceof W) {
                                thC = ((W) obj2).c();
                            } else {
                                C0115o c0115o = obj2 instanceof C0115o ? (C0115o) obj2 : null;
                                if (c0115o != null) {
                                    thC = c0115o.f2391a;
                                }
                            }
                            c0111k.l(thC);
                            if (!zE) {
                                break;
                            } else {
                                break;
                            }
                        }
                        break;
                    }
                    K3.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    x.M((T) obj);
                } else {
                    Object obj3 = atomicReferenceFieldUpdater.get(x);
                    C0115o c0115o2 = obj3 instanceof C0115o ? (C0115o) obj3 : null;
                    c0111k.l(c0115o2 != null ? c0115o2.f2391a : null);
                }
                c0111k = z4;
                break;
            }
            E e5 = (E) obj;
            if (e5.f2344a) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(x, obj, c0111k)) {
                        break loop1;
                    }
                } while (atomicReferenceFieldUpdater.get(x) == obj);
            } else {
                x.L(e5);
            }
        }
        atomicReferenceFieldUpdater2.set(this, c0111k);
        if (atomicReferenceFieldUpdater.get(this) instanceof L) {
            return;
        }
        c0111k.b();
        atomicReferenceFieldUpdater2.set(this, z4);
    }

    public final C D(boolean z4, T t4) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z5;
        boolean zE;
        t4.d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f2365k;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z6 = obj instanceof E;
            Z z7 = Z.f2367a;
            z5 = true;
            if (!z6) {
                if (!(obj instanceof L)) {
                    z5 = false;
                    break;
                }
                L l3 = (L) obj;
                Y yD = l3.d();
                if (yD == null) {
                    K3.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    M((T) obj);
                } else {
                    if (t4.k()) {
                        W w4 = l3 instanceof W ? (W) l3 : null;
                        Throwable thC = w4 != null ? w4.c() : null;
                        if (thC == null) {
                            zE = yD.e(t4, 5);
                        } else if (z4) {
                            t4.l(thC);
                            return z7;
                        }
                    } else {
                        zE = yD.e(t4, 1);
                    }
                    if (zE) {
                        break;
                    }
                }
            } else {
                E e5 = (E) obj;
                if (e5.f2344a) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, t4)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                } else {
                    L(e5);
                }
            }
            return z7;
        }
        if (z5) {
            return t4;
        }
        if (z4) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C0115o c0115o = obj2 instanceof C0115o ? (C0115o) obj2 : null;
            t4.l(c0115o != null ? c0115o.f2391a : null);
        }
        return z7;
    }

    public boolean E() {
        return this instanceof C0103c;
    }

    public final boolean F(Object obj) {
        Object objP;
        do {
            objP = P(f2365k.get(this), obj);
            if (objP == AbstractC0121v.f2403c) {
                return false;
            }
            if (objP == AbstractC0121v.d) {
                return true;
            }
        } while (objP == AbstractC0121v.f2404e);
        m(objP);
        return true;
    }

    public final Object G(Object obj) {
        Object objP;
        do {
            objP = P(f2365k.get(this), obj);
            if (objP == AbstractC0121v.f2403c) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0115o c0115o = obj instanceof C0115o ? (C0115o) obj : null;
                throw new IllegalStateException(str, c0115o != null ? c0115o.f2391a : null);
            }
        } while (objP == AbstractC0121v.f2404e);
        return objP;
    }

    public final void I(Y y, Throwable th) {
        y.e(new Z3.h(4), 4);
        Object obj = Z3.j.f3298a.get(y);
        K3.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        Q1.a aVar = null;
        for (Z3.j jVarH = (Z3.j) obj; !jVarH.equals(y); jVarH = jVarH.h()) {
            if ((jVarH instanceof T) && ((T) jVarH).k()) {
                try {
                    ((T) jVarH).l(th);
                } catch (Throwable th2) {
                    if (aVar != null) {
                        p093w.j.a(aVar, th2);
                    } else {
                        aVar = new Q1.a("Exception in completion handler " + jVarH + " for " + this, th2);
                    }
                }
            }
        }
        if (aVar != null) {
            B(aVar);
        }
        q(th);
    }

    public final void L(E e5) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Y y = new Y();
        Object k4 = y;
        if (!e5.f2344a) {
            k4 = new K(y);
        }
        do {
            atomicReferenceFieldUpdater = f2365k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, e5, k4)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == e5);
    }

    public final void M(T t4) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Y y = new Y();
        t4.getClass();
        Z3.j.f3299b.set(y, t4);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = Z3.j.f3298a;
        atomicReferenceFieldUpdater2.set(y, t4);
        loop0: while (atomicReferenceFieldUpdater2.get(t4) == t4) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(t4, t4, y)) {
                    y.g(t4);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(t4) == t4);
        }
        Z3.j jVarH = t4.h();
        do {
            atomicReferenceFieldUpdater = f2365k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, t4, jVarH)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == t4);
    }

    public final int N(Object obj) {
        boolean z4 = obj instanceof E;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2365k;
        if (z4) {
            if (((E) obj).f2344a) {
                return 0;
            }
            E e5 = AbstractC0121v.f2407i;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, e5)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            return 1;
        }
        if (!(obj instanceof K)) {
            return 0;
        }
        Y y = ((K) obj).f2352a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, y)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        return 1;
    }

    public final Object P(Object obj, Object obj2) {
        if (!(obj instanceof L)) {
            return AbstractC0121v.f2403c;
        }
        if (((obj instanceof E) || (obj instanceof T)) && !(obj instanceof C0111k) && !(obj2 instanceof C0115o)) {
            L l3 = (L) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2365k;
            Object m4 = obj2 instanceof L ? new M((L) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, l3, m4)) {
                if (atomicReferenceFieldUpdater.get(this) != l3) {
                    return AbstractC0121v.f2404e;
                }
            }
            J(obj2);
            t(l3, obj2);
            return obj2;
        }
        L l4 = (L) obj;
        Y yZ = z(l4);
        if (yZ == null) {
            return AbstractC0121v.f2404e;
        }
        W w4 = l4 instanceof W ? (W) l4 : null;
        if (w4 == null) {
            w4 = new W(yZ, null);
        }
        synchronized (w4) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = W.f2362b;
            if (atomicIntegerFieldUpdater.get(w4) != 0) {
                return AbstractC0121v.f2403c;
            }
            atomicIntegerFieldUpdater.set(w4, 1);
            if (w4 != l4) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2365k;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, l4, w4)) {
                    if (atomicReferenceFieldUpdater2.get(this) != l4) {
                        return AbstractC0121v.f2404e;
                    }
                }
            }
            boolean zE = w4.e();
            C0115o c0115o = obj2 instanceof C0115o ? (C0115o) obj2 : null;
            if (c0115o != null) {
                w4.b(c0115o.f2391a);
            }
            Throwable thC = zE ? null : w4.c();
            if (thC != null) {
                I(yZ, thC);
            }
            C0111k c0111kH = H(yZ);
            if (c0111kH != null && Q(w4, c0111kH, obj2)) {
                return AbstractC0121v.d;
            }
            yZ.e(new Z3.h(2), 2);
            C0111k c0111kH2 = H(yZ);
            return (c0111kH2 == null || !Q(w4, c0111kH2, obj2)) ? v(w4, obj2) : AbstractC0121v.d;
        }
    }

    public final boolean Q(W w4, C0111k c0111k, Object obj) {
        while (AbstractC0121v.f(c0111k.f2385e, false, new V(this, w4, c0111k, obj)) == Z.f2367a) {
            c0111k = H(c0111k);
            if (c0111k == null) {
                return false;
            }
        }
        return true;
    }

    @Override // U3.O
    public boolean a() {
        Object obj = f2365k.get(this);
        return (obj instanceof L) && ((L) obj).a();
    }

    @Override // U3.O
    public void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new P(r(), null, this);
        }
        p(cancellationException);
    }

    @Override // p106z3.h
    public final p106z3.f c(p106z3.g gVar) {
        return p093w.j.k(this, gVar);
    }

    @Override // p106z3.h
    public final p106z3.h f(p106z3.g gVar) {
        return p093w.j.l(this, gVar);
    }

    @Override // p106z3.f
    public final p106z3.g getKey() {
        return C0118s.f2397l;
    }

    @Override // p106z3.h
    public final Object i(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p106z3.h
    public final p106z3.h l(p106z3.h hVar) {
        K3.i.e(hVar, "context");
        return hVar == p106z3.i.f9439k ? this : (p106z3.h) hVar.i(this, new C0116p(8));
    }

    public void n(Object obj) {
        m(obj);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[PHI: r0
      0x0041: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v13 java.lang.Object) binds: [B:3:0x0008, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067 A[Catch: all -> 0x006d, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x0052, B:29:0x0067, B:34:0x006f, B:36:0x0078, B:37:0x007c), top: B:81:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x006f A[Catch: all -> 0x006d, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x0052, B:29:0x0067, B:34:0x006f, B:36:0x0078, B:37:0x007c), top: B:81:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0078 A[Catch: all -> 0x006d, TryCatch #0 {, blocks: (B:24:0x0052, B:29:0x0067, B:34:0x006f, B:36:0x0078, B:37:0x007c), top: B:81:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x008f  */
    /* JADX WARN: Code duplicated, block: B:46:0x009b  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x010c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[LOOP:2: B:56:0x00ba->B:98:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0045, please report this as an issue */
    public final boolean o(Object obj) {
        Throwable thU;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        W w4;
        boolean z4;
        Throwable thC;
        Y.a aVar;
        L l3;
        Y yZ;
        W w5;
        Object objP;
        Object objP2 = AbstractC0121v.f2403c;
        if (y()) {
            do {
                Object obj3 = f2365k.get(this);
                if (obj3 instanceof L) {
                    if (obj3 instanceof W) {
                        W w6 = (W) obj3;
                        w6.getClass();
                        if (W.f2362b.get(w6) != 0) {
                        }
                    }
                    objP2 = P(obj3, new C0115o(u(obj), false));
                }
                objP2 = AbstractC0121v.f2403c;
                break;
            } while (objP2 == AbstractC0121v.f2404e);
            if (objP2 != AbstractC0121v.d) {
                if (objP2 == AbstractC0121v.f2403c) {
                    thU = null;
                    loop1: while (true) {
                        atomicReferenceFieldUpdater = f2365k;
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 instanceof W) {
                            synchronized (obj2) {
                                w4 = (W) obj2;
                                w4.getClass();
                                if (W.d.get(w4) == AbstractC0121v.g) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    aVar = AbstractC0121v.f2405f;
                                } else {
                                    boolean zE = ((W) obj2).e();
                                    if (thU == null) {
                                        thU = u(obj);
                                    }
                                    ((W) obj2).b(thU);
                                    thC = zE ? null : ((W) obj2).c();
                                    if (thC != null) {
                                        I(((W) obj2).f2364a, thC);
                                    }
                                    aVar = AbstractC0121v.f2403c;
                                }
                            }
                        } else if (obj2 instanceof L) {
                            if (thU == null) {
                                thU = u(obj);
                            }
                            l3 = (L) obj2;
                            if (l3.a()) {
                                yZ = z(l3);
                                if (yZ == null) {
                                    continue;
                                } else {
                                    w5 = new W(yZ, thU);
                                    while (true) {
                                        if (atomicReferenceFieldUpdater.compareAndSet(this, l3, w5)) {
                                            I(yZ, thU);
                                            aVar = AbstractC0121v.f2403c;
                                        } else if (atomicReferenceFieldUpdater.get(this) != l3) {
                                        }
                                    }
                                }
                            } else {
                                objP = P(obj2, new C0115o(thU, false));
                                if (objP != AbstractC0121v.f2403c) {
                                    throw new IllegalStateException(("Cannot happen in " + obj2).toString());
                                }
                                if (objP != AbstractC0121v.f2404e) {
                                    objP2 = objP;
                                    break;
                                }
                            }
                        } else {
                            aVar = AbstractC0121v.f2405f;
                        }
                        objP2 = aVar;
                        break;
                    }
                }
                if (objP2 != AbstractC0121v.f2403c && objP2 != AbstractC0121v.d) {
                    if (objP2 == AbstractC0121v.f2405f) {
                        return false;
                    }
                    m(objP2);
                    return true;
                }
            }
        } else {
            if (objP2 == AbstractC0121v.f2403c) {
                thU = null;
                loop1: while (true) {
                    atomicReferenceFieldUpdater = f2365k;
                    obj2 = atomicReferenceFieldUpdater.get(this);
                    if (obj2 instanceof W) {
                        synchronized (obj2) {
                            w4 = (W) obj2;
                            w4.getClass();
                            if (W.d.get(w4) == AbstractC0121v.g) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                aVar = AbstractC0121v.f2405f;
                            } else {
                                boolean zE2 = ((W) obj2).e();
                                if (thU == null) {
                                    thU = u(obj);
                                }
                                ((W) obj2).b(thU);
                                if (zE2) {
                                }
                                if (thC != null) {
                                    I(((W) obj2).f2364a, thC);
                                }
                                aVar = AbstractC0121v.f2403c;
                            }
                        }
                    } else if (obj2 instanceof L) {
                        if (thU == null) {
                            thU = u(obj);
                        }
                        l3 = (L) obj2;
                        if (l3.a()) {
                            yZ = z(l3);
                            if (yZ == null) {
                                continue;
                            } else {
                                w5 = new W(yZ, thU);
                                while (true) {
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, l3, w5)) {
                                        I(yZ, thU);
                                        aVar = AbstractC0121v.f2403c;
                                    } else if (atomicReferenceFieldUpdater.get(this) != l3) {
                                    }
                                }
                            }
                        } else {
                            objP = P(obj2, new C0115o(thU, false));
                            if (objP != AbstractC0121v.f2403c) {
                                throw new IllegalStateException(("Cannot happen in " + obj2).toString());
                            }
                            if (objP != AbstractC0121v.f2404e) {
                                objP2 = objP;
                                break;
                            }
                        }
                    } else {
                        aVar = AbstractC0121v.f2405f;
                    }
                    objP2 = aVar;
                    break;
                }
            }
            if (objP2 != AbstractC0121v.f2403c) {
                if (objP2 == AbstractC0121v.f2405f) {
                    return false;
                }
                m(objP2);
                return true;
            }
        }
        return true;
    }

    public void p(CancellationException cancellationException) {
        o(cancellationException);
    }

    public final boolean q(Throwable th) {
        if (E()) {
            return true;
        }
        boolean z4 = th instanceof CancellationException;
        InterfaceC0110j interfaceC0110j = (InterfaceC0110j) f2366l.get(this);
        if (interfaceC0110j == null || interfaceC0110j == Z.f2367a) {
            return z4;
        }
        return interfaceC0110j.c(th) || z4;
    }

    public String r() {
        return "Job was cancelled";
    }

    public boolean s(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return o(th) && x();
    }

    public final void t(L l3, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2366l;
        InterfaceC0110j interfaceC0110j = (InterfaceC0110j) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0110j != null) {
            interfaceC0110j.b();
            atomicReferenceFieldUpdater.set(this, Z.f2367a);
        }
        Q1.a aVar = null;
        C0115o c0115o = obj instanceof C0115o ? (C0115o) obj : null;
        Throwable th = c0115o != null ? c0115o.f2391a : null;
        if (l3 instanceof T) {
            try {
                ((T) l3).l(th);
                return;
            } catch (Throwable th2) {
                B(new Q1.a("Exception in completion handler " + l3 + " for " + this, th2));
                return;
            }
        }
        Y yD = l3.d();
        if (yD != null) {
            yD.e(new Z3.h(1), 1);
            Object obj2 = Z3.j.f3298a.get(yD);
            K3.i.c(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (Z3.j jVarH = (Z3.j) obj2; !jVarH.equals(yD); jVarH = jVarH.h()) {
                if (jVarH instanceof T) {
                    try {
                        ((T) jVarH).l(th);
                    } catch (Throwable th3) {
                        if (aVar != null) {
                            p093w.j.a(aVar, th3);
                        } else {
                            aVar = new Q1.a("Exception in completion handler " + jVarH + " for " + this, th3);
                        }
                    }
                }
            }
            if (aVar != null) {
                B(aVar);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + O(f2365k.get(this)) + '}');
        sb.append('@');
        sb.append(AbstractC0121v.c(this));
        return sb.toString();
    }

    public final Throwable u(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        X x = (X) ((b0) obj);
        Object obj2 = f2365k.get(x);
        if (obj2 instanceof W) {
            thC = ((W) obj2).c();
        } else if (obj2 instanceof C0115o) {
            thC = ((C0115o) obj2).f2391a;
        } else {
            if (obj2 instanceof L) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        return cancellationException == null ? new P("Parent job is ".concat(O(obj2)), thC, x) : cancellationException;
    }

    public final Object v(W w4, Object obj) {
        Object obj2 = null;
        Throwable p2 = null;
        C0115o c0115o = obj instanceof C0115o ? (C0115o) obj : null;
        Throwable th = c0115o != null ? c0115o.f2391a : null;
        synchronized (w4) {
            w4.e();
            ArrayList<Throwable> arrayListF = w4.f(th);
            if (!arrayListF.isEmpty()) {
                for (Object obj3 : arrayListF) {
                    if (!(((Throwable) obj3) instanceof CancellationException)) {
                        obj2 = obj3;
                        break;
                    }
                }
                p2 = (Throwable) obj2;
                if (p2 == null) {
                    p2 = (Throwable) arrayListF.get(0);
                }
            } else if (w4.e()) {
                p2 = new P(r(), null, this);
            }
            if (p2 != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                for (Throwable th2 : arrayListF) {
                    if (th2 != p2 && th2 != p2 && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        p093w.j.a(p2, th2);
                    }
                }
            }
        }
        if (p2 != null && p2 != th) {
            obj = new C0115o(p2, false);
        }
        if (p2 != null && (q(p2) || A(p2))) {
            K3.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0115o.f2390b.compareAndSet((C0115o) obj, 0, 1);
        }
        J(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2365k;
        Object m4 = obj instanceof L ? new M((L) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, w4, m4) && atomicReferenceFieldUpdater.get(this) == w4) {
        }
        t(w4, obj);
        return obj;
    }

    public final CancellationException w() {
        CancellationException cancellationException;
        Object obj = f2365k.get(this);
        if (!(obj instanceof W)) {
            if (obj instanceof L) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C0115o)) {
                return new P(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C0115o) obj).f2391a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new P(r(), th, this) : cancellationException;
        }
        Throwable thC = ((W) obj).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = r();
        }
        return new P(strConcat, thC, this);
    }

    public boolean x() {
        return true;
    }

    public boolean y() {
        return this instanceof C0113m;
    }

    public final Y z(L l3) {
        Y yD = l3.d();
        if (yD != null) {
            return yD;
        }
        if (l3 instanceof E) {
            return new Y();
        }
        if (l3 instanceof T) {
            M((T) l3);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + l3).toString());
    }

    public void K() {
    }

    public void B(Q1.a aVar) {
        throw aVar;
    }

    public void J(Object obj) {
    }

    public void m(Object obj) {
    }
}
