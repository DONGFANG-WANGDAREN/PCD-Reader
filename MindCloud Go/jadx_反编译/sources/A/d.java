package A;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Executor {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f2l;

    public /* synthetic */ d(Handler handler, int i4) {
        this.f1k = i4;
        this.f2l = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1k) {
            case 0:
                runnable.getClass();
                Handler handler = this.f2l;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 1:
                runnable.getClass();
                Handler handler2 = this.f2l;
                if (handler2.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler2 + " is shutting down");
            default:
                this.f2l.post(runnable);
                return;
        }
    }
}
