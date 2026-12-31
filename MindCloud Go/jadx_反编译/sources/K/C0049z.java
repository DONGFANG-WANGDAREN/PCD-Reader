package K;

import U3.C0113m;
import U3.InterfaceC0119t;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: K.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0049z extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f873o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ O f874p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0049z(O o4, p106z3.c cVar) {
        super(2, cVar);
        this.f874p = o4;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        return new C0049z(this.f874p, cVar);
    }

    @Override // B3.a
    public final Object f(Object obj) throws Throwable {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f873o;
        p097w3.h hVar = p097w3.h.f9088a;
        O o4 = this.f874p;
        if (i4 == 0) {
            p095w1.g.n(obj);
            B2.b bVar = o4.f737i;
            this.f873o = 1;
            Object objR = ((C0113m) bVar.f163m).R(this);
            if (objR != aVar) {
                objR = hVar;
            }
            if (objR != aVar) {
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p095w1.g.n(obj);
            return hVar;
        }
        p095w1.g.n(obj);
        X3.d dVar = o4.g().f820c;
        W3.a aVar2 = W3.a.f2679l;
        X3.d dVarA = dVar instanceof Y3.i ? Y3.k.a((X3.c) ((Y3.i) dVar), null, 0, aVar2, 1) : new Y3.g(dVar, p106z3.i.f9439k, 0, aVar2);
        C0048y c0048y = new C0048y(0, o4);
        this.f873o = 2;
        return dVarA.o(c0048y, this) == aVar ? aVar : hVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0049z) c((InterfaceC0119t) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
