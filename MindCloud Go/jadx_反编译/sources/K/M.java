package K;

/* JADX INFO: loaded from: classes.dex */
public final class M extends B3.c {
    public K3.p n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f722o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ O f723p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f724q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(O o4, B3.c cVar) {
        super(cVar);
        this.f723p = o4;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f722o = obj;
        this.f724q |= Integer.MIN_VALUE;
        return this.f723p.j(null, false, this);
    }
}
