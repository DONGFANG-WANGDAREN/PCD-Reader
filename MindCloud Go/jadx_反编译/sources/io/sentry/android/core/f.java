package io.sentry.android.core;

import io.sentry.ISpan;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6563k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ActivityLifecycleIntegration f6564l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ISpan f6565m;
    public final /* synthetic */ ISpan n;

    public /* synthetic */ f(ActivityLifecycleIntegration activityLifecycleIntegration, ISpan iSpan, ISpan iSpan2, int i4) {
        this.f6563k = i4;
        this.f6564l = activityLifecycleIntegration;
        this.f6565m = iSpan;
        this.n = iSpan2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6563k) {
            case 0:
                this.f6564l.lambda$startTracing$1(this.f6565m, this.n);
                break;
            case 1:
                this.f6564l.lambda$onActivityResumed$8(this.f6565m, this.n);
                break;
            default:
                this.f6564l.lambda$onActivityResumed$9(this.f6565m, this.n);
                break;
        }
    }
}
