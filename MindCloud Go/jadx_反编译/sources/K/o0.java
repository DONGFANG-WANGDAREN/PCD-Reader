package K;

import U3.C0116p;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements p106z3.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o0 f841k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final O f842l;

    public o0(o0 o0Var, O o4) {
        this.f841k = o0Var;
        this.f842l = o4;
    }

    @Override // p106z3.h
    public final p106z3.f c(p106z3.g gVar) {
        return p093w.j.k(this, gVar);
    }

    public final void d(O o4) {
        if (this.f842l == o4) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        o0 o0Var = this.f841k;
        if (o0Var != null) {
            o0Var.d(o4);
        }
    }

    @Override // p106z3.h
    public final p106z3.h f(p106z3.g gVar) {
        return p093w.j.l(this, gVar);
    }

    @Override // p106z3.f
    public final p106z3.g getKey() {
        return n0.f839k;
    }

    @Override // p106z3.h
    public final Object i(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p106z3.h
    public final p106z3.h l(p106z3.h hVar) {
        K3.i.e(hVar, "context");
        return hVar == p106z3.i.f9439k ? this : (p106z3.h) hVar.i(this, new C0116p(8));
    }
}
