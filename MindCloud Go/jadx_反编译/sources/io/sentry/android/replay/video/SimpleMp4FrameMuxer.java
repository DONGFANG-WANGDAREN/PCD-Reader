package io.sentry.android.replay.video;

import K3.i;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import androidx.compose.runtime.internal.StabilityInferred;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class SimpleMp4FrameMuxer implements SimpleFrameMuxer {
    public static final int $stable = 8;
    private long finalVideoTime;
    private final long frameDurationUsec;
    private final MediaMuxer muxer;
    private boolean started;
    private int videoFrames;
    private int videoTrackIndex;

    public SimpleMp4FrameMuxer(String str, float f3) {
        i.e(str, "path");
        this.frameDurationUsec = (long) (TimeUnit.SECONDS.toMicros(1L) / f3);
        this.muxer = new MediaMuxer(str, 0);
    }

    @Override // io.sentry.android.replay.video.SimpleFrameMuxer
    public long getVideoTime() {
        if (this.videoFrames == 0) {
            return 0L;
        }
        return TimeUnit.MILLISECONDS.convert(this.finalVideoTime + this.frameDurationUsec, TimeUnit.MICROSECONDS);
    }

    @Override // io.sentry.android.replay.video.SimpleFrameMuxer
    public boolean isStarted() {
        return this.started;
    }

    @Override // io.sentry.android.replay.video.SimpleFrameMuxer
    public void muxVideoFrame(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        i.e(byteBuffer, "encodedData");
        i.e(bufferInfo, "bufferInfo");
        long j4 = this.frameDurationUsec;
        int i4 = this.videoFrames;
        this.videoFrames = i4 + 1;
        long j5 = j4 * ((long) i4);
        this.finalVideoTime = j5;
        bufferInfo.presentationTimeUs = j5;
        this.muxer.writeSampleData(this.videoTrackIndex, byteBuffer, bufferInfo);
    }

    @Override // io.sentry.android.replay.video.SimpleFrameMuxer
    public void release() {
        this.muxer.stop();
        this.muxer.release();
    }

    @Override // io.sentry.android.replay.video.SimpleFrameMuxer
    public void start(MediaFormat mediaFormat) {
        i.e(mediaFormat, "videoFormat");
        this.videoTrackIndex = this.muxer.addTrack(mediaFormat);
        this.muxer.start();
        this.started = true;
    }
}
