package p006b0;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements Executor {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3952l;

    public /* synthetic */ D(int i4, Object obj) {
        this.f3951k = i4;
        this.f3952l = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f3951k) {
            case 0:
                ((X.D) this.f3952l).c(runnable);
                break;
            default:
                ((Handler) this.f3952l).post(runnable);
                break;
        }
    }
}
