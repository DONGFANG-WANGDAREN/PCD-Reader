package p065p3;

import B3.c;

/* JADX INFO: loaded from: classes.dex */
public final class r extends c {
    public /* synthetic */ Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7924o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0313m f7925p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C0313m c0313m, p106z3.c cVar) {
        super(cVar);
        this.f7925p = c0313m;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.n = obj;
        this.f7924o |= Integer.MIN_VALUE;
        return this.f7925p.b(null, this);
    }
}
