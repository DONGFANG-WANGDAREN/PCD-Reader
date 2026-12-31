package K;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: K.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0045v extends B3.h implements Function1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f860o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ G f861p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0045v(G g, p106z3.c cVar) {
        super(1, cVar);
        this.f861p = g;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f860o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p095w1.g.n(obj);
            return obj;
        }
        p095w1.g.n(obj);
        this.f860o = 1;
        Object objInvoke = this.f861p.invoke(this);
        return objInvoke == aVar ? aVar : objInvoke;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new C0045v(this.f861p, (p106z3.c) obj).f(p097w3.h.f9088a);
    }
}
