package X;

import U.Q;
import p006b0.SurfaceHolderCallbackC0190z;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p006b0.E f2827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f2828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SurfaceHolderCallbackC0190z f2829c;
    public final B d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q f2830e = new Q();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D f2831f;
    public final v g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f2832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f2833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y f2834j;

    public z(p006b0.E e5, SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z, B b5, int i4, int i5, int i6, int i7) {
        this.f2827a = e5;
        this.f2829c = surfaceHolderCallbackC0190z;
        this.d = b5;
        this.f2831f = b5.a(e5.u, new j(1, this));
        this.g = new v(this, i4);
        this.f2832h = new w(this, i5);
        this.f2833i = new x(this, i6);
        this.f2834j = new y(this, i7);
        u uVar = new u(this);
        this.f2828b = uVar;
        e5.n.a(uVar);
    }
}
