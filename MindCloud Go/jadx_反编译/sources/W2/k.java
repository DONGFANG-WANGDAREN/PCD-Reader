package W2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements D.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2631b;

    public /* synthetic */ k(int i4, Object obj) {
        this.f2630a = i4;
        this.f2631b = obj;
    }

    @Override // D.a
    public final void accept(Object obj) {
        switch (this.f2630a) {
            case 0:
                ((n) this.f2631b).setWindowInfoListenerDisplayFeatures((z1.k) obj);
                break;
            default:
                ((W3.p) ((W3.q) this.f2631b)).j((z1.k) obj);
                break;
        }
    }
}
