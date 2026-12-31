package io.sentry.metrics;

import io.sentry.SentryMetricsEvent;

/* JADX INFO: loaded from: classes.dex */
public interface IMetricsBatchProcessor {
    void add(SentryMetricsEvent sentryMetricsEvent);

    void close(boolean z4);

    void flush(long j4);
}
