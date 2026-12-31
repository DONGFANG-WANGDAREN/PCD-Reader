package K;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends B3.c {
    public B2.b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c4.a f782o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f783p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B2.b f784q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f785r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(B2.b bVar, B3.c cVar) {
        super(cVar);
        this.f784q = bVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f783p = obj;
        this.f785r |= Integer.MIN_VALUE;
        return this.f784q.l(this);
    }
}
