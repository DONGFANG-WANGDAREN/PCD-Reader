package p072r0;

import X.InterfaceC0132g;
import p027g0.e;
import p058o0.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements InterfaceC0132g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8065k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f8066l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0332t f8067m;
    public final /* synthetic */ g n;

    public /* synthetic */ E(e eVar, C0332t c0332t, g gVar, int i4) {
        this.f8065k = i4;
        this.f8066l = eVar;
        this.f8067m = c0332t;
        this.n = gVar;
    }

    @Override // X.InterfaceC0132g
    public final void accept(Object obj) {
        H h5 = (H) obj;
        switch (this.f8065k) {
            case 0:
                e eVar = this.f8066l;
                h5.f(eVar.f5375a, eVar.f5376b, this.f8067m, this.n);
                break;
            default:
                e eVar2 = this.f8066l;
                h5.o(eVar2.f5375a, eVar2.f5376b, this.f8067m, this.n);
                break;
        }
    }
}
