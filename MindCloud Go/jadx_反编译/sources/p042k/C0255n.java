package p042k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import p011c0.e;

/* JADX INFO: renamed from: k.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0255n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f7085b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0255n f7086c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0256n0 f7087a;

    public static synchronized void b() {
        if (f7086c == null) {
            C0255n c0255n = new C0255n();
            f7086c = c0255n;
            c0255n.f7087a = C0256n0.b();
            C0256n0 c0256n0 = f7086c.f7087a;
            e eVar = new e();
            synchronized (c0256n0) {
                c0256n0.f7093e = eVar;
            }
        }
    }

    public static void c(Drawable drawable, I0 i1, int[] iArr) {
        PorterDuff.Mode mode = C0256n0.f7088f;
        int[] state = drawable.getState();
        int[] iArr2 = N.f6953a;
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z4 = i1.f6941b;
        if (!z4 && !i1.f6940a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterE = null;
        ColorStateList colorStateList = z4 ? (ColorStateList) i1.f6942c : null;
        PorterDuff.Mode mode2 = i1.f6940a ? (PorterDuff.Mode) i1.d : C0256n0.f7088f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterE = C0256n0.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final synchronized Drawable a(Context context, int i4) {
        return this.f7087a.c(context, i4);
    }
}
