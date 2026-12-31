package Y3;

import U3.AbstractC0121v;
import U3.B;
import U3.EnumC0120u;
import U3.InterfaceC0119t;
import X3.r;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class c extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3168o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f3169p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ X3.e f3170q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ e f3171r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(X3.e eVar, e eVar2, p106z3.c cVar) {
        super(2, cVar);
        this.f3170q = eVar;
        this.f3171r = eVar2;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        c cVar2 = new c(this.f3170q, this.f3171r, cVar);
        cVar2.f3169p = obj;
        return cVar2;
    }

    @Override // B3.a
    public final Object f(Object obj) throws Throwable {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f3168o;
        p097w3.h hVar = p097w3.h.f9088a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p095w1.g.n(obj);
            return hVar;
        }
        p095w1.g.n(obj);
        InterfaceC0119t interfaceC0119t = (InterfaceC0119t) this.f3169p;
        e eVar = this.f3171r;
        p106z3.h hVar2 = eVar.f3175k;
        int i5 = eVar.f3176l;
        if (i5 == -3) {
            i5 = -2;
        }
        W3.a aVar2 = eVar.f3177m;
        EnumC0120u enumC0120u = EnumC0120u.f2399l;
        Function2 dVar = new d(eVar, null);
        W3.c cVarA = W3.j.a(i5, aVar2, 4);
        p106z3.h hVarB = AbstractC0121v.b(interfaceC0119t.e(), hVar2, true);
        b4.e eVar2 = B.f2342a;
        if (hVarB != eVar2 && hVarB.c(p106z3.d.f9438k) == null) {
            hVarB = hVarB.l(eVar2);
        }
        W3.p pVar = new W3.p(hVarB, cVarA);
        pVar.T(enumC0120u, pVar, dVar);
        this.f3168o = 1;
        Object objB = r.b(this.f3170q, pVar, true, this);
        if (objB != aVar) {
            objB = hVar;
        }
        return objB == aVar ? aVar : hVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c) c((InterfaceC0119t) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
