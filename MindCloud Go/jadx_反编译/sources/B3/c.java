package B3;

import K3.i;
import U3.C0107g;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p106z3.h f184l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public transient p106z3.c f185m;

    public c(p106z3.c cVar, p106z3.h hVar) {
        super(cVar);
        this.f184l = hVar;
    }

    @Override // B3.a
    public void g() {
        p106z3.c cVar = this.f185m;
        if (cVar != null && cVar != this) {
            p106z3.f fVarC = getContext().c(p106z3.d.f9438k);
            i.b(fVarC);
            Z3.f fVar = (Z3.f) cVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Z3.f.f3290r;
            while (atomicReferenceFieldUpdater.get(fVar) == Z3.a.f3282c) {
            }
            Object obj = atomicReferenceFieldUpdater.get(fVar);
            C0107g c0107g = obj instanceof C0107g ? (C0107g) obj : null;
            if (c0107g != null) {
                c0107g.o();
            }
        }
        this.f185m = b.f183k;
    }

    @Override // p106z3.c
    public p106z3.h getContext() {
        p106z3.h hVar = this.f184l;
        i.b(hVar);
        return hVar;
    }

    public c(p106z3.c cVar) {
        this(cVar, cVar != null ? cVar.getContext() : null);
    }
}
