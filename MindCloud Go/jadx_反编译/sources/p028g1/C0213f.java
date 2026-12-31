package p028g1;

import M.j;
import U.C0090o;
import U.C0091p;
import U.G;
import U.H;
import X.r;
import X.s;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;
import p000a.a;
import p095w1.g;
import p104z0.AbstractC0392b;
import p104z0.C0391a;
import p104z0.F;
import p104z0.q;

/* JADX INFO: renamed from: g1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0213f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f5456a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5458c;
    public final int d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5460f;
    public F g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f5464k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0091p f5465l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5466m;
    public int n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5461h = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f5469q = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f5457b = new AtomicInteger();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5467o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5468p = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5459e = "video/mp2t";

    public C0213f(String str, int i4, int i5) {
        this.f5456a = new s(new byte[i5]);
        this.f5458c = str;
        this.d = i4;
    }

    @Override // p028g1.h
    public final void a() {
        this.f5461h = 0;
        this.f5462i = 0;
        this.f5463j = 0;
        this.f5469q = -9223372036854775807L;
        this.f5457b.set(0);
    }

    public final boolean b(s sVar, byte[] bArr, int i4) {
        int iMin = Math.min(sVar.a(), i4 - this.f5462i);
        sVar.k(bArr, this.f5462i, iMin);
        int i5 = this.f5462i + iMin;
        this.f5462i = i5;
        return i5 == i4;
    }

    public final void c(C0391a c0391a) {
        int i4 = c0391a.f9291b;
        String str = c0391a.f9290a;
        int i5 = c0391a.f9292c;
        if (i4 == -2147483647 || i5 == -1) {
            return;
        }
        C0091p c0091p = this.f5465l;
        if (c0091p != null && i5 == c0091p.f2245F && i4 == c0091p.f2246G && str.equals(c0091p.n)) {
            return;
        }
        C0091p c0091p2 = this.f5465l;
        C0090o c0090o = c0091p2 == null ? new C0090o() : c0091p2.a();
        c0090o.f2220a = this.f5460f;
        c0090o.f2229l = G.n(this.f5459e);
        c0090o.f2230m = G.n(str);
        c0090o.f2211E = i5;
        c0090o.f2212F = i4;
        c0090o.d = this.f5458c;
        c0090o.f2224f = this.d;
        C0091p c0091p3 = new C0091p(c0090o);
        this.f5465l = c0091p3;
        this.g.a(c0091p3);
    }

    @Override // p028g1.h
    public final void e(s sVar) throws H {
        int i4;
        byte b5;
        int i5;
        byte b6;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        long jU;
        int i12;
        long jU2;
        int i13;
        int i14;
        int i15;
        int i16;
        this.g.getClass();
        while (sVar.a() > 0) {
            int i17 = this.f5461h;
            s sVar2 = this.f5456a;
            switch (i17) {
                case 0:
                    while (sVar.a() > 0) {
                        int i18 = this.f5463j << 8;
                        this.f5463j = i18;
                        int iZ = i18 | sVar.z();
                        this.f5463j = iZ;
                        int iL = AbstractC0392b.l(iZ);
                        this.n = iL;
                        if (iL != 0) {
                            byte[] bArr = sVar2.f2798a;
                            int i19 = this.f5463j;
                            bArr[0] = (byte) ((i19 >> 24) & 255);
                            bArr[1] = (byte) ((i19 >> 16) & 255);
                            bArr[2] = (byte) ((i19 >> 8) & 255);
                            bArr[3] = (byte) (i19 & 255);
                            this.f5462i = 4;
                            this.f5463j = 0;
                            if (iL != 3 && iL != 4) {
                                if (iL == 1) {
                                    this.f5461h = 1;
                                } else {
                                    this.f5461h = 2;
                                }
                            }
                            this.f5461h = 4;
                        }
                        break;
                    }
                    break;
                case 1:
                    if (b(sVar, sVar2.f2798a, 18)) {
                        byte[] bArr2 = sVar2.f2798a;
                        if (this.f5465l == null) {
                            String str = this.f5460f;
                            r rVarN = AbstractC0392b.n(bArr2);
                            rVarN.t(60);
                            int i20 = AbstractC0392b.f9300j[rVarN.i(6)];
                            int i21 = AbstractC0392b.f9301k[rVarN.i(4)];
                            int i22 = rVarN.i(5);
                            int i23 = i22 >= 29 ? -1 : (AbstractC0392b.f9302l[i22] * 1000) / 2;
                            rVarN.t(10);
                            int i24 = i20 + (rVarN.i(2) > 0 ? 1 : 0);
                            C0090o c0090o = new C0090o();
                            c0090o.f2220a = str;
                            c0090o.f2229l = G.n(this.f5459e);
                            c0090o.f2230m = G.n("audio/vnd.dts");
                            c0090o.f2225h = i23;
                            c0090o.f2211E = i24;
                            c0090o.f2212F = i21;
                            c0090o.f2233q = null;
                            c0090o.d = this.f5458c;
                            c0090o.f2224f = this.d;
                            C0091p c0091p = new C0091p(c0090o);
                            this.f5465l = c0091p;
                            this.g.a(c0091p);
                        }
                        this.f5466m = AbstractC0392b.j(bArr2);
                        byte b7 = bArr2[0];
                        if (b7 != -2) {
                            if (b7 == -1) {
                                i4 = (bArr2[4] & 7) << 4;
                                b6 = bArr2[7];
                            } else if (b7 != 31) {
                                i4 = (bArr2[4] & 1) << 6;
                                b5 = bArr2[5];
                            } else {
                                i4 = (bArr2[5] & 7) << 4;
                                b6 = bArr2[6];
                            }
                            i5 = b6 & 60;
                            this.f5464k = g.c(X.G.S((((i5 >> 2) | i4) + 1) * 32, this.f5465l.f2246G));
                            sVar2.M(0);
                            this.g.e(18, sVar2);
                            this.f5461h = 6;
                        } else {
                            i4 = (bArr2[5] & 1) << 6;
                            b5 = bArr2[4];
                        }
                        i5 = b5 & 252;
                        this.f5464k = g.c(X.G.S((((i5 >> 2) | i4) + 1) * 32, this.f5465l.f2246G));
                        sVar2.M(0);
                        this.g.e(18, sVar2);
                        this.f5461h = 6;
                        break;
                    }
                    break;
                case 2:
                    if (b(sVar, sVar2.f2798a, 7)) {
                        r rVarN2 = AbstractC0392b.n(sVar2.f2798a);
                        rVarN2.t(42);
                        this.f5467o = rVarN2.i(rVarN2.h() ? 12 : 8) + 1;
                        this.f5461h = 3;
                    }
                    break;
                case 3:
                    int i25 = 8;
                    if (b(sVar, sVar2.f2798a, this.f5467o)) {
                        r rVarN3 = AbstractC0392b.n(sVar2.f2798a);
                        rVarN3.t(40);
                        int i26 = rVarN3.i(2);
                        if (rVarN3.h()) {
                            i6 = 20;
                            i7 = 12;
                        } else {
                            i6 = 16;
                            i7 = 8;
                        }
                        rVarN3.t(i7);
                        int i27 = rVarN3.i(i6) + 1;
                        boolean zH = rVarN3.h();
                        if (zH) {
                            i8 = rVarN3.i(2);
                            i9 = (rVarN3.i(3) + 1) * 512;
                            if (rVarN3.h()) {
                                rVarN3.t(36);
                            }
                            int i28 = rVarN3.i(3) + 1;
                            int i29 = rVarN3.i(3) + 1;
                            if (i28 != 1 || i29 != 1) {
                                throw H.c("Multiple audio presentations or assets not supported");
                            }
                            int i30 = i26 + 1;
                            int i31 = rVarN3.i(i30);
                            int i32 = 0;
                            while (i32 < i30) {
                                if (((i31 >> i32) & 1) == 1) {
                                    rVarN3.t(i25);
                                }
                                i32++;
                                i25 = 8;
                            }
                            if (rVarN3.h()) {
                                rVarN3.t(2);
                                int i33 = (rVarN3.i(2) + 1) << 2;
                                int i34 = rVarN3.i(2) + 1;
                                for (int i35 = 0; i35 < i34; i35++) {
                                    rVarN3.t(i33);
                                }
                            }
                        } else {
                            i8 = -1;
                            i9 = 0;
                        }
                        rVarN3.t(i6);
                        rVarN3.t(12);
                        if (zH) {
                            if (rVarN3.h()) {
                                rVarN3.t(4);
                            }
                            if (rVarN3.h()) {
                                rVarN3.t(24);
                            }
                            if (rVarN3.h()) {
                                rVarN3.u(rVarN3.i(10) + 1);
                            }
                            rVarN3.t(5);
                            i11 = AbstractC0392b.f9303m[rVarN3.i(4)];
                            i10 = rVarN3.i(8) + 1;
                        } else {
                            i10 = -1;
                            i11 = -2147483647;
                        }
                        if (zH) {
                            if (i8 == 0) {
                                i12 = 32000;
                            } else if (i8 == 1) {
                                i12 = 44100;
                            } else {
                                if (i8 != 2) {
                                    throw H.a(null, "Unsupported reference clock code in DTS HD header: " + i8);
                                }
                                i12 = 48000;
                            }
                            String str2 = X.G.f2730a;
                            jU = X.G.U(i9, 1000000L, i12, RoundingMode.DOWN);
                        } else {
                            jU = -9223372036854775807L;
                        }
                        c(new C0391a("audio/vnd.dts.hd;profile=lbr", i10, i11, i27, jU));
                        this.f5466m = i27;
                        this.f5464k = jU == -9223372036854775807L ? 0L : jU;
                        sVar2.M(0);
                        this.g.e(this.f5467o, sVar2);
                        this.f5461h = 6;
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if (b(sVar, sVar2.f2798a, 6)) {
                        r rVarN4 = AbstractC0392b.n(sVar2.f2798a);
                        rVarN4.t(32);
                        int iV = AbstractC0392b.v(rVarN4, AbstractC0392b.f9307r) + 1;
                        this.f5468p = iV;
                        int i36 = this.f5462i;
                        if (i36 > iV) {
                            int i37 = i36 - iV;
                            this.f5462i = i36 - i37;
                            sVar.M(sVar.f2799b - i37);
                        }
                        this.f5461h = 5;
                    }
                    break;
                case j.STRING_FIELD_NUMBER /* 5 */:
                    if (b(sVar, sVar2.f2798a, this.f5468p)) {
                        byte[] bArr3 = sVar2.f2798a;
                        r rVarN5 = AbstractC0392b.n(bArr3);
                        int i38 = rVarN5.i(32) == 1078008818 ? 1 : 0;
                        int iV2 = AbstractC0392b.v(rVarN5, AbstractC0392b.n);
                        int i39 = iV2 + 1;
                        if (i38 == 0) {
                            jU2 = -9223372036854775807L;
                            i13 = -2147483647;
                        } else {
                            if (!rVarN5.h()) {
                                throw H.c("Only supports full channel mask-based audio presentation");
                            }
                            int i40 = iV2 - 1;
                            int i41 = ((bArr3[i40] << 8) & 65535) | (bArr3[iV2] & 255);
                            String str3 = X.G.f2730a;
                            int i42 = 65535;
                            for (int i43 = 0; i43 < i40; i43++) {
                                byte b8 = bArr3[i43];
                                int[] iArr = X.G.f2738k;
                                int i44 = (iArr[(((b8 & 255) >> 4) ^ ((i42 >> 12) & 255)) & 255] ^ ((i42 << 4) & 65535)) & 65535;
                                i42 = (iArr[((b8 & 15) ^ ((i44 >> 12) & 255)) & 255] ^ ((i44 << 4) & 65535)) & 65535;
                            }
                            if (i41 != i42) {
                                throw H.a(null, "CRC check failed");
                            }
                            int i45 = rVarN5.i(2);
                            if (i45 != 0) {
                                if (i45 == 1) {
                                    i15 = 480;
                                } else {
                                    if (i45 != 2) {
                                        throw H.a(null, "Unsupported base duration index in DTS UHD header: " + i45);
                                    }
                                    i15 = 384;
                                }
                                i14 = 3;
                            } else {
                                i14 = 3;
                                i15 = 512;
                            }
                            int i46 = (rVarN5.i(i14) + 1) * i15;
                            int i47 = rVarN5.i(2);
                            if (i47 == 0) {
                                i16 = 32000;
                            } else if (i47 == 1) {
                                i16 = 44100;
                            } else {
                                if (i47 != 2) {
                                    throw H.a(null, "Unsupported clock rate index in DTS UHD header: " + i47);
                                }
                                i16 = 48000;
                            }
                            if (rVarN5.h()) {
                                rVarN5.t(36);
                            }
                            int i48 = i16 * (1 << rVarN5.i(2));
                            jU2 = X.G.U(i46, 1000000L, i16, RoundingMode.DOWN);
                            i13 = i48;
                        }
                        int iV3 = 0;
                        for (int i49 = 0; i49 < i38; i49++) {
                            iV3 += AbstractC0392b.v(rVarN5, AbstractC0392b.f9304o);
                        }
                        AtomicInteger atomicInteger = this.f5457b;
                        if (i38 != 0) {
                            atomicInteger.set(AbstractC0392b.v(rVarN5, AbstractC0392b.f9305p));
                        }
                        int iV4 = iV3 + (atomicInteger.get() != 0 ? AbstractC0392b.v(rVarN5, AbstractC0392b.f9306q) : 0) + i39;
                        C0391a c0391a = new C0391a("audio/vnd.dts.uhd;profile=p2", 2, i13, iV4, jU2);
                        if (this.n == 3) {
                            c(c0391a);
                        }
                        this.f5466m = iV4;
                        this.f5464k = jU2 == -9223372036854775807L ? 0L : jU2;
                        sVar2.M(0);
                        this.g.e(this.f5468p, sVar2);
                        this.f5461h = 6;
                    } else {
                        continue;
                    }
                    break;
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                    int iMin = Math.min(sVar.a(), this.f5466m - this.f5462i);
                    this.g.e(iMin, sVar);
                    int i50 = this.f5462i + iMin;
                    this.f5462i = i50;
                    if (i50 == this.f5466m) {
                        a.u(this.f5469q != -9223372036854775807L);
                        this.g.g(this.f5469q, this.n == 4 ? 0 : 1, this.f5466m, 0, null);
                        this.f5469q += this.f5464k;
                        this.f5461h = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // p028g1.h
    public final void g(q qVar, E e5) {
        e5.a();
        e5.c();
        this.f5460f = (String) e5.f5411e;
        e5.c();
        this.g = qVar.u(e5.f5410c, 1);
    }

    @Override // p028g1.h
    public final void h(long j4, int i4) {
        this.f5469q = j4;
    }

    @Override // p028g1.h
    public final void f(boolean z4) {
    }
}
