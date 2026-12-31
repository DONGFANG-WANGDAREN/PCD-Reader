package io.sentry;

import io.sentry.util.LazyEvaluator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements LazyEvaluator.Evaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6671a;

    public /* synthetic */ g(int i4) {
        this.f6671a = i4;
    }

    @Override // io.sentry.util.LazyEvaluator.Evaluator
    public final Object evaluate() {
        switch (this.f6671a) {
            case 0:
                return SentryOptions.empty();
            case 1:
                return SentryOptions.empty();
            case 2:
                return SentryOptions.lambda$new$3();
            default:
                return SentryUUID.generateSpanId();
        }
    }
}
