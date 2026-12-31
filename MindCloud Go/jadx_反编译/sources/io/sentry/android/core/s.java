package io.sentry.android.core;

import io.sentry.IScope;
import io.sentry.ScopeCallback;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements ScopeCallback, SentryShakeDetector.Listener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6610k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6611l;

    public /* synthetic */ s(int i4, Object obj) {
        this.f6610k = i4;
        this.f6611l = obj;
    }

    @Override // io.sentry.android.core.SentryShakeDetector.Listener
    public void onShake() {
        ((FeedbackShakeIntegration) this.f6611l).lambda$startShakeDetection$2();
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        switch (this.f6610k) {
            case 0:
                ((LifecycleWatcher) this.f6611l).lambda$startSession$1(iScope);
                break;
            case 1:
                iScope.setScreen((String) this.f6611l);
                break;
            case 2:
            default:
                SentryAndroid.lambda$init$2((AtomicBoolean) this.f6611l, iScope);
                break;
            case 3:
                InternalSentrySdk.lambda$getCurrentScope$0((AtomicReference) this.f6611l, iScope);
                break;
        }
    }
}
