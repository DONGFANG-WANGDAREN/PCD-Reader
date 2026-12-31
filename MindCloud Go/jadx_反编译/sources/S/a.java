package S;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1724k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d f1725l;

    public /* synthetic */ a(d dVar, int i4) {
        this.f1724k = i4;
        this.f1725l = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1724k) {
            case 0:
                this.f1725l.u.onDismiss(null);
                break;
            default:
                d dVar = this.f1725l;
                if (dVar.f1731o != null) {
                    if (dVar.f1731o == null) {
                        B2.b bVar = new B2.b(6, false);
                        Object obj = d.y;
                        bVar.f162l = obj;
                        bVar.f163m = obj;
                        bVar.n = obj;
                        bVar.f164o = null;
                        dVar.f1731o = bVar;
                    }
                    dVar.f1731o.getClass();
                }
                break;
        }
    }
}
