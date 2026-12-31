package W3;

import U3.AbstractC0121v;
import U3.C0107g;
import U3.j0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class b implements j0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f2681k = e.f2706p;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0107g f2682l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f2683m;

    public b(c cVar) {
        this.f2683m = cVar;
    }

    @Override // U3.j0
    public final void a(Z3.r rVar, int i4) {
        C0107g c0107g = this.f2682l;
        if (c0107g != null) {
            c0107g.a(rVar, i4);
        }
    }

    public final Object b(X3.f fVar) throws Throwable {
        k kVar;
        Boolean bool;
        k kVarL;
        Object obj = this.f2681k;
        boolean z4 = true;
        if (obj == e.f2706p || obj == e.f2703l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f2688q;
            c cVar = this.f2683m;
            k kVar2 = (k) atomicReferenceFieldUpdater.get(cVar);
            while (!cVar.r(c.f2684l.get(cVar), true)) {
                long andIncrement = c.f2685m.getAndIncrement(cVar);
                long j4 = e.f2695b;
                long j5 = andIncrement / j4;
                int i4 = (int) (andIncrement % j4);
                if (kVar2.f3310c != j5) {
                    k kVarL2 = cVar.l(j5, kVar2);
                    if (kVarL2 == null) {
                        continue;
                    } else {
                        kVar = kVarL2;
                    }
                } else {
                    kVar = kVar2;
                }
                Object objA = cVar.A(kVar, i4, andIncrement, null);
                Y.a aVar = e.f2704m;
                if (objA == aVar) {
                    throw new IllegalStateException("unreachable");
                }
                Y.a aVar2 = e.f2705o;
                if (objA == aVar2) {
                    if (andIncrement < cVar.p()) {
                        kVar.a();
                    }
                    kVar2 = kVar;
                } else if (objA == e.n) {
                    C0107g c0107gD = AbstractC0121v.d(p000a.a.U(fVar));
                    try {
                        this.f2682l = c0107gD;
                        try {
                            Object objA2 = cVar.A(kVar, i4, andIncrement, this);
                            if (objA2 != aVar) {
                                if (objA2 == aVar2) {
                                    if (andIncrement < cVar.p()) {
                                        kVar.a();
                                    }
                                    k kVar3 = (k) c.f2688q.get(cVar);
                                    while (true) {
                                        if (cVar.r(c.f2684l.get(cVar), true)) {
                                            C0107g c0107g = this.f2682l;
                                            K3.i.b(c0107g);
                                            this.f2682l = null;
                                            this.f2681k = e.f2703l;
                                            Throwable thM = cVar.m();
                                            if (thM != null) {
                                                c0107g.resumeWith(p095w1.g.e(thM));
                                                break;
                                            }
                                            c0107g.resumeWith(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = c.f2685m.getAndIncrement(cVar);
                                        long j6 = e.f2695b;
                                        long j7 = andIncrement2 / j6;
                                        int i5 = (int) (andIncrement2 % j6);
                                        if (kVar3.f3310c != j7) {
                                            kVarL = cVar.l(j7, kVar3);
                                            if (kVarL == null) {
                                            }
                                        } else {
                                            kVarL = kVar3;
                                        }
                                        Object objA3 = cVar.A(kVarL, i5, andIncrement2, this);
                                        if (objA3 == e.f2704m) {
                                            a(kVarL, i5);
                                            break;
                                        }
                                        if (objA3 == e.f2705o) {
                                            if (andIncrement2 < cVar.p()) {
                                                kVarL.a();
                                            }
                                            kVar3 = kVarL;
                                        } else {
                                            if (objA3 == e.n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            kVarL.a();
                                            this.f2681k = objA3;
                                            this.f2682l = null;
                                            bool = Boolean.TRUE;
                                        }
                                    }
                                } else {
                                    kVar.a();
                                    this.f2681k = objA2;
                                    this.f2682l = null;
                                    bool = Boolean.TRUE;
                                }
                                c0107gD.z(bool, null);
                                break;
                            }
                            a(kVar, i4);
                            Object objR = c0107gD.r();
                            A3.a aVar3 = A3.a.f67k;
                            return objR;
                        } catch (Throwable th) {
                            th = th;
                            c0107gD.y();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    kVar.a();
                    this.f2681k = objA;
                }
            }
            this.f2681k = e.f2703l;
            Throwable thM2 = cVar.m();
            if (thM2 != null) {
                int i6 = Z3.s.f3311a;
                throw thM2;
            }
            z4 = false;
        }
        return Boolean.valueOf(z4);
    }
}
