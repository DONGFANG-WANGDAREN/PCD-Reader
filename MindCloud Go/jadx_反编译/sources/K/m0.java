package K;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends OutputStream {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FileOutputStream f836k;

    public m0(FileOutputStream fileOutputStream) {
        this.f836k = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.f836k.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i4) throws IOException {
        this.f836k.write(i4);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        K3.i.e(bArr, "b");
        this.f836k.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i4, int i5) throws IOException {
        K3.i.e(bArr, "bytes");
        this.f836k.write(bArr, i4, i5);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
