package J2;

import A2.j;
import K3.i;
import android.media.AudioDeviceInfo;
import android.media.AudioRecord;
import android.media.MediaFormat;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p100x3.o;

/* JADX INFO: loaded from: classes.dex */
public final class e implements AutoCloseable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final short[] f665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AudioRecord f666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final D2.a f667m;
    public double n;

    public e(I2.c cVar, MediaFormat mediaFormat) throws Exception {
        int iIntValue;
        AudioDeviceInfo audioDeviceInfo = cVar.f613e;
        i.e(mediaFormat, "mediaFormat");
        int integer = mediaFormat.getInteger("sample-rate");
        int i4 = mediaFormat.getInteger("channel-count") == 1 ? 16 : 12;
        Integer num = cVar.f621o;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            int minBufferSize = AudioRecord.getMinBufferSize(integer, i4, 2);
            if (minBufferSize == -2 || minBufferSize == -1) {
                throw new Exception("Recording config is not supported by the hardware, or an invalid config was provided.");
            }
            iIntValue = minBufferSize * 2;
        }
        int i5 = iIntValue;
        this.f665k = new short[i5 / 2];
        try {
            AudioRecord audioRecord = new AudioRecord(cVar.f619l, mediaFormat.getInteger("sample-rate"), mediaFormat.getInteger("channel-count") == 1 ? 16 : 12, 2, i5);
            if (audioRecord.getState() != 1) {
                audioRecord.release();
                throw new Exception("PCM reader failed to initialize.");
            }
            if (audioDeviceInfo != null && !audioRecord.setPreferredDevice(audioDeviceInfo)) {
                Log.w("e", "Unable to set device: " + ((Object) audioDeviceInfo.getProductName()));
            }
            this.f666l = audioRecord;
            int audioSessionId = audioRecord.getAudioSessionId();
            D2.a aVar = new D2.a();
            boolean z4 = cVar.f615h;
            boolean z5 = cVar.g;
            boolean z6 = cVar.f614f;
            if (AutomaticGainControl.isAvailable()) {
                AutomaticGainControl automaticGainControlCreate = AutomaticGainControl.create(audioSessionId);
                aVar.f233k = automaticGainControlCreate;
                if (automaticGainControlCreate != null) {
                    automaticGainControlCreate.setEnabled(z6);
                }
            } else if (z6) {
                Log.d("a", "Auto gain effect is not available.");
            }
            if (AcousticEchoCanceler.isAvailable()) {
                AcousticEchoCanceler acousticEchoCancelerCreate = AcousticEchoCanceler.create(audioSessionId);
                aVar.f234l = acousticEchoCancelerCreate;
                if (acousticEchoCancelerCreate != null) {
                    acousticEchoCancelerCreate.setEnabled(z5);
                }
            } else if (z5) {
                Log.d("a", "Echo canceler effect is not available.");
            }
            if (NoiseSuppressor.isAvailable()) {
                NoiseSuppressor noiseSuppressorCreate = NoiseSuppressor.create(audioSessionId);
                aVar.f235m = noiseSuppressorCreate;
                if (noiseSuppressorCreate != null) {
                    noiseSuppressorCreate.setEnabled(z4);
                }
            } else if (z4) {
                Log.d("a", "Noise suppressor effect is not available.");
            }
            this.f667m = aVar;
            this.n = -160.0d;
        } catch (IllegalArgumentException e5) {
            throw new Exception("Unable to instantiate PCM reader.", e5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v6, types: [x3.o] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Iterable] */
    public final byte[] a() throws Exception {
        double dLog10;
        String strI;
        short[] sArr = this.f665k;
        int i4 = this.f666l.read(sArr, 0, sArr.length);
        if (i4 < 0) {
            if (i4 == -6) {
                strI = "ERROR_DEAD_OBJECT: Object no longer valid, needs recreation";
            } else if (i4 == -3) {
                strI = "ERROR_INVALID_OPERATION: Failure due to improper method use";
            } else if (i4 != -2) {
                strI = i4 != -1 ? j.i(i4, "Unknown error code: ") : "ERROR: Generic operation failure";
            } else {
                strI = "ERROR_BAD_VALUE: Invalid value used";
            }
            throw new Exception(j.k("Error when reading audio data: ", strI));
        }
        if (i4 > 0) {
            i.e(sArr, "<this>");
            if (i4 < 0) {
                throw new IllegalArgumentException(j.j("Requested element count ", i4, " is less than zero.").toString());
            }
            ?? arrayList = o.f9257k;
            if (i4 != 0) {
                if (i4 >= sArr.length) {
                    int length = sArr.length;
                    if (length != 0) {
                        if (length != 1) {
                            arrayList = new ArrayList(sArr.length);
                            for (short s4 : sArr) {
                                arrayList.add(Short.valueOf(s4));
                            }
                        } else {
                            arrayList = p092v3.d.h(Short.valueOf(sArr[0]));
                        }
                    }
                } else if (i4 == 1) {
                    arrayList = p092v3.d.h(Short.valueOf(sArr[0]));
                } else {
                    arrayList = new ArrayList(i4);
                    int i5 = 0;
                    for (short s5 : sArr) {
                        arrayList.add(Short.valueOf(s5));
                        i5++;
                        if (i5 == i4) {
                            break;
                        }
                    }
                }
            }
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            int iAbs = Math.abs((int) ((Number) it.next()).shortValue());
            while (it.hasNext()) {
                int iAbs2 = Math.abs((int) ((Number) it.next()).shortValue());
                if (iAbs < iAbs2) {
                    iAbs = iAbs2;
                }
            }
            if (iAbs == 0) {
                dLog10 = -160.0d;
            } else {
                dLog10 = Math.log10(((double) iAbs) / 32767.0d) * ((double) 20);
                if (0.0d <= dLog10) {
                    dLog10 = 0.0d;
                }
            }
            this.n = dLog10;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i4 * 2).order(ByteOrder.LITTLE_ENDIAN);
        for (int i6 = 0; i6 < i4; i6++) {
            byteBufferOrder.putShort(sArr[i6]);
        }
        byte[] bArrArray = byteBufferOrder.array();
        i.d(bArrArray, "array(...)");
        return bArrArray;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        AudioRecord audioRecord = this.f666l;
        if (audioRecord.getRecordingState() == 3) {
            audioRecord.stop();
        }
        D2.a aVar = this.f667m;
        AutomaticGainControl automaticGainControl = aVar.f233k;
        if (automaticGainControl != null) {
            automaticGainControl.release();
        }
        AcousticEchoCanceler acousticEchoCanceler = aVar.f234l;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
        }
        NoiseSuppressor noiseSuppressor = aVar.f235m;
        if (noiseSuppressor != null) {
            noiseSuppressor.release();
        }
        audioRecord.release();
    }
}
