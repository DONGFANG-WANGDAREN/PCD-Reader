package X;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f2741l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f2742m;
    public final /* synthetic */ Object n;

    public /* synthetic */ H(Object obj, boolean z4, boolean z5, int i4) {
        this.f2740k = i4;
        this.n = obj;
        this.f2741l = z4;
        this.f2742m = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2740k) {
            case 0:
                T2.d.c((T2.d) ((R1.c) this.n).d, this.f2741l, this.f2742m);
                break;
            default:
                ((T2.d) ((R1.c) this.n).d).z(this.f2741l, this.f2742m);
                break;
        }
    }
}
