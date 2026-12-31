package E;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class W extends V {
    public W(h0 h0Var, WindowInsets windowInsets) {
        super(h0Var, windowInsets);
    }

    @Override // E.d0
    public h0 a() {
        return h0.c(this.f267c.consumeDisplayCutout(), null);
    }

    @Override // E.U, E.d0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W)) {
            return false;
        }
        W w4 = (W) obj;
        return Objects.equals(this.f267c, w4.f267c) && Objects.equals(this.g, w4.g) && U.L(this.f270h, w4.f270h);
    }

    @Override // E.d0
    public C0005f g() {
        DisplayCutout displayCutout = this.f267c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0005f(displayCutout);
    }

    @Override // E.d0
    public int hashCode() {
        return this.f267c.hashCode();
    }
}
