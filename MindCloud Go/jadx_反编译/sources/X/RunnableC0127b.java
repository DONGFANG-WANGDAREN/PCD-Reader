package X;

/* JADX INFO: renamed from: X.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0127b implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0128c f2750l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f2751m;

    public /* synthetic */ RunnableC0127b(C0128c c0128c, Object obj, int i4) {
        this.f2749k = i4;
        this.f2750l = c0128c;
        this.f2751m = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2749k) {
            case 0:
                C0128c c0128c = this.f2750l;
                if (c0128c.f2752a == 0) {
                    c0128c.k(this.f2751m);
                }
                break;
            default:
                C0128c c0128c2 = this.f2750l;
                int i4 = c0128c2.f2752a - 1;
                c0128c2.f2752a = i4;
                if (i4 == 0) {
                    c0128c2.k(this.f2751m);
                }
                break;
        }
    }
}
