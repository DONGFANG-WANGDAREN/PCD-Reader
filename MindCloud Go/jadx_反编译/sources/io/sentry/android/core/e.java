package io.sentry.android.core;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.ITransaction;
import io.sentry.Scope;
import io.sentry.Sentry;
import io.sentry.SentryOptions;
import io.sentry.TransactionFinishedCallback;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements TransactionFinishedCallback, Scope.IWithTransaction, ANRWatchDog.ANRListener, Sentry.OptionsConfiguration {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f6560k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6561l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6562m;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3) {
        this.f6560k = obj;
        this.f6561l = obj2;
        this.f6562m = obj3;
    }

    @Override // io.sentry.Scope.IWithTransaction
    public void accept(ITransaction iTransaction) {
        ((ActivityLifecycleIntegration) this.f6560k).lambda$applyScope$3((IScope) this.f6561l, (ITransaction) this.f6562m, iTransaction);
    }

    @Override // io.sentry.Sentry.OptionsConfiguration
    public void configure(SentryOptions sentryOptions) {
        SentryAndroid.lambda$init$1((ILogger) this.f6560k, (Context) this.f6561l, (Sentry.OptionsConfiguration) this.f6562m, (SentryAndroidOptions) sentryOptions);
    }

    @Override // io.sentry.TransactionFinishedCallback
    public void execute(ITransaction iTransaction) {
        ((ActivityLifecycleIntegration) this.f6560k).lambda$startTracing$0((WeakReference) this.f6561l, (String) this.f6562m, iTransaction);
    }

    @Override // io.sentry.android.core.ANRWatchDog.ANRListener
    public void onAppNotResponding(ApplicationNotResponding applicationNotResponding) {
        ((AnrIntegration) this.f6560k).lambda$startAnrWatchdog$1((IScopes) this.f6561l, (SentryAndroidOptions) this.f6562m, applicationNotResponding);
    }
}
