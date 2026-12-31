package V;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2470c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2472f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f2474i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2475j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2477l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2478m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2479o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2480p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f2481q;

    public s(int i4, int i5, float f3, float f5, int i6, boolean z4) {
        this.f2468a = i4;
        this.f2469b = i5;
        this.f2470c = f3;
        this.d = f5;
        this.f2471e = i4 / i6;
        this.f2472f = i4 / 400;
        int i7 = i4 / 65;
        this.g = i7;
        this.f2473h = i7 * 2;
        this.f2474i = z4 ? new p(this) : new r(this);
    }

    public final void a(int i4, int i5) {
        q qVar = this.f2474i;
        qVar.b(i5);
        Object objO = qVar.o();
        int i6 = this.f2469b;
        System.arraycopy(objO, i4 * i6, qVar.p(), this.f2476k * i6, i6 * i5);
        this.f2476k += i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        float f3;
        int iQ;
        double d;
        int i4;
        int i5;
        int i6;
        int iRound;
        int i7;
        int i8;
        long j4;
        long j5;
        int i9 = this.f2476k;
        float f5 = this.f2470c;
        float f6 = this.d;
        double d5 = f5 / f6;
        float f7 = this.f2471e * f6;
        int i10 = this.f2468a;
        int i11 = 1;
        q qVar = this.f2474i;
        int i12 = this.f2469b;
        if (d5 > 1.0000100135803223d || d5 < 0.9999899864196777d) {
            int i13 = this.f2475j;
            int i14 = this.f2473h;
            if (i13 >= i14) {
                int i15 = 0;
                while (true) {
                    int i16 = this.f2479o;
                    if (i16 > 0) {
                        int iMin = Math.min(i14, i16);
                        a(i15, iMin);
                        this.f2479o -= iMin;
                        i15 += iMin;
                        f3 = f7;
                        d = d5;
                        i6 = i11;
                        i4 = i14;
                    } else {
                        int i17 = i10 > 4000 ? i10 / 4000 : i11;
                        int i18 = this.g;
                        int i19 = this.f2472f;
                        if (i12 == i11 && i17 == i11) {
                            iQ = qVar.j(i15, i19, i18);
                            f3 = f7;
                        } else {
                            qVar.i(i15, i17);
                            f3 = f7;
                            int iQ2 = qVar.q(i19 / i17, i18 / i17);
                            if (i17 != i11) {
                                int i20 = iQ2 * i17;
                                int i21 = i17 * 4;
                                int i22 = i20 - i21;
                                int i23 = i20 + i21;
                                if (i22 >= i19) {
                                    i19 = i22;
                                }
                                if (i23 <= i18) {
                                    i18 = i23;
                                }
                                if (i12 == i11) {
                                    iQ = qVar.j(i15, i19, i18);
                                } else {
                                    qVar.i(i15, i11);
                                    iQ = qVar.q(i19, i18);
                                }
                            } else {
                                iQ = iQ2;
                            }
                        }
                        int i24 = qVar.c() ? this.f2480p : iQ;
                        qVar.n();
                        this.f2480p = iQ;
                        if (d5 > 1.0d) {
                            if (d5 >= 2.0d) {
                                double d6 = (((double) i24) / (d5 - 1.0d)) + this.f2481q;
                                iRound = (int) Math.round(d6);
                                d = d5;
                                this.f2481q = d6 - ((double) iRound);
                                qVar = qVar;
                            } else {
                                d = d5;
                                double d7 = (((2.0d - d) * ((double) i24)) / (d - 1.0d)) + this.f2481q;
                                int iRound2 = (int) Math.round(d7);
                                this.f2479o = iRound2;
                                this.f2481q = d7 - ((double) iRound2);
                                iRound = i24;
                            }
                            qVar.b(iRound);
                            int i25 = i14;
                            int i26 = iRound;
                            qVar.h(i26, this.f2469b, this.f2476k, i15, i15 + i24);
                            this.f2476k += i26;
                            i15 = i24 + i26 + i15;
                            i4 = i25;
                            i6 = i11;
                        } else {
                            d = d5;
                            int i27 = i11;
                            i4 = i14;
                            if (d < 0.5d) {
                                double d8 = ((((double) i24) * d) / (1.0d - d)) + this.f2481q;
                                int iRound3 = (int) Math.round(d8);
                                this.f2481q = d8 - ((double) iRound3);
                                i5 = iRound3;
                            } else {
                                double d9 = ((((d * 2.0d) - 1.0d) * ((double) i24)) / (1.0d - d)) + this.f2481q;
                                int iRound4 = (int) Math.round(d9);
                                this.f2479o = iRound4;
                                this.f2481q = d9 - ((double) iRound4);
                                i5 = i24;
                            }
                            int i28 = i24 + i5;
                            qVar.b(i28);
                            i6 = i27;
                            System.arraycopy(qVar.o(), i15 * i12, qVar.p(), this.f2476k * i12, i24 * i12);
                            int i29 = i15;
                            qVar.h(i5, this.f2469b, this.f2476k + i24, i24 + i15, i29);
                            this.f2476k += i28;
                            i15 = i29 + i5;
                        }
                    }
                    if (i15 + i4 > i13) {
                        break;
                    }
                    i14 = i4;
                    f7 = f3;
                    i11 = i6;
                    d5 = d;
                }
                int i30 = this.f2475j - i15;
                System.arraycopy(qVar.o(), i15 * i12, qVar.o(), 0, i30 * i12);
                this.f2475j = i30;
            }
            if (f3 != 1.0f || this.f2476k == i9) {
            }
            long j6 = (long) (i10 / f3);
            long j7 = i10;
            while (j6 != 0 && j7 != 0 && j6 % 2 == 0 && j7 % 2 == 0) {
                j6 /= 2;
                j7 /= 2;
            }
            int i31 = this.f2476k - i9;
            qVar.k(i31);
            System.arraycopy(qVar.p(), i9 * i12, qVar.g(), this.f2477l * i12, i31 * i12);
            this.f2476k = i9;
            this.f2477l += i31;
            int i32 = 0;
            while (true) {
                i7 = this.f2477l - 1;
                if (i32 >= i7) {
                    break;
                }
                while (true) {
                    i8 = this.f2478m + 1;
                    j4 = i8;
                    long j8 = j4 * j6;
                    j5 = this.n;
                    if (j8 <= j5 * j7) {
                        break;
                    }
                    int i33 = i6;
                    qVar.b(i33);
                    qVar.e(i32, j7, j6);
                    this.n += i33;
                    this.f2476k += i33;
                }
                int i34 = i6;
                this.f2478m = i8;
                if (j4 == j7) {
                    this.f2478m = 0;
                    p000a.a.u(j5 == j6 ? i34 : 0);
                    this.n = 0;
                }
                i32++;
                i6 = i34;
            }
            if (i7 == 0) {
                return;
            }
            System.arraycopy(qVar.g(), i7 * i12, qVar.g(), 0, (this.f2477l - i7) * i12);
            this.f2477l -= i7;
            return;
        }
        a(0, this.f2475j);
        this.f2475j = 0;
        f3 = f7;
        i6 = 1;
        if (f3 != 1.0f) {
        }
    }
}
