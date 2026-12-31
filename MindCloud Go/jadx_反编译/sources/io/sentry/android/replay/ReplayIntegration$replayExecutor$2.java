package io.sentry.android.replay;

import K3.i;
import K3.j;
import io.sentry.SentryOptions;
import io.sentry.android.replay.util.ReplayExecutorService;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class ReplayIntegration$replayExecutor$2 extends j implements J3.a {
    final /* synthetic */ ReplayIntegration this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayIntegration$replayExecutor$2(ReplayIntegration replayIntegration) {
        super(0);
        this.this$0 = replayIntegration;
    }

    @Override // J3.a
    public final ReplayExecutorService invoke() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ReplayIntegration.ReplayExecutorServiceThreadFactory());
        i.b(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        SentryOptions sentryOptions = this.this$0.options;
        if (sentryOptions != null) {
            return new ReplayExecutorService(scheduledExecutorServiceNewSingleThreadScheduledExecutor, sentryOptions);
        }
        i.g(RRWebOptionsEvent.EVENT_TAG);
        throw null;
    }
}
