package F2;

import K3.i;
import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    static RandomAccessFile b(String str) throws IOException {
        i.e(str, "path");
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "rw");
        randomAccessFile.setLength(0L);
        return randomAccessFile;
    }

    default boolean a() {
        return false;
    }

    default byte[] d(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        i.e(bufferInfo, "bufferInfo");
        throw new I3.a("An operation is not implemented.");
    }

    default boolean e(MediaFormat mediaFormat) {
        i.e(mediaFormat, "format");
        return true;
    }

    int f(MediaFormat mediaFormat);

    void g(int i4, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);

    void release();

    void start();

    default void c(byte[] bArr) {
    }
}
