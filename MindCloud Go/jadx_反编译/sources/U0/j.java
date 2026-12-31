package U0;

import U.C0090o;
import U.C0091p;
import U.F;
import U.G;
import U.H;
import X.AbstractC0126a;
import X.s;
import Y.r;
import java.util.ArrayList;
import java.util.Arrays;
import p091v2.I;
import p104z0.AbstractC0392b;
import u1.n;

/* JADX INFO: loaded from: classes.dex */
public final class j extends i {
    public S.i n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2330o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2331p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p004a3.e f2332q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public n f2333r;

    @Override // U0.i
    public final void a(long j4) {
        this.g = j4;
        this.f2331p = j4 != 0;
        p004a3.e eVar = this.f2332q;
        this.f2330o = eVar != null ? eVar.f3383f : 0;
    }

    @Override // U0.i
    public final long b(s sVar) {
        byte b5 = sVar.f2798a[0];
        if ((b5 & 1) == 1) {
            return -1L;
        }
        S.i iVar = this.n;
        iVar.getClass();
        int i4 = iVar.f1743l;
        p004a3.e eVar = (p004a3.e) iVar.f1744m;
        int i5 = !((r[]) iVar.f1746p)[(b5 >> 1) & (255 >>> (8 - i4))].f3078a ? eVar.f3383f : eVar.g;
        long j4 = this.f2331p ? (this.f2330o + i5) / 4 : 0;
        byte[] bArr = sVar.f2798a;
        int length = bArr.length;
        int i6 = sVar.f2800c + 4;
        if (length < i6) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i6);
            sVar.K(bArrCopyOf, bArrCopyOf.length);
        } else {
            sVar.L(i6);
        }
        byte[] bArr2 = sVar.f2798a;
        int i7 = sVar.f2800c;
        bArr2[i7 - 4] = (byte) (j4 & 255);
        bArr2[i7 - 3] = (byte) ((j4 >>> 8) & 255);
        bArr2[i7 - 2] = (byte) ((j4 >>> 16) & 255);
        bArr2[i7 - 1] = (byte) ((j4 >>> 24) & 255);
        this.f2331p = true;
        this.f2330o = i5;
        return j4;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x03af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:168:0x03b2  */
    /* JADX WARN: Type inference failed for: r1v59, types: [byte[], java.io.Serializable] */
    @Override // U0.i
    public final boolean c(s sVar, long j4, T2.d dVar) throws H {
        S.i iVar;
        if (this.n != null) {
            ((C0091p) dVar.f2005l).getClass();
            return false;
        }
        p004a3.e eVar = this.f2332q;
        int i4 = 4;
        if (eVar != null) {
            n nVar = this.f2333r;
            if (nVar == null) {
                this.f2333r = AbstractC0392b.z(sVar, true, true);
            } else {
                int i5 = sVar.f2800c;
                byte[] bArr = new byte[i5];
                System.arraycopy(sVar.f2798a, 0, bArr, 0, i5);
                int i6 = eVar.f3379a;
                int i7 = 5;
                AbstractC0392b.B(5, sVar, false);
                int iZ = sVar.z() + 1;
                X.r rVar = new X.r(sVar.f2798a);
                int i8 = 8;
                rVar.t(sVar.f2799b * 8);
                int i9 = 0;
                while (true) {
                    int i10 = 16;
                    if (i9 < iZ) {
                        int i11 = i8;
                        if (rVar.i(24) != 5653314) {
                            throw H.a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((rVar.f2794c * 8) + rVar.f2795e));
                        }
                        int i12 = rVar.i(16);
                        int i13 = rVar.i(24);
                        if (rVar.h()) {
                            rVar.t(i7);
                            int i14 = 0;
                            while (i14 < i13) {
                                int i15 = 0;
                                for (int i16 = i13 - i14; i16 > 0; i16 >>>= 1) {
                                    i15++;
                                }
                                i14 += rVar.i(i15);
                            }
                        } else {
                            boolean zH = rVar.h();
                            for (int i17 = 0; i17 < i13; i17++) {
                                if (!zH) {
                                    rVar.t(i7);
                                } else if (rVar.h()) {
                                    rVar.t(i7);
                                }
                            }
                        }
                        int i18 = rVar.i(4);
                        if (i18 > 2) {
                            throw H.a(null, "lookup type greater than 2 not decodable: " + i18);
                        }
                        if (i18 == 1 || i18 == 2) {
                            rVar.t(32);
                            rVar.t(32);
                            int i19 = rVar.i(4) + 1;
                            rVar.t(1);
                            rVar.t((int) ((i18 == 1 ? i12 != 0 ? (long) Math.floor(Math.pow(i13, 1.0d / ((double) i12))) : 0L : ((long) i13) * ((long) i12)) * ((long) i19)));
                        }
                        i9++;
                        i8 = i11;
                        i7 = 5;
                    } else {
                        int i20 = i8;
                        int i21 = 6;
                        int i22 = rVar.i(6) + 1;
                        for (int i23 = 0; i23 < i22; i23++) {
                            if (rVar.i(16) != 0) {
                                throw H.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int i24 = 1;
                        int i25 = rVar.i(6) + 1;
                        int i26 = 0;
                        while (true) {
                            int i27 = 3;
                            if (i26 >= i25) {
                                int i28 = rVar.i(i21) + 1;
                                int i29 = 0;
                                while (i29 < i28) {
                                    if (rVar.i(16) > 2) {
                                        throw H.a(null, "residueType greater than 2 is not decodable");
                                    }
                                    rVar.t(24);
                                    rVar.t(24);
                                    rVar.t(24);
                                    int i30 = rVar.i(i21) + 1;
                                    int i31 = 8;
                                    rVar.t(8);
                                    int[] iArr = new int[i30];
                                    for (int i32 = 0; i32 < i30; i32++) {
                                        iArr[i32] = ((rVar.h() ? rVar.i(5) : 0) * 8) + rVar.i(3);
                                    }
                                    int i33 = 0;
                                    while (i33 < i30) {
                                        int i34 = 0;
                                        while (i34 < i31) {
                                            if ((iArr[i33] & (1 << i34)) != 0) {
                                                rVar.t(i31);
                                            }
                                            i34++;
                                            i31 = 8;
                                        }
                                        i33++;
                                        i31 = 8;
                                    }
                                    i29++;
                                    i21 = 6;
                                }
                                int i35 = rVar.i(i21) + 1;
                                for (int i36 = 0; i36 < i35; i36++) {
                                    int i37 = rVar.i(16);
                                    if (i37 != 0) {
                                        AbstractC0126a.e("VorbisUtil", "mapping type other than 0 not supported: " + i37);
                                    } else {
                                        int i38 = rVar.h() ? rVar.i(4) + 1 : 1;
                                        if (rVar.h()) {
                                            int i39 = rVar.i(8) + 1;
                                            for (int i40 = 0; i40 < i39; i40++) {
                                                int i41 = i6 - 1;
                                                int i42 = 0;
                                                for (int i43 = i41; i43 > 0; i43 >>>= 1) {
                                                    i42++;
                                                }
                                                rVar.t(i42);
                                                int i44 = 0;
                                                while (i41 > 0) {
                                                    i44++;
                                                    i41 >>>= 1;
                                                }
                                                rVar.t(i44);
                                            }
                                        }
                                        if (rVar.i(2) != 0) {
                                            throw H.a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (i38 > 1) {
                                            for (int i45 = 0; i45 < i6; i45++) {
                                                rVar.t(4);
                                            }
                                        }
                                        for (int i46 = 0; i46 < i38; i46++) {
                                            rVar.t(8);
                                            rVar.t(8);
                                            rVar.t(8);
                                        }
                                    }
                                }
                                int i47 = rVar.i(6);
                                int i48 = i47 + 1;
                                r[] rVarArr = new r[i48];
                                for (int i49 = 0; i49 < i48; i49++) {
                                    boolean zH2 = rVar.h();
                                    rVar.i(16);
                                    rVar.i(16);
                                    rVar.i(8);
                                    r rVar2 = new r();
                                    rVar2.f3078a = zH2;
                                    rVarArr[i49] = rVar2;
                                }
                                if (!rVar.h()) {
                                    throw H.a(null, "framing bit after modes not set as expected");
                                }
                                int i50 = 0;
                                while (i47 > 0) {
                                    i50++;
                                    i47 >>>= 1;
                                }
                                iVar = new S.i(eVar, nVar, bArr, rVarArr, i50);
                                break;
                            }
                            int i51 = rVar.i(i10);
                            if (i51 == 0) {
                                int i52 = i20;
                                rVar.t(i52);
                                rVar.t(16);
                                rVar.t(16);
                                rVar.t(6);
                                rVar.t(i52);
                                int i53 = rVar.i(4) + 1;
                                int i54 = 0;
                                while (i54 < i53) {
                                    rVar.t(i52);
                                    i54++;
                                    i52 = 8;
                                }
                            } else {
                                if (i51 != i24) {
                                    throw H.a(null, "floor type greater than 1 not decodable: " + i51);
                                }
                                int i55 = rVar.i(5);
                                int[] iArr2 = new int[i55];
                                int i56 = -1;
                                for (int i57 = 0; i57 < i55; i57++) {
                                    int i58 = rVar.i(i4);
                                    iArr2[i57] = i58;
                                    if (i58 > i56) {
                                        i56 = i58;
                                    }
                                }
                                int i59 = i56 + 1;
                                int[] iArr3 = new int[i59];
                                int i60 = 0;
                                while (i60 < i59) {
                                    iArr3[i60] = rVar.i(i27) + 1;
                                    int i61 = rVar.i(2);
                                    int i62 = i20;
                                    if (i61 > 0) {
                                        rVar.t(i62);
                                    }
                                    int[] iArr4 = iArr3;
                                    int i63 = 0;
                                    for (int i64 = 1; i63 < (i64 << i61); i64 = 1) {
                                        rVar.t(i62);
                                        i63++;
                                        i62 = 8;
                                    }
                                    i60++;
                                    iArr3 = iArr4;
                                    i20 = 8;
                                    i27 = 3;
                                }
                                int[] iArr5 = iArr3;
                                rVar.t(2);
                                int i65 = rVar.i(4);
                                int i66 = 0;
                                int i67 = 0;
                                for (int i68 = 0; i68 < i55; i68++) {
                                    i66 += iArr5[iArr2[i68]];
                                    while (i67 < i66) {
                                        rVar.t(i65);
                                        i67++;
                                    }
                                }
                            }
                            i26++;
                            i20 = 8;
                            i21 = 6;
                            i4 = 4;
                            i10 = 16;
                            i24 = 1;
                        }
                    }
                }
            }
            this.n = iVar;
            if (iVar == null) {
                return true;
            }
            p004a3.e eVar2 = (p004a3.e) iVar.f1744m;
            ArrayList arrayList = new ArrayList();
            arrayList.add((byte[]) eVar2.f3380b);
            arrayList.add((byte[]) iVar.f1745o);
            F fW = AbstractC0392b.w(I.k((String[]) ((n) iVar.n).f8656a));
            C0090o c0090o = new C0090o();
            c0090o.f2229l = G.n("audio/ogg");
            c0090o.f2230m = G.n("audio/vorbis");
            c0090o.f2225h = eVar2.f3382e;
            c0090o.f2226i = eVar2.d;
            c0090o.f2211E = eVar2.f3379a;
            c0090o.f2212F = eVar2.f3381c;
            c0090o.f2232p = arrayList;
            c0090o.f2228k = fW;
            dVar.f2005l = new C0091p(c0090o);
            return true;
        }
        AbstractC0392b.B(1, sVar, false);
        sVar.r();
        int iZ2 = sVar.z();
        int iR = sVar.r();
        int iO = sVar.o();
        if (iO <= 0) {
            iO = -1;
        }
        int iO2 = sVar.o();
        int i69 = iO2 > 0 ? iO2 : -1;
        sVar.o();
        int iZ3 = sVar.z();
        int iPow = (int) Math.pow(2.0d, iZ3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iZ3 & 240) >> 4);
        sVar.z();
        ?? CopyOf = Arrays.copyOf(sVar.f2798a, sVar.f2800c);
        p004a3.e eVar3 = new p004a3.e();
        eVar3.f3379a = iZ2;
        eVar3.f3381c = iR;
        eVar3.d = iO;
        eVar3.f3382e = i69;
        eVar3.f3383f = iPow;
        eVar3.g = iPow2;
        eVar3.f3380b = CopyOf;
        this.f2332q = eVar3;
        iVar = null;
        this.n = iVar;
        if (iVar == null) {
            return true;
        }
        p004a3.e eVar4 = (p004a3.e) iVar.f1744m;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((byte[]) eVar4.f3380b);
        arrayList2.add((byte[]) iVar.f1745o);
        F fW2 = AbstractC0392b.w(I.k((String[]) ((n) iVar.n).f8656a));
        C0090o c0090o2 = new C0090o();
        c0090o2.f2229l = G.n("audio/ogg");
        c0090o2.f2230m = G.n("audio/vorbis");
        c0090o2.f2225h = eVar4.f3382e;
        c0090o2.f2226i = eVar4.d;
        c0090o2.f2211E = eVar4.f3379a;
        c0090o2.f2212F = eVar4.f3381c;
        c0090o2.f2232p = arrayList2;
        c0090o2.f2228k = fW2;
        dVar.f2005l = new C0091p(c0090o2);
        return true;
    }

    @Override // U0.i
    public final void d(boolean z4) {
        super.d(z4);
        if (z4) {
            this.n = null;
            this.f2332q = null;
            this.f2333r = null;
        }
        this.f2330o = 0;
        this.f2331p = false;
    }
}
