package io.sentry.android.replay.capture;

import K3.f;
import K3.i;
import K3.j;
import K3.o;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.DateUtils;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.util.ReplayRunnable;
import io.sentry.android.replay.util.SamplingKt;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.util.FileUtils;
import io.sentry.util.Random;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p097w3.h;
import p100x3.m;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"UseRequiresApi"})
@TargetApi(26)
public final class BufferCaptureStrategy extends BaseCaptureStrategy {
    private static final long ENVELOPE_PROCESSING_DELAY = 100;
    private static final String TAG = "BufferCaptureStrategy";
    private final List<CaptureStrategy.ReplaySegment.Created> bufferedSegments;
    private final ICurrentDateProvider dateProvider;
    private final SentryOptions options;
    private final Random random;
    private final IScopes scopes;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.BufferCaptureStrategy$captureReplay$2, reason: invalid class name */
    public static final class AnonymousClass2 extends j implements Function1 {
        final /* synthetic */ Function1 $onSegmentSent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1) {
            super(1);
            this.$onSegmentSent = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws InterruptedException {
            invoke((CaptureStrategy.ReplaySegment) obj);
            return h.f9088a;
        }

        public final void invoke(CaptureStrategy.ReplaySegment replaySegment) throws InterruptedException {
            i.e(replaySegment, "segment");
            BufferCaptureStrategy bufferCaptureStrategy = BufferCaptureStrategy.this;
            bufferCaptureStrategy.capture(bufferCaptureStrategy.bufferedSegments);
            if (replaySegment instanceof CaptureStrategy.ReplaySegment.Created) {
                CaptureStrategy.ReplaySegment.Created created = (CaptureStrategy.ReplaySegment.Created) replaySegment;
                CaptureStrategy.ReplaySegment.Created.capture$default(created, BufferCaptureStrategy.this.scopes, null, 2, null);
                Function1 function1 = this.$onSegmentSent;
                Date timestamp = created.getReplay().getTimestamp();
                i.d(timestamp, "getTimestamp(...)");
                function1.invoke(timestamp);
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.BufferCaptureStrategy$onConfigurationChanged$1, reason: invalid class name */
    public static final class AnonymousClass1 extends j implements Function1 {
        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CaptureStrategy.ReplaySegment) obj);
            return h.f9088a;
        }

        public final void invoke(CaptureStrategy.ReplaySegment replaySegment) {
            i.e(replaySegment, "segment");
            if (replaySegment instanceof CaptureStrategy.ReplaySegment.Created) {
                BufferCaptureStrategy.this.bufferedSegments.add(replaySegment);
                BufferCaptureStrategy bufferCaptureStrategy = BufferCaptureStrategy.this;
                bufferCaptureStrategy.setCurrentSegment(bufferCaptureStrategy.getCurrentSegment() + 1);
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.BufferCaptureStrategy$pause$1, reason: invalid class name and case insensitive filesystem */
    public static final class C02251 extends j implements Function1 {
        public C02251() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CaptureStrategy.ReplaySegment) obj);
            return h.f9088a;
        }

        public final void invoke(CaptureStrategy.ReplaySegment replaySegment) {
            i.e(replaySegment, "segment");
            if (replaySegment instanceof CaptureStrategy.ReplaySegment.Created) {
                BufferCaptureStrategy.this.bufferedSegments.add(replaySegment);
                BufferCaptureStrategy bufferCaptureStrategy = BufferCaptureStrategy.this;
                bufferCaptureStrategy.setCurrentSegment(bufferCaptureStrategy.getCurrentSegment() + 1);
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.BufferCaptureStrategy$rotate$1, reason: invalid class name and case insensitive filesystem */
    public static final class C02261 extends j implements Function1 {
        final /* synthetic */ long $bufferLimit;
        final /* synthetic */ o $removed;
        final /* synthetic */ BufferCaptureStrategy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02261(long j4, BufferCaptureStrategy bufferCaptureStrategy, o oVar) {
            super(1);
            this.$bufferLimit = j4;
            this.this$0 = bufferCaptureStrategy;
            this.$removed = oVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(CaptureStrategy.ReplaySegment.Created created) {
            i.e(created, "it");
            if (created.getReplay().getTimestamp().getTime() >= this.$bufferLimit) {
                return Boolean.FALSE;
            }
            BufferCaptureStrategy bufferCaptureStrategy = this.this$0;
            bufferCaptureStrategy.setCurrentSegment(bufferCaptureStrategy.getCurrentSegment() - 1);
            this.this$0.deleteFile(created.getReplay().getVideoFile());
            this.$removed.f897k = true;
            return Boolean.TRUE;
        }
    }

    public /* synthetic */ BufferCaptureStrategy(SentryOptions sentryOptions, IScopes iScopes, ICurrentDateProvider iCurrentDateProvider, Random random, ScheduledExecutorService scheduledExecutorService, Function1 function1, int i4, f fVar) {
        this(sentryOptions, iScopes, iCurrentDateProvider, random, scheduledExecutorService, (i4 & 32) != 0 ? null : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void capture(List<CaptureStrategy.ReplaySegment.Created> list) throws InterruptedException {
        i.e(list, "<this>");
        CaptureStrategy.ReplaySegment.Created createdRemove = list.isEmpty() ? null : list.remove(0);
        while (createdRemove != null) {
            CaptureStrategy.ReplaySegment.Created.capture$default(createdRemove, this.scopes, null, 2, null);
            createdRemove = list.isEmpty() ? null : list.remove(0);
            Thread.sleep(ENVELOPE_PROCESSING_DELAY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void captureReplay$lambda$1(BufferCaptureStrategy bufferCaptureStrategy, IScope iScope) {
        i.e(iScope, "it");
        iScope.setReplayId(bufferCaptureStrategy.getCurrentReplayId());
    }

    private final void createCurrentSegment(String str, Function1 function1) {
        Date dateTime;
        Long lFirstFrameTimestamp$sentry_android_replay_release;
        ScreenshotRecorderConfig recorderConfig$sentry_android_replay_release = getRecorderConfig$sentry_android_replay_release();
        if (recorderConfig$sentry_android_replay_release == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, A2.j.k("Recorder config is not set, not creating segment for task: ", str), new Object[0]);
            return;
        }
        long errorReplayDuration = this.options.getSessionReplay().getErrorReplayDuration();
        long currentTimeMillis = this.dateProvider.getCurrentTimeMillis();
        ReplayCache cache = getCache();
        if (cache == null || (lFirstFrameTimestamp$sentry_android_replay_release = cache.firstFrameTimestamp$sentry_android_replay_release()) == null || (dateTime = DateUtils.getDateTime(lFirstFrameTimestamp$sentry_android_replay_release.longValue())) == null) {
            dateTime = DateUtils.getDateTime(currentTimeMillis - errorReplayDuration);
        }
        i.b(dateTime);
        getReplayExecutor().submit(new ReplayRunnable(A2.j.k("BufferCaptureStrategy.", str), new a(this, currentTimeMillis - dateTime.getTime(), dateTime, getCurrentReplayId(), recorderConfig$sentry_android_replay_release, function1, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createCurrentSegment$lambda$5(BufferCaptureStrategy bufferCaptureStrategy, long j4, Date date, SentryId sentryId, ScreenshotRecorderConfig screenshotRecorderConfig, Function1 function1) {
        function1.invoke(BaseCaptureStrategy.createSegmentInternal$default(bufferCaptureStrategy, j4, date, sentryId, bufferCaptureStrategy.getCurrentSegment(), screenshotRecorderConfig.getRecordingHeight(), screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getFrameRate(), screenshotRecorderConfig.getBitRate(), null, null, null, null, null, 7936, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteFile(File file) {
        if (file == null) {
            return;
        }
        try {
            if (file.delete()) {
                return;
            }
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to delete replay segment: %s", file.getAbsolutePath());
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Failed to delete replay segment: %s", file.getAbsolutePath());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onScreenshotRecorded$lambda$2(BufferCaptureStrategy bufferCaptureStrategy, Function2 function2, long j4) {
        ReplayCache cache = bufferCaptureStrategy.getCache();
        if (cache != null) {
            function2.invoke(cache, Long.valueOf(j4));
        }
        long currentTimeMillis = bufferCaptureStrategy.dateProvider.getCurrentTimeMillis() - bufferCaptureStrategy.options.getSessionReplay().getErrorReplayDuration();
        ReplayCache cache2 = bufferCaptureStrategy.getCache();
        bufferCaptureStrategy.setScreenAtStart(cache2 != null ? cache2.rotate$sentry_android_replay_release(currentTimeMillis) : null);
        bufferCaptureStrategy.rotate(bufferCaptureStrategy.bufferedSegments, currentTimeMillis);
    }

    private final void rotate(List<CaptureStrategy.ReplaySegment.Created> list, long j4) {
        o oVar = new o();
        m.q(list, new C02261(j4, this, oVar));
        if (oVar.f897k) {
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                ((CaptureStrategy.ReplaySegment.Created) obj).setSegmentId(i4);
                i4 = i5;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$0(File file, BufferCaptureStrategy bufferCaptureStrategy) {
        FileUtils.deleteRecursively(file);
        bufferCaptureStrategy.setCurrentSegment(-1);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void captureReplay(boolean z4, Function1 function1) {
        i.e(function1, "onSegmentSent");
        if (!SamplingKt.sample(this.random, this.options.getSessionReplay().getOnErrorSampleRate())) {
            this.options.getLogger().log(SentryLevel.INFO, "Replay wasn't sampled by onErrorSampleRate, not capturing for event", new Object[0]);
            return;
        }
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            iScopes.configureScope(new E0.a(25, this));
        }
        if (!z4) {
            createCurrentSegment("capture_replay", new AnonymousClass2(function1));
        } else {
            isTerminating().set(true);
            this.options.getLogger().log(SentryLevel.DEBUG, "Not capturing replay for crashed event, will be captured on next launch", new Object[0]);
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public CaptureStrategy convert() {
        if (isTerminating().get()) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Not converting to session mode, because the process is about to terminate", new Object[0]);
            return this;
        }
        SessionCaptureStrategy sessionCaptureStrategy = new SessionCaptureStrategy(this.options, this.scopes, this.dateProvider, getReplayExecutor(), null, 16, null);
        sessionCaptureStrategy.setRecorderConfig$sentry_android_replay_release(getRecorderConfig$sentry_android_replay_release());
        sessionCaptureStrategy.start(getCurrentSegment(), getCurrentReplayId(), SentryReplayEvent.ReplayType.BUFFER);
        return sessionCaptureStrategy;
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) {
        i.e(screenshotRecorderConfig, "recorderConfig");
        createCurrentSegment("configuration_changed", new AnonymousClass1());
        super.onConfigurationChanged(screenshotRecorderConfig);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void onScreenshotRecorded(Bitmap bitmap, Function2 function2) {
        i.e(function2, "store");
        getReplayExecutor().submit(new ReplayRunnable("BufferCaptureStrategy.add_frame", new io.sentry.android.core.m(this, function2, this.dateProvider.getCurrentTimeMillis(), 1)));
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void onTouchEvent(MotionEvent motionEvent) {
        i.e(motionEvent, "event");
        super.onTouchEvent(motionEvent);
        CaptureStrategy.Companion.rotateEvents$sentry_android_replay_release$default(CaptureStrategy.Companion, getCurrentEvents(), this.dateProvider.getCurrentTimeMillis() - this.options.getSessionReplay().getErrorReplayDuration(), null, 4, null);
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void pause() {
        createCurrentSegment("pause", new C02251());
        super.pause();
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void stop() throws Exception {
        ReplayCache cache = getCache();
        getReplayExecutor().submit(new ReplayRunnable("BufferCaptureStrategy.stop", new io.sentry.android.ndk.a(3, cache != null ? cache.getReplayCacheDir$sentry_android_replay_release() : null, this)));
        super.stop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferCaptureStrategy(SentryOptions sentryOptions, IScopes iScopes, ICurrentDateProvider iCurrentDateProvider, Random random, ScheduledExecutorService scheduledExecutorService, Function1 function1) {
        super(sentryOptions, iScopes, iCurrentDateProvider, scheduledExecutorService, function1);
        i.e(sentryOptions, RRWebOptionsEvent.EVENT_TAG);
        i.e(iCurrentDateProvider, "dateProvider");
        i.e(random, "random");
        i.e(scheduledExecutorService, "executor");
        this.options = sentryOptions;
        this.scopes = iScopes;
        this.dateProvider = iCurrentDateProvider;
        this.random = random;
        this.bufferedSegments = new ArrayList();
    }
}
