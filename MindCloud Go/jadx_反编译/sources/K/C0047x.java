package K;

/* JADX INFO: renamed from: K.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0047x extends B3.c {
    public O n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c4.c f867o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f868p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ O f869q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f870r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0047x(O o4, B3.c cVar) {
        super(cVar);
        this.f869q = o4;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f868p = obj;
        this.f870r |= Integer.MIN_VALUE;
        return O.d(this.f869q, this);
    }
}
