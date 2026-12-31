package K;

import java.io.IOException;

/* JADX INFO: renamed from: K.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0041q extends B3.h implements J3.o {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f845o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f846p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f847q;

    public /* synthetic */ C0041q(int i4, p106z3.c cVar) {
        super(i4, cVar);
    }

    @Override // B3.a
    public final Object f(Object obj) throws IOException {
        switch (this.f845o) {
            case 0:
                A3.a aVar = A3.a.f67k;
                int i4 = this.f846p;
                if (i4 == 0) {
                    p095w1.g.n(obj);
                    O o4 = (O) this.f847q;
                    this.f846p = 1;
                    if (O.b(o4, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p095w1.g.n(obj);
                }
                return p097w3.h.f9088a;
            default:
                A3.a aVar2 = A3.a.f67k;
                int i5 = this.f846p;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p095w1.g.n(obj);
                    return obj;
                }
                p095w1.g.n(obj);
                Q q4 = (Q) this.f847q;
                this.f846p = 1;
                q4.getClass();
                Object objA = Q.a(q4, this);
                return objA == aVar2 ? aVar2 : objA;
        }
    }

    @Override // J3.o
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f845o) {
            case 0:
                return new C0041q((O) this.f847q, (p106z3.c) obj3).f(p097w3.h.f9088a);
            default:
                ((Boolean) obj2).getClass();
                C0041q c0041q = new C0041q(3, (p106z3.c) obj3);
                c0041q.f847q = (Q) obj;
                return c0041q.f(p097w3.h.f9088a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0041q(O o4, p106z3.c cVar) {
        super(3, cVar);
        this.f847q = o4;
    }
}
