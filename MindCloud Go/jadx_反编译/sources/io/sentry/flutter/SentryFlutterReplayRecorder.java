package io.sentry.flutter;

import K3.i;
import K3.o;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import io.sentry.IScope;
import io.sentry.Sentry;
import io.sentry.android.replay.Recorder;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.protocol.SentryId;

/* JADX INFO: loaded from: classes.dex */
public final class SentryFlutterReplayRecorder implements Recorder {
    private final ReplayRecorderCallbacks callbacks;
    private final ReplayIntegration integration;

    public SentryFlutterReplayRecorder(ReplayRecorderCallbacks replayRecorderCallbacks, ReplayIntegration replayIntegration) {
        i.e(replayRecorderCallbacks, "callbacks");
        i.e(replayIntegration, "integration");
        this.callbacks = replayRecorderCallbacks;
        this.integration = replayIntegration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfigurationChanged$lambda$0(SentryFlutterReplayRecorder sentryFlutterReplayRecorder, ScreenshotRecorderConfig screenshotRecorderConfig) {
        try {
            sentryFlutterReplayRecorder.callbacks.replayConfigChanged(screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getRecordingHeight(), screenshotRecorderConfig.getFrameRate());
        } catch (Exception e5) {
            Log.w("Sentry", "Failed to propagate configuration change to Flutter", e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pause$lambda$0(SentryFlutterReplayRecorder sentryFlutterReplayRecorder) {
        try {
            sentryFlutterReplayRecorder.callbacks.replayPaused();
        } catch (Exception e5) {
            Log.w("Sentry", "Failed to pause replay recorder", e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reset$lambda$0(SentryFlutterReplayRecorder sentryFlutterReplayRecorder) {
        try {
            sentryFlutterReplayRecorder.callbacks.replayReset();
        } catch (Exception e5) {
            Log.w("Sentry", "Failed to reset replay recorder", e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resume$lambda$0(SentryFlutterReplayRecorder sentryFlutterReplayRecorder) {
        try {
            sentryFlutterReplayRecorder.callbacks.replayResumed();
        } catch (Exception e5) {
            Log.w("Sentry", "Failed to resume replay recorder", e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(SentryFlutterReplayRecorder sentryFlutterReplayRecorder) {
        try {
            String string = sentryFlutterReplayRecorder.integration.getReplayId().toString();
            i.d(string, "toString(...)");
            o oVar = new o();
            Sentry.configureScope(new E0.a(27, oVar));
            sentryFlutterReplayRecorder.callbacks.replayStarted(string, oVar.f897k);
        } catch (Exception e5) {
            Log.w("Sentry", "Failed to start replay recorder", e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0$0(o oVar, IScope iScope) {
        i.e(iScope, "scope");
        oVar.f897k = i.a(iScope.getReplayId(), SentryId.EMPTY_ID);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$0(SentryFlutterReplayRecorder sentryFlutterReplayRecorder) {
        try {
            sentryFlutterReplayRecorder.callbacks.replayStopped();
        } catch (Exception e5) {
            Log.w("Sentry", "Failed to stop replay recorder", e5);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        stop();
    }

    @Override // io.sentry.android.replay.Recorder
    public void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) {
        i.e(screenshotRecorderConfig, "config");
        new Handler(Looper.getMainLooper()).post(new io.sentry.android.ndk.a(14, this, screenshotRecorderConfig));
    }

    @Override // io.sentry.android.replay.Recorder
    public void pause() {
        new Handler(Looper.getMainLooper()).post(new a(this, 1));
    }

    @Override // io.sentry.android.replay.Recorder
    public void reset() {
        new Handler(Looper.getMainLooper()).post(new a(this, 4));
    }

    @Override // io.sentry.android.replay.Recorder
    public void resume() {
        new Handler(Looper.getMainLooper()).post(new a(this, 3));
    }

    @Override // io.sentry.android.replay.Recorder
    public void start() {
        new Handler(Looper.getMainLooper()).post(new a(this, 0));
    }

    @Override // io.sentry.android.replay.Recorder
    public void stop() {
        new Handler(Looper.getMainLooper()).post(new a(this, 2));
    }
}
