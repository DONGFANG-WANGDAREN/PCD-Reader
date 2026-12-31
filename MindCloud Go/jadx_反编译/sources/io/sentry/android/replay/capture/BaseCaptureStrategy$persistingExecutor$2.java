package io.sentry.android.replay.capture;

import K3.i;
import K3.j;
import io.sentry.android.replay.util.ReplayExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class BaseCaptureStrategy$persistingExecutor$2 extends j implements J3.a {
    final /* synthetic */ BaseCaptureStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCaptureStrategy$persistingExecutor$2(BaseCaptureStrategy baseCaptureStrategy) {
        super(0);
        this.this$0 = baseCaptureStrategy;
    }

    @Override // J3.a
    public final ReplayExecutorService invoke() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new BaseCaptureStrategy.ReplayPersistingExecutorServiceThreadFactory());
        i.b(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        return new ReplayExecutorService(scheduledExecutorServiceNewSingleThreadScheduledExecutor, this.this$0.options);
    }
}
