package R;

import A2.j;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class b extends InputStream implements DataInput {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DataInputStream f1424k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1425l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ByteOrder f1426m;
    public byte[] n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1427o;

    public b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        this.f1427o = bArr.length;
    }

    public final void a(int i4) throws IOException {
        int i5 = 0;
        while (i5 < i4) {
            int i6 = i4 - i5;
            DataInputStream dataInputStream = this.f1424k;
            int iSkip = (int) dataInputStream.skip(i6);
            if (iSkip <= 0) {
                if (this.n == null) {
                    this.n = new byte[8192];
                }
                iSkip = dataInputStream.read(this.n, 0, Math.min(8192, i6));
                if (iSkip == -1) {
                    throw new EOFException(j.j("Reached EOF while skipping ", i4, " bytes."));
                }
            }
            i5 += iSkip;
        }
        this.f1425l += i5;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f1424k.available();
    }

    @Override // java.io.InputStream
    public final void mark(int i4) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f1425l++;
        return this.f1424k.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f1425l++;
        return this.f1424k.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.f1425l++;
        int i4 = this.f1424k.read();
        if (i4 >= 0) {
            return (byte) i4;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f1425l += 2;
        return this.f1424k.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i4, int i5) throws IOException {
        this.f1425l += i5;
        this.f1424k.readFully(bArr, i4, i5);
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.f1425l += 4;
        DataInputStream dataInputStream = this.f1424k;
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        int i6 = dataInputStream.read();
        int i7 = dataInputStream.read();
        if ((i4 | i5 | i6 | i7) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f1426m;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (i7 << 24) + (i6 << 16) + (i5 << 8) + i4;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (i4 << 24) + (i5 << 16) + (i6 << 8) + i7;
        }
        throw new IOException("Invalid byte order: " + this.f1426m);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        long j4;
        long j5;
        this.f1425l += 8;
        DataInputStream dataInputStream = this.f1424k;
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        int i6 = dataInputStream.read();
        int i7 = dataInputStream.read();
        int i8 = dataInputStream.read();
        int i9 = dataInputStream.read();
        int i10 = dataInputStream.read();
        int i11 = dataInputStream.read();
        if ((i4 | i5 | i6 | i7 | i8 | i9 | i10 | i11) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f1426m;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            j4 = (((long) i11) << 56) + (((long) i10) << 48) + (((long) i9) << 40) + (((long) i8) << 32) + (((long) i7) << 24) + (((long) i6) << 16) + (((long) i5) << 8);
            j5 = i4;
        } else {
            if (byteOrder != ByteOrder.BIG_ENDIAN) {
                throw new IOException("Invalid byte order: " + this.f1426m);
            }
            j4 = (((long) i4) << 56) + (((long) i5) << 48) + (((long) i6) << 40) + (((long) i7) << 32) + (((long) i8) << 24) + (((long) i9) << 16) + (((long) i10) << 8);
            j5 = i11;
        }
        return j4 + j5;
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        this.f1425l += 2;
        DataInputStream dataInputStream = this.f1424k;
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        if ((i4 | i5) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f1426m;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (short) ((i5 << 8) + i4);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (short) ((i4 << 8) + i5);
        }
        throw new IOException("Invalid byte order: " + this.f1426m);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f1425l += 2;
        return this.f1424k.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f1425l++;
        return this.f1424k.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.f1425l += 2;
        DataInputStream dataInputStream = this.f1424k;
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        if ((i4 | i5) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f1426m;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (i5 << 8) + i4;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (i4 << 8) + i5;
        }
        throw new IOException("Invalid byte order: " + this.f1426m);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i4) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i5) throws IOException {
        int i6 = this.f1424k.read(bArr, i4, i5);
        this.f1425l += i6;
        return i6;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.f1425l += bArr.length;
        this.f1424k.readFully(bArr);
    }

    public b(InputStream inputStream, ByteOrder byteOrder) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f1424k = dataInputStream;
        dataInputStream.mark(0);
        this.f1425l = 0;
        this.f1426m = byteOrder;
        this.f1427o = inputStream instanceof b ? ((b) inputStream).f1427o : -1;
    }
}
