package K;

/* JADX INFO: loaded from: classes.dex */
public final class V extends B3.c {
    public X n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Q f753o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f754p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f755q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ X f756r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f757s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(X x, B3.c cVar) {
        super(cVar);
        this.f756r = x;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f755q = obj;
        this.f757s |= Integer.MIN_VALUE;
        return this.f756r.a(null, this);
    }
}
