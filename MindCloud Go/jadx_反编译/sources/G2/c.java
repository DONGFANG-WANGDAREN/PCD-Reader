package G2;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f452k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f453l;

    public /* synthetic */ c(f fVar, int i4) {
        this.f452k = i4;
        this.f453l = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f452k) {
            case 0:
                f fVar = this.f453l;
                MediaFormat mediaFormat = fVar.f460m;
                fVar.f466t = (16 / 8.0f) * mediaFormat.getInteger("sample-rate") * mediaFormat.getInteger("channel-count") * 1.0E-6f;
                MediaCodec mediaCodec = null;
                try {
                    MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(fVar.f461o);
                    try {
                        mediaCodecCreateByCodecName.setCallback(new d(fVar), new Handler(fVar.getLooper()));
                        mediaCodecCreateByCodecName.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
                        mediaCodecCreateByCodecName.start();
                        F2.c cVarI = fVar.f459l.i(mediaFormat, fVar.f458k.f610a);
                        fVar.f463q = mediaCodecCreateByCodecName;
                        fVar.f464r = cVarI;
                    } catch (Exception e5) {
                        e = e5;
                        mediaCodec = mediaCodecCreateByCodecName;
                        if (mediaCodec != null) {
                            mediaCodec.release();
                        }
                        fVar.d(e);
                        return;
                    }
                } catch (Exception e6) {
                    e = e6;
                }
                break;
            default:
                f fVar2 = this.f453l;
                if (fVar2.f467v >= 0) {
                    fVar2.e();
                }
                break;
        }
    }
}
