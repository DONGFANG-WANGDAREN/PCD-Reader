package K;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: K.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0040p extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f843o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k0 f844p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0040p(k0 k0Var, p106z3.c cVar) {
        super(2, cVar);
        this.f844p = k0Var;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        C0040p c0040p = new C0040p(this.f844p, cVar);
        c0040p.f843o = obj;
        return c0040p;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        p095w1.g.n(obj);
        k0 k0Var = (k0) this.f843o;
        return Boolean.valueOf((k0Var instanceof C0027c) && k0Var.f824a <= this.f844p.f824a);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0040p) c((k0) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
