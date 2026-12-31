package E;

import android.content.Context;
import android.media.MediaRecorder;
import android.media.metrics.TrackChangeEvent;

/* JADX INFO: renamed from: E.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0003d {
    public static /* synthetic */ MediaRecorder d(Context context) {
        return new MediaRecorder(context);
    }

    public static /* synthetic */ TrackChangeEvent.Builder e(int i4) {
        return new TrackChangeEvent.Builder(i4);
    }
}
