package io.sentry.android.core.internal.util;

import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6581k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SentryFrameMetricsCollector f6582l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Window f6583m;

    public /* synthetic */ d(SentryFrameMetricsCollector sentryFrameMetricsCollector, Window window, int i4) {
        this.f6581k = i4;
        this.f6582l = sentryFrameMetricsCollector;
        this.f6583m = window;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6581k) {
            case 0:
                this.f6582l.lambda$trackCurrentWindow$4(this.f6583m);
                break;
            default:
                this.f6582l.lambda$stopTrackingWindow$3(this.f6583m);
                break;
        }
    }
}
