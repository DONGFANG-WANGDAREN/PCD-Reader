package io.sentry.android.core;

import io.sentry.util.LazyEvaluator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements LazyEvaluator.Evaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6597a;

    public /* synthetic */ o(int i4) {
        this.f6597a = i4;
    }

    @Override // io.sentry.util.LazyEvaluator.Evaluator
    public final Object evaluate() {
        switch (this.f6597a) {
            case 0:
                return DefaultAndroidEventProcessor.lambda$new$0();
            case 1:
                return LifecycleWatcher.lambda$new$0();
            default:
                return ActivityFramesTracker.lambda$new$0();
        }
    }
}
