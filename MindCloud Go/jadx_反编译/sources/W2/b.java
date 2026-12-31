package W2;

import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2603b;

    public /* synthetic */ b(int i4, Object obj) {
        this.f2602a = i4;
        this.f2603b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f2602a) {
            case 0:
                ((d) this.f2603b).onBackPressed();
                break;
            default:
                ((Runnable) this.f2603b).run();
                break;
        }
    }
}
