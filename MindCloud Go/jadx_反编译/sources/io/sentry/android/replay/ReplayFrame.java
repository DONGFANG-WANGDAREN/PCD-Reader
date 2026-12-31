package io.sentry.android.replay;

import K3.f;
import K3.i;
import androidx.compose.runtime.internal.StabilityInferred;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class ReplayFrame {
    public static final int $stable = 8;
    private final String screen;
    private final File screenshot;
    private final long timestamp;

    public ReplayFrame(File file, long j4, String str) {
        i.e(file, "screenshot");
        this.screenshot = file;
        this.timestamp = j4;
        this.screen = str;
    }

    public static /* synthetic */ ReplayFrame copy$default(ReplayFrame replayFrame, File file, long j4, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            file = replayFrame.screenshot;
        }
        if ((i4 & 2) != 0) {
            j4 = replayFrame.timestamp;
        }
        if ((i4 & 4) != 0) {
            str = replayFrame.screen;
        }
        return replayFrame.copy(file, j4, str);
    }

    public final File component1() {
        return this.screenshot;
    }

    public final long component2() {
        return this.timestamp;
    }

    public final String component3() {
        return this.screen;
    }

    public final ReplayFrame copy(File file, long j4, String str) {
        i.e(file, "screenshot");
        return new ReplayFrame(file, j4, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReplayFrame)) {
            return false;
        }
        ReplayFrame replayFrame = (ReplayFrame) obj;
        return i.a(this.screenshot, replayFrame.screenshot) && this.timestamp == replayFrame.timestamp && i.a(this.screen, replayFrame.screen);
    }

    public final String getScreen() {
        return this.screen;
    }

    public final File getScreenshot() {
        return this.screenshot;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = (Long.hashCode(this.timestamp) + (this.screenshot.hashCode() * 31)) * 31;
        String str = this.screen;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ReplayFrame(screenshot=" + this.screenshot + ", timestamp=" + this.timestamp + ", screen=" + this.screen + ')';
    }

    public /* synthetic */ ReplayFrame(File file, long j4, String str, int i4, f fVar) {
        this(file, j4, (i4 & 4) != 0 ? null : str);
    }
}
