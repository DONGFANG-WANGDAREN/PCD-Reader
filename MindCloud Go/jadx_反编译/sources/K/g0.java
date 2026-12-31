package K;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends B3.c {
    public Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c4.c f801o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f802p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ j0 f803q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f804r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(j0 j0Var, B3.c cVar) {
        super(cVar);
        this.f803q = j0Var;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f802p = obj;
        this.f804r |= Integer.MIN_VALUE;
        return this.f803q.b(null, this);
    }
}
