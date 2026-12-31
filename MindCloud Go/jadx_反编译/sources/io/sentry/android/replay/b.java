package io.sentry.android.replay;

import K3.r;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.android.replay.capture.CaptureStrategy;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ScopeCallback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6643k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ r f6644l;

    public /* synthetic */ b(r rVar, int i4) {
        this.f6643k = i4;
        this.f6644l = rVar;
    }

    @Override // io.sentry.ScopeCallback
    public final void run(IScope iScope) {
        switch (this.f6643k) {
            case 0:
                ReplayIntegration.onScreenshotRecorded$lambda$4(this.f6644l, iScope);
                break;
            default:
                CaptureStrategy.Companion.createSegment$lambda$1(this.f6644l, iScope);
                break;
        }
    }
}
