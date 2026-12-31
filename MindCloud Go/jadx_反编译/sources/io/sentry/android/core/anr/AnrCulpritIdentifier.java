package io.sentry.android.core.anr;

import B.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AnrCulpritIdentifier {
    private static final List<String> systemAndFrameworkPackages;

    public static final class StackTraceKey {
        private final int endIdx;
        private final int hashCode = computeHashCode();
        private final StackTraceElement[] stack;
        private final int startIdx;

        public StackTraceKey(StackTraceElement[] stackTraceElementArr, int i4, int i5) {
            this.stack = stackTraceElementArr;
            this.startIdx = i4;
            this.endIdx = i5;
        }

        private int computeHashCode() {
            int iHashCode = 1;
            for (int i4 = this.startIdx; i4 <= this.endIdx; i4++) {
                iHashCode = (iHashCode * 31) + this.stack[i4].hashCode();
            }
            return iHashCode;
        }

        public boolean equals(Object obj) {
            int i4;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StackTraceKey)) {
                return false;
            }
            StackTraceKey stackTraceKey = (StackTraceKey) obj;
            if (this.hashCode != stackTraceKey.hashCode || (i4 = (this.endIdx - this.startIdx) + 1) != (stackTraceKey.endIdx - stackTraceKey.startIdx) + 1) {
                return false;
            }
            for (int i5 = 0; i5 < i4; i5++) {
                if (!this.stack[this.startIdx + i5].equals(stackTraceKey.stack[stackTraceKey.startIdx + i5])) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            return this.hashCode;
        }
    }

    static {
        ArrayList arrayList = new ArrayList(11);
        systemAndFrameworkPackages = arrayList;
        arrayList.add("java.lang");
        arrayList.add("java.util");
        arrayList.add("android.app");
        arrayList.add("android.os.Handler");
        arrayList.add("android.os.Looper");
        arrayList.add("android.view");
        arrayList.add("android.widget");
        arrayList.add("com.android.internal");
        arrayList.add("com.google.android");
        arrayList.add("kotlin");
        arrayList.add("kotlinx.coroutines");
    }

    public static AggregatedStackTrace identify(List<AnrStackTrace> list) {
        if (list.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        for (AnrStackTrace anrStackTrace : list) {
            StackTraceElement[] stackTraceElementArr = anrStackTrace.stack;
            if (stackTraceElementArr.length >= 2) {
                int i4 = 0;
                for (int length = stackTraceElementArr.length - 1; length >= 0; length--) {
                    if (!isSystemFrame(anrStackTrace.stack[length].getClassName())) {
                        i4++;
                    }
                    StackTraceElement[] stackTraceElementArr2 = anrStackTrace.stack;
                    float length2 = i4 / (stackTraceElementArr2.length - length);
                    StackTraceKey stackTraceKey = new StackTraceKey(stackTraceElementArr2, length, stackTraceElementArr2.length - 1);
                    AggregatedStackTrace aggregatedStackTrace = (AggregatedStackTrace) map.get(stackTraceKey);
                    if (aggregatedStackTrace == null) {
                        StackTraceElement[] stackTraceElementArr3 = anrStackTrace.stack;
                        map.put(stackTraceKey, new AggregatedStackTrace(stackTraceElementArr3, length, stackTraceElementArr3.length - 1, anrStackTrace.timestampMs, length2));
                    } else {
                        aggregatedStackTrace.addOccurrence(anrStackTrace.timestampMs);
                    }
                }
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return (AggregatedStackTrace) Collections.max(map.values(), new c(6));
    }

    public static boolean isSystemFrame(String str) {
        Iterator<String> it = systemAndFrameworkPackages.iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$identify$0(AggregatedStackTrace aggregatedStackTrace, AggregatedStackTrace aggregatedStackTrace2) {
        return Float.compare((aggregatedStackTrace.quality + 1.0f) * aggregatedStackTrace.count * aggregatedStackTrace.depth, (aggregatedStackTrace2.quality + 1.0f) * aggregatedStackTrace2.count * aggregatedStackTrace2.depth);
    }
}
