package E;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.mindcloudgo.go.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static h0 b(View view, h0 h0Var, Rect rect) {
        WindowInsets windowInsetsB = h0Var.b();
        if (windowInsetsB != null) {
            return h0.c(view.computeSystemWindowInsets(windowInsetsB, rect), view);
        }
        rect.setEmpty();
        return h0Var;
    }

    public static void c(View view, InterfaceC0014o interfaceC0014o) {
        A a4 = interfaceC0014o != null ? new A(view, interfaceC0014o) : null;
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, a4);
        }
        if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
            return;
        }
        if (a4 != null) {
            view.setOnApplyWindowInsetsListener(a4);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        }
    }
}
