package F2;

import K3.i;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f419c;
    public MediaMuxer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f421f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f422h;

    public d(int i4, String str, boolean z4) {
        i.e(str, "path");
        this.f417a = str;
        this.f418b = z4;
        this.f419c = i4;
    }

    @Override // F2.c
    public final void c(byte[] bArr) {
        if (this.f418b) {
            this.g = true;
            this.f422h = bArr;
        }
    }

    @Override // F2.c
    public final boolean e(MediaFormat mediaFormat) {
        i.e(mediaFormat, "format");
        return !this.f418b || mediaFormat.containsKey("csd-0") || this.g;
    }

    @Override // F2.c
    public final int f(MediaFormat mediaFormat) {
        byte[] bArr;
        i.e(mediaFormat, "mediaFormat");
        if (this.f420e || this.f421f) {
            return -1;
        }
        if (this.d == null) {
            this.d = new MediaMuxer(this.f417a, this.f419c);
        }
        if (this.f418b && !mediaFormat.containsKey("csd-0") && (bArr = this.f422h) != null) {
            mediaFormat.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
        }
        MediaMuxer mediaMuxer = this.d;
        i.b(mediaMuxer);
        return mediaMuxer.addTrack(mediaFormat);
    }

    @Override // F2.c
    public final void g(int i4, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        MediaMuxer mediaMuxer;
        i.e(bufferInfo, "bufferInfo");
        if (!this.f420e || this.f421f || (mediaMuxer = this.d) == null) {
            return;
        }
        mediaMuxer.writeSampleData(i4, byteBuffer, bufferInfo);
    }

    @Override // F2.c
    public final void release() {
        if (this.f420e && !this.f421f) {
            this.f420e = false;
            this.f421f = true;
            MediaMuxer mediaMuxer = this.d;
            if (mediaMuxer != null) {
                mediaMuxer.stop();
            }
        }
        MediaMuxer mediaMuxer2 = this.d;
        if (mediaMuxer2 != null) {
            mediaMuxer2.release();
        }
        this.d = null;
    }

    @Override // F2.c
    public final void start() {
        if (this.f420e || this.f421f) {
            return;
        }
        this.f420e = true;
        MediaMuxer mediaMuxer = this.d;
        if (mediaMuxer != null) {
            mediaMuxer.start();
        }
    }
}
