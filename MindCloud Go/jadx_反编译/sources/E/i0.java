package E;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class i0 extends d4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Window f300b;

    public i0(Window window) {
        this.f300b = window;
    }

    @Override // d4.a
    public final void M(boolean z4) {
        Window window = this.f300b;
        if (!z4) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}
