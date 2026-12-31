package W3;

import U3.C0107g;
import U3.C0118s;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f2714a = new i();

    public static c a(int i4, a aVar, int i5) {
        if ((i5 & 2) != 0) {
            aVar = a.f2678k;
        }
        if (i4 == -2) {
            if (aVar != a.f2678k) {
                return new m(1, aVar);
            }
            g.f2712b.getClass();
            return new c(f.f2711b);
        }
        if (i4 == -1) {
            if (aVar == a.f2678k) {
                return new m(1, a.f2679l);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i4 == 0) {
            return aVar == a.f2678k ? new c(0) : new m(1, aVar);
        }
        if (i4 != Integer.MAX_VALUE) {
            return aVar == a.f2678k ? new c(i4) : new m(i4, aVar);
        }
        return new c(Integer.MAX_VALUE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(q qVar, z1.i iVar, B3.c cVar) {
        n nVar;
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i4 = nVar.f2718p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                nVar.f2718p = i4 - Integer.MIN_VALUE;
            } else {
                nVar = new n(cVar);
            }
        } else {
            nVar = new n(cVar);
        }
        Object obj = nVar.f2717o;
        A3.a aVar = A3.a.f67k;
        int i5 = nVar.f2718p;
        try {
            if (i5 == 0) {
                p095w1.g.n(obj);
                p106z3.h hVar = nVar.f184l;
                K3.i.b(hVar);
                if (hVar.c(C0118s.f2397l) != qVar) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                nVar.n = iVar;
                nVar.f2718p = 1;
                C0107g c0107g = new C0107g(1, p000a.a.U(nVar));
                c0107g.s();
                ((p) qVar).U(new o(c0107g));
                if (c0107g.r() == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iVar = nVar.n;
                p095w1.g.n(obj);
            }
            iVar.invoke();
            return p097w3.h.f9088a;
        } catch (Throwable th) {
            iVar.invoke();
            throw th;
        }
    }
}
