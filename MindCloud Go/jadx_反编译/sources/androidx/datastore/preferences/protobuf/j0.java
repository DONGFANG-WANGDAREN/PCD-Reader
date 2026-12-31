package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends p000a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3738a;

    public /* synthetic */ j0(int i4) {
        this.f3738a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[LOOP:2: B:23:0x0055->B:26:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x012d A[SYNTHETIC] */
    @Override // p000a.a
    public final String G(byte[] bArr, int i4, int i5) throws C0161z {
        int i6;
        byte b5;
        int i7;
        byte b6;
        byte b7;
        byte b8;
        switch (this.f3738a) {
            case 0:
                if ((i4 | i5 | ((bArr.length - i4) - i5)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i5)));
                }
                int i8 = i4 + i5;
                char[] cArr = new char[i5];
                int i9 = 0;
                while (i4 < i8) {
                    byte b9 = bArr[i4];
                    if (b9 < 0) {
                        while (i4 < i8) {
                            i6 = i4 + 1;
                            b5 = bArr[i4];
                            if (b5 < 0) {
                                i7 = i9 + 1;
                                cArr[i9] = (char) b5;
                                while (i6 < i8) {
                                    b6 = bArr[i6];
                                    if (b6 >= 0) {
                                        i6++;
                                        cArr[i7] = (char) b6;
                                        i7++;
                                    } else {
                                        i9 = i7;
                                        i4 = i6;
                                    }
                                }
                                i9 = i7;
                                i4 = i6;
                            } else if (b5 < -32) {
                                if (i6 < i8) {
                                    throw C0161z.a();
                                }
                                i4 += 2;
                                byte b10 = bArr[i6];
                                int i10 = i9 + 1;
                                if (b5 >= -62 || V.i.v(b10)) {
                                    throw C0161z.a();
                                }
                                cArr[i9] = (char) ((b10 & 63) | ((b5 & 31) << 6));
                                i9 = i10;
                            } else {
                                if (b5 >= -16) {
                                    if (i6 < i8 - 2) {
                                        throw C0161z.a();
                                    }
                                    b8 = bArr[i6];
                                    int i11 = i4 + 3;
                                    byte b11 = bArr[i4 + 2];
                                    i4 += 4;
                                    byte b12 = bArr[i11];
                                    int i12 = i9 + 1;
                                    if (!V.i.v(b8)) {
                                        if ((((b8 + 112) + (b5 << 28)) >> 30) != 0 && !V.i.v(b11) && !V.i.v(b12)) {
                                            int i13 = ((b8 & 63) << 12) | ((b5 & 7) << 18) | ((b11 & 63) << 6) | (b12 & 63);
                                            cArr[i9] = (char) ((i13 >>> 10) + 55232);
                                            cArr[i12] = (char) ((i13 & 1023) + 56320);
                                            i9 += 2;
                                        }
                                    }
                                    throw C0161z.a();
                                }
                                if (i6 < i8 - 1) {
                                    throw C0161z.a();
                                }
                                int i14 = i4 + 2;
                                b7 = bArr[i6];
                                i4 += 3;
                                byte b13 = bArr[i14];
                                int i15 = i9 + 1;
                                if (!V.i.v(b7) || ((b5 == -32 && b7 < -96) || ((b5 == -19 && b7 >= -96) || V.i.v(b13)))) {
                                    throw C0161z.a();
                                }
                                cArr[i9] = (char) (((b7 & 63) << 6) | ((b5 & 15) << 12) | (b13 & 63));
                                i9 = i15;
                            }
                        }
                        return new String(cArr, 0, i9);
                    }
                    i4++;
                    cArr[i9] = (char) b9;
                    i9++;
                }
                while (i4 < i8) {
                    i6 = i4 + 1;
                    b5 = bArr[i4];
                    if (b5 < 0) {
                        if (b5 < -32) {
                            if (i6 < i8) {
                                throw C0161z.a();
                            }
                            i4 += 2;
                            byte b14 = bArr[i6];
                            int i16 = i9 + 1;
                            if (b5 >= -62) {
                            }
                            throw C0161z.a();
                        }
                        if (b5 >= -16) {
                            if (i6 < i8 - 1) {
                                throw C0161z.a();
                            }
                            int i17 = i4 + 2;
                            b7 = bArr[i6];
                            i4 += 3;
                            byte b15 = bArr[i17];
                            int i18 = i9 + 1;
                            if (V.i.v(b7)) {
                            }
                            throw C0161z.a();
                        }
                        if (i6 < i8 - 2) {
                            throw C0161z.a();
                        }
                        b8 = bArr[i6];
                        int i19 = i4 + 3;
                        byte b16 = bArr[i4 + 2];
                        i4 += 4;
                        byte b17 = bArr[i19];
                        int i110 = i9 + 1;
                        if (!V.i.v(b8)) {
                            if ((((b8 + 112) + (b5 << 28)) >> 30) != 0) {
                            }
                        }
                        throw C0161z.a();
                    }
                    i7 = i9 + 1;
                    cArr[i9] = (char) b5;
                    while (i6 < i8) {
                        b6 = bArr[i6];
                        if (b6 >= 0) {
                            i6++;
                            cArr[i7] = (char) b6;
                            i7++;
                        } else {
                            i9 = i7;
                            i4 = i6;
                        }
                    }
                    i9 = i7;
                    i4 = i6;
                }
                return new String(cArr, 0, i9);
            default:
                Charset charset = AbstractC0159x.f3778a;
                String str = new String(bArr, i4, i5, charset);
                if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i4, i5 + i4))) {
                    throw C0161z.a();
                }
                return str;
        }
    }

    @Override // p000a.a
    public final int H(String str, byte[] bArr, int i4, int i5) {
        int i6;
        int i7;
        char cCharAt;
        long j4;
        char c5;
        long j5;
        long j6;
        char c6;
        int i8;
        char cCharAt2;
        switch (this.f3738a) {
            case 0:
                int length = str.length();
                int i9 = i5 + i4;
                int i10 = 0;
                while (i10 < length && (i7 = i10 + i4) < i9 && (cCharAt = str.charAt(i10)) < 128) {
                    bArr[i7] = (byte) cCharAt;
                    i10++;
                }
                if (i10 == length) {
                    return i4 + length;
                }
                int i11 = i4 + i10;
                while (i10 < length) {
                    char cCharAt3 = str.charAt(i10);
                    if (cCharAt3 < 128 && i11 < i9) {
                        bArr[i11] = (byte) cCharAt3;
                        i11++;
                    } else if (cCharAt3 < 2048 && i11 <= i9 - 2) {
                        int i12 = i11 + 1;
                        bArr[i11] = (byte) ((cCharAt3 >>> 6) | 960);
                        i11 += 2;
                        bArr[i12] = (byte) ((cCharAt3 & '?') | 128);
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i11 > i9 - 3) {
                            if (i11 > i9 - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i6 = i10 + 1) == str.length() || !Character.isSurrogatePair(cCharAt3, str.charAt(i6)))) {
                                    throw new k0(i10, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i11);
                            }
                            int i13 = i10 + 1;
                            if (i13 != str.length()) {
                                char cCharAt4 = str.charAt(i13);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    bArr[i11] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i11 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i14 = i11 + 3;
                                    bArr[i11 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i11 += 4;
                                    bArr[i14] = (byte) ((codePoint & 63) | 128);
                                    i10 = i13;
                                } else {
                                    i10 = i13;
                                }
                            }
                            throw new k0(i10 - 1, length);
                        }
                        bArr[i11] = (byte) ((cCharAt3 >>> '\f') | 480);
                        int i15 = i11 + 2;
                        bArr[i11 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                        i11 += 3;
                        bArr[i15] = (byte) ((cCharAt3 & '?') | 128);
                    }
                    i10++;
                }
                return i11;
            default:
                long j7 = i4;
                long j8 = ((long) i5) + j7;
                int length2 = str.length();
                if (length2 > i5 || bArr.length - i5 < i4) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i4 + i5));
                }
                int i16 = 0;
                while (true) {
                    j4 = 1;
                    c5 = 128;
                    if (i16 < length2 && (cCharAt2 = str.charAt(i16)) < 128) {
                        i0.j(bArr, j7, (byte) cCharAt2);
                        i16++;
                        j7 = 1 + j7;
                    }
                }
                if (i16 == length2) {
                    return (int) j7;
                }
                while (i16 < length2) {
                    char cCharAt5 = str.charAt(i16);
                    if (cCharAt5 < c5 && j7 < j8) {
                        i0.j(bArr, j7, (byte) cCharAt5);
                        c6 = c5;
                        j5 = j4;
                        j6 = j7 + j4;
                    } else if (cCharAt5 >= 2048 || j7 > j8 - 2) {
                        j5 = j4;
                        if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j7 > j8 - 3) {
                            long j9 = j7;
                            if (j9 > j8 - 4) {
                                if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i8 = i16 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i8)))) {
                                    throw new k0(i16, length2);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt5 + " at index " + j9);
                            }
                            int i17 = i16 + 1;
                            if (i17 != length2) {
                                char cCharAt6 = str.charAt(i17);
                                if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                    int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                    i0.j(bArr, j9, (byte) ((codePoint2 >>> 18) | 240));
                                    c6 = 128;
                                    i0.j(bArr, j9 + j5, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                    i0.j(bArr, j9 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                    i0.j(bArr, j9 + 3, (byte) ((codePoint2 & 63) | 128));
                                    j6 = j9 + 4;
                                    i16 = i17;
                                } else {
                                    i16 = i17;
                                }
                            }
                            throw new k0(i16 - 1, length2);
                        }
                        i0.j(bArr, j7, (byte) ((cCharAt5 >>> '\f') | 480));
                        long j10 = j7;
                        i0.j(bArr, j7 + j5, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                        j6 = j10 + 3;
                        i0.j(bArr, j10 + 2, (byte) ((cCharAt5 & '?') | 128));
                        c6 = 128;
                    } else {
                        j5 = j4;
                        i0.j(bArr, j7, (byte) ((cCharAt5 >>> 6) | 960));
                        i0.j(bArr, j7 + j5, (byte) ((cCharAt5 & '?') | c5));
                        j6 = j7 + 2;
                        c6 = c5;
                    }
                    i16++;
                    c5 = c6;
                    j7 = j6;
                    j4 = j5;
                }
                return (int) j7;
        }
    }
}
