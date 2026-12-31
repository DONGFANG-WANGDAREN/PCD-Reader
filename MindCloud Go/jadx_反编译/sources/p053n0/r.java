package p053n0;

import A2.j;
import p072r0.b0;
import v0.n;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f7462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f7463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f7464c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f7466f;

    public r(s sVar, w wVar, int i4, InterfaceC0283d interfaceC0283d) {
        this.f7466f = sVar;
        this.f7463b = new n(j.i(i4, "ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper "));
        b0 b0Var = new b0(sVar.f7473k, null, null);
        this.f7464c = b0Var;
        this.f7462a = new q(sVar, wVar, i4, b0Var, interfaceC0283d);
        b0Var.f8195f = sVar.f7475m;
    }

    public final void a() {
        if (this.d) {
            return;
        }
        this.f7462a.f7460b.f7407t = true;
        this.d = true;
        s.a(this.f7466f);
    }
}
