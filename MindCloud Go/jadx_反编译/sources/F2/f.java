package F2;

import A2.j;
import K3.i;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p095w1.g;

/* JADX INFO: loaded from: classes.dex */
public final class f implements c {
    public static final byte[] g = {82, 73, 70, 70};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f427h = {87, 65, 86, 69};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f428i = {102, 109, 116, 32};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f429j = {100, 97, 116, 97};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RandomAccessFile f431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f432c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f434f;

    public f(String str, int i4) {
        i.e(str, "path");
        this.f430a = i4;
        this.f431b = c.b(str);
        this.d = -1;
    }

    public static byte[] h(long j4) {
        return new byte[]{(byte) (j4 & 255), (byte) ((j4 >> 8) & 255), (byte) ((j4 >> 16) & 255), (byte) ((j4 >> 24) & 255)};
    }

    @Override // F2.c
    public final int f(MediaFormat mediaFormat) {
        i.e(mediaFormat, "mediaFormat");
        if (this.f432c) {
            throw new IllegalStateException("Container already started");
        }
        if (this.d >= 0) {
            throw new IllegalStateException("Track already added");
        }
        this.d = 0;
        this.f433e = mediaFormat.getInteger("channel-count");
        this.f434f = mediaFormat.getInteger("sample-rate");
        return this.d;
    }

    @Override // F2.c
    public final void g(int i4, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) throws ErrnoException, InterruptedIOException {
        i.e(bufferInfo, "bufferInfo");
        if (!this.f432c) {
            throw new IllegalStateException("Container not started");
        }
        int i5 = this.d;
        if (i5 < 0) {
            throw new IllegalStateException("No track has been added");
        }
        if (i5 != i4) {
            throw new IllegalStateException(j.i(i4, "Invalid track: "));
        }
        Os.write(this.f431b.getFD(), byteBuffer);
    }

    @Override // F2.c
    public final void release() throws IOException, ErrnoException {
        p097w3.c cVar;
        boolean z4 = this.f432c;
        RandomAccessFile randomAccessFile = this.f431b;
        if (!z4) {
            try {
                randomAccessFile.close();
                return;
            } catch (Throwable th) {
                g.e(th);
                return;
            }
        }
        if (!z4) {
            throw new IllegalStateException("Container not started");
        }
        this.f432c = false;
        if (this.d >= 0) {
            long jLseek = Os.lseek(randomAccessFile.getFD(), 0L, OsConstants.SEEK_CUR);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(44);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            if (jLseek > 4294967251L) {
                Log.w("f", "File is oversized! WAV files can only fit in 4GB max.");
                cVar = new p097w3.c(4294967287L, 4294967251L);
            } else {
                cVar = new p097w3.c(Long.valueOf(jLseek - ((long) 8)), Long.valueOf(jLseek - ((long) 44)));
            }
            long jLongValue = ((Number) cVar.f9080k).longValue();
            long jLongValue2 = ((Number) cVar.f9081l).longValue();
            byteBufferAllocate.put(g);
            byteBufferAllocate.put(h(jLongValue));
            byteBufferAllocate.put(f427h);
            byteBufferAllocate.put(f428i);
            byteBufferAllocate.putInt(16);
            byteBufferAllocate.putShort((short) 1);
            byteBufferAllocate.putShort((short) this.f433e);
            byteBufferAllocate.putInt(this.f434f);
            int i4 = this.f434f;
            int i5 = this.f430a;
            byteBufferAllocate.putInt(i4 * i5);
            byteBufferAllocate.putShort((short) i5);
            byteBufferAllocate.putShort((short) ((i5 / this.f433e) * 8));
            byteBufferAllocate.put(f429j);
            byteBufferAllocate.put(h(jLongValue2));
            byteBufferAllocate.flip();
            Os.lseek(randomAccessFile.getFD(), 0L, OsConstants.SEEK_SET);
            Os.write(randomAccessFile.getFD(), byteBufferAllocate);
        }
        randomAccessFile.close();
    }

    @Override // F2.c
    public final void start() throws ErrnoException {
        if (this.f432c) {
            throw new IllegalStateException("Container already started");
        }
        RandomAccessFile randomAccessFile = this.f431b;
        Os.ftruncate(randomAccessFile.getFD(), 0L);
        Os.lseek(randomAccessFile.getFD(), 44L, OsConstants.SEEK_SET);
        this.f432c = true;
    }
}
