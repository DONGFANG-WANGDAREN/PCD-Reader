package E0;

import A2.j;
import N0.h;
import U.C0090o;
import U.C0091p;
import U.C0093s;
import U.H;
import X.G;
import X.r;
import java.util.Arrays;
import p053n0.n;
import p091v2.I;
import p104z0.AbstractC0392b;
import p104z0.F;
import p104z0.l;
import p104z0.o;
import p104z0.p;
import p104z0.q;
import p104z0.s;
import p104z0.y;

/* JADX INFO: loaded from: classes.dex */
public final class d implements o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F f337f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public U.F f338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f341k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f343m;
    public long n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f333a = new byte[42];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X.s f334b = new X.s(new byte[32768], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f335c = false;
    public final C0093s d = new C0093s();
    public int g = 0;

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        if (j4 == 0) {
            this.g = 0;
        } else {
            c cVar = this.f342l;
            if (cVar != null) {
                cVar.d(j5);
            }
        }
        this.n = j5 != 0 ? -1L : 0L;
        this.f343m = 0;
        this.f334b.J(0);
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        U.F fD = new p025f1.a(1).d(pVar, h.f1276c, 0);
        if (fD != null) {
            int length = fD.f2074a.length;
        }
        X.s sVar = new X.s(4);
        ((l) pVar).y(sVar.f2798a, 0, 4, false);
        return sVar.B() == 1716281667;
    }

    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        s sVar;
        y bVar;
        long j4;
        long j5;
        boolean zD;
        int i4 = this.g;
        U.F f3 = null;
        boolean z4 = true;
        int i5 = 0;
        if (i4 == 0) {
            pVar.p();
            long jB = pVar.B();
            U.F fD = new p025f1.a(1).d(pVar, !this.f335c ? null : h.f1276c, 0);
            if (fD != null && fD.f2074a.length != 0) {
                f3 = fD;
            }
            pVar.q((int) (pVar.B() - jB));
            this.f338h = f3;
            this.g = 1;
            return 0;
        }
        byte[] bArr = this.f333a;
        if (i4 == 1) {
            pVar.D(bArr, 0, bArr.length);
            pVar.p();
            this.g = 2;
            return 0;
        }
        int i6 = 4;
        int i7 = 3;
        if (i4 == 2) {
            X.s sVar2 = new X.s(4);
            pVar.readFully(sVar2.f2798a, 0, 4);
            if (sVar2.B() != 1716281667) {
                throw H.a(null, "Failed to read FLAC stream marker.");
            }
            this.g = 3;
            return 0;
        }
        int i8 = 7;
        int i9 = 6;
        if (i4 == 3) {
            int i10 = 0;
            s sVar3 = this.f339i;
            boolean z5 = false;
            while (!z5) {
                pVar.p();
                byte[] bArr2 = new byte[i6];
                r rVar = new r(bArr2, i6);
                int i11 = i10;
                pVar.D(bArr2, i11, i6);
                boolean zH = rVar.h();
                int i12 = rVar.i(i8);
                int i13 = rVar.i(24) + i6;
                if (i12 == 0) {
                    byte[] bArr3 = new byte[38];
                    pVar.readFully(bArr3, i11, 38);
                    sVar3 = new s(bArr3, i6);
                } else {
                    if (sVar3 == null) {
                        throw new IllegalArgumentException();
                    }
                    U.F f5 = sVar3.f9375l;
                    if (i12 == i7) {
                        X.s sVar4 = new X.s(i13);
                        pVar.readFully(sVar4.f2798a, i11, i13);
                        sVar3 = new s(sVar3.f9366a, sVar3.f9367b, sVar3.f9368c, sVar3.d, sVar3.f9369e, sVar3.g, sVar3.f9371h, sVar3.f9373j, AbstractC0392b.y(sVar4), sVar3.f9375l);
                    } else {
                        if (i12 == i6) {
                            X.s sVar5 = new X.s(i13);
                            pVar.readFully(sVar5.f2798a, 0, i13);
                            sVar5.N(i6);
                            U.F fW = AbstractC0392b.w(Arrays.asList((String[]) AbstractC0392b.z(sVar5, false, false).f8656a));
                            if (f5 != null) {
                                fW = f5.b(fW);
                            }
                            sVar = new s(sVar3.f9366a, sVar3.f9367b, sVar3.f9368c, sVar3.d, sVar3.f9369e, sVar3.g, sVar3.f9371h, sVar3.f9373j, sVar3.f9374k, fW);
                        } else if (i12 == i9) {
                            X.s sVar6 = new X.s(i13);
                            pVar.readFully(sVar6.f2798a, 0, i13);
                            sVar6.N(4);
                            U.F f6 = new U.F(I.n(L0.a.d(sVar6)));
                            if (f5 != null) {
                                f6 = f5.b(f6);
                            }
                            sVar = new s(sVar3.f9366a, sVar3.f9367b, sVar3.f9368c, sVar3.d, sVar3.f9369e, sVar3.g, sVar3.f9371h, sVar3.f9373j, sVar3.f9374k, f6);
                        } else {
                            pVar.q(i13);
                        }
                        sVar3 = sVar;
                    }
                }
                String str = G.f2730a;
                this.f339i = sVar3;
                z5 = zH;
                i6 = 4;
                i7 = 3;
                i8 = 7;
                i9 = 6;
                i10 = 0;
            }
            this.f339i.getClass();
            this.f340j = Math.max(this.f339i.f9368c, 6);
            C0091p c0091pC = this.f339i.c(bArr, this.f338h);
            F f7 = this.f337f;
            C0090o c0090oA = c0091pC.a();
            c0090oA.f2229l = U.G.n("audio/flac");
            j.p(c0090oA, f7);
            this.f337f.f(this.f339i.b());
            this.g = 4;
            return 0;
        }
        long j6 = 0;
        if (i4 == 4) {
            pVar.p();
            X.s sVar7 = new X.s(2);
            pVar.D(sVar7.f2798a, 0, 2);
            int iG = sVar7.G();
            if ((iG >> 2) != 16382) {
                pVar.p();
                throw H.a(null, "First frame does not start with sync code.");
            }
            pVar.p();
            this.f341k = iG;
            q qVar = this.f336e;
            String str2 = G.f2730a;
            long position = pVar.getPosition();
            long length = pVar.getLength();
            this.f339i.getClass();
            s sVar8 = this.f339i;
            n nVar = sVar8.f9374k;
            if (nVar != null && ((long[]) nVar.f7454k).length > 0) {
                bVar = new B0.b(sVar8, position, 1);
                i5 = 0;
            } else if (length == -1 || sVar8.f9373j <= 0) {
                i5 = 0;
                bVar = new B0.b(sVar8.b());
            } else {
                int i14 = this.f341k;
                int i15 = sVar8.f9368c;
                a aVar = new a(i5, sVar8);
                b bVar2 = new b(sVar8, i14);
                long jB2 = sVar8.b();
                long j7 = sVar8.f9373j;
                int i16 = sVar8.d;
                if (i16 > 0) {
                    j4 = ((((long) i16) + ((long) i15)) / 2) + 1;
                } else {
                    int i17 = sVar8.f9366a;
                    j4 = 64 + (((((i17 != sVar8.f9367b || i17 <= 0) ? 4096L : i17) * ((long) sVar8.g)) * ((long) sVar8.f9371h)) / 8);
                }
                c cVar = new c(aVar, bVar2, jB2, j7, position, length, j4, Math.max(6, i15));
                this.f342l = cVar;
                bVar = cVar.f330a;
            }
            qVar.o(bVar);
            this.g = 5;
            return i5;
        }
        if (i4 != 5) {
            throw new IllegalStateException();
        }
        this.f337f.getClass();
        this.f339i.getClass();
        c cVar2 = this.f342l;
        if (cVar2 != null && cVar2.f332c != null) {
            return cVar2.b(pVar, c0093s);
        }
        if (this.n == -1) {
            s sVar9 = this.f339i;
            pVar.p();
            pVar.E(1);
            byte[] bArr4 = new byte[1];
            pVar.D(bArr4, 0, 1);
            boolean z6 = (bArr4[0] & 1) == 1;
            pVar.E(2);
            i8 = z6 ? 7 : 6;
            X.s sVar10 = new X.s(i8);
            byte[] bArr5 = sVar10.f2798a;
            int i18 = 0;
            while (i18 < i8) {
                int iK = pVar.k(bArr5, i18, i8 - i18);
                if (iK == -1) {
                    break;
                }
                i18 += iK;
            }
            sVar10.L(i18);
            pVar.p();
            try {
                long jH = sVar10.H();
                if (!z6) {
                    jH *= (long) sVar9.f9367b;
                }
                long j8 = sVar9.f9373j;
                if (j8 == 0 || jH <= j8) {
                    j6 = jH;
                } else {
                    z4 = false;
                }
            } catch (NumberFormatException unused) {
            }
            if (!z4) {
                throw H.a(null, null);
            }
            this.n = j6;
        } else {
            X.s sVar11 = this.f334b;
            int i19 = sVar11.f2800c;
            if (i19 < 32768) {
                int i20 = pVar.read(sVar11.f2798a, i19, 32768 - i19);
                z4 = i20 == -1;
                if (!z4) {
                    sVar11.L(i19 + i20);
                } else if (sVar11.a() == 0) {
                    long j9 = this.n * 1000000;
                    s sVar12 = this.f339i;
                    String str3 = G.f2730a;
                    this.f337f.g(j9 / ((long) sVar12.f9369e), 1, this.f343m, 0, null);
                    return -1;
                }
            } else {
                z4 = false;
            }
            int i21 = sVar11.f2799b;
            int i22 = this.f343m;
            int i23 = this.f340j;
            if (i22 < i23) {
                sVar11.N(Math.min(i23 - i22, sVar11.a()));
            }
            this.f339i.getClass();
            int i24 = sVar11.f2799b;
            while (true) {
                int i25 = sVar11.f2800c - 16;
                C0093s c0093s2 = this.d;
                if (i24 > i25) {
                    if (z4) {
                        while (true) {
                            int i26 = sVar11.f2800c;
                            if (i24 <= i26 - this.f340j) {
                                sVar11.M(i24);
                                try {
                                    zD = AbstractC0392b.d(sVar11, this.f339i, this.f341k, c0093s2);
                                } catch (IndexOutOfBoundsException unused2) {
                                    zD = false;
                                }
                                if (sVar11.f2799b > sVar11.f2800c) {
                                    zD = false;
                                }
                                if (zD) {
                                    sVar11.M(i24);
                                    j5 = c0093s2.f2278a;
                                    break;
                                }
                                i24++;
                            } else {
                                sVar11.M(i26);
                            }
                        }
                    } else {
                        sVar11.M(i24);
                    }
                    j5 = -1;
                    break;
                }
                sVar11.M(i24);
                if (AbstractC0392b.d(sVar11, this.f339i, this.f341k, c0093s2)) {
                    sVar11.M(i24);
                    j5 = c0093s2.f2278a;
                    break;
                }
                i24++;
            }
            int i27 = sVar11.f2799b - i21;
            sVar11.M(i21);
            this.f337f.e(i27, sVar11);
            int i28 = this.f343m + i27;
            this.f343m = i28;
            if (j5 != -1) {
                long j10 = this.n * 1000000;
                s sVar13 = this.f339i;
                String str4 = G.f2730a;
                this.f337f.g(j10 / ((long) sVar13.f9369e), 1, i28, 0, null);
                this.f343m = 0;
                this.n = j5;
            }
            int length2 = sVar11.f2798a.length - sVar11.f2800c;
            if (sVar11.a() < 16 && length2 < 16) {
                int iA = sVar11.a();
                byte[] bArr6 = sVar11.f2798a;
                System.arraycopy(bArr6, sVar11.f2799b, bArr6, 0, iA);
                sVar11.M(0);
                sVar11.L(iA);
            }
        }
        return 0;
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f336e = qVar;
        this.f337f = qVar.u(0, 1);
        qVar.f();
    }

    @Override // p104z0.o
    public final void release() {
    }
}
