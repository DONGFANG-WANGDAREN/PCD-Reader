package io.sentry.android.core;

import io.sentry.SentryOptions;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6559l;

    public /* synthetic */ d(int i4, Object obj) {
        this.f6558k = i4;
        this.f6559l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6558k) {
            case 0:
                ((ActivityFramesTracker) this.f6559l).lambda$stop$4();
                break;
            case 1:
                ((AndroidContinuousProfiler) this.f6559l).lambda$start$0();
                break;
            case 2:
                ((AndroidProfiler) this.f6559l).lambda$start$0();
                break;
            case 3:
                InternalSentrySdk.deleteCurrentSessionFile((SentryOptions) this.f6559l);
                break;
            default:
                ((SystemEventsBreadcrumbsIntegration) this.f6559l).lambda$scheduleUnregisterReceiver$1();
                break;
        }
    }
}
