package G2;

import K3.i;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class g implements a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MediaFormat f470k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final J2.f f471l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f472m;
    public final MediaCodec.BufferInfo n = new MediaCodec.BufferInfo();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f473o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final F2.c f474p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f475q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f476r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f477s;

    public g(I2.c cVar, d4.a aVar, MediaFormat mediaFormat, J2.f fVar) {
        this.f470k = mediaFormat;
        this.f471l = fVar;
        this.f474p = aVar.i(mediaFormat, cVar.f610a);
        this.f475q = mediaFormat.getInteger("x-frame-size-in-bytes");
        this.f476r = mediaFormat.getInteger("sample-rate");
    }

    @Override // G2.a
    public final void a() {
        if (this.f472m) {
            this.f472m = false;
            this.f474p.release();
        }
    }

    @Override // G2.a
    public final void b(byte[] bArr) {
        if (this.f472m) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int iRemaining = byteBufferWrap.remaining() / this.f475q;
            int iPosition = byteBufferWrap.position();
            MediaCodec.BufferInfo bufferInfo = this.n;
            bufferInfo.offset = iPosition;
            bufferInfo.size = byteBufferWrap.limit();
            bufferInfo.presentationTimeUs = (this.f477s * 1000000) / ((long) this.f476r);
            F2.c cVar = this.f474p;
            if (cVar.a()) {
                byte[] bArrD = cVar.d(byteBufferWrap, bufferInfo);
                i.e(bArrD, "bytes");
                T2.d dVar = this.f471l.f669b.f656b;
                dVar.getClass();
                ((Handler) dVar.f2006m).post(new b(3, dVar, bArrD));
            } else {
                cVar.g(this.f473o, byteBufferWrap, bufferInfo);
            }
            this.f477s += (long) iRemaining;
        }
    }

    @Override // G2.a
    public final void c() {
        if (this.f472m) {
            return;
        }
        MediaFormat mediaFormat = this.f470k;
        F2.c cVar = this.f474p;
        this.f473o = cVar.f(mediaFormat);
        cVar.start();
        this.f472m = true;
    }
}
