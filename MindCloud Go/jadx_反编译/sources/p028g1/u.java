package p028g1;

import M.j;
import T0.C0075a;
import U.C0090o;
import U.C0091p;
import U.H;
import X.G;
import X.r;
import X.s;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import k2.a;
import p091v2.I;
import p091v2.a0;
import p092v3.d;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class u implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F f5611f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5613i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5616l;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5618o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5622s;
    public boolean u;
    public int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f5607a = new s(new byte[15], 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f5608b = new r();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f5609c = new s();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0075a f5619p = new C0075a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5620q = -2147483647;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5621r = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f5623t = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5614j = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5617m = true;
    public double g = -9.223372036854776E18d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f5612h = -9.223372036854776E18d;

    @Override // p028g1.h
    public final void a() {
        this.d = 0;
        this.f5616l = 0;
        this.f5607a.J(2);
        this.n = 0;
        this.f5618o = 0;
        this.f5620q = -2147483647;
        this.f5621r = -1;
        this.f5622s = 0;
        this.f5623t = -1L;
        this.u = false;
        this.f5613i = false;
        this.f5617m = true;
        this.f5614j = true;
        this.g = -9.223372036854776E18d;
        this.f5612h = -9.223372036854776E18d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:155:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:159:0x02db  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b9  */
    /* JADX WARN: Instruction removed from duplicated block: B:155:0x02c0, please report this as an issue */
    @Override // p028g1.h
    public final void e(s sVar) throws H {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        char c5;
        byte[] bArr;
        long j4;
        long j5;
        a0 a0VarO;
        int i9;
        long j6;
        boolean z4;
        int i10;
        this.f5611f.getClass();
        while (sVar.a() > 0) {
            int i11 = this.d;
            int i12 = 8;
            int i13 = 3;
            int i14 = 1;
            if (i11 != 0) {
                s sVar2 = this.f5609c;
                C0075a c0075a = this.f5619p;
                if (i11 == 1) {
                    int iA = sVar.a();
                    s sVar3 = this.f5607a;
                    int iMin = Math.min(iA, sVar3.a());
                    sVar.k(sVar3.f2798a, sVar3.f2799b, iMin);
                    sVar3.N(iMin);
                    if (sVar3.a() == 0) {
                        int i15 = sVar3.f2800c;
                        byte[] bArr2 = sVar3.f2798a;
                        r rVar = this.f5608b;
                        rVar.p(bArr2, i15);
                        rVar.f();
                        int iB = a.B(rVar, 3, 8, 8);
                        c0075a.f1836l = iB;
                        if (iB != -1) {
                            p000a.a.i(Math.max(Math.max(2, 8), 32) <= 63);
                            d.b(d.b(3L, 255L), 4294967296L);
                            if (rVar.b() < 2) {
                                j6 = -1;
                            } else {
                                long jK = rVar.k(2);
                                if (jK == 3) {
                                    if (rVar.b() >= 8) {
                                        long jK2 = rVar.k(8);
                                        jK += jK2;
                                        if (jK2 == 255) {
                                            if (rVar.b() >= 32) {
                                                jK = rVar.k(32) + jK;
                                            }
                                        }
                                    }
                                    j6 = -1;
                                }
                                j6 = jK;
                            }
                            c0075a.f1837m = j6;
                            if (j6 == -1) {
                                z4 = false;
                            } else {
                                if (j6 > 16) {
                                    throw H.c("Contains sub-stream with an invalid packet label " + c0075a.f1837m);
                                }
                                if (j6 == 0) {
                                    int i16 = c0075a.f1836l;
                                    if (i16 == 1) {
                                        throw H.a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                    }
                                    if (i16 == 2) {
                                        throw H.a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                    }
                                    if (i16 == 17) {
                                        throw H.a(null, "AudioTruncation packet with invalid packet label 0");
                                    }
                                }
                                int iB2 = a.B(rVar, 11, 24, 24);
                                c0075a.n = iB2;
                                if (iB2 != -1) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            }
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            i10 = 0;
                            this.n = 0;
                            this.f5618o = c0075a.n + i15 + this.f5618o;
                        } else {
                            i10 = 0;
                        }
                        if (z4) {
                            sVar3.M(i10);
                            this.f5611f.e(sVar3.f2800c, sVar3);
                            sVar3.J(2);
                            sVar2.J(c0075a.n);
                            this.f5617m = true;
                            this.d = 2;
                        } else {
                            int i17 = sVar3.f2800c;
                            if (i17 < 15) {
                                sVar3.L(i17 + 1);
                                this.f5617m = false;
                            }
                        }
                    } else {
                        this.f5617m = false;
                    }
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException();
                    }
                    int i18 = c0075a.f1836l;
                    if (i18 == 1 || i18 == 17) {
                        int i19 = sVar.f2799b;
                        int iMin2 = Math.min(sVar.a(), sVar2.a());
                        sVar.k(sVar2.f2798a, sVar2.f2799b, iMin2);
                        sVar2.N(iMin2);
                        sVar.M(i19);
                    }
                    int iMin3 = Math.min(sVar.a(), c0075a.n - this.n);
                    this.f5611f.e(iMin3, sVar);
                    int i20 = this.n + iMin3;
                    this.n = i20;
                    if (i20 != c0075a.n) {
                        continue;
                    } else {
                        int i21 = c0075a.f1836l;
                        if (i21 == 1) {
                            byte[] bArr3 = sVar2.f2798a;
                            r rVar2 = new r(bArr3, bArr3.length);
                            int i22 = rVar2.i(8);
                            int i23 = rVar2.i(5);
                            if (i23 != 31) {
                                switch (i23) {
                                    case 0:
                                        i7 = 96000;
                                        break;
                                    case 1:
                                        i7 = 88200;
                                        break;
                                    case 2:
                                        i7 = 64000;
                                        break;
                                    case 3:
                                        i7 = 48000;
                                        break;
                                    case 4:
                                        i7 = 44100;
                                        break;
                                    case j.STRING_FIELD_NUMBER /* 5 */:
                                        i7 = 32000;
                                        break;
                                    case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        i7 = 24000;
                                        break;
                                    case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                        i7 = 22050;
                                        break;
                                    case 8:
                                        i7 = 16000;
                                        break;
                                    case 9:
                                        i7 = 12000;
                                        break;
                                    case 10:
                                        i7 = 11025;
                                        break;
                                    case 11:
                                        i7 = 8000;
                                        break;
                                    case 12:
                                        i7 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw H.c("Unsupported sampling rate index " + i23);
                                    case SentryLockReason.ANY /* 15 */:
                                        i7 = 57600;
                                        break;
                                    case 16:
                                        i7 = 51200;
                                        break;
                                    case 17:
                                        i7 = 40000;
                                        break;
                                    case 18:
                                        i7 = 38400;
                                        break;
                                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                                        i7 = 34150;
                                        break;
                                    case 20:
                                        i7 = 28800;
                                        break;
                                    case 21:
                                        i7 = 25600;
                                        break;
                                    case 22:
                                        i7 = 20000;
                                        break;
                                    case 23:
                                        i7 = 19200;
                                        break;
                                    case 24:
                                        i7 = 17075;
                                        break;
                                    case 25:
                                        i7 = 14400;
                                        break;
                                    case 26:
                                        i7 = 12800;
                                        break;
                                    case 27:
                                        i7 = 9600;
                                        break;
                                }
                            } else {
                                i7 = rVar2.i(24);
                            }
                            int i24 = rVar2.i(3);
                            if (i24 == 0) {
                                i8 = 768;
                            } else if (i24 == 1) {
                                i8 = 1024;
                            } else if (i24 == 2 || i24 == 3) {
                                i8 = 2048;
                            } else {
                                if (i24 != 4) {
                                    throw H.c("Unsupported coreSbrFrameLengthIndex " + i24);
                                }
                                i8 = 4096;
                            }
                            int i25 = i8;
                            if (i24 == 0 || i24 == 1) {
                                c5 = 0;
                            } else if (i24 == 2) {
                                c5 = 2;
                            } else if (i24 == 3) {
                                c5 = 3;
                            } else {
                                if (i24 != 4) {
                                    throw H.c("Unsupported coreSbrFrameLengthIndex " + i24);
                                }
                                c5 = 1;
                            }
                            rVar2.t(2);
                            a.O(rVar2);
                            int i26 = rVar2.i(5);
                            int i27 = 0;
                            int iB3 = 0;
                            while (true) {
                                int i28 = i14;
                                int i29 = 16;
                                if (i27 < i26 + 1) {
                                    int i30 = rVar2.i(3);
                                    iB3 = a.B(rVar2, 5, 8, 16) + 1 + iB3;
                                    if ((i30 == 0 || i30 == 2) && rVar2.h()) {
                                        a.O(rVar2);
                                    }
                                    i27++;
                                    i14 = i28;
                                } else {
                                    int iB4 = a.B(rVar2, 4, 8, 16) + 1;
                                    rVar2.s();
                                    int i31 = 0;
                                    while (true) {
                                        double d = 2.0d;
                                        if (i31 < iB4) {
                                            int i32 = rVar2.i(2);
                                            if (i32 == 0) {
                                                rVar2.t(i13);
                                                if (rVar2.h()) {
                                                    rVar2.t(13);
                                                }
                                                if (c5 > 0) {
                                                    a.N(rVar2);
                                                }
                                            } else if (i32 == i28) {
                                                rVar2.t(i13);
                                                boolean zH = rVar2.h();
                                                if (zH) {
                                                    rVar2.t(13);
                                                }
                                                if (zH) {
                                                    rVar2.s();
                                                }
                                                if (c5 > 0) {
                                                    a.N(rVar2);
                                                    i9 = rVar2.i(2);
                                                } else {
                                                    i9 = 0;
                                                }
                                                if (i9 > 0) {
                                                    rVar2.t(6);
                                                    int i33 = rVar2.i(2);
                                                    rVar2.t(4);
                                                    if (rVar2.h()) {
                                                        rVar2.t(5);
                                                    }
                                                    if (i9 == 2 || i9 == i13) {
                                                        rVar2.t(6);
                                                    }
                                                    if (i33 == 2) {
                                                        rVar2.s();
                                                    }
                                                }
                                                int iFloor = ((int) Math.floor(Math.log(iB3 - 1) / Math.log(2.0d))) + 1;
                                                int i34 = rVar2.i(2);
                                                if (i34 > 0 && rVar2.h()) {
                                                    rVar2.t(iFloor);
                                                }
                                                if (rVar2.h()) {
                                                    rVar2.t(iFloor);
                                                }
                                                if (c5 == 0 && i34 == 0) {
                                                    rVar2.s();
                                                }
                                            } else if (i32 == i13) {
                                                a.B(rVar2, 4, i12, i29);
                                                int iB5 = a.B(rVar2, 4, i12, i29);
                                                if (rVar2.h()) {
                                                    a.B(rVar2, i12, i29, 0);
                                                }
                                                rVar2.s();
                                                if (iB5 > 0) {
                                                    rVar2.t(iB5 * 8);
                                                }
                                            }
                                            i31++;
                                            i12 = 8;
                                            i13 = 3;
                                            i29 = 16;
                                            i28 = 1;
                                        } else {
                                            if (rVar2.h()) {
                                                int i35 = 8;
                                                int iB6 = a.B(rVar2, 2, 4, 8) + 1;
                                                int i36 = 0;
                                                bArr = null;
                                                while (i36 < iB6) {
                                                    int iB7 = a.B(rVar2, 4, i35, 16);
                                                    int iB8 = a.B(rVar2, 4, i35, 16);
                                                    if (iB7 == 7) {
                                                        int i37 = rVar2.i(4) + 1;
                                                        rVar2.t(4);
                                                        byte[] bArr4 = new byte[i37];
                                                        for (int i38 = 0; i38 < i37; i38++) {
                                                            bArr4[i38] = (byte) rVar2.i(i35);
                                                        }
                                                        bArr = bArr4;
                                                    } else {
                                                        rVar2.t(iB8 * i35);
                                                    }
                                                    i36++;
                                                    i35 = 8;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (i7) {
                                                case 14700:
                                                case 16000:
                                                    d = 3.0d;
                                                    this.f5620q = (int) (((double) i7) * d);
                                                    this.f5621r = (int) (((double) i25) * d);
                                                    j4 = this.f5623t;
                                                    j5 = c0075a.f1837m;
                                                    if (j4 != j5) {
                                                        this.f5623t = j5;
                                                        String strConcat = i22 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(i22))) : "mhm1";
                                                        if (bArr != null || bArr.length <= 0) {
                                                            a0VarO = null;
                                                        } else {
                                                            a0VarO = I.o(G.f2731b, bArr);
                                                        }
                                                        C0090o c0090o = new C0090o();
                                                        c0090o.f2220a = this.f5610e;
                                                        c0090o.f2229l = U.G.n("video/mp2t");
                                                        c0090o.f2230m = U.G.n("audio/mhm1");
                                                        c0090o.f2212F = this.f5620q;
                                                        c0090o.f2227j = strConcat;
                                                        c0090o.f2232p = a0VarO;
                                                        this.f5611f.a(new C0091p(c0090o));
                                                    }
                                                    i5 = 1;
                                                    this.u = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.f5620q = (int) (((double) i7) * d);
                                                    this.f5621r = (int) (((double) i25) * d);
                                                    j4 = this.f5623t;
                                                    j5 = c0075a.f1837m;
                                                    if (j4 != j5) {
                                                        this.f5623t = j5;
                                                        if (i22 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            a0VarO = null;
                                                        } else {
                                                            a0VarO = null;
                                                        }
                                                        C0090o c0090o2 = new C0090o();
                                                        c0090o2.f2220a = this.f5610e;
                                                        c0090o2.f2229l = U.G.n("video/mp2t");
                                                        c0090o2.f2230m = U.G.n("audio/mhm1");
                                                        c0090o2.f2212F = this.f5620q;
                                                        c0090o2.f2227j = strConcat;
                                                        c0090o2.f2232p = a0VarO;
                                                        this.f5611f.a(new C0091p(c0090o2));
                                                    }
                                                    i5 = 1;
                                                    this.u = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d = 1.5d;
                                                    this.f5620q = (int) (((double) i7) * d);
                                                    this.f5621r = (int) (((double) i25) * d);
                                                    j4 = this.f5623t;
                                                    j5 = c0075a.f1837m;
                                                    if (j4 != j5) {
                                                        this.f5623t = j5;
                                                        if (i22 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            a0VarO = null;
                                                        } else {
                                                            a0VarO = null;
                                                        }
                                                        C0090o c0090o3 = new C0090o();
                                                        c0090o3.f2220a = this.f5610e;
                                                        c0090o3.f2229l = U.G.n("video/mp2t");
                                                        c0090o3.f2230m = U.G.n("audio/mhm1");
                                                        c0090o3.f2212F = this.f5620q;
                                                        c0090o3.f2227j = strConcat;
                                                        c0090o3.f2232p = a0VarO;
                                                        this.f5611f.a(new C0091p(c0090o3));
                                                    }
                                                    i5 = 1;
                                                    this.u = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d = 1.0d;
                                                    this.f5620q = (int) (((double) i7) * d);
                                                    this.f5621r = (int) (((double) i25) * d);
                                                    j4 = this.f5623t;
                                                    j5 = c0075a.f1837m;
                                                    if (j4 != j5) {
                                                        this.f5623t = j5;
                                                        if (i22 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            a0VarO = null;
                                                        } else {
                                                            a0VarO = null;
                                                        }
                                                        C0090o c0090o4 = new C0090o();
                                                        c0090o4.f2220a = this.f5610e;
                                                        c0090o4.f2229l = U.G.n("video/mp2t");
                                                        c0090o4.f2230m = U.G.n("audio/mhm1");
                                                        c0090o4.f2212F = this.f5620q;
                                                        c0090o4.f2227j = strConcat;
                                                        c0090o4.f2232p = a0VarO;
                                                        this.f5611f.a(new C0091p(c0090o4));
                                                    }
                                                    i5 = 1;
                                                    this.u = true;
                                                    break;
                                                default:
                                                    throw H.c("Unsupported sampling rate " + i7);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i21 == 17) {
                                byte[] bArr5 = sVar2.f2798a;
                                r rVar3 = new r(bArr5, bArr5.length);
                                if (rVar3.h()) {
                                    rVar3.t(2);
                                    i6 = rVar3.i(13);
                                } else {
                                    i6 = 0;
                                }
                                this.f5622s = i6;
                            } else if (i21 == 2) {
                                if (this.u) {
                                    this.f5614j = false;
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                double d5 = (((double) (this.f5621r - this.f5622s)) * 1000000.0d) / ((double) this.f5620q);
                                long jRound = Math.round(this.g);
                                if (this.f5613i) {
                                    this.f5613i = false;
                                    this.g = this.f5612h;
                                } else {
                                    this.g += d5;
                                }
                                this.f5611f.g(jRound, i4, this.f5618o, 0, null);
                                this.u = false;
                                this.f5622s = 0;
                                this.f5618o = 0;
                            }
                            i5 = 1;
                        }
                        this.d = i5;
                    }
                }
            } else {
                int i39 = this.f5615k;
                if ((i39 & 2) == 0) {
                    sVar.M(sVar.f2800c);
                } else {
                    if ((i39 & 4) == 0) {
                        while (true) {
                            if (sVar.a() > 0) {
                                int i40 = this.f5616l << 8;
                                this.f5616l = i40;
                                int iZ = i40 | sVar.z();
                                this.f5616l = iZ;
                                if ((iZ & 16777215) == 12583333) {
                                    sVar.M(sVar.f2799b - 3);
                                    this.f5616l = 0;
                                }
                            }
                        }
                    }
                    this.d = 1;
                }
            }
        }
    }

    @Override // p028g1.h
    public final void g(q qVar, E e5) {
        e5.a();
        e5.c();
        this.f5610e = (String) e5.f5411e;
        e5.c();
        this.f5611f = qVar.u(e5.f5410c, 1);
    }

    @Override // p028g1.h
    public final void h(long j4, int i4) {
        this.f5615k = i4;
        if (!this.f5614j && (this.f5618o != 0 || !this.f5617m)) {
            this.f5613i = true;
        }
        if (j4 != -9223372036854775807L) {
            if (this.f5613i) {
                this.f5612h = j4;
            } else {
                this.g = j4;
            }
        }
    }

    @Override // p028g1.h
    public final void f(boolean z4) {
    }
}
