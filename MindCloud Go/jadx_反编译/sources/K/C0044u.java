package K;

/* JADX INFO: renamed from: K.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0044u extends B3.c {
    public O n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c4.c f856o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f857p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ O f858q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f859r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0044u(O o4, B3.c cVar) {
        super(cVar);
        this.f858q = o4;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f857p = obj;
        this.f859r |= Integer.MIN_VALUE;
        return O.b(this.f858q, this);
    }
}
