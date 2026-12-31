package E;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class A implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h0 f246a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0014o f248c;

    public A(View view, InterfaceC0014o interfaceC0014o) {
        this.f247b = view;
        this.f248c = interfaceC0014o;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        h0 h0VarC = h0.c(windowInsets, view);
        int i4 = Build.VERSION.SDK_INT;
        InterfaceC0014o interfaceC0014o = this.f248c;
        if (i4 < 30) {
            B.a(windowInsets, this.f247b);
            if (h0VarC.equals(this.f246a)) {
                return interfaceC0014o.b(h0VarC).b();
            }
        }
        this.f246a = h0VarC;
        h0 h0VarB = interfaceC0014o.b(h0VarC);
        if (i4 >= 30) {
            return h0VarB.b();
        }
        Field field = H.f249a;
        view.requestApplyInsets();
        return h0VarB.b();
    }
}
