package io.sentry.android.replay.gestures;

import K3.f;
import K3.i;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.rrweb.RRWebIncrementalSnapshotEvent;
import io.sentry.rrweb.RRWebInteractionEvent;
import io.sentry.rrweb.RRWebInteractionMoveEvent;
import io.sentry.transport.ICurrentDateProvider;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class ReplayGestureConverter {
    private static final int CAPTURE_MOVE_EVENT_THRESHOLD = 500;
    private static final int TOUCH_MOVE_DEBOUNCE_THRESHOLD = 50;
    private final LinkedHashMap<Integer, ArrayList<RRWebInteractionMoveEvent.Position>> currentPositions;
    private final ICurrentDateProvider dateProvider;
    private long lastCapturedMoveEvent;
    private long touchMoveBaseline;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public ReplayGestureConverter(ICurrentDateProvider iCurrentDateProvider) {
        i.e(iCurrentDateProvider, "dateProvider");
        this.dateProvider = iCurrentDateProvider;
        this.currentPositions = new LinkedHashMap<>(10);
    }

    public final List<RRWebIncrementalSnapshotEvent> convert(MotionEvent motionEvent, ScreenshotRecorderConfig screenshotRecorderConfig) {
        i.e(motionEvent, "event");
        i.e(screenshotRecorderConfig, "recorderConfig");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    long currentTimeMillis = this.dateProvider.getCurrentTimeMillis();
                    long j4 = this.lastCapturedMoveEvent;
                    if (j4 != 0 && j4 + ((long) TOUCH_MOVE_DEBOUNCE_THRESHOLD) > currentTimeMillis) {
                        return null;
                    }
                    this.lastCapturedMoveEvent = currentTimeMillis;
                    Set<Integer> setKeySet = this.currentPositions.keySet();
                    i.d(setKeySet, "<get-keys>(...)");
                    for (Integer num : setKeySet) {
                        i.b(num);
                        int iFindPointerIndex = motionEvent.findPointerIndex(num.intValue());
                        if (iFindPointerIndex != -1) {
                            if (this.touchMoveBaseline == 0) {
                                this.touchMoveBaseline = currentTimeMillis;
                            }
                            ArrayList<RRWebInteractionMoveEvent.Position> arrayList = this.currentPositions.get(num);
                            i.b(arrayList);
                            RRWebInteractionMoveEvent.Position position = new RRWebInteractionMoveEvent.Position();
                            position.setX(screenshotRecorderConfig.getScaleFactorX() * motionEvent.getX(iFindPointerIndex));
                            position.setY(screenshotRecorderConfig.getScaleFactorY() * motionEvent.getY(iFindPointerIndex));
                            position.setId(0);
                            position.setTimeOffset(currentTimeMillis - this.touchMoveBaseline);
                            arrayList.add(position);
                        }
                    }
                    long j5 = currentTimeMillis - this.touchMoveBaseline;
                    if (j5 <= 500) {
                        return null;
                    }
                    ArrayList arrayList2 = new ArrayList(this.currentPositions.size());
                    for (Map.Entry<Integer, ArrayList<RRWebInteractionMoveEvent.Position>> entry : this.currentPositions.entrySet()) {
                        int iIntValue = entry.getKey().intValue();
                        ArrayList<RRWebInteractionMoveEvent.Position> value = entry.getValue();
                        if (!value.isEmpty()) {
                            RRWebInteractionMoveEvent rRWebInteractionMoveEvent = new RRWebInteractionMoveEvent();
                            rRWebInteractionMoveEvent.setTimestamp(currentTimeMillis);
                            ArrayList arrayList3 = new ArrayList(p100x3.i.p(value));
                            for (RRWebInteractionMoveEvent.Position position2 : value) {
                                position2.setTimeOffset(position2.getTimeOffset() - j5);
                                arrayList3.add(position2);
                            }
                            rRWebInteractionMoveEvent.setPositions(arrayList3);
                            rRWebInteractionMoveEvent.setPointerId(iIntValue);
                            arrayList2.add(rRWebInteractionMoveEvent);
                            ArrayList<RRWebInteractionMoveEvent.Position> arrayList4 = this.currentPositions.get(Integer.valueOf(iIntValue));
                            i.b(arrayList4);
                            arrayList4.clear();
                        }
                    }
                    this.touchMoveBaseline = 0L;
                    return arrayList2;
                }
                if (actionMasked == 3) {
                    this.currentPositions.clear();
                    RRWebInteractionEvent rRWebInteractionEvent = new RRWebInteractionEvent();
                    rRWebInteractionEvent.setTimestamp(this.dateProvider.getCurrentTimeMillis());
                    rRWebInteractionEvent.setX(screenshotRecorderConfig.getScaleFactorX() * motionEvent.getX());
                    rRWebInteractionEvent.setY(screenshotRecorderConfig.getScaleFactorY() * motionEvent.getY());
                    rRWebInteractionEvent.setId(0);
                    rRWebInteractionEvent.setPointerId(0);
                    rRWebInteractionEvent.setInteractionType(RRWebInteractionEvent.InteractionType.TouchCancel);
                    return d.h(rRWebInteractionEvent);
                }
                if (actionMasked != 5) {
                    if (actionMasked != 6) {
                        return null;
                    }
                }
            }
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex2 == -1) {
                return null;
            }
            this.currentPositions.remove(Integer.valueOf(pointerId));
            RRWebInteractionEvent rRWebInteractionEvent2 = new RRWebInteractionEvent();
            rRWebInteractionEvent2.setTimestamp(this.dateProvider.getCurrentTimeMillis());
            rRWebInteractionEvent2.setX(screenshotRecorderConfig.getScaleFactorX() * motionEvent.getX(iFindPointerIndex2));
            rRWebInteractionEvent2.setY(screenshotRecorderConfig.getScaleFactorY() * motionEvent.getY(iFindPointerIndex2));
            rRWebInteractionEvent2.setId(0);
            rRWebInteractionEvent2.setPointerId(pointerId);
            rRWebInteractionEvent2.setInteractionType(RRWebInteractionEvent.InteractionType.TouchEnd);
            return d.h(rRWebInteractionEvent2);
        }
        int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
        int iFindPointerIndex3 = motionEvent.findPointerIndex(pointerId2);
        if (iFindPointerIndex3 == -1) {
            return null;
        }
        this.currentPositions.put(Integer.valueOf(pointerId2), new ArrayList<>(10));
        RRWebInteractionEvent rRWebInteractionEvent3 = new RRWebInteractionEvent();
        rRWebInteractionEvent3.setTimestamp(this.dateProvider.getCurrentTimeMillis());
        rRWebInteractionEvent3.setX(screenshotRecorderConfig.getScaleFactorX() * motionEvent.getX(iFindPointerIndex3));
        rRWebInteractionEvent3.setY(screenshotRecorderConfig.getScaleFactorY() * motionEvent.getY(iFindPointerIndex3));
        rRWebInteractionEvent3.setId(0);
        rRWebInteractionEvent3.setPointerId(pointerId2);
        rRWebInteractionEvent3.setInteractionType(RRWebInteractionEvent.InteractionType.TouchStart);
        return d.h(rRWebInteractionEvent3);
    }
}
