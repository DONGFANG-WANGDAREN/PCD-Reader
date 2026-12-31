package p106z3;

import K3.i;
import U3.C0116p;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f9436k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f9437l;

    public b(h hVar, f fVar) {
        i.e(hVar, RRWebVideoEvent.JsonKeys.LEFT);
        i.e(fVar, "element");
        this.f9436k = hVar;
        this.f9437l = fVar;
    }

    @Override // p106z3.h
    public final f c(g gVar) {
        i.e(gVar, "key");
        b bVar = this;
        while (true) {
            f fVarC = bVar.f9437l.c(gVar);
            if (fVarC != null) {
                return fVarC;
            }
            h hVar = bVar.f9436k;
            if (!(hVar instanceof b)) {
                return hVar.c(gVar);
            }
            bVar = (b) hVar;
        }
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            bVar.getClass();
            int i4 = 2;
            b bVar2 = bVar;
            int i5 = 2;
            while (true) {
                h hVar = bVar2.f9436k;
                bVar2 = hVar instanceof b ? (b) hVar : null;
                if (bVar2 == null) {
                    break;
                }
                i5++;
            }
            b bVar3 = this;
            while (true) {
                h hVar2 = bVar3.f9436k;
                bVar3 = hVar2 instanceof b ? (b) hVar2 : null;
                if (bVar3 == null) {
                    break;
                }
                i4++;
            }
            if (i5 == i4) {
                b bVar4 = this;
                while (true) {
                    f fVar = bVar4.f9437l;
                    if (!i.a(bVar.c(fVar.getKey()), fVar)) {
                        zA = false;
                        break;
                    }
                    h hVar3 = bVar4.f9436k;
                    if (!(hVar3 instanceof b)) {
                        i.c(hVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        f fVar2 = (f) hVar3;
                        zA = i.a(bVar.c(fVar2.getKey()), fVar2);
                        break;
                    }
                    bVar4 = (b) hVar3;
                }
                if (zA) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p106z3.h
    public final h f(g gVar) {
        i.e(gVar, "key");
        f fVar = this.f9437l;
        f fVarC = fVar.c(gVar);
        h hVar = this.f9436k;
        if (fVarC != null) {
            return hVar;
        }
        h hVarF = hVar.f(gVar);
        if (hVarF == hVar) {
            return this;
        }
        return hVarF == i.f9439k ? fVar : new b(hVarF, fVar);
    }

    public final int hashCode() {
        return this.f9437l.hashCode() + this.f9436k.hashCode();
    }

    @Override // p106z3.h
    public final Object i(Object obj, Function2 function2) {
        return function2.invoke(this.f9436k.i(obj, function2), this.f9437l);
    }

    @Override // p106z3.h
    public final h l(h hVar) {
        i.e(hVar, "context");
        return hVar == i.f9439k ? this : (h) hVar.i(this, new C0116p(8));
    }

    public final String toString() {
        return "[" + ((String) i("", new C0116p(7))) + ']';
    }
}
