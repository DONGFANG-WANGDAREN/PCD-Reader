package io.sentry.vendor;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class Base64 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CRLF = 4;
    public static final int DEFAULT = 0;
    public static final int NO_CLOSE = 16;
    public static final int NO_PADDING = 1;
    public static final int NO_WRAP = 2;
    public static final int URL_SAFE = 8;

    public static abstract class Coder {
        public int op;
        public byte[] output;

        public abstract int maxOutputSize(int i4);

        public abstract boolean process(byte[] bArr, int i4, int i5, boolean z4);
    }

    public static class Decoder extends Coder {
        private static final int SKIP = -1;
        private final int[] alphabet;
        private int state;
        private int value;
        private static final int EQUALS = -2;
        private static final int[] DECODE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, EQUALS, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        private static final int[] DECODE_WEBSAFE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, EQUALS, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        public Decoder(int i4, byte[] bArr) {
            this.output = bArr;
            this.alphabet = (i4 & 8) == 0 ? DECODE : DECODE_WEBSAFE;
            this.state = 0;
            this.value = 0;
        }

        @Override // io.sentry.vendor.Base64.Coder
        public int maxOutputSize(int i4) {
            return ((i4 * 3) / 4) + 10;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
        @Override // io.sentry.vendor.Base64.Coder
        public boolean process(byte[] bArr, int i4, int i5, boolean z4) {
            int i6 = this.state;
            if (i6 == 6) {
                return false;
            }
            int i7 = i5 + i4;
            int i8 = this.value;
            byte[] bArr2 = this.output;
            int[] iArr = this.alphabet;
            int i9 = 0;
            int i10 = i8;
            int i11 = i6;
            int i12 = i4;
            while (i12 < i7) {
                if (i11 == 0) {
                    while (true) {
                        int i13 = i12 + 4;
                        if (i13 > i7 || (i10 = (iArr[bArr[i12] & 255] << 18) | (iArr[bArr[i12 + 1] & 255] << 12) | (iArr[bArr[i12 + 2] & 255] << 6) | iArr[bArr[i12 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i9 + 2] = (byte) i10;
                        bArr2[i9 + 1] = (byte) (i10 >> 8);
                        bArr2[i9] = (byte) (i10 >> 16);
                        i9 += 3;
                        i12 = i13;
                    }
                    if (i12 >= i7) {
                        break;
                    }
                }
                int i14 = i12 + 1;
                int i15 = iArr[bArr[i12] & 255];
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                if (i11 != 4) {
                                    if (i11 == 5 && i15 != -1) {
                                        this.state = 6;
                                        return false;
                                    }
                                } else if (i15 == EQUALS) {
                                    i11++;
                                } else if (i15 != -1) {
                                    this.state = 6;
                                    return false;
                                }
                            } else if (i15 >= 0) {
                                int i16 = i15 | (i10 << 6);
                                bArr2[i9 + 2] = (byte) i16;
                                bArr2[i9 + 1] = (byte) (i16 >> 8);
                                bArr2[i9] = (byte) (i16 >> 16);
                                i9 += 3;
                                i10 = i16;
                                i11 = 0;
                            } else if (i15 == EQUALS) {
                                bArr2[i9 + 1] = (byte) (i10 >> 2);
                                bArr2[i9] = (byte) (i10 >> 10);
                                i9 += 2;
                                i11 = 5;
                            } else if (i15 != -1) {
                                this.state = 6;
                                return false;
                            }
                        } else if (i15 >= 0) {
                            i15 |= i10 << 6;
                            i11++;
                            i10 = i15;
                        } else if (i15 == EQUALS) {
                            bArr2[i9] = (byte) (i10 >> 4);
                            i9++;
                            i11 = 4;
                        } else if (i15 != -1) {
                            this.state = 6;
                            return false;
                        }
                    } else if (i15 >= 0) {
                        i15 |= i10 << 6;
                        i11++;
                        i10 = i15;
                    } else if (i15 != -1) {
                        this.state = 6;
                        return false;
                    }
                } else if (i15 >= 0) {
                    i11++;
                    i10 = i15;
                } else if (i15 != -1) {
                    this.state = 6;
                    return false;
                }
                i12 = i14;
            }
            if (!z4) {
                this.state = i11;
                this.value = i10;
                this.op = i9;
                return true;
            }
            if (i11 == 1) {
                this.state = 6;
                return false;
            }
            if (i11 == 2) {
                bArr2[i9] = (byte) (i10 >> 4);
                i9++;
            } else if (i11 == 3) {
                int i17 = i9 + 1;
                bArr2[i9] = (byte) (i10 >> 10);
                i9 += 2;
                bArr2[i17] = (byte) (i10 >> 2);
            } else if (i11 == 4) {
                this.state = 6;
                return false;
            }
            this.state = i11;
            this.op = i9;
            return true;
        }
    }

    public static class Encoder extends Coder {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final byte[] ENCODE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        private static final byte[] ENCODE_WEBSAFE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        public static final int LINE_GROUPS = 19;
        private final byte[] alphabet;
        private int count;
        public final boolean do_cr;
        public final boolean do_newline;
        public final boolean do_padding;
        private final byte[] tail;
        int tailLen;

        public Encoder(int i4, byte[] bArr) {
            this.output = bArr;
            this.do_padding = (i4 & 1) == 0;
            boolean z4 = (i4 & 2) == 0;
            this.do_newline = z4;
            this.do_cr = (i4 & 4) != 0;
            this.alphabet = (i4 & 8) == 0 ? ENCODE : ENCODE_WEBSAFE;
            this.tail = new byte[2];
            this.tailLen = 0;
            this.count = z4 ? 19 : -1;
        }

        @Override // io.sentry.vendor.Base64.Coder
        public int maxOutputSize(int i4) {
            return ((i4 * 8) / 5) + 10;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0050  */
        @Override // io.sentry.vendor.Base64.Coder
        public boolean process(byte[] bArr, int i4, int i5, boolean z4) {
            int i6;
            int i7;
            int i8;
            int i9;
            byte b5;
            byte b6;
            byte b7;
            int i10;
            int i11;
            byte[] bArr2 = this.alphabet;
            byte[] bArr3 = this.output;
            int i12 = this.count;
            int i13 = i5 + i4;
            int i14 = this.tailLen;
            char c5 = 2;
            int i15 = 0;
            if (i14 != 1) {
                if (i14 == 2 && (i11 = i4 + 1) <= i13) {
                    byte[] bArr4 = this.tail;
                    i7 = ((bArr4[1] & 255) << 8) | ((bArr4[0] & 255) << 16) | (bArr[i4] & 255);
                    this.tailLen = 0;
                    i6 = i11;
                } else {
                    i6 = i4;
                    i7 = -1;
                }
            } else if (i4 + 2 <= i13) {
                i6 = i4 + 2;
                i7 = (bArr[i4 + 1] & 255) | ((this.tail[0] & 255) << 16) | ((bArr[i4] & 255) << 8);
                this.tailLen = 0;
            } else {
                i6 = i4;
                i7 = -1;
            }
            if (i7 != -1) {
                bArr3[0] = bArr2[(i7 >> 18) & 63];
                bArr3[1] = bArr2[(i7 >> 12) & 63];
                bArr3[2] = bArr2[(i7 >> 6) & 63];
                bArr3[3] = bArr2[i7 & 63];
                i12--;
                if (i12 == 0) {
                    if (this.do_cr) {
                        bArr3[4] = 13;
                        i10 = 5;
                    } else {
                        i10 = 4;
                    }
                    i8 = i10 + 1;
                    bArr3[i10] = 10;
                    i12 = 19;
                } else {
                    i8 = 4;
                }
            } else {
                i8 = 0;
            }
            while (true) {
                i6 += 3;
                if (i6 > i13) {
                    break;
                }
                c5 = c5;
                int i16 = ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6] & 255) << 16) | (bArr[i6 + 2] & 255);
                bArr3[i8] = bArr2[(i16 >> 18) & 63];
                bArr3[i8 + 1] = bArr2[(i16 >> 12) & 63];
                bArr3[i8 + 2] = bArr2[(i16 >> 6) & 63];
                bArr3[i8 + 3] = bArr2[i16 & 63];
                int i17 = i8 + 4;
                i12--;
                if (i12 == 0) {
                    if (this.do_cr) {
                        bArr3[i17] = 13;
                        i17 = i8 + 5;
                    }
                    i8 = i17 + 1;
                    bArr3[i17] = 10;
                    i12 = 19;
                } else {
                    i8 = i17;
                }
            }
            if (z4) {
                int i18 = this.tailLen;
                if (i6 - i18 == i13 - 1) {
                    if (i18 > 0) {
                        b7 = this.tail[0];
                        i15 = 1;
                    } else {
                        b7 = bArr[i6];
                    }
                    int i19 = (b7 & 255) << 4;
                    this.tailLen = i18 - i15;
                    bArr3[i8] = bArr2[(i19 >> 6) & 63];
                    int i20 = i8 + 2;
                    bArr3[i8 + 1] = bArr2[i19 & 63];
                    if (this.do_padding) {
                        bArr3[i20] = 61;
                        i20 = i8 + 4;
                        bArr3[i8 + 3] = 61;
                    }
                    if (this.do_newline) {
                        if (this.do_cr) {
                            bArr3[i20] = 13;
                            i20++;
                        }
                        i9 = i20 + 1;
                        bArr3[i20] = 10;
                        i8 = i9;
                    } else {
                        i8 = i20;
                    }
                } else if (i6 - i18 == i13 - 2) {
                    if (i18 > 1) {
                        b5 = this.tail[0];
                        i15 = 1;
                    } else {
                        byte b8 = bArr[i6];
                        i6++;
                        b5 = b8;
                    }
                    int i21 = (b5 & 255) << 10;
                    if (i18 > 0) {
                        b6 = this.tail[i15];
                        i15++;
                    } else {
                        b6 = bArr[i6];
                    }
                    int i22 = i21 | ((b6 & 255) << 2);
                    this.tailLen = i18 - i15;
                    bArr3[i8] = bArr2[(i22 >> 12) & 63];
                    bArr3[i8 + 1] = bArr2[(i22 >> 6) & 63];
                    int i23 = i8 + 3;
                    bArr3[i8 + 2] = bArr2[i22 & 63];
                    if (this.do_padding) {
                        bArr3[i23] = 61;
                        i23 = i8 + 4;
                    }
                    if (this.do_newline) {
                        if (this.do_cr) {
                            bArr3[i23] = 13;
                            i23++;
                        }
                        i9 = i23 + 1;
                        bArr3[i23] = 10;
                        i8 = i9;
                    } else {
                        i8 = i23;
                    }
                } else if (this.do_newline && i8 > 0 && i12 != 19) {
                    if (this.do_cr) {
                        bArr3[i8] = 13;
                        i8++;
                    }
                    i9 = i8 + 1;
                    bArr3[i8] = 10;
                    i8 = i9;
                }
            } else if (i6 == i13 - 1) {
                byte[] bArr5 = this.tail;
                int i24 = this.tailLen;
                this.tailLen = i24 + 1;
                bArr5[i24] = bArr[i6];
            } else if (i6 == i13 - 2) {
                byte[] bArr6 = this.tail;
                int i25 = this.tailLen;
                int i26 = i25 + 1;
                this.tailLen = i26;
                bArr6[i25] = bArr[i6];
                this.tailLen = i25 + 2;
                bArr6[i26] = bArr[i6 + 1];
            }
            this.op = i8;
            this.count = i12;
            return true;
        }
    }

    private Base64() {
    }

    public static byte[] decode(String str, int i4) {
        return decode(str.getBytes(), i4);
    }

    public static byte[] encode(byte[] bArr, int i4) {
        return encode(bArr, 0, bArr.length, i4);
    }

    public static String encodeToString(byte[] bArr, int i4) {
        try {
            return new String(encode(bArr, i4), "US-ASCII");
        } catch (UnsupportedEncodingException e5) {
            throw new AssertionError(e5);
        }
    }

    public static byte[] decode(byte[] bArr, int i4) {
        return decode(bArr, 0, bArr.length, i4);
    }

    public static byte[] encode(byte[] bArr, int i4, int i5, int i6) {
        Encoder encoder = new Encoder(i6, null);
        int i7 = (i5 / 3) * 4;
        if (!encoder.do_padding) {
            int i8 = i5 % 3;
            if (i8 == 1) {
                i7 += 2;
            } else if (i8 == 2) {
                i7 += 3;
            }
        } else if (i5 % 3 > 0) {
            i7 += 4;
        }
        if (encoder.do_newline && i5 > 0) {
            i7 += (((i5 - 1) / 57) + 1) * (encoder.do_cr ? 2 : 1);
        }
        encoder.output = new byte[i7];
        encoder.process(bArr, i4, i5, true);
        return encoder.output;
    }

    public static byte[] decode(byte[] bArr, int i4, int i5, int i6) {
        Decoder decoder = new Decoder(i6, new byte[(i5 * 3) / 4]);
        if (decoder.process(bArr, i4, i5, true)) {
            int i7 = decoder.op;
            byte[] bArr2 = decoder.output;
            if (i7 == bArr2.length) {
                return bArr2;
            }
            byte[] bArr3 = new byte[i7];
            System.arraycopy(bArr2, 0, bArr3, 0, i7);
            return bArr3;
        }
        throw new IllegalArgumentException("bad base-64");
    }

    public static String encodeToString(byte[] bArr, int i4, int i5, int i6) {
        try {
            return new String(encode(bArr, i4, i5, i6), "US-ASCII");
        } catch (UnsupportedEncodingException e5) {
            throw new AssertionError(e5);
        }
    }
}
