package p104z0;

import B2.b;
import U.H;
import W2.t;
import X.AbstractC0129d;
import X.s;
import Y.i;
import Y.j;
import Y.m;
import Y.q;
import java.util.Collections;
import java.util.List;
import p091v2.I;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f9380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9382c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9384f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f9387j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f9388k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f9389l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f9390m;
    public final String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f9391o;

    public v(List list, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, float f3, int i14, String str, b bVar) {
        this.f9380a = list;
        this.f9381b = i4;
        this.f9382c = i5;
        this.d = i6;
        this.f9383e = i7;
        this.f9384f = i8;
        this.g = i9;
        this.f9385h = i10;
        this.f9386i = i11;
        this.f9387j = i12;
        this.f9388k = i13;
        this.f9389l = f3;
        this.f9390m = i14;
        this.n = str;
        this.f9391o = bVar;
    }

    public static v a(s sVar, boolean z4, b bVar) throws H {
        boolean z5;
        t tVarH;
        int i4 = 4;
        try {
            if (z4) {
                sVar.N(4);
            } else {
                sVar.N(21);
            }
            int iZ = sVar.z() & 3;
            int iZ2 = sVar.z();
            int i5 = sVar.f2799b;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (true) {
                z5 = true;
                if (i7 >= iZ2) {
                    break;
                }
                sVar.N(1);
                int iG = sVar.G();
                for (int i9 = 0; i9 < iG; i9++) {
                    int iG2 = sVar.G();
                    i8 += iG2 + 4;
                    sVar.N(iG2);
                }
                i7++;
            }
            sVar.M(i5);
            byte[] bArr = new byte[i8];
            b bVar2 = bVar;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            float f3 = 1.0f;
            String strB = null;
            int i20 = 0;
            int i21 = 0;
            while (i20 < iZ2) {
                int iZ3 = sVar.z() & 63;
                int iG3 = sVar.G();
                int i22 = i6;
                b bVarJ = bVar2;
                while (i22 < iG3) {
                    boolean z6 = z5;
                    int iG4 = sVar.G();
                    int i23 = iZ;
                    System.arraycopy(q.f3075a, i6, bArr, i21, i4);
                    int i24 = i21 + 4;
                    System.arraycopy(sVar.f2798a, sVar.f2799b, bArr, i24, iG4);
                    if (iZ3 == 32 && i22 == 0) {
                        bVarJ = q.j(bArr, i24, i24 + iG4);
                    } else {
                        if (iZ3 == 33 && i22 == 0) {
                            m mVarI = q.i(bArr, i24, i24 + iG4, bVarJ);
                            i10 = mVarI.f3043a + 1;
                            i11 = mVarI.g;
                            int i25 = mVarI.f3048h;
                            i13 = mVarI.f3045c + 8;
                            i14 = mVarI.d + 8;
                            int i26 = mVarI.f3051k;
                            i12 = i25;
                            int i27 = mVarI.f3052l;
                            int i28 = mVarI.f3053m;
                            float f5 = mVarI.f3049i;
                            int i29 = mVarI.f3050j;
                            j jVar = mVarI.f3044b;
                            if (jVar != null) {
                                strB = AbstractC0129d.b(jVar.f3032a, jVar.f3033b, jVar.f3034c, jVar.d, jVar.f3035e, jVar.f3036f);
                            }
                            i19 = i29;
                            f3 = f5;
                            i17 = i28;
                            i16 = i27;
                            i15 = i26;
                        } else if (iZ3 == 39 && i22 == 0 && (tVarH = q.h(bArr, i24, i24 + iG4)) != null && bVarJ != null) {
                            i6 = 0;
                            i18 = tVarH.f2671a == ((i) ((I) bVarJ.f162l).get(0)).f3031b ? 4 : 5;
                        }
                        i6 = 0;
                    }
                    i21 = i24 + iG4;
                    sVar.N(iG4);
                    i22++;
                    z5 = z6;
                    iZ = i23;
                    i4 = 4;
                }
                i20++;
                bVar2 = bVarJ;
                i4 = 4;
            }
            return new v(i8 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iZ + 1, i10, i11, i12, i13, i14, i15, i16, i17, i18, f3, i19, strB, bVar2);
        } catch (ArrayIndexOutOfBoundsException e5) {
            throw H.a(e5, "Error parsing".concat(z4 ? "L-HEVC config" : "HEVC config"));
        }
    }
}
