package h1;

import T0.h;
import U.C0090o;
import U.C0091p;
import U.H;
import X.G;
import X.s;
import java.math.RoundingMode;
import p104z0.F;
import p104z0.p;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f5935m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f5936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f5937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f5938c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f5939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f5940f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0091p f5941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f5943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5944k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5945l;

    public a(q qVar, F f3, h hVar) throws H {
        this.f5936a = qVar;
        this.f5937b = f3;
        this.f5938c = hVar;
        int i4 = hVar.f1857b;
        int iMax = Math.max(1, i4 / 10);
        this.g = iMax;
        s sVar = new s((byte[]) hVar.f1859e);
        sVar.s();
        int iS = sVar.s();
        this.d = iS;
        int i5 = hVar.f1856a;
        int i6 = hVar.f1858c;
        int i7 = (((i6 - (i5 * 4)) * 8) / (hVar.d * i5)) + 1;
        if (iS != i7) {
            throw H.a(null, "Expected frames per block: " + i7 + "; got: " + iS);
        }
        int iG = G.g(iMax, iS);
        this.f5939e = new byte[iG * i6];
        this.f5940f = new s(iS * 2 * i5 * iG);
        int i8 = ((i6 * i4) * 8) / iS;
        C0090o c0090o = new C0090o();
        c0090o.f2230m = U.G.n("audio/raw");
        c0090o.f2225h = i8;
        c0090o.f2226i = i8;
        c0090o.n = iMax * 2 * i5;
        c0090o.f2211E = i5;
        c0090o.f2212F = i4;
        c0090o.f2213G = 2;
        this.f5941h = new C0091p(c0090o);
    }

    @Override // h1.b
    public final void a(long j4, int i4) {
        g gVar = new g(this.f5938c, this.d, i4, j4);
        this.f5936a.o(gVar);
        C0091p c0091p = this.f5941h;
        F f3 = this.f5937b;
        f3.a(c0091p);
        f3.f(gVar.f5964e);
    }

    @Override // h1.b
    public final void b(long j4) {
        this.f5942i = 0;
        this.f5943j = j4;
        this.f5944k = 0;
        this.f5945l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x0135  */
    /* JADX WARN: Code duplicated, block: B:43:0x0045 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x010b A[EDGE_INSN: B:47:0x010b->B:35:0x010b BREAK  A[LOOP:1: B:17:0x004b->B:34:0x0101], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003c -> B:4:0x0020). Please report as a decompilation issue!!! */
    @Override // h1.b
    public final boolean c(p pVar, long j4) {
        byte[] bArr;
        int i4;
        int i5;
        int i6;
        s sVar;
        int i7;
        int i8;
        int i9;
        byte[] bArr2;
        int i10;
        int i11;
        int iJ;
        int iMin;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        byte b5;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21 = this.f5944k;
        h hVar = this.f5938c;
        int i22 = i21 / (hVar.f1856a * 2);
        int i23 = this.g;
        int i24 = this.d;
        int iG = G.g(i23 - i22, i24);
        int i25 = hVar.f1858c;
        int i26 = iG * i25;
        boolean z4 = j4 == 0;
        while (true) {
            bArr = this.f5939e;
            if (z4 && (i19 = this.f5942i) < i26) {
                i20 = pVar.read(bArr, this.f5942i, (int) Math.min(i26 - i19, j4));
                if (i20 == -1) {
                    break;
                }
                this.f5942i += i20;
                bArr = this.f5939e;
                if (z4) {
                }
            }
            i4 = this.f5942i / i25;
            if (i4 > 0) {
                i6 = 0;
                while (true) {
                    sVar = this.f5940f;
                    if (i6 < i4) {
                        break;
                    }
                    i8 = 0;
                    while (true) {
                        i9 = hVar.f1856a;
                        if (i8 < i9) {
                            bArr2 = sVar.f2798a;
                            int i27 = (i8 * 4) + (i6 * i25);
                            i10 = (i9 * 4) + i27;
                            i11 = (i25 / i9) - 4;
                            iJ = (short) ((bArr[i27] & 255) | ((bArr[i27 + 1] & 255) << 8));
                            int i28 = i4;
                            iMin = Math.min(bArr[i27 + 2] & 255, 88);
                            iArr = n;
                            i12 = iArr[iMin];
                            i13 = ((i6 * i24 * i9) + i8) * 2;
                            bArr2[i13] = (byte) (iJ & 255);
                            bArr2[i13 + 1] = (byte) (iJ >> 8);
                            int i29 = i6;
                            i14 = 0;
                            while (i14 < i11 * 2) {
                                b5 = bArr[((i14 / 8) * i9 * 4) + i10 + ((i14 / 2) % 4)];
                                i15 = i14;
                                i16 = b5 & 255;
                                if (i15 % 2 == 0) {
                                    i17 = b5 & 15;
                                } else {
                                    i17 = i16 >> 4;
                                }
                                i18 = ((((i17 & 7) * 2) + 1) * i12) >> 3;
                                if ((i17 & 8) != 0) {
                                    i18 = -i18;
                                }
                                iJ = G.j(iJ + i18, -32768, 32767);
                                i13 = (i9 * 2) + i13;
                                bArr2[i13] = (byte) (iJ & 255);
                                bArr2[i13 + 1] = (byte) (iJ >> 8);
                                iMin = G.j(iMin + f5935m[i17], 0, 88);
                                i12 = iArr[iMin];
                                i14 = i15 + 1;
                            }
                            i8++;
                            i4 = i28;
                            i6 = i29;
                        }
                    }
                    i6++;
                }
                int i30 = i4;
                int i31 = i24 * i30 * 2 * hVar.f1856a;
                sVar.M(0);
                sVar.L(i31);
                this.f5942i -= i30 * i25;
                int i32 = sVar.f2800c;
                this.f5937b.e(i32, sVar);
                i7 = this.f5944k + i32;
                this.f5944k = i7;
                if (i7 / (hVar.f1856a * 2) >= i23) {
                    d(i23);
                }
            }
            if (z4 && (i5 = this.f5944k / (hVar.f1856a * 2)) > 0) {
                d(i5);
            }
            return z4;
        }
        while (true) {
            bArr = this.f5939e;
            if (z4) {
            }
            i4 = this.f5942i / i25;
            if (i4 > 0) {
                i6 = 0;
                while (true) {
                    sVar = this.f5940f;
                    if (i6 < i4) {
                        break;
                        break;
                    }
                    i8 = 0;
                    while (true) {
                        i9 = hVar.f1856a;
                        if (i8 < i9) {
                            bArr2 = sVar.f2798a;
                            int i210 = (i8 * 4) + (i6 * i25);
                            i10 = (i9 * 4) + i210;
                            i11 = (i25 / i9) - 4;
                            iJ = (short) ((bArr[i210] & 255) | ((bArr[i210 + 1] & 255) << 8));
                            int i211 = i4;
                            iMin = Math.min(bArr[i210 + 2] & 255, 88);
                            iArr = n;
                            i12 = iArr[iMin];
                            i13 = ((i6 * i24 * i9) + i8) * 2;
                            bArr2[i13] = (byte) (iJ & 255);
                            bArr2[i13 + 1] = (byte) (iJ >> 8);
                            int i212 = i6;
                            i14 = 0;
                            while (i14 < i11 * 2) {
                                b5 = bArr[((i14 / 8) * i9 * 4) + i10 + ((i14 / 2) % 4)];
                                i15 = i14;
                                i16 = b5 & 255;
                                if (i15 % 2 == 0) {
                                    i17 = b5 & 15;
                                } else {
                                    i17 = i16 >> 4;
                                }
                                i18 = ((((i17 & 7) * 2) + 1) * i12) >> 3;
                                if ((i17 & 8) != 0) {
                                    i18 = -i18;
                                }
                                iJ = G.j(iJ + i18, -32768, 32767);
                                i13 = (i9 * 2) + i13;
                                bArr2[i13] = (byte) (iJ & 255);
                                bArr2[i13 + 1] = (byte) (iJ >> 8);
                                iMin = G.j(iMin + f5935m[i17], 0, 88);
                                i12 = iArr[iMin];
                                i14 = i15 + 1;
                            }
                            i8++;
                            i4 = i211;
                            i6 = i212;
                        }
                    }
                    i6++;
                }
                int i33 = i4;
                int i34 = i24 * i33 * 2 * hVar.f1856a;
                sVar.M(0);
                sVar.L(i34);
                this.f5942i -= i33 * i25;
                int i35 = sVar.f2800c;
                this.f5937b.e(i35, sVar);
                i7 = this.f5944k + i35;
                this.f5944k = i7;
                if (i7 / (hVar.f1856a * 2) >= i23) {
                    d(i23);
                }
            }
            if (z4) {
                d(i5);
            }
            return z4;
            this.f5942i += i20;
        }
    }

    public final void d(int i4) {
        long j4 = this.f5943j;
        long j5 = this.f5945l;
        h hVar = this.f5938c;
        long j6 = hVar.f1857b;
        String str = G.f2730a;
        long jU = j4 + G.U(j5, 1000000L, j6, RoundingMode.DOWN);
        int i5 = i4 * 2 * hVar.f1856a;
        this.f5937b.g(jU, 1, i5, this.f5944k - i5, null);
        this.f5945l += (long) i4;
        this.f5944k -= i5;
    }
}
