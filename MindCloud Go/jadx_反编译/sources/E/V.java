package E;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class V extends U {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p093w.b f275r;

    public V(h0 h0Var, WindowInsets windowInsets) {
        super(h0Var, windowInsets);
        this.f275r = null;
    }

    @Override // E.d0
    public h0 b() {
        return h0.c(this.f267c.consumeStableInsets(), null);
    }

    @Override // E.d0
    public h0 c() {
        return h0.c(this.f267c.consumeSystemWindowInsets(), null);
    }

    @Override // E.d0
    public final p093w.b j() {
        if (this.f275r == null) {
            WindowInsets windowInsets = this.f267c;
            this.f275r = p093w.b.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f275r;
    }

    @Override // E.d0
    public boolean q() {
        return this.f267c.isConsumed();
    }

    @Override // E.d0
    public void w(p093w.b bVar) {
        this.f275r = bVar;
    }
}
