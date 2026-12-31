package W3;

import K3.u;
import U.C0092q;
import U3.AbstractC0121v;
import U3.C0107g;
import U3.InterfaceC0105e;
import U3.j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public class c implements g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f2684l = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f2685m = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f2686o = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2687p = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2688q = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2689r = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2690s = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2691t = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2692k;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public c(int i4) {
        this.f2692k = i4;
        if (i4 < 0) {
            throw new IllegalArgumentException(A2.j.j("Invalid channel capacity: ", i4, ", should be >=0").toString());
        }
        k kVar = e.f2694a;
        this.bufferEnd$volatile = i4 != 0 ? i4 != Integer.MAX_VALUE ? i4 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = n.get(this);
        k kVar2 = new k(0L, null, this, 3);
        this.sendSegment$volatile = kVar2;
        this.receiveSegment$volatile = kVar2;
        if (u()) {
            kVar2 = e.f2694a;
            K3.i.c(kVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = kVar2;
        this._closeCause$volatile = e.f2709s;
    }

    public static final k a(c cVar, long j4, k kVar) {
        Object objB;
        c cVar2;
        k kVar2 = e.f2694a;
        d dVar = d.f2693s;
        loop0: while (true) {
            objB = Z3.a.b(kVar, j4, dVar);
            if (!Z3.a.e(objB)) {
                Z3.r rVarC = Z3.a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2687p;
                    Z3.r rVar = (Z3.r) atomicReferenceFieldUpdater.get(cVar);
                    if (rVar.f3310c >= rVarC.f3310c) {
                        break loop0;
                    }
                    if (!rVarC.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(cVar, rVar, rVarC)) {
                            if (!rVar.e()) {
                                break loop0;
                            }
                            rVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(cVar) == rVar);
                    if (rVarC.e()) {
                        rVarC.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zE = Z3.a.e(objB);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2685m;
        if (zE) {
            cVar.s();
            if (kVar.f3310c * ((long) e.f2695b) < atomicLongFieldUpdater.get(cVar)) {
                kVar.a();
                return null;
            }
        } else {
            k kVar3 = (k) Z3.a.c(objB);
            long j5 = kVar3.f3310c;
            if (j5 <= j4) {
                return kVar3;
            }
            long j6 = ((long) e.f2695b) * j5;
            while (true) {
                long j7 = f2684l.get(cVar);
                long j8 = 1152921504606846975L & j7;
                if (j8 >= j6) {
                    cVar2 = cVar;
                    break;
                }
                cVar2 = cVar;
                if (f2684l.compareAndSet(cVar2, j7, (((long) ((int) (j7 >> 60))) << 60) + j8)) {
                    break;
                }
                cVar = cVar2;
            }
            if (j5 * ((long) e.f2695b) < atomicLongFieldUpdater.get(cVar2)) {
                kVar3.a();
            }
        }
        return null;
    }

    public static final void c(c cVar, Object obj, C0107g c0107g) {
        c0107g.resumeWith(p095w1.g.e(cVar.o()));
    }

    public static final int d(c cVar, k kVar, int i4, Object obj, long j4, Object obj2, boolean z4) {
        kVar.m(i4, obj);
        if (z4) {
            return cVar.B(kVar, i4, obj, j4, obj2, z4);
        }
        Object objK = kVar.k(i4);
        if (objK == null) {
            if (cVar.e(j4)) {
                if (kVar.j(i4, null, e.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (kVar.j(i4, null, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof j0) {
            kVar.m(i4, null);
            if (cVar.y(objK, obj)) {
                kVar.n(i4, e.f2700i);
                return 0;
            }
            Y.a aVar = e.f2702k;
            if (kVar.f2716f.getAndSet((i4 * 2) + 1, aVar) == aVar) {
                return 5;
            }
            kVar.l(i4, true);
            return 5;
        }
        return cVar.B(kVar, i4, obj, j4, obj2, z4);
    }

    public static void q(c cVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2686o;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public static boolean z(Object obj) {
        if (!(obj instanceof InterfaceC0105e)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        K3.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC0105e interfaceC0105e = (InterfaceC0105e) obj;
        k kVar = e.f2694a;
        Y.a aVarH = interfaceC0105e.h(p097w3.h.f9088a, null);
        if (aVarH == null) {
            return false;
        }
        interfaceC0105e.k(aVarH);
        return true;
    }

    public final Object A(k kVar, int i4, long j4, Object obj) {
        AtomicReferenceArray atomicReferenceArray = kVar.f2716f;
        Object objK = kVar.k(i4);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2684l;
        if (objK == null) {
            if (j4 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return e.n;
                }
                if (kVar.j(i4, objK, obj)) {
                    k();
                    return e.f2704m;
                }
            }
        } else if (objK == e.d && kVar.j(i4, objK, e.f2700i)) {
            k();
            Object obj2 = atomicReferenceArray.get(i4 * 2);
            kVar.m(i4, null);
            return obj2;
        }
        while (true) {
            Object objK2 = kVar.k(i4);
            if (objK2 == null || objK2 == e.f2697e) {
                if (j4 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (kVar.j(i4, objK2, e.f2699h)) {
                        k();
                        return e.f2705o;
                    }
                } else {
                    if (obj == null) {
                        return e.n;
                    }
                    if (kVar.j(i4, objK2, obj)) {
                        k();
                        return e.f2704m;
                    }
                }
            } else if (objK2 != e.d) {
                Y.a aVar = e.f2701j;
                if (objK2 == aVar) {
                    return e.f2705o;
                }
                if (objK2 == e.f2699h) {
                    return e.f2705o;
                }
                if (objK2 == e.f2703l) {
                    k();
                    return e.f2705o;
                }
                if (objK2 != e.g && kVar.j(i4, objK2, e.f2698f)) {
                    boolean z4 = objK2 instanceof t;
                    if (z4) {
                        objK2 = ((t) objK2).f2720a;
                    }
                    if (z(objK2)) {
                        kVar.n(i4, e.f2700i);
                        k();
                        Object obj3 = atomicReferenceArray.get(i4 * 2);
                        kVar.m(i4, null);
                        return obj3;
                    }
                    kVar.n(i4, aVar);
                    kVar.h();
                    if (z4) {
                        k();
                    }
                    return e.f2705o;
                }
            } else if (kVar.j(i4, objK2, e.f2700i)) {
                k();
                Object obj4 = atomicReferenceArray.get(i4 * 2);
                kVar.m(i4, null);
                return obj4;
            }
        }
    }

    public final int B(k kVar, int i4, Object obj, long j4, Object obj2, boolean z4) {
        while (true) {
            Object objK = kVar.k(i4);
            if (objK == null) {
                if (!e(j4) || z4) {
                    if (z4) {
                        if (kVar.j(i4, null, e.f2701j)) {
                            kVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (kVar.j(i4, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (kVar.j(i4, null, e.d)) {
                    break;
                }
            } else {
                if (objK != e.f2697e) {
                    Y.a aVar = e.f2702k;
                    if (objK == aVar) {
                        kVar.m(i4, null);
                        return 5;
                    }
                    if (objK == e.f2699h) {
                        kVar.m(i4, null);
                        return 5;
                    }
                    if (objK == e.f2703l) {
                        kVar.m(i4, null);
                        s();
                        return 4;
                    }
                    kVar.m(i4, null);
                    if (objK instanceof t) {
                        objK = ((t) objK).f2720a;
                    }
                    if (y(objK, obj)) {
                        kVar.n(i4, e.f2700i);
                        return 0;
                    }
                    if (kVar.f2716f.getAndSet((i4 * 2) + 1, aVar) != aVar) {
                        kVar.l(i4, true);
                    }
                    return 5;
                }
                if (kVar.j(i4, objK, e.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void C(long j4) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        c cVar = this;
        if (cVar.u()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = n;
            if (atomicLongFieldUpdater.get(cVar) > j4) {
                break;
            } else {
                cVar = this;
            }
        }
        int i4 = e.f2696c;
        int i5 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f2686o;
            if (i5 < i4) {
                long j5 = atomicLongFieldUpdater.get(cVar);
                if (j5 == (4611686018427387903L & atomicLongFieldUpdater2.get(cVar)) && j5 == atomicLongFieldUpdater.get(cVar)) {
                    return;
                } else {
                    i5++;
                }
            } else {
                while (true) {
                    long j6 = atomicLongFieldUpdater2.get(cVar);
                    if (atomicLongFieldUpdater2.compareAndSet(cVar, j6, (j6 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        cVar = this;
                    }
                }
                while (true) {
                    long j7 = atomicLongFieldUpdater.get(cVar);
                    long j8 = atomicLongFieldUpdater2.get(cVar);
                    long j9 = j8 & 4611686018427387903L;
                    boolean z4 = (j8 & 4611686018427387904L) != 0;
                    if (j7 == j9 && j7 == atomicLongFieldUpdater.get(cVar)) {
                        break;
                    }
                    if (z4) {
                        cVar = this;
                    } else {
                        cVar = this;
                        atomicLongFieldUpdater2.compareAndSet(cVar, j8, 4611686018427387904L + j9);
                    }
                }
                while (true) {
                    long j10 = atomicLongFieldUpdater2.get(cVar);
                    if (atomicLongFieldUpdater2.compareAndSet(cVar, j10, j10 & 4611686018427387903L)) {
                        return;
                    } else {
                        cVar = this;
                    }
                }
            }
        }
    }

    @Override // W3.r
    public final void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        f(cancellationException, true);
    }

    public final boolean e(long j4) {
        return j4 < n.get(this) || j4 < f2685m.get(this) + ((long) this.f2692k);
    }

    public final boolean f(Throwable th, boolean z4) {
        c cVar;
        boolean z5;
        long j4;
        long j5;
        long j6;
        Object obj;
        long j7;
        long j8;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2684l;
        if (!z4) {
            cVar = this;
            break;
        }
        do {
            j8 = atomicLongFieldUpdater.get(this);
            if (((int) (j8 >> 60)) != 0) {
                cVar = this;
                break;
            }
            k kVar = e.f2694a;
            cVar = this;
        } while (!atomicLongFieldUpdater.compareAndSet(cVar, j8, (j8 & 1152921504606846975L) + (((long) 1) << 60)));
        Y.a aVar = e.f2709s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2690s;
            if (atomicReferenceFieldUpdater.compareAndSet(this, aVar, th)) {
                z5 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != aVar) {
                z5 = false;
                break;
            }
        }
        if (z4) {
            do {
                j7 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j7, (((long) 3) << 60) + (j7 & 1152921504606846975L)));
        } else {
            do {
                j4 = atomicLongFieldUpdater.get(this);
                int i4 = (int) (j4 >> 60);
                if (i4 == 0) {
                    j5 = j4 & 1152921504606846975L;
                    j6 = 2;
                } else {
                    if (i4 != 1) {
                        break;
                    }
                    j5 = j4 & 1152921504606846975L;
                    j6 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j4, (j6 << 60) + j5));
        }
        s();
        if (z5) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2691t;
                obj = atomicReferenceFieldUpdater2.get(this);
                Y.a aVar2 = obj == null ? e.f2707q : e.f2708r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, aVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                u.a(1, obj);
                ((Function1) obj).invoke(m());
                return z5;
            }
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0170  */
    /* JADX WARN: Code duplicated, block: B:94:0x0173 A[RETURN] */
    @Override // W3.s
    public Object g(Object obj, p106z3.c cVar) throws Throwable {
        p097w3.h hVar;
        Object objR;
        A3.a aVar;
        Object obj2;
        c cVar2;
        k kVar;
        boolean z4;
        c cVar3 = this;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2687p;
        k kVar2 = (k) atomicReferenceFieldUpdater.get(cVar3);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f2684l;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(cVar3);
            long j4 = andIncrement & 1152921504606846975L;
            boolean zR = cVar3.r(andIncrement, false);
            int i4 = e.f2695b;
            long j5 = i4;
            long j6 = j4 / j5;
            int i5 = (int) (j4 % j5);
            long j7 = kVar2.f3310c;
            hVar = p097w3.h.f9088a;
            if (j7 != j6) {
                k kVarA = a(cVar3, j6, kVar2);
                if (kVarA != null) {
                    kVar2 = kVarA;
                } else if (zR) {
                    Object objW = w(obj, cVar);
                    if (objW != A3.a.f67k) {
                        break;
                    }
                    return objW;
                }
            }
            int iD = d(cVar3, kVar2, i5, obj, j4, null, zR);
            if (iD == 0) {
                kVar2.a();
                return hVar;
            }
            if (iD == 1) {
                break;
            }
            if (iD != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f2685m;
                if (iD == 3) {
                    C0107g c0107gD = AbstractC0121v.d(p000a.a.U(cVar));
                    Object obj3 = obj;
                    try {
                        int iD2 = d(cVar3, kVar2, i5, obj3, j4, c0107gD, false);
                        try {
                            if (iD2 != 0) {
                                if (iD2 == 1) {
                                    c0107gD.resumeWith(hVar);
                                } else if (iD2 != 2) {
                                    if (iD2 != 4) {
                                        String str = "unexpected";
                                        if (iD2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        kVar2.a();
                                        k kVar3 = (k) atomicReferenceFieldUpdater.get(cVar3);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(cVar3);
                                            long j8 = andIncrement2 & 1152921504606846975L;
                                            boolean zR2 = cVar3.r(andIncrement2, false);
                                            int i6 = e.f2695b;
                                            atomicLongFieldUpdater = atomicLongFieldUpdater;
                                            long j9 = i6;
                                            str = str;
                                            long j10 = j8 / j9;
                                            int i7 = (int) (j8 % j9);
                                            atomicLongFieldUpdater2 = atomicLongFieldUpdater2;
                                            if (kVar3.f3310c != j10) {
                                                k kVarA2 = a(cVar3, j10, kVar3);
                                                if (kVarA2 != null) {
                                                    z4 = zR2;
                                                    kVar = kVarA2;
                                                } else if (zR2) {
                                                    c(cVar3, obj3, c0107gD);
                                                    break;
                                                }
                                            } else {
                                                kVar = kVar3;
                                                z4 = zR2;
                                            }
                                            int iD3 = d(cVar3, kVar, i7, obj3, j8, c0107gD, z4);
                                            Object obj4 = obj3;
                                            cVar2 = cVar3;
                                            k kVar4 = kVar;
                                            obj2 = obj4;
                                            if (iD3 == 0) {
                                                kVar4.a();
                                            } else if (iD3 != 1) {
                                                if (iD3 == 2) {
                                                    if (!z4) {
                                                        c0107gD.a(kVar4, i7 + i6);
                                                        break;
                                                    }
                                                    kVar4.h();
                                                } else {
                                                    if (iD3 == 3) {
                                                        throw new IllegalStateException(str);
                                                    }
                                                    if (iD3 != 4) {
                                                        if (iD3 == 5) {
                                                            kVar4.a();
                                                        }
                                                        kVar3 = kVar4;
                                                        cVar3 = cVar2;
                                                        obj3 = obj2;
                                                    } else if (j8 < atomicLongFieldUpdater2.get(cVar2)) {
                                                        kVar4.a();
                                                    }
                                                }
                                            }
                                        }
                                        c0107gD.y();
                                        throw th;
                                    }
                                    obj2 = obj3;
                                    cVar2 = cVar3;
                                    if (j4 < atomicLongFieldUpdater2.get(cVar2)) {
                                        kVar2.a();
                                    }
                                    c(cVar2, obj2, c0107gD);
                                    break;
                                } else {
                                    c0107gD.a(kVar2, i5 + i4);
                                }
                                objR = c0107gD.r();
                                aVar = A3.a.f67k;
                                if (objR != aVar) {
                                    objR = hVar;
                                }
                                if (objR == aVar) {
                                    return objR;
                                }
                            } else {
                                kVar2.a();
                            }
                            c0107gD.resumeWith(hVar);
                            objR = c0107gD.r();
                            aVar = A3.a.f67k;
                            if (objR != aVar) {
                                objR = hVar;
                            }
                            if (objR == aVar) {
                                return objR;
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (iD == 4) {
                        if (j4 < atomicLongFieldUpdater2.get(cVar3)) {
                            kVar2.a();
                        }
                        Object objW2 = w(obj, cVar);
                        if (objW2 != A3.a.f67k) {
                            break;
                        }
                        return objW2;
                    }
                    if (iD == 5) {
                        kVar2.a();
                    }
                }
            } else if (zR) {
                kVar2.h();
                Object objW3 = w(obj, cVar);
                if (objW3 == A3.a.f67k) {
                    return objW3;
                }
            }
            return hVar;
        }
        return hVar;
    }

    public final k h(long j4) {
        Object objF;
        long j5;
        Object obj = f2689r.get(this);
        k kVar = (k) f2687p.get(this);
        if (kVar.f3310c > ((k) obj).f3310c) {
            obj = kVar;
        }
        k kVar2 = (k) f2688q.get(this);
        if (kVar2.f3310c > ((k) obj).f3310c) {
            obj = kVar2;
        }
        Z3.b bVar = (Z3.b) obj;
        loop0: while (true) {
            bVar.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Z3.b.f3285a;
            Object obj2 = atomicReferenceFieldUpdater.get(bVar);
            Y.a aVar = Z3.a.f3280a;
            objF = null;
            if (obj2 == aVar) {
                break;
            }
            Z3.b bVar2 = (Z3.b) obj2;
            if (bVar2 == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(bVar, null, aVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(bVar) == null);
            } else {
                bVar = bVar2;
            }
        }
        k kVar3 = (k) bVar;
        if (t()) {
            k kVar4 = kVar3;
            loop2: while (true) {
                int i4 = e.f2695b - 1;
                while (true) {
                    if (-1 < i4) {
                        j5 = (kVar4.f3310c * ((long) e.f2695b)) + ((long) i4);
                        if (j5 >= f2685m.get(this)) {
                            while (true) {
                                Object objK = kVar4.k(i4);
                                if (objK != null && objK != e.f2697e) {
                                    if (objK != e.d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (kVar4.j(i4, objK, e.f2703l)) {
                                    kVar4.h();
                                    break;
                                }
                            }
                            i4--;
                        }
                    } else {
                        kVar4 = (k) ((Z3.b) Z3.b.f3286b.get(kVar4));
                        if (kVar4 == null) {
                        }
                    }
                    j5 = -1;
                    break;
                }
            }
            if (j5 != -1) {
                i(j5);
            }
        }
        loop5: for (k kVar5 = kVar3; kVar5 != null; kVar5 = (k) ((Z3.b) Z3.b.f3286b.get(kVar5))) {
            for (int i5 = e.f2695b - 1; -1 < i5; i5--) {
                if ((kVar5.f3310c * ((long) e.f2695b)) + ((long) i5) < j4) {
                    break loop5;
                }
                while (true) {
                    Object objK2 = kVar5.k(i5);
                    if (objK2 != null && objK2 != e.f2697e) {
                        if (!(objK2 instanceof t)) {
                            if (!(objK2 instanceof j0)) {
                                break;
                            }
                            if (kVar5.j(i5, objK2, e.f2703l)) {
                                objF = Z3.a.f(objF, objK2);
                                kVar5.l(i5, true);
                                break;
                            }
                        } else {
                            if (kVar5.j(i5, objK2, e.f2703l)) {
                                objF = Z3.a.f(objF, ((t) objK2).f2720a);
                                kVar5.l(i5, true);
                                break;
                            }
                        }
                    } else {
                        if (kVar5.j(i5, objK2, e.f2703l)) {
                            kVar5.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objF != null) {
            if (!(objF instanceof ArrayList)) {
                x((j0) objF, true);
                return kVar3;
            }
            ArrayList arrayList = (ArrayList) objF;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                x((j0) arrayList.get(size), true);
            }
        }
        return kVar3;
    }

    public final void i(long j4) {
        k kVar = (k) f2688q.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f2685m;
            long j5 = atomicLongFieldUpdater.get(this);
            if (j4 < Math.max(((long) this.f2692k) + j5, n.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j5, 1 + j5)) {
                long j6 = e.f2695b;
                long j7 = j5 / j6;
                int i4 = (int) (j5 % j6);
                if (kVar.f3310c != j7) {
                    k kVarL = l(j7, kVar);
                    if (kVarL != null) {
                        kVar = kVarL;
                    }
                }
                k kVar2 = kVar;
                if (A(kVar2, i4, j5, null) != e.f2705o || j5 < p()) {
                    kVar2.a();
                }
                kVar = kVar2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x007d A[SYNTHETIC] */
    @Override // W3.s
    public Object j(Object obj) {
        int iD;
        p097w3.h hVar;
        j0 j0Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2684l;
        long j4 = atomicLongFieldUpdater.get(this);
        boolean z4 = false;
        long j5 = 1152921504606846975L;
        boolean z5 = r(j4, false) ? false : !e(j4 & 1152921504606846975L);
        i iVar = j.f2714a;
        if (z5) {
            return iVar;
        }
        Object obj2 = e.f2701j;
        k kVar = (k) f2687p.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j6 = andIncrement & j5;
            boolean zR = r(andIncrement, z4);
            int i4 = e.f2695b;
            long j7 = i4;
            long j8 = j6 / j7;
            int i5 = (int) (j6 % j7);
            if (kVar.f3310c == j8) {
                iD = d(this, kVar, i5, obj, j6, obj2, zR);
                hVar = p097w3.h.f9088a;
                if (iD != 0) {
                    kVar.a();
                    return hVar;
                }
                if (iD != 1) {
                    return hVar;
                }
                if (iD != 2) {
                    if (zR) {
                        kVar.h();
                        return new h(o());
                    }
                    if (obj2 instanceof j0) {
                        j0Var = (j0) obj2;
                    } else {
                        j0Var = null;
                    }
                    if (j0Var != null) {
                        j0Var.a(kVar, i5 + i4);
                    }
                    kVar.h();
                    return iVar;
                }
                if (iD != 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iD != 4) {
                    if (j6 < f2685m.get(this)) {
                        kVar.a();
                    }
                    return new h(o());
                }
                if (iD == 5) {
                    kVar.a();
                }
                z4 = false;
            } else {
                k kVarA = a(this, j8, kVar);
                if (kVarA != null) {
                    kVar = kVarA;
                    iD = d(this, kVar, i5, obj, j6, obj2, zR);
                    hVar = p097w3.h.f9088a;
                    if (iD != 0) {
                        kVar.a();
                        return hVar;
                    }
                    if (iD != 1) {
                        return hVar;
                    }
                    if (iD != 2) {
                        if (zR) {
                            kVar.h();
                            return new h(o());
                        }
                        if (obj2 instanceof j0) {
                            j0Var = (j0) obj2;
                        } else {
                            j0Var = null;
                        }
                        if (j0Var != null) {
                            j0Var.a(kVar, i5 + i4);
                        }
                        kVar.h();
                        return iVar;
                    }
                    if (iD != 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iD != 4) {
                        if (j6 < f2685m.get(this)) {
                            kVar.a();
                        }
                        return new h(o());
                    }
                    if (iD == 5) {
                        kVar.a();
                    }
                    z4 = false;
                } else {
                    if (zR) {
                        return new h(o());
                    }
                    z4 = false;
                }
            }
            j5 = 1152921504606846975L;
        }
    }

    public final void k() {
        Object objB;
        if (u()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2689r;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = n.getAndIncrement(this);
            long j4 = andIncrement / ((long) e.f2695b);
            if (p() <= andIncrement) {
                if (kVar.f3310c < j4 && kVar.b() != null) {
                    v(j4, kVar);
                }
                q(this);
                return;
            }
            if (kVar.f3310c != j4) {
                d dVar = d.f2693s;
                while (true) {
                    objB = Z3.a.b(kVar, j4, dVar);
                    if (!Z3.a.e(objB)) {
                        Z3.r rVarC = Z3.a.c(objB);
                        while (true) {
                            Z3.r rVar = (Z3.r) atomicReferenceFieldUpdater.get(this);
                            if (rVar.f3310c >= rVarC.f3310c) {
                                break;
                            }
                            if (!rVarC.i()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarC)) {
                                    if (!rVar.e()) {
                                        break;
                                    }
                                    rVar.d();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == rVar);
                            if (rVarC.e()) {
                                rVarC.d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                k kVar2 = null;
                if (Z3.a.e(objB)) {
                    s();
                    v(j4, kVar);
                    q(this);
                } else {
                    k kVar3 = (k) Z3.a.c(objB);
                    long j5 = kVar3.f3310c;
                    if (j5 > j4) {
                        long j6 = j5 * ((long) e.f2695b);
                        if (n.compareAndSet(this, 1 + andIncrement, j6)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f2686o;
                            if ((atomicLongFieldUpdater.addAndGet(this, j6 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            q(this);
                        }
                    } else {
                        kVar2 = kVar3;
                    }
                }
                if (kVar2 == null) {
                    continue;
                } else {
                    kVar = kVar2;
                }
            }
            int i4 = (int) (andIncrement % ((long) e.f2695b));
            Object objK = kVar.k(i4);
            boolean z4 = objK instanceof j0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f2685m;
            if (!z4 || andIncrement < atomicLongFieldUpdater2.get(this) || !kVar.j(i4, objK, e.g)) {
                while (true) {
                    Object objK2 = kVar.k(i4);
                    if (objK2 instanceof j0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (kVar.j(i4, objK2, new t((j0) objK2))) {
                                q(this);
                                return;
                            }
                        } else if (kVar.j(i4, objK2, e.g)) {
                            if (!z(objK2)) {
                                kVar.n(i4, e.f2701j);
                                kVar.h();
                                break;
                            } else {
                                kVar.n(i4, e.d);
                                q(this);
                                return;
                            }
                        }
                    } else {
                        if (objK2 == e.f2701j) {
                            break;
                        }
                        if (objK2 == null) {
                            if (kVar.j(i4, objK2, e.f2697e)) {
                                q(this);
                                return;
                            }
                        } else if (objK2 == e.d || objK2 == e.f2699h || objK2 == e.f2700i || objK2 == e.f2702k || objK2 == e.f2703l) {
                            q(this);
                            return;
                        } else if (objK2 != e.f2698f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objK2).toString());
                        }
                    }
                }
                q(this);
            } else if (z(objK)) {
                kVar.n(i4, e.d);
                q(this);
                return;
            } else {
                kVar.n(i4, e.f2701j);
                kVar.h();
                q(this);
            }
        }
    }

    public final k l(long j4, k kVar) {
        Object objB;
        long j5;
        k kVar2 = e.f2694a;
        d dVar = d.f2693s;
        loop0: while (true) {
            objB = Z3.a.b(kVar, j4, dVar);
            if (!Z3.a.e(objB)) {
                Z3.r rVarC = Z3.a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2688q;
                    Z3.r rVar = (Z3.r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.f3310c >= rVarC.f3310c) {
                        break loop0;
                    }
                    if (!rVarC.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarC)) {
                            if (!rVar.e()) {
                                break loop0;
                            }
                            rVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == rVar);
                    if (rVarC.e()) {
                        rVarC.d();
                    }
                }
            } else {
                break;
            }
        }
        if (Z3.a.e(objB)) {
            s();
            if (kVar.f3310c * ((long) e.f2695b) < p()) {
                kVar.a();
                return null;
            }
        } else {
            k kVar3 = (k) Z3.a.c(objB);
            long j6 = kVar3.f3310c;
            if (!u() && j4 <= n.get(this) / ((long) e.f2695b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2689r;
                    Z3.r rVar2 = (Z3.r) atomicReferenceFieldUpdater2.get(this);
                    if (rVar2.f3310c >= j6 || !kVar3.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, rVar2, kVar3)) {
                            if (!rVar2.e()) {
                                break loop3;
                            }
                            rVar2.d();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == rVar2);
                    if (kVar3.e()) {
                        kVar3.d();
                    }
                }
            }
            if (j6 <= j4) {
                return kVar3;
            }
            long j7 = j6 * ((long) e.f2695b);
            do {
                j5 = f2685m.get(this);
                if (j5 >= j7) {
                    break;
                }
            } while (!f2685m.compareAndSet(this, j5, j7));
            if (j6 * ((long) e.f2695b) < p()) {
                kVar3.a();
            }
        }
        return null;
    }

    public final Throwable m() {
        return (Throwable) f2690s.get(this);
    }

    public final Throwable n() {
        Throwable thM = m();
        return thM == null ? new l("Channel was closed") : thM;
    }

    public final Throwable o() {
        Throwable thM = m();
        return thM == null ? new C0092q("Channel was closed") : thM;
    }

    public final long p() {
        return f2684l.get(this) & 1152921504606846975L;
    }

    public final boolean r(long j4, boolean z4) {
        int i4 = (int) (j4 >> 60);
        if (i4 != 0 && i4 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f2685m;
            if (i4 == 2) {
                h(1152921504606846975L & j4);
                if (z4) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2688q;
                        k kVarL = (k) atomicReferenceFieldUpdater.get(this);
                        long j5 = atomicLongFieldUpdater.get(this);
                        if (p() <= j5) {
                            break;
                        }
                        long j6 = e.f2695b;
                        long j7 = j5 / j6;
                        if (kVarL.f3310c != j7 && (kVarL = l(j7, kVarL)) == null) {
                            if (((k) atomicReferenceFieldUpdater.get(this)).f3310c < j7) {
                                break;
                            }
                        } else {
                            kVarL.a();
                            int i5 = (int) (j5 % j6);
                            while (true) {
                                Object objK = kVarL.k(i5);
                                if (objK != null && objK != e.f2697e) {
                                    if (objK != e.d && (objK == e.f2701j || objK == e.f2703l || objK == e.f2700i || objK == e.f2699h || (objK != e.g && (objK == e.f2698f || j5 != atomicLongFieldUpdater.get(this))))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (kVarL.j(i5, objK, e.f2699h)) {
                                    k();
                                    break;
                                }
                            }
                            f2685m.compareAndSet(this, j5, j5 + 1);
                        }
                    }
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException(A2.j.i(i4, "unexpected close status: ").toString());
                }
                k kVarH = h(1152921504606846975L & j4);
                Object objF = null;
                loop0: do {
                    for (int i6 = e.f2695b - 1; -1 < i6; i6--) {
                        long j8 = (kVarH.f3310c * ((long) e.f2695b)) + ((long) i6);
                        while (true) {
                            Object objK2 = kVarH.k(i6);
                            if (objK2 == e.f2700i) {
                                break loop0;
                            }
                            if (objK2 != e.d) {
                                if (objK2 != e.f2697e && objK2 != null) {
                                    if (!(objK2 instanceof j0) && !(objK2 instanceof t)) {
                                        Y.a aVar = e.g;
                                        if (objK2 == aVar || objK2 == e.f2698f) {
                                            break loop0;
                                        }
                                        if (objK2 != aVar) {
                                            break;
                                        }
                                    } else {
                                        if (j8 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        j0 j0Var = objK2 instanceof t ? ((t) objK2).f2720a : (j0) objK2;
                                        if (kVarH.j(i6, objK2, e.f2703l)) {
                                            objF = Z3.a.f(objF, j0Var);
                                            kVarH.m(i6, null);
                                            kVarH.h();
                                            break;
                                        }
                                    }
                                } else {
                                    if (kVarH.j(i6, objK2, e.f2703l)) {
                                        kVarH.h();
                                        break;
                                    }
                                }
                            } else {
                                if (j8 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (kVarH.j(i6, objK2, e.f2703l)) {
                                    kVarH.m(i6, null);
                                    kVarH.h();
                                    break;
                                }
                            }
                        }
                    }
                    kVarH = (k) ((Z3.b) Z3.b.f3286b.get(kVarH));
                } while (kVarH != null);
                if (objF != null) {
                    if (objF instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objF;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            x((j0) arrayList.get(size), false);
                        }
                    } else {
                        x((j0) objF, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(f2684l.get(this), false);
    }

    public boolean t() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i4 = (int) (f2684l.get(this) >> 60);
        if (i4 == 2) {
            sb.append("closed,");
        } else if (i4 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f2692k + ',');
        sb.append("data=[");
        int i5 = 0;
        boolean z4 = true;
        List listQ = p100x3.f.q(new k[]{f2688q.get(this), f2687p.get(this), f2689r.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((k) obj) != e.f2694a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j4 = ((k) next).f3310c;
            do {
                Object next2 = it.next();
                long j5 = ((k) next2).f3310c;
                if (j4 > j5) {
                    next = next2;
                    j4 = j5;
                }
            } while (it.hasNext());
        }
        k kVar = (k) next;
        long j6 = f2685m.get(this);
        long jP = p();
        loop2: while (true) {
            int i6 = e.f2695b;
            int i7 = i5;
            while (i7 < i6) {
                long j7 = (kVar.f3310c * ((long) e.f2695b)) + ((long) i7);
                if (j7 >= jP && j7 >= j6) {
                    break loop2;
                }
                Object objK = kVar.k(i7);
                boolean z5 = z4;
                Object obj2 = kVar.f2716f.get(i7 * 2);
                if (objK instanceof InterfaceC0105e) {
                    string = (j7 >= j6 || j7 < jP) ? (j7 >= jP || j7 < j6) ? "cont" : "send" : "receive";
                } else if (objK instanceof t) {
                    string = "EB(" + objK + ')';
                } else if (K3.i.a(objK, e.f2698f) || K3.i.a(objK, e.g)) {
                    string = "resuming_sender";
                } else {
                    if (objK != null && !objK.equals(e.f2697e) && !objK.equals(e.f2700i) && !objK.equals(e.f2699h) && !objK.equals(e.f2702k) && !objK.equals(e.f2701j) && !objK.equals(e.f2703l)) {
                        string = objK.toString();
                    }
                    i7++;
                    z4 = z5;
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
                i7++;
                z4 = z5;
            }
            boolean z6 = z4;
            kVar = (k) kVar.b();
            if (kVar == null) {
                break;
            }
            z4 = z6;
            i5 = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(T3.o.V(sb)) == ',') {
            K3.i.d(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    public final boolean u() {
        long j4 = n.get(this);
        return j4 == 0 || j4 == Long.MAX_VALUE;
    }

    public final void v(long j4, k kVar) {
        k kVar2;
        k kVar3;
        while (kVar.f3310c < j4 && (kVar3 = (k) kVar.b()) != null) {
            kVar = kVar3;
        }
        while (true) {
            if (!kVar.c() || (kVar2 = (k) kVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2689r;
                    Z3.r rVar = (Z3.r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.f3310c >= kVar.f3310c) {
                        return;
                    }
                    if (!kVar.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, kVar)) {
                            if (rVar.e()) {
                                rVar.d();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == rVar);
                    if (kVar.e()) {
                        kVar.d();
                    }
                }
            } else {
                kVar = kVar2;
            }
        }
    }

    public final Object w(Object obj, p106z3.c cVar) throws Throwable {
        C0107g c0107g = new C0107g(1, p000a.a.U(cVar));
        c0107g.s();
        c0107g.resumeWith(p095w1.g.e(o()));
        Object objR = c0107g.r();
        return objR == A3.a.f67k ? objR : p097w3.h.f9088a;
    }

    public final void x(j0 j0Var, boolean z4) {
        if (j0Var instanceof InterfaceC0105e) {
            ((p106z3.c) j0Var).resumeWith(p095w1.g.e(z4 ? n() : o()));
            return;
        }
        if (!(j0Var instanceof b)) {
            throw new IllegalStateException(("Unexpected waiter: " + j0Var).toString());
        }
        b bVar = (b) j0Var;
        C0107g c0107g = bVar.f2682l;
        K3.i.b(c0107g);
        bVar.f2682l = null;
        bVar.f2681k = e.f2703l;
        Throwable thM = bVar.f2683m.m();
        if (thM == null) {
            c0107g.resumeWith(Boolean.FALSE);
        } else {
            c0107g.resumeWith(p095w1.g.e(thM));
        }
    }

    public final boolean y(Object obj, Object obj2) {
        if (!(obj instanceof b)) {
            if (!(obj instanceof InterfaceC0105e)) {
                throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
            }
            K3.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC0105e interfaceC0105e = (InterfaceC0105e) obj;
            k kVar = e.f2694a;
            Y.a aVarH = interfaceC0105e.h(obj2, null);
            if (aVarH == null) {
                return false;
            }
            interfaceC0105e.k(aVarH);
            return true;
        }
        K3.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        b bVar = (b) obj;
        C0107g c0107g = bVar.f2682l;
        K3.i.b(c0107g);
        bVar.f2682l = null;
        bVar.f2681k = obj2;
        Boolean bool = Boolean.TRUE;
        k kVar2 = e.f2694a;
        Y.a aVarH2 = c0107g.h(bool, null);
        if (aVarH2 == null) {
            return false;
        }
        c0107g.k(aVarH2);
        return true;
    }
}
