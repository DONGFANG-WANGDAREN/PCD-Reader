package z1;

import androidx.window.extensions.layout.WindowLayoutComponent;

/* JADX INFO: loaded from: classes.dex */
public final class f extends K3.j implements J3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f9417k = new f(0);

    @Override // J3.a
    public final Object invoke() {
        WindowLayoutComponent windowLayoutComponentA;
        try {
            ClassLoader classLoader = h.class.getClassLoader();
            e eVar = classLoader != null ? new e(classLoader, new p090v1.b(classLoader)) : null;
            if (eVar == null || (windowLayoutComponentA = eVar.a()) == null) {
                return null;
            }
            K3.i.d(classLoader, "loader");
            p090v1.b bVar = new p090v1.b(classLoader);
            int iA = p095w1.e.a();
            if (iA >= 2) {
                return new B1.d(windowLayoutComponentA);
            }
            return iA == 1 ? new B1.c(windowLayoutComponentA, bVar) : new B1.a();
        } catch (Throwable unused) {
            g gVar = g.f9418a;
            return null;
        }
    }
}
