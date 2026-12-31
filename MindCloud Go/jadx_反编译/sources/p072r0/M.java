package p072r0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8093k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ U f8094l;

    public /* synthetic */ M(U u, int i4) {
        this.f8093k = i4;
        this.f8094l = u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8093k) {
            case 0:
                this.f8094l.f8137T = true;
                break;
            case 1:
                this.f8094l.A();
                break;
            default:
                U u = this.f8094l;
                if (!u.f8143Z) {
                    InterfaceC0337y interfaceC0337y = u.f8120B;
                    interfaceC0337y.getClass();
                    interfaceC0337y.p(u);
                }
                break;
        }
    }
}
