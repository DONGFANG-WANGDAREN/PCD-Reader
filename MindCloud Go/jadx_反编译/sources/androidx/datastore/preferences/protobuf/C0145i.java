package androidx.datastore.preferences.protobuf;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0145i extends AbstractC0146j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FileInputStream f3725c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3727f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3730j = Integer.MAX_VALUE;

    public C0145i(FileInputStream fileInputStream) {
        Charset charset = AbstractC0159x.f3778a;
        this.f3725c = fileInputStream;
        this.d = new byte[4096];
        this.f3726e = 0;
        this.g = 0;
        this.f3729i = 0;
    }

    public final byte[] A(int i4) throws IOException {
        if (i4 == 0) {
            return AbstractC0159x.f3779b;
        }
        if (i4 < 0) {
            throw C0161z.d();
        }
        int i5 = this.f3729i;
        int i6 = this.g;
        int i7 = i5 + i6 + i4;
        if (i7 - Integer.MAX_VALUE > 0) {
            throw new C0161z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i8 = this.f3730j;
        if (i7 > i8) {
            J((i8 - i5) - i6);
            throw C0161z.e();
        }
        int i9 = this.f3726e - i6;
        int i10 = i4 - i9;
        FileInputStream fileInputStream = this.f3725c;
        if (i10 >= 4096) {
            try {
                if (i10 > fileInputStream.available()) {
                    return null;
                }
            } catch (C0161z e5) {
                e5.f3780k = true;
                throw e5;
            }
        }
        byte[] bArr = new byte[i4];
        System.arraycopy(this.d, this.g, bArr, 0, i9);
        this.f3729i += this.f3726e;
        this.g = 0;
        this.f3726e = 0;
        while (i9 < i4) {
            try {
                int i11 = fileInputStream.read(bArr, i9, i4 - i9);
                if (i11 == -1) {
                    throw C0161z.e();
                }
                this.f3729i += i11;
                i9 += i11;
            } catch (C0161z e6) {
                e6.f3780k = true;
                throw e6;
            }
        }
        return bArr;
    }

    public final ArrayList B(int i4) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i4 > 0) {
            int iMin = Math.min(i4, 4096);
            byte[] bArr = new byte[iMin];
            int i5 = 0;
            while (i5 < iMin) {
                int i6 = this.f3725c.read(bArr, i5, iMin - i5);
                if (i6 == -1) {
                    throw C0161z.e();
                }
                this.f3729i += i6;
                i5 += i6;
            }
            i4 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int C() throws C0161z {
        int i4 = this.g;
        if (this.f3726e - i4 < 4) {
            I(4);
            i4 = this.g;
        }
        this.g = i4 + 4;
        byte[] bArr = this.d;
        return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
    }

    public final long D() throws C0161z {
        int i4 = this.g;
        if (this.f3726e - i4 < 8) {
            I(8);
            i4 = this.g;
        }
        this.g = i4 + 8;
        byte[] bArr = this.d;
        return ((((long) bArr[i4 + 7]) & 255) << 56) | (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
    }

    public final int E() {
        int i4;
        int i5 = this.g;
        int i6 = this.f3726e;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.d;
            byte b5 = bArr[i5];
            if (b5 >= 0) {
                this.g = i7;
                return b5;
            }
            if (i6 - i7 >= 9) {
                int i8 = i5 + 2;
                int i9 = (bArr[i7] << 7) ^ b5;
                if (i9 < 0) {
                    i4 = i9 ^ (-128);
                } else {
                    int i10 = i5 + 3;
                    int i11 = (bArr[i8] << 14) ^ i9;
                    if (i11 >= 0) {
                        i4 = i11 ^ 16256;
                    } else {
                        int i12 = i5 + 4;
                        int i13 = i11 ^ (bArr[i10] << 21);
                        if (i13 < 0) {
                            i4 = (-2080896) ^ i13;
                        } else {
                            i10 = i5 + 5;
                            byte b6 = bArr[i12];
                            int i14 = (i13 ^ (b6 << 28)) ^ 266354560;
                            if (b6 < 0) {
                                i12 = i5 + 6;
                                if (bArr[i10] < 0) {
                                    i10 = i5 + 7;
                                    if (bArr[i12] < 0) {
                                        i12 = i5 + 8;
                                        if (bArr[i10] < 0) {
                                            i10 = i5 + 9;
                                            if (bArr[i12] < 0) {
                                                int i15 = i5 + 10;
                                                if (bArr[i10] >= 0) {
                                                    i8 = i15;
                                                    i4 = i14;
                                                }
                                            }
                                        }
                                    }
                                }
                                i4 = i14;
                            }
                            i4 = i14;
                        }
                        i8 = i12;
                    }
                    i8 = i10;
                }
                this.g = i8;
                return i4;
            }
        }
        return (int) G();
    }

    public final long F() {
        long j4;
        long j5;
        long j6;
        long j7;
        int i4 = this.g;
        int i5 = this.f3726e;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.d;
            byte b5 = bArr[i4];
            if (b5 >= 0) {
                this.g = i6;
                return b5;
            }
            if (i5 - i6 >= 9) {
                int i7 = i4 + 2;
                int i8 = (bArr[i6] << 7) ^ b5;
                if (i8 < 0) {
                    j4 = i8 ^ (-128);
                } else {
                    int i9 = i4 + 3;
                    int i10 = (bArr[i7] << 14) ^ i8;
                    if (i10 >= 0) {
                        j4 = i10 ^ 16256;
                        i7 = i9;
                    } else {
                        int i11 = i4 + 4;
                        int i12 = i10 ^ (bArr[i9] << 21);
                        if (i12 < 0) {
                            j7 = (-2080896) ^ i12;
                        } else {
                            long j8 = i12;
                            i7 = i4 + 5;
                            long j9 = j8 ^ (((long) bArr[i11]) << 28);
                            if (j9 >= 0) {
                                j6 = 266354560;
                            } else {
                                i11 = i4 + 6;
                                long j10 = j9 ^ (((long) bArr[i7]) << 35);
                                if (j10 < 0) {
                                    j5 = -34093383808L;
                                } else {
                                    i7 = i4 + 7;
                                    j9 = j10 ^ (((long) bArr[i11]) << 42);
                                    if (j9 >= 0) {
                                        j6 = 4363953127296L;
                                    } else {
                                        i11 = i4 + 8;
                                        j10 = j9 ^ (((long) bArr[i7]) << 49);
                                        if (j10 < 0) {
                                            j5 = -558586000294016L;
                                        } else {
                                            i7 = i4 + 9;
                                            long j11 = (j10 ^ (((long) bArr[i11]) << 56)) ^ 71499008037633920L;
                                            if (j11 < 0) {
                                                int i13 = i4 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i7 = i13;
                                                }
                                            }
                                            j4 = j11;
                                        }
                                    }
                                }
                                j7 = j5 ^ j10;
                            }
                            j4 = j6 ^ j9;
                        }
                        i7 = i11;
                        j4 = j7;
                    }
                }
                this.g = i7;
                return j4;
            }
        }
        return G();
    }

    public final long G() throws C0161z {
        long j4 = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            if (this.g == this.f3726e) {
                I(1);
            }
            int i5 = this.g;
            this.g = i5 + 1;
            byte b5 = this.d[i5];
            j4 |= ((long) (b5 & 127)) << i4;
            if ((b5 & 128) == 0) {
                return j4;
            }
        }
        throw C0161z.c();
    }

    public final void H() {
        int i4 = this.f3726e + this.f3727f;
        this.f3726e = i4;
        int i5 = this.f3729i + i4;
        int i6 = this.f3730j;
        if (i5 <= i6) {
            this.f3727f = 0;
            return;
        }
        int i7 = i5 - i6;
        this.f3727f = i7;
        this.f3726e = i4 - i7;
    }

    public final void I(int i4) throws C0161z {
        if (K(i4)) {
            return;
        }
        if (i4 <= (Integer.MAX_VALUE - this.f3729i) - this.g) {
            throw C0161z.e();
        }
        throw new C0161z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void J(int i4) throws C0161z {
        int i5 = this.f3726e;
        int i6 = this.g;
        int i7 = i5 - i6;
        if (i4 <= i7 && i4 >= 0) {
            this.g = i6 + i4;
            return;
        }
        FileInputStream fileInputStream = this.f3725c;
        if (i4 < 0) {
            throw C0161z.d();
        }
        int i8 = this.f3729i;
        int i9 = i8 + i6;
        int i10 = i9 + i4;
        int i11 = this.f3730j;
        if (i10 > i11) {
            J((i11 - i8) - i6);
            throw C0161z.e();
        }
        this.f3729i = i9;
        this.f3726e = 0;
        this.g = 0;
        while (i7 < i4) {
            long j4 = i4 - i7;
            try {
                try {
                    long jSkip = fileInputStream.skip(j4);
                    if (jSkip < 0 || jSkip > j4) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i7 += (int) jSkip;
                    }
                } catch (C0161z e5) {
                    e5.f3780k = true;
                    throw e5;
                }
            } catch (Throwable th) {
                this.f3729i += i7;
                H();
                throw th;
            }
        }
        this.f3729i += i7;
        H();
        if (i7 >= i4) {
            return;
        }
        int i12 = this.f3726e;
        int i13 = i12 - this.g;
        this.g = i12;
        I(1);
        while (true) {
            int i14 = i4 - i13;
            int i15 = this.f3726e;
            if (i14 <= i15) {
                this.g = i14;
                return;
            } else {
                i13 += i15;
                this.g = i15;
                I(1);
            }
        }
    }

    public final boolean K(int i4) throws IOException {
        FileInputStream fileInputStream = this.f3725c;
        int i5 = this.g;
        int i6 = i5 + i4;
        int i7 = this.f3726e;
        if (i6 <= i7) {
            throw new IllegalStateException(A2.j.j("refillBuffer() called when ", i4, " bytes were already available in buffer"));
        }
        int i8 = this.f3729i;
        if (i4 <= (Integer.MAX_VALUE - i8) - i5 && i8 + i5 + i4 <= this.f3730j) {
            byte[] bArr = this.d;
            if (i5 > 0) {
                if (i7 > i5) {
                    System.arraycopy(bArr, i5, bArr, 0, i7 - i5);
                }
                this.f3729i += i5;
                this.f3726e -= i5;
                this.g = 0;
            }
            int i9 = this.f3726e;
            try {
                int i10 = fileInputStream.read(bArr, i9, Math.min(bArr.length - i9, (Integer.MAX_VALUE - this.f3729i) - i9));
                if (i10 == 0 || i10 < -1 || i10 > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i10 + "\nThe InputStream implementation is buggy.");
                }
                if (i10 > 0) {
                    this.f3726e += i10;
                    H();
                    if (this.f3726e >= i4) {
                        return true;
                    }
                    return K(i4);
                }
            } catch (C0161z e5) {
                e5.f3780k = true;
                throw e5;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final void a(int i4) throws C0161z {
        if (this.f3728h != i4) {
            throw new C0161z("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int b() {
        return this.f3729i + this.g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final boolean c() {
        return this.g == this.f3726e && !K(1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final void d(int i4) {
        this.f3730j = i4;
        H();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int e(int i4) throws C0161z {
        if (i4 < 0) {
            throw C0161z.d();
        }
        int i5 = this.f3729i + this.g + i4;
        if (i5 < 0) {
            throw new C0161z("Failed to parse the message.");
        }
        int i6 = this.f3730j;
        if (i5 > i6) {
            throw C0161z.e();
        }
        this.f3730j = i5;
        H();
        return i6;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final boolean f() {
        return F() != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final C0143g g() throws IOException {
        int iE = E();
        int i4 = this.f3726e;
        int i5 = this.g;
        int i6 = i4 - i5;
        byte[] bArr = this.d;
        if (iE <= i6 && iE > 0) {
            C0143g c0143gC = C0143g.c(bArr, i5, iE);
            this.g += iE;
            return c0143gC;
        }
        if (iE == 0) {
            return C0143g.f3716m;
        }
        if (iE < 0) {
            throw C0161z.d();
        }
        byte[] bArrA = A(iE);
        if (bArrA != null) {
            return C0143g.c(bArrA, 0, bArrA.length);
        }
        int i7 = this.g;
        int i8 = this.f3726e;
        int length = i8 - i7;
        this.f3729i += i8;
        this.g = 0;
        this.f3726e = 0;
        ArrayList<byte[]> arrayListB = B(iE - length);
        byte[] bArr2 = new byte[iE];
        System.arraycopy(bArr, i7, bArr2, 0, length);
        for (byte[] bArr3 : arrayListB) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C0143g c0143g = C0143g.f3716m;
        return new C0143g(bArr2);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final double h() {
        return Double.longBitsToDouble(D());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int i() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int j() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final long k() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final float l() {
        return Float.intBitsToFloat(C());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int m() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final long n() {
        return F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int o() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final long p() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int q() {
        int iE = E();
        return (-(iE & 1)) ^ (iE >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final long r() {
        long jF = F();
        return (-(jF & 1)) ^ (jF >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final String s() throws C0161z {
        int iE = E();
        byte[] bArr = this.d;
        if (iE > 0) {
            int i4 = this.f3726e;
            int i5 = this.g;
            if (iE <= i4 - i5) {
                String str = new String(bArr, i5, iE, AbstractC0159x.f3778a);
                this.g += iE;
                return str;
            }
        }
        if (iE == 0) {
            return "";
        }
        if (iE < 0) {
            throw C0161z.d();
        }
        if (iE > this.f3726e) {
            return new String(z(iE), AbstractC0159x.f3778a);
        }
        I(iE);
        String str2 = new String(bArr, this.g, iE, AbstractC0159x.f3778a);
        this.g += iE;
        return str2;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final String t() throws IOException {
        int iE = E();
        int i4 = this.g;
        int i5 = this.f3726e;
        int i6 = i5 - i4;
        byte[] bArrZ = this.d;
        if (iE <= i6 && iE > 0) {
            this.g = i4 + iE;
        } else {
            if (iE == 0) {
                return "";
            }
            if (iE < 0) {
                throw C0161z.d();
            }
            i4 = 0;
            if (iE <= i5) {
                I(iE);
                this.g = iE;
            } else {
                bArrZ = z(iE);
            }
        }
        return l0.f3747a.G(bArrZ, i4, iE);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int u() throws C0161z {
        if (c()) {
            this.f3728h = 0;
            return 0;
        }
        int iE = E();
        this.f3728h = iE;
        if ((iE >>> 3) != 0) {
            return iE;
        }
        throw new C0161z("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int v() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final long w() {
        return F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final boolean x(int i4) throws C0161z {
        int i5 = i4 & 7;
        int i6 = 0;
        if (i5 != 0) {
            if (i5 == 1) {
                J(8);
                return true;
            }
            if (i5 == 2) {
                J(E());
                return true;
            }
            if (i5 == 3) {
                y();
                a(((i4 >>> 3) << 3) | 4);
                return true;
            }
            if (i5 == 4) {
                return false;
            }
            if (i5 != 5) {
                throw C0161z.b();
            }
            J(4);
            return true;
        }
        int i7 = this.f3726e - this.g;
        byte[] bArr = this.d;
        if (i7 >= 10) {
            while (i6 < 10) {
                int i8 = this.g;
                this.g = i8 + 1;
                if (bArr[i8] < 0) {
                    i6++;
                }
            }
            throw C0161z.c();
        }
        while (i6 < 10) {
            if (this.g == this.f3726e) {
                I(1);
            }
            int i9 = this.g;
            this.g = i9 + 1;
            if (bArr[i9] < 0) {
                i6++;
            }
        }
        throw C0161z.c();
        return true;
    }

    public final byte[] z(int i4) throws IOException {
        byte[] bArrA = A(i4);
        if (bArrA != null) {
            return bArrA;
        }
        int i5 = this.g;
        int i6 = this.f3726e;
        int length = i6 - i5;
        this.f3729i += i6;
        this.g = 0;
        this.f3726e = 0;
        ArrayList<byte[]> arrayListB = B(i4 - length);
        byte[] bArr = new byte[i4];
        System.arraycopy(this.d, i5, bArr, 0, length);
        for (byte[] bArr2 : arrayListB) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }
}
