package X;

import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p091v2.M;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static final char[] d = {'\r', '\n'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f2796e = {'\n'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final M f2797f = M.i(5, StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);
    public static final AtomicBoolean g = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f2798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2800c;

    public s() {
        this.f2798a = G.f2731b;
    }

    public static int b(int i4, int i5, int i6, int i7) {
        byte b5 = (byte) i6;
        return p095w1.g.h((byte) 0, p093w.j.d(((i4 & 7) << 2) | ((i5 & 48) >> 4)), p093w.j.d(((((byte) i5) & 15) << 4) | ((b5 & 60) >> 2)), p093w.j.d(((b5 & 3) << 6) | (((byte) i7) & 63)));
    }

    public static int d(Charset charset) {
        p000a.a.m(f2797f.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    public static boolean e(byte b5) {
        return (b5 & 192) == 128;
    }

    public final int A() {
        f(4);
        byte[] bArr = this.f2798a;
        int i4 = this.f2799b;
        int i5 = i4 + 1;
        this.f2799b = i5;
        int i6 = (bArr[i4] & 255) << 8;
        this.f2799b = i4 + 2;
        int i7 = (bArr[i5] & 255) | i6;
        this.f2799b = i4 + 4;
        return i7;
    }

    public final long B() {
        f(4);
        byte[] bArr = this.f2798a;
        int i4 = this.f2799b;
        int i5 = i4 + 1;
        this.f2799b = i5;
        long j4 = (((long) bArr[i4]) & 255) << 24;
        int i6 = i4 + 2;
        this.f2799b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 16);
        int i7 = i4 + 3;
        this.f2799b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 8);
        this.f2799b = i4 + 4;
        return (((long) bArr[i7]) & 255) | j6;
    }

    public final int C() {
        f(3);
        byte[] bArr = this.f2798a;
        int i4 = this.f2799b;
        int i5 = i4 + 1;
        this.f2799b = i5;
        int i6 = (bArr[i4] & 255) << 16;
        int i7 = i4 + 2;
        this.f2799b = i7;
        int i8 = ((bArr[i5] & 255) << 8) | i6;
        this.f2799b = i4 + 3;
        return (bArr[i7] & 255) | i8;
    }

    public final int D() {
        int iM = m();
        if (iM >= 0) {
            return iM;
        }
        throw new IllegalStateException(A2.j.i(iM, "Top bit not zero: "));
    }

    public final int E() {
        long j4 = 0;
        for (int i4 = 0; i4 < 9; i4++) {
            if (this.f2799b == this.f2800c) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long jZ = z();
            j4 |= (127 & jZ) << (i4 * 7);
            if ((jZ & 128) == 0) {
                break;
            }
        }
        return p095w1.g.c(j4);
    }

    public final long F() {
        long jT = t();
        if (jT >= 0) {
            return jT;
        }
        throw new IllegalStateException("Top bit not zero: " + jT);
    }

    public final int G() {
        f(2);
        byte[] bArr = this.f2798a;
        int i4 = this.f2799b;
        int i5 = i4 + 1;
        this.f2799b = i5;
        int i6 = (bArr[i4] & 255) << 8;
        this.f2799b = i4 + 2;
        return (bArr[i5] & 255) | i6;
    }

    public final long H() {
        int i4;
        f(1);
        long j4 = this.f2798a[this.f2799b];
        int i5 = 7;
        while (true) {
            if (i5 >= 0) {
                int i6 = 1 << i5;
                if ((((long) i6) & j4) == 0) {
                    if (i5 < 6) {
                        j4 &= (long) (i6 - 1);
                        i4 = 7 - i5;
                        break;
                    }
                    if (i5 == 7) {
                        i4 = 1;
                        break;
                    }
                } else {
                    i5--;
                }
            }
            i4 = 0;
            break;
        }
        if (i4 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j4);
        }
        f(i4);
        for (int i7 = 1; i7 < i4; i7++) {
            byte b5 = this.f2798a[this.f2799b + i7];
            if ((b5 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j4);
            }
            j4 = (j4 << 6) | ((long) (b5 & 63));
        }
        this.f2799b += i4;
        return j4;
    }

    public final Charset I() {
        if (a() >= 3) {
            byte[] bArr = this.f2798a;
            int i4 = this.f2799b;
            if (bArr[i4] == -17 && bArr[i4 + 1] == -69 && bArr[i4 + 2] == -65) {
                this.f2799b = i4 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f2798a;
        int i5 = this.f2799b;
        byte b5 = bArr2[i5];
        if (b5 == -2 && bArr2[i5 + 1] == -1) {
            this.f2799b = i5 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b5 != -1 || bArr2[i5 + 1] != -2) {
            return null;
        }
        this.f2799b = i5 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public final void J(int i4) {
        byte[] bArr = this.f2798a;
        if (bArr.length < i4) {
            bArr = new byte[i4];
        }
        K(bArr, i4);
    }

    public final void K(byte[] bArr, int i4) {
        this.f2798a = bArr;
        this.f2800c = i4;
        this.f2799b = 0;
    }

    public final void L(int i4) {
        p000a.a.i(i4 >= 0 && i4 <= this.f2798a.length);
        this.f2800c = i4;
    }

    public final void M(int i4) {
        p000a.a.i(i4 >= 0 && i4 <= this.f2800c);
        this.f2799b = i4;
    }

    public final void N(int i4) {
        M(this.f2799b + i4);
    }

    public final int a() {
        return Math.max(this.f2800c - this.f2799b, 0);
    }

    public final void c(int i4) {
        byte[] bArr = this.f2798a;
        if (i4 > bArr.length) {
            this.f2798a = Arrays.copyOf(bArr, i4);
        }
    }

    public final void f(int i4) {
        if (!g.get() || a() >= i4) {
            return;
        }
        throw new IndexOutOfBoundsException("bytesNeeded= " + i4 + ", bytesLeft=" + a());
    }

    public final char g(int i4, ByteOrder byteOrder) {
        byte b5;
        byte b6;
        f(2);
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f2798a;
            int i5 = this.f2799b + i4;
            b5 = bArr[i5];
            b6 = bArr[i5 + 1];
        } else {
            byte[] bArr2 = this.f2798a;
            int i6 = this.f2799b + i4;
            b5 = bArr2[i6 + 1];
            b6 = bArr2[i6];
        }
        return (char) ((b5 << 8) | (b6 & 255));
    }

    public final int h(Charset charset) {
        int codePoint;
        int i4;
        int iB;
        p000a.a.m(f2797f.contains(charset), "Unsupported charset: %s", charset);
        if (a() < d(charset)) {
            throw new IndexOutOfBoundsException("position=" + this.f2799b + ", limit=" + this.f2800c);
        }
        int i5 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b5 = this.f2798a[this.f2799b];
            if ((b5 & 128) != 0) {
                return 0;
            }
            codePoint = b5 & 255;
        } else if (charset.equals(StandardCharsets.UTF_8)) {
            byte b6 = this.f2798a[this.f2799b];
            if ((b6 & 128) == 0) {
                i4 = 1;
            } else if ((b6 & 224) == 192 && a() >= 2 && e(this.f2798a[this.f2799b + 1])) {
                i4 = 2;
            } else if ((this.f2798a[this.f2799b] & 240) == 224 && a() >= 3 && e(this.f2798a[this.f2799b + 1]) && e(this.f2798a[this.f2799b + 2])) {
                i4 = 3;
            } else {
                i4 = ((this.f2798a[this.f2799b] & 248) == 240 && a() >= 4 && e(this.f2798a[this.f2799b + 1]) && e(this.f2798a[this.f2799b + 2]) && e(this.f2798a[this.f2799b + 3])) ? 4 : 0;
            }
            if (i4 == 1) {
                iB = this.f2798a[this.f2799b] & 255;
            } else if (i4 == 2) {
                byte[] bArr = this.f2798a;
                int i6 = this.f2799b;
                iB = b(0, 0, bArr[i6], bArr[i6 + 1]);
            } else if (i4 == 3) {
                byte[] bArr2 = this.f2798a;
                int i7 = this.f2799b;
                iB = b(0, bArr2[i7] & 15, bArr2[i7 + 1], bArr2[i7 + 2]);
            } else {
                if (i4 != 4) {
                    return 0;
                }
                byte[] bArr3 = this.f2798a;
                int i8 = this.f2799b;
                iB = b(bArr3[i8], bArr3[i8 + 1], bArr3[i8 + 2], bArr3[i8 + 3]);
            }
            i5 = i4;
            codePoint = iB;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cG = g(0, byteOrder);
            if (!Character.isHighSurrogate(cG) || a() < 4) {
                codePoint = cG;
                i5 = 2;
            } else {
                codePoint = Character.toCodePoint(cG, g(2, byteOrder));
                i5 = 4;
            }
        }
        return (codePoint << 8) | i5;
    }

    public final int i() {
        if (a() >= 4) {
            int iM = m();
            this.f2799b -= 4;
            return iM;
        }
        throw new IndexOutOfBoundsException("position=" + this.f2799b + ", limit=" + this.f2800c);
    }

    public final int j() {
        f(1);
        return this.f2798a[this.f2799b] & 255;
    }

    public final void k(byte[] bArr, int i4, int i5) {
        f(i5);
        System.arraycopy(this.f2798a, this.f2799b, bArr, i4, i5);
        this.f2799b += i5;
    }

    public final char l(Charset charset, char[] cArr) {
        int iH;
        if (a() >= d(charset) && (iH = h(charset)) != 0) {
            long j4 = iH >>> 8;
            p000a.a.k((j4 >> 32) == 0, "out of range: %s", j4);
            int i4 = (int) j4;
            if (!Character.isSupplementaryCodePoint(i4)) {
                long j5 = i4;
                char c5 = (char) j5;
                p000a.a.k(((long) c5) == j5, "Out of range: %s", j5);
                for (char c6 : cArr) {
                    if (c6 == c5) {
                        this.f2799b = p095w1.g.c(iH & 255) + this.f2799b;
                        return c5;
                    }
                }
            }
        }
        return (char) 0;
    }

    public final int m() {
        f(4);
        byte[] bArr = this.f2798a;
        int i4 = this.f2799b;
        int i5 = i4 + 1;
        this.f2799b = i5;
        int i6 = (bArr[i4] & 255) << 24;
        int i7 = i4 + 2;
        this.f2799b = i7;
        int i8 = ((bArr[i5] & 255) << 16) | i6;
        int i9 = i4 + 3;
        this.f2799b = i9;
        int i10 = i8 | ((bArr[i7] & 255) << 8);
        this.f2799b = i4 + 4;
        return (bArr[i9] & 255) | i10;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc A[SYNTHETIC] */
    public final String n(Charset charset) {
        int i4;
        byte[] bArr;
        p000a.a.m(f2797f.contains(charset), "Unsupported charset: %s", charset);
        if (a() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            I();
        }
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(charset2)) {
            i4 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i4 = 2;
        }
        int i5 = this.f2799b;
        while (true) {
            int i6 = this.f2800c;
            if (i5 >= i6 - (i4 - 1)) {
                i5 = i6;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && G.J(this.f2798a[i5])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr2 = this.f2798a;
                if (bArr2[i5] == 0 && G.J(bArr2[i5 + 1])) {
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.f2798a;
                    if (bArr[i5 + 1] == 0 && G.J(bArr[i5])) {
                        break;
                    }
                }
                i5 += i4;
            } else {
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.f2798a;
                    if (bArr[i5 + 1] == 0) {
                        continue;
                    }
                }
                i5 += i4;
            }
        }
        String strX = x(i5 - this.f2799b, charset);
        if (this.f2799b != this.f2800c && l(charset, d) == '\r') {
            l(charset, f2796e);
        }
        return strX;
    }

    public final int o() {
        f(4);
        byte[] bArr = this.f2798a;
        int i4 = this.f2799b;
        int i5 = i4 + 1;
        this.f2799b = i5;
        int i6 = bArr[i4] & 255;
        int i7 = i4 + 2;
        this.f2799b = i7;
        int i8 = ((bArr[i5] & 255) << 8) | i6;
        int i9 = i4 + 3;
        this.f2799b = i9;
        int i10 = i8 | ((bArr[i7] & 255) << 16);
        this.f2799b = i4 + 4;
        return ((bArr[i9] & 255) << 24) | i10;
    }

    public final long p() {
        f(8);
        byte[] bArr = this.f2798a;
        int i4 = this.f2799b;
        int i5 = i4 + 1;
        this.f2799b = i5;
        long j4 = ((long) bArr[i4]) & 255;
        int i6 = i4 + 2;
        this.f2799b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 8);
        int i7 = i4 + 3;
        this.f2799b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 16);
        int i8 = i4 + 4;
        this.f2799b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 24);
        int i9 = i4 + 5;
        this.f2799b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 32);
        int i10 = i4 + 6;
        this.f2799b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 40);
        int i11 = i4 + 7;
        this.f2799b = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 48);
        this.f2799b = i4 + 8;
        return ((((long) bArr[i11]) & 255) << 56) | j10;
    }

    public final long q() {
        f(4);
        byte[] bArr = this.f2798a;
        int i4 = this.f2799b;
        int i5 = i4 + 1;
        this.f2799b = i5;
        long j4 = ((long) bArr[i4]) & 255;
        int i6 = i4 + 2;
        this.f2799b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 8);
        int i7 = i4 + 3;
        this.f2799b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 16);
        this.f2799b = i4 + 4;
        return ((((long) bArr[i7]) & 255) << 24) | j6;
    }

    public final int r() {
        int iO = o();
        if (iO >= 0) {
            return iO;
        }
        throw new IllegalStateException(A2.j.i(iO, "Top bit not zero: "));
    }

    public final int s() {
        f(2);
        byte[] bArr = this.f2798a;
        int i4 = this.f2799b;
        int i5 = i4 + 1;
        this.f2799b = i5;
        int i6 = bArr[i4] & 255;
        this.f2799b = i4 + 2;
        return ((bArr[i5] & 255) << 8) | i6;
    }

    public final long t() {
        f(8);
        byte[] bArr = this.f2798a;
        int i4 = this.f2799b;
        int i5 = i4 + 1;
        this.f2799b = i5;
        long j4 = (((long) bArr[i4]) & 255) << 56;
        int i6 = i4 + 2;
        this.f2799b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 48);
        int i7 = i4 + 3;
        this.f2799b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 40);
        int i8 = i4 + 4;
        this.f2799b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 32);
        int i9 = i4 + 5;
        this.f2799b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 24);
        int i10 = i4 + 6;
        this.f2799b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 16);
        int i11 = i4 + 7;
        this.f2799b = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 8);
        this.f2799b = i4 + 8;
        return (((long) bArr[i11]) & 255) | j10;
    }

    public final String u() {
        if (a() == 0) {
            return null;
        }
        int i4 = this.f2799b;
        while (i4 < this.f2800c && this.f2798a[i4] != 0) {
            i4++;
        }
        byte[] bArr = this.f2798a;
        int i5 = this.f2799b;
        String str = G.f2730a;
        String str2 = new String(bArr, i5, i4 - i5, StandardCharsets.UTF_8);
        this.f2799b = i4;
        if (i4 < this.f2800c) {
            this.f2799b = i4 + 1;
        }
        return str2;
    }

    public final String v(int i4) {
        f(i4);
        if (i4 == 0) {
            return "";
        }
        int i5 = this.f2799b;
        int i6 = (i5 + i4) - 1;
        int i7 = (i6 >= this.f2800c || this.f2798a[i6] != 0) ? i4 : i4 - 1;
        byte[] bArr = this.f2798a;
        String str = G.f2730a;
        String str2 = new String(bArr, i5, i7, StandardCharsets.UTF_8);
        this.f2799b += i4;
        return str2;
    }

    public final short w() {
        f(2);
        byte[] bArr = this.f2798a;
        int i4 = this.f2799b;
        int i5 = i4 + 1;
        this.f2799b = i5;
        int i6 = (bArr[i4] & 255) << 8;
        this.f2799b = i4 + 2;
        return (short) ((bArr[i5] & 255) | i6);
    }

    public final String x(int i4, Charset charset) {
        f(i4);
        String str = new String(this.f2798a, this.f2799b, i4, charset);
        this.f2799b += i4;
        return str;
    }

    public final int y() {
        return (z() << 21) | (z() << 14) | (z() << 7) | z();
    }

    public final int z() {
        f(1);
        byte[] bArr = this.f2798a;
        int i4 = this.f2799b;
        this.f2799b = i4 + 1;
        return bArr[i4] & 255;
    }

    public s(int i4) {
        this.f2798a = new byte[i4];
        this.f2800c = i4;
    }

    public s(byte[] bArr) {
        this.f2798a = bArr;
        this.f2800c = bArr.length;
    }

    public s(byte[] bArr, int i4) {
        this.f2798a = bArr;
        this.f2800c = i4;
    }
}
