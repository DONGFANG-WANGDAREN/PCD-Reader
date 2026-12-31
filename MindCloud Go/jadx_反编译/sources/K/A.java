package K;

/* JADX INFO: loaded from: classes.dex */
public final class A extends B3.c {
    public O n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f674o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f675p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ O f676q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f677r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(O o4, B3.c cVar) {
        super(cVar);
        this.f676q = o4;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f675p = obj;
        this.f677r |= Integer.MIN_VALUE;
        return this.f676q.h(this);
    }
}
