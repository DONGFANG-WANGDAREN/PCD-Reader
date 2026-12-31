package io.sentry.android.replay.util;

import K3.i;
import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class ReplayRunnable implements Runnable {
    public static final int $stable = 8;
    private final /* synthetic */ Runnable $$delegate_0;
    private final String taskName;

    public ReplayRunnable(String str, Runnable runnable) {
        i.e(str, "taskName");
        i.e(runnable, "delegate");
        this.taskName = str;
        this.$$delegate_0 = runnable;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.$$delegate_0.run();
    }
}
