package I1;

import android.os.Build;
import h3.o;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f566k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ o f567l;

    public /* synthetic */ b(o oVar, int i4) {
        this.f566k = i4;
        this.f567l = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f566k) {
            case 0:
                this.f567l.b("Error", "Invalid BSSID representation", "");
                break;
            case 1:
                this.f567l.b("Error", "Invalid BSSID representation", "");
                break;
            default:
                this.f567l.b("Error", "WEP is not supported for Android SDK " + Build.VERSION.SDK_INT, "");
                break;
        }
    }
}
