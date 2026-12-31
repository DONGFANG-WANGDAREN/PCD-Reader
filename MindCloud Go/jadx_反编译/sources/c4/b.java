package c4;

import J3.o;
import U3.C0106f;
import U3.C0107g;
import U3.InterfaceC0105e;
import U3.j0;
import Z3.r;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0105e, j0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0107g f4542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f4543l;

    public b(c cVar, C0107g c0107g) {
        this.f4543l = cVar;
        this.f4542k = c0107g;
    }

    @Override // U3.j0
    public final void a(r rVar, int i4) {
        this.f4542k.a(rVar, i4);
    }

    @Override // p106z3.c
    public final p106z3.h getContext() {
        return this.f4542k.f2378o;
    }

    @Override // U3.InterfaceC0105e
    public final Y.a h(Object obj, o oVar) {
        c cVar = this.f4543l;
        C0106f c0106f = new C0106f(cVar, this);
        Y.a aVarH = this.f4542k.h((p097w3.h) obj, c0106f);
        if (aVarH != null) {
            c.g.set(cVar, null);
        }
        return aVarH;
    }

    @Override // U3.InterfaceC0105e
    public final void k(Object obj) {
        this.f4542k.k(obj);
    }

    @Override // p106z3.c
    public final void resumeWith(Object obj) {
        this.f4542k.resumeWith(obj);
    }
}
