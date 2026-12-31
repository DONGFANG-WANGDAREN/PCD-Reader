package io.sentry.android.core.performance;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6601k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6602l;

    public /* synthetic */ a(int i4, Object obj) {
        this.f6601k = i4;
        this.f6602l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6601k) {
            case 0:
                ((AppStartMetrics) this.f6602l).lambda$onActivityStarted$0();
                break;
            case 1:
                ((AppStartMetrics) this.f6602l).lambda$onActivityStarted$1();
                break;
            default:
                ((AppStartMetrics.AnonymousClass3) this.f6602l).lambda$run$0();
                break;
        }
    }
}
