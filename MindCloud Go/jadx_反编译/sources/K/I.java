package K;

import U3.InterfaceC0119t;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class I extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.h f712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0027c f713q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public I(Function2 function2, C0027c c0027c, p106z3.c cVar) {
        super(2, cVar);
        this.f712p = (B3.h) function2;
        this.f713q = c0027c;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B3.h, kotlin.jvm.functions.Function2] */
    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        return new I(this.f712p, this.f713q, cVar);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [B3.h, kotlin.jvm.functions.Function2] */
    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f711o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p095w1.g.n(obj);
            return obj;
        }
        p095w1.g.n(obj);
        Object obj2 = this.f713q.f776b;
        this.f711o = 1;
        Object objInvoke = this.f712p.invoke(obj2, this);
        return objInvoke == aVar ? aVar : objInvoke;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((I) c((InterfaceC0119t) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
