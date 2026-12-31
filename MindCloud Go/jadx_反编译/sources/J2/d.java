package J2;

import C1.i;
import E.AbstractC0003d;
import T3.h;
import android.content.Context;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f662c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MediaRecorder f663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f664f;
    public I2.c g;

    public d(Context context, i iVar) {
        K3.i.e(context, "context");
        K3.i.e(iVar, "recorderStateStreamHandler");
        this.f660a = context;
        this.f661b = iVar;
        this.f664f = -160.0d;
    }

    public final void a() {
        MediaRecorder mediaRecorder = this.f663e;
        if (mediaRecorder != null) {
            try {
                if (this.f662c || this.d) {
                    mediaRecorder.stop();
                }
            } catch (RuntimeException unused) {
            } finally {
                MediaRecorder mediaRecorder2 = this.f663e;
                K3.i.b(mediaRecorder2);
                mediaRecorder2.reset();
                MediaRecorder mediaRecorder3 = this.f663e;
                K3.i.b(mediaRecorder3);
                mediaRecorder3.release();
                this.f663e = null;
            }
        }
        g(I2.d.STOP);
        this.f664f = -160.0d;
    }

    @Override // J2.c
    public final void b() {
        a();
    }

    @Override // J2.c
    public final List c() {
        double dLog10 = -160.0d;
        if (this.f662c) {
            MediaRecorder mediaRecorder = this.f663e;
            K3.i.b(mediaRecorder);
            int maxAmplitude = mediaRecorder.getMaxAmplitude();
            dLog10 = maxAmplitude != 0 ? ((double) 20) * Math.log10(((double) maxAmplitude) / 32768.0d) : -160.0d;
            if (dLog10 > this.f664f) {
                this.f664f = dLog10;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Double.valueOf(dLog10));
        arrayList.add(Double.valueOf(this.f664f));
        return arrayList;
    }

    @Override // J2.c
    public final void cancel() {
        a();
        I2.c cVar = this.g;
        String str = cVar != null ? cVar.f610a : null;
        if (str == null) {
            return;
        }
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        } catch (SecurityException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // J2.c
    public final void d(I2.c cVar) throws Exception {
        int i4;
        I2.a aVar = cVar.f624r;
        a();
        int i5 = Build.VERSION.SDK_INT;
        MediaRecorder mediaRecorder = i5 < 31 ? new MediaRecorder() : AbstractC0003d.d(this.f660a);
        mediaRecorder.setAudioSource(cVar.f619l);
        mediaRecorder.setAudioEncodingBitRate(cVar.f611b);
        mediaRecorder.setAudioSamplingRate(cVar.f612c);
        int i6 = cVar.d;
        int i7 = 1;
        if (1 >= i6) {
            i6 = 1;
        }
        if (2 <= i6) {
            i6 = 2;
        }
        mediaRecorder.setAudioChannels(i6);
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            i4 = 2;
        } else if (iOrdinal == 3 || iOrdinal == 4) {
            i4 = 1;
        } else if (iOrdinal != 7) {
            i4 = 0;
        } else if (i5 >= 29) {
            i4 = 11;
        } else {
            i4 = 2;
        }
        mediaRecorder.setOutputFormat(i4);
        int iOrdinal2 = aVar.ordinal();
        if (iOrdinal2 == 0) {
            i7 = 3;
        } else if (iOrdinal2 == 1) {
            i7 = 5;
        } else if (iOrdinal2 == 2) {
            i7 = 4;
        } else if (iOrdinal2 != 3) {
            if (iOrdinal2 == 4) {
                i7 = 2;
            } else if (iOrdinal2 == 7 && i5 >= 29) {
                i7 = 7;
            } else {
                Log.d("MediaRecorder", "Falling back to AAC LC");
                i7 = 3;
            }
        }
        mediaRecorder.setAudioEncoder(i7);
        mediaRecorder.setOutputFile(cVar.f610a);
        try {
            mediaRecorder.prepare();
            mediaRecorder.start();
            this.g = cVar;
            this.f663e = mediaRecorder;
            g(I2.d.RECORD);
        } catch (IOException e5) {
            mediaRecorder.release();
            throw new Exception(e5);
        } catch (IllegalStateException e6) {
            mediaRecorder.release();
            throw new Exception(e6);
        }
    }

    @Override // J2.c
    public final boolean e() {
        return this.d;
    }

    @Override // J2.c
    public final void f(Function1 function1) {
        a();
        I2.c cVar = this.g;
        function1.invoke(cVar != null ? cVar.f610a : null);
    }

    public final void g(I2.d dVar) {
        int iOrdinal = dVar.ordinal();
        i iVar = this.f661b;
        if (iOrdinal == 0) {
            this.f662c = true;
            this.d = true;
            iVar.Z(I2.d.PAUSE);
        } else if (iOrdinal == 1) {
            this.f662c = true;
            this.d = false;
            iVar.Z(I2.d.RECORD);
        } else {
            if (iOrdinal != 2) {
                throw new Q1.a();
            }
            this.f662c = false;
            this.d = false;
            iVar.Z(I2.d.STOP);
        }
    }

    @Override // J2.c
    public final boolean isRecording() {
        return this.f662c;
    }

    @Override // J2.c
    public final void pause() {
        MediaRecorder mediaRecorder = this.f663e;
        if (mediaRecorder != null) {
            try {
                if (this.f662c) {
                    mediaRecorder.pause();
                    g(I2.d.PAUSE);
                }
            } catch (IllegalStateException e5) {
                Log.d("MediaRecorder", h.Q("\n                        Did you call pause() before before start() or after stop()?\n                        " + e5.getMessage() + "\n                        "));
            }
        }
    }

    @Override // J2.c
    public final void resume() {
        MediaRecorder mediaRecorder = this.f663e;
        if (mediaRecorder != null) {
            try {
                if (this.d) {
                    mediaRecorder.resume();
                    g(I2.d.RECORD);
                }
            } catch (IllegalStateException e5) {
                Log.d("MediaRecorder", h.Q("\n                        Did you call resume() before before start() or after stop()?\n                        " + e5.getMessage() + "\n                        "));
            }
        }
    }
}
