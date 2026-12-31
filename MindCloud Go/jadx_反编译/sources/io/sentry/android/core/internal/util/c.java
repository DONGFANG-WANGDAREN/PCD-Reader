package io.sentry.android.core.internal.util;

import android.view.PixelCopy;
import android.view.View;
import io.sentry.android.replay.screenshot.PixelCopyStrategy;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements PixelCopy.OnPixelCopyFinishedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6580c;

    public /* synthetic */ c(int i4, Object obj, Object obj2) {
        this.f6578a = i4;
        this.f6579b = obj;
        this.f6580c = obj2;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i4) {
        switch (this.f6578a) {
            case 0:
                ScreenshotUtils.lambda$captureScreenshot$0((AtomicBoolean) this.f6579b, (CountDownLatch) this.f6580c, i4);
                break;
            default:
                PixelCopyStrategy.capture$lambda$2((PixelCopyStrategy) this.f6579b, (View) this.f6580c, i4);
                break;
        }
    }
}
