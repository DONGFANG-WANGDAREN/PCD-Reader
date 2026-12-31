package U3;

/* JADX INFO: loaded from: classes.dex */
public final class V extends T {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X f2359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final W f2360f;
    public final C0111k g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f2361h;

    public V(X x, W w4, C0111k c0111k, Object obj) {
        this.f2359e = x;
        this.f2360f = w4;
        this.g = c0111k;
        this.f2361h = obj;
    }

    @Override // U3.T
    public final boolean k() {
        return false;
    }

    @Override // U3.T
    public final void l(Throwable th) {
        C0111k c0111k = this.g;
        C0111k c0111kH = X.H(c0111k);
        X x = this.f2359e;
        W w4 = this.f2360f;
        Object obj = this.f2361h;
        if (c0111kH == null || !x.Q(w4, c0111kH, obj)) {
            w4.f2364a.e(new Z3.h(2), 2);
            C0111k c0111kH2 = X.H(c0111k);
            if (c0111kH2 == null || !x.Q(w4, c0111kH2, obj)) {
                x.m(x.v(w4, obj));
            }
        }
    }
}
