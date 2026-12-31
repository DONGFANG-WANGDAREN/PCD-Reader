package E;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: renamed from: E.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0017s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f314a;

    public C0017s(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f314a = new C0016q(nestedScrollView);
        } else {
            this.f314a = new L1.g();
        }
    }
}
