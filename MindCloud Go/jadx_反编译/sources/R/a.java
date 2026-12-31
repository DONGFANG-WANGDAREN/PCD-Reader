package R;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends MediaDataSource {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1422k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f1423l;

    public a(g gVar) {
        this.f1423l = gVar;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j4, byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        if (j4 < 0) {
            return -1;
        }
        try {
            long j5 = this.f1422k;
            g gVar = this.f1423l;
            if (j5 != j4) {
                if (j5 >= 0 && j4 >= j5 + ((long) gVar.f1424k.available())) {
                    return -1;
                }
                gVar.b(j4);
                this.f1422k = j4;
            }
            if (i5 > gVar.f1424k.available()) {
                i5 = gVar.f1424k.available();
            }
            int i6 = gVar.read(bArr, i4, i5);
            if (i6 >= 0) {
                this.f1422k += (long) i6;
                return i6;
            }
        } catch (IOException unused) {
        }
        this.f1422k = -1L;
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
