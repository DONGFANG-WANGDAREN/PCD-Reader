package p072r0;

import X.InterfaceC0132g;
import p027g0.e;
import p058o0.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements InterfaceC0132g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f8062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0332t f8063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g f8064m;
    public final /* synthetic */ int n;

    public /* synthetic */ D(e eVar, C0332t c0332t, g gVar, int i4) {
        this.f8062k = eVar;
        this.f8063l = c0332t;
        this.f8064m = gVar;
        this.n = i4;
    }

    @Override // X.InterfaceC0132g
    public final void accept(Object obj) {
        H h5 = (H) obj;
        e eVar = this.f8062k;
        h5.y(eVar.f5375a, eVar.f5376b, this.f8063l, this.f8064m, this.n);
    }
}
