package X3;

import p065p3.C0313m;

/* JADX INFO: loaded from: classes.dex */
public final class n extends B3.c {
    public C0313m n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f2996o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2997p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0313m f2998q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Object f2999r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(C0313m c0313m, p106z3.c cVar) {
        super(cVar);
        this.f2998q = c0313m;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f2996o = obj;
        this.f2997p |= Integer.MIN_VALUE;
        return this.f2998q.b(null, this);
    }
}
