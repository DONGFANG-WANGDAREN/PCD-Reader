package X3;

/* JADX INFO: loaded from: classes.dex */
public final class a extends B3.c {
    public Y3.l n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f2961o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1.l f2962p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2963q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(C1.l lVar, p106z3.c cVar) {
        super(cVar);
        this.f2962p = lVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f2961o = obj;
        this.f2963q |= Integer.MIN_VALUE;
        return this.f2962p.o(null, this);
    }
}
