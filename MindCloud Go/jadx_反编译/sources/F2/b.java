package F2;

import A2.j;
import K3.i;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import p095w1.g;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f412f = {102, 76, 97, 67};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RandomAccessFile f413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f415c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f416e;

    public b(String str) {
        i.e(str, "path");
        this.f413a = c.b(str);
        this.f415c = -1L;
        this.d = -1;
    }

    @Override // F2.c
    public final void c(byte[] bArr) throws ErrnoException, InterruptedIOException {
        if (bArr == null) {
            return;
        }
        if (this.f414b) {
            Os.write(this.f413a.getFD(), ByteBuffer.wrap(bArr));
        } else {
            this.f416e = bArr;
        }
    }

    @Override // F2.c
    public final int f(MediaFormat mediaFormat) throws Exception {
        i.e(mediaFormat, "mediaFormat");
        if (this.f414b) {
            throw new Exception("Container already started");
        }
        if (this.d >= 0) {
            throw new Exception("Track already added");
        }
        this.d = 0;
        return 0;
    }

    @Override // F2.c
    public final void g(int i4, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) throws Exception {
        i.e(bufferInfo, "bufferInfo");
        if (!this.f414b) {
            throw new Exception("Container not started");
        }
        int i5 = this.d;
        if (i5 < 0) {
            throw new Exception("No track has been added");
        }
        if (i5 != i4) {
            throw new Exception(j.i(i4, "Invalid track: "));
        }
        Os.write(this.f413a.getFD(), byteBuffer);
        this.f415c = bufferInfo.presentationTimeUs;
    }

    @Override // F2.c
    public final void release() throws Exception {
        RandomAccessFile randomAccessFile;
        long j4;
        String string;
        boolean z4 = this.f414b;
        RandomAccessFile randomAccessFile2 = this.f413a;
        if (!z4) {
            try {
                randomAccessFile2.close();
                return;
            } catch (Throwable th) {
                g.e(th);
                return;
            }
        }
        if (!z4) {
            throw new Exception("Container not started");
        }
        this.f414b = false;
        if (this.f415c >= 0) {
            FileDescriptor fd = randomAccessFile2.getFD();
            int i4 = OsConstants.SEEK_SET;
            Os.lseek(fd, 0L, i4);
            byte[] bArr = new byte[42];
            if (Os.read(randomAccessFile2.getFD(), bArr, 0, 42) != 42) {
                throw new IOException("EOF reached when reading FLAC headers");
            }
            if (!i.a(ByteBuffer.wrap(bArr, 0, 4), ByteBuffer.wrap(f412f))) {
                throw new IOException("FLAC magic not found");
            }
            if (((byte) (bArr[4] & 127)) != ((byte) 0)) {
                throw new IOException("First metadata block is not STREAMINFO");
            }
            if (Integer.compare(((((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8)) | (bArr[7] & 255)) ^ Integer.MIN_VALUE, -2147483614) < 0) {
                throw new IOException("STREAMINFO block is too small");
            }
            long j5 = this.f415c * (((long) (((bArr[20] & 255) >>> 4) | ((bArr[18] & 255) << 12) | ((bArr[19] & 255) << 4))) & 4294967295L);
            if (j5 >= 0) {
                j4 = j5 / 1000000;
            } else {
                long j6 = ((j5 >>> 1) / 1000000) << 1;
                j4 = j6 + ((long) (((j5 - (1000000 * j6)) ^ Long.MIN_VALUE) >= -9223372036853775808L ? 1 : 0));
            }
            randomAccessFile = randomAccessFile2;
            if (Long.compare(j4 ^ Long.MIN_VALUE, -9223371899415822336L) >= 0) {
                if (j4 < 0) {
                    long j7 = 10;
                    long j8 = ((j4 >>> 1) / j7) << 1;
                    long j9 = j4 - (j8 * j7);
                    if (j9 >= j7) {
                        j9 -= j7;
                        j8++;
                    }
                    String string2 = Long.toString(j8, 10);
                    i.d(string2, "toString(...)");
                    String string3 = Long.toString(j9, 10);
                    i.d(string3, "toString(...)");
                    string = string2.concat(string3);
                } else {
                    string = Long.toString(j4, 10);
                    i.d(string, "toString(...)");
                }
                throw new IOException(j.k("Frame count cannot be represented in FLAC: ", string));
            }
            bArr[21] = (byte) (((byte) (bArr[21] & (-16))) | ((byte) ((j4 >>> 32) & 15)));
            bArr[22] = (byte) ((j4 >>> 24) & 255);
            bArr[23] = (byte) ((j4 >>> 16) & 255);
            bArr[24] = (byte) ((j4 >>> 8) & 255);
            bArr[25] = (byte) (j4 & 255);
            Os.lseek(randomAccessFile.getFD(), 21L, i4);
            if (Os.write(randomAccessFile.getFD(), bArr, 21, 5) != 5) {
                throw new IOException("EOF reached when writing frame count");
            }
        } else {
            randomAccessFile = randomAccessFile2;
        }
        randomAccessFile.close();
    }

    @Override // F2.c
    public final void start() throws Exception {
        if (this.f414b) {
            throw new Exception("Container already started");
        }
        RandomAccessFile randomAccessFile = this.f413a;
        Os.lseek(randomAccessFile.getFD(), 0L, OsConstants.SEEK_SET);
        Os.ftruncate(randomAccessFile.getFD(), 0L);
        byte[] bArr = this.f416e;
        if (bArr != null) {
            Os.write(randomAccessFile.getFD(), ByteBuffer.wrap(bArr));
            this.f416e = null;
        }
        this.f414b = true;
    }
}
