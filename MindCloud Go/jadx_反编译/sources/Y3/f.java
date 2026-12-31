package Y3;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class f extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3178o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f3179p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ g f3180q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, p106z3.c cVar) {
        super(2, cVar);
        this.f3180q = gVar;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        f fVar = new f(this.f3180q, cVar);
        fVar.f3179p = obj;
        return fVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f3178o;
        p097w3.h hVar = p097w3.h.f9088a;
        if (i4 == 0) {
            p095w1.g.n(obj);
            X3.e eVar = (X3.e) this.f3179p;
            this.f3178o = 1;
            Object objO = this.f3180q.n.o(eVar, this);
            if (objO != aVar) {
                objO = hVar;
            }
            if (objO == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p095w1.g.n(obj);
        }
        return hVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((f) c((X3.e) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
