package io.sentry.android.core;

import io.sentry.util.LazyEvaluator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements LazyEvaluator.Evaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SentryAndroidOptions f6573b;

    public /* synthetic */ i(SentryAndroidOptions sentryAndroidOptions, int i4) {
        this.f6572a = i4;
        this.f6573b = sentryAndroidOptions;
    }

    @Override // io.sentry.util.LazyEvaluator.Evaluator
    public final Object evaluate() {
        switch (this.f6572a) {
            case 0:
                return this.f6573b.getExecutorService();
            case 1:
                return AndroidOptionsInitializer.lambda$installDefaultIntegrations$1(this.f6573b);
            default:
                return this.f6573b.getExecutorService();
        }
    }
}
