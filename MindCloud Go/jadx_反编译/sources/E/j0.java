package E;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends i0 {
    @Override // d4.a
    public final void L(boolean z4) {
        Window window = this.f300b;
        if (!z4) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
        } else {
            window.clearFlags(134217728);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 16);
        }
    }
}
