package K;

import U3.C0113m;
import U3.C0115o;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends K3.j implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ K f789k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ B2.b f790l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(K k4, B2.b bVar) {
        super(1);
        this.f789k = k4;
        this.f790l = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object hVar;
        p097w3.h hVar2;
        p097w3.h hVar3;
        Throwable th = (Throwable) obj;
        this.f789k.invoke(th);
        W3.c cVar = (W3.c) this.f790l.n;
        cVar.f(th, false);
        do {
            cVar.getClass();
            AtomicLongFieldUpdater atomicLongFieldUpdater = W3.c.f2685m;
            long j4 = atomicLongFieldUpdater.get(cVar);
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = W3.c.f2684l;
            long j5 = atomicLongFieldUpdater2.get(cVar);
            if (cVar.r(j5, true)) {
                hVar = new W3.h(cVar.m());
            } else {
                long j6 = j5 & 1152921504606846975L;
                W3.i iVar = W3.j.f2714a;
                if (j4 >= j6) {
                    hVar = iVar;
                    break;
                }
                Object obj2 = W3.e.f2702k;
                W3.k kVar = (W3.k) W3.c.f2688q.get(cVar);
                while (true) {
                    if (cVar.r(atomicLongFieldUpdater2.get(cVar), true)) {
                        hVar = new W3.h(cVar.m());
                        break;
                    }
                    long andIncrement = atomicLongFieldUpdater.getAndIncrement(cVar);
                    long j7 = W3.e.f2695b;
                    long j8 = andIncrement / j7;
                    int i4 = (int) (andIncrement % j7);
                    if (kVar.f3310c != j8) {
                        W3.k kVarL = cVar.l(j8, kVar);
                        if (kVarL == null) {
                            continue;
                        } else {
                            kVar = kVarL;
                        }
                    }
                    Object objA = cVar.A(kVar, i4, andIncrement, obj2);
                    if (objA == W3.e.f2704m) {
                        U3.j0 j0Var = obj2 instanceof U3.j0 ? (U3.j0) obj2 : null;
                        if (j0Var != null) {
                            j0Var.a(kVar, i4);
                        }
                        cVar.C(andIncrement);
                        kVar.h();
                        hVar = iVar;
                        break;
                    }
                    if (objA != W3.e.f2705o) {
                        if (objA == W3.e.n) {
                            throw new IllegalStateException("unexpected");
                        }
                        kVar.a();
                        hVar = objA;
                        break;
                    }
                    if (andIncrement < cVar.p()) {
                        kVar.a();
                    }
                }
            }
            hVar2 = null;
            if (hVar instanceof W3.i) {
                hVar = null;
            }
            hVar3 = p097w3.h.f9088a;
            if (hVar != null) {
                C0113m c0113m = ((b0) hVar).f774b;
                Throwable cancellationException = th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th;
                c0113m.getClass();
                c0113m.F(new C0115o(cancellationException, false));
                hVar2 = hVar3;
            }
        } while (hVar2 != null);
        return hVar3;
    }
}
