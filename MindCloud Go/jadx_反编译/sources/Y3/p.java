package Y3;

/* JADX INFO: loaded from: classes.dex */
public final class p implements p106z3.c, B3.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p106z3.c f3192k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p106z3.h f3193l;

    public p(p106z3.c cVar, p106z3.h hVar) {
        this.f3192k = cVar;
        this.f3193l = hVar;
    }

    @Override // B3.d
    public final B3.d d() {
        p106z3.c cVar = this.f3192k;
        if (cVar instanceof B3.d) {
            return (B3.d) cVar;
        }
        return null;
    }

    @Override // p106z3.c
    public final p106z3.h getContext() {
        return this.f3193l;
    }

    @Override // p106z3.c
    public final void resumeWith(Object obj) {
        this.f3192k.resumeWith(obj);
    }
}
