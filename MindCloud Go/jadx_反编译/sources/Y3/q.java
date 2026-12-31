package Y3;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class q extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3194o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f3195p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ X3.e f3196q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(X3.e eVar, p106z3.c cVar) {
        super(2, cVar);
        this.f3196q = eVar;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        q qVar = new q(this.f3196q, cVar);
        qVar.f3195p = obj;
        return qVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f3194o;
        if (i4 == 0) {
            p095w1.g.n(obj);
            Object obj2 = this.f3195p;
            this.f3194o = 1;
            if (this.f3196q.b(obj2, this) == aVar) {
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
        return ((q) c(obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
