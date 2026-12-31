package io.sentry.android.replay;

import K3.f;
import K3.i;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Point;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.ILogger;
import io.sentry.ISentryLifecycleToken;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.util.MainLooperHandler;
import io.sentry.android.replay.util.ViewsKt;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.util.AutoClosableReentrantLock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p100x3.g;
import p100x3.m;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"UseRequiresApi"})
@TargetApi(26)
public final class WindowRecorder implements Recorder, OnRootViewsChangedListener, ExecutorProvider {
    public static final int $stable = 8;
    private volatile Handler backgroundProcessingHandler;
    private final AutoClosableReentrantLock backgroundProcessingHandlerLock;
    private volatile HandlerThread backgroundProcessingHandlerThread;
    private volatile Capturer capturer;
    private final AutoClosableReentrantLock capturerLock;
    private final AtomicBoolean isRecording;
    private Point lastKnownWindowSize;
    private final MainLooperHandler mainLooperHandler;
    private final SentryOptions options;
    private final ScheduledExecutorService replayExecutor;
    private final ArrayList<WeakReference<View>> rootViews;
    private final AutoClosableReentrantLock rootViewsLock;
    private final ScreenshotRecorderCallback screenshotRecorderCallback;
    private final WindowCallback windowCallback;

    public static final class Capturer implements Runnable {
        private ScreenshotRecorderConfig config;
        private final AtomicBoolean isRecording;
        private final MainLooperHandler mainLooperHandler;
        private final SentryOptions options;
        private ScreenshotRecorder recorder;

        public Capturer(SentryOptions sentryOptions, MainLooperHandler mainLooperHandler) {
            i.e(sentryOptions, RRWebOptionsEvent.EVENT_TAG);
            i.e(mainLooperHandler, "mainLooperHandler");
            this.options = sentryOptions;
            this.mainLooperHandler = mainLooperHandler;
            this.isRecording = new AtomicBoolean(true);
        }

        public final ScreenshotRecorderConfig getConfig() {
            return this.config;
        }

        public final ScreenshotRecorder getRecorder() {
            return this.recorder;
        }

        public final void pause() {
            ScreenshotRecorder screenshotRecorder = this.recorder;
            if (screenshotRecorder != null) {
                screenshotRecorder.pause();
            }
            this.isRecording.getAndSet(false);
        }

        public final void resume() {
            if (this.options.getSessionReplay().isDebug()) {
                this.options.getLogger().log(SentryLevel.DEBUG, "Resuming the capture runnable.", new Object[0]);
            }
            ScreenshotRecorder screenshotRecorder = this.recorder;
            if (screenshotRecorder != null) {
                screenshotRecorder.resume();
            }
            this.isRecording.getAndSet(true);
            this.mainLooperHandler.removeCallbacks(this);
            if (this.mainLooperHandler.post(this)) {
                return;
            }
            this.options.getLogger().log(SentryLevel.WARNING, "Failed to post the capture runnable, main looper is not ready.", new Object[0]);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.isRecording.get()) {
                if (this.options.getSessionReplay().isDebug()) {
                    this.options.getLogger().log(SentryLevel.DEBUG, "Not capturing frames, recording is not running.", new Object[0]);
                    return;
                }
                return;
            }
            try {
                if (this.options.getSessionReplay().isDebug()) {
                    this.options.getLogger().log(SentryLevel.DEBUG, "Capturing a frame.", new Object[0]);
                }
                ScreenshotRecorder screenshotRecorder = this.recorder;
                if (screenshotRecorder != null) {
                    screenshotRecorder.capture();
                }
            } catch (Throwable th) {
                this.options.getLogger().log(SentryLevel.ERROR, "Failed to capture a frame", th);
            }
            if (this.options.getSessionReplay().isDebug()) {
                ILogger logger = this.options.getLogger();
                SentryLevel sentryLevel = SentryLevel.DEBUG;
                StringBuilder sb = new StringBuilder("Posting the capture runnable again, frame rate is ");
                ScreenshotRecorderConfig screenshotRecorderConfig = this.config;
                logger.log(sentryLevel, p066q.a.e(sb, screenshotRecorderConfig != null ? screenshotRecorderConfig.getFrameRate() : 1, " fps."), new Object[0]);
            }
            MainLooperHandler mainLooperHandler = this.mainLooperHandler;
            ScreenshotRecorderConfig screenshotRecorderConfig2 = this.config;
            if (mainLooperHandler.postDelayed(this, 1000 / ((long) (screenshotRecorderConfig2 != null ? screenshotRecorderConfig2.getFrameRate() : 1)))) {
                return;
            }
            this.options.getLogger().log(SentryLevel.WARNING, "Failed to post the capture runnable, main looper is shutting down.", new Object[0]);
        }

        public final void setConfig(ScreenshotRecorderConfig screenshotRecorderConfig) {
            this.config = screenshotRecorderConfig;
        }

        public final void setRecorder(ScreenshotRecorder screenshotRecorder) {
            this.recorder = screenshotRecorder;
        }

        public final void stop() {
            ScreenshotRecorder screenshotRecorder = this.recorder;
            if (screenshotRecorder != null) {
                screenshotRecorder.close();
            }
            this.recorder = null;
            this.isRecording.getAndSet(false);
        }
    }

    public WindowRecorder(SentryOptions sentryOptions, ScreenshotRecorderCallback screenshotRecorderCallback, WindowCallback windowCallback, MainLooperHandler mainLooperHandler, ScheduledExecutorService scheduledExecutorService) {
        i.e(sentryOptions, RRWebOptionsEvent.EVENT_TAG);
        i.e(windowCallback, "windowCallback");
        i.e(mainLooperHandler, "mainLooperHandler");
        i.e(scheduledExecutorService, "replayExecutor");
        this.options = sentryOptions;
        this.screenshotRecorderCallback = screenshotRecorderCallback;
        this.windowCallback = windowCallback;
        this.mainLooperHandler = mainLooperHandler;
        this.replayExecutor = scheduledExecutorService;
        this.isRecording = new AtomicBoolean(false);
        this.rootViews = new ArrayList<>();
        this.lastKnownWindowSize = new Point();
        this.rootViewsLock = new AutoClosableReentrantLock();
        this.capturerLock = new AutoClosableReentrantLock();
        this.backgroundProcessingHandlerLock = new AutoClosableReentrantLock();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Exception {
        reset();
        this.mainLooperHandler.removeCallbacks(this.capturer);
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.backgroundProcessingHandlerLock.acquire();
        try {
            Handler handler = this.backgroundProcessingHandler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            HandlerThread handlerThread = this.backgroundProcessingHandlerThread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            p000a.a.v(iSentryLifecycleTokenAcquire, null);
            stop();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p000a.a.v(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }

    public final void determineWindowSize(final View view) {
        i.e(view, "root");
        if (!ViewsKt.hasSize(view)) {
            ViewsKt.addOnPreDrawListenerSafe(view, new ViewTreeObserver.OnPreDrawListener() { // from class: io.sentry.android.replay.WindowRecorder.determineWindowSize.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    WeakReference weakReference = (WeakReference) g.y(WindowRecorder.this.rootViews);
                    if (!i.a(view, weakReference != null ? (View) weakReference.get() : null)) {
                        ViewsKt.removeOnPreDrawListenerSafe(view, this);
                        return true;
                    }
                    if (ViewsKt.hasSize(view)) {
                        ViewsKt.removeOnPreDrawListenerSafe(view, this);
                        if (view.getWidth() != WindowRecorder.this.lastKnownWindowSize.x && view.getHeight() != WindowRecorder.this.lastKnownWindowSize.y) {
                            WindowRecorder.this.lastKnownWindowSize.set(view.getWidth(), view.getHeight());
                            WindowRecorder.this.windowCallback.onWindowSizeChanged(view.getWidth(), view.getHeight());
                        }
                    }
                    return true;
                }
            });
            return;
        }
        if (view.getWidth() != this.lastKnownWindowSize.x) {
            int height = view.getHeight();
            Point point = this.lastKnownWindowSize;
            if (height != point.y) {
                point.set(view.getWidth(), view.getHeight());
                this.windowCallback.onWindowSizeChanged(view.getWidth(), view.getHeight());
            }
        }
    }

    @Override // io.sentry.android.replay.ExecutorProvider
    public Handler getBackgroundHandler() throws Exception {
        if (this.backgroundProcessingHandler == null) {
            ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.backgroundProcessingHandlerLock.acquire();
            try {
                if (this.backgroundProcessingHandler == null) {
                    this.backgroundProcessingHandlerThread = new HandlerThread("SentryReplayBackgroundProcessing");
                    HandlerThread handlerThread = this.backgroundProcessingHandlerThread;
                    if (handlerThread != null) {
                        handlerThread.start();
                    }
                    HandlerThread handlerThread2 = this.backgroundProcessingHandlerThread;
                    i.b(handlerThread2);
                    this.backgroundProcessingHandler = new Handler(handlerThread2.getLooper());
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
        Handler handler = this.backgroundProcessingHandler;
        i.b(handler);
        return handler;
    }

    @Override // io.sentry.android.replay.ExecutorProvider
    public ScheduledExecutorService getExecutor() {
        return this.replayExecutor;
    }

    @Override // io.sentry.android.replay.ExecutorProvider
    public MainLooperHandler getMainLooperHandler() {
        return this.mainLooperHandler;
    }

    @Override // io.sentry.android.replay.Recorder
    public void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) throws Exception {
        Capturer capturer;
        ScreenshotRecorder recorder;
        i.e(screenshotRecorderConfig, "config");
        if (this.isRecording.get()) {
            if (this.capturer == null) {
                ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.capturerLock.acquire();
                try {
                    if (this.capturer == null) {
                        this.capturer = new Capturer(this.options, this.mainLooperHandler);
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
            Capturer capturer2 = this.capturer;
            if (capturer2 != null) {
                capturer2.setConfig(screenshotRecorderConfig);
            }
            Capturer capturer3 = this.capturer;
            if (capturer3 != null) {
                capturer3.setRecorder(new ScreenshotRecorder(screenshotRecorderConfig, this.options, this, this.screenshotRecorderCallback));
            }
            WeakReference weakReference = (WeakReference) g.y(this.rootViews);
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (view != null && (capturer = this.capturer) != null && (recorder = capturer.getRecorder()) != null) {
                recorder.bind(view);
            }
            this.mainLooperHandler.removeCallbacks(this.capturer);
            if (this.mainLooperHandler.postDelayed(this.capturer, 100L)) {
                return;
            }
            this.options.getLogger().log(SentryLevel.WARNING, "Failed to post the capture runnable, main looper is shutting down.", new Object[0]);
        }
    }

    @Override // io.sentry.android.replay.OnRootViewsChangedListener
    public void onRootViewsChanged(View view, boolean z4) throws Exception {
        ScreenshotRecorder recorder;
        ScreenshotRecorder recorder2;
        ScreenshotRecorder recorder3;
        i.e(view, "root");
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.rootViewsLock.acquire();
        try {
            if (!z4) {
                Capturer capturer = this.capturer;
                if (capturer != null && (recorder2 = capturer.getRecorder()) != null) {
                    recorder2.unbind(view);
                }
                m.q(this.rootViews, new WindowRecorder$onRootViewsChanged$1$1(view));
                WeakReference weakReference = (WeakReference) g.y(this.rootViews);
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && !view.equals(view2)) {
                    Capturer capturer2 = this.capturer;
                    if (capturer2 != null && (recorder = capturer2.getRecorder()) != null) {
                        recorder.bind(view2);
                    }
                    determineWindowSize(view2);
                }
            } else {
                if (WindowsKt.getPhoneWindow(view) == null) {
                    this.options.getLogger().log(SentryLevel.WARNING, "Root view does not have a phone window, skipping.", new Object[0]);
                    p000a.a.v(iSentryLifecycleTokenAcquire, null);
                    return;
                }
                this.rootViews.add(new WeakReference<>(view));
                Capturer capturer3 = this.capturer;
                if (capturer3 != null && (recorder3 = capturer3.getRecorder()) != null) {
                    recorder3.bind(view);
                }
                determineWindowSize(view);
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

    @Override // io.sentry.android.replay.Recorder
    public void pause() {
        Capturer capturer = this.capturer;
        if (capturer != null) {
            capturer.pause();
        }
    }

    @Override // io.sentry.android.replay.Recorder
    public void reset() throws Exception {
        ScreenshotRecorder recorder;
        this.lastKnownWindowSize.set(0, 0);
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.rootViewsLock.acquire();
        try {
            Iterator<T> it = this.rootViews.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                Capturer capturer = this.capturer;
                if (capturer != null && (recorder = capturer.getRecorder()) != null) {
                    recorder.unbind((View) weakReference.get());
                }
            }
            this.rootViews.clear();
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

    @Override // io.sentry.android.replay.Recorder
    public void resume() {
        Capturer capturer = this.capturer;
        if (capturer != null) {
            capturer.resume();
        }
    }

    @Override // io.sentry.android.replay.Recorder
    public void start() {
        this.isRecording.getAndSet(true);
    }

    @Override // io.sentry.android.replay.Recorder
    public void stop() throws Exception {
        Capturer capturer = this.capturer;
        if (capturer != null) {
            capturer.stop();
        }
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.capturerLock.acquire();
        try {
            this.capturer = null;
            p000a.a.v(iSentryLifecycleTokenAcquire, null);
            this.isRecording.set(false);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p000a.a.v(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }

    public /* synthetic */ WindowRecorder(SentryOptions sentryOptions, ScreenshotRecorderCallback screenshotRecorderCallback, WindowCallback windowCallback, MainLooperHandler mainLooperHandler, ScheduledExecutorService scheduledExecutorService, int i4, f fVar) {
        this(sentryOptions, (i4 & 2) != 0 ? null : screenshotRecorderCallback, windowCallback, mainLooperHandler, scheduledExecutorService);
    }
}
