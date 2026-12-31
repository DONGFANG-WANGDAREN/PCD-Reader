package Y3;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class d extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3172o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f3173p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ e f3174q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, p106z3.c cVar) {
        super(2, cVar);
        this.f3174q = eVar;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        d dVar = new d(this.f3174q, cVar);
        dVar.f3173p = obj;
        return dVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f3172o;
        if (i4 == 0) {
            p095w1.g.n(obj);
            W3.q qVar = (W3.q) this.f3173p;
            this.f3172o = 1;
            if (this.f3174q.a(qVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p095w1.g.n(obj);
        }
        return p097w3.h.f9088a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((d) c((W3.q) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
