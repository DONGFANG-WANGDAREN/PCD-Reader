package io.sentry.android.replay.screenshot;

import A2.j;
import K3.i;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.ISentryLifecycleToken;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.ExecutorProvider;
import io.sentry.android.replay.ScreenshotRecorderCallback;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.util.ReplayRunnable;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.IntegrationUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p093w.k;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"NewApi", "UseKtx"})
public final class CanvasStrategy implements ScreenshotStrategy {
    public static final int $stable = 8;
    private final ScreenshotRecorderConfig config;
    private final ExecutorProvider executor;
    private final AtomicBoolean isClosed;
    private final AtomicBoolean lastCaptureSuccessful;
    private final SentryOptions options;

    @SuppressLint({"NewApi"})
    private final Runnable pictureRenderTask;
    private final p097w3.a prescaledMatrix$delegate;
    private volatile Bitmap screenshot;
    private final AutoClosableReentrantLock screenshotLock;
    private final ScreenshotRecorderCallback screenshotRecorderCallback;
    private final Surface surface;
    private final SurfaceTexture surfaceTexture;
    private final TextIgnoringDelegateCanvas textIgnoringCanvas;
    private AtomicReference<Picture> unprocessedPictureRef;

    public CanvasStrategy(ExecutorProvider executorProvider, ScreenshotRecorderCallback screenshotRecorderCallback, SentryOptions sentryOptions, ScreenshotRecorderConfig screenshotRecorderConfig) {
        i.e(executorProvider, "executor");
        i.e(sentryOptions, RRWebOptionsEvent.EVENT_TAG);
        i.e(screenshotRecorderConfig, "config");
        this.executor = executorProvider;
        this.screenshotRecorderCallback = screenshotRecorderCallback;
        this.options = sentryOptions;
        this.config = screenshotRecorderConfig;
        this.unprocessedPictureRef = new AtomicReference<>(null);
        this.screenshotLock = new AutoClosableReentrantLock();
        p097w3.b[] bVarArr = p097w3.b.f9079k;
        this.prescaledMatrix$delegate = k.g(new CanvasStrategy$prescaledMatrix$2(this));
        this.lastCaptureSuccessful = new AtomicBoolean(false);
        this.textIgnoringCanvas = new TextIgnoringDelegateCanvas();
        this.isClosed = new AtomicBoolean(false);
        SurfaceTexture surfaceTextureE = io.flutter.plugin.editing.i.e();
        surfaceTextureE.setDefaultBufferSize(screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getRecordingHeight());
        this.surfaceTexture = surfaceTextureE;
        this.surface = new Surface(surfaceTextureE);
        IntegrationUtils.addIntegrationToSdkVersion("ReplayCanvasStrategy");
        this.pictureRenderTask = new a(this, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$6(CanvasStrategy canvasStrategy) {
        Bitmap bitmap = canvasStrategy.screenshot;
        if (bitmap != null) {
            synchronized (bitmap) {
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        }
        canvasStrategy.surface.release();
        canvasStrategy.surfaceTexture.release();
    }

    private final Matrix getPrescaledMatrix() {
        return (Matrix) this.prescaledMatrix$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pictureRenderTask$lambda$3(final CanvasStrategy canvasStrategy) {
        if (canvasStrategy.isClosed.get()) {
            canvasStrategy.options.getLogger().log(SentryLevel.DEBUG, "Canvas Strategy already closed, skipping picture render", new Object[0]);
            return;
        }
        Picture andSet = canvasStrategy.unprocessedPictureRef.getAndSet(null);
        if (andSet == null) {
            return;
        }
        try {
            Canvas canvasLockHardwareCanvas = canvasStrategy.surface.lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.drawColor(-16777216, PorterDuff.Mode.CLEAR);
                andSet.draw(canvasLockHardwareCanvas);
                canvasStrategy.surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                if (canvasStrategy.screenshot == null) {
                    ISentryLifecycleToken iSentryLifecycleTokenAcquire = canvasStrategy.screenshotLock.acquire();
                    try {
                        if (canvasStrategy.screenshot == null) {
                            canvasStrategy.screenshot = Bitmap.createBitmap(canvasStrategy.config.getRecordingWidth(), canvasStrategy.config.getRecordingHeight(), Bitmap.Config.ARGB_8888);
                        }
                        p000a.a.v(iSentryLifecycleTokenAcquire, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            p000a.a.v(iSentryLifecycleTokenAcquire, th);
                            throw th2;
                        }
                    }
                }
                if (canvasStrategy.isClosed.get()) {
                    canvasStrategy.options.getLogger().log(SentryLevel.DEBUG, "Canvas Strategy already closed, skipping pixel copy request", new Object[0]);
                    return;
                }
                Surface surface = canvasStrategy.surface;
                Bitmap bitmap = canvasStrategy.screenshot;
                i.b(bitmap);
                PixelCopy.request(surface, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.screenshot.b
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i4) {
                        CanvasStrategy.pictureRenderTask$lambda$3$lambda$2(this.f6653a, i4);
                    }
                }, canvasStrategy.executor.getBackgroundHandler());
            } catch (Throwable th3) {
                canvasStrategy.surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                throw th3;
            }
        } catch (Throwable th4) {
            canvasStrategy.options.getLogger().log(SentryLevel.ERROR, "Canvas Strategy: picture render failed", th4);
            canvasStrategy.lastCaptureSuccessful.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pictureRenderTask$lambda$3$lambda$2(CanvasStrategy canvasStrategy, int i4) {
        ScreenshotRecorderCallback screenshotRecorderCallback;
        if (canvasStrategy.isClosed.get()) {
            canvasStrategy.options.getLogger().log(SentryLevel.DEBUG, "CanvasStrategy is closed, ignoring capture result", new Object[0]);
            return;
        }
        if (i4 != 0) {
            canvasStrategy.options.getLogger().log(SentryLevel.ERROR, j.i(i4, "Canvas Strategy: PixelCopy failed with code "), new Object[0]);
            canvasStrategy.lastCaptureSuccessful.set(false);
            return;
        }
        canvasStrategy.lastCaptureSuccessful.set(true);
        Bitmap bitmap = canvasStrategy.screenshot;
        if (bitmap == null || bitmap.isRecycled() || (screenshotRecorderCallback = canvasStrategy.screenshotRecorderCallback) == null) {
            return;
        }
        screenshotRecorderCallback.onScreenshotRecorded(bitmap);
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    @SuppressLint({"NewApi"})
    public void capture(View view) {
        i.e(view, "root");
        if (this.isClosed.get()) {
            return;
        }
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(this.config.getRecordingWidth(), this.config.getRecordingHeight());
        i.d(canvasBeginRecording, "beginRecording(...)");
        this.textIgnoringCanvas.setDelegate(canvasBeginRecording);
        this.textIgnoringCanvas.setMatrix(getPrescaledMatrix());
        view.draw(this.textIgnoringCanvas);
        picture.endRecording();
        if (this.isClosed.get()) {
            return;
        }
        this.unprocessedPictureRef.set(picture);
        postSafely(this.executor.getBackgroundHandler(), new ReplayRunnable("screenshot_recorder.canvas", this.pictureRenderTask));
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void close() {
        this.isClosed.set(true);
        postSafely(this.executor.getBackgroundHandler(), new ReplayRunnable("CanvasStrategy.close", new a(this, 1)));
        this.unprocessedPictureRef.getAndSet(null);
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void emitLastScreenshot() {
        Bitmap bitmap;
        ScreenshotRecorderCallback screenshotRecorderCallback;
        if (!lastCaptureSuccessful() || (bitmap = this.screenshot) == null || bitmap.isRecycled() || (screenshotRecorderCallback = this.screenshotRecorderCallback) == null) {
            return;
        }
        screenshotRecorderCallback.onScreenshotRecorded(bitmap);
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public boolean lastCaptureSuccessful() {
        return this.lastCaptureSuccessful.get();
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void onContentChanged() {
    }

    public final void postSafely(Handler handler, ReplayRunnable replayRunnable) {
        i.e(handler, "<this>");
        i.e(replayRunnable, "runnable");
        try {
            handler.post(replayRunnable);
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, "Canvas Strategy: failed to post runnable " + replayRunnable.getTaskName(), th);
        }
    }
}
