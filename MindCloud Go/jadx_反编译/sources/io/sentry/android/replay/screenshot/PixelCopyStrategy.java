package io.sentry.android.replay.screenshot;

import K3.i;
import L2.b0;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.android.replay.ExecutorProvider;
import io.sentry.android.replay.ScreenshotRecorderCallback;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.WindowsKt;
import io.sentry.android.replay.util.DebugOverlayDrawable;
import io.sentry.android.replay.util.MainLooperHandler;
import io.sentry.android.replay.util.MaskRenderer;
import io.sentry.android.replay.util.ReplayRunnable;
import io.sentry.android.replay.util.ViewsKt;
import io.sentry.android.replay.viewhierarchy.ViewHierarchyNode;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p093w.k;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"UseKtx"})
public final class PixelCopyStrategy implements ScreenshotStrategy {
    public static final int $stable = 8;
    private final ScreenshotRecorderConfig config;
    private final AtomicBoolean contentChanged;
    private final DebugOverlayDrawable debugOverlayDrawable;
    private final ScheduledExecutorService executor;
    private final AtomicBoolean isClosed;
    private final AtomicBoolean lastCaptureSuccessful;
    private final MainLooperHandler mainLooperHandler;
    private final MaskRenderer maskRenderer;
    private final SentryOptions options;
    private final p097w3.a prescaledMatrix$delegate;
    private final Bitmap screenshot;
    private final ScreenshotRecorderCallback screenshotRecorderCallback;

    public PixelCopyStrategy(ExecutorProvider executorProvider, ScreenshotRecorderCallback screenshotRecorderCallback, SentryOptions sentryOptions, ScreenshotRecorderConfig screenshotRecorderConfig, DebugOverlayDrawable debugOverlayDrawable) {
        i.e(executorProvider, "executorProvider");
        i.e(sentryOptions, RRWebOptionsEvent.EVENT_TAG);
        i.e(screenshotRecorderConfig, "config");
        i.e(debugOverlayDrawable, "debugOverlayDrawable");
        this.screenshotRecorderCallback = screenshotRecorderCallback;
        this.options = sentryOptions;
        this.config = screenshotRecorderConfig;
        this.debugOverlayDrawable = debugOverlayDrawable;
        this.executor = executorProvider.getExecutor();
        this.mainLooperHandler = executorProvider.getMainLooperHandler();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getRecordingHeight(), Bitmap.Config.ARGB_8888);
        i.d(bitmapCreateBitmap, "createBitmap(...)");
        this.screenshot = bitmapCreateBitmap;
        p097w3.b[] bVarArr = p097w3.b.f9079k;
        this.prescaledMatrix$delegate = k.g(new PixelCopyStrategy$prescaledMatrix$2(this));
        this.lastCaptureSuccessful = new AtomicBoolean(false);
        this.maskRenderer = new MaskRenderer();
        this.contentChanged = new AtomicBoolean(false);
        this.isClosed = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void capture$lambda$2(PixelCopyStrategy pixelCopyStrategy, View view, int i4) {
        if (pixelCopyStrategy.isClosed.get()) {
            pixelCopyStrategy.options.getLogger().log(SentryLevel.DEBUG, "PixelCopyStrategy is closed, ignoring capture result", new Object[0]);
            return;
        }
        if (i4 != 0) {
            pixelCopyStrategy.options.getLogger().log(SentryLevel.INFO, "Failed to capture replay recording: %d", Integer.valueOf(i4));
            pixelCopyStrategy.lastCaptureSuccessful.set(false);
            return;
        }
        if (pixelCopyStrategy.contentChanged.get()) {
            pixelCopyStrategy.options.getLogger().log(SentryLevel.INFO, "Failed to determine view hierarchy, not capturing", new Object[0]);
            pixelCopyStrategy.lastCaptureSuccessful.set(false);
            return;
        }
        ViewHierarchyNode.Companion companion = ViewHierarchyNode.Companion;
        SentryReplayOptions sessionReplay = pixelCopyStrategy.options.getSessionReplay();
        i.d(sessionReplay, "getSessionReplay(...)");
        ViewHierarchyNode viewHierarchyNodeFromView = companion.fromView(view, null, 0, sessionReplay);
        SentryReplayOptions sessionReplay2 = pixelCopyStrategy.options.getSessionReplay();
        i.d(sessionReplay2, "getSessionReplay(...)");
        ILogger logger = pixelCopyStrategy.options.getLogger();
        i.d(logger, "getLogger(...)");
        ViewsKt.traverse(view, viewHierarchyNodeFromView, sessionReplay2, logger);
        pixelCopyStrategy.executor.submit(new ReplayRunnable("screenshot_recorder.mask", new A2.c(pixelCopyStrategy, viewHierarchyNodeFromView, view, 6)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void capture$lambda$2$lambda$1(PixelCopyStrategy pixelCopyStrategy, ViewHierarchyNode viewHierarchyNode, View view) {
        if (pixelCopyStrategy.isClosed.get() || pixelCopyStrategy.screenshot.isRecycled()) {
            pixelCopyStrategy.options.getLogger().log(SentryLevel.DEBUG, "PixelCopyStrategy is closed, skipping masking", new Object[0]);
            return;
        }
        List<Rect> listRenderMasks = pixelCopyStrategy.maskRenderer.renderMasks(pixelCopyStrategy.screenshot, viewHierarchyNode, pixelCopyStrategy.getPrescaledMatrix());
        if (pixelCopyStrategy.options.getReplayController().isDebugMaskingOverlayEnabled()) {
            pixelCopyStrategy.mainLooperHandler.post(new A2.c(pixelCopyStrategy, view, listRenderMasks, 7));
        }
        ScreenshotRecorderCallback screenshotRecorderCallback = pixelCopyStrategy.screenshotRecorderCallback;
        if (screenshotRecorderCallback != null) {
            screenshotRecorderCallback.onScreenshotRecorded(pixelCopyStrategy.screenshot);
        }
        pixelCopyStrategy.lastCaptureSuccessful.set(true);
        pixelCopyStrategy.contentChanged.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void capture$lambda$2$lambda$1$lambda$0(PixelCopyStrategy pixelCopyStrategy, View view, List list) {
        if (pixelCopyStrategy.debugOverlayDrawable.getCallback() == null) {
            view.getOverlay().add(pixelCopyStrategy.debugOverlayDrawable);
        }
        pixelCopyStrategy.debugOverlayDrawable.updateMasks(list);
        view.postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$4(PixelCopyStrategy pixelCopyStrategy) {
        if (!pixelCopyStrategy.screenshot.isRecycled()) {
            synchronized (pixelCopyStrategy.screenshot) {
                if (!pixelCopyStrategy.screenshot.isRecycled()) {
                    pixelCopyStrategy.screenshot.recycle();
                }
            }
        }
        pixelCopyStrategy.maskRenderer.close();
    }

    private final Matrix getPrescaledMatrix() {
        return (Matrix) this.prescaledMatrix$delegate.getValue();
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    @SuppressLint({"NewApi"})
    public void capture(View view) {
        i.e(view, "root");
        Window phoneWindow = WindowsKt.getPhoneWindow(view);
        if (phoneWindow == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        if (this.isClosed.get()) {
            this.options.getLogger().log(SentryLevel.DEBUG, "PixelCopyStrategy is closed, not capturing screenshot", new Object[0]);
            return;
        }
        try {
            this.contentChanged.set(false);
            PixelCopy.request(phoneWindow, this.screenshot, new io.sentry.android.core.internal.util.c(1, this, view), this.mainLooperHandler.getHandler());
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.WARNING, "Failed to capture replay recording", th);
            this.lastCaptureSuccessful.set(false);
        }
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void close() {
        this.isClosed.set(true);
        this.executor.submit(new ReplayRunnable("PixelCopyStrategy.close", new b0(23, this)));
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void emitLastScreenshot() {
        ScreenshotRecorderCallback screenshotRecorderCallback;
        if (!lastCaptureSuccessful() || this.screenshot.isRecycled() || (screenshotRecorderCallback = this.screenshotRecorderCallback) == null) {
            return;
        }
        screenshotRecorderCallback.onScreenshotRecorded(this.screenshot);
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public boolean lastCaptureSuccessful() {
        return this.lastCaptureSuccessful.get();
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void onContentChanged() {
        this.contentChanged.set(true);
    }
}
