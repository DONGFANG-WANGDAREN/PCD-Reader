package J2;

import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import java.io.File;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I2.c f668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f670c = new AtomicBoolean(false);
    public final AtomicBoolean d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Semaphore f671e = new Semaphore(0, true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f672f;
    public Thread g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile e f673h;

    public f(I2.c cVar, b bVar) {
        this.f668a = cVar;
        this.f669b = bVar;
    }

    public final boolean a() {
        return this.g != null && this.f670c.get();
    }

    public final void b() {
        this.f670c.set(true);
        if (this.d.getAndSet(false)) {
            this.f671e.release();
        }
        this.f669b.f655a.Z(I2.d.RECORD);
    }

    public final void c(e eVar, G2.a aVar) {
        String str;
        try {
            if (eVar != null) {
                try {
                    AudioRecord audioRecord = eVar.f666l;
                    if (audioRecord.getRecordingState() == 3) {
                        audioRecord.stop();
                    }
                } catch (Exception e5) {
                    try {
                        this.f669b.a(e5);
                    } catch (Exception e6) {
                        this.f669b.a(e6);
                    }
                }
            }
            if (eVar != null) {
                AudioRecord audioRecord2 = eVar.f666l;
                if (audioRecord2.getRecordingState() == 3) {
                    audioRecord2.stop();
                }
                D2.a aVar2 = eVar.f667m;
                AutomaticGainControl automaticGainControl = aVar2.f233k;
                if (automaticGainControl != null) {
                    automaticGainControl.release();
                }
                AcousticEchoCanceler acousticEchoCanceler = aVar2.f234l;
                if (acousticEchoCanceler != null) {
                    acousticEchoCanceler.release();
                }
                NoiseSuppressor noiseSuppressor = aVar2.f235m;
                if (noiseSuppressor != null) {
                    noiseSuppressor.release();
                }
                audioRecord2.release();
            }
            if (aVar != null) {
                try {
                    aVar.a();
                } catch (Exception e7) {
                    this.f669b.a(e7);
                }
            }
            if (this.f672f && (str = this.f668a.f610a) != null) {
                try {
                    File file = new File(str);
                    if (file.exists()) {
                        file.delete();
                    }
                } catch (SecurityException unused) {
                }
            }
        } finally {
            this.g = null;
            this.f669b.g();
        }
    }

    public final void d() {
        if (a()) {
            this.f670c.set(false);
            this.d.set(false);
            this.f671e.release();
        }
    }
}
