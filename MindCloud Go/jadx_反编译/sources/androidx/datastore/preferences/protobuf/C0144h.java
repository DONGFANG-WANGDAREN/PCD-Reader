package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0144h extends AbstractC0146j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f3719c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3721f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3723i = Integer.MAX_VALUE;

    public C0144h(byte[] bArr, int i4, int i5, boolean z4) {
        this.f3719c = bArr;
        this.d = i5 + i4;
        this.f3721f = i4;
        this.g = i4;
    }

    public final long A() throws C0161z {
        int i4 = this.f3721f;
        if (this.d - i4 < 8) {
            throw C0161z.e();
        }
        this.f3721f = i4 + 8;
        byte[] bArr = this.f3719c;
        return ((((long) bArr[i4 + 7]) & 255) << 56) | (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
    }

    public final int B() {
        int i4;
        int i5 = this.f3721f;
        int i6 = this.d;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f3719c;
            byte b5 = bArr[i5];
            if (b5 >= 0) {
                this.f3721f = i7;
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
                this.f3721f = i8;
                return i4;
            }
        }
        return (int) D();
    }

    public final long C() {
        long j4;
        long j5;
        long j6;
        long j7;
        int i4 = this.f3721f;
        int i5 = this.d;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f3719c;
            byte b5 = bArr[i4];
            if (b5 >= 0) {
                this.f3721f = i6;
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
                this.f3721f = i7;
                return j4;
            }
        }
        return D();
    }

    public final long D() throws C0161z {
        long j4 = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            int i5 = this.f3721f;
            if (i5 == this.d) {
                throw C0161z.e();
            }
            this.f3721f = i5 + 1;
            byte b5 = this.f3719c[i5];
            j4 |= ((long) (b5 & 127)) << i4;
            if ((b5 & 128) == 0) {
                return j4;
            }
        }
        throw C0161z.c();
    }

    public final void E() {
        int i4 = this.d + this.f3720e;
        this.d = i4;
        int i5 = i4 - this.g;
        int i6 = this.f3723i;
        if (i5 <= i6) {
            this.f3720e = 0;
            return;
        }
        int i7 = i5 - i6;
        this.f3720e = i7;
        this.d = i4 - i7;
    }

    public final void F(int i4) throws C0161z {
        if (i4 >= 0) {
            int i5 = this.d;
            int i6 = this.f3721f;
            if (i4 <= i5 - i6) {
                this.f3721f = i6 + i4;
                return;
            }
        }
        if (i4 >= 0) {
            throw C0161z.e();
        }
        throw C0161z.d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final void a(int i4) throws C0161z {
        if (this.f3722h != i4) {
            throw new C0161z("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int b() {
        return this.f3721f - this.g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final boolean c() {
        return this.f3721f == this.d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final void d(int i4) {
        this.f3723i = i4;
        E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int e(int i4) throws C0161z {
        if (i4 < 0) {
            throw C0161z.d();
        }
        int iB = b() + i4;
        if (iB < 0) {
            throw new C0161z("Failed to parse the message.");
        }
        int i5 = this.f3723i;
        if (iB > i5) {
            throw C0161z.e();
        }
        this.f3723i = iB;
        E();
        return i5;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final boolean f() {
        return C() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final C0143g g() throws C0161z {
        byte[] bArrCopyOfRange;
        int iB = B();
        byte[] bArr = this.f3719c;
        if (iB > 0) {
            int i4 = this.d;
            int i5 = this.f3721f;
            if (iB <= i4 - i5) {
                C0143g c0143gC = C0143g.c(bArr, i5, iB);
                this.f3721f += iB;
                return c0143gC;
            }
        }
        if (iB == 0) {
            return C0143g.f3716m;
        }
        if (iB > 0) {
            int i6 = this.d;
            int i7 = this.f3721f;
            if (iB <= i6 - i7) {
                int i8 = iB + i7;
                this.f3721f = i8;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i7, i8);
            } else {
                if (iB <= 0) {
                    throw C0161z.e();
                }
                if (iB == 0) {
                    throw C0161z.d();
                }
                bArrCopyOfRange = AbstractC0159x.f3779b;
            }
        } else {
            if (iB <= 0) {
                throw C0161z.e();
            }
            if (iB == 0) {
                throw C0161z.d();
            }
            bArrCopyOfRange = AbstractC0159x.f3779b;
        }
        C0143g c0143g = C0143g.f3716m;
        return new C0143g(bArrCopyOfRange);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final double h() {
        return Double.longBitsToDouble(A());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int i() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int j() {
        return z();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final long k() {
        return A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final float l() {
        return Float.intBitsToFloat(z());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int m() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final long n() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int o() {
        return z();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final long p() {
        return A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int q() {
        int iB = B();
        return (-(iB & 1)) ^ (iB >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final long r() {
        long jC = C();
        return (-(jC & 1)) ^ (jC >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final String s() throws C0161z {
        int iB = B();
        if (iB > 0) {
            int i4 = this.d;
            int i5 = this.f3721f;
            if (iB <= i4 - i5) {
                String str = new String(this.f3719c, i5, iB, AbstractC0159x.f3778a);
                this.f3721f += iB;
                return str;
            }
        }
        if (iB == 0) {
            return "";
        }
        if (iB < 0) {
            throw C0161z.d();
        }
        throw C0161z.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final String t() throws C0161z {
        int iB = B();
        if (iB > 0) {
            int i4 = this.d;
            int i5 = this.f3721f;
            if (iB <= i4 - i5) {
                String strG = l0.f3747a.G(this.f3719c, i5, iB);
                this.f3721f += iB;
                return strG;
            }
        }
        if (iB == 0) {
            return "";
        }
        if (iB <= 0) {
            throw C0161z.d();
        }
        throw C0161z.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int u() throws C0161z {
        if (c()) {
            this.f3722h = 0;
            return 0;
        }
        int iB = B();
        this.f3722h = iB;
        if ((iB >>> 3) != 0) {
            return iB;
        }
        throw new C0161z("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final int v() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final long w() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0146j
    public final boolean x(int i4) throws C0161z {
        int i5 = i4 & 7;
        int i6 = 0;
        if (i5 != 0) {
            if (i5 == 1) {
                F(8);
                return true;
            }
            if (i5 == 2) {
                F(B());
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
            F(4);
            return true;
        }
        int i7 = this.d - this.f3721f;
        byte[] bArr = this.f3719c;
        if (i7 >= 10) {
            while (i6 < 10) {
                int i8 = this.f3721f;
                this.f3721f = i8 + 1;
                if (bArr[i8] < 0) {
                    i6++;
                }
            }
            throw C0161z.c();
        }
        while (i6 < 10) {
            int i9 = this.f3721f;
            if (i9 == this.d) {
                throw C0161z.e();
            }
            this.f3721f = i9 + 1;
            if (bArr[i9] < 0) {
                i6++;
            }
        }
        throw C0161z.c();
        return true;
    }

    public final int z() throws C0161z {
        int i4 = this.f3721f;
        if (this.d - i4 < 4) {
            throw C0161z.e();
        }
        this.f3721f = i4 + 4;
        byte[] bArr = this.f3719c;
        return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
    }
}
