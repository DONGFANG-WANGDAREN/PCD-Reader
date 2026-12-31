package R;

import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class c extends FilterOutputStream {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DataOutputStream f1428k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ByteOrder f1429l;

    public c(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f1428k = new DataOutputStream(outputStream);
        this.f1429l = byteOrder;
    }

    public final void a(int i4) throws IOException {
        this.f1428k.write(i4);
    }

    public final void b(int i4) throws IOException {
        ByteOrder byteOrder = this.f1429l;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        DataOutputStream dataOutputStream = this.f1428k;
        if (byteOrder == byteOrder2) {
            dataOutputStream.write(i4 & 255);
            dataOutputStream.write((i4 >>> 8) & 255);
            dataOutputStream.write((i4 >>> 16) & 255);
            dataOutputStream.write((i4 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            dataOutputStream.write((i4 >>> 24) & 255);
            dataOutputStream.write((i4 >>> 16) & 255);
            dataOutputStream.write((i4 >>> 8) & 255);
            dataOutputStream.write(i4 & 255);
        }
    }

    public final void c(short s4) throws IOException {
        ByteOrder byteOrder = this.f1429l;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        DataOutputStream dataOutputStream = this.f1428k;
        if (byteOrder == byteOrder2) {
            dataOutputStream.write(s4 & 255);
            dataOutputStream.write((s4 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            dataOutputStream.write((s4 >>> 8) & 255);
            dataOutputStream.write(s4 & 255);
        }
    }

    public final void d(long j4) throws IOException {
        if (j4 > 4294967295L) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
        }
        b((int) j4);
    }

    public final void e(int i4) throws IOException {
        if (i4 > 65535) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
        }
        c((short) i4);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.f1428k.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i4, int i5) throws IOException {
        this.f1428k.write(bArr, i4, i5);
    }
}
