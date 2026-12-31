package R;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {
    public g(byte[] bArr) {
        super(bArr);
        this.f1424k.mark(Integer.MAX_VALUE);
    }

    public final void b(long j4) throws IOException {
        int i4 = this.f1425l;
        if (i4 > j4) {
            this.f1425l = 0;
            this.f1424k.reset();
        } else {
            j4 -= (long) i4;
        }
        a((int) j4);
    }

    public g(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f1424k.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
