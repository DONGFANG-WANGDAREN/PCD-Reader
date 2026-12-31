package E;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public class k0 extends d4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WindowInsetsController f305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f306c;

    public k0(Window window) {
        this.f305b = window.getInsetsController();
        this.f306c = window;
    }

    @Override // d4.a
    public void L(boolean z4) {
        c0(16, 16, z4);
    }

    @Override // d4.a
    public void M(boolean z4) {
        c0(8192, 8, z4);
    }

    public final void c0(int i4, int i5, boolean z4) {
        Window window = this.f306c;
        if (window == null) {
            if (z4) {
                this.f305b.setSystemBarsAppearance(i5, i5);
                return;
            } else {
                this.f305b.setSystemBarsAppearance(0, i5);
                return;
            }
        }
        if (z4) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(i4 | decorView.getSystemUiVisibility());
        } else {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility((~i4) & decorView2.getSystemUiVisibility());
        }
    }
}
