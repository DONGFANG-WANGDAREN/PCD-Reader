package Y3;

import U3.AbstractC0121v;
import U3.C0116p;

/* JADX INFO: loaded from: classes.dex */
public final class g extends e {
    public final X3.d n;

    public g(X3.d dVar, p106z3.h hVar, int i4, W3.a aVar) {
        super(hVar, i4, aVar);
        this.n = dVar;
    }

    @Override // Y3.e
    public final Object a(W3.q qVar, p106z3.c cVar) {
        Object objO = this.n.o(new o(qVar), cVar);
        A3.a aVar = A3.a.f67k;
        p097w3.h hVar = p097w3.h.f9088a;
        if (objO != aVar) {
            objO = hVar;
        }
        return objO == aVar ? objO : hVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079 A[RETURN] */
    @Override // Y3.e, X3.d
    public final Object o(X3.e eVar, p106z3.c cVar) throws Throwable {
        Object objO;
        int i4 = this.f3176l;
        p097w3.h hVar = p097w3.h.f9088a;
        if (i4 == -3) {
            p106z3.h context = cVar.getContext();
            Boolean bool = Boolean.FALSE;
            C0116p c0116p = new C0116p(0);
            p106z3.h hVar2 = this.f3175k;
            p106z3.h hVarL = !((Boolean) hVar2.i(bool, c0116p)).booleanValue() ? context.l(hVar2) : AbstractC0121v.b(context, hVar2, false);
            if (K3.i.a(hVarL, context)) {
                Object objO2 = this.n.o(eVar, cVar);
                A3.a aVar = A3.a.f67k;
                if (objO2 != aVar) {
                    objO2 = hVar;
                }
                if (objO2 == aVar) {
                    return objO2;
                }
            } else {
                p106z3.d dVar = p106z3.d.f9438k;
                if (K3.i.a(hVarL.c(dVar), context.c(dVar))) {
                    p106z3.h context2 = cVar.getContext();
                    if (!(eVar instanceof o)) {
                        eVar = new X3.l(eVar, context2);
                    }
                    Object objB = k.b(hVarL, eVar, Z3.a.k(hVarL), new f(this, null), cVar);
                    if (objB == A3.a.f67k) {
                        return objB;
                    }
                } else {
                    objO = super.o(eVar, cVar);
                    if (objO == A3.a.f67k) {
                        return objO;
                    }
                }
            }
        } else {
            objO = super.o(eVar, cVar);
            if (objO == A3.a.f67k) {
                return objO;
            }
        }
        return hVar;
    }

    @Override // Y3.e
    public final String toString() {
        return this.n + " -> " + super.toString();
    }
}
