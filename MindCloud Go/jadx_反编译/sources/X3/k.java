package X3;

/* JADX INFO: loaded from: classes.dex */
public final class k extends B3.c {
    public l n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f2986o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f2987p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ l f2988q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2989r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, p106z3.c cVar) {
        super(cVar);
        this.f2988q = lVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f2987p = obj;
        this.f2989r |= Integer.MIN_VALUE;
        return this.f2988q.b(null, this);
    }
}
