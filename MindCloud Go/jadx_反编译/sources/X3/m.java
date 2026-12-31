package X3;

import p065p3.C0313m;

/* JADX INFO: loaded from: classes.dex */
public final class m extends B3.c {
    public /* synthetic */ Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2993o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ T2.d f2994p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0313m f2995q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(T2.d dVar, p106z3.c cVar) {
        super(cVar);
        this.f2994p = dVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.n = obj;
        this.f2993o |= Integer.MIN_VALUE;
        return this.f2994p.o(null, this);
    }
}
