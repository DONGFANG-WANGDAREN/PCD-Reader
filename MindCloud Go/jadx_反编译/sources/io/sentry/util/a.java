package io.sentry.util;

import io.sentry.ILogger;
import io.sentry.SentryOptions;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements LazyEvaluator.Evaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LoadClass f6743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6744c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(LoadClass loadClass, String str, Object obj, int i4) {
        this.f6742a = i4;
        this.f6743b = loadClass;
        this.f6744c = str;
        this.d = obj;
    }

    @Override // io.sentry.util.LazyEvaluator.Evaluator
    public final Object evaluate() {
        switch (this.f6742a) {
            case 0:
                return this.f6743b.lambda$isClassAvailableLazy$0(this.f6744c, (ILogger) this.d);
            default:
                return this.f6743b.lambda$isClassAvailableLazy$1(this.f6744c, (SentryOptions) this.d);
        }
    }
}
