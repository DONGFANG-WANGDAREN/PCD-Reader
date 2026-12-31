package E;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class M extends T {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsets.Builder f259e;

    public M() {
        this.f259e = L.g();
    }

    @Override // E.T
    public h0 b() {
        a();
        h0 h0VarC = h0.c(this.f259e.build(), null);
        p093w.b[] bVarArr = this.f261b;
        d0 d0Var = h0VarC.f298a;
        d0Var.u(bVarArr);
        d0Var.t(null);
        d0Var.y(this.f262c);
        d0Var.z(this.d);
        return h0VarC;
    }

    @Override // E.T
    public void e(p093w.b bVar) {
        this.f259e.setMandatorySystemGestureInsets(bVar.d());
    }

    @Override // E.T
    public void f(p093w.b bVar) {
        this.f259e.setStableInsets(bVar.d());
    }

    @Override // E.T
    public void g(p093w.b bVar) {
        this.f259e.setSystemGestureInsets(bVar.d());
    }

    @Override // E.T
    public void h(p093w.b bVar) {
        this.f259e.setSystemWindowInsets(bVar.d());
    }

    @Override // E.T
    public void i(p093w.b bVar) {
        this.f259e.setTappableElementInsets(bVar.d());
    }

    public M(h0 h0Var) {
        WindowInsets.Builder builderG;
        super(h0Var);
        WindowInsets windowInsetsB = h0Var.b();
        if (windowInsetsB != null) {
            builderG = L.h(windowInsetsB);
        } else {
            builderG = L.g();
        }
        this.f259e = builderG;
    }
}
