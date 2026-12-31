package io.sentry.android.replay.capture;

import J3.o;
import K3.f;
import K3.i;
import K3.j;
import K3.k;
import K3.s;
import N3.b;
import R3.d;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.Breadcrumb;
import io.sentry.DateUtils;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.gestures.ReplayGestureConverter;
import io.sentry.android.replay.util.ReplayRunnable;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebIncrementalSnapshotEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.transport.ICurrentDateProvider;
import java.io.File;
import java.util.Date;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import p097w3.h;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"UseRequiresApi"})
@TargetApi(26)
public abstract class BaseCaptureStrategy implements CaptureStrategy {
    static final /* synthetic */ d[] $$delegatedProperties;
    public static final int $stable;
    public static final Companion Companion;
    private static final String TAG = "CaptureStrategy";
    private ReplayCache cache;
    private final Deque<RRWebEvent> currentEvents;
    private final b currentReplayId$delegate;
    private final b currentSegment$delegate;
    private final ICurrentDateProvider dateProvider;
    private final ReplayGestureConverter gestureConverter;
    private final AtomicBoolean isTerminating;
    private final SentryOptions options;
    private final p097w3.a persistingExecutor$delegate;
    private final b recorderConfig$delegate;
    private final Function1 replayCacheProvider;
    private final ScheduledExecutorService replayExecutor;
    private final AtomicLong replayStartTimestamp;
    private final b replayType$delegate;
    private final IScopes scopes;
    private final b screenAtStart$delegate;
    private final b segmentTimestamp$delegate;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public static final class ReplayPersistingExecutorServiceThreadFactory implements ThreadFactory {
        private int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            i.e(runnable, "r");
            StringBuilder sb = new StringBuilder("SentryReplayPersister-");
            int i4 = this.cnt;
            this.cnt = i4 + 1;
            sb.append(i4);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.BaseCaptureStrategy$persistableAtomic$1, reason: invalid class name */
    public static final class AnonymousClass1 extends j implements o {
        final /* synthetic */ String $propertyName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str) {
            super(3);
            this.$propertyName = str;
        }

        @Override // J3.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws Exception {
            invoke((String) obj, obj2, obj3);
            return h.f9088a;
        }

        public final void invoke(String str, Object obj, Object obj2) throws Exception {
            ReplayCache cache = BaseCaptureStrategy.this.getCache();
            if (cache != null) {
                cache.persistSegmentValues$sentry_android_replay_release(this.$propertyName, String.valueOf(obj2));
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.BaseCaptureStrategy$persistableAtomicNullable$1, reason: invalid class name and case insensitive filesystem */
    public static final class C02241 extends j implements o {
        final /* synthetic */ String $propertyName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02241(String str) {
            super(3);
            this.$propertyName = str;
        }

        @Override // J3.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws Exception {
            invoke((String) obj, obj2, obj3);
            return h.f9088a;
        }

        public final void invoke(String str, Object obj, Object obj2) throws Exception {
            ReplayCache cache = BaseCaptureStrategy.this.getCache();
            if (cache != null) {
                cache.persistSegmentValues$sentry_android_replay_release(this.$propertyName, String.valueOf(obj2));
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.BaseCaptureStrategy$persistableAtomicNullable$2, reason: invalid class name */
    public static final class AnonymousClass2 implements b {
        final /* synthetic */ o $onChange;
        final /* synthetic */ String $propertyName;
        final /* synthetic */ BaseCaptureStrategy this$0;
        private final AtomicReference<T> value;

        public AnonymousClass2(T t4, BaseCaptureStrategy baseCaptureStrategy, o oVar, String str) {
            this.this$0 = baseCaptureStrategy;
            this.$onChange = oVar;
            this.$propertyName = str;
            this.value = new AtomicReference<>(t4);
        }

        private final void runInBackground(final J3.a aVar) {
            if (this.this$0.options.getThreadChecker().isMainThread()) {
                this.this$0.getPersistingExecutor().submit(new ReplayRunnable("CaptureStrategy.runInBackground", new Runnable() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$persistableAtomicNullable$2$runInBackground$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        aVar.invoke();
                    }
                }));
                return;
            }
            try {
                aVar.invoke();
            } catch (Throwable th) {
                this.this$0.options.getLogger().log(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object] */
        @Override // N3.a
        public T getValue(Object obj, d dVar) {
            i.e(dVar, "property");
            return this.value.get();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // N3.b
        public void setValue(Object obj, d dVar, T t4) {
            i.e(dVar, "property");
            Object andSet = this.value.getAndSet(t4);
            if (i.a(andSet, t4)) {
                return;
            }
            runInBackground(new BaseCaptureStrategy$persistableAtomicNullable$2$setValue$1(this.$onChange, this.$propertyName, andSet, t4));
        }
    }

    static {
        k kVar = new k("recorderConfig", "getRecorderConfig$sentry_android_replay_release()Lio/sentry/android/replay/ScreenshotRecorderConfig;");
        s.f901a.getClass();
        $$delegatedProperties = new d[]{kVar, new k("segmentTimestamp", "getSegmentTimestamp()Ljava/util/Date;"), new k("screenAtStart", "getScreenAtStart()Ljava/lang/String;"), new k("currentReplayId", "getCurrentReplayId()Lio/sentry/protocol/SentryId;"), new k("currentSegment", "getCurrentSegment()I"), new k("replayType", "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;")};
        Companion = new Companion(null);
        $stable = 8;
    }

    public BaseCaptureStrategy(SentryOptions sentryOptions, IScopes iScopes, ICurrentDateProvider iCurrentDateProvider, ScheduledExecutorService scheduledExecutorService, Function1 function1) {
        i.e(sentryOptions, RRWebOptionsEvent.EVENT_TAG);
        i.e(iCurrentDateProvider, "dateProvider");
        i.e(scheduledExecutorService, "replayExecutor");
        this.options = sentryOptions;
        this.scopes = iScopes;
        this.dateProvider = iCurrentDateProvider;
        this.replayExecutor = scheduledExecutorService;
        this.replayCacheProvider = function1;
        this.persistingExecutor$delegate = p093w.k.h(new BaseCaptureStrategy$persistingExecutor$2(this));
        this.gestureConverter = new ReplayGestureConverter(iCurrentDateProvider);
        this.isTerminating = new AtomicBoolean(false);
        final Object obj = null;
        final String str = "";
        this.recorderConfig$delegate = new b(obj, this, str, this) { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$1
            final /* synthetic */ String $propertyName;
            final /* synthetic */ BaseCaptureStrategy this$0;
            final /* synthetic */ BaseCaptureStrategy this$0$inline_fun;
            private final AtomicReference<ScreenshotRecorderConfig> value;

            /* JADX INFO: renamed from: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends j implements J3.a {
                final /* synthetic */ Object $oldValue;
                final /* synthetic */ String $propertyName;
                final /* synthetic */ Object $value;
                final /* synthetic */ BaseCaptureStrategy this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy) {
                    super(0);
                    this.$propertyName = str;
                    this.$oldValue = obj;
                    this.$value = obj2;
                    this.this$0 = baseCaptureStrategy;
                }

                @Override // J3.a
                public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                    m14invoke();
                    return h.f9088a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m14invoke() throws Exception {
                    Object obj = this.$oldValue;
                    ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) this.$value;
                    if (screenshotRecorderConfig == null) {
                        return;
                    }
                    ReplayCache cache = this.this$0.getCache();
                    if (cache != null) {
                        cache.persistSegmentValues$sentry_android_replay_release(ReplayCache.SEGMENT_KEY_HEIGHT, String.valueOf(screenshotRecorderConfig.getRecordingHeight()));
                    }
                    ReplayCache cache2 = this.this$0.getCache();
                    if (cache2 != null) {
                        cache2.persistSegmentValues$sentry_android_replay_release(ReplayCache.SEGMENT_KEY_WIDTH, String.valueOf(screenshotRecorderConfig.getRecordingWidth()));
                    }
                    ReplayCache cache3 = this.this$0.getCache();
                    if (cache3 != null) {
                        cache3.persistSegmentValues$sentry_android_replay_release(ReplayCache.SEGMENT_KEY_FRAME_RATE, String.valueOf(screenshotRecorderConfig.getFrameRate()));
                    }
                    ReplayCache cache4 = this.this$0.getCache();
                    if (cache4 != null) {
                        cache4.persistSegmentValues$sentry_android_replay_release(ReplayCache.SEGMENT_KEY_BIT_RATE, String.valueOf(screenshotRecorderConfig.getBitRate()));
                    }
                }
            }

            {
                this.this$0$inline_fun = this;
                this.$propertyName = str;
                this.this$0 = this;
                this.value = new AtomicReference<>(obj);
            }

            private final void runInBackground(final J3.a aVar) {
                if (this.this$0$inline_fun.options.getThreadChecker().isMainThread()) {
                    this.this$0$inline_fun.getPersistingExecutor().submit(new ReplayRunnable("CaptureStrategy.runInBackground", new Runnable() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            aVar.invoke();
                        }
                    }));
                    return;
                }
                try {
                    aVar.invoke();
                } catch (Throwable th) {
                    this.this$0$inline_fun.options.getLogger().log(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }

            @Override // N3.a
            public ScreenshotRecorderConfig getValue(Object obj2, d dVar) {
                i.e(dVar, "property");
                return this.value.get();
            }

            @Override // N3.b
            public void setValue(Object obj2, d dVar, ScreenshotRecorderConfig screenshotRecorderConfig) {
                i.e(dVar, "property");
                ScreenshotRecorderConfig andSet = this.value.getAndSet(screenshotRecorderConfig);
                if (i.a(andSet, screenshotRecorderConfig)) {
                    return;
                }
                runInBackground(new AnonymousClass2(this.$propertyName, andSet, screenshotRecorderConfig, this.this$0));
            }
        };
        final String str2 = ReplayCache.SEGMENT_KEY_TIMESTAMP;
        this.segmentTimestamp$delegate = new b(obj, this, str2, this) { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$2
            final /* synthetic */ String $propertyName;
            final /* synthetic */ BaseCaptureStrategy this$0;
            final /* synthetic */ BaseCaptureStrategy this$0$inline_fun;
            private final AtomicReference<Date> value;

            /* JADX INFO: renamed from: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$2$2, reason: invalid class name */
            public static final class AnonymousClass2 extends j implements J3.a {
                final /* synthetic */ Object $oldValue;
                final /* synthetic */ String $propertyName;
                final /* synthetic */ Object $value;
                final /* synthetic */ BaseCaptureStrategy this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy) {
                    super(0);
                    this.$propertyName = str;
                    this.$oldValue = obj;
                    this.$value = obj2;
                    this.this$0 = baseCaptureStrategy;
                }

                @Override // J3.a
                public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                    m15invoke();
                    return h.f9088a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m15invoke() throws Exception {
                    Object obj = this.$oldValue;
                    Date date = (Date) this.$value;
                    ReplayCache cache = this.this$0.getCache();
                    if (cache != null) {
                        cache.persistSegmentValues$sentry_android_replay_release(ReplayCache.SEGMENT_KEY_TIMESTAMP, date == null ? null : DateUtils.getTimestamp(date));
                    }
                }
            }

            {
                this.this$0$inline_fun = this;
                this.$propertyName = str2;
                this.this$0 = this;
                this.value = new AtomicReference<>(obj);
            }

            private final void runInBackground(final J3.a aVar) {
                if (this.this$0$inline_fun.options.getThreadChecker().isMainThread()) {
                    this.this$0$inline_fun.getPersistingExecutor().submit(new ReplayRunnable("CaptureStrategy.runInBackground", new Runnable() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            aVar.invoke();
                        }
                    }));
                    return;
                }
                try {
                    aVar.invoke();
                } catch (Throwable th) {
                    this.this$0$inline_fun.options.getLogger().log(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }

            @Override // N3.a
            public Date getValue(Object obj2, d dVar) {
                i.e(dVar, "property");
                return this.value.get();
            }

            @Override // N3.b
            public void setValue(Object obj2, d dVar, Date date) {
                i.e(dVar, "property");
                Date andSet = this.value.getAndSet(date);
                if (i.a(andSet, date)) {
                    return;
                }
                runInBackground(new AnonymousClass2(this.$propertyName, andSet, date, this.this$0));
            }
        };
        this.replayStartTimestamp = new AtomicLong();
        final String str3 = ReplayCache.SEGMENT_KEY_REPLAY_SCREEN_AT_START;
        this.screenAtStart$delegate = new b(obj, this, str3, this, str3) { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$3
            final /* synthetic */ String $propertyName;
            final /* synthetic */ String $propertyName$inlined;
            final /* synthetic */ BaseCaptureStrategy this$0;
            final /* synthetic */ BaseCaptureStrategy this$0$inline_fun;
            private final AtomicReference<String> value;

            /* JADX INFO: renamed from: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$3$2, reason: invalid class name */
            public static final class AnonymousClass2 extends j implements J3.a {
                final /* synthetic */ Object $oldValue;
                final /* synthetic */ String $propertyName;
                final /* synthetic */ String $propertyName$inlined;
                final /* synthetic */ Object $value;
                final /* synthetic */ BaseCaptureStrategy this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy, String str2) {
                    super(0);
                    this.$propertyName = str;
                    this.$oldValue = obj;
                    this.$value = obj2;
                    this.this$0 = baseCaptureStrategy;
                    this.$propertyName$inlined = str2;
                }

                @Override // J3.a
                public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                    m16invoke();
                    return h.f9088a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m16invoke() throws Exception {
                    Object obj = this.$value;
                    ReplayCache cache = this.this$0.getCache();
                    if (cache != null) {
                        cache.persistSegmentValues$sentry_android_replay_release(this.$propertyName$inlined, String.valueOf(obj));
                    }
                }
            }

            {
                this.this$0$inline_fun = this;
                this.$propertyName = str3;
                this.this$0 = this;
                this.$propertyName$inlined = str3;
                this.value = new AtomicReference<>(obj);
            }

            private final void runInBackground(final J3.a aVar) {
                if (this.this$0$inline_fun.options.getThreadChecker().isMainThread()) {
                    this.this$0$inline_fun.getPersistingExecutor().submit(new ReplayRunnable("CaptureStrategy.runInBackground", new Runnable() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            aVar.invoke();
                        }
                    }));
                    return;
                }
                try {
                    aVar.invoke();
                } catch (Throwable th) {
                    this.this$0$inline_fun.options.getLogger().log(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }

            @Override // N3.a
            public String getValue(Object obj2, d dVar) {
                i.e(dVar, "property");
                return this.value.get();
            }

            @Override // N3.b
            public void setValue(Object obj2, d dVar, String str4) {
                i.e(dVar, "property");
                String andSet = this.value.getAndSet(str4);
                if (i.a(andSet, str4)) {
                    return;
                }
                runInBackground(new AnonymousClass2(this.$propertyName, andSet, str4, this.this$0, this.$propertyName$inlined));
            }
        };
        final SentryId sentryId = SentryId.EMPTY_ID;
        final String str4 = ReplayCache.SEGMENT_KEY_REPLAY_ID;
        this.currentReplayId$delegate = new b(sentryId, this, str4, this, str4) { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$1
            final /* synthetic */ String $propertyName;
            final /* synthetic */ String $propertyName$inlined;
            final /* synthetic */ BaseCaptureStrategy this$0;
            final /* synthetic */ BaseCaptureStrategy this$0$inline_fun;
            private final AtomicReference<SentryId> value;

            /* JADX INFO: renamed from: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends j implements J3.a {
                final /* synthetic */ Object $oldValue;
                final /* synthetic */ String $propertyName;
                final /* synthetic */ String $propertyName$inlined;
                final /* synthetic */ Object $value;
                final /* synthetic */ BaseCaptureStrategy this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy, String str2) {
                    super(0);
                    this.$propertyName = str;
                    this.$oldValue = obj;
                    this.$value = obj2;
                    this.this$0 = baseCaptureStrategy;
                    this.$propertyName$inlined = str2;
                }

                @Override // J3.a
                public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                    m11invoke();
                    return h.f9088a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m11invoke() throws Exception {
                    Object obj = this.$value;
                    ReplayCache cache = this.this$0.getCache();
                    if (cache != null) {
                        cache.persistSegmentValues$sentry_android_replay_release(this.$propertyName$inlined, String.valueOf(obj));
                    }
                }
            }

            {
                this.this$0$inline_fun = this;
                this.$propertyName = str4;
                this.this$0 = this;
                this.$propertyName$inlined = str4;
                this.value = new AtomicReference<>(sentryId);
            }

            private final void runInBackground(final J3.a aVar) {
                if (this.this$0$inline_fun.options.getThreadChecker().isMainThread()) {
                    this.this$0$inline_fun.getPersistingExecutor().submit(new ReplayRunnable("CaptureStrategy.runInBackground", new Runnable() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            aVar.invoke();
                        }
                    }));
                    return;
                }
                try {
                    aVar.invoke();
                } catch (Throwable th) {
                    this.this$0$inline_fun.options.getLogger().log(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }

            @Override // N3.a
            public SentryId getValue(Object obj2, d dVar) {
                i.e(dVar, "property");
                return this.value.get();
            }

            @Override // N3.b
            public void setValue(Object obj2, d dVar, SentryId sentryId2) {
                i.e(dVar, "property");
                SentryId andSet = this.value.getAndSet(sentryId2);
                if (i.a(andSet, sentryId2)) {
                    return;
                }
                runInBackground(new AnonymousClass2(this.$propertyName, andSet, sentryId2, this.this$0, this.$propertyName$inlined));
            }
        };
        final int i4 = -1;
        final String str5 = ReplayCache.SEGMENT_KEY_ID;
        this.currentSegment$delegate = new b(i4, this, str5, this, str5) { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$2
            final /* synthetic */ String $propertyName;
            final /* synthetic */ String $propertyName$inlined;
            final /* synthetic */ BaseCaptureStrategy this$0;
            final /* synthetic */ BaseCaptureStrategy this$0$inline_fun;
            private final AtomicReference<Integer> value;

            /* JADX INFO: renamed from: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$2$2, reason: invalid class name */
            public static final class AnonymousClass2 extends j implements J3.a {
                final /* synthetic */ Object $oldValue;
                final /* synthetic */ String $propertyName;
                final /* synthetic */ String $propertyName$inlined;
                final /* synthetic */ Object $value;
                final /* synthetic */ BaseCaptureStrategy this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy, String str2) {
                    super(0);
                    this.$propertyName = str;
                    this.$oldValue = obj;
                    this.$value = obj2;
                    this.this$0 = baseCaptureStrategy;
                    this.$propertyName$inlined = str2;
                }

                @Override // J3.a
                public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                    m12invoke();
                    return h.f9088a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m12invoke() throws Exception {
                    Object obj = this.$value;
                    ReplayCache cache = this.this$0.getCache();
                    if (cache != null) {
                        cache.persistSegmentValues$sentry_android_replay_release(this.$propertyName$inlined, String.valueOf(obj));
                    }
                }
            }

            {
                this.this$0$inline_fun = this;
                this.$propertyName = str5;
                this.this$0 = this;
                this.$propertyName$inlined = str5;
                this.value = new AtomicReference<>(i4);
            }

            private final void runInBackground(final J3.a aVar) {
                if (this.this$0$inline_fun.options.getThreadChecker().isMainThread()) {
                    this.this$0$inline_fun.getPersistingExecutor().submit(new ReplayRunnable("CaptureStrategy.runInBackground", new Runnable() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            aVar.invoke();
                        }
                    }));
                    return;
                }
                try {
                    aVar.invoke();
                } catch (Throwable th) {
                    this.this$0$inline_fun.options.getLogger().log(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }

            @Override // N3.a
            public Integer getValue(Object obj2, d dVar) {
                i.e(dVar, "property");
                return this.value.get();
            }

            @Override // N3.b
            public void setValue(Object obj2, d dVar, Integer num) {
                i.e(dVar, "property");
                Integer andSet = this.value.getAndSet(num);
                if (i.a(andSet, num)) {
                    return;
                }
                runInBackground(new AnonymousClass2(this.$propertyName, andSet, num, this.this$0, this.$propertyName$inlined));
            }
        };
        final Object obj2 = null;
        final String str6 = ReplayCache.SEGMENT_KEY_REPLAY_TYPE;
        this.replayType$delegate = new b(obj2, this, str6, this, str6) { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$3
            final /* synthetic */ String $propertyName;
            final /* synthetic */ String $propertyName$inlined;
            final /* synthetic */ BaseCaptureStrategy this$0;
            final /* synthetic */ BaseCaptureStrategy this$0$inline_fun;
            private final AtomicReference<SentryReplayEvent.ReplayType> value;

            /* JADX INFO: renamed from: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$3$2, reason: invalid class name */
            public static final class AnonymousClass2 extends j implements J3.a {
                final /* synthetic */ Object $oldValue;
                final /* synthetic */ String $propertyName;
                final /* synthetic */ String $propertyName$inlined;
                final /* synthetic */ Object $value;
                final /* synthetic */ BaseCaptureStrategy this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy, String str2) {
                    super(0);
                    this.$propertyName = str;
                    this.$oldValue = obj;
                    this.$value = obj2;
                    this.this$0 = baseCaptureStrategy;
                    this.$propertyName$inlined = str2;
                }

                @Override // J3.a
                public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                    m13invoke();
                    return h.f9088a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m13invoke() throws Exception {
                    Object obj = this.$value;
                    ReplayCache cache = this.this$0.getCache();
                    if (cache != null) {
                        cache.persistSegmentValues$sentry_android_replay_release(this.$propertyName$inlined, String.valueOf(obj));
                    }
                }
            }

            {
                this.this$0$inline_fun = this;
                this.$propertyName = str6;
                this.this$0 = this;
                this.$propertyName$inlined = str6;
                this.value = new AtomicReference<>(obj2);
            }

            private final void runInBackground(final J3.a aVar) {
                if (this.this$0$inline_fun.options.getThreadChecker().isMainThread()) {
                    this.this$0$inline_fun.getPersistingExecutor().submit(new ReplayRunnable("CaptureStrategy.runInBackground", new Runnable() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            aVar.invoke();
                        }
                    }));
                    return;
                }
                try {
                    aVar.invoke();
                } catch (Throwable th) {
                    this.this$0$inline_fun.options.getLogger().log(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }

            @Override // N3.a
            public SentryReplayEvent.ReplayType getValue(Object obj3, d dVar) {
                i.e(dVar, "property");
                return this.value.get();
            }

            @Override // N3.b
            public void setValue(Object obj3, d dVar, SentryReplayEvent.ReplayType replayType) {
                i.e(dVar, "property");
                SentryReplayEvent.ReplayType andSet = this.value.getAndSet(replayType);
                if (i.a(andSet, replayType)) {
                    return;
                }
                runInBackground(new AnonymousClass2(this.$propertyName, andSet, replayType, this.this$0, this.$propertyName$inlined));
            }
        };
        this.currentEvents = new ConcurrentLinkedDeque();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CaptureStrategy.ReplaySegment createSegmentInternal$default(BaseCaptureStrategy baseCaptureStrategy, long j4, Date date, SentryId sentryId, int i4, int i5, int i6, int i7, int i8, SentryReplayEvent.ReplayType replayType, ReplayCache replayCache, String str, List list, Deque deque, int i9, Object obj) {
        if (obj == null) {
            return baseCaptureStrategy.createSegmentInternal(j4, date, sentryId, i4, i5, i6, i7, i8, (i9 & 256) != 0 ? baseCaptureStrategy.getReplayType() : replayType, (i9 & 512) != 0 ? baseCaptureStrategy.cache : replayCache, (i9 & 1024) != 0 ? baseCaptureStrategy.getScreenAtStart() : str, (i9 & 2048) != 0 ? null : list, (i9 & 4096) != 0 ? baseCaptureStrategy.currentEvents : deque);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSegmentInternal");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScheduledExecutorService getPersistingExecutor() {
        return (ScheduledExecutorService) this.persistingExecutor$delegate.getValue();
    }

    private final <T> b persistableAtomic(T t4, String str, o oVar) {
        return new AnonymousClass2(t4, this, oVar, str);
    }

    public static /* synthetic */ b persistableAtomic$default(BaseCaptureStrategy baseCaptureStrategy, Object obj, String str, o oVar, int i4, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: persistableAtomic");
        }
        if ((i4 & 1) != 0) {
            obj = null;
        }
        if ((i4 & 4) != 0) {
            oVar = baseCaptureStrategy.new AnonymousClass1(str);
        }
        return new AnonymousClass2(obj, baseCaptureStrategy, oVar, str);
    }

    private final <T> b persistableAtomicNullable(T t4, String str, o oVar) {
        return new AnonymousClass2(t4, this, oVar, str);
    }

    public static /* synthetic */ b persistableAtomicNullable$default(BaseCaptureStrategy baseCaptureStrategy, Object obj, String str, o oVar, int i4, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: persistableAtomicNullable");
        }
        if ((i4 & 1) != 0) {
            obj = null;
        }
        if ((i4 & 4) != 0) {
            oVar = baseCaptureStrategy.new C02241(str);
        }
        return new AnonymousClass2(obj, baseCaptureStrategy, oVar, str);
    }

    public final CaptureStrategy.ReplaySegment createSegmentInternal(long j4, Date date, SentryId sentryId, int i4, int i5, int i6, int i7, int i8, SentryReplayEvent.ReplayType replayType, ReplayCache replayCache, String str, List<Breadcrumb> list, Deque<RRWebEvent> deque) {
        i.e(date, "currentSegmentTimestamp");
        i.e(sentryId, "replayId");
        i.e(replayType, "replayType");
        i.e(deque, "events");
        return CaptureStrategy.Companion.createSegment(this.scopes, this.options, j4, date, sentryId, i4, i5, i6, replayType, replayCache, i7, i8, str, list, deque);
    }

    public final ReplayCache getCache() {
        return this.cache;
    }

    public final Deque<RRWebEvent> getCurrentEvents() {
        return this.currentEvents;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public SentryId getCurrentReplayId() {
        return (SentryId) this.currentReplayId$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public int getCurrentSegment() {
        return ((Number) this.currentSegment$delegate.getValue(this, $$delegatedProperties[4])).intValue();
    }

    public final ScreenshotRecorderConfig getRecorderConfig$sentry_android_replay_release() {
        return (ScreenshotRecorderConfig) this.recorderConfig$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public File getReplayCacheDir() {
        ReplayCache replayCache = this.cache;
        if (replayCache != null) {
            return replayCache.getReplayCacheDir$sentry_android_replay_release();
        }
        return null;
    }

    public final ScheduledExecutorService getReplayExecutor() {
        return this.replayExecutor;
    }

    public final AtomicLong getReplayStartTimestamp() {
        return this.replayStartTimestamp;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public SentryReplayEvent.ReplayType getReplayType() {
        return (SentryReplayEvent.ReplayType) this.replayType$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final String getScreenAtStart() {
        return (String) this.screenAtStart$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public Date getSegmentTimestamp() {
        return (Date) this.segmentTimestamp$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final AtomicBoolean isTerminating() {
        return this.isTerminating;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) {
        i.e(screenshotRecorderConfig, "recorderConfig");
        setRecorderConfig$sentry_android_replay_release(screenshotRecorderConfig);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void onScreenChanged(String str) {
        CaptureStrategy.DefaultImpls.onScreenChanged(this, str);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void onTouchEvent(MotionEvent motionEvent) {
        List<RRWebIncrementalSnapshotEvent> listConvert;
        i.e(motionEvent, "event");
        ScreenshotRecorderConfig recorderConfig$sentry_android_replay_release = getRecorderConfig$sentry_android_replay_release();
        if (recorderConfig$sentry_android_replay_release == null || (listConvert = this.gestureConverter.convert(motionEvent, recorderConfig$sentry_android_replay_release)) == null) {
            return;
        }
        Deque<RRWebEvent> deque = this.currentEvents;
        i.e(deque, "<this>");
        i.e(listConvert, "elements");
        deque.addAll(listConvert);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void pause() {
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void resume() {
        setSegmentTimestamp(DateUtils.getCurrentDateTime());
    }

    public final void setCache(ReplayCache replayCache) {
        this.cache = replayCache;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void setCurrentReplayId(SentryId sentryId) {
        i.e(sentryId, "<set-?>");
        this.currentReplayId$delegate.setValue(this, $$delegatedProperties[3], sentryId);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void setCurrentSegment(int i4) {
        this.currentSegment$delegate.setValue(this, $$delegatedProperties[4], Integer.valueOf(i4));
    }

    public final void setRecorderConfig$sentry_android_replay_release(ScreenshotRecorderConfig screenshotRecorderConfig) {
        this.recorderConfig$delegate.setValue(this, $$delegatedProperties[0], screenshotRecorderConfig);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void setReplayType(SentryReplayEvent.ReplayType replayType) {
        i.e(replayType, "<set-?>");
        this.replayType$delegate.setValue(this, $$delegatedProperties[5], replayType);
    }

    public final void setScreenAtStart(String str) {
        this.screenAtStart$delegate.setValue(this, $$delegatedProperties[2], str);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void setSegmentTimestamp(Date date) {
        this.segmentTimestamp$delegate.setValue(this, $$delegatedProperties[1], date);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void start(int i4, SentryId sentryId, SentryReplayEvent.ReplayType replayType) {
        ReplayCache replayCache;
        i.e(sentryId, "replayId");
        Function1 function1 = this.replayCacheProvider;
        if (function1 == null || (replayCache = (ReplayCache) function1.invoke(sentryId)) == null) {
            replayCache = new ReplayCache(this.options, sentryId);
        }
        this.cache = replayCache;
        setCurrentReplayId(sentryId);
        setCurrentSegment(i4);
        if (replayType == null) {
            replayType = this instanceof SessionCaptureStrategy ? SentryReplayEvent.ReplayType.SESSION : SentryReplayEvent.ReplayType.BUFFER;
        }
        setReplayType(replayType);
        setSegmentTimestamp(DateUtils.getCurrentDateTime());
        this.replayStartTimestamp.set(this.dateProvider.getCurrentTimeMillis());
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void stop() throws Exception {
        ReplayCache replayCache = this.cache;
        if (replayCache != null) {
            replayCache.close();
        }
        this.replayStartTimestamp.set(0L);
        setSegmentTimestamp(null);
        SentryId sentryId = SentryId.EMPTY_ID;
        i.d(sentryId, "EMPTY_ID");
        setCurrentReplayId(sentryId);
    }

    public /* synthetic */ BaseCaptureStrategy(SentryOptions sentryOptions, IScopes iScopes, ICurrentDateProvider iCurrentDateProvider, ScheduledExecutorService scheduledExecutorService, Function1 function1, int i4, f fVar) {
        this(sentryOptions, iScopes, iCurrentDateProvider, scheduledExecutorService, (i4 & 16) != 0 ? null : function1);
    }
}
