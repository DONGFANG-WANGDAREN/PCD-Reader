package io.sentry.android.core;

import android.graphics.Bitmap;
import io.sentry.EventProcessor;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EventProcessor f6599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6600c;

    public /* synthetic */ p(EventProcessor eventProcessor, Object obj, int i4) {
        this.f6598a = i4;
        this.f6599b = eventProcessor;
        this.f6600c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f6598a) {
            case 0:
                return ((DefaultAndroidEventProcessor) this.f6599b).lambda$new$1((SentryAndroidOptions) this.f6600c);
            default:
                return ((ScreenshotEventProcessor) this.f6599b).lambda$process$0((Bitmap) this.f6600c);
        }
    }
}
