package Y3;

import K3.u;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y.a f3184a = new Y.a("NULL", 1);

    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    public static X3.d a(X3.c cVar, V3.c cVar2, int i4, W3.a aVar, int i5) {
        p106z3.h hVar = cVar2;
        if ((i5 & 1) != 0) {
            hVar = p106z3.i.f9439k;
        }
        if ((i5 & 2) != 0) {
            i4 = -3;
        }
        if ((i5 & 4) != 0) {
            aVar = W3.a.f2678k;
        }
        W3.a aVar2 = cVar.f3177m;
        int i6 = cVar.f3176l;
        p106z3.h hVar2 = cVar.f3175k;
        p106z3.h hVarL = hVar.l(hVar2);
        if (aVar == W3.a.f2678k) {
            if (i6 != -3) {
                if (i4 == -3) {
                    i4 = i6;
                } else if (i6 != -2) {
                    if (i4 == -2) {
                        i4 = i6;
                    } else {
                        i4 += i6;
                        if (i4 < 0) {
                            i4 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            aVar = aVar2;
        }
        return (K3.i.a(hVarL, hVar2) && i4 == i6 && aVar == aVar2) ? cVar : new X3.c(cVar.f2967o, hVarL, i4, aVar);
    }

    public static final Object b(p106z3.h hVar, Object obj, Object obj2, Function2 function2, p106z3.c cVar) {
        Object objInvoke;
        Object objL = Z3.a.l(hVar, obj2);
        try {
            p pVar = new p(cVar, hVar);
            if (function2 == null) {
                objInvoke = p000a.a.k0(function2, obj, pVar);
            } else {
                u.a(2, function2);
                objInvoke = function2.invoke(obj, pVar);
            }
            Z3.a.g(hVar, objL);
            if (objInvoke == A3.a.f67k) {
                K3.i.e(cVar, "frame");
            }
            return objInvoke;
        } catch (Throwable th) {
            Z3.a.g(hVar, objL);
            throw th;
        }
    }
}
