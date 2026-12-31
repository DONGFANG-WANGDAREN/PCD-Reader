package p040j2;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p052m2.f;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Executor {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6890k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f6891l;

    public a() {
        f fVar = new f(Looper.getMainLooper());
        Looper.getMainLooper();
        this.f6891l = fVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f6890k) {
            case 0:
                ((f) this.f6891l).post(runnable);
                break;
            default:
                ((f) this.f6891l).post(runnable);
                break;
        }
    }

    public a(Looper looper) {
        this.f6891l = new f(looper, 1);
    }
}
