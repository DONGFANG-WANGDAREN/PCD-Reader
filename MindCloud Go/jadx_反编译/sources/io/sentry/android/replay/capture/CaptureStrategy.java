package io.sentry.android.replay.capture;

import K3.f;
import K3.i;
import K3.r;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.Breadcrumb;
import io.sentry.DateUtils;
import io.sentry.Hint;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.ReplayRecording;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.GeneratedVideo;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.b;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebBreadcrumbEvent;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebMetaEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p100x3.g;
import p100x3.o;

/* JADX INFO: loaded from: classes.dex */
public interface CaptureStrategy {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final long MAX_SEGMENT_DURATION = 300000;
        private static final long NETWORK_BREADCRUMB_START_OFFSET = 5000;

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x00c4  */
        private final ReplaySegment buildReplay(SentryOptions sentryOptions, File file, SentryId sentryId, Date date, int i4, int i5, int i6, int i7, int i8, long j4, SentryReplayEvent.ReplayType replayType, String str, List<Breadcrumb> list, Deque<RRWebEvent> deque) {
            boolean z4;
            RRWebEvent rRWebEventConvert;
            Object obj;
            Date dateTime = DateUtils.getDateTime(date.getTime() + j4);
            i.d(dateTime, "getDateTime(...)");
            SentryReplayEvent sentryReplayEvent = new SentryReplayEvent();
            sentryReplayEvent.setEventId(sentryId);
            sentryReplayEvent.setReplayId(sentryId);
            sentryReplayEvent.setSegmentId(i4);
            sentryReplayEvent.setTimestamp(dateTime);
            sentryReplayEvent.setReplayStartTimestamp(date);
            sentryReplayEvent.setReplayType(replayType);
            sentryReplayEvent.setVideoFile(file);
            ArrayList arrayList = new ArrayList();
            RRWebMetaEvent rRWebMetaEvent = new RRWebMetaEvent();
            rRWebMetaEvent.setTimestamp(date.getTime());
            rRWebMetaEvent.setHeight(i5);
            rRWebMetaEvent.setWidth(i6);
            arrayList.add(rRWebMetaEvent);
            RRWebVideoEvent rRWebVideoEvent = new RRWebVideoEvent();
            rRWebVideoEvent.setTimestamp(date.getTime());
            rRWebVideoEvent.setSegmentId(i4);
            rRWebVideoEvent.setDurationMs(j4);
            rRWebVideoEvent.setFrameCount(i7);
            rRWebVideoEvent.setSize(file.length());
            rRWebVideoEvent.setFrameRate(i8);
            rRWebVideoEvent.setHeight(i5);
            rRWebVideoEvent.setWidth(i6);
            rRWebVideoEvent.setLeft(0);
            rRWebVideoEvent.setTop(0);
            arrayList.add(rRWebVideoEvent);
            LinkedList linkedList = new LinkedList();
            Breadcrumb breadcrumb = null;
            for (Breadcrumb breadcrumb2 : list) {
                if (breadcrumb != null) {
                    Companion companion = $$INSTANCE;
                    z4 = companion.isNetworkAvailable(breadcrumb) && companion.isNetworkConnectivity(breadcrumb2) && breadcrumb2.getTimestamp().getTime() + NETWORK_BREADCRUMB_START_OFFSET >= date.getTime();
                }
                if ((breadcrumb2.getTimestamp().getTime() >= date.getTime() || z4) && breadcrumb2.getTimestamp().getTime() < dateTime.getTime() && (rRWebEventConvert = sentryOptions.getReplayController().getBreadcrumbConverter().convert(breadcrumb2)) != null) {
                    arrayList.add(rRWebEventConvert);
                    RRWebBreadcrumbEvent rRWebBreadcrumbEvent = rRWebEventConvert instanceof RRWebBreadcrumbEvent ? (RRWebBreadcrumbEvent) rRWebEventConvert : null;
                    if (i.a(rRWebBreadcrumbEvent != null ? rRWebBreadcrumbEvent.getCategory() : null, "navigation")) {
                        RRWebBreadcrumbEvent rRWebBreadcrumbEvent2 = (RRWebBreadcrumbEvent) rRWebEventConvert;
                        Map<String, Object> data = rRWebBreadcrumbEvent2.getData();
                        if (data == null || (obj = data.get("to")) == null) {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            Map<String, Object> data2 = rRWebBreadcrumbEvent2.getData();
                            i.b(data2);
                            Object obj2 = data2.get("to");
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            linkedList.add((String) obj2);
                        }
                    }
                }
                breadcrumb = breadcrumb2;
            }
            if (str != null && !i.a(g.t(linkedList), str)) {
                linkedList.addFirst(str);
            }
            rotateEvents$sentry_android_replay_release(deque, dateTime.getTime(), new CaptureStrategy$Companion$buildReplay$4(date, arrayList));
            if (i4 == 0) {
                arrayList.add(new RRWebOptionsEvent(sentryOptions));
            }
            ReplayRecording replayRecording = new ReplayRecording();
            replayRecording.setSegmentId(Integer.valueOf(i4));
            replayRecording.setPayload(g.z(arrayList, new Comparator() { // from class: io.sentry.android.replay.capture.CaptureStrategy$Companion$buildReplay$lambda$8$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t4, T t5) {
                    Long lValueOf = Long.valueOf(((RRWebEvent) t4).getTimestamp());
                    Long lValueOf2 = Long.valueOf(((RRWebEvent) t5).getTimestamp());
                    if (lValueOf == lValueOf2) {
                        return 0;
                    }
                    return lValueOf.compareTo(lValueOf2);
                }
            }));
            sentryReplayEvent.setUrls(linkedList);
            return new ReplaySegment.Created(sentryReplayEvent, replayRecording);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createSegment$lambda$1(r rVar, IScope iScope) {
            i.e(iScope, "scope");
            rVar.f900k = new ArrayList(iScope.getBreadcrumbs());
        }

        private final boolean isNetworkAvailable(Breadcrumb breadcrumb) {
            if (breadcrumb == null || !i.a(breadcrumb.getCategory(), "network.event")) {
                return false;
            }
            Map<String, Object> data = breadcrumb.getData();
            i.d(data, "getData(...)");
            Object obj = data.get("action");
            if (obj == null) {
                obj = null;
            }
            return i.a(obj, "NETWORK_AVAILABLE");
        }

        private final boolean isNetworkConnectivity(Breadcrumb breadcrumb) {
            return i.a(breadcrumb.getCategory(), "network.event") && breadcrumb.getData().containsKey("network_type");
        }

        public static /* synthetic */ void rotateEvents$sentry_android_replay_release$default(Companion companion, Deque deque, long j4, Function1 function1, int i4, Object obj) {
            if ((i4 & 4) != 0) {
                function1 = null;
            }
            companion.rotateEvents$sentry_android_replay_release(deque, j4, function1);
        }

        public final ReplaySegment createSegment(IScopes iScopes, SentryOptions sentryOptions, long j4, Date date, SentryId sentryId, int i4, int i5, int i6, SentryReplayEvent.ReplayType replayType, ReplayCache replayCache, int i7, int i8, String str, List<Breadcrumb> list, Deque<RRWebEvent> deque) {
            GeneratedVideo generatedVideoCreateVideoOf$default;
            List<Breadcrumb> list2;
            i.e(sentryOptions, RRWebOptionsEvent.EVENT_TAG);
            i.e(date, "currentSegmentTimestamp");
            i.e(sentryId, "replayId");
            i.e(replayType, "replayType");
            i.e(deque, "events");
            if (replayCache == null || (generatedVideoCreateVideoOf$default = ReplayCache.createVideoOf$default(replayCache, Math.min(j4, MAX_SEGMENT_DURATION), date.getTime(), i4, i5, i6, i7, i8, null, 128, null)) == null) {
                return ReplaySegment.Failed.INSTANCE;
            }
            File fileComponent1 = generatedVideoCreateVideoOf$default.component1();
            int iComponent2 = generatedVideoCreateVideoOf$default.component2();
            long jComponent3 = generatedVideoCreateVideoOf$default.component3();
            if (list == null) {
                r rVar = new r();
                rVar.f900k = o.f9257k;
                if (iScopes != null) {
                    iScopes.configureScope(new b(rVar, 1));
                }
                list2 = (List) rVar.f900k;
            } else {
                list2 = list;
            }
            return buildReplay(sentryOptions, fileComponent1, sentryId, date, i4, i5, i6, iComponent2, i7, jComponent3, replayType, str, list2, deque);
        }

        public final void rotateEvents$sentry_android_replay_release(Deque<RRWebEvent> deque, long j4, Function1 function1) {
            i.e(deque, "events");
            Iterator<RRWebEvent> it = deque.iterator();
            i.d(it, "iterator(...)");
            while (it.hasNext()) {
                RRWebEvent next = it.next();
                if (next.getTimestamp() < j4) {
                    if (function1 != null) {
                        function1.invoke(next);
                    }
                    it.remove();
                }
            }
        }
    }

    public static final class DefaultImpls {
        public static void onScreenChanged(CaptureStrategy captureStrategy, String str) {
        }

        public static /* synthetic */ void onScreenshotRecorded$default(CaptureStrategy captureStrategy, Bitmap bitmap, Function2 function2, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onScreenshotRecorded");
            }
            if ((i4 & 1) != 0) {
                bitmap = null;
            }
            captureStrategy.onScreenshotRecorded(bitmap, function2);
        }

        public static /* synthetic */ void start$default(CaptureStrategy captureStrategy, int i4, SentryId sentryId, SentryReplayEvent.ReplayType replayType, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            }
            if ((i5 & 1) != 0) {
                i4 = 0;
            }
            if ((i5 & 2) != 0) {
                sentryId = new SentryId();
            }
            if ((i5 & 4) != 0) {
                replayType = null;
            }
            captureStrategy.start(i4, sentryId, replayType);
        }
    }

    @StabilityInferred(parameters = 1)
    public static abstract class ReplaySegment {
        public static final int $stable = 0;

        @StabilityInferred(parameters = 0)
        public static final class Created extends ReplaySegment {
            public static final int $stable = 8;
            private final ReplayRecording recording;
            private final SentryReplayEvent replay;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Created(SentryReplayEvent sentryReplayEvent, ReplayRecording replayRecording) {
                super(null);
                i.e(sentryReplayEvent, "replay");
                i.e(replayRecording, "recording");
                this.replay = sentryReplayEvent;
                this.recording = replayRecording;
            }

            public static /* synthetic */ void capture$default(Created created, IScopes iScopes, Hint hint, int i4, Object obj) {
                if ((i4 & 2) != 0) {
                    hint = new Hint();
                }
                created.capture(iScopes, hint);
            }

            public static /* synthetic */ Created copy$default(Created created, SentryReplayEvent sentryReplayEvent, ReplayRecording replayRecording, int i4, Object obj) {
                if ((i4 & 1) != 0) {
                    sentryReplayEvent = created.replay;
                }
                if ((i4 & 2) != 0) {
                    replayRecording = created.recording;
                }
                return created.copy(sentryReplayEvent, replayRecording);
            }

            public final void capture(IScopes iScopes, Hint hint) {
                i.e(hint, "hint");
                if (iScopes != null) {
                    SentryReplayEvent sentryReplayEvent = this.replay;
                    hint.setReplayRecording(this.recording);
                    iScopes.captureReplay(sentryReplayEvent, hint);
                }
            }

            public final SentryReplayEvent component1() {
                return this.replay;
            }

            public final ReplayRecording component2() {
                return this.recording;
            }

            public final Created copy(SentryReplayEvent sentryReplayEvent, ReplayRecording replayRecording) {
                i.e(sentryReplayEvent, "replay");
                i.e(replayRecording, "recording");
                return new Created(sentryReplayEvent, replayRecording);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Created)) {
                    return false;
                }
                Created created = (Created) obj;
                return i.a(this.replay, created.replay) && i.a(this.recording, created.recording);
            }

            public final ReplayRecording getRecording() {
                return this.recording;
            }

            public final SentryReplayEvent getReplay() {
                return this.replay;
            }

            public int hashCode() {
                return this.recording.hashCode() + (this.replay.hashCode() * 31);
            }

            public final void setSegmentId(int i4) {
                this.replay.setSegmentId(i4);
                List<? extends RRWebEvent> payload = this.recording.getPayload();
                if (payload != null) {
                    for (RRWebEvent rRWebEvent : payload) {
                        if (rRWebEvent instanceof RRWebVideoEvent) {
                            ((RRWebVideoEvent) rRWebEvent).setSegmentId(i4);
                        }
                    }
                }
            }

            public String toString() {
                return "Created(replay=" + this.replay + ", recording=" + this.recording + ')';
            }
        }

        @StabilityInferred(parameters = 1)
        public static final class Failed extends ReplaySegment {
            public static final int $stable = 0;
            public static final Failed INSTANCE = new Failed();

            private Failed() {
                super(null);
            }
        }

        public /* synthetic */ ReplaySegment(f fVar) {
            this();
        }

        private ReplaySegment() {
        }
    }

    void captureReplay(boolean z4, Function1 function1);

    CaptureStrategy convert();

    SentryId getCurrentReplayId();

    int getCurrentSegment();

    File getReplayCacheDir();

    SentryReplayEvent.ReplayType getReplayType();

    Date getSegmentTimestamp();

    void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig);

    void onScreenChanged(String str);

    void onScreenshotRecorded(Bitmap bitmap, Function2 function2);

    void onTouchEvent(MotionEvent motionEvent);

    void pause();

    void resume();

    void setCurrentReplayId(SentryId sentryId);

    void setCurrentSegment(int i4);

    void setReplayType(SentryReplayEvent.ReplayType replayType);

    void setSegmentTimestamp(Date date);

    void start(int i4, SentryId sentryId, SentryReplayEvent.ReplayType replayType);

    void stop();
}
