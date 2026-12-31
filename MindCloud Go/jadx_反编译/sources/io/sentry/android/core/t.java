package io.sentry.android.core;

import io.sentry.IScopes;
import io.sentry.SentryOptions;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6612k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6613l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6614m;
    public final /* synthetic */ Object n;

    public /* synthetic */ t(Object obj, IScopes iScopes, SentryAndroidOptions sentryAndroidOptions, int i4) {
        this.f6612k = i4;
        this.f6613l = obj;
        this.n = iScopes;
        this.f6614m = sentryAndroidOptions;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6612k) {
            case 0:
                ((SendCachedEnvelopeIntegration) this.f6613l).lambda$sendCachedEnvelopes$0((SentryAndroidOptions) this.f6614m, (IScopes) this.n);
                break;
            case 1:
                ((ActivityFramesTracker) this.f6613l).lambda$runSafelyOnUiThread$5((Runnable) this.f6614m, (String) this.n);
                break;
            case 2:
                ((AndroidContinuousProfiler) this.f6613l).lambda$sendChunks$1((SentryOptions) this.f6614m, (IScopes) this.n);
                break;
            case 3:
                ((AnrIntegration) this.f6613l).lambda$register$0((IScopes) this.n, (SentryAndroidOptions) this.f6614m);
                break;
            default:
                ((SystemEventsBreadcrumbsIntegration) this.f6613l).lambda$registerReceiver$0((IScopes) this.n, (SentryAndroidOptions) this.f6614m);
                break;
        }
    }

    public /* synthetic */ t(Object obj, Object obj2, Object obj3, int i4) {
        this.f6612k = i4;
        this.f6613l = obj;
        this.f6614m = obj2;
        this.n = obj3;
    }
}
