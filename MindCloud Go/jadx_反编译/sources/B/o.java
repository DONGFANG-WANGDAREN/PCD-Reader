package B;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f104k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h f105l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Handler f106m;

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        try {
            objCall = this.f104k.call();
        } catch (Exception unused) {
            objCall = null;
        }
        this.f106m.post(new a(1, this.f105l, objCall));
    }
}
