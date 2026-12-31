package io.sentry.android.core;

import android.content.Context;
import android.os.SystemClock;
import io.sentry.Sentry;
import io.sentry.SentryOptions;
import io.sentry.android.core.util.AndroidLazyEvaluator;
import io.sentry.transport.ICurrentDateProvider;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ICurrentDateProvider, AndroidLazyEvaluator.AndroidEvaluator, Sentry.OptionsConfiguration {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6547k;

    public /* synthetic */ a(int i4) {
        this.f6547k = i4;
    }

    @Override // io.sentry.Sentry.OptionsConfiguration
    public void configure(SentryOptions sentryOptions) {
        SentryAndroid.lambda$init$0((SentryAndroidOptions) sentryOptions);
    }

    @Override // io.sentry.android.core.util.AndroidLazyEvaluator.AndroidEvaluator
    public Object evaluate(Context context) {
        switch (this.f6547k) {
            case 1:
                return ContextUtils.lambda$static$4(context);
            case 2:
                return ContextUtils.lambda$static$0(context);
            case 3:
                return ContextUtils.lambda$static$1(context);
            case 4:
                return ContextUtils.lambda$static$2(context);
            default:
                return ContextUtils.lambda$static$3(context);
        }
    }

    @Override // io.sentry.transport.ICurrentDateProvider
    public long getCurrentTimeMillis() {
        return SystemClock.uptimeMillis();
    }
}
