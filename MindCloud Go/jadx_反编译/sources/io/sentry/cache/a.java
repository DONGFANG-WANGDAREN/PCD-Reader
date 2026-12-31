package io.sentry.cache;

import io.sentry.util.LazyEvaluator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements LazyEvaluator.Evaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6658b;

    public /* synthetic */ a(int i4, Object obj) {
        this.f6657a = i4;
        this.f6658b = obj;
    }

    @Override // io.sentry.util.LazyEvaluator.Evaluator
    public final Object evaluate() {
        switch (this.f6657a) {
            case 0:
                return ((CacheStrategy) this.f6658b).lambda$new$0();
            default:
                return ((PersistingScopeObserver) this.f6658b).lambda$new$0();
        }
    }
}
