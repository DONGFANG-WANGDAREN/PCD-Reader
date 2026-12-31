package io.sentry.android.replay;

import K3.i;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class GeneratedVideo {
    public static final int $stable = 8;
    private final long duration;
    private final int frameCount;
    private final File video;

    public GeneratedVideo(File file, int i4, long j4) {
        i.e(file, RRWebVideoEvent.EVENT_TAG);
        this.video = file;
        this.frameCount = i4;
        this.duration = j4;
    }

    public static /* synthetic */ GeneratedVideo copy$default(GeneratedVideo generatedVideo, File file, int i4, long j4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            file = generatedVideo.video;
        }
        if ((i5 & 2) != 0) {
            i4 = generatedVideo.frameCount;
        }
        if ((i5 & 4) != 0) {
            j4 = generatedVideo.duration;
        }
        return generatedVideo.copy(file, i4, j4);
    }

    public final File component1() {
        return this.video;
    }

    public final int component2() {
        return this.frameCount;
    }

    public final long component3() {
        return this.duration;
    }

    public final GeneratedVideo copy(File file, int i4, long j4) {
        i.e(file, RRWebVideoEvent.EVENT_TAG);
        return new GeneratedVideo(file, i4, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneratedVideo)) {
            return false;
        }
        GeneratedVideo generatedVideo = (GeneratedVideo) obj;
        return i.a(this.video, generatedVideo.video) && this.frameCount == generatedVideo.frameCount && this.duration == generatedVideo.duration;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getFrameCount() {
        return this.frameCount;
    }

    public final File getVideo() {
        return this.video;
    }

    public int hashCode() {
        return Long.hashCode(this.duration) + ((Integer.hashCode(this.frameCount) + (this.video.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "GeneratedVideo(video=" + this.video + ", frameCount=" + this.frameCount + ", duration=" + this.duration + ')';
    }
}
