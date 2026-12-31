package z1;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f9414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p090v1.b f9415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p090v1.b f9416c;

    public e(ClassLoader classLoader, p090v1.b bVar) {
        this.f9414a = classLoader;
        this.f9415b = bVar;
        this.f9416c = new p090v1.b(classLoader);
    }

    public final WindowLayoutComponent a() {
        p090v1.b bVar = this.f9416c;
        bVar.getClass();
        boolean zB = false;
        try {
            new p090v1.a(bVar, 0).invoke();
            if (k2.a.U("WindowExtensionsProvider#getWindowExtensions is not valid", new p090v1.a(bVar, 1)) && k2.a.U("WindowExtensions#getWindowLayoutComponent is not valid", new d(this, 3)) && k2.a.U("FoldingFeature class is not valid", new d(this, 0))) {
                int iA = p095w1.e.a();
                if (iA == 1) {
                    zB = b();
                } else if (2 <= iA && iA <= Integer.MAX_VALUE && b()) {
                    if (k2.a.U("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new d(this, 2))) {
                        zB = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!zB) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    public final boolean b() {
        return k2.a.U("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new d(this, 1));
    }
}
