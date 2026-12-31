package E;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends Z {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final h0 f280w = h0.c(WindowInsets.CONSUMED, null);

    public a0(h0 h0Var, WindowInsets windowInsets) {
        super(h0Var, windowInsets);
    }

    @Override // E.Y, E.U
    public p093w.b F(int i4) {
        return p093w.b.c(this.f267c.getInsetsIgnoringVisibility(g0.a(i4)));
    }

    @Override // E.Y, E.U, E.d0
    public p093w.b h(int i4) {
        return p093w.b.c(this.f267c.getInsets(g0.a(i4)));
    }

    @Override // E.Y, E.U, E.d0
    public boolean s(int i4) {
        return this.f267c.isVisible(g0.a(i4));
    }

    @Override // E.U, E.d0
    public void n(View view) {
    }
}
