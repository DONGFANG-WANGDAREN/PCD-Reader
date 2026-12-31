package io.sentry.android.core;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6551k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ActivityFramesTracker f6552l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Activity f6553m;

    public /* synthetic */ c(ActivityFramesTracker activityFramesTracker, Activity activity, int i4) {
        this.f6551k = i4;
        this.f6552l = activityFramesTracker;
        this.f6553m = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6551k) {
            case 0:
                this.f6552l.lambda$addActivity$2(this.f6553m);
                break;
            default:
                this.f6552l.lambda$setMetrics$3(this.f6553m);
                break;
        }
    }
}
