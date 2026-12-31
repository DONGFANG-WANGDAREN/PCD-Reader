package E;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h0 f297b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f298a;

    static {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 34) {
            f297b = a0.f280w;
        } else if (i4 >= 30) {
            f297b = Y.f278v;
        } else {
            f297b = d0.f290b;
        }
    }

    public h0(WindowInsets windowInsets) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 35) {
            this.f298a = new c0(this, windowInsets);
            return;
        }
        if (i4 >= 34) {
            this.f298a = new a0(this, windowInsets);
            return;
        }
        if (i4 >= 31) {
            this.f298a = new Z(this, windowInsets);
            return;
        }
        if (i4 >= 30) {
            this.f298a = new Y(this, windowInsets);
            return;
        }
        if (i4 >= 29) {
            this.f298a = new X(this, windowInsets);
        } else if (i4 >= 28) {
            this.f298a = new W(this, windowInsets);
        } else {
            this.f298a = new V(this, windowInsets);
        }
    }

    public static p093w.b a(p093w.b bVar, int i4, int i5, int i6, int i7) {
        int iMax = Math.max(0, bVar.f9022a - i4);
        int iMax2 = Math.max(0, bVar.f9023b - i5);
        int iMax3 = Math.max(0, bVar.f9024c - i6);
        int iMax4 = Math.max(0, bVar.d - i7);
        return (iMax == i4 && iMax2 == i5 && iMax3 == i6 && iMax4 == i7) ? bVar : p093w.b.b(iMax, iMax2, iMax3, iMax4);
    }

    public static h0 c(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        h0 h0Var = new h0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = H.f249a;
            h0 h0VarA = C.a(view);
            d0 d0Var = h0Var.f298a;
            d0Var.v(h0VarA);
            View rootView = view.getRootView();
            d0Var.d(rootView);
            d0Var.n(rootView);
            d0Var.o();
            d0Var.x(view.getWindowSystemUiVisibility());
        }
        return h0Var;
    }

    public final WindowInsets b() {
        d0 d0Var = this.f298a;
        if (d0Var instanceof U) {
            return ((U) d0Var).f267c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h0) {
            return Objects.equals(this.f298a, ((h0) obj).f298a);
        }
        return false;
    }

    public final int hashCode() {
        d0 d0Var = this.f298a;
        if (d0Var == null) {
            return 0;
        }
        return d0Var.hashCode();
    }

    public h0() {
        this.f298a = new d0(this);
    }
}
