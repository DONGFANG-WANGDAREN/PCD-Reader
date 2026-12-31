package K;

import U3.InterfaceC0119t;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class H extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f709o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ O f710p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(O o4, p106z3.c cVar) {
        super(2, cVar);
        this.f710p = o4;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        return new H(this.f710p, cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r7 == r2) goto L22;
     */
    @Override // B3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Object obj) throws Throwable {
        O o4 = this.f710p;
        C1.l lVar = o4.f736h;
        A3.a aVar = A3.a.f67k;
        int i4 = this.f709o;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    p095w1.g.n(obj);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p095w1.g.n(obj);
                }
                return (k0) obj;
            }
            p095w1.g.n(obj);
            if (lVar.k() instanceof a0) {
                return lVar.k();
            }
            this.f709o = 1;
            if (o4.h(this) != aVar) {
            }
            return aVar;
            this.f709o = 2;
            obj = O.e(o4, false, this);
        } catch (Throwable th) {
            return new c0(th, -1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((H) c((InterfaceC0119t) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
