package io.sentry;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6695l;

    public /* synthetic */ l(int i4, Object obj) {
        this.f6694k = i4;
        this.f6695l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6694k) {
            case 0:
                Sentry.lambda$initConfigurations$5((File) this.f6695l);
                break;
            case 1:
                ((SentryExecutorService) this.f6695l).lambda$prewarm$1();
                break;
            default:
                ((ShutdownHookIntegration) this.f6695l).lambda$close$2();
                break;
        }
    }
}
