package K;

import U.C0092q;
import U3.AbstractC0121v;
import U3.C0113m;
import U3.InterfaceC0119t;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class J extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f714o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f715p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ O f716q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.h f717r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public J(O o4, Function2 function2, p106z3.c cVar) {
        super(2, cVar);
        this.f716q = o4;
        this.f717r = (B3.h) function2;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [B3.h, kotlin.jvm.functions.Function2] */
    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        J j4 = new J(this.f716q, this.f717r, cVar);
        j4.f715p = obj;
        return j4;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [B3.h, kotlin.jvm.functions.Function2] */
    @Override // B3.a
    public final Object f(Object obj) throws Throwable {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f714o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p095w1.g.n(obj);
            return obj;
        }
        p095w1.g.n(obj);
        InterfaceC0119t interfaceC0119t = (InterfaceC0119t) this.f715p;
        C0113m c0113m = new C0113m(true);
        c0113m.C(null);
        O o4 = this.f716q;
        b0 b0Var = new b0(this.f717r, c0113m, o4.f736h.k(), interfaceC0119t.e());
        B2.b bVar = o4.f740l;
        Object objJ = ((W3.c) bVar.n).j(b0Var);
        if (objJ instanceof W3.h) {
            W3.h hVar = (W3.h) objJ;
            if (hVar == null) {
                hVar = null;
            }
            Throwable th = hVar != null ? hVar.f2713a : null;
            if (th == null) {
                throw new C0092q("Channel was closed normally");
            }
            throw th;
        }
        if (objJ instanceof W3.i) {
            throw new IllegalStateException("Check failed.");
        }
        if (((AtomicInteger) ((C1.l) bVar.f164o).f215l).getAndIncrement() == 0) {
            AbstractC0121v.g((InterfaceC0119t) bVar.f162l, null, new f0(bVar, null), 3);
        }
        this.f714o = 1;
        Object objR = c0113m.R(this);
        return objR == aVar ? aVar : objR;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((J) c((InterfaceC0119t) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
