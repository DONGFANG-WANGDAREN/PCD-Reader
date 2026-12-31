package io.sentry;

import io.sentry.util.LazyEvaluator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements LazyEvaluator.Evaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6727b;

    public /* synthetic */ t(int i4, Object obj) {
        this.f6726a = i4;
        this.f6727b = obj;
    }

    @Override // io.sentry.util.LazyEvaluator.Evaluator
    public final Object evaluate() {
        switch (this.f6726a) {
            case 0:
                return ((SentryOptions) this.f6727b).lambda$new$0();
            case 1:
                return ((SentryOptions) this.f6727b).lambda$new$1();
            case 2:
                return ((SentryOptions) this.f6727b).lambda$new$2();
            default:
                return SpanId.lambda$new$0((String) this.f6727b);
        }
    }
}
