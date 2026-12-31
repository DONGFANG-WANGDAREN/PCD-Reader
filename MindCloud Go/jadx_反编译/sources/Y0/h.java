package Y0;

import W0.k;
import W0.l;
import X.AbstractC0126a;
import X.G;
import X.InterfaceC0132g;
import X.r;
import X.s;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import io.sentry.vendor.Base64;
import java.util.ArrayList;
import java.util.List;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements l {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte[] f3113r = {0, 7, 8, 15};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f3114s = {0, 119, -120, -1};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f3115t = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f3116k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f3117l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Canvas f3118m;
    public final b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a f3119o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final g f3120p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Bitmap f3121q;

    public h(List list) {
        s sVar = new s((byte[]) list.get(0));
        int iG = sVar.G();
        int iG2 = sVar.G();
        Paint paint = new Paint();
        this.f3116k = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f3117l = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f3118m = new Canvas();
        this.n = new b(719, 575, 0, 719, 0, 575);
        this.f3119o = new a(0, new int[]{0, -1, -16777216, -8421505}, e(), f());
        this.f3120p = new g(iG, iG2);
    }

    public static byte[] d(int i4, int i5, r rVar) {
        byte[] bArr = new byte[i4];
        for (int i6 = 0; i6 < i4; i6++) {
            bArr[i6] = (byte) rVar.i(i5);
        }
        return bArr;
    }

    public static int[] e() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i4 = 1; i4 < 16; i4++) {
            if (i4 < 8) {
                iArr[i4] = g(255, (i4 & 1) != 0 ? 255 : 0, (i4 & 2) != 0 ? 255 : 0, (i4 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i4] = g(255, (i4 & 1) != 0 ? 127 : 0, (i4 & 2) != 0 ? 127 : 0, (i4 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] f() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            if (i4 < 8) {
                iArr[i4] = g(63, (i4 & 1) != 0 ? 255 : 0, (i4 & 2) != 0 ? 255 : 0, (i4 & 4) == 0 ? 0 : 255);
            } else {
                int i5 = i4 & 136;
                if (i5 == 0) {
                    iArr[i4] = g(255, ((i4 & 1) != 0 ? 85 : 0) + ((i4 & 16) != 0 ? 170 : 0), ((i4 & 2) != 0 ? 85 : 0) + ((i4 & 32) != 0 ? 170 : 0), ((i4 & 4) == 0 ? 0 : 85) + ((i4 & 64) == 0 ? 0 : 170));
                } else if (i5 == 8) {
                    iArr[i4] = g(127, ((i4 & 1) != 0 ? 85 : 0) + ((i4 & 16) != 0 ? 170 : 0), ((i4 & 2) != 0 ? 85 : 0) + ((i4 & 32) != 0 ? 170 : 0), ((i4 & 4) == 0 ? 0 : 85) + ((i4 & 64) == 0 ? 0 : 170));
                } else if (i5 == 128) {
                    iArr[i4] = g(255, ((i4 & 1) != 0 ? 43 : 0) + 127 + ((i4 & 16) != 0 ? 85 : 0), ((i4 & 2) != 0 ? 43 : 0) + 127 + ((i4 & 32) != 0 ? 85 : 0), ((i4 & 4) == 0 ? 0 : 43) + 127 + ((i4 & 64) == 0 ? 0 : 85));
                } else if (i5 == 136) {
                    iArr[i4] = g(255, ((i4 & 1) != 0 ? 43 : 0) + ((i4 & 16) != 0 ? 85 : 0), ((i4 & 2) != 0 ? 43 : 0) + ((i4 & 32) != 0 ? 85 : 0), ((i4 & 4) == 0 ? 0 : 43) + ((i4 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int g(int i4, int i5, int i6, int i7) {
        return (i4 << 24) | (i5 << 16) | (i6 << 8) | i7;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:119:0x0203 A[LOOP:3: B:87:0x0156->B:119:0x0203, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ff A[SYNTHETIC] */
    public static void h(byte[] bArr, int[] iArr, int i4, int i5, int i6, Paint paint, Canvas canvas) {
        byte[] bArr2;
        char c5;
        char c6;
        int i7;
        int i8;
        boolean z4;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z5;
        int i14;
        r rVar = new r(bArr, bArr.length);
        int i15 = i5;
        int i16 = i6;
        byte[] bArrD = null;
        byte[] bArrD2 = null;
        byte[] bArrD3 = null;
        while (rVar.b() != 0) {
            int i17 = 8;
            int i18 = rVar.i(8);
            if (i18 != 240) {
                int i19 = 3;
                int i20 = 2;
                int i21 = 4;
                switch (i18) {
                    case 16:
                        if (i4 == 3) {
                            bArr2 = bArrD == null ? f3114s : bArrD;
                        } else if (i4 == 2) {
                            bArr2 = bArrD3 == null ? f3113r : bArrD3;
                        } else {
                            bArr2 = null;
                        }
                        boolean z6 = false;
                        while (true) {
                            int i22 = rVar.i(2);
                            if (i22 != 0) {
                                i7 = i22;
                                i8 = 1;
                            } else {
                                if (rVar.h()) {
                                    int i23 = rVar.i(3) + 3;
                                    i7 = rVar.i(2);
                                    i8 = i23;
                                } else {
                                    if (rVar.h()) {
                                        i8 = 1;
                                        c5 = '\b';
                                        c6 = 4;
                                    } else {
                                        int i24 = rVar.i(2);
                                        if (i24 == 0) {
                                            c5 = '\b';
                                            c6 = 4;
                                            z6 = true;
                                        } else if (i24 == 1) {
                                            c5 = '\b';
                                            c6 = 4;
                                            i8 = 2;
                                        } else if (i24 == 2) {
                                            c5 = '\b';
                                            c6 = 4;
                                            i8 = rVar.i(4) + 12;
                                            i7 = rVar.i(2);
                                            z6 = z6;
                                        } else if (i24 != 3) {
                                            z6 = z6;
                                            c5 = '\b';
                                            c6 = 4;
                                        } else {
                                            c5 = '\b';
                                            int i25 = rVar.i(8) + 29;
                                            i7 = rVar.i(2);
                                            z6 = z6;
                                            i8 = i25;
                                            c6 = 4;
                                        }
                                        i7 = 0;
                                        i8 = 0;
                                    }
                                    i7 = 0;
                                }
                                if (i8 == 0 && paint != null) {
                                    if (bArr2 != 0) {
                                        i7 = bArr2[i7];
                                    }
                                    paint.setColor(iArr[i7]);
                                    canvas.drawRect(i15, i16, i15 + i8, i16 + 1, paint);
                                }
                                i15 += i8;
                                if (z6) {
                                    rVar.c();
                                } else {
                                    paint = paint;
                                    z6 = z6;
                                }
                            }
                            c5 = '\b';
                            c6 = 4;
                            if (i8 == 0) {
                            }
                            i15 += i8;
                            if (z6) {
                                rVar.c();
                            } else {
                                paint = paint;
                                z6 = z6;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr3 = i4 == 3 ? bArrD2 == null ? f3115t : bArrD2 : null;
                        boolean z7 = false;
                        while (true) {
                            int i26 = rVar.i(i21);
                            if (i26 != 0) {
                                z4 = z7;
                                i11 = i26;
                                i9 = 1;
                            } else if (rVar.h()) {
                                if (rVar.h()) {
                                    int i27 = rVar.i(i20);
                                    if (i27 == 0) {
                                        z4 = z7;
                                        i9 = 1;
                                    } else if (i27 != 1) {
                                        if (i27 == i20) {
                                            i9 = rVar.i(i21) + 9;
                                            i10 = rVar.i(i21);
                                        } else if (i27 != i19) {
                                            z4 = z7;
                                            i9 = 0;
                                        } else {
                                            i9 = rVar.i(i17) + 25;
                                            i10 = rVar.i(i21);
                                        }
                                        i11 = i10;
                                    } else {
                                        z4 = z7;
                                        i9 = i20;
                                    }
                                    i11 = 0;
                                } else {
                                    i9 = rVar.i(i20) + 4;
                                    i11 = rVar.i(i21);
                                }
                                z4 = z7;
                            } else {
                                int i28 = rVar.i(i19);
                                if (i28 != 0) {
                                    i9 = i28 + 2;
                                    z4 = z7;
                                } else {
                                    z4 = true;
                                    i9 = 0;
                                }
                                i11 = 0;
                            }
                            if (i9 == 0 || paint == 0) {
                                i12 = i19;
                                i13 = i20;
                            } else {
                                if (bArr3 != 0) {
                                    i11 = bArr3[i11];
                                }
                                paint.setColor(iArr[i11]);
                                i12 = i19;
                                i13 = 2;
                                canvas.drawRect(i15, i16, i15 + i9, i16 + 1, paint);
                            }
                            i15 += i9;
                            if (z4) {
                                rVar.c();
                            } else {
                                z7 = z4;
                                i19 = i12;
                                i20 = i13;
                                i21 = 4;
                                i17 = 8;
                            }
                            break;
                        }
                        break;
                    case 18:
                        boolean z8 = false;
                        while (true) {
                            int i29 = rVar.i(8);
                            if (i29 != 0) {
                                z5 = z8;
                                i14 = 1;
                            } else if (rVar.h()) {
                                z5 = z8;
                                i14 = rVar.i(7);
                                i29 = rVar.i(8);
                            } else {
                                int i30 = rVar.i(7);
                                if (i30 != 0) {
                                    z5 = z8;
                                    i14 = i30;
                                    i29 = 0;
                                } else {
                                    z5 = true;
                                    i29 = 0;
                                    i14 = 0;
                                }
                            }
                            if (i14 != 0 && paint != 0) {
                                paint.setColor(iArr[i29]);
                                canvas.drawRect(i15, i16, i15 + i14, i16 + 1, paint);
                            }
                            i15 += i14;
                            if (!z5) {
                                z8 = z5;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (i18) {
                            case 32:
                                bArrD3 = d(4, 4, rVar);
                                break;
                            case 33:
                                bArrD = d(4, 8, rVar);
                                break;
                            case 34:
                                bArrD2 = d(16, 8, rVar);
                                break;
                        }
                        break;
                }
            } else {
                i16 += 2;
                i15 = i5;
            }
        }
    }

    public static a i(r rVar, int i4) {
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 8;
        int i11 = rVar.i(8);
        rVar.t(8);
        int i12 = 2;
        int i13 = i4 - 2;
        int i14 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrE = e();
        int[] iArrF = f();
        while (i13 > 0) {
            int i15 = rVar.i(i10);
            int i16 = rVar.i(i10);
            if ((i16 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (i16 & 64) != 0 ? iArrE : iArrF;
            }
            if ((i16 & 1) != 0) {
                i8 = rVar.i(i10);
                i9 = rVar.i(i10);
                i5 = rVar.i(i10);
                i7 = rVar.i(i10);
                i6 = i13 - 6;
            } else {
                int i17 = rVar.i(6) << i12;
                int i18 = rVar.i(4) << 4;
                i5 = rVar.i(4) << 4;
                i6 = i13 - 4;
                i7 = rVar.i(i12) << 6;
                i8 = i17;
                i9 = i18;
            }
            if (i8 == 0) {
                i9 = i14;
                i5 = i9;
                i7 = 255;
            }
            double d = i8;
            double d5 = i9 - 128;
            double d6 = i5 - 128;
            iArr[i15] = g((byte) (255 - (i7 & 255)), G.j((int) ((1.402d * d5) + d), 0, 255), G.j((int) ((d - (0.34414d * d6)) - (d5 * 0.71414d)), 0, 255), G.j((int) ((d6 * 1.772d) + d), 0, 255));
            i13 = i6;
            i14 = 0;
            i11 = i11;
            iArrF = iArrF;
            i10 = 8;
            i12 = 2;
        }
        return new a(i11, iArr2, iArrE, iArrF);
    }

    public static c j(r rVar) {
        byte[] bArr;
        int i4 = rVar.i(16);
        rVar.t(4);
        int i5 = rVar.i(2);
        boolean zH = rVar.h();
        rVar.t(1);
        byte[] bArr2 = G.f2731b;
        if (i5 != 1) {
            if (i5 == 0) {
                int i6 = rVar.i(16);
                int i7 = rVar.i(16);
                if (i6 > 0) {
                    bArr2 = new byte[i6];
                    rVar.l(bArr2, i6);
                }
                if (i7 > 0) {
                    bArr = new byte[i7];
                    rVar.l(bArr, i7);
                }
            }
            return new c(i4, zH, bArr2, bArr);
        }
        rVar.t(rVar.i(8) * 16);
        bArr = bArr2;
        return new c(i4, zH, bArr2, bArr);
    }

    @Override // W0.l
    public final void a(byte[] bArr, int i4, int i5, k kVar, InterfaceC0132g interfaceC0132g) {
        g gVar;
        boolean z4;
        W0.a aVar;
        char c5;
        char c6;
        char c7;
        int i6;
        int i7;
        e eVar;
        int i8;
        int i9;
        e eVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        r rVar = new r(bArr, i4 + i5);
        rVar.q(i4);
        while (true) {
            int iB = rVar.b();
            gVar = this.f3120p;
            z4 = true;
            if (iB >= 48 && rVar.i(8) == 15) {
                int i14 = rVar.i(8);
                int i15 = rVar.i(16);
                int i16 = rVar.i(16);
                int iF = rVar.f() + i16;
                if (i16 * 8 > rVar.b()) {
                    AbstractC0126a.s("DvbParser", "Data field length exceeds limit");
                    rVar.t(rVar.b());
                } else {
                    switch (i14) {
                        case 16:
                            if (i15 == gVar.f3106a) {
                                G1.a aVar2 = gVar.f3112i;
                                rVar.i(8);
                                int i17 = rVar.i(4);
                                int i18 = rVar.i(2);
                                rVar.t(2);
                                int i19 = i16 - 2;
                                SparseArray sparseArray = new SparseArray();
                                while (i19 > 0) {
                                    int i20 = rVar.i(8);
                                    rVar.t(8);
                                    i19 -= 6;
                                    sparseArray.put(i20, new d(rVar.i(16), rVar.i(16)));
                                }
                                G1.a aVar3 = new G1.a(i17, i18, sparseArray);
                                if (i18 != 0) {
                                    gVar.f3112i = aVar3;
                                    gVar.f3108c.clear();
                                    gVar.d.clear();
                                    gVar.f3109e.clear();
                                } else if (aVar2 != null && aVar2.f446a != i17) {
                                    gVar.f3112i = aVar3;
                                }
                            }
                            break;
                        case 17:
                            G1.a aVar4 = gVar.f3112i;
                            SparseArray sparseArray2 = gVar.f3108c;
                            if (i15 == gVar.f3106a && aVar4 != null) {
                                int i21 = rVar.i(8);
                                rVar.t(4);
                                boolean zH = rVar.h();
                                rVar.t(3);
                                int i22 = rVar.i(16);
                                int i23 = rVar.i(16);
                                rVar.i(3);
                                int i24 = rVar.i(3);
                                rVar.t(2);
                                int i25 = rVar.i(8);
                                int i26 = rVar.i(8);
                                int i27 = rVar.i(4);
                                int i28 = rVar.i(2);
                                rVar.t(2);
                                int i29 = i16 - 10;
                                SparseArray sparseArray3 = new SparseArray();
                                while (i29 > 0) {
                                    int i30 = rVar.i(16);
                                    int i31 = rVar.i(2);
                                    rVar.i(2);
                                    int i32 = rVar.i(12);
                                    rVar.t(4);
                                    int i33 = rVar.i(12);
                                    int i34 = i29 - 6;
                                    if (i31 == 1 || i31 == 2) {
                                        rVar.i(8);
                                        rVar.i(8);
                                        i29 -= 8;
                                    } else {
                                        i29 = i34;
                                    }
                                    sparseArray3.put(i30, new f(i32, i33));
                                }
                                e eVar3 = new e(i21, zH, i22, i23, i24, i25, i26, i27, i28, sparseArray3);
                                if (aVar4.f447b == 0 && (eVar2 = (e) sparseArray2.get(i21)) != null) {
                                    SparseArray sparseArray4 = eVar2.f3103j;
                                    for (int i35 = 0; i35 < sparseArray4.size(); i35++) {
                                        eVar3.f3103j.put(sparseArray4.keyAt(i35), (f) sparseArray4.valueAt(i35));
                                    }
                                }
                                sparseArray2.put(eVar3.f3096a, eVar3);
                            }
                            break;
                        case 18:
                            if (i15 == gVar.f3106a) {
                                a aVarI = i(rVar, i16);
                                gVar.d.put(aVarI.f3083a, aVarI);
                            } else if (i15 == gVar.f3107b) {
                                a aVarI2 = i(rVar, i16);
                                gVar.f3110f.put(aVarI2.f3083a, aVarI2);
                            }
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            if (i15 == gVar.f3106a) {
                                c cVarJ = j(rVar);
                                gVar.f3109e.put(cVarJ.f3091a, cVarJ);
                            } else if (i15 == gVar.f3107b) {
                                c cVarJ2 = j(rVar);
                                gVar.g.put(cVarJ2.f3091a, cVarJ2);
                            }
                            break;
                        case 20:
                            if (i15 == gVar.f3106a) {
                                rVar.t(4);
                                boolean zH2 = rVar.h();
                                rVar.t(3);
                                int i36 = rVar.i(16);
                                int i37 = rVar.i(16);
                                if (zH2) {
                                    int i38 = rVar.i(16);
                                    i10 = rVar.i(16);
                                    i13 = rVar.i(16);
                                    i11 = rVar.i(16);
                                    i12 = i38;
                                } else {
                                    i10 = i36;
                                    i11 = i37;
                                    i12 = 0;
                                    i13 = 0;
                                }
                                gVar.f3111h = new b(i36, i37, i12, i10, i13, i11);
                            }
                            break;
                    }
                    rVar.u(iF - rVar.f());
                }
            }
        }
        G1.a aVar5 = gVar.f3112i;
        if (aVar5 == null) {
            p091v2.G g = I.f8912l;
            aVar = new W0.a(-9223372036854775807L, -9223372036854775807L, a0.f8942o);
        } else {
            b bVar = gVar.f3111h;
            if (bVar == null) {
                bVar = this.n;
            }
            Bitmap bitmap = this.f3121q;
            Canvas canvas = this.f3118m;
            if (bitmap == null || bVar.f3086a + 1 != bitmap.getWidth() || bVar.f3087b + 1 != this.f3121q.getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f3086a + 1, bVar.f3087b + 1, Bitmap.Config.ARGB_8888);
                this.f3121q = bitmapCreateBitmap;
                canvas.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList = new ArrayList();
            SparseArray sparseArray5 = (SparseArray) aVar5.f448c;
            int i39 = 0;
            while (i39 < sparseArray5.size()) {
                canvas.save();
                d dVar = (d) sparseArray5.valueAt(i39);
                e eVar4 = (e) gVar.f3108c.get(sparseArray5.keyAt(i39));
                int i40 = dVar.f3094a + bVar.f3088c;
                int i41 = dVar.f3095b + bVar.f3089e;
                int i42 = eVar4.f3098c;
                int i43 = eVar4.f3100f;
                int i44 = eVar4.d;
                boolean z5 = z4;
                int i45 = i40 + i42;
                int i46 = i41 + i44;
                SparseArray sparseArray6 = sparseArray5;
                canvas.clipRect(i40, i41, Math.min(i45, bVar.d), Math.min(i46, bVar.f3090f));
                a aVar6 = (a) gVar.d.get(i43);
                if (aVar6 == null && (aVar6 = (a) gVar.f3110f.get(i43)) == null) {
                    aVar6 = this.f3119o;
                }
                SparseArray sparseArray7 = eVar4.f3103j;
                int i47 = i39;
                int i48 = 0;
                while (i48 < sparseArray7.size()) {
                    int iKeyAt = sparseArray7.keyAt(i48);
                    SparseArray sparseArray8 = sparseArray7;
                    f fVar = (f) sparseArray7.valueAt(i48);
                    int i49 = i41;
                    c cVar = (c) gVar.f3109e.get(iKeyAt);
                    if (cVar == null) {
                        cVar = (c) gVar.g.get(iKeyAt);
                    }
                    c cVar2 = cVar;
                    if (cVar2 != null) {
                        Paint paint = cVar2.f3092b ? null : this.f3116k;
                        int i50 = i40;
                        int i51 = eVar4.f3099e;
                        int i52 = i50 + fVar.f3104a;
                        int i53 = i49 + fVar.f3105b;
                        int i54 = i44;
                        Paint paint2 = paint;
                        i8 = i50;
                        i7 = i49;
                        e eVar5 = eVar4;
                        int[] iArr = i51 == 3 ? aVar6.d : i51 == 2 ? aVar6.f3085c : aVar6.f3084b;
                        eVar = eVar5;
                        i9 = i54;
                        h(cVar2.f3093c, iArr, i51, i52, i53, paint2, canvas);
                        h(cVar2.d, iArr, i51, i52, i53 + 1, paint2, canvas);
                    } else {
                        i7 = i49;
                        eVar = eVar4;
                        i8 = i40;
                        i9 = i44;
                    }
                    i48++;
                    i42 = i42;
                    i41 = i7;
                    eVar4 = eVar;
                    i40 = i8;
                    arrayList = arrayList;
                    sparseArray7 = sparseArray8;
                    bVar = bVar;
                    gVar = gVar;
                    i44 = i9;
                }
                b bVar2 = bVar;
                ArrayList arrayList2 = arrayList;
                g gVar2 = gVar;
                int i55 = i41;
                e eVar6 = eVar4;
                int i56 = i40;
                int i57 = i42;
                int i58 = i44;
                if (eVar6.f3097b) {
                    int i59 = eVar6.f3099e;
                    if (i59 == 3) {
                        i6 = aVar6.d[eVar6.g];
                        c7 = 2;
                    } else {
                        c7 = 2;
                        i6 = i59 == 2 ? aVar6.f3085c[eVar6.f3101h] : aVar6.f3084b[eVar6.f3102i];
                    }
                    Paint paint3 = this.f3117l;
                    paint3.setColor(i6);
                    c5 = c7;
                    c6 = 3;
                    canvas.drawRect(i56, i55, i45, i46, paint3);
                } else {
                    c5 = 2;
                    c6 = 3;
                }
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f3121q, i56, i55, i57, i58);
                float f3 = bVar2.f3086a;
                float f5 = bVar2.f3087b;
                arrayList2.add(new W.b(null, null, null, bitmapCreateBitmap2, i55 / f5, 0, 0, i56 / f3, 0, Integer.MIN_VALUE, -3.4028235E38f, i57 / f3, i58 / f5, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                i39 = i47 + 1;
                z4 = z5;
                bVar = bVar2;
                arrayList = arrayList2;
                gVar = gVar2;
                sparseArray5 = sparseArray6;
            }
            aVar = new W0.a(-9223372036854775807L, -9223372036854775807L, arrayList);
        }
        interfaceC0132g.accept(aVar);
    }

    @Override // W0.l
    public final int c() {
        return 2;
    }

    @Override // W0.l
    public final void reset() {
        g gVar = this.f3120p;
        gVar.f3108c.clear();
        gVar.d.clear();
        gVar.f3109e.clear();
        gVar.f3110f.clear();
        gVar.g.clear();
        gVar.f3111h = null;
        gVar.f3112i = null;
    }
}
