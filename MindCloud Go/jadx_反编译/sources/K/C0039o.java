package K;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: K.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0039o extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f840o;

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        C0039o c0039o = new C0039o(2, cVar);
        c0039o.f840o = obj;
        return c0039o;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        p095w1.g.n(obj);
        return Boolean.valueOf(!(((k0) this.f840o) instanceof a0));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0039o) c((k0) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
