package D2;

import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;

/* JADX INFO: loaded from: classes.dex */
public final class a implements AutoCloseable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AutomaticGainControl f233k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AcousticEchoCanceler f234l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public NoiseSuppressor f235m;

    @Override // java.lang.AutoCloseable
    public final void close() {
        AutomaticGainControl automaticGainControl = this.f233k;
        if (automaticGainControl != null) {
            automaticGainControl.release();
        }
        AcousticEchoCanceler acousticEchoCanceler = this.f234l;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
        }
        NoiseSuppressor noiseSuppressor = this.f235m;
        if (noiseSuppressor != null) {
            noiseSuppressor.release();
        }
    }
}
