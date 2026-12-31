package K;

import U3.C0113m;

/* JADX INFO: renamed from: K.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0046w extends B3.c {
    public Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public O f862o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C0113m f863p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f864q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ O f865r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f866s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0046w(O o4, B3.c cVar) {
        super(cVar);
        this.f865r = o4;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f864q = obj;
        this.f866s |= Integer.MIN_VALUE;
        return O.c(this.f865r, null, this);
    }
}
