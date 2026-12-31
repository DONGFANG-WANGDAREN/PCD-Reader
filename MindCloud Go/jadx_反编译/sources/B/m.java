package B;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class m extends Thread {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f103k;

    public m(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f103k = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f103k);
        super.run();
    }
}
