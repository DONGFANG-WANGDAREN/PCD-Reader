package p042k;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import io.sentry.SentryLockReason;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f6953a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f6954b = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rect f6955c = new Rect();

    public static void a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 29 || i4 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f6953a);
        } else {
            drawable.setState(f6954b);
        }
        drawable.setState(state);
    }

    public static Rect b(Drawable drawable) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            Insets insetsA = M.a(drawable);
            return new Rect(insetsA.left, insetsA.top, insetsA.right, insetsA.bottom);
        }
        if (i4 >= 29) {
            boolean z4 = L.f6945a;
        } else if (L.f6945a) {
            try {
                Object objInvoke = L.f6946b.invoke(drawable, null);
                if (objInvoke != null) {
                    return new Rect(L.f6947c.getInt(objInvoke), L.d.getInt(objInvoke), L.f6948e.getInt(objInvoke), L.f6949f.getInt(objInvoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f6955c;
    }

    public static PorterDuff.Mode c(int i4, PorterDuff.Mode mode) {
        if (i4 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i4 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i4 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i4) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case SentryLockReason.ANY /* 15 */:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
