package K;

/* JADX INFO: loaded from: classes.dex */
public final class B extends B3.c {
    public O n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public k0 f678o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f679p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f680q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ O f681r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f682s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(O o4, p106z3.c cVar) {
        super(cVar);
        this.f681r = o4;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f680q = obj;
        this.f682s |= Integer.MIN_VALUE;
        return O.e(this.f681r, false, this);
    }
}
