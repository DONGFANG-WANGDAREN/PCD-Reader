package X0;

import C1.l;
import X.AbstractC0126a;
import X.s;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2855k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f2858o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List f2859p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2860q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2861r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2862s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2863t;
    public byte u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte f2864v;
    public boolean x;
    public long y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f2851z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[] f2844A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f2845B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f2846C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f2847D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f2848E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int[] f2849F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final boolean[] f2850G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f2852h = new s();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f2857m = new ArrayList();
    public b n = new b(0, 4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2865w = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f2856l = 16000000;

    public c(String str, int i4) {
        this.f2853i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i4 == 1) {
            this.f2855k = 0;
            this.f2854j = 0;
        } else if (i4 == 2) {
            this.f2855k = 1;
            this.f2854j = 0;
        } else if (i4 == 3) {
            this.f2855k = 0;
            this.f2854j = 1;
        } else if (i4 != 4) {
            AbstractC0126a.s("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f2855k = 0;
            this.f2854j = 0;
        } else {
            this.f2855k = 1;
            this.f2854j = 1;
        }
        l(0);
        k();
        this.x = true;
        this.y = -9223372036854775807L;
    }

    @Override // X0.h
    public final l f() {
        List list = this.f2858o;
        this.f2859p = list;
        list.getClass();
        return new l(23, list);
    }

    @Override // X0.h, p001a0.c
    public final void flush() {
        super.flush();
        this.f2858o = null;
        this.f2859p = null;
        l(0);
        this.f2861r = 4;
        this.n.f2843h = 4;
        k();
        this.f2862s = false;
        this.f2863t = false;
        this.u = (byte) 0;
        this.f2864v = (byte) 0;
        this.f2865w = 0;
        this.x = true;
        this.y = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x019a  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:134:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01da  */
    /* JADX WARN: Code duplicated, block: B:143:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:148:0x0207 A[LOOP:1: B:146:0x0201->B:148:0x0207, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x020b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0211 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0213  */
    /* JADX WARN: Code duplicated, block: B:153:0x0218  */
    /* JADX WARN: Code duplicated, block: B:154:0x021f  */
    /* JADX WARN: Code duplicated, block: B:155:0x022a  */
    /* JADX WARN: Code duplicated, block: B:156:0x0235  */
    /* JADX WARN: Code duplicated, block: B:157:0x0240  */
    /* JADX WARN: Code duplicated, block: B:158:0x0245  */
    /* JADX WARN: Code duplicated, block: B:159:0x024a  */
    /* JADX WARN: Code duplicated, block: B:161:0x025b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0102  */
    /* JADX WARN: Code duplicated, block: B:91:0x012a  */
    /* JADX WARN: Code duplicated, block: B:93:0x012e  */
    @Override // X0.h
    public final void g(g gVar) {
        boolean z4;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        ArrayList arrayList;
        int iMin;
        ByteBuffer byteBuffer = gVar.f3326o;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        s sVar = this.f2852h;
        sVar.K(bArrArray, iLimit);
        boolean z5 = false;
        while (true) {
            int iA = sVar.a();
            int i8 = this.f2853i;
            if (iA < i8) {
                if (z5) {
                    int i9 = this.f2860q;
                    if (i9 == 1 || i9 == 3) {
                        this.f2858o = j();
                        this.y = this.f2906e;
                        return;
                    }
                    return;
                }
                return;
            }
            int iZ = i8 == 2 ? -4 : sVar.z();
            int iZ2 = sVar.z();
            int iZ3 = sVar.z();
            if ((iZ & 2) == 0 && (iZ & 1) == this.f2854j) {
                byte b5 = (byte) (iZ2 & 127);
                byte b6 = (byte) (iZ3 & 127);
                if (b5 != 0 || b6 != 0) {
                    boolean z6 = this.f2862s;
                    if ((iZ & 4) == 4) {
                        boolean[] zArr = f2850G;
                        if (zArr[iZ2] && zArr[iZ3]) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = false;
                    }
                    this.f2862s = z4;
                    if (!z4 || (b5 & 240) != 16) {
                        this.f2863t = false;
                        if (!z4) {
                            if (1 > b5 && b5 <= 15) {
                                this.x = false;
                            } else if ((b5 & 246) == 20) {
                                if (b6 == 32 && b6 != 47) {
                                    switch (b6) {
                                        default:
                                            switch (b6) {
                                                case 42:
                                                case 43:
                                                    this.x = false;
                                                    break;
                                            }
                                        case 37:
                                        case 38:
                                        case 39:
                                            this.x = true;
                                            break;
                                    }
                                } else {
                                    this.x = true;
                                }
                            }
                            if (this.x) {
                                i4 = b5 & 224;
                                if (i4 == 0) {
                                    this.f2865w = (b5 >> 3) & 1;
                                }
                                if (this.f2865w != this.f2855k) {
                                    if (i4 == 0) {
                                        i5 = b5 & 247;
                                        if (i5 == 17 || (b6 & 240) != 48) {
                                            i6 = b5 & 246;
                                            if (i6 != 18 && (b6 & 224) == 32) {
                                                this.n.b();
                                                this.n.a((char) ((b5 & 1) == 0 ? f2848E[b6 & 31] : f2849F[b6 & 31]));
                                            } else if (i5 != 17 && (b6 & 240) == 32) {
                                                this.n.a(' ');
                                                boolean z7 = (b6 & 1) == 1;
                                                b bVar = this.n;
                                                bVar.f2838a.add(new a((b6 >> 1) & 7, bVar.f2840c.length(), z7));
                                            } else if ((b5 & 240) != 16 && (b6 & 192) == 64) {
                                                int i10 = f2851z[b5 & 7];
                                                if ((b6 & 32) != 0) {
                                                    i10++;
                                                }
                                                b bVar2 = this.n;
                                                if (i10 != bVar2.d) {
                                                    if (this.f2860q != 1 && !bVar2.e()) {
                                                        b bVar3 = new b(this.f2860q, this.f2861r);
                                                        this.n = bVar3;
                                                        this.f2857m.add(bVar3);
                                                    }
                                                    this.n.d = i10;
                                                }
                                                boolean z8 = (b6 & 16) == 16;
                                                boolean z9 = (b6 & 1) == 1;
                                                int i11 = (b6 >> 1) & 7;
                                                b bVar4 = this.n;
                                                bVar4.f2838a.add(new a(z8 ? 8 : i11, bVar4.f2840c.length(), z9));
                                                if (z8) {
                                                    this.n.f2841e = f2844A[i11];
                                                }
                                            } else if (i5 != 23 && b6 >= 33 && b6 <= 35) {
                                                this.n.f2842f = b6 - 32;
                                            } else if (i6 == 20 && (b6 & 240) == 32) {
                                                if (b6 == 32) {
                                                    l(2);
                                                } else if (b6 != 41) {
                                                    switch (b6) {
                                                        case 37:
                                                            l(1);
                                                            this.f2861r = 2;
                                                            this.n.f2843h = 2;
                                                            break;
                                                        case 38:
                                                            l(1);
                                                            this.f2861r = 3;
                                                            this.n.f2843h = 3;
                                                            break;
                                                        case 39:
                                                            l(1);
                                                            this.f2861r = 4;
                                                            this.n.f2843h = 4;
                                                            break;
                                                        default:
                                                            i7 = this.f2860q;
                                                            if (i7 != 0) {
                                                                if (b6 != 33) {
                                                                    switch (b6) {
                                                                        case 44:
                                                                            this.f2858o = Collections.EMPTY_LIST;
                                                                            if (i7 != 1 || i7 == 3) {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i7 == 1 && !this.n.e()) {
                                                                                b bVar5 = this.n;
                                                                                arrayList = bVar5.f2839b;
                                                                                arrayList.add(bVar5.d());
                                                                                bVar5.f2840c.setLength(0);
                                                                                bVar5.f2838a.clear();
                                                                                iMin = Math.min(bVar5.f2843h, bVar5.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.f2858o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        } else {
                                            this.n.a((char) f2847D[b6 & 15]);
                                        }
                                    } else {
                                        b bVar6 = this.n;
                                        iArr = f2846C;
                                        bVar6.a((char) iArr[(b5 & 127) - 32]);
                                        if ((b6 & 224) != 0) {
                                            this.n.a((char) iArr[(b6 & 127) - 32]);
                                        }
                                    }
                                    z5 = true;
                                }
                            }
                        } else if (z6) {
                            k();
                            z5 = true;
                        }
                    } else if (this.f2863t && this.u == b5 && this.f2864v == b6) {
                        this.f2863t = false;
                    } else {
                        this.f2863t = true;
                        this.u = b5;
                        this.f2864v = b6;
                        if (!z4) {
                            if (1 > b5) {
                                if ((b5 & 246) == 20) {
                                    if (b6 == 32) {
                                        this.x = true;
                                    } else {
                                        this.x = true;
                                    }
                                }
                            } else if ((b5 & 246) == 20) {
                                if (b6 == 32) {
                                    this.x = true;
                                } else {
                                    this.x = true;
                                }
                            }
                            if (this.x) {
                                i4 = b5 & 224;
                                if (i4 == 0) {
                                    this.f2865w = (b5 >> 3) & 1;
                                }
                                if (this.f2865w != this.f2855k) {
                                    if (i4 == 0) {
                                        i5 = b5 & 247;
                                        if (i5 == 17) {
                                            i6 = b5 & 246;
                                            if (i6 != 18) {
                                                if (i5 != 17) {
                                                    if ((b5 & 240) != 16) {
                                                        if (i5 != 23) {
                                                            if (i6 == 20) {
                                                                if (b6 == 32) {
                                                                    l(2);
                                                                } else if (b6 != 41) {
                                                                    switch (b6) {
                                                                        case 37:
                                                                            l(1);
                                                                            this.f2861r = 2;
                                                                            this.n.f2843h = 2;
                                                                            break;
                                                                        case 38:
                                                                            l(1);
                                                                            this.f2861r = 3;
                                                                            this.n.f2843h = 3;
                                                                            break;
                                                                        case 39:
                                                                            l(1);
                                                                            this.f2861r = 4;
                                                                            this.n.f2843h = 4;
                                                                            break;
                                                                        default:
                                                                            i7 = this.f2860q;
                                                                            if (i7 != 0) {
                                                                                if (b6 != 33) {
                                                                                    switch (b6) {
                                                                                        case 44:
                                                                                            this.f2858o = Collections.EMPTY_LIST;
                                                                                            if (i7 != 1) {
                                                                                                k();
                                                                                            } else {
                                                                                                k();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i7 == 1) {
                                                                                                b bVar7 = this.n;
                                                                                                arrayList = bVar7.f2839b;
                                                                                                arrayList.add(bVar7.d());
                                                                                                bVar7.f2840c.setLength(0);
                                                                                                bVar7.f2838a.clear();
                                                                                                iMin = Math.min(bVar7.f2843h, bVar7.d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            k();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.f2858o = j();
                                                                                            k();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.n.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    l(3);
                                                                }
                                                            }
                                                        } else if (i6 == 20) {
                                                            if (b6 == 32) {
                                                                l(2);
                                                            } else if (b6 != 41) {
                                                                switch (b6) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f2861r = 2;
                                                                        this.n.f2843h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f2861r = 3;
                                                                        this.n.f2843h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f2861r = 4;
                                                                        this.n.f2843h = 4;
                                                                        break;
                                                                    default:
                                                                        i7 = this.f2860q;
                                                                        if (i7 != 0) {
                                                                            if (b6 != 33) {
                                                                                switch (b6) {
                                                                                    case 44:
                                                                                        this.f2858o = Collections.EMPTY_LIST;
                                                                                        if (i7 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i7 == 1) {
                                                                                            b bVar8 = this.n;
                                                                                            arrayList = bVar8.f2839b;
                                                                                            arrayList.add(bVar8.d());
                                                                                            bVar8.f2840c.setLength(0);
                                                                                            bVar8.f2838a.clear();
                                                                                            iMin = Math.min(bVar8.f2843h, bVar8.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f2858o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i5 != 23) {
                                                        if (i6 == 20) {
                                                            if (b6 == 32) {
                                                                l(2);
                                                            } else if (b6 != 41) {
                                                                switch (b6) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f2861r = 2;
                                                                        this.n.f2843h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f2861r = 3;
                                                                        this.n.f2843h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f2861r = 4;
                                                                        this.n.f2843h = 4;
                                                                        break;
                                                                    default:
                                                                        i7 = this.f2860q;
                                                                        if (i7 != 0) {
                                                                            if (b6 != 33) {
                                                                                switch (b6) {
                                                                                    case 44:
                                                                                        this.f2858o = Collections.EMPTY_LIST;
                                                                                        if (i7 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i7 == 1) {
                                                                                            b bVar9 = this.n;
                                                                                            arrayList = bVar9.f2839b;
                                                                                            arrayList.add(bVar9.d());
                                                                                            bVar9.f2840c.setLength(0);
                                                                                            bVar9.f2838a.clear();
                                                                                            iMin = Math.min(bVar9.f2843h, bVar9.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f2858o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i6 == 20) {
                                                        if (b6 == 32) {
                                                            l(2);
                                                        } else if (b6 != 41) {
                                                            switch (b6) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f2861r = 2;
                                                                    this.n.f2843h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f2861r = 3;
                                                                    this.n.f2843h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f2861r = 4;
                                                                    this.n.f2843h = 4;
                                                                    break;
                                                                default:
                                                                    i7 = this.f2860q;
                                                                    if (i7 != 0) {
                                                                        if (b6 != 33) {
                                                                            switch (b6) {
                                                                                case 44:
                                                                                    this.f2858o = Collections.EMPTY_LIST;
                                                                                    if (i7 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i7 == 1) {
                                                                                        b bVar10 = this.n;
                                                                                        arrayList = bVar10.f2839b;
                                                                                        arrayList.add(bVar10.d());
                                                                                        bVar10.f2840c.setLength(0);
                                                                                        bVar10.f2838a.clear();
                                                                                        iMin = Math.min(bVar10.f2843h, bVar10.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f2858o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if ((b5 & 240) != 16) {
                                                    if (i5 != 23) {
                                                        if (i6 == 20) {
                                                            if (b6 == 32) {
                                                                l(2);
                                                            } else if (b6 != 41) {
                                                                switch (b6) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f2861r = 2;
                                                                        this.n.f2843h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f2861r = 3;
                                                                        this.n.f2843h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f2861r = 4;
                                                                        this.n.f2843h = 4;
                                                                        break;
                                                                    default:
                                                                        i7 = this.f2860q;
                                                                        if (i7 != 0) {
                                                                            if (b6 != 33) {
                                                                                switch (b6) {
                                                                                    case 44:
                                                                                        this.f2858o = Collections.EMPTY_LIST;
                                                                                        if (i7 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i7 == 1) {
                                                                                            b bVar11 = this.n;
                                                                                            arrayList = bVar11.f2839b;
                                                                                            arrayList.add(bVar11.d());
                                                                                            bVar11.f2840c.setLength(0);
                                                                                            bVar11.f2838a.clear();
                                                                                            iMin = Math.min(bVar11.f2843h, bVar11.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f2858o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i6 == 20) {
                                                        if (b6 == 32) {
                                                            l(2);
                                                        } else if (b6 != 41) {
                                                            switch (b6) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f2861r = 2;
                                                                    this.n.f2843h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f2861r = 3;
                                                                    this.n.f2843h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f2861r = 4;
                                                                    this.n.f2843h = 4;
                                                                    break;
                                                                default:
                                                                    i7 = this.f2860q;
                                                                    if (i7 != 0) {
                                                                        if (b6 != 33) {
                                                                            switch (b6) {
                                                                                case 44:
                                                                                    this.f2858o = Collections.EMPTY_LIST;
                                                                                    if (i7 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i7 == 1) {
                                                                                        b bVar12 = this.n;
                                                                                        arrayList = bVar12.f2839b;
                                                                                        arrayList.add(bVar12.d());
                                                                                        bVar12.f2840c.setLength(0);
                                                                                        bVar12.f2838a.clear();
                                                                                        iMin = Math.min(bVar12.f2843h, bVar12.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f2858o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i5 != 23) {
                                                    if (i6 == 20) {
                                                        if (b6 == 32) {
                                                            l(2);
                                                        } else if (b6 != 41) {
                                                            switch (b6) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f2861r = 2;
                                                                    this.n.f2843h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f2861r = 3;
                                                                    this.n.f2843h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f2861r = 4;
                                                                    this.n.f2843h = 4;
                                                                    break;
                                                                default:
                                                                    i7 = this.f2860q;
                                                                    if (i7 != 0) {
                                                                        if (b6 != 33) {
                                                                            switch (b6) {
                                                                                case 44:
                                                                                    this.f2858o = Collections.EMPTY_LIST;
                                                                                    if (i7 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i7 == 1) {
                                                                                        b bVar13 = this.n;
                                                                                        arrayList = bVar13.f2839b;
                                                                                        arrayList.add(bVar13.d());
                                                                                        bVar13.f2840c.setLength(0);
                                                                                        bVar13.f2838a.clear();
                                                                                        iMin = Math.min(bVar13.f2843h, bVar13.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f2858o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i6 == 20) {
                                                    if (b6 == 32) {
                                                        l(2);
                                                    } else if (b6 != 41) {
                                                        switch (b6) {
                                                            case 37:
                                                                l(1);
                                                                this.f2861r = 2;
                                                                this.n.f2843h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f2861r = 3;
                                                                this.n.f2843h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f2861r = 4;
                                                                this.n.f2843h = 4;
                                                                break;
                                                            default:
                                                                i7 = this.f2860q;
                                                                if (i7 != 0) {
                                                                    if (b6 != 33) {
                                                                        switch (b6) {
                                                                            case 44:
                                                                                this.f2858o = Collections.EMPTY_LIST;
                                                                                if (i7 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i7 == 1) {
                                                                                    b bVar14 = this.n;
                                                                                    arrayList = bVar14.f2839b;
                                                                                    arrayList.add(bVar14.d());
                                                                                    bVar14.f2840c.setLength(0);
                                                                                    bVar14.f2838a.clear();
                                                                                    iMin = Math.min(bVar14.f2843h, bVar14.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f2858o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i5 != 17) {
                                                if ((b5 & 240) != 16) {
                                                    if (i5 != 23) {
                                                        if (i6 == 20) {
                                                            if (b6 == 32) {
                                                                l(2);
                                                            } else if (b6 != 41) {
                                                                switch (b6) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f2861r = 2;
                                                                        this.n.f2843h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f2861r = 3;
                                                                        this.n.f2843h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f2861r = 4;
                                                                        this.n.f2843h = 4;
                                                                        break;
                                                                    default:
                                                                        i7 = this.f2860q;
                                                                        if (i7 != 0) {
                                                                            if (b6 != 33) {
                                                                                switch (b6) {
                                                                                    case 44:
                                                                                        this.f2858o = Collections.EMPTY_LIST;
                                                                                        if (i7 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i7 == 1) {
                                                                                            b bVar15 = this.n;
                                                                                            arrayList = bVar15.f2839b;
                                                                                            arrayList.add(bVar15.d());
                                                                                            bVar15.f2840c.setLength(0);
                                                                                            bVar15.f2838a.clear();
                                                                                            iMin = Math.min(bVar15.f2843h, bVar15.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f2858o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i6 == 20) {
                                                        if (b6 == 32) {
                                                            l(2);
                                                        } else if (b6 != 41) {
                                                            switch (b6) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f2861r = 2;
                                                                    this.n.f2843h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f2861r = 3;
                                                                    this.n.f2843h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f2861r = 4;
                                                                    this.n.f2843h = 4;
                                                                    break;
                                                                default:
                                                                    i7 = this.f2860q;
                                                                    if (i7 != 0) {
                                                                        if (b6 != 33) {
                                                                            switch (b6) {
                                                                                case 44:
                                                                                    this.f2858o = Collections.EMPTY_LIST;
                                                                                    if (i7 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i7 == 1) {
                                                                                        b bVar16 = this.n;
                                                                                        arrayList = bVar16.f2839b;
                                                                                        arrayList.add(bVar16.d());
                                                                                        bVar16.f2840c.setLength(0);
                                                                                        bVar16.f2838a.clear();
                                                                                        iMin = Math.min(bVar16.f2843h, bVar16.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f2858o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i5 != 23) {
                                                    if (i6 == 20) {
                                                        if (b6 == 32) {
                                                            l(2);
                                                        } else if (b6 != 41) {
                                                            switch (b6) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f2861r = 2;
                                                                    this.n.f2843h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f2861r = 3;
                                                                    this.n.f2843h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f2861r = 4;
                                                                    this.n.f2843h = 4;
                                                                    break;
                                                                default:
                                                                    i7 = this.f2860q;
                                                                    if (i7 != 0) {
                                                                        if (b6 != 33) {
                                                                            switch (b6) {
                                                                                case 44:
                                                                                    this.f2858o = Collections.EMPTY_LIST;
                                                                                    if (i7 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i7 == 1) {
                                                                                        b bVar17 = this.n;
                                                                                        arrayList = bVar17.f2839b;
                                                                                        arrayList.add(bVar17.d());
                                                                                        bVar17.f2840c.setLength(0);
                                                                                        bVar17.f2838a.clear();
                                                                                        iMin = Math.min(bVar17.f2843h, bVar17.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f2858o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i6 == 20) {
                                                    if (b6 == 32) {
                                                        l(2);
                                                    } else if (b6 != 41) {
                                                        switch (b6) {
                                                            case 37:
                                                                l(1);
                                                                this.f2861r = 2;
                                                                this.n.f2843h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f2861r = 3;
                                                                this.n.f2843h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f2861r = 4;
                                                                this.n.f2843h = 4;
                                                                break;
                                                            default:
                                                                i7 = this.f2860q;
                                                                if (i7 != 0) {
                                                                    if (b6 != 33) {
                                                                        switch (b6) {
                                                                            case 44:
                                                                                this.f2858o = Collections.EMPTY_LIST;
                                                                                if (i7 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i7 == 1) {
                                                                                    b bVar18 = this.n;
                                                                                    arrayList = bVar18.f2839b;
                                                                                    arrayList.add(bVar18.d());
                                                                                    bVar18.f2840c.setLength(0);
                                                                                    bVar18.f2838a.clear();
                                                                                    iMin = Math.min(bVar18.f2843h, bVar18.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f2858o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if ((b5 & 240) != 16) {
                                                if (i5 != 23) {
                                                    if (i6 == 20) {
                                                        if (b6 == 32) {
                                                            l(2);
                                                        } else if (b6 != 41) {
                                                            switch (b6) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f2861r = 2;
                                                                    this.n.f2843h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f2861r = 3;
                                                                    this.n.f2843h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f2861r = 4;
                                                                    this.n.f2843h = 4;
                                                                    break;
                                                                default:
                                                                    i7 = this.f2860q;
                                                                    if (i7 != 0) {
                                                                        if (b6 != 33) {
                                                                            switch (b6) {
                                                                                case 44:
                                                                                    this.f2858o = Collections.EMPTY_LIST;
                                                                                    if (i7 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i7 == 1) {
                                                                                        b bVar19 = this.n;
                                                                                        arrayList = bVar19.f2839b;
                                                                                        arrayList.add(bVar19.d());
                                                                                        bVar19.f2840c.setLength(0);
                                                                                        bVar19.f2838a.clear();
                                                                                        iMin = Math.min(bVar19.f2843h, bVar19.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f2858o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i6 == 20) {
                                                    if (b6 == 32) {
                                                        l(2);
                                                    } else if (b6 != 41) {
                                                        switch (b6) {
                                                            case 37:
                                                                l(1);
                                                                this.f2861r = 2;
                                                                this.n.f2843h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f2861r = 3;
                                                                this.n.f2843h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f2861r = 4;
                                                                this.n.f2843h = 4;
                                                                break;
                                                            default:
                                                                i7 = this.f2860q;
                                                                if (i7 != 0) {
                                                                    if (b6 != 33) {
                                                                        switch (b6) {
                                                                            case 44:
                                                                                this.f2858o = Collections.EMPTY_LIST;
                                                                                if (i7 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i7 == 1) {
                                                                                    b bVar110 = this.n;
                                                                                    arrayList = bVar110.f2839b;
                                                                                    arrayList.add(bVar110.d());
                                                                                    bVar110.f2840c.setLength(0);
                                                                                    bVar110.f2838a.clear();
                                                                                    iMin = Math.min(bVar110.f2843h, bVar110.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f2858o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i5 != 23) {
                                                if (i6 == 20) {
                                                    if (b6 == 32) {
                                                        l(2);
                                                    } else if (b6 != 41) {
                                                        switch (b6) {
                                                            case 37:
                                                                l(1);
                                                                this.f2861r = 2;
                                                                this.n.f2843h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f2861r = 3;
                                                                this.n.f2843h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f2861r = 4;
                                                                this.n.f2843h = 4;
                                                                break;
                                                            default:
                                                                i7 = this.f2860q;
                                                                if (i7 != 0) {
                                                                    if (b6 != 33) {
                                                                        switch (b6) {
                                                                            case 44:
                                                                                this.f2858o = Collections.EMPTY_LIST;
                                                                                if (i7 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i7 == 1) {
                                                                                    b bVar111 = this.n;
                                                                                    arrayList = bVar111.f2839b;
                                                                                    arrayList.add(bVar111.d());
                                                                                    bVar111.f2840c.setLength(0);
                                                                                    bVar111.f2838a.clear();
                                                                                    iMin = Math.min(bVar111.f2843h, bVar111.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f2858o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i6 == 20) {
                                                if (b6 == 32) {
                                                    l(2);
                                                } else if (b6 != 41) {
                                                    switch (b6) {
                                                        case 37:
                                                            l(1);
                                                            this.f2861r = 2;
                                                            this.n.f2843h = 2;
                                                            break;
                                                        case 38:
                                                            l(1);
                                                            this.f2861r = 3;
                                                            this.n.f2843h = 3;
                                                            break;
                                                        case 39:
                                                            l(1);
                                                            this.f2861r = 4;
                                                            this.n.f2843h = 4;
                                                            break;
                                                        default:
                                                            i7 = this.f2860q;
                                                            if (i7 != 0) {
                                                                if (b6 != 33) {
                                                                    switch (b6) {
                                                                        case 44:
                                                                            this.f2858o = Collections.EMPTY_LIST;
                                                                            if (i7 != 1) {
                                                                                k();
                                                                            } else {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i7 == 1) {
                                                                                b bVar112 = this.n;
                                                                                arrayList = bVar112.f2839b;
                                                                                arrayList.add(bVar112.d());
                                                                                bVar112.f2840c.setLength(0);
                                                                                bVar112.f2838a.clear();
                                                                                iMin = Math.min(bVar112.f2843h, bVar112.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.f2858o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        } else {
                                            i6 = b5 & 246;
                                            if (i6 != 18) {
                                                if (i5 != 17) {
                                                    if ((b5 & 240) != 16) {
                                                        if (i5 != 23) {
                                                            if (i6 == 20) {
                                                                if (b6 == 32) {
                                                                    l(2);
                                                                } else if (b6 != 41) {
                                                                    switch (b6) {
                                                                        case 37:
                                                                            l(1);
                                                                            this.f2861r = 2;
                                                                            this.n.f2843h = 2;
                                                                            break;
                                                                        case 38:
                                                                            l(1);
                                                                            this.f2861r = 3;
                                                                            this.n.f2843h = 3;
                                                                            break;
                                                                        case 39:
                                                                            l(1);
                                                                            this.f2861r = 4;
                                                                            this.n.f2843h = 4;
                                                                            break;
                                                                        default:
                                                                            i7 = this.f2860q;
                                                                            if (i7 != 0) {
                                                                                if (b6 != 33) {
                                                                                    switch (b6) {
                                                                                        case 44:
                                                                                            this.f2858o = Collections.EMPTY_LIST;
                                                                                            if (i7 != 1) {
                                                                                                k();
                                                                                            } else {
                                                                                                k();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i7 == 1) {
                                                                                                b bVar113 = this.n;
                                                                                                arrayList = bVar113.f2839b;
                                                                                                arrayList.add(bVar113.d());
                                                                                                bVar113.f2840c.setLength(0);
                                                                                                bVar113.f2838a.clear();
                                                                                                iMin = Math.min(bVar113.f2843h, bVar113.d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            k();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.f2858o = j();
                                                                                            k();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.n.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    l(3);
                                                                }
                                                            }
                                                        } else if (i6 == 20) {
                                                            if (b6 == 32) {
                                                                l(2);
                                                            } else if (b6 != 41) {
                                                                switch (b6) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f2861r = 2;
                                                                        this.n.f2843h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f2861r = 3;
                                                                        this.n.f2843h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f2861r = 4;
                                                                        this.n.f2843h = 4;
                                                                        break;
                                                                    default:
                                                                        i7 = this.f2860q;
                                                                        if (i7 != 0) {
                                                                            if (b6 != 33) {
                                                                                switch (b6) {
                                                                                    case 44:
                                                                                        this.f2858o = Collections.EMPTY_LIST;
                                                                                        if (i7 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i7 == 1) {
                                                                                            b bVar114 = this.n;
                                                                                            arrayList = bVar114.f2839b;
                                                                                            arrayList.add(bVar114.d());
                                                                                            bVar114.f2840c.setLength(0);
                                                                                            bVar114.f2838a.clear();
                                                                                            iMin = Math.min(bVar114.f2843h, bVar114.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f2858o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i5 != 23) {
                                                        if (i6 == 20) {
                                                            if (b6 == 32) {
                                                                l(2);
                                                            } else if (b6 != 41) {
                                                                switch (b6) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f2861r = 2;
                                                                        this.n.f2843h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f2861r = 3;
                                                                        this.n.f2843h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f2861r = 4;
                                                                        this.n.f2843h = 4;
                                                                        break;
                                                                    default:
                                                                        i7 = this.f2860q;
                                                                        if (i7 != 0) {
                                                                            if (b6 != 33) {
                                                                                switch (b6) {
                                                                                    case 44:
                                                                                        this.f2858o = Collections.EMPTY_LIST;
                                                                                        if (i7 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i7 == 1) {
                                                                                            b bVar115 = this.n;
                                                                                            arrayList = bVar115.f2839b;
                                                                                            arrayList.add(bVar115.d());
                                                                                            bVar115.f2840c.setLength(0);
                                                                                            bVar115.f2838a.clear();
                                                                                            iMin = Math.min(bVar115.f2843h, bVar115.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f2858o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i6 == 20) {
                                                        if (b6 == 32) {
                                                            l(2);
                                                        } else if (b6 != 41) {
                                                            switch (b6) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f2861r = 2;
                                                                    this.n.f2843h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f2861r = 3;
                                                                    this.n.f2843h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f2861r = 4;
                                                                    this.n.f2843h = 4;
                                                                    break;
                                                                default:
                                                                    i7 = this.f2860q;
                                                                    if (i7 != 0) {
                                                                        if (b6 != 33) {
                                                                            switch (b6) {
                                                                                case 44:
                                                                                    this.f2858o = Collections.EMPTY_LIST;
                                                                                    if (i7 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i7 == 1) {
                                                                                        b bVar116 = this.n;
                                                                                        arrayList = bVar116.f2839b;
                                                                                        arrayList.add(bVar116.d());
                                                                                        bVar116.f2840c.setLength(0);
                                                                                        bVar116.f2838a.clear();
                                                                                        iMin = Math.min(bVar116.f2843h, bVar116.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f2858o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if ((b5 & 240) != 16) {
                                                    if (i5 != 23) {
                                                        if (i6 == 20) {
                                                            if (b6 == 32) {
                                                                l(2);
                                                            } else if (b6 != 41) {
                                                                switch (b6) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f2861r = 2;
                                                                        this.n.f2843h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f2861r = 3;
                                                                        this.n.f2843h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f2861r = 4;
                                                                        this.n.f2843h = 4;
                                                                        break;
                                                                    default:
                                                                        i7 = this.f2860q;
                                                                        if (i7 != 0) {
                                                                            if (b6 != 33) {
                                                                                switch (b6) {
                                                                                    case 44:
                                                                                        this.f2858o = Collections.EMPTY_LIST;
                                                                                        if (i7 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i7 == 1) {
                                                                                            b bVar117 = this.n;
                                                                                            arrayList = bVar117.f2839b;
                                                                                            arrayList.add(bVar117.d());
                                                                                            bVar117.f2840c.setLength(0);
                                                                                            bVar117.f2838a.clear();
                                                                                            iMin = Math.min(bVar117.f2843h, bVar117.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f2858o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i6 == 20) {
                                                        if (b6 == 32) {
                                                            l(2);
                                                        } else if (b6 != 41) {
                                                            switch (b6) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f2861r = 2;
                                                                    this.n.f2843h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f2861r = 3;
                                                                    this.n.f2843h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f2861r = 4;
                                                                    this.n.f2843h = 4;
                                                                    break;
                                                                default:
                                                                    i7 = this.f2860q;
                                                                    if (i7 != 0) {
                                                                        if (b6 != 33) {
                                                                            switch (b6) {
                                                                                case 44:
                                                                                    this.f2858o = Collections.EMPTY_LIST;
                                                                                    if (i7 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i7 == 1) {
                                                                                        b bVar118 = this.n;
                                                                                        arrayList = bVar118.f2839b;
                                                                                        arrayList.add(bVar118.d());
                                                                                        bVar118.f2840c.setLength(0);
                                                                                        bVar118.f2838a.clear();
                                                                                        iMin = Math.min(bVar118.f2843h, bVar118.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f2858o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i5 != 23) {
                                                    if (i6 == 20) {
                                                        if (b6 == 32) {
                                                            l(2);
                                                        } else if (b6 != 41) {
                                                            switch (b6) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f2861r = 2;
                                                                    this.n.f2843h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f2861r = 3;
                                                                    this.n.f2843h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f2861r = 4;
                                                                    this.n.f2843h = 4;
                                                                    break;
                                                                default:
                                                                    i7 = this.f2860q;
                                                                    if (i7 != 0) {
                                                                        if (b6 != 33) {
                                                                            switch (b6) {
                                                                                case 44:
                                                                                    this.f2858o = Collections.EMPTY_LIST;
                                                                                    if (i7 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i7 == 1) {
                                                                                        b bVar119 = this.n;
                                                                                        arrayList = bVar119.f2839b;
                                                                                        arrayList.add(bVar119.d());
                                                                                        bVar119.f2840c.setLength(0);
                                                                                        bVar119.f2838a.clear();
                                                                                        iMin = Math.min(bVar119.f2843h, bVar119.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f2858o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i6 == 20) {
                                                    if (b6 == 32) {
                                                        l(2);
                                                    } else if (b6 != 41) {
                                                        switch (b6) {
                                                            case 37:
                                                                l(1);
                                                                this.f2861r = 2;
                                                                this.n.f2843h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f2861r = 3;
                                                                this.n.f2843h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f2861r = 4;
                                                                this.n.f2843h = 4;
                                                                break;
                                                            default:
                                                                i7 = this.f2860q;
                                                                if (i7 != 0) {
                                                                    if (b6 != 33) {
                                                                        switch (b6) {
                                                                            case 44:
                                                                                this.f2858o = Collections.EMPTY_LIST;
                                                                                if (i7 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i7 == 1) {
                                                                                    b bVar1110 = this.n;
                                                                                    arrayList = bVar1110.f2839b;
                                                                                    arrayList.add(bVar1110.d());
                                                                                    bVar1110.f2840c.setLength(0);
                                                                                    bVar1110.f2838a.clear();
                                                                                    iMin = Math.min(bVar1110.f2843h, bVar1110.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f2858o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i5 != 17) {
                                                if ((b5 & 240) != 16) {
                                                    if (i5 != 23) {
                                                        if (i6 == 20) {
                                                            if (b6 == 32) {
                                                                l(2);
                                                            } else if (b6 != 41) {
                                                                switch (b6) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f2861r = 2;
                                                                        this.n.f2843h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f2861r = 3;
                                                                        this.n.f2843h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f2861r = 4;
                                                                        this.n.f2843h = 4;
                                                                        break;
                                                                    default:
                                                                        i7 = this.f2860q;
                                                                        if (i7 != 0) {
                                                                            if (b6 != 33) {
                                                                                switch (b6) {
                                                                                    case 44:
                                                                                        this.f2858o = Collections.EMPTY_LIST;
                                                                                        if (i7 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i7 == 1) {
                                                                                            b bVar1111 = this.n;
                                                                                            arrayList = bVar1111.f2839b;
                                                                                            arrayList.add(bVar1111.d());
                                                                                            bVar1111.f2840c.setLength(0);
                                                                                            bVar1111.f2838a.clear();
                                                                                            iMin = Math.min(bVar1111.f2843h, bVar1111.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f2858o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i6 == 20) {
                                                        if (b6 == 32) {
                                                            l(2);
                                                        } else if (b6 != 41) {
                                                            switch (b6) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f2861r = 2;
                                                                    this.n.f2843h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f2861r = 3;
                                                                    this.n.f2843h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f2861r = 4;
                                                                    this.n.f2843h = 4;
                                                                    break;
                                                                default:
                                                                    i7 = this.f2860q;
                                                                    if (i7 != 0) {
                                                                        if (b6 != 33) {
                                                                            switch (b6) {
                                                                                case 44:
                                                                                    this.f2858o = Collections.EMPTY_LIST;
                                                                                    if (i7 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i7 == 1) {
                                                                                        b bVar1112 = this.n;
                                                                                        arrayList = bVar1112.f2839b;
                                                                                        arrayList.add(bVar1112.d());
                                                                                        bVar1112.f2840c.setLength(0);
                                                                                        bVar1112.f2838a.clear();
                                                                                        iMin = Math.min(bVar1112.f2843h, bVar1112.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f2858o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i5 != 23) {
                                                    if (i6 == 20) {
                                                        if (b6 == 32) {
                                                            l(2);
                                                        } else if (b6 != 41) {
                                                            switch (b6) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f2861r = 2;
                                                                    this.n.f2843h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f2861r = 3;
                                                                    this.n.f2843h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f2861r = 4;
                                                                    this.n.f2843h = 4;
                                                                    break;
                                                                default:
                                                                    i7 = this.f2860q;
                                                                    if (i7 != 0) {
                                                                        if (b6 != 33) {
                                                                            switch (b6) {
                                                                                case 44:
                                                                                    this.f2858o = Collections.EMPTY_LIST;
                                                                                    if (i7 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i7 == 1) {
                                                                                        b bVar1113 = this.n;
                                                                                        arrayList = bVar1113.f2839b;
                                                                                        arrayList.add(bVar1113.d());
                                                                                        bVar1113.f2840c.setLength(0);
                                                                                        bVar1113.f2838a.clear();
                                                                                        iMin = Math.min(bVar1113.f2843h, bVar1113.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f2858o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i6 == 20) {
                                                    if (b6 == 32) {
                                                        l(2);
                                                    } else if (b6 != 41) {
                                                        switch (b6) {
                                                            case 37:
                                                                l(1);
                                                                this.f2861r = 2;
                                                                this.n.f2843h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f2861r = 3;
                                                                this.n.f2843h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f2861r = 4;
                                                                this.n.f2843h = 4;
                                                                break;
                                                            default:
                                                                i7 = this.f2860q;
                                                                if (i7 != 0) {
                                                                    if (b6 != 33) {
                                                                        switch (b6) {
                                                                            case 44:
                                                                                this.f2858o = Collections.EMPTY_LIST;
                                                                                if (i7 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i7 == 1) {
                                                                                    b bVar1114 = this.n;
                                                                                    arrayList = bVar1114.f2839b;
                                                                                    arrayList.add(bVar1114.d());
                                                                                    bVar1114.f2840c.setLength(0);
                                                                                    bVar1114.f2838a.clear();
                                                                                    iMin = Math.min(bVar1114.f2843h, bVar1114.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f2858o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if ((b5 & 240) != 16) {
                                                if (i5 != 23) {
                                                    if (i6 == 20) {
                                                        if (b6 == 32) {
                                                            l(2);
                                                        } else if (b6 != 41) {
                                                            switch (b6) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f2861r = 2;
                                                                    this.n.f2843h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f2861r = 3;
                                                                    this.n.f2843h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f2861r = 4;
                                                                    this.n.f2843h = 4;
                                                                    break;
                                                                default:
                                                                    i7 = this.f2860q;
                                                                    if (i7 != 0) {
                                                                        if (b6 != 33) {
                                                                            switch (b6) {
                                                                                case 44:
                                                                                    this.f2858o = Collections.EMPTY_LIST;
                                                                                    if (i7 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i7 == 1) {
                                                                                        b bVar1115 = this.n;
                                                                                        arrayList = bVar1115.f2839b;
                                                                                        arrayList.add(bVar1115.d());
                                                                                        bVar1115.f2840c.setLength(0);
                                                                                        bVar1115.f2838a.clear();
                                                                                        iMin = Math.min(bVar1115.f2843h, bVar1115.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f2858o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i6 == 20) {
                                                    if (b6 == 32) {
                                                        l(2);
                                                    } else if (b6 != 41) {
                                                        switch (b6) {
                                                            case 37:
                                                                l(1);
                                                                this.f2861r = 2;
                                                                this.n.f2843h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f2861r = 3;
                                                                this.n.f2843h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f2861r = 4;
                                                                this.n.f2843h = 4;
                                                                break;
                                                            default:
                                                                i7 = this.f2860q;
                                                                if (i7 != 0) {
                                                                    if (b6 != 33) {
                                                                        switch (b6) {
                                                                            case 44:
                                                                                this.f2858o = Collections.EMPTY_LIST;
                                                                                if (i7 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i7 == 1) {
                                                                                    b bVar1116 = this.n;
                                                                                    arrayList = bVar1116.f2839b;
                                                                                    arrayList.add(bVar1116.d());
                                                                                    bVar1116.f2840c.setLength(0);
                                                                                    bVar1116.f2838a.clear();
                                                                                    iMin = Math.min(bVar1116.f2843h, bVar1116.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f2858o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i5 != 23) {
                                                if (i6 == 20) {
                                                    if (b6 == 32) {
                                                        l(2);
                                                    } else if (b6 != 41) {
                                                        switch (b6) {
                                                            case 37:
                                                                l(1);
                                                                this.f2861r = 2;
                                                                this.n.f2843h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f2861r = 3;
                                                                this.n.f2843h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f2861r = 4;
                                                                this.n.f2843h = 4;
                                                                break;
                                                            default:
                                                                i7 = this.f2860q;
                                                                if (i7 != 0) {
                                                                    if (b6 != 33) {
                                                                        switch (b6) {
                                                                            case 44:
                                                                                this.f2858o = Collections.EMPTY_LIST;
                                                                                if (i7 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i7 == 1) {
                                                                                    b bVar1117 = this.n;
                                                                                    arrayList = bVar1117.f2839b;
                                                                                    arrayList.add(bVar1117.d());
                                                                                    bVar1117.f2840c.setLength(0);
                                                                                    bVar1117.f2838a.clear();
                                                                                    iMin = Math.min(bVar1117.f2843h, bVar1117.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f2858o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i6 == 20) {
                                                if (b6 == 32) {
                                                    l(2);
                                                } else if (b6 != 41) {
                                                    switch (b6) {
                                                        case 37:
                                                            l(1);
                                                            this.f2861r = 2;
                                                            this.n.f2843h = 2;
                                                            break;
                                                        case 38:
                                                            l(1);
                                                            this.f2861r = 3;
                                                            this.n.f2843h = 3;
                                                            break;
                                                        case 39:
                                                            l(1);
                                                            this.f2861r = 4;
                                                            this.n.f2843h = 4;
                                                            break;
                                                        default:
                                                            i7 = this.f2860q;
                                                            if (i7 != 0) {
                                                                if (b6 != 33) {
                                                                    switch (b6) {
                                                                        case 44:
                                                                            this.f2858o = Collections.EMPTY_LIST;
                                                                            if (i7 != 1) {
                                                                                k();
                                                                            } else {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i7 == 1) {
                                                                                b bVar1118 = this.n;
                                                                                arrayList = bVar1118.f2839b;
                                                                                arrayList.add(bVar1118.d());
                                                                                bVar1118.f2840c.setLength(0);
                                                                                bVar1118.f2838a.clear();
                                                                                iMin = Math.min(bVar1118.f2843h, bVar1118.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.f2858o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        }
                                    } else {
                                        b bVar20 = this.n;
                                        iArr = f2846C;
                                        bVar20.a((char) iArr[(b5 & 127) - 32]);
                                        if ((b6 & 224) != 0) {
                                            this.n.a((char) iArr[(b6 & 127) - 32]);
                                        }
                                    }
                                    z5 = true;
                                }
                            }
                        } else if (z6) {
                            k();
                            z5 = true;
                        }
                    }
                }
            }
        }
    }

    @Override // X0.h, p001a0.c
    /* JADX INFO: renamed from: h */
    public final W0.c d() {
        W0.c cVar;
        W0.c cVarD = super.d();
        if (cVarD != null) {
            return cVarD;
        }
        long j4 = this.f2856l;
        if (j4 == -9223372036854775807L) {
            return null;
        }
        long j5 = this.y;
        if (j5 == -9223372036854775807L || this.f2906e - j5 < j4 || (cVar = (W0.c) this.f2904b.pollFirst()) == null) {
            return null;
        }
        this.f2858o = Collections.EMPTY_LIST;
        this.y = -9223372036854775807L;
        l lVarF = f();
        long j6 = this.f2906e;
        cVar.f3331m = j6;
        cVar.f2568o = lVarF;
        cVar.f2569p = j6;
        return cVar;
    }

    @Override // X0.h
    public final boolean i() {
        return this.f2858o != this.f2859p;
    }

    public final ArrayList j() {
        ArrayList arrayList = this.f2857m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i4 = 0; i4 < size; i4++) {
            W.b bVarC = ((b) arrayList.get(i4)).c(Integer.MIN_VALUE);
            arrayList2.add(bVarC);
            if (bVarC != null) {
                iMin = Math.min(iMin, bVarC.f2537i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i5 = 0; i5 < size; i5++) {
            W.b bVarC2 = (W.b) arrayList2.get(i5);
            if (bVarC2 != null) {
                if (bVarC2.f2537i != iMin) {
                    bVarC2 = ((b) arrayList.get(i5)).c(iMin);
                    bVarC2.getClass();
                }
                arrayList3.add(bVarC2);
            }
        }
        return arrayList3;
    }

    public final void k() {
        b bVar = this.n;
        bVar.g = this.f2860q;
        bVar.f2838a.clear();
        bVar.f2839b.clear();
        bVar.f2840c.setLength(0);
        bVar.d = 15;
        bVar.f2841e = 0;
        bVar.f2842f = 0;
        ArrayList arrayList = this.f2857m;
        arrayList.clear();
        arrayList.add(this.n);
    }

    public final void l(int i4) {
        int i5 = this.f2860q;
        if (i5 == i4) {
            return;
        }
        this.f2860q = i4;
        if (i4 != 3) {
            k();
            if (i5 == 3 || i4 == 1 || i4 == 0) {
                this.f2858o = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f2857m;
            if (i6 >= arrayList.size()) {
                return;
            }
            ((b) arrayList.get(i6)).g = i4;
            i6++;
        }
    }

    @Override // X0.h, p001a0.c
    public final void release() {
    }
}
