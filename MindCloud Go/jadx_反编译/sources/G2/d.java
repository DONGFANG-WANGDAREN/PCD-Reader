package G2;

import K3.i;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class d extends MediaCodec.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f454a;

    public d(f fVar) {
        this.f454a = fVar;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        i.e(mediaCodec, "codec");
        i.e(codecException, "e");
        this.f454a.d(codecException);
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i4) {
        i.e(mediaCodec, "codec");
        f fVar = this.f454a;
        fVar.f467v = i4;
        fVar.e();
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i4, MediaCodec.BufferInfo bufferInfo) {
        byte[] bArr;
        i.e(mediaCodec, "codec");
        i.e(bufferInfo, "info");
        f fVar = this.f454a;
        try {
            F2.c cVar = fVar.f464r;
            if (cVar != null && bufferInfo.size != 0) {
                if ((bufferInfo.flags & 2) != 0) {
                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i4);
                    if (outputBuffer != null) {
                        outputBuffer.position(bufferInfo.offset);
                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        bArr = new byte[bufferInfo.size];
                        outputBuffer.get(bArr);
                    } else {
                        bArr = null;
                    }
                    cVar.c(bArr);
                    fVar.g();
                } else {
                    ByteBuffer outputBuffer2 = mediaCodec.getOutputBuffer(i4);
                    if (outputBuffer2 != null && fVar.x) {
                        if (cVar.a()) {
                            J2.f fVar2 = fVar.n;
                            byte[] bArrD = cVar.d(outputBuffer2, bufferInfo);
                            fVar2.getClass();
                            i.e(bArrD, "bytes");
                            T2.d dVar = fVar2.f669b.f656b;
                            dVar.getClass();
                            ((Handler) dVar.f2006m).post(new b(3, dVar, bArrD));
                        } else {
                            cVar.g(fVar.f468w, outputBuffer2, bufferInfo);
                        }
                    }
                }
            }
            mediaCodec.releaseOutputBuffer(i4, false);
            if ((bufferInfo.flags & 4) != 0) {
                fVar.f();
            }
        } catch (Exception e5) {
            fVar.d(e5);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        i.e(mediaCodec, "codec");
        i.e(mediaFormat, "format");
        f fVar = this.f454a;
        if (fVar.x) {
            return;
        }
        fVar.y = mediaFormat;
        fVar.g();
    }
}
