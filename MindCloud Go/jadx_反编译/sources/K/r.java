package K;

/* JADX INFO: loaded from: classes.dex */
public final class r extends B3.c {
    public /* synthetic */ Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f848o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0042s f849p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C0042s c0042s, p106z3.c cVar) {
        super(cVar);
        this.f849p = c0042s;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.n = obj;
        this.f848o |= Integer.MIN_VALUE;
        return this.f849p.b(null, this);
    }
}
