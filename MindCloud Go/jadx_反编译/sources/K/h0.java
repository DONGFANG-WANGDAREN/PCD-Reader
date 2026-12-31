package K;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends B3.c {
    public c4.c n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f805o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f806p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ j0 f807q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f808r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(j0 j0Var, B3.c cVar) {
        super(cVar);
        this.f807q = j0Var;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f806p = obj;
        this.f808r |= Integer.MIN_VALUE;
        return this.f807q.c(null, this);
    }
}
