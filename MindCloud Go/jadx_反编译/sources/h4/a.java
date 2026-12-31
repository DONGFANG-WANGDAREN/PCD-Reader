package h4;

import K3.i;
import android.media.MediaDataSource;

/* JADX INFO: loaded from: classes.dex */
public final class a extends MediaDataSource {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f5988k;

    public a(byte[] bArr) {
        this.f5988k = bArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
    }

    @Override // android.media.MediaDataSource
    public final synchronized long getSize() {
        return this.f5988k.length;
    }

    @Override // android.media.MediaDataSource
    public final synchronized int readAt(long j4, byte[] bArr, int i4, int i5) {
        i.e(bArr, "buffer");
        byte[] bArr2 = this.f5988k;
        if (j4 >= bArr2.length) {
            return -1;
        }
        long length = i5;
        long j5 = j4 + length;
        if (j5 > bArr2.length) {
            length -= j5 - ((long) bArr2.length);
        }
        int i6 = (int) length;
        System.arraycopy(bArr2, (int) j4, bArr, i4, i6);
        return i6;
    }
}
