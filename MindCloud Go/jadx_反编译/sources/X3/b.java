package X3;

/* JADX INFO: loaded from: classes.dex */
public final class b extends B3.c {
    public W3.q n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f2964o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ c f2965p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2966q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, B3.c cVar2) {
        super(cVar2);
        this.f2965p = cVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f2964o = obj;
        this.f2966q |= Integer.MIN_VALUE;
        return this.f2965p.a(null, this);
    }
}
