package z1;

import K3.s;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.core.util.function.Consumer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public final class d extends K3.j implements J3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9412k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f9413l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(e eVar, int i4) {
        super(0);
        this.f9412k = i4;
        this.f9413l = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x0163  */
    @Override // J3.a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        boolean z4;
        Class clsB;
        boolean z5;
        boolean z6;
        switch (this.f9412k) {
            case 0:
                Class<?> clsLoadClass = this.f9413l.f9414a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                K3.i.d(clsLoadClass, "loader.loadClass(FOLDING_FEATURE_CLASS)");
                Method method = clsLoadClass.getMethod("getBounds", null);
                Method method2 = clsLoadClass.getMethod("getType", null);
                Method method3 = clsLoadClass.getMethod("getState", null);
                K3.i.d(method, "getBoundsMethod");
                if (k2.a.m(method, s.a(Rect.class)) && Modifier.isPublic(method.getModifiers())) {
                    K3.i.d(method2, "getTypeMethod");
                    Class cls = Integer.TYPE;
                    if (k2.a.m(method2, s.a(cls)) && Modifier.isPublic(method2.getModifiers())) {
                        K3.i.d(method3, "getStateMethod");
                        if (k2.a.m(method3, s.a(cls)) && Modifier.isPublic(method3.getModifiers())) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 1:
                e eVar = this.f9413l;
                try {
                    clsB = eVar.f9415b.b();
                    break;
                } catch (ClassNotFoundException unused) {
                    clsB = null;
                }
                if (clsB == null) {
                    return Boolean.FALSE;
                }
                Class<?> clsLoadClass2 = eVar.f9414a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                K3.i.d(clsLoadClass2, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method method4 = clsLoadClass2.getMethod("addWindowLayoutInfoListener", Activity.class, clsB);
                Method method5 = clsLoadClass2.getMethod("removeWindowLayoutInfoListener", clsB);
                K3.i.d(method4, "addListenerMethod");
                if (Modifier.isPublic(method4.getModifiers())) {
                    K3.i.d(method5, "removeListenerMethod");
                    if (Modifier.isPublic(method5.getModifiers())) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            case 2:
                Class<?> clsLoadClass3 = this.f9413l.f9414a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                K3.i.d(clsLoadClass3, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method method6 = clsLoadClass3.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                Method method7 = clsLoadClass3.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                K3.i.d(method6, "addListenerMethod");
                if (Modifier.isPublic(method6.getModifiers())) {
                    K3.i.d(method7, "removeListenerMethod");
                    if (Modifier.isPublic(method7.getModifiers())) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } else {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            default:
                e eVar2 = this.f9413l;
                Class<?> clsLoadClass4 = eVar2.f9416c.f8898a.loadClass("androidx.window.extensions.WindowExtensions");
                K3.i.d(clsLoadClass4, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                Method method8 = clsLoadClass4.getMethod("getWindowLayoutComponent", null);
                Class<?> clsLoadClass5 = eVar2.f9414a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                K3.i.d(clsLoadClass5, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                K3.i.d(method8, "getWindowLayoutComponentMethod");
                return Boolean.valueOf(Modifier.isPublic(method8.getModifiers()) && method8.getReturnType().equals(clsLoadClass5));
        }
    }
}
