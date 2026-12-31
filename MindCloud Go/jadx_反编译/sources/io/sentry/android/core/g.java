package io.sentry.android.core;

import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.Scope;
import io.sentry.ScopeCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements ScopeCallback, Scope.IWithTransaction {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6566k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6567l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ITransaction f6568m;

    public /* synthetic */ g(ITransaction iTransaction, IScope iScope) {
        this.f6566k = 2;
        this.f6568m = iTransaction;
        this.f6567l = iScope;
    }

    @Override // io.sentry.Scope.IWithTransaction
    public void accept(ITransaction iTransaction) {
        ActivityLifecycleIntegration.lambda$clearScope$4(this.f6568m, (IScope) this.f6567l, iTransaction);
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        switch (this.f6566k) {
            case 0:
                ((ActivityLifecycleIntegration) this.f6567l).lambda$startTracing$2(this.f6568m, iScope);
                break;
            default:
                ((ActivityLifecycleIntegration) this.f6567l).lambda$finishTransaction$5(this.f6568m, iScope);
                break;
        }
    }

    public /* synthetic */ g(ActivityLifecycleIntegration activityLifecycleIntegration, ITransaction iTransaction, int i4) {
        this.f6566k = i4;
        this.f6567l = activityLifecycleIntegration;
        this.f6568m = iTransaction;
    }
}
