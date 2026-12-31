package io.sentry.android.replay.util;

import A2.c;
import K3.i;
import io.sentry.ISentryExecutorService;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.concurrent.Future;
import p066q.a;

/* JADX INFO: loaded from: classes.dex */
public final class ExecutorsKt {
    public static final Future<?> submitSafely(ISentryExecutorService iSentryExecutorService, SentryOptions sentryOptions, String str, Runnable runnable) {
        i.e(iSentryExecutorService, "<this>");
        i.e(sentryOptions, RRWebOptionsEvent.EVENT_TAG);
        i.e(str, "taskName");
        i.e(runnable, "task");
        try {
            return iSentryExecutorService.submit(new c((Object) runnable, (Object) sentryOptions, str, 8));
        } catch (Throwable th) {
            sentryOptions.getLogger().log(SentryLevel.ERROR, a.d("Failed to submit task ", str, " to executor"), th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void submitSafely$lambda$0(Runnable runnable, SentryOptions sentryOptions, String str) {
        try {
            runnable.run();
        } catch (Throwable th) {
            sentryOptions.getLogger().log(SentryLevel.ERROR, "Failed to execute task " + str, th);
        }
    }
}
