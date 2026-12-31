package io.sentry.android.core;

import androidx.core.app.FrameMetricsAggregator;
import io.sentry.ISentryExecutorService;
import io.sentry.util.LazyEvaluator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements LazyEvaluator.Evaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6590b;

    public /* synthetic */ l(int i4, Object obj) {
        this.f6589a = i4;
        this.f6590b = obj;
    }

    @Override // io.sentry.util.LazyEvaluator.Evaluator
    public final Object evaluate() {
        switch (this.f6589a) {
            case 0:
                return AndroidTransactionProfiler.lambda$new$1((ISentryExecutorService) this.f6590b);
            default:
                return ActivityFramesTracker.lambda$new$1((FrameMetricsAggregator) this.f6590b);
        }
    }
}
