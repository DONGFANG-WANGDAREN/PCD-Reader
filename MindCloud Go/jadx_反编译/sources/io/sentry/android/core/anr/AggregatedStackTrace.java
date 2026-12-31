package io.sentry.android.core.anr;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class AggregatedStackTrace {
    int count = 1;
    final int depth;
    private long endTimeMs;
    final float quality;
    private final StackTraceElement[] stack;
    private final int stackEndIdx;
    private final int stackStartIdx;
    private long startTimeMs;

    public AggregatedStackTrace(StackTraceElement[] stackTraceElementArr, int i4, int i5, long j4, float f3) {
        this.stack = stackTraceElementArr;
        this.stackStartIdx = i4;
        this.stackEndIdx = i5;
        this.depth = (i5 - i4) + 1;
        this.startTimeMs = j4;
        this.endTimeMs = j4;
        this.quality = f3;
    }

    public void addOccurrence(long j4) {
        this.startTimeMs = Math.min(this.startTimeMs, j4);
        this.endTimeMs = Math.max(this.endTimeMs, j4);
        this.count++;
    }

    public StackTraceElement[] getStack() {
        return (StackTraceElement[]) Arrays.copyOfRange(this.stack, this.stackStartIdx, this.stackEndIdx + 1);
    }
}
