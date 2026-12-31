package E;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class K extends T {
    public static Field g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f254h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Constructor f255i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f256j = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WindowInsets f257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p093w.b f258f;

    public K() {
        this.f257e = j();
    }

    private static WindowInsets j() {
        if (!f254h) {
            try {
                g = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e5);
            }
            f254h = true;
        }
        Field field = g;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e6) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e6);
            }
        }
        if (!f256j) {
            try {
                f255i = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e7) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e7);
            }
            f256j = true;
        }
        Constructor constructor = f255i;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e8) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e8);
            }
        }
        return null;
    }

    @Override // E.T
    public h0 b() {
        a();
        h0 h0VarC = h0.c(this.f257e, null);
        p093w.b[] bVarArr = this.f261b;
        d0 d0Var = h0VarC.f298a;
        d0Var.u(bVarArr);
        d0Var.w(this.f258f);
        d0Var.t(null);
        d0Var.y(this.f262c);
        d0Var.z(this.d);
        return h0VarC;
    }

    @Override // E.T
    public void f(p093w.b bVar) {
        this.f258f = bVar;
    }

    @Override // E.T
    public void h(p093w.b bVar) {
        WindowInsets windowInsets = this.f257e;
        if (windowInsets != null) {
            this.f257e = windowInsets.replaceSystemWindowInsets(bVar.f9022a, bVar.f9023b, bVar.f9024c, bVar.d);
        }
    }

    public K(h0 h0Var) {
        super(h0Var);
        this.f257e = h0Var.b();
    }
}
