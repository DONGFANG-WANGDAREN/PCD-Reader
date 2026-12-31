package K;

/* JADX INFO: loaded from: classes.dex */
public final class W extends B3.c {
    public X n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f758o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object f759p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Z f760q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f761r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ X f762s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f763t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(X x, B3.c cVar) {
        super(cVar);
        this.f762s = x;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f761r = obj;
        this.f763t |= Integer.MIN_VALUE;
        return this.f762s.b(null, this);
    }
}
