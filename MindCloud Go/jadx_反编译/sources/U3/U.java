package U3;

/* JADX INFO: loaded from: classes.dex */
public final class U extends C0107g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0113m f2358s;

    public U(p106z3.c cVar, C0113m c0113m) {
        super(1, cVar);
        this.f2358s = c0113m;
    }

    @Override // U3.C0107g
    public final Throwable q(X x) {
        Throwable thC;
        C0113m c0113m = this.f2358s;
        c0113m.getClass();
        Object obj = X.f2365k.get(c0113m);
        if (!(obj instanceof W) || (thC = ((W) obj).c()) == null) {
            return obj instanceof C0115o ? ((C0115o) obj).f2391a : x.w();
        }
        return thC;
    }

    @Override // U3.C0107g
    public final String x() {
        return "AwaitContinuation";
    }
}
