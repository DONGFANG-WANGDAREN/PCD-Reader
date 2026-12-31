package io.sentry.android.replay.util;

import K3.f;
import K3.i;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class MainLooperHandler {
    public static final int $stable = 8;
    private final Handler handler;

    /* JADX WARN: Multi-variable type inference failed */
    public MainLooperHandler() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final Handler getHandler() {
        return this.handler;
    }

    public final boolean post(Runnable runnable) {
        i.e(runnable, "runnable");
        return this.handler.post(runnable);
    }

    public final boolean postDelayed(Runnable runnable, long j4) {
        Handler handler = this.handler;
        if (runnable == null) {
            return false;
        }
        return handler.postDelayed(runnable, j4);
    }

    public final void removeCallbacks(Runnable runnable) {
        Handler handler = this.handler;
        if (runnable == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    public MainLooperHandler(Looper looper) {
        i.e(looper, "looper");
        this.handler = new Handler(looper);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MainLooperHandler(Looper looper, int i4, f fVar) {
        if ((i4 & 1) != 0) {
            looper = Looper.getMainLooper();
            i.d(looper, "getMainLooper(...)");
        }
        this(looper);
    }
}
