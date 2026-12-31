package U3;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements p106z3.f, p106z3.g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i0 f2384k = new i0();

    @Override // p106z3.h
    public final p106z3.f c(p106z3.g gVar) {
        return p093w.j.k(this, gVar);
    }

    @Override // p106z3.h
    public final p106z3.h f(p106z3.g gVar) {
        return p093w.j.l(this, gVar);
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

    @Override // p106z3.f
    public final p106z3.g getKey() {
        return this;
    }
}
