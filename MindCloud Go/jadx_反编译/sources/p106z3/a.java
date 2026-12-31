package p106z3;

import K3.i;
import U3.C0116p;
import kotlin.jvm.functions.Function2;
import p093w.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f9435k;

    public a(g gVar) {
        this.f9435k = gVar;
    }

    @Override // p106z3.h
    public /* bridge */ f c(g gVar) {
        return j.k(this, gVar);
    }

    @Override // p106z3.h
    public /* bridge */ h f(g gVar) {
        return j.l(this, gVar);
    }

    @Override // p106z3.f
    public final g getKey() {
        return this.f9435k;
    }

    @Override // p106z3.h
    public final Object i(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p106z3.h
    public final h l(h hVar) {
        i.e(hVar, "context");
        return hVar == i.f9439k ? this : (h) hVar.i(this, new C0116p(8));
    }
}
