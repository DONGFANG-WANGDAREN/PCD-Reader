package K;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: K.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0038n extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f837o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ O f838p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0038n(O o4, p106z3.c cVar) {
        super(2, cVar);
        this.f838p = o4;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        return new C0038n(this.f838p, cVar);
    }

    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f837o;
        if (i4 == 0) {
            p095w1.g.n(obj);
            this.f837o = 1;
            if (O.d(this.f838p, this) == aVar) {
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
        return ((C0038n) c((X3.e) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
