package Y3;

import U3.C0116p;
import U3.C0118s;
import U3.O;
import U3.X;

/* JADX INFO: loaded from: classes.dex */
public final class l extends B3.c implements X3.e {
    public final X3.e n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p106z3.h f3185o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3186p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p106z3.h f3187q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p106z3.c f3188r;

    public l(X3.e eVar, p106z3.h hVar) {
        super(j.f3183k, p106z3.i.f9439k);
        this.n = eVar;
        this.f3185o = hVar;
        this.f3186p = ((Number) hVar.i(0, new C0116p(3))).intValue();
    }

    @Override // X3.e
    public final Object b(Object obj, p106z3.c cVar) {
        try {
            Object objI = i(cVar, obj);
            return objI == A3.a.f67k ? objI : p097w3.h.f9088a;
        } catch (Throwable th) {
            this.f3187q = new h(th, cVar.getContext());
            throw th;
        }
    }

    @Override // B3.a, B3.d
    public final B3.d d() {
        p106z3.c cVar = this.f3188r;
        if (cVar instanceof B3.d) {
            return (B3.d) cVar;
        }
        return null;
    }

    @Override // B3.a
    public final StackTraceElement e() {
        return null;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        Throwable thA = p097w3.e.a(obj);
        if (thA != null) {
            this.f3187q = new h(thA, getContext());
        }
        p106z3.c cVar = this.f3188r;
        if (cVar != null) {
            cVar.resumeWith(obj);
        }
        return A3.a.f67k;
    }

    @Override // B3.c, p106z3.c
    public final p106z3.h getContext() {
        p106z3.h hVar = this.f3187q;
        return hVar == null ? p106z3.i.f9439k : hVar;
    }

    public final Object i(p106z3.c cVar, Object obj) {
        p106z3.h context = cVar.getContext();
        O o4 = (O) context.c(C0118s.f2397l);
        if (o4 != null && !o4.a()) {
            throw ((X) o4).w();
        }
        p106z3.h hVar = this.f3187q;
        if (hVar != context) {
            if (hVar instanceof h) {
                throw new IllegalStateException(T3.h.Q("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((h) hVar).f3182l + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.i(0, new T3.n(2, this))).intValue() != this.f3186p) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f3185o + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f3187q = context;
        }
        this.f3188r = cVar;
        J3.o oVar = n.f3190a;
        X3.e eVar = this.n;
        K3.i.c(eVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object objInvoke = oVar.invoke(eVar, obj, this);
        if (!K3.i.a(objInvoke, A3.a.f67k)) {
            this.f3188r = null;
        }
        return objInvoke;
    }
}
