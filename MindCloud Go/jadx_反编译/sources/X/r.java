package X;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2794c;
    public byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2795e;

    public r() {
        this.f2792a = 0;
        this.d = G.f2731b;
    }

    public void a() {
        int i4;
        int i5;
        switch (this.f2792a) {
            case 0:
                int i6 = this.f2793b;
                p000a.a.u(i6 >= 0 && (i6 < (i4 = this.f2795e) || (i6 == i4 && this.f2794c == 0)));
                break;
            default:
                int i7 = this.f2794c;
                p000a.a.u(i7 >= 0 && (i7 < (i5 = this.f2793b) || (i7 == i5 && this.f2795e == 0)));
                break;
        }
    }

    public int b() {
        return ((this.f2795e - this.f2793b) * 8) - this.f2794c;
    }

    public void c() {
        if (this.f2794c == 0) {
            return;
        }
        this.f2794c = 0;
        this.f2793b++;
        a();
    }

    public boolean d(int i4) {
        int i5 = this.f2794c;
        int i6 = i4 / 8;
        int i7 = i5 + i6;
        int i8 = (this.f2795e + i4) - (i6 * 8);
        if (i8 > 7) {
            i7++;
            i8 -= 8;
        }
        while (true) {
            i5++;
            if (i5 > i7 || i7 >= this.f2793b) {
                break;
            }
            if (r(i5)) {
                i7++;
                i5 += 2;
            }
        }
        int i9 = this.f2793b;
        if (i7 >= i9) {
            return i7 == i9 && i8 == 0;
        }
        return true;
    }

    public boolean e() {
        int i4 = this.f2794c;
        int i5 = this.f2795e;
        int i6 = 0;
        while (this.f2794c < this.f2793b && !h()) {
            i6++;
        }
        boolean z4 = this.f2794c == this.f2793b;
        this.f2794c = i4;
        this.f2795e = i5;
        return !z4 && d((i6 * 2) + 1);
    }

    public int f() {
        p000a.a.u(this.f2794c == 0);
        return this.f2793b;
    }

    public int g() {
        return (this.f2793b * 8) + this.f2794c;
    }

    public boolean h() {
        switch (this.f2792a) {
            case 0:
                boolean z4 = (this.d[this.f2793b] & (128 >> this.f2794c)) != 0;
                s();
                return z4;
            case 1:
            default:
                boolean z5 = (((this.d[this.f2794c] & 255) >> this.f2795e) & 1) == 1;
                t(1);
                return z5;
            case 2:
                boolean z6 = (this.d[this.f2794c] & (128 >> this.f2795e)) != 0;
                s();
                return z6;
        }
    }

    public int i(int i4) {
        switch (this.f2792a) {
            case 0:
                if (i4 == 0) {
                    return 0;
                }
                this.f2794c += i4;
                int i5 = 0;
                while (true) {
                    int i6 = this.f2794c;
                    if (i6 <= 8) {
                        byte[] bArr = this.d;
                        int i7 = this.f2793b;
                        int i8 = ((-1) >>> (32 - i4)) & (i5 | ((bArr[i7] & 255) >> (8 - i6)));
                        if (i6 == 8) {
                            this.f2794c = 0;
                            this.f2793b = i7 + 1;
                        }
                        a();
                        return i8;
                    }
                    int i9 = i6 - 8;
                    this.f2794c = i9;
                    byte[] bArr2 = this.d;
                    int i10 = this.f2793b;
                    this.f2793b = i10 + 1;
                    i5 |= (bArr2[i10] & 255) << i9;
                }
                break;
            case 1:
            default:
                int i11 = this.f2794c;
                int iMin = Math.min(i4, 8 - this.f2795e);
                byte[] bArr3 = this.d;
                int i12 = i11 + 1;
                int i13 = ((bArr3[i11] & 255) >> this.f2795e) & (255 >> (8 - iMin));
                while (iMin < i4) {
                    i13 |= (bArr3[i12] & 255) << iMin;
                    iMin += 8;
                    i12++;
                }
                int i14 = i13 & ((-1) >>> (32 - i4));
                t(i4);
                return i14;
            case 2:
                this.f2795e += i4;
                int i15 = 0;
                while (true) {
                    int i16 = this.f2795e;
                    int i17 = 2;
                    if (i16 <= 8) {
                        byte[] bArr4 = this.d;
                        int i18 = this.f2794c;
                        int i19 = ((-1) >>> (32 - i4)) & (i15 | ((bArr4[i18] & 255) >> (8 - i16)));
                        if (i16 == 8) {
                            this.f2795e = 0;
                            this.f2794c = i18 + (r(i18 + 1) ? 2 : 1);
                        }
                        a();
                        return i19;
                    }
                    int i20 = i16 - 8;
                    this.f2795e = i20;
                    byte[] bArr5 = this.d;
                    int i21 = this.f2794c;
                    i15 |= (bArr5[i21] & 255) << i20;
                    if (!r(i21 + 1)) {
                        i17 = 1;
                    }
                    this.f2794c = i21 + i17;
                }
                break;
        }
    }

    public void j(byte[] bArr, int i4) {
        int i5 = i4 >> 3;
        for (int i6 = 0; i6 < i5; i6++) {
            byte[] bArr2 = this.d;
            int i7 = this.f2793b;
            int i8 = i7 + 1;
            this.f2793b = i8;
            byte b5 = bArr2[i7];
            int i9 = this.f2794c;
            byte b6 = (byte) (b5 << i9);
            bArr[i6] = b6;
            bArr[i6] = (byte) (((255 & bArr2[i8]) >> (8 - i9)) | b6);
        }
        int i10 = i4 & 7;
        if (i10 == 0) {
            return;
        }
        byte b7 = (byte) (bArr[i5] & (255 >> i10));
        bArr[i5] = b7;
        int i11 = this.f2794c;
        if (i11 + i10 > 8) {
            byte[] bArr3 = this.d;
            int i12 = this.f2793b;
            this.f2793b = i12 + 1;
            bArr[i5] = (byte) (b7 | ((bArr3[i12] & 255) << i11));
            this.f2794c = i11 - 8;
        }
        int i13 = this.f2794c + i10;
        this.f2794c = i13;
        byte[] bArr4 = this.d;
        int i14 = this.f2793b;
        bArr[i5] = (byte) (((byte) (((255 & bArr4[i14]) >> (8 - i13)) << (8 - i10))) | bArr[i5]);
        if (i13 == 8) {
            this.f2794c = 0;
            this.f2793b = i14 + 1;
        }
        a();
    }

    public long k(int i4) {
        if (i4 <= 32) {
            int i5 = i(i4);
            String str = G.f2730a;
            return 4294967295L & ((long) i5);
        }
        int i6 = i(i4 - 32);
        int i7 = i(32);
        String str2 = G.f2730a;
        return (4294967295L & ((long) i7)) | ((((long) i6) & 4294967295L) << 32);
    }

    public void l(byte[] bArr, int i4) {
        p000a.a.u(this.f2794c == 0);
        System.arraycopy(this.d, this.f2793b, bArr, 0, i4);
        this.f2793b += i4;
        a();
    }

    public int m() {
        int i4 = 0;
        while (!h()) {
            i4++;
        }
        return ((1 << i4) - 1) + (i4 > 0 ? i(i4) : 0);
    }

    public int n() {
        int iM = m();
        return ((iM + 1) / 2) * (iM % 2 == 0 ? -1 : 1);
    }

    public void o(s sVar) {
        p(sVar.f2798a, sVar.f2800c);
        q(sVar.f2799b * 8);
    }

    public void p(byte[] bArr, int i4) {
        this.d = bArr;
        this.f2793b = 0;
        this.f2794c = 0;
        this.f2795e = i4;
    }

    public void q(int i4) {
        int i5 = i4 / 8;
        this.f2793b = i5;
        this.f2794c = i4 - (i5 * 8);
        a();
    }

    public boolean r(int i4) {
        if (2 > i4 || i4 >= this.f2793b) {
            return false;
        }
        byte[] bArr = this.d;
        return bArr[i4] == 3 && bArr[i4 + (-2)] == 0 && bArr[i4 - 1] == 0;
    }

    public void s() {
        switch (this.f2792a) {
            case 0:
                int i4 = this.f2794c + 1;
                this.f2794c = i4;
                if (i4 == 8) {
                    this.f2794c = 0;
                    this.f2793b++;
                }
                a();
                break;
            default:
                int i5 = this.f2795e + 1;
                this.f2795e = i5;
                if (i5 == 8) {
                    this.f2795e = 0;
                    int i6 = this.f2794c;
                    this.f2794c = i6 + (r(i6 + 1) ? 2 : 1);
                }
                a();
                break;
        }
    }

    public void t(int i4) {
        int i5;
        switch (this.f2792a) {
            case 0:
                int i6 = i4 / 8;
                int i7 = this.f2793b + i6;
                this.f2793b = i7;
                int i8 = (i4 - (i6 * 8)) + this.f2794c;
                this.f2794c = i8;
                if (i8 > 7) {
                    this.f2793b = i7 + 1;
                    this.f2794c = i8 - 8;
                }
                a();
                break;
            case 1:
            default:
                int i9 = i4 / 8;
                int i10 = this.f2794c + i9;
                this.f2794c = i10;
                int i11 = (i4 - (i9 * 8)) + this.f2795e;
                this.f2795e = i11;
                boolean z4 = true;
                if (i11 > 7) {
                    this.f2794c = i10 + 1;
                    this.f2795e = i11 - 8;
                }
                int i12 = this.f2794c;
                if (i12 < 0 || (i12 >= (i5 = this.f2793b) && (i12 != i5 || this.f2795e != 0))) {
                    z4 = false;
                }
                p000a.a.u(z4);
                break;
            case 2:
                int i13 = this.f2794c;
                int i14 = i4 / 8;
                int i15 = i13 + i14;
                this.f2794c = i15;
                int i16 = (i4 - (i14 * 8)) + this.f2795e;
                this.f2795e = i16;
                if (i16 > 7) {
                    this.f2794c = i15 + 1;
                    this.f2795e = i16 - 8;
                }
                while (true) {
                    i13++;
                    if (i13 > this.f2794c) {
                        a();
                        break;
                    } else if (r(i13)) {
                        this.f2794c++;
                        i13 += 2;
                    }
                }
                break;
        }
    }

    public void u(int i4) {
        p000a.a.u(this.f2794c == 0);
        this.f2793b += i4;
        a();
    }

    public r(byte[] bArr) {
        this.f2792a = 3;
        this.d = bArr;
        this.f2793b = bArr.length;
    }

    public r(byte[] bArr, int i4, int i5) {
        this.f2792a = 2;
        this.d = bArr;
        this.f2794c = i4;
        this.f2793b = i5;
        this.f2795e = 0;
        a();
    }

    public r(byte[] bArr, int i4) {
        this.f2792a = 0;
        this.d = bArr;
        this.f2795e = i4;
    }

    public r(int i4, int i5) {
        this.f2792a = 1;
        this.f2793b = i4;
        this.f2794c = i5;
        this.d = new byte[(i5 * 2) - 1];
        this.f2795e = 0;
    }
}
