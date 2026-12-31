package E;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends a0 {
    public c0(h0 h0Var, WindowInsets windowInsets) {
        super(h0Var, windowInsets);
    }

    @Override // E.U, E.d0
    public List<Rect> e(int i4) {
        return this.f267c.getBoundingRects(g0.a(i4));
    }

    @Override // E.U, E.d0
    public List<Rect> f(int i4) {
        return this.f267c.getBoundingRectsIgnoringVisibility(g0.a(i4));
    }

    @Override // E.U, E.d0
    public void o() {
    }
}
