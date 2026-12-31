package Y;

import U.C0082g;
import U.C0091p;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import p091v2.C;
import p091v2.F;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f3075a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f3076b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f3077c = new Object();
    public static int[] d = new int[10];

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int b(byte[] bArr, int i4, int i5, boolean[] zArr) {
        int i6 = i5 - i4;
        p000a.a.u(i6 >= 0);
        if (i6 == 0) {
            return i5;
        }
        if (zArr[0]) {
            a(zArr);
            return i4 - 3;
        }
        if (i6 > 1 && zArr[1] && bArr[i4] == 1) {
            a(zArr);
            return i4 - 2;
        }
        if (i6 > 2 && zArr[2] && bArr[i4] == 0 && bArr[i4 + 1] == 1) {
            a(zArr);
            return i4 - 1;
        }
        int i7 = i5 - 1;
        int i8 = i4 + 2;
        while (i8 < i7) {
            byte b5 = bArr[i8];
            if ((b5 & 254) == 0) {
                int i9 = i8 - 2;
                if (bArr[i9] == 0 && bArr[i8 - 1] == 0 && b5 == 1) {
                    a(zArr);
                    return i9;
                }
                i8 -= 2;
            }
            i8 += 3;
        }
        zArr[0] = i6 <= 2 ? !(i6 != 2 ? !(zArr[1] && bArr[i7] == 1) : !(zArr[2] && bArr[i5 + (-2)] == 0 && bArr[i7] == 1)) : bArr[i5 + (-3)] == 0 && bArr[i5 + (-2)] == 0 && bArr[i7] == 1;
        zArr[1] = i6 <= 1 ? zArr[2] && bArr[i7] == 0 : bArr[i5 + (-2)] == 0 && bArr[i7] == 0;
        zArr[2] = bArr[i7] == 0;
        return i5;
    }

    public static String c(C0091p c0091p) {
        String str = c0091p.n;
        String str2 = c0091p.f2263k;
        if (Objects.equals(str, "video/dolby-vision") && str2 != null) {
            if (str2.startsWith("dva1") || str2.startsWith("dvav")) {
                return "video/avc";
            }
            if (str2.startsWith("dvh1") || str2.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return c0091p.n;
    }

    public static boolean d(byte[] bArr, int i4, C0091p c0091p) {
        int i5;
        if (Objects.equals(c0091p.n, "video/avc")) {
            byte b5 = bArr[4];
            if (((b5 & 96) >> 5) == 0 && ((i5 = b5 & 31) == 1 || i5 == 9 || i5 == 14)) {
                return false;
            }
        } else if (Objects.equals(c0091p.n, "video/hevc")) {
            B0.c cVarF = f(new X.r(bArr, 4, i4 + 4));
            int i6 = cVarF.f110a;
            if (i6 == 35) {
                return false;
            }
            if (i6 <= 14 && i6 % 2 == 0 && cVarF.f112c == c0091p.f2244E - 1) {
                return false;
            }
        }
        return true;
    }

    public static int e(C0091p c0091p) {
        String strC = c(c0091p);
        if (Objects.equals(strC, "video/avc")) {
            return 1;
        }
        return Objects.equals(strC, "video/hevc") ? 2 : 0;
    }

    public static B0.c f(X.r rVar) {
        rVar.s();
        return new B0.c(rVar.i(6), rVar.i(6), rVar.i(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[SYNTHETIC] */
    public static j g(X.r rVar, boolean z4, int i4, j jVar) {
        int[] iArr;
        int i5;
        boolean z5;
        int i6;
        int i7;
        boolean zH;
        int i8;
        int i9;
        int i10;
        int[] iArr2 = new int[6];
        if (!z4) {
            if (jVar != null) {
                int i11 = jVar.f3032a;
                zH = jVar.f3033b;
                i8 = jVar.f3034c;
                i9 = jVar.d;
                iArr2 = jVar.f3035e;
                i5 = i11;
            } else {
                iArr = iArr2;
                i5 = 0;
                z5 = false;
                i6 = 0;
                i7 = 0;
            }
            int i12 = rVar.i(8);
            i10 = 0;
            for (int i13 = 0; i13 < i4; i13++) {
                if (rVar.h()) {
                    i10 += 88;
                }
                if (rVar.h()) {
                    i10 += 8;
                }
            }
            rVar.t(i10);
            if (i4 > 0) {
                rVar.t((8 - i4) * 2);
            }
            return new j(i5, z5, i6, i7, iArr, i12);
        }
        int i14 = rVar.i(2);
        zH = rVar.h();
        i8 = rVar.i(5);
        i9 = 0;
        for (int i15 = 0; i15 < 32; i15++) {
            if (rVar.h()) {
                i9 |= 1 << i15;
            }
        }
        for (int i16 = 0; i16 < 6; i16++) {
            iArr2[i16] = rVar.i(8);
        }
        i5 = i14;
        iArr = iArr2;
        z5 = zH;
        i6 = i8;
        i7 = i9;
        int i17 = rVar.i(8);
        i10 = 0;
        while (i13 < i4) {
            if (rVar.h()) {
                i10 += 88;
            }
            if (rVar.h()) {
                i10 += 8;
            }
        }
        rVar.t(i10);
        if (i4 > 0) {
            rVar.t((8 - i4) * 2);
        }
        return new j(i5, z5, i6, i7, iArr, i17);
    }

    public static W2.t h(byte[] bArr, int i4, int i5) {
        byte b5;
        int i6 = i4 + 2;
        do {
            i5--;
            b5 = bArr[i5];
            if (b5 != 0) {
                break;
            }
        } while (i5 > i6);
        if (b5 == 0 || i5 <= i6) {
            return null;
        }
        X.r rVar = new X.r(bArr, i6, i5 + 1);
        while (rVar.d(16)) {
            int i7 = rVar.i(8);
            int i8 = 0;
            while (i7 == 255) {
                i8 += 255;
                i7 = rVar.i(8);
            }
            int i9 = i8 + i7;
            int i10 = rVar.i(8);
            int i11 = 0;
            while (i10 == 255) {
                i11 += 255;
                i10 = rVar.i(8);
            }
            int i12 = i11 + i10;
            if (i12 == 0 || !rVar.d(i12)) {
                return null;
            }
            if (i9 == 176) {
                int iM = rVar.m();
                boolean zH = rVar.h();
                int iM2 = zH ? rVar.m() : 0;
                int iM3 = rVar.m();
                int iM4 = -1;
                for (int i13 = 0; i13 <= iM3; i13++) {
                    iM4 = rVar.m();
                    rVar.m();
                    int i14 = rVar.i(6);
                    if (i14 == 63) {
                        return null;
                    }
                    rVar.i(i14 == 0 ? Math.max(0, iM - 30) : Math.max(0, (i14 + iM) - 31));
                    if (zH) {
                        int i15 = rVar.i(6);
                        if (i15 == 63) {
                            return null;
                        }
                        rVar.i(i15 == 0 ? Math.max(0, iM2 - 30) : Math.max(0, (i15 + iM2) - 31));
                    }
                    if (rVar.h()) {
                        rVar.t(10);
                    }
                }
                W2.t tVar = new W2.t();
                tVar.f2671a = iM4;
                return tVar;
            }
            rVar.t(i12 * 8);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    /* JADX WARN: Code duplicated, block: B:202:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    public static m i(byte[] bArr, int i4, int i5, B2.b bVar) {
        int i6;
        int i7;
        int i8;
        int i9;
        int iM;
        int i10;
        int iM2;
        int i11;
        int i12;
        int iMax;
        int i13;
        int i14;
        int i15;
        int iF;
        int iG;
        int i16;
        k kVar;
        k kVar2;
        B0.c cVarF = f(new X.r(bArr, i4, i5));
        X.r rVar = new X.r(bArr, i4 + 2, i5);
        int i17 = 4;
        rVar.t(4);
        int i18 = rVar.i(3);
        int i19 = cVarF.f111b;
        boolean z4 = i19 != 0 && i18 == 7;
        if (bVar != null) {
            I i20 = (I) bVar.f162l;
            if (i20.isEmpty()) {
                i6 = 0;
            } else {
                i6 = ((i) i20.get(Math.min(i19, i20.size() - 1))).f3030a;
            }
        } else {
            i6 = 0;
        }
        j jVarG = null;
        if (!z4) {
            rVar.s();
            jVarG = g(rVar, true, i18, null);
        } else if (bVar != null) {
            k kVar3 = (k) bVar.f163m;
            int[] iArr = kVar3.f3038b;
            I i21 = kVar3.f3037a;
            int i22 = iArr[i6];
            if (i21.size() > i22) {
                jVarG = (j) i21.get(i22);
            }
        }
        rVar.m();
        if (z4) {
            int i23 = rVar.h() ? rVar.i(8) : -1;
            if (bVar == null || (kVar2 = (k) bVar.n) == null) {
                iM = 0;
                iM2 = 0;
                i10 = 0;
                i12 = 0;
                i9 = 0;
                i11 = 0;
            } else {
                I i24 = kVar2.f3037a;
                if (i23 == -1) {
                    i23 = kVar2.f3038b[i6];
                }
                if (i23 == -1 || i24.size() <= i23) {
                    iM = 0;
                    iM2 = 0;
                    i10 = 0;
                    i12 = 0;
                    i9 = 0;
                    i11 = 0;
                } else {
                    l lVar = (l) i24.get(i23);
                    int i25 = lVar.f3039a;
                    i10 = lVar.d;
                    int i26 = lVar.f3042e;
                    iM = lVar.f3040b;
                    iM2 = lVar.f3041c;
                    i9 = i26;
                    i11 = i9;
                    i12 = i10;
                }
            }
        } else {
            int iM3 = rVar.m();
            if (iM3 == 3) {
                rVar.s();
            }
            int iM4 = rVar.m();
            int iM5 = rVar.m();
            if (rVar.h()) {
                int iM6 = rVar.m();
                int iM7 = rVar.m();
                int iM8 = rVar.m();
                int iM9 = rVar.m();
                i7 = iM4 - ((iM6 + iM7) * ((iM3 == 1 || iM3 == 2) ? 2 : 1));
                i8 = iM5 - ((iM8 + iM9) * (iM3 == 1 ? 2 : 1));
            } else {
                i7 = iM4;
                i8 = iM5;
            }
            i9 = i8;
            iM = rVar.m();
            i10 = i7;
            iM2 = rVar.m();
            i11 = iM5;
            i12 = iM4;
        }
        int iM10 = rVar.m();
        if (z4) {
            iMax = -1;
        } else {
            iMax = -1;
            for (int i27 = rVar.h() ? 0 : i18; i27 <= i18; i27++) {
                rVar.m();
                iMax = Math.max(rVar.m(), iMax);
                rVar.m();
            }
        }
        rVar.m();
        rVar.m();
        rVar.m();
        rVar.m();
        rVar.m();
        rVar.m();
        if (rVar.h()) {
            int i28 = 6;
            if (z4 ? rVar.h() : false) {
                rVar.t(6);
            } else if (rVar.h()) {
                int i29 = 0;
                while (i29 < i17) {
                    int i30 = 0;
                    while (i30 < i28) {
                        if (rVar.h()) {
                            int iMin = Math.min(64, 1 << ((i29 << 1) + 4));
                            if (i29 > 1) {
                                rVar.n();
                            }
                            for (int i31 = 0; i31 < iMin; i31++) {
                                rVar.n();
                            }
                        } else {
                            rVar.m();
                        }
                        i30 += i29 == 3 ? 3 : 1;
                        i28 = 6;
                    }
                    i29++;
                    i17 = 4;
                    i28 = 6;
                }
            }
        }
        rVar.t(2);
        if (rVar.h()) {
            rVar.t(8);
            rVar.m();
            rVar.m();
            rVar.s();
        }
        int iM11 = rVar.m();
        int[] iArr2 = new int[0];
        int[] iArrCopyOf = new int[0];
        int i32 = 0;
        int iM12 = -1;
        int i33 = -1;
        while (i32 < iM11) {
            if (i32 == 0 || !rVar.h()) {
                int iM13 = rVar.m();
                iM12 = rVar.m();
                int[] iArr3 = new int[iM13];
                int i34 = 0;
                while (i34 < iM13) {
                    iArr3[i34] = (i34 > 0 ? iArr3[i34 - 1] : 0) - (rVar.m() + 1);
                    rVar.s();
                    i34++;
                }
                int[] iArr4 = new int[iM12];
                int i35 = 0;
                while (i35 < iM12) {
                    iArr4[i35] = rVar.m() + 1 + (i35 > 0 ? iArr4[i35 - 1] : 0);
                    rVar.s();
                    i35++;
                }
                i33 = iM13;
                iArr2 = iArr3;
                iArrCopyOf = iArr4;
            } else {
                int i36 = i33 + iM12;
                int iM14 = (1 - ((rVar.h() ? 1 : 0) * 2)) * (rVar.m() + 1);
                int i37 = i36 + 1;
                boolean[] zArr = new boolean[i37];
                for (int i38 = 0; i38 <= i36; i38++) {
                    if (rVar.h()) {
                        zArr[i38] = true;
                    } else {
                        zArr[i38] = rVar.h();
                    }
                }
                int[] iArr5 = new int[i37];
                int[] iArr6 = new int[i37];
                int i39 = 0;
                for (int i40 = iM12 - 1; i40 >= 0; i40--) {
                    int i41 = iArrCopyOf[i40] + iM14;
                    if (i41 < 0 && zArr[i33 + i40]) {
                        iArr5[i39] = i41;
                        i39++;
                    }
                }
                if (iM14 < 0 && zArr[i36]) {
                    iArr5[i39] = iM14;
                    i39++;
                }
                int i42 = i39;
                int[] iArr7 = iArr2;
                for (int i43 = 0; i43 < i33; i43++) {
                    int i44 = iArr7[i43] + iM14;
                    if (i44 < 0 && zArr[i43]) {
                        iArr5[i42] = i44;
                        i42++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr5, i42);
                int i45 = 0;
                for (int i46 = i33 - 1; i46 >= 0; i46--) {
                    int i47 = iArr7[i46] + iM14;
                    if (i47 > 0 && zArr[i46]) {
                        iArr6[i45] = i47;
                        i45++;
                    }
                }
                if (iM14 > 0 && zArr[i36]) {
                    iArr6[i45] = iM14;
                    i45++;
                }
                int i48 = i42;
                int i49 = i45;
                for (int i50 = 0; i50 < iM12; i50++) {
                    int i51 = iArrCopyOf[i50] + iM14;
                    if (i51 > 0 && zArr[i33 + i50]) {
                        iArr6[i49] = i51;
                        i49++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr6, i49);
                iM12 = i49;
                i33 = i48;
                iArr2 = iArrCopyOf2;
            }
            i32++;
            iM11 = iM11;
            i6 = i6;
        }
        int i52 = i6;
        if (rVar.h()) {
            int iM15 = rVar.m();
            for (int i53 = 0; i53 < iM15; i53++) {
                rVar.t(iM10 + 5);
            }
        }
        rVar.t(2);
        float f3 = 1.0f;
        if (rVar.h()) {
            if (rVar.h()) {
                int i54 = rVar.i(8);
                if (i54 == 255) {
                    int i55 = rVar.i(16);
                    int i56 = rVar.i(16);
                    if (i55 != 0 && i56 != 0) {
                        f3 = i55 / i56;
                    }
                } else if (i54 < 17) {
                    f3 = f3076b[i54];
                } else {
                    A2.j.s("Unexpected aspect_ratio_idc value: ", i54, "NalUnitUtil");
                }
            }
            if (rVar.h()) {
                rVar.s();
            }
            if (rVar.h()) {
                rVar.t(3);
                i16 = rVar.h() ? 1 : 2;
                if (rVar.h()) {
                    int i57 = rVar.i(8);
                    int i58 = rVar.i(8);
                    rVar.t(8);
                    iF = C0082g.f(i57);
                    iG = C0082g.g(i58);
                } else {
                    iF = -1;
                    iG = -1;
                }
            } else if (bVar == null || (kVar = (k) bVar.f164o) == null) {
                iF = -1;
                iG = -1;
                i16 = -1;
            } else {
                I i59 = kVar.f3037a;
                int i60 = kVar.f3038b[i52];
                if (i59.size() > i60) {
                    n nVar = (n) i59.get(i60);
                    int i61 = nVar.f3054a;
                    int i62 = nVar.f3055b;
                    iG = nVar.f3056c;
                    iF = i61;
                    i16 = i62;
                } else {
                    iF = -1;
                    iG = -1;
                    i16 = -1;
                }
            }
            if (rVar.h()) {
                rVar.m();
                rVar.m();
            }
            rVar.s();
            if (rVar.h()) {
                i9 *= 2;
            }
            i13 = iF;
            i15 = iG;
            i14 = i16;
        } else {
            i13 = -1;
            i14 = -1;
            i15 = -1;
        }
        return new m(i18, jVarG, iM, iM2, i10, i9, i12, i11, f3, iMax, i13, i14, i15);
    }

    /* JADX WARN: Code duplicated, block: B:484:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0118  */
    /* JADX WARN: Code duplicated, block: B:62:0x011e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0124  */
    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0130  */
    /* JADX WARN: Code duplicated, block: B:69:0x013d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0148  */
    /* JADX WARN: Code duplicated, block: B:74:0x014d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0155  */
    /* JADX WARN: Multi-variable type inference failed */
    public static B2.b j(byte[] bArr, int i4, int i5) {
        int[] iArr;
        k kVar;
        int i6;
        int i7;
        int i8;
        boolean z4;
        int i9;
        a0 a0Var;
        boolean[][] zArr;
        int i10;
        boolean[][] zArr2;
        int[] iArr2;
        int[] iArr3;
        boolean z5;
        int i11;
        boolean zH;
        int i12;
        int i13;
        int i14;
        boolean zH2;
        boolean zH3;
        int iM;
        int i15;
        int i16;
        int i17;
        boolean z6;
        boolean z7;
        X.r rVar = new X.r(bArr, i4, i5);
        f(rVar);
        rVar.t(4);
        boolean zH4 = rVar.h();
        boolean zH5 = rVar.h();
        int i18 = rVar.i(6);
        int i19 = i18 + 1;
        int i20 = rVar.i(3);
        rVar.t(17);
        j jVarG = g(rVar, true, i20, null);
        for (int i21 = rVar.h() ? 0 : i20; i21 <= i20; i21++) {
            rVar.m();
            rVar.m();
            rVar.m();
        }
        int i22 = rVar.i(6);
        int iM2 = rVar.m() + 1;
        int i23 = 6;
        int i24 = 1;
        k kVar2 = new k(I.n(jVarG), new int[1], 0);
        boolean z8 = i19 >= 2 && iM2 >= 2;
        boolean z9 = zH4 && zH5;
        int i25 = i22 + 1;
        boolean z10 = i25 >= i19;
        if (!z8 || !z9 || !z10) {
            return new B2.b((a0) null, kVar2, (k) null, (k) null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) cls, iM2, i25);
        int[] iArr5 = new int[iM2];
        int[] iArr6 = new int[iM2];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        for (int i26 = 1; i26 < iM2; i26++) {
            int i27 = 0;
            for (int i28 = 0; i28 <= i22; i28++) {
                if (rVar.h()) {
                    iArr4[i26][i27] = i28;
                    iArr6[i26] = i28;
                    i27++;
                }
                iArr5[i26] = i27;
            }
        }
        if (rVar.h()) {
            rVar.t(64);
            if (rVar.h()) {
                rVar.m();
            }
            int iM3 = rVar.m();
            int i29 = 0;
            while (i29 < iM3) {
                rVar.m();
                if (i29 == 0 || rVar.h()) {
                    boolean zH6 = rVar.h();
                    boolean zH7 = rVar.h();
                    z7 = zH6;
                    z6 = zH7;
                    if (zH6 || zH7) {
                        zH = rVar.h();
                        if (zH) {
                            rVar.t(19);
                        }
                        rVar.t(8);
                        if (zH) {
                            rVar.t(4);
                        }
                        rVar.t(15);
                        i13 = zH6;
                        i12 = zH7;
                    }
                    i14 = 0;
                    while (i14 <= i20) {
                        zH2 = rVar.h();
                        if (!zH2) {
                            zH2 = rVar.h();
                        }
                        if (zH2) {
                            rVar.m();
                            zH3 = false;
                        } else {
                            zH3 = rVar.h();
                        }
                        if (zH3) {
                            iM = 0;
                        } else {
                            iM = rVar.m();
                        }
                        int[][] iArr7 = iArr4;
                        i15 = i13 + i12;
                        int[] iArr8 = iArr6;
                        i16 = 0;
                        while (i16 < i15) {
                            int i30 = i15;
                            for (i17 = 0; i17 <= iM; i17++) {
                                rVar.m();
                                rVar.m();
                                if (zH) {
                                    rVar.m();
                                    rVar.m();
                                }
                                rVar.s();
                            }
                            i16++;
                            i15 = i30;
                        }
                        i14++;
                        i29 = i29;
                        iArr4 = iArr7;
                        iArr6 = iArr8;
                    }
                    i29++;
                } else {
                    z7 = false;
                    z6 = false;
                }
                zH = false;
                i13 = z7;
                i12 = z6;
                i14 = 0;
                while (i14 <= i20) {
                    zH2 = rVar.h();
                    if (!zH2) {
                        zH2 = rVar.h();
                    }
                    if (zH2) {
                        rVar.m();
                        zH3 = false;
                    } else {
                        zH3 = rVar.h();
                    }
                    if (zH3) {
                        iM = rVar.m();
                    } else {
                        iM = 0;
                    }
                    int[][] iArr9 = iArr4;
                    i15 = i13 + i12;
                    int[] iArr10 = iArr6;
                    i16 = 0;
                    while (i16 < i15) {
                        int i31 = i15;
                        while (i17 <= iM) {
                            rVar.m();
                            rVar.m();
                            if (zH) {
                                rVar.m();
                                rVar.m();
                            }
                            rVar.s();
                        }
                        i16++;
                        i15 = i31;
                    }
                    i14++;
                    i29 = i29;
                    iArr4 = iArr9;
                    iArr6 = iArr10;
                }
                i29++;
            }
        }
        int[][] iArr11 = iArr4;
        int[] iArr12 = iArr6;
        if (!rVar.h()) {
            return new B2.b((a0) null, kVar2, (k) null, (k) null);
        }
        int i32 = rVar.f2795e;
        if (i32 > 0) {
            rVar.t(8 - i32);
        }
        j jVarG2 = g(rVar, false, i20, jVarG);
        boolean zH8 = rVar.h();
        boolean[] zArr3 = new boolean[16];
        int i33 = 0;
        for (int i34 = 0; i34 < 16; i34++) {
            boolean zH9 = rVar.h();
            zArr3[i34] = zH9;
            if (zH9) {
                i33++;
            }
        }
        if (i33 == 0 || !zArr3[1]) {
            return new B2.b((a0) null, kVar2, (k) null, (k) null);
        }
        int[] iArr13 = new int[i33];
        for (int i35 = 0; i35 < i33 - (zH8 ? 1 : 0); i35++) {
            iArr13[i35] = rVar.i(3);
        }
        int[] iArr14 = new int[i33 + 1];
        if (zH8) {
            int i36 = 1;
            while (i36 < i33) {
                int[] iArr15 = iArr14;
                for (int i37 = 0; i37 < i36; i37++) {
                    iArr15[i36] = iArr13[i37] + 1 + iArr15[i36];
                }
                i36++;
                iArr14 = iArr15;
            }
            iArr = iArr14;
            iArr[i33] = 6;
        } else {
            iArr = iArr14;
        }
        int[][] iArr16 = (int[][]) Array.newInstance((Class<?>) cls, i19, i33);
        int[] iArr17 = new int[i19];
        iArr17[0] = 0;
        boolean zH10 = rVar.h();
        int i38 = 1;
        while (i38 < i19) {
            if (zH10) {
                i11 = i38;
                iArr17[i11] = rVar.i(i23);
            } else {
                i11 = i38;
                iArr17[i11] = i11;
            }
            if (zH8) {
                int i39 = 0;
                while (i39 < i33) {
                    int i40 = i39 + 1;
                    iArr16[i11][i39] = (iArr17[i11] & ((1 << iArr[i40]) - 1)) >> iArr[i39];
                    i39 = i40;
                }
            } else {
                int i41 = 0;
                while (i41 < i33) {
                    int i42 = i41;
                    iArr16[i11][i42] = rVar.i(iArr13[i41] + 1);
                    i41 = i42 + 1;
                }
            }
            i38 = i11 + 1;
            i23 = 6;
        }
        int[] iArr18 = new int[i25];
        int i43 = 1;
        int i44 = 0;
        while (i44 < i19) {
            iArr18[iArr17[i44]] = -1;
            int[] iArr19 = iArr18;
            int i45 = 0;
            int i46 = 0;
            while (i45 < 16) {
                if (zArr3[i45]) {
                    if (i45 == i24) {
                        iArr19[iArr17[i44]] = iArr16[i44][i46];
                    }
                    i46++;
                }
                i45++;
                i24 = 1;
            }
            if (i44 > 0) {
                int i47 = 0;
                while (true) {
                    if (i47 >= i44) {
                        z5 = true;
                        break;
                    }
                    int i48 = i47;
                    if (iArr19[iArr17[i44]] == iArr19[iArr17[i47]]) {
                        z5 = false;
                        break;
                    }
                    i47 = i48 + 1;
                }
                if (z5) {
                    i43++;
                }
            }
            i44++;
            iArr18 = iArr19;
            i24 = 1;
        }
        int[] iArr20 = iArr18;
        int i49 = rVar.i(4);
        if (i43 < 2 || i49 == 0) {
            return new B2.b((a0) null, kVar2, (k) null, (k) null);
        }
        int[] iArr21 = new int[i43];
        for (int i50 = 0; i50 < i43; i50++) {
            iArr21[i50] = rVar.i(i49);
        }
        int[] iArr22 = new int[i25];
        int i51 = 0;
        while (i51 < i19) {
            iArr22[Math.min(iArr17[i51], i22)] = i51;
            i51++;
            iArr21 = iArr21;
        }
        int[] iArr23 = iArr21;
        F fI = I.i();
        int i52 = 0;
        while (i52 <= i22) {
            int i53 = i43;
            int[] iArr24 = iArr17;
            int iMin = Math.min(iArr20[i52], i53 - 1);
            int[] iArr25 = iArr22;
            fI.b(new i(iArr25[i52], iMin >= 0 ? iArr23[iMin] : -1));
            i52++;
            i43 = i53;
            iArr22 = iArr25;
            iArr17 = iArr24;
        }
        int[] iArr26 = iArr17;
        a0 a0VarF = fI.f();
        if (((i) a0VarF.get(0)).f3031b == -1) {
            return new B2.b((a0) null, kVar2, (k) null, (k) null);
        }
        int i54 = 1;
        while (true) {
            if (i54 > i22) {
                i54 = -1;
                break;
            }
            if (((i) a0VarF.get(i54)).f3031b != -1) {
                break;
            }
            i54++;
        }
        if (i54 == -1) {
            return new B2.b((a0) null, kVar2, (k) null, (k) null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i19, i19);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i19, i19);
        int i55 = 1;
        while (i55 < i19) {
            boolean[][] zArr6 = zArr5;
            for (int i56 = 0; i56 < i55; i56++) {
                boolean[] zArr7 = zArr4[i55];
                boolean[] zArr8 = zArr6[i55];
                boolean zH11 = rVar.h();
                zArr8[i56] = zH11;
                zArr7[i56] = zH11;
            }
            i55++;
            zArr5 = zArr6;
        }
        boolean[][] zArr9 = zArr5;
        for (int i57 = 1; i57 < i19; i57++) {
            int i58 = 0;
            while (i58 < i18) {
                boolean[][] zArr10 = zArr4;
                for (int i59 = 0; i59 < i57; i59++) {
                    boolean[] zArr11 = zArr9[i57];
                    if (zArr11[i59] && zArr9[i59][i58]) {
                        zArr11[i58] = true;
                        break;
                    }
                }
                i58++;
                zArr4 = zArr10;
            }
        }
        boolean[][] zArr12 = zArr4;
        int[] iArr27 = new int[i25];
        for (int i60 = 0; i60 < i19; i60++) {
            int i61 = 0;
            for (int i62 = 0; i62 < i60; i62++) {
                i61 += zArr12[i60][i62] ? 1 : 0;
            }
            iArr27[iArr26[i60]] = i61;
        }
        int i63 = 0;
        for (int i64 = 0; i64 < i19; i64++) {
            if (iArr27[iArr26[i64]] == 0) {
                i63++;
            }
        }
        if (i63 > 1) {
            return new B2.b((a0) null, kVar2, (k) null, (k) null);
        }
        int[] iArr28 = new int[i19];
        int[] iArr29 = new int[iM2];
        if (rVar.h()) {
            int i65 = 0;
            while (i65 < i19) {
                int i66 = i65;
                iArr28[i66] = rVar.i(3);
                i65 = i66 + 1;
            }
        } else {
            Arrays.fill(iArr28, 0, i19, i20);
        }
        int i67 = 0;
        while (i67 < iM2) {
            int i68 = i67;
            int[] iArr30 = iArr28;
            int[] iArr31 = iArr29;
            int iMax = 0;
            for (int i69 = 0; i69 < iArr5[i68]; i69++) {
                iMax = Math.max(iMax, iArr30[((i) a0VarF.get(iArr11[i68][i69])).f3030a]);
            }
            iArr31[i68] = iMax + 1;
            i67 = i68 + 1;
            iArr28 = iArr30;
            iArr29 = iArr31;
        }
        int[] iArr32 = iArr29;
        if (rVar.h()) {
            int i70 = 0;
            while (i70 < i18) {
                int i71 = i70 + 1;
                int i72 = i71;
                while (i72 < i19) {
                    if (zArr12[i72][i70]) {
                        rVar.t(3);
                    }
                    i72++;
                    i18 = i18;
                }
                i70 = i71;
            }
        }
        rVar.s();
        int iM4 = rVar.m() + 1;
        F fI2 = I.i();
        fI2.b(jVarG);
        if (iM4 > 1) {
            fI2.b(jVarG2);
            for (int i73 = 2; i73 < iM4; i73++) {
                jVarG2 = g(rVar, rVar.h(), i20, jVarG2);
                fI2.b(jVarG2);
            }
        }
        a0 a0VarF2 = fI2.f();
        int iM5 = rVar.m() + iM2;
        if (iM5 > iM2) {
            return new B2.b((a0) null, kVar2, (k) null, (k) null);
        }
        int i74 = rVar.i(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, iM5, i25);
        int[] iArr33 = new int[iM5];
        int i75 = 0;
        int[] iArr34 = new int[iM5];
        int i76 = 0;
        while (i76 < iM2) {
            iArr33[i76] = i75;
            iArr34[i76] = iArr12[i76];
            if (i74 == 0) {
                i10 = i76;
                zArr2 = zArr13;
                iArr2 = iArr33;
                iArr3 = iArr5;
                Arrays.fill(zArr13[i10], i75, iArr5[i10], true);
                iArr2[i10] = iArr3[i10];
            } else {
                i10 = i76;
                zArr2 = zArr13;
                iArr2 = iArr33;
                iArr3 = iArr5;
                if (i74 == 1) {
                    int i77 = iArr12[i10];
                    for (int i78 = 0; i78 < iArr3[i10]; i78++) {
                        zArr2[i10][i78] = iArr11[i10][i78] == i77;
                    }
                    iArr2[i10] = 1;
                } else {
                    i75 = 0;
                    zArr2[0][0] = true;
                    iArr2[0] = 1;
                }
                i76 = i10 + 1;
                zArr13 = zArr2;
                iArr33 = iArr2;
                iArr5 = iArr3;
            }
            i75 = 0;
            i76 = i10 + 1;
            zArr13 = zArr2;
            iArr33 = iArr2;
            iArr5 = iArr3;
        }
        boolean[][] zArr14 = zArr13;
        int[] iArr35 = iArr33;
        int[] iArr36 = iArr5;
        int[] iArr37 = new int[i25];
        int i79 = 2;
        int[] iArr38 = new int[2];
        iArr38[1] = i25;
        iArr38[i75] = iM5;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr38);
        int i80 = 1;
        int i81 = 0;
        while (i80 < iM5) {
            if (i74 == i79) {
                for (int i82 = 0; i82 < iArr36[i80]; i82++) {
                    zArr14[i80][i82] = rVar.h();
                    int i83 = iArr35[i80];
                    boolean z11 = zArr14[i80][i82];
                    iArr35[i80] = i83 + (z11 ? 1 : 0);
                    if (z11) {
                        iArr34[i80] = iArr11[i80][i82];
                    }
                }
            }
            if (i81 == 0) {
                i9 = 0;
                if (iArr11[i80][0] == 0 && zArr14[i80][0]) {
                    for (int i84 = 1; i84 < iArr36[i80]; i84++) {
                        if (iArr11[i80][i84] == i54 && zArr14[i80][i54]) {
                            i81 = i80;
                        }
                    }
                }
            } else {
                i9 = 0;
            }
            int i85 = i9;
            while (i85 < iArr36[i80]) {
                if (iM4 > 1) {
                    zArr15[i80][i85] = zArr14[i80][i85];
                    a0Var = a0VarF2;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int iC = p099x2.c.c(iM4);
                    if (!zArr[i80][i85]) {
                        int i86 = ((i) a0VarF.get(iArr11[i80][i85])).f3030a;
                        int i87 = i9;
                        while (i87 < i85) {
                            int i88 = i87;
                            if (zArr9[i86][((i) a0VarF.get(iArr11[i80][i88])).f3030a]) {
                                zArr[i80][i85] = true;
                                break;
                            }
                            i87 = i88 + 1;
                        }
                    }
                    if (zArr[i80][i85]) {
                        if (i81 <= 0 || i80 != i81) {
                            rVar.t(iC);
                        } else {
                            iArr37[i85] = rVar.i(iC);
                        }
                    }
                } else {
                    a0Var = a0VarF2;
                    zArr = zArr15;
                }
                i85++;
                a0VarF2 = a0Var;
                zArr15 = zArr;
            }
            a0 a0Var2 = a0VarF2;
            boolean[][] zArr16 = zArr15;
            if (iArr35[i80] == 1 && iArr27[iArr34[i80]] > 0) {
                rVar.s();
            }
            i80++;
            a0VarF2 = a0Var2;
            zArr15 = zArr16;
            i79 = 2;
        }
        a0 a0Var3 = a0VarF2;
        boolean[][] zArr17 = zArr15;
        if (i81 == 0) {
            return new B2.b((a0) null, kVar2, (k) null, (k) null);
        }
        int iM6 = rVar.m();
        int i89 = iM6 + 1;
        p091v2.r.d(i89, "expectedSize");
        p091v2.r.d(i89, "initialCapacity");
        int[] iArr39 = new int[i19];
        Object[] objArrCopyOf = new Object[i89];
        int i90 = 0;
        int i91 = 0;
        boolean z12 = false;
        while (i90 < i89) {
            int i92 = i90;
            int i93 = rVar.i(16);
            int i94 = rVar.i(16);
            boolean z13 = z12;
            if (rVar.h()) {
                i6 = rVar.i(2);
                if (i6 == 3) {
                    rVar.s();
                }
                i7 = rVar.i(4);
                i8 = rVar.i(4);
            } else {
                i6 = 0;
                i7 = 0;
                i8 = 0;
            }
            if (rVar.h()) {
                int iM7 = rVar.m();
                int iM8 = rVar.m();
                int iM9 = rVar.m();
                int iM10 = rVar.m();
                i93 -= (iM7 + iM8) * ((i6 == 1 || i6 == 2) ? 2 : 1);
                i94 -= (iM9 + iM10) * (i6 == 1 ? 2 : 1);
            }
            l lVar = new l(i6, i7, i8, i93, i94);
            int iE = C.e(objArrCopyOf.length, i91 + 1);
            if (iE > objArrCopyOf.length || z13) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
                z4 = false;
            } else {
                z4 = z13;
            }
            objArrCopyOf[i91] = lVar;
            i91++;
            i90 = i92 + 1;
            z12 = z4;
        }
        if (i89 <= 1 || !rVar.h()) {
            for (int i95 = 1; i95 < i19; i95++) {
                iArr39[i95] = Math.min(i95, iM6);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int iC2 = p099x2.c.c(i89);
            for (int i96 = 1; i96 < i19; i96++) {
                iArr39[i96] = rVar.i(iC2);
            }
        }
        k kVar3 = new k(I.h(i91, objArrCopyOf), iArr39, 1);
        rVar.t(2);
        for (int i97 = 1; i97 < i19; i97++) {
            if (iArr27[iArr26[i97]] == 0) {
                rVar.s();
            }
        }
        for (int i98 = 1; i98 < iM5; i98++) {
            boolean zH12 = rVar.h();
            int i99 = 0;
            while (i99 < iArr32[i98]) {
                if ((i99 <= 0 || !zH12) ? i99 == 0 : rVar.h()) {
                    for (int i100 = 0; i100 < iArr36[i98]; i100++) {
                        if (zArr17[i98][i100]) {
                            rVar.m();
                        }
                    }
                    rVar.m();
                    rVar.m();
                }
                i99++;
            }
        }
        int iM11 = rVar.m() + 2;
        if (rVar.h()) {
            rVar.t(iM11);
        } else {
            for (int i101 = 1; i101 < i19; i101++) {
                for (int i102 = 0; i102 < i101; i102++) {
                    if (zArr12[i101][i102]) {
                        rVar.t(iM11);
                    }
                }
            }
        }
        int iM12 = rVar.m();
        for (int i103 = 1; i103 <= iM12; i103++) {
            rVar.t(8);
        }
        if (rVar.h()) {
            int i104 = rVar.f2795e;
            if (i104 > 0) {
                rVar.t(8 - i104);
            }
            if (!rVar.h() ? rVar.h() : true) {
                rVar.s();
            }
            boolean zH13 = rVar.h();
            boolean zH14 = rVar.h();
            if (zH13 || zH14) {
                for (int i105 = 0; i105 < iM2; i105++) {
                    for (int i106 = 0; i106 < iArr32[i105]; i106++) {
                        boolean zH15 = zH13 ? rVar.h() : false;
                        boolean zH16 = zH14 ? rVar.h() : false;
                        if (zH15) {
                            rVar.t(32);
                        }
                        if (zH16) {
                            rVar.t(18);
                        }
                    }
                }
            }
            boolean zH17 = rVar.h();
            int i107 = zH17 ? rVar.i(4) + 1 : i19;
            p091v2.r.d(i107, "expectedSize");
            p091v2.r.d(i107, "initialCapacity");
            int[] iArr40 = new int[i19];
            Object[] objArrCopyOf2 = new Object[i107];
            int i108 = 0;
            int i109 = 0;
            boolean z14 = false;
            while (i108 < i107) {
                rVar.t(3);
                int i110 = rVar.h() ? 1 : 2;
                int iF = C0082g.f(rVar.i(8));
                boolean z15 = zH17;
                int iG = C0082g.g(rVar.i(8));
                rVar.t(8);
                n nVar = new n(iF, i110, iG);
                int iE2 = C.e(objArrCopyOf2.length, i109 + 1);
                if (iE2 > objArrCopyOf2.length || z14) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iE2);
                    z14 = false;
                }
                objArrCopyOf2[i109] = nVar;
                i108++;
                i109++;
                zH17 = z15;
                z14 = z14;
            }
            if (zH17 && i107 > 1) {
                for (int i111 = 0; i111 < i19; i111++) {
                    iArr40[i111] = rVar.i(4);
                }
            }
            kVar = new k(I.h(i109, objArrCopyOf2), iArr40, 2);
        } else {
            kVar = null;
        }
        return new B2.b(a0VarF, new k(a0Var3, iArr37, 0), kVar3, kVar);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ae A[PHI: r19
      0x01ae: PHI (r19v6 float) = (r19v3 float), (r19v9 float), (r19v3 float), (r19v3 float), (r19v10 float) binds: [B:94:0x0190, B:104:0x01b5, B:98:0x01a6, B:99:0x01a8, B:100:0x01aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:102:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:108:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:113:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:114:0x01de  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:122:0x0208  */
    /* JADX WARN: Code duplicated, block: B:125:0x0214  */
    /* JADX WARN: Code duplicated, block: B:128:0x021f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0228  */
    /* JADX WARN: Code duplicated, block: B:134:0x022f  */
    /* JADX WARN: Code duplicated, block: B:137:0x023b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0261  */
    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x012e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0140  */
    /* JADX WARN: Code duplicated, block: B:67:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:69:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x014c  */
    /* JADX WARN: Code duplicated, block: B:72:0x014f  */
    /* JADX WARN: Code duplicated, block: B:93:0x018c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0192  */
    /* JADX WARN: Code duplicated, block: B:97:0x019c  */
    public static p k(byte[] bArr, int i4, int i5) {
        int iM;
        int iM2;
        int i6;
        boolean z4;
        int i7;
        int iM3;
        boolean z5;
        boolean zH;
        int i8;
        int i9;
        int i10;
        int iM4;
        int iF;
        float f3;
        int i11;
        int i12;
        int i13;
        float f5;
        int i14;
        int i15;
        int iG;
        boolean zH2;
        boolean zH3;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        X.r rVar = new X.r(bArr, i4 + 1, i5);
        int i21 = rVar.i(8);
        int i22 = rVar.i(8);
        int i23 = rVar.i(8);
        int iM5 = rVar.m();
        if (i21 == 100 || i21 == 110 || i21 == 122 || i21 == 244 || i21 == 44 || i21 == 83 || i21 == 86 || i21 == 118 || i21 == 128 || i21 == 138) {
            iM = rVar.m();
            boolean zH4 = iM == 3 ? rVar.h() : false;
            int iM6 = rVar.m();
            iM2 = rVar.m();
            rVar.s();
            if (rVar.h()) {
                int i24 = iM != 3 ? 8 : 12;
                i6 = 16;
                int i25 = 0;
                while (i25 < i24) {
                    if (rVar.h()) {
                        int i26 = i25 < 6 ? 16 : 64;
                        int iN = 8;
                        int i27 = 8;
                        for (int i28 = 0; i28 < i26; i28++) {
                            if (iN != 0) {
                                iN = ((rVar.n() + i27) + 256) % 256;
                            }
                            if (iN != 0) {
                                i27 = iN;
                            }
                        }
                    }
                    i25++;
                }
            } else {
                i6 = 16;
            }
            z4 = zH4;
            i7 = iM6;
        } else {
            iM = 1;
            i6 = 16;
            i7 = 0;
            z4 = false;
            iM2 = 0;
        }
        int iM7 = rVar.m() + 4;
        int iM8 = rVar.m();
        if (iM8 != 0) {
            if (iM8 == 1) {
                boolean zH5 = rVar.h();
                rVar.n();
                rVar.n();
                i21 = i21;
                long jM = rVar.m();
                iM8 = iM8;
                for (int i29 = 0; i29 < jM; i29++) {
                    rVar.m();
                }
                iM2 = iM2;
                z5 = zH5;
                iM3 = 0;
            } else {
                iM3 = 0;
            }
            rVar.m();
            rVar.s();
            int iM9 = rVar.m() + 1;
            int iM10 = rVar.m() + 1;
            zH = rVar.h();
            i8 = 2 - (zH ? 1 : 0);
            int i30 = iM10 * i8;
            if (!zH) {
                rVar.s();
            }
            rVar.s();
            i9 = iM9 * 16;
            i10 = i30 * 16;
            if (rVar.h()) {
                int iM11 = rVar.m();
                int iM12 = rVar.m();
                int iM13 = rVar.m();
                int iM14 = rVar.m();
                if (iM == 0) {
                    i19 = 1;
                } else {
                    if (iM == 3) {
                        i19 = 1;
                    } else {
                        i19 = 2;
                    }
                    if (iM == 1) {
                        i20 = 2;
                    } else {
                        i20 = 1;
                    }
                    i8 *= i20;
                }
                i9 -= (iM11 + iM12) * i19;
                i10 -= (iM13 + iM14) * i8;
            }
            int i31 = i10;
            int i32 = i9;
            int i33 = i21;
            iM4 = ((i33 != 44 || i33 == 86 || i33 == 100 || i33 == 110 || i33 == 122 || i33 == 244) && (i22 & 16) != 0) ? 0 : i6;
            iF = -1;
            f3 = 1.0f;
            if (rVar.h()) {
                if (!rVar.h()) {
                    i16 = rVar.i(8);
                    if (i16 == 255) {
                        int i34 = i6;
                        i17 = rVar.i(i34);
                        i18 = rVar.i(i34);
                        if (i17 != 0 && i18 != 0) {
                            f3 = i17 / i18;
                        }
                    } else if (i16 < 17) {
                        f3 = f3076b[i16];
                    } else {
                        A2.j.s("Unexpected aspect_ratio_idc value: ", i16, "NalUnitUtil");
                    }
                }
                if (rVar.h()) {
                    rVar.s();
                }
                if (rVar.h()) {
                    rVar.t(3);
                    if (rVar.h()) {
                        i15 = 1;
                    } else {
                        i15 = 2;
                    }
                    if (rVar.h()) {
                        int i35 = rVar.i(8);
                        int i36 = rVar.i(8);
                        rVar.t(8);
                        iF = C0082g.f(i35);
                        iG = C0082g.g(i36);
                    } else {
                        iG = -1;
                    }
                } else {
                    i15 = -1;
                    iG = -1;
                }
                if (rVar.h()) {
                    rVar.m();
                    rVar.m();
                }
                if (rVar.h()) {
                    rVar.t(65);
                }
                zH2 = rVar.h();
                if (zH2) {
                    l(rVar);
                }
                zH3 = rVar.h();
                if (zH3) {
                    l(rVar);
                }
                if (zH2 || zH3) {
                    rVar.s();
                }
                rVar.s();
                if (rVar.h()) {
                    rVar.s();
                    rVar.m();
                    rVar.m();
                    rVar.m();
                    rVar.m();
                    iM4 = rVar.m();
                    rVar.m();
                }
                f5 = f3;
                i14 = iF;
                i12 = i15;
                i13 = iG;
                i11 = iM4;
            } else {
                iM7 = iM7;
                i11 = iM4;
                i12 = -1;
                i13 = -1;
                f5 = 1.0f;
                i14 = -1;
            }
            return new p(i33, i22, i23, iM5, i32, i31, f5, i7, iM2, z4, zH, iM7, iM8, iM3, z5, i14, i12, i13, i11);
        }
        iM3 = rVar.m() + 4;
        z5 = false;
        rVar.m();
        rVar.s();
        int iM15 = rVar.m() + 1;
        int iM16 = rVar.m() + 1;
        zH = rVar.h();
        i8 = 2 - (zH ? 1 : 0);
        int i37 = iM16 * i8;
        if (!zH) {
            rVar.s();
        }
        rVar.s();
        i9 = iM15 * 16;
        i10 = i37 * 16;
        if (rVar.h()) {
            int iM17 = rVar.m();
            int iM18 = rVar.m();
            int iM19 = rVar.m();
            int iM110 = rVar.m();
            if (iM == 0) {
                i19 = 1;
            } else {
                if (iM == 3) {
                    i19 = 1;
                } else {
                    i19 = 2;
                }
                if (iM == 1) {
                    i20 = 2;
                } else {
                    i20 = 1;
                }
                i8 *= i20;
            }
            i9 -= (iM17 + iM18) * i19;
            i10 -= (iM19 + iM110) * i8;
        }
        int i38 = i10;
        int i39 = i9;
        int i310 = i21;
        if (i310 != 44) {
        }
        iF = -1;
        f3 = 1.0f;
        if (rVar.h()) {
            if (!rVar.h()) {
                i16 = rVar.i(8);
                if (i16 == 255) {
                    int i311 = i6;
                    i17 = rVar.i(i311);
                    i18 = rVar.i(i311);
                    if (i17 != 0) {
                        f3 = i17 / i18;
                    }
                } else if (i16 < 17) {
                    f3 = f3076b[i16];
                } else {
                    A2.j.s("Unexpected aspect_ratio_idc value: ", i16, "NalUnitUtil");
                }
            }
            if (rVar.h()) {
                rVar.s();
            }
            if (rVar.h()) {
                rVar.t(3);
                if (rVar.h()) {
                    i15 = 1;
                } else {
                    i15 = 2;
                }
                if (rVar.h()) {
                    int i312 = rVar.i(8);
                    int i313 = rVar.i(8);
                    rVar.t(8);
                    iF = C0082g.f(i312);
                    iG = C0082g.g(i313);
                } else {
                    iG = -1;
                }
            } else {
                i15 = -1;
                iG = -1;
            }
            if (rVar.h()) {
                rVar.m();
                rVar.m();
            }
            if (rVar.h()) {
                rVar.t(65);
            }
            zH2 = rVar.h();
            if (zH2) {
                l(rVar);
            }
            zH3 = rVar.h();
            if (zH3) {
                l(rVar);
            }
            if (zH2) {
                rVar.s();
            } else {
                rVar.s();
            }
            rVar.s();
            if (rVar.h()) {
                rVar.s();
                rVar.m();
                rVar.m();
                rVar.m();
                rVar.m();
                iM4 = rVar.m();
                rVar.m();
            }
            f5 = f3;
            i14 = iF;
            i12 = i15;
            i13 = iG;
            i11 = iM4;
        } else {
            iM7 = iM7;
            i11 = iM4;
            i12 = -1;
            i13 = -1;
            f5 = 1.0f;
            i14 = -1;
        }
        return new p(i310, i22, i23, iM5, i39, i38, f5, i7, iM2, z4, zH, iM7, iM8, iM3, z5, i14, i12, i13, i11);
    }

    public static void l(X.r rVar) {
        int iM = rVar.m() + 1;
        rVar.t(8);
        for (int i4 = 0; i4 < iM; i4++) {
            rVar.m();
            rVar.m();
            rVar.s();
        }
        rVar.t(20);
    }

    public static ArrayList m(ByteBuffer byteBuffer) {
        int iRemaining;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            try {
                byte b5 = byteBufferAsReadOnlyBuffer.get();
                int i4 = (b5 >> 3) & 15;
                if (((b5 >> 2) & 1) != 0) {
                    byteBufferAsReadOnlyBuffer.get();
                }
                if (((b5 >> 1) & 1) != 0) {
                    iRemaining = 0;
                    for (int i5 = 0; i5 < 8; i5++) {
                        byte b6 = byteBufferAsReadOnlyBuffer.get();
                        iRemaining |= (b6 & 127) << (i5 * 7);
                        if ((b6 & 128) == 0) {
                            break;
                        }
                    }
                } else {
                    iRemaining = byteBufferAsReadOnlyBuffer.remaining();
                }
                if (byteBufferAsReadOnlyBuffer.position() + iRemaining > byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iRemaining);
                arrayList.add(new t(i4, byteBufferDuplicate));
                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iRemaining);
            } catch (BufferUnderflowException unused) {
            }
        }
        return arrayList;
    }

    public static int n(byte[] bArr, int i4) {
        int i5;
        synchronized (f3077c) {
            int i6 = 0;
            int i7 = 0;
            while (i6 < i4) {
                while (true) {
                    if (i6 >= i4 - 2) {
                        i6 = i4;
                        break;
                    }
                    try {
                        if (bArr[i6] == 0 && bArr[i6 + 1] == 0 && bArr[i6 + 2] == 3) {
                            break;
                        }
                        i6++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i6 < i4) {
                    int[] iArr = d;
                    if (iArr.length <= i7) {
                        d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    d[i7] = i6;
                    i6 += 3;
                    i7++;
                }
            }
            i5 = i4 - i7;
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < i7; i10++) {
                int i11 = d[i10] - i9;
                System.arraycopy(bArr, i9, bArr, i8, i11);
                int i12 = i8 + i11;
                int i13 = i12 + 1;
                bArr[i12] = 0;
                i8 = i12 + 2;
                bArr[i13] = 0;
                i9 += i11 + 3;
            }
            System.arraycopy(bArr, i9, bArr, i8, i5 - i8);
        }
        return i5;
    }
}
