package io.sentry.android.core;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.cache.EnvelopeCache;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.hints.BlockingFlushHint;
import io.sentry.protocol.SentryId;
import io.sentry.transport.ICurrentDateProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class ApplicationExitInfoHistoryDispatcher implements Runnable {
    static final long NINETY_DAYS_THRESHOLD = TimeUnit.DAYS.toMillis(91);
    private final Context context;
    private final SentryAndroidOptions options;
    private final ApplicationExitInfoPolicy policy;
    private final IScopes scopes;
    private final long threshold;

    public interface ApplicationExitInfoPolicy {
        Report buildReport(ApplicationExitInfo applicationExitInfo, boolean z4);

        String getLabel();

        Long getLastReportedTimestamp();

        int getTargetReason();

        boolean shouldReportHistorical();
    }

    public static final class Report {
        private final SentryEvent event;
        private final BlockingFlushHint flushHint;
        private final Hint hint;

        public Report(SentryEvent sentryEvent, Hint hint, BlockingFlushHint blockingFlushHint) {
            this.event = sentryEvent;
            this.hint = hint;
            this.flushHint = blockingFlushHint;
        }

        public SentryEvent getEvent() {
            return this.event;
        }

        public BlockingFlushHint getFlushHint() {
            return this.flushHint;
        }

        public Hint getHint() {
            return this.hint;
        }
    }

    public ApplicationExitInfoHistoryDispatcher(Context context, IScopes iScopes, SentryAndroidOptions sentryAndroidOptions, ICurrentDateProvider iCurrentDateProvider, ApplicationExitInfoPolicy applicationExitInfoPolicy) {
        this.context = ContextUtils.getApplicationContext(context);
        this.scopes = iScopes;
        this.options = sentryAndroidOptions;
        this.policy = applicationExitInfoPolicy;
        this.threshold = iCurrentDateProvider.getCurrentTimeMillis() - NINETY_DAYS_THRESHOLD;
    }

    private ApplicationExitInfo removeLatest(List<ApplicationExitInfo> list) {
        Iterator<ApplicationExitInfo> it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoG = N1.b.g(it.next());
            if (applicationExitInfoG.getReason() == this.policy.getTargetReason()) {
                it.remove();
                return applicationExitInfoG;
            }
        }
        return null;
    }

    private void report(ApplicationExitInfo applicationExitInfo, boolean z4) {
        BlockingFlushHint flushHint;
        Report reportBuildReport = this.policy.buildReport(applicationExitInfo, z4);
        if (reportBuildReport == null || this.scopes.captureEvent(reportBuildReport.getEvent(), reportBuildReport.getHint()).equals(SentryId.EMPTY_ID) || (flushHint = reportBuildReport.getFlushHint()) == null || flushHint.waitFlush()) {
            return;
        }
        this.options.getLogger().log(SentryLevel.WARNING, "Timed out waiting to flush %s event to disk. Event: %s", this.policy.getLabel(), reportBuildReport.getEvent().getEventId());
    }

    private void reportHistorical(List<ApplicationExitInfo> list, Long l3) {
        Collections.reverse(list);
        Iterator<ApplicationExitInfo> it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoG = N1.b.g(it.next());
            if (applicationExitInfoG.getReason() == this.policy.getTargetReason()) {
                if (applicationExitInfoG.getTimestamp() < this.threshold) {
                    this.options.getLogger().log(SentryLevel.DEBUG, "%s happened too long ago %s.", this.policy.getLabel(), applicationExitInfoG);
                } else if (l3 == null || applicationExitInfoG.getTimestamp() > l3.longValue()) {
                    report(applicationExitInfoG, false);
                } else {
                    this.options.getLogger().log(SentryLevel.DEBUG, "%s has already been reported %s.", this.policy.getLabel(), applicationExitInfoG);
                }
            }
        }
    }

    private void waitPreviousSessionFlush() {
        IEnvelopeCache envelopeDiskCache = this.options.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof EnvelopeCache) && this.options.isEnableAutoSessionTracking()) {
            EnvelopeCache envelopeCache = (EnvelopeCache) envelopeDiskCache;
            if (envelopeCache.waitPreviousSessionFlush()) {
                return;
            }
            this.options.getLogger().log(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file.", new Object[0]);
            envelopeCache.flushPreviousSession();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        ActivityManager activityManager = (ActivityManager) this.context.getSystemService("activity");
        if (activityManager == null) {
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to retrieve ActivityManager.", new Object[0]);
            return;
        }
        List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.isEmpty()) {
            this.options.getLogger().log(SentryLevel.DEBUG, "No records in historical exit reasons.", new Object[0]);
            return;
        }
        waitPreviousSessionFlush();
        ArrayList arrayList = new ArrayList(historicalProcessExitReasons);
        Long lastReportedTimestamp = this.policy.getLastReportedTimestamp();
        ApplicationExitInfo applicationExitInfoRemoveLatest = removeLatest(arrayList);
        if (applicationExitInfoRemoveLatest == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "No %ss have been found in the historical exit reasons list.", this.policy.getLabel());
            return;
        }
        if (applicationExitInfoRemoveLatest.getTimestamp() < this.threshold) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Latest %s happened too long ago, returning early.", this.policy.getLabel());
            return;
        }
        if (lastReportedTimestamp != null && applicationExitInfoRemoveLatest.getTimestamp() <= lastReportedTimestamp.longValue()) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Latest %s has already been reported, returning early.", this.policy.getLabel());
            return;
        }
        if (this.policy.shouldReportHistorical()) {
            reportHistorical(arrayList, lastReportedTimestamp);
        }
        report(applicationExitInfoRemoveLatest, true);
    }
}
