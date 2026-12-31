package io.sentry.android.replay;

import K3.f;
import K3.i;
import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.SentryReplayOptions;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class ScreenshotRecorderConfig {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final int bitRate;
    private final int frameRate;
    private final int recordingHeight;
    private final int recordingWidth;
    private final float scaleFactorX;
    private final float scaleFactorY;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final int adjustToBlockSize(int i4) {
            int i5 = i4 % 16;
            return i5 <= 8 ? Math.max(16, i4 - i5) : (16 - i5) + i4;
        }

        public final ScreenshotRecorderConfig fromSize(Context context, SentryReplayOptions sentryReplayOptions, int i4, int i5) {
            i.e(context, "context");
            i.e(sentryReplayOptions, "sessionReplay");
            float f3 = i5;
            Integer numValueOf = Integer.valueOf(adjustToBlockSize(k2.a.G((f3 / context.getResources().getDisplayMetrics().density) * sentryReplayOptions.getQuality().sizeScale)));
            float f5 = i4;
            Integer numValueOf2 = Integer.valueOf(adjustToBlockSize(k2.a.G((f5 / context.getResources().getDisplayMetrics().density) * sentryReplayOptions.getQuality().sizeScale)));
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            return new ScreenshotRecorderConfig(iIntValue2, iIntValue, iIntValue2 / f5, iIntValue / f3, sentryReplayOptions.getFrameRate(), sentryReplayOptions.getQuality().bitRate);
        }

        private Companion() {
        }
    }

    public ScreenshotRecorderConfig(int i4, int i5, float f3, float f5, int i6, int i7) {
        this.recordingWidth = i4;
        this.recordingHeight = i5;
        this.scaleFactorX = f3;
        this.scaleFactorY = f5;
        this.frameRate = i6;
        this.bitRate = i7;
    }

    public static /* synthetic */ ScreenshotRecorderConfig copy$default(ScreenshotRecorderConfig screenshotRecorderConfig, int i4, int i5, float f3, float f5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i4 = screenshotRecorderConfig.recordingWidth;
        }
        if ((i8 & 2) != 0) {
            i5 = screenshotRecorderConfig.recordingHeight;
        }
        if ((i8 & 4) != 0) {
            f3 = screenshotRecorderConfig.scaleFactorX;
        }
        if ((i8 & 8) != 0) {
            f5 = screenshotRecorderConfig.scaleFactorY;
        }
        if ((i8 & 16) != 0) {
            i6 = screenshotRecorderConfig.frameRate;
        }
        if ((i8 & 32) != 0) {
            i7 = screenshotRecorderConfig.bitRate;
        }
        int i9 = i6;
        int i10 = i7;
        return screenshotRecorderConfig.copy(i4, i5, f3, f5, i9, i10);
    }

    public final int component1() {
        return this.recordingWidth;
    }

    public final int component2() {
        return this.recordingHeight;
    }

    public final float component3() {
        return this.scaleFactorX;
    }

    public final float component4() {
        return this.scaleFactorY;
    }

    public final int component5() {
        return this.frameRate;
    }

    public final int component6() {
        return this.bitRate;
    }

    public final ScreenshotRecorderConfig copy(int i4, int i5, float f3, float f5, int i6, int i7) {
        return new ScreenshotRecorderConfig(i4, i5, f3, f5, i6, i7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenshotRecorderConfig)) {
            return false;
        }
        ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) obj;
        return this.recordingWidth == screenshotRecorderConfig.recordingWidth && this.recordingHeight == screenshotRecorderConfig.recordingHeight && Float.compare(this.scaleFactorX, screenshotRecorderConfig.scaleFactorX) == 0 && Float.compare(this.scaleFactorY, screenshotRecorderConfig.scaleFactorY) == 0 && this.frameRate == screenshotRecorderConfig.frameRate && this.bitRate == screenshotRecorderConfig.bitRate;
    }

    public final int getBitRate() {
        return this.bitRate;
    }

    public final int getFrameRate() {
        return this.frameRate;
    }

    public final int getRecordingHeight() {
        return this.recordingHeight;
    }

    public final int getRecordingWidth() {
        return this.recordingWidth;
    }

    public final float getScaleFactorX() {
        return this.scaleFactorX;
    }

    public final float getScaleFactorY() {
        return this.scaleFactorY;
    }

    public int hashCode() {
        return Integer.hashCode(this.bitRate) + ((Integer.hashCode(this.frameRate) + ((Float.hashCode(this.scaleFactorY) + ((Float.hashCode(this.scaleFactorX) + ((Integer.hashCode(this.recordingHeight) + (Integer.hashCode(this.recordingWidth) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "ScreenshotRecorderConfig(recordingWidth=" + this.recordingWidth + ", recordingHeight=" + this.recordingHeight + ", scaleFactorX=" + this.scaleFactorX + ", scaleFactorY=" + this.scaleFactorY + ", frameRate=" + this.frameRate + ", bitRate=" + this.bitRate + ')';
    }

    public ScreenshotRecorderConfig(float f3, float f5) {
        this(0, 0, f3, f5, 0, 0);
    }
}
