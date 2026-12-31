package io.sentry.android.core;

import io.sentry.SentryExecutorService;
import io.sentry.util.LazyEvaluator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements LazyEvaluator.Evaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SentryExecutorService f6616b;

    public /* synthetic */ u(SentryExecutorService sentryExecutorService, int i4) {
        this.f6615a = i4;
        this.f6616b = sentryExecutorService;
    }

    @Override // io.sentry.util.LazyEvaluator.Evaluator
    public final Object evaluate() {
        switch (this.f6615a) {
            case 0:
                return SentryPerformanceProvider.lambda$createAndStartTransactionProfiler$1(this.f6616b);
            default:
                return SentryPerformanceProvider.lambda$createAndStartContinuousProfiler$0(this.f6616b);
        }
    }
}
