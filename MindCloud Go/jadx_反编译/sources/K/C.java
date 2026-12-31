package K;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class C extends B3.h implements Function1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Throwable f683o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f684p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ O f685q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(O o4, p106z3.c cVar) {
        super(1, cVar);
        this.f685q = o4;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        Throwable th;
        k0 c0Var;
        A3.a aVar = A3.a.f67k;
        int i4 = this.f684p;
        O o4 = this.f685q;
        try {
            if (i4 == 0) {
                p095w1.g.n(obj);
                this.f684p = 1;
                obj = O.f(o4, true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = this.f683o;
                    p095w1.g.n(obj);
                    c0Var = new c0(th, ((Number) obj).intValue());
                    return new p097w3.c(c0Var, Boolean.TRUE);
                }
                p095w1.g.n(obj);
            }
            c0Var = (k0) obj;
        } catch (Throwable th2) {
            j0 j0VarG = o4.g();
            this.f683o = th2;
            this.f684p = 2;
            Integer numA = j0VarG.a();
            if (numA != aVar) {
                th = th2;
                obj = numA;
            }
            return aVar;
        }
        return new p097w3.c(c0Var, Boolean.TRUE);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new C(this.f685q, (p106z3.c) obj).f(p097w3.h.f9088a);
    }
}
