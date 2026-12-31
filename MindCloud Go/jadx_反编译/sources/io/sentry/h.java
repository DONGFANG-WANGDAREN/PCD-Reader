package io.sentry;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6672k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6673l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6674m;

    public /* synthetic */ h(int i4, Object obj, Object obj2) {
        this.f6672k = i4;
        this.f6673l = obj;
        this.f6674m = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6672k) {
            case 0:
                ((Scopes) this.f6673l).lambda$close$2((ISentryExecutorService) this.f6674m);
                break;
            case 1:
                SentryWrapper.lambda$wrapRunnable$2((IScopes) this.f6673l, (Runnable) this.f6674m);
                break;
            case 2:
                ShutdownHookIntegration.lambda$register$0((IScopes) this.f6673l, (SentryOptions) this.f6674m);
                break;
            default:
                ((ShutdownHookIntegration) this.f6673l).lambda$register$1((SentryOptions) this.f6674m);
                break;
        }
    }
}
