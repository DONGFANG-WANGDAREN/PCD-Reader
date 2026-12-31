package K;

/* JADX INFO: renamed from: K.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0033i extends B3.c {
    public B2.b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f809o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B2.b f810p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f811q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0033i(B2.b bVar, B3.c cVar) {
        super(cVar);
        this.f810p = bVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f809o = obj;
        this.f811q |= Integer.MIN_VALUE;
        return this.f810p.g(this);
    }
}
