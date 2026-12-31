package K;

import U3.AbstractC0121v;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: K.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0043t extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0027c f852o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f853p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ O f855r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0043t(O o4, p106z3.c cVar) {
        super(2, cVar);
        this.f855r = o4;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        C0043t c0043t = new C0043t(this.f855r, cVar);
        c0043t.f854q = obj;
        return c0043t;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    @Override // B3.a
    public final Object f(Object obj) throws Throwable {
        X3.e eVar;
        k0 k0Var;
        X3.i iVar;
        Object objO;
        A3.a aVar = A3.a.f67k;
        int i4 = this.f853p;
        p097w3.h hVar = p097w3.h.f9088a;
        O o4 = this.f855r;
        if (i4 == 0) {
            p095w1.g.n(obj);
            X3.e eVar2 = (X3.e) this.f854q;
            this.f854q = eVar2;
            this.f853p = 1;
            Object objN = AbstractC0121v.n(o4.f733c.e(), new H(o4, null), this);
            if (objN != aVar) {
                eVar = eVar2;
                obj = objN;
            }
            return aVar;
        }
        if (i4 == 1) {
            X3.e eVar3 = (X3.e) this.f854q;
            p095w1.g.n(obj);
            eVar = eVar3;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p095w1.g.n(obj);
                return hVar;
            }
            k0Var = this.f852o;
            eVar = (X3.e) this.f854q;
            p095w1.g.n(obj);
        }
        int i5 = 19;
        int i6 = 21;
        int i7 = 20;
        iVar = new X3.i(new C1.l(5, new T2.d(i7, new T2.d(i6, new T2.d(i5, new C0038n(o4, null), (X3.q) o4.f736h.f215l), new C0039o(2, null)), new C0040p(k0Var, null))), new C0041q(o4, (p106z3.c) null));
        this.f854q = null;
        this.f852o = null;
        this.f853p = 3;
        if (!(eVar instanceof X3.t)) {
            throw ((X3.t) eVar).f3013k;
        }
        objO = iVar.o(eVar, this);
        if (objO != aVar) {
            objO = hVar;
        }
        if (objO == aVar) {
            return aVar;
        }
        return hVar;
        k0Var = (k0) obj;
        if (k0Var instanceof C0027c) {
            Object obj2 = ((C0027c) k0Var).f776b;
            this.f854q = eVar;
            this.f852o = (C0027c) k0Var;
            this.f853p = 2;
            if (eVar.b(obj2, this) != aVar) {
            }
            return aVar;
        }
        if (k0Var instanceof l0) {
            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
        }
        if (k0Var instanceof c0) {
            throw ((c0) k0Var).f778b;
        }
        if (!(k0Var instanceof a0)) {
        }
        return hVar;
        int i8 = 19;
        int i9 = 21;
        int i10 = 20;
        iVar = new X3.i(new C1.l(5, new T2.d(i10, new T2.d(i9, new T2.d(i8, new C0038n(o4, null), (X3.q) o4.f736h.f215l), new C0039o(2, null)), new C0040p(k0Var, null))), new C0041q(o4, (p106z3.c) null));
        this.f854q = null;
        this.f852o = null;
        this.f853p = 3;
        if (!(eVar instanceof X3.t)) {
            throw ((X3.t) eVar).f3013k;
        }
        objO = iVar.o(eVar, this);
        if (objO != aVar) {
            objO = hVar;
        }
        if (objO == aVar) {
            return aVar;
        }
        return hVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0043t) c((X3.e) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
