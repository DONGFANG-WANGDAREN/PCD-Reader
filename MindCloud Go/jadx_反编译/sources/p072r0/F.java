package p072r0;

import X.InterfaceC0132g;
import java.io.IOException;
import p027g0.e;
import p058o0.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements InterfaceC0132g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f8068k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0332t f8069l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g f8070m;
    public final /* synthetic */ IOException n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f8071o;

    public /* synthetic */ F(e eVar, C0332t c0332t, g gVar, IOException iOException, boolean z4) {
        this.f8068k = eVar;
        this.f8069l = c0332t;
        this.f8070m = gVar;
        this.n = iOException;
        this.f8071o = z4;
    }

    @Override // X.InterfaceC0132g
    public final void accept(Object obj) {
        H h5 = (H) obj;
        e eVar = this.f8068k;
        h5.e(eVar.f5375a, eVar.f5376b, this.f8069l, this.f8070m, this.n, this.f8071o);
    }
}
