package U3;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends Z3.q {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ThreadLocal f2381o;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public h0(p106z3.h hVar, B3.h hVar2) {
        i0 i0Var = i0.f2384k;
        super(hVar2, hVar.c(i0Var) == null ? hVar.l(i0Var) : hVar);
        this.f2381o = new ThreadLocal();
        p106z3.h hVar3 = hVar2.f184l;
        K3.i.b(hVar3);
        if (hVar3.c(p106z3.d.f9438k) instanceof r) {
            return;
        }
        Object objL = Z3.a.l(hVar, null);
        Z3.a.g(hVar, objL);
        V(hVar, objL);
    }

    public final boolean U() {
        boolean z4 = this.threadLocalIsSet && this.f2381o.get() == null;
        this.f2381o.remove();
        return !z4;
    }

    public final void V(p106z3.h hVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f2381o.set(new p097w3.c(hVar, obj));
    }

    @Override // Z3.q, U3.X
    public final void n(Object obj) {
        if (this.threadLocalIsSet) {
            p097w3.c cVar = (p097w3.c) this.f2381o.get();
            if (cVar != null) {
                Z3.a.g((p106z3.h) cVar.f9080k, cVar.f9081l);
            }
            this.f2381o.remove();
        }
        Object objH = AbstractC0121v.h(obj);
        p106z3.c cVar2 = this.n;
        p106z3.h context = cVar2.getContext();
        Object objL = Z3.a.l(context, null);
        h0 h0VarM = objL != Z3.a.d ? AbstractC0121v.m(cVar2, context, objL) : null;
        try {
            this.n.resumeWith(objH);
        } finally {
            if (h0VarM == null || h0VarM.U()) {
                Z3.a.g(context, objL);
            }
        }
    }
}
