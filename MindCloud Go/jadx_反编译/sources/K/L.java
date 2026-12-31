package K;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class L extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f719o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f720p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ O f721q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(O o4, p106z3.c cVar) {
        super(2, cVar);
        this.f721q = o4;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        L l3 = new L(this.f721q, cVar);
        l3.f720p = obj;
        return l3;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f719o;
        if (i4 == 0) {
            p095w1.g.n(obj);
            b0 b0Var = (b0) this.f720p;
            this.f719o = 1;
            if (O.c(this.f721q, b0Var, this) == aVar) {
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
        return ((L) c((b0) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
