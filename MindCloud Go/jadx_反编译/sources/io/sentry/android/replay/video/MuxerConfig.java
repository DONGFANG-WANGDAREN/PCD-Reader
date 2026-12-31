package io.sentry.android.replay.video;

import K3.f;
import K3.i;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import androidx.compose.runtime.internal.StabilityInferred;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"UseRequiresApi"})
@TargetApi(24)
public final class MuxerConfig {
    public static final int $stable = 8;
    private final int bitRate;
    private final File file;
    private final int frameRate;
    private final String mimeType;
    private int recordingHeight;
    private int recordingWidth;

    public MuxerConfig(File file, int i4, int i5, int i6, int i7, String str) {
        i.e(file, "file");
        i.e(str, "mimeType");
        this.file = file;
        this.recordingWidth = i4;
        this.recordingHeight = i5;
        this.frameRate = i6;
        this.bitRate = i7;
        this.mimeType = str;
    }

    public static /* synthetic */ MuxerConfig copy$default(MuxerConfig muxerConfig, File file, int i4, int i5, int i6, int i7, String str, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            file = muxerConfig.file;
        }
        if ((i8 & 2) != 0) {
            i4 = muxerConfig.recordingWidth;
        }
        if ((i8 & 4) != 0) {
            i5 = muxerConfig.recordingHeight;
        }
        if ((i8 & 8) != 0) {
            i6 = muxerConfig.frameRate;
        }
        if ((i8 & 16) != 0) {
            i7 = muxerConfig.bitRate;
        }
        if ((i8 & 32) != 0) {
            str = muxerConfig.mimeType;
        }
        int i9 = i7;
        String str2 = str;
        return muxerConfig.copy(file, i4, i5, i6, i9, str2);
    }

    public final File component1() {
        return this.file;
    }

    public final int component2() {
        return this.recordingWidth;
    }

    public final int component3() {
        return this.recordingHeight;
    }

    public final int component4() {
        return this.frameRate;
    }

    public final int component5() {
        return this.bitRate;
    }

    public final String component6() {
        return this.mimeType;
    }

    public final MuxerConfig copy(File file, int i4, int i5, int i6, int i7, String str) {
        i.e(file, "file");
        i.e(str, "mimeType");
        return new MuxerConfig(file, i4, i5, i6, i7, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MuxerConfig)) {
            return false;
        }
        MuxerConfig muxerConfig = (MuxerConfig) obj;
        return i.a(this.file, muxerConfig.file) && this.recordingWidth == muxerConfig.recordingWidth && this.recordingHeight == muxerConfig.recordingHeight && this.frameRate == muxerConfig.frameRate && this.bitRate == muxerConfig.bitRate && i.a(this.mimeType, muxerConfig.mimeType);
    }

    public final int getBitRate() {
        return this.bitRate;
    }

    public final File getFile() {
        return this.file;
    }

    public final int getFrameRate() {
        return this.frameRate;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final int getRecordingHeight() {
        return this.recordingHeight;
    }

    public final int getRecordingWidth() {
        return this.recordingWidth;
    }

    public int hashCode() {
        return this.mimeType.hashCode() + ((Integer.hashCode(this.bitRate) + ((Integer.hashCode(this.frameRate) + ((Integer.hashCode(this.recordingHeight) + ((Integer.hashCode(this.recordingWidth) + (this.file.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final void setRecordingHeight(int i4) {
        this.recordingHeight = i4;
    }

    public final void setRecordingWidth(int i4) {
        this.recordingWidth = i4;
    }

    public String toString() {
        return "MuxerConfig(file=" + this.file + ", recordingWidth=" + this.recordingWidth + ", recordingHeight=" + this.recordingHeight + ", frameRate=" + this.frameRate + ", bitRate=" + this.bitRate + ", mimeType=" + this.mimeType + ')';
    }

    public /* synthetic */ MuxerConfig(File file, int i4, int i5, int i6, int i7, String str, int i8, f fVar) {
        this(file, i4, i5, i6, i7, (i8 & 32) != 0 ? "video/avc" : str);
    }
}
