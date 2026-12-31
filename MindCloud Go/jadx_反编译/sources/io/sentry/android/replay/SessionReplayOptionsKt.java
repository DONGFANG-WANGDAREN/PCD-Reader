package io.sentry.android.replay;

import K3.i;
import io.sentry.SentryReplayOptions;

/* JADX INFO: loaded from: classes.dex */
public final class SessionReplayOptionsKt {
    public static final boolean getMaskAllImages(SentryReplayOptions sentryReplayOptions) {
        i.e(sentryReplayOptions, "<this>");
        throw new IllegalStateException("Getter not supported");
    }

    public static final boolean getMaskAllText(SentryReplayOptions sentryReplayOptions) {
        i.e(sentryReplayOptions, "<this>");
        throw new IllegalStateException("Getter not supported");
    }

    public static final void setMaskAllImages(SentryReplayOptions sentryReplayOptions, boolean z4) {
        i.e(sentryReplayOptions, "<this>");
        sentryReplayOptions.setMaskAllImages(z4);
    }

    public static final void setMaskAllText(SentryReplayOptions sentryReplayOptions, boolean z4) {
        i.e(sentryReplayOptions, "<this>");
        sentryReplayOptions.setMaskAllText(z4);
    }
}
