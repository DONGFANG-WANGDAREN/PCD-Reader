package io.sentry.protocol;

import io.sentry.SentryUUID;
import io.sentry.util.LazyEvaluator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements LazyEvaluator.Evaluator {
    @Override // io.sentry.util.LazyEvaluator.Evaluator
    public final Object evaluate() {
        return SentryUUID.generateSentryId();
    }
}
