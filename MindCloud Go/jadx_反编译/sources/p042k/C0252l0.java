package p042k;

import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import p030g3.n;
import p038j.i;
import p038j.j;

/* JADX INFO: renamed from: k.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0252l0 extends AbstractC0240f0 implements InterfaceC0242g0 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final Method f7080J;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public n f7081I;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f7080J = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // p042k.InterfaceC0242g0
    public final void g(i iVar, MenuItem menuItem) {
        n nVar = this.f7081I;
        if (nVar != null) {
            nVar.g(iVar, menuItem);
        }
    }

    @Override // p042k.InterfaceC0242g0
    public final void j(i iVar, j jVar) {
        n nVar = this.f7081I;
        if (nVar != null) {
            nVar.j(iVar, jVar);
        }
    }
}
