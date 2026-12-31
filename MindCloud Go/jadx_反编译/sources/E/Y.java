package E;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class Y extends X {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final h0 f278v = h0.c(WindowInsets.CONSUMED, null);

    public Y(h0 h0Var, WindowInsets windowInsets) {
        super(h0Var, windowInsets);
    }

    @Override // E.U
    public p093w.b F(int i4) {
        return p093w.b.c(this.f267c.getInsetsIgnoringVisibility(e0.a(i4)));
    }

    @Override // E.U, E.d0
    public p093w.b h(int i4) {
        return p093w.b.c(this.f267c.getInsets(e0.a(i4)));
    }

    @Override // E.U, E.d0
    public boolean s(int i4) {
        return this.f267c.isVisible(e0.a(i4));
    }

    @Override // E.U, E.d0
    public final void d(View view) {
    }
}
