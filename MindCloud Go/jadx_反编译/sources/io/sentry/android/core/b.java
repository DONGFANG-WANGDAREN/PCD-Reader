package io.sentry.android.core;

import android.app.Activity;
import io.sentry.ILogger;
import io.sentry.transport.ICurrentDateProvider;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6548k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6549l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6550m;

    public /* synthetic */ b(int i4, Object obj, Object obj2) {
        this.f6548k = i4;
        this.f6549l = obj;
        this.f6550m = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6548k) {
            case 0:
                ((ANRWatchDog) this.f6549l).lambda$new$1((ICurrentDateProvider) this.f6550m);
                break;
            case 1:
                ((AppState) this.f6549l).lambda$ensureLifecycleObserver$0((ILogger) this.f6550m);
                break;
            case 2:
                ((AppState) this.f6549l).lambda$unregisterLifecycleObserver$1((AppState.LifecycleObserver) this.f6550m);
                break;
            case 3:
                ((FeedbackShakeIntegration) this.f6549l).lambda$startShakeDetection$0((Runnable) this.f6550m);
                break;
            default:
                ((FeedbackShakeIntegration) this.f6549l).lambda$startShakeDetection$1((Activity) this.f6550m);
                break;
        }
    }
}
