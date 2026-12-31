package io.sentry;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6692k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SentryOptions f6693l;

    public /* synthetic */ k(SentryOptions sentryOptions, int i4) {
        this.f6692k = i4;
        this.f6693l = sentryOptions;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6692k) {
            case 0:
                Sentry.lambda$handleAppStartProfilingConfig$3(this.f6693l);
                break;
            case 1:
                Sentry.lambda$notifyOptionsObservers$4(this.f6693l);
                break;
            default:
                this.f6693l.loadLazyFields();
                break;
        }
    }
}
