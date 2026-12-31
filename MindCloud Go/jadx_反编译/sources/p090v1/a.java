package p090v1;

import K3.i;
import K3.j;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j implements J3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ b f8897l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(b bVar, int i4) {
        super(0);
        this.f8896k = i4;
        this.f8897l = bVar;
    }

    @Override // J3.a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        switch (this.f8896k) {
            case 0:
                Class<?> clsLoadClass = this.f8897l.f8898a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                i.d(clsLoadClass, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
                return clsLoadClass;
            default:
                b bVar = this.f8897l;
                Class<?> clsLoadClass2 = bVar.f8898a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                i.d(clsLoadClass2, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
                Method declaredMethod = clsLoadClass2.getDeclaredMethod("getWindowExtensions", null);
                Class<?> clsLoadClass3 = bVar.f8898a.loadClass("androidx.window.extensions.WindowExtensions");
                i.d(clsLoadClass3, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                i.d(declaredMethod, "getWindowExtensionsMethod");
                return Boolean.valueOf(declaredMethod.getReturnType().equals(clsLoadClass3) && Modifier.isPublic(declaredMethod.getModifiers()));
        }
    }
}
