package F2;

import A2.j;
import K3.i;
import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f409c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f410e;
    public final int[] d = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f411f = -1;

    public a(int i4, int i5, int i6) {
        this.f407a = i4;
        this.f408b = i5;
        this.f409c = i6;
    }

    @Override // F2.c
    public final boolean a() {
        return true;
    }

    @Override // F2.c
    public final byte[] d(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        i.e(bufferInfo, "bufferInfo");
        int iRemaining = byteBuffer.remaining();
        int i4 = iRemaining + 7;
        int[] iArr = this.d;
        int length = iArr.length;
        int i5 = 0;
        while (i5 < length) {
            if (this.f407a == iArr[i5]) {
                int i6 = ((this.f409c - 1) << 6) + (i5 << 2);
                int i7 = this.f408b;
                byte[] bArr = {-1, -7, (byte) (i6 + (i7 >> 2)), (byte) (((i7 & 3) << 6) + (i4 >> 11)), (byte) ((i4 & 2047) >> 3), (byte) (((i4 & 7) << 5) + 31), -4};
                byte[] bArr2 = new byte[iRemaining];
                byteBuffer.get(bArr2, 0, iRemaining);
                byte[] bArrCopyOf = Arrays.copyOf(bArr, i4);
                System.arraycopy(bArr2, 0, bArrCopyOf, 7, iRemaining);
                i.b(bArrCopyOf);
                return bArrCopyOf;
            }
            i5++;
        }
        i5 = -1;
        int i8 = ((this.f409c - 1) << 6) + (i5 << 2);
        int i9 = this.f408b;
        byte[] bArr3 = {-1, -7, (byte) (i8 + (i9 >> 2)), (byte) (((i9 & 3) << 6) + (i4 >> 11)), (byte) ((i4 & 2047) >> 3), (byte) (((i4 & 7) << 5) + 31), -4};
        byte[] bArr4 = new byte[iRemaining];
        byteBuffer.get(bArr4, 0, iRemaining);
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr3, i4);
        System.arraycopy(bArr4, 0, bArrCopyOf2, 7, iRemaining);
        i.b(bArrCopyOf2);
        return bArrCopyOf2;
    }

    @Override // F2.c
    public final int f(MediaFormat mediaFormat) {
        i.e(mediaFormat, "mediaFormat");
        if (this.f410e) {
            throw new IllegalStateException("Container already started");
        }
        if (this.f411f >= 0) {
            throw new IllegalStateException("Track already added");
        }
        this.f411f = 0;
        return 0;
    }

    @Override // F2.c
    public final void g(int i4, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        i.e(bufferInfo, "bufferInfo");
        if (!this.f410e) {
            throw new IllegalStateException("Container not started");
        }
        int i5 = this.f411f;
        if (i5 < 0) {
            throw new IllegalStateException("No track has been added");
        }
        if (i5 != i4) {
            throw new IllegalStateException(j.i(i4, "Invalid track: "));
        }
    }

    @Override // F2.c
    public final void release() {
        boolean z4 = this.f410e;
        if (z4) {
            if (!z4) {
                throw new IllegalStateException("Container not started");
            }
            this.f410e = false;
        }
    }

    @Override // F2.c
    public final void start() {
        if (this.f410e) {
            throw new IllegalStateException("Container already started");
        }
        this.f410e = true;
    }
}
