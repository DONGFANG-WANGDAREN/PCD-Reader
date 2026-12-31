package p004a3;

import android.media.MediaDataSource;

/* JADX INFO: loaded from: classes.dex */
public final class d extends MediaDataSource {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ byte[] f3378k;

    public d(byte[] bArr) {
        this.f3378k = bArr;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.f3378k.length;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j4, byte[] bArr, int i4, int i5) {
        byte[] bArr2 = this.f3378k;
        if (j4 >= bArr2.length) {
            return -1;
        }
        if (((long) i5) + j4 > bArr2.length) {
            i5 = (int) (((long) bArr2.length) - j4);
        }
        System.arraycopy(bArr2, (int) j4, bArr, i4, i5);
        return i5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
