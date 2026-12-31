package p104z0;

import A2.j;
import B0.c;
import U.C0093s;
import U.F;
import U.H;
import X.AbstractC0126a;
import X.G;
import X.r;
import X.s;
import io.sentry.SentryLockReason;
import io.sentry.metrics.MetricsBatchProcessor;
import io.sentry.vendor.Base64;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p000a.a;
import p053n0.n;

/* JADX INFO: renamed from: z0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0392b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f9293a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f9294b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f9295c = {1, 2, 3, 6};
    public static final int[] d = {48000, 44100, 32000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f9296e = {24000, 22050, 16000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f9297f = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] g = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f9298h = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f9299i = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f9300j = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f9301k = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f9302l = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f9303m = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    public static final int[] n = {5, 8, 10, 12};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f9304o = {6, 9, 12, 15};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f9305p = {2, 4, 6, 8};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f9306q = {9, 11, 13, 16};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f9307r = {5, 8, 10, 12};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String[] f9308s = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f9309t = {44100, 48000, 32000};
    public static final int[] u = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f9310v = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f9311w = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] x = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] y = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static void A(r rVar) throws H {
        int i4 = rVar.i(6);
        if (i4 < 2 || i4 > 42) {
            throw H.c(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(i4)));
        }
        rVar.t(i4 * 8);
    }

    public static boolean B(int i4, s sVar, boolean z4) throws H {
        if (sVar.a() < 7) {
            if (z4) {
                return false;
            }
            throw H.a(null, "too short header: " + sVar.a());
        }
        if (sVar.z() != i4) {
            if (z4) {
                return false;
            }
            throw H.a(null, "expected header type " + Integer.toHexString(i4));
        }
        if (sVar.z() == 118 && sVar.z() == 111 && sVar.z() == 114 && sVar.z() == 98 && sVar.z() == 105 && sVar.z() == 115) {
            return true;
        }
        if (z4) {
            return false;
        }
        throw H.a(null, "expected characters 'vorbis'");
    }

    public static byte[] a(int i4, int i5) {
        int i6 = -1;
        for (int i7 = 0; i7 < 13; i7++) {
            if (i4 == f9293a[i7]) {
                i6 = i7;
            }
        }
        int i8 = -1;
        for (int i9 = 0; i9 < 16; i9++) {
            if (i5 == f9294b[i9]) {
                i8 = i9;
            }
        }
        if (i4 == -1 || i8 == -1) {
            throw new IllegalArgumentException(j.h(i4, i5, "Invalid sample rate or number of channels: ", ", "));
        }
        return b(2, i6, i8);
    }

    public static byte[] b(int i4, int i5, int i6) {
        return new byte[]{(byte) (((i4 << 3) & 248) | ((i5 >> 1) & 7)), (byte) (((i5 << 7) & 128) | ((i6 << 3) & 120))};
    }

    public static ArrayList c(byte[] bArr) {
        long j4 = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * 1000000000) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j4).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static boolean d(s sVar, s sVar2, int i4, C0093s c0093s) {
        long jB = sVar.B();
        long j4 = jB >>> 16;
        if (j4 != i4) {
            return false;
        }
        boolean z4 = (j4 & 1) == 1;
        int i5 = (int) ((jB >> 12) & 15);
        int i6 = (int) ((jB >> 8) & 15);
        int i7 = (int) ((jB >> 4) & 15);
        int i8 = (int) ((jB >> 1) & 7);
        boolean z5 = (jB & 1) == 1;
        if (i7 <= 7) {
            if (i7 != sVar2.g - 1) {
                return false;
            }
        } else if (i7 > 10 || sVar2.g != 2) {
            return false;
        }
        if (!(i8 == 0 || i8 == sVar2.f9372i) || z5) {
            return false;
        }
        try {
            long jH = sVar.H();
            if (!z4) {
                jH *= (long) sVar2.f9367b;
            }
            long j5 = sVar2.f9373j;
            if (j5 != 0 && jH > j5) {
                return false;
            }
            c0093s.f2278a = jH;
            int iX = x(i5, sVar);
            long j6 = sVar2.f9373j;
            boolean z6 = j6 == 0 || jH + ((long) iX) >= j6;
            if (iX == -1) {
                return false;
            }
            if ((!z6 && iX < sVar2.f9366a) || iX > sVar2.f9367b) {
                return false;
            }
            int i9 = sVar2.f9369e;
            if (i6 != 0) {
                if (i6 <= 11) {
                    if (i6 != sVar2.f9370f) {
                        return false;
                    }
                } else if (i6 != 12) {
                    if (i6 > 14) {
                        return false;
                    }
                    int iG = sVar.G();
                    if (i6 == 14) {
                        iG *= 10;
                    }
                    if (iG != i9) {
                        return false;
                    }
                } else if (sVar.z() * 1000 != i9) {
                    return false;
                }
            }
            int iZ = sVar.z();
            int i10 = sVar.f2799b;
            byte[] bArr = sVar.f2798a;
            int i11 = i10 - 1;
            int i12 = 0;
            for (int i13 = sVar.f2799b; i13 < i11; i13++) {
                i12 = G.f2739l[i12 ^ (bArr[i13] & 255)];
            }
            String str = G.f2730a;
            if (iZ != i12) {
                return false;
            }
            if (sVar.a() != 0) {
                int iJ = sVar.j();
                if ((iJ & 128) != 0) {
                    return false;
                }
                int i14 = (iJ & 126) >> 1;
                if ((i14 >= 2 && i14 <= 7) || (i14 >= 13 && i14 <= 31)) {
                    AbstractC0126a.j("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i14);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static void e(String str, boolean z4) throws H {
        if (!z4) {
            throw H.a(null, str);
        }
    }

    public static void f(long j4, s sVar, F[] fArr) {
        int i4;
        int iZ;
        while (true) {
            if (sVar.a() <= 1) {
                return;
            }
            int i5 = 0;
            while (true) {
                if (sVar.a() == 0) {
                    i4 = -1;
                    break;
                }
                int iZ2 = sVar.z();
                i5 += iZ2;
                if (iZ2 != 255) {
                    i4 = i5;
                    break;
                }
            }
            int i6 = 0;
            do {
                if (sVar.a() == 0) {
                    i6 = -1;
                    break;
                } else {
                    iZ = sVar.z();
                    i6 += iZ;
                }
            } while (iZ == 255);
            int i7 = sVar.f2799b + i6;
            if (i6 == -1 || i6 > sVar.a()) {
                AbstractC0126a.s("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i7 = sVar.f2800c;
            } else if (i4 == 4 && i6 >= 8) {
                int iZ3 = sVar.z();
                int iG = sVar.G();
                int iM = iG == 49 ? sVar.m() : 0;
                int iZ4 = sVar.z();
                if (iG == 47) {
                    sVar.N(1);
                }
                boolean z4 = iZ3 == 181 && (iG == 49 || iG == 47) && iZ4 == 3;
                if (iG == 49) {
                    z4 &= iM == 1195456820;
                }
                if (z4) {
                    g(j4, sVar, fArr);
                }
            }
            sVar.M(i7);
        }
    }

    public static void g(long j4, s sVar, F[] fArr) {
        int iZ = sVar.z();
        if ((iZ & 64) != 0) {
            sVar.N(1);
            int i4 = (iZ & 31) * 3;
            int i5 = sVar.f2799b;
            for (F f3 : fArr) {
                sVar.M(i5);
                f3.e(i4, sVar);
                a.u(j4 != -9223372036854775807L);
                f3.g(j4, 1, i4, 0, null);
            }
        }
    }

    public static int h(int i4, int i5) {
        int i6 = i5 / 2;
        if (i4 < 0 || i4 >= 3 || i5 < 0 || i6 >= 19) {
            return -1;
        }
        int i7 = d[i4];
        if (i7 == 44100) {
            return ((i5 % 2) + f9298h[i6]) * 2;
        }
        int i8 = g[i6];
        return i7 == 32000 ? i8 * 6 : i8 * 4;
    }

    public static void i(int i4, s sVar) {
        sVar.J(7);
        byte[] bArr = sVar.f2798a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i4 >> 16) & 255);
        bArr[5] = (byte) ((i4 >> 8) & 255);
        bArr[6] = (byte) (i4 & 255);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int j(byte[] bArr) {
        int i4;
        byte b5;
        int i5;
        int i6;
        byte b6;
        boolean z4 = false;
        byte b7 = bArr[0];
        if (b7 != -2) {
            if (b7 == -1) {
                i6 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b6 = bArr[9];
            } else if (b7 != 31) {
                i4 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b5 = bArr[7];
            } else {
                i6 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b6 = bArr[8];
            }
            i5 = (((b6 & 60) >> 2) | i6) + 1;
            z4 = true;
            if (z4) {
                return (i5 * 16) / 14;
            }
            return i5;
        }
        i4 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b5 = bArr[6];
        i5 = (((b5 & 240) >> 4) | i4) + 1;
        if (z4) {
            return (i5 * 16) / 14;
        }
        return i5;
    }

    public static int k(int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        if ((i4 & (-2097152)) != -2097152 || (i5 = (i4 >>> 19) & 3) == 1 || (i6 = (i4 >>> 17) & 3) == 0 || (i7 = (i4 >>> 12) & 15) == 0 || i7 == 15 || (i8 = (i4 >>> 10) & 3) == 3) {
            return -1;
        }
        int i10 = f9309t[i8];
        if (i5 == 2) {
            i10 /= 2;
        } else if (i5 == 0) {
            i10 /= 4;
        }
        int i11 = (i4 >>> 9) & 1;
        if (i6 == 3) {
            return ((((i5 == 3 ? u[i7 - 1] : f9310v[i7 - 1]) * 12) / i10) + i11) * 4;
        }
        if (i5 == 3) {
            i9 = i6 == 2 ? f9311w[i7 - 1] : x[i7 - 1];
        } else {
            i9 = y[i7 - 1];
        }
        if (i5 == 3) {
            return ((i9 * 144) / i10) + i11;
        }
        return (((i6 == 1 ? 72 : 144) * i9) / i10) + i11;
    }

    public static int l(int i4) {
        if (i4 == 2147385345 || i4 == -25230976 || i4 == 536864768 || i4 == -14745368) {
            return 1;
        }
        if (i4 == 1683496997 || i4 == 622876772) {
            return 2;
        }
        if (i4 == 1078008818 || i4 == -233094848) {
            return 3;
        }
        return (i4 == 1908687592 || i4 == -398277519) ? 4 : 0;
    }

    public static int m(int i4) {
        if (i4 == 20) {
            return 63750;
        }
        if (i4 == 30) {
            return 2250000;
        }
        switch (i4) {
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return 80000;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return 768000;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i4) {
                    case 14:
                        return 3062500;
                    case SentryLockReason.ANY /* 15 */:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static r n(byte[] bArr) {
        byte b5 = bArr[0];
        if (b5 == 127 || b5 == 100 || b5 == 64 || b5 == 113) {
            return new r(bArr, bArr.length);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b6 = bArrCopyOf[0];
        if (b6 == -2 || b6 == -1 || b6 == 37 || b6 == -14 || b6 == -24) {
            for (int i4 = 0; i4 < bArrCopyOf.length - 1; i4 += 2) {
                byte b7 = bArrCopyOf[i4];
                int i5 = i4 + 1;
                bArrCopyOf[i4] = bArrCopyOf[i5];
                bArrCopyOf[i5] = b7;
            }
        }
        r rVar = new r(bArrCopyOf, bArrCopyOf.length);
        if (bArrCopyOf[0] == 31) {
            r rVar2 = new r(bArrCopyOf, bArrCopyOf.length);
            while (rVar2.b() >= 16) {
                rVar2.t(2);
                int i6 = rVar2.i(14) & 16383;
                int iMin = Math.min(8 - rVar.f2794c, 14);
                int i7 = rVar.f2794c;
                int i8 = (8 - i7) - iMin;
                byte[] bArr2 = rVar.d;
                int i9 = rVar.f2793b;
                byte b8 = (byte) (((65280 >> i7) | ((1 << i8) - 1)) & bArr2[i9]);
                bArr2[i9] = b8;
                int i10 = 14 - iMin;
                bArr2[i9] = (byte) (b8 | ((i6 >>> i10) << i8));
                int i11 = i9 + 1;
                while (i10 > 8) {
                    rVar.d[i11] = (byte) (i6 >>> (i10 - 8));
                    i10 -= 8;
                    i11++;
                }
                int i12 = 8 - i10;
                byte[] bArr3 = rVar.d;
                byte b9 = (byte) (bArr3[i11] & ((1 << i12) - 1));
                bArr3[i11] = b9;
                bArr3[i11] = (byte) (((i6 & ((1 << i10) - 1)) << i12) | b9);
                rVar.t(14);
                rVar.a();
            }
        }
        rVar.p(bArrCopyOf, bArrCopyOf.length);
        return rVar;
    }

    public static long o(byte b5, byte b6) {
        int i4;
        int i5;
        int i6 = b5 & 255;
        int i7 = b5 & 3;
        if (i7 != 0) {
            i4 = 2;
            if (i7 != 1 && i7 != 2) {
                i4 = b6 & 63;
            }
        } else {
            i4 = 1;
        }
        int i8 = i6 >> 3;
        int i9 = i8 & 3;
        if (i8 >= 16) {
            i5 = 2500 << i9;
        } else if (i8 >= 12) {
            i5 = MetricsBatchProcessor.MAX_QUEUE_SIZE << (i8 & 1);
        } else {
            i5 = i9 == 3 ? 60000 : MetricsBatchProcessor.MAX_QUEUE_SIZE << i9;
        }
        return ((long) i4) * ((long) i5);
    }

    public static int p(r rVar) throws H {
        int i4 = rVar.i(4);
        if (i4 == 15) {
            if (rVar.b() >= 24) {
                return rVar.i(24);
            }
            throw H.a(null, "AAC header insufficient data");
        }
        if (i4 < 13) {
            return f9293a[i4];
        }
        throw H.a(null, "AAC header wrong Sampling Frequency Index");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0188  */
    public static C0393c q(r rVar) {
        int iH;
        int i4;
        int i5;
        int i6;
        String str;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int iG = rVar.g();
        rVar.t(40);
        boolean z4 = rVar.i(5) > 10;
        rVar.q(iG);
        int[] iArr = f9297f;
        int[] iArr2 = d;
        int i16 = -1;
        if (z4) {
            rVar.t(16);
            int i17 = rVar.i(2);
            if (i17 == 0) {
                i16 = 0;
            } else if (i17 == 1) {
                i16 = 1;
            } else if (i17 == 2) {
                i16 = 2;
            }
            rVar.t(3);
            iH = (rVar.i(11) + 1) * 2;
            int i18 = rVar.i(2);
            if (i18 == 3) {
                i10 = f9296e[rVar.i(2)];
                i9 = 3;
                i11 = 6;
            } else {
                i9 = rVar.i(2);
                int i19 = f9295c[i9];
                i10 = iArr2[i18];
                i11 = i19;
            }
            i6 = i11 * 256;
            int i20 = (iH * i10) / (i11 * 32);
            int i21 = rVar.i(3);
            boolean zH = rVar.h();
            i5 = iArr[i21] + (zH ? 1 : 0);
            rVar.t(10);
            if (rVar.h()) {
                rVar.t(8);
            }
            if (i21 == 0) {
                rVar.t(5);
                if (rVar.h()) {
                    rVar.t(8);
                }
            }
            if (i16 == 1 && rVar.h()) {
                rVar.t(16);
            }
            if (rVar.h()) {
                if (i21 > 2) {
                    rVar.t(2);
                }
                if ((i21 & 1) == 0 || i21 <= 2) {
                    i13 = 6;
                } else {
                    i13 = 6;
                    rVar.t(6);
                }
                if ((i21 & 4) != 0) {
                    rVar.t(i13);
                }
                if (zH && rVar.h()) {
                    rVar.t(5);
                }
                if (i16 == 0) {
                    if (rVar.h()) {
                        i14 = 6;
                        rVar.t(6);
                    } else {
                        i14 = 6;
                    }
                    if (i21 == 0 && rVar.h()) {
                        rVar.t(i14);
                    }
                    if (rVar.h()) {
                        rVar.t(i14);
                    }
                    int i22 = rVar.i(2);
                    if (i22 == 1) {
                        rVar.t(5);
                        i15 = 2;
                    } else {
                        if (i22 == 2) {
                            rVar.t(12);
                        } else if (i22 == 3) {
                            int i23 = rVar.i(5);
                            if (rVar.h()) {
                                rVar.t(5);
                                if (rVar.h()) {
                                    rVar.t(4);
                                }
                                if (rVar.h()) {
                                    rVar.t(4);
                                }
                                if (rVar.h()) {
                                    rVar.t(4);
                                }
                                if (rVar.h()) {
                                    rVar.t(4);
                                }
                                if (rVar.h()) {
                                    rVar.t(4);
                                }
                                if (rVar.h()) {
                                    rVar.t(4);
                                }
                                if (rVar.h()) {
                                    rVar.t(4);
                                }
                                if (rVar.h()) {
                                    if (rVar.h()) {
                                        rVar.t(4);
                                    }
                                    if (rVar.h()) {
                                        rVar.t(4);
                                    }
                                }
                            }
                            if (rVar.h()) {
                                rVar.t(5);
                                if (rVar.h()) {
                                    rVar.t(7);
                                    if (rVar.h()) {
                                        rVar.t(8);
                                        i15 = 2;
                                    } else {
                                        i15 = 2;
                                    }
                                } else {
                                    i15 = 2;
                                }
                            } else {
                                i15 = 2;
                            }
                            rVar.t((i23 + i15) * 8);
                            rVar.c();
                        }
                        i15 = 2;
                    }
                    if (i21 < i15) {
                        if (rVar.h()) {
                            rVar.t(14);
                        }
                        if (i21 == 0 && rVar.h()) {
                            rVar.t(14);
                        }
                    }
                    if (rVar.h()) {
                        if (i9 == 0) {
                            rVar.t(5);
                        } else {
                            for (int i24 = 0; i24 < i11; i24++) {
                                if (rVar.h()) {
                                    rVar.t(5);
                                }
                            }
                        }
                    }
                }
            }
            if (rVar.h()) {
                rVar.t(5);
                if (i21 == 2) {
                    rVar.t(4);
                }
                if (i21 >= 6) {
                    rVar.t(2);
                }
                if (rVar.h()) {
                    rVar.t(8);
                }
                if (i21 == 0 && rVar.h()) {
                    rVar.t(8);
                }
                if (i18 < 3) {
                    rVar.s();
                }
            }
            if (i16 == 0 && i9 != 3) {
                rVar.s();
            }
            if (i16 == 2 && (i9 == 3 || rVar.h())) {
                i12 = 6;
                rVar.t(6);
            } else {
                i12 = 6;
            }
            str = (rVar.h() && rVar.i(i12) == 1 && rVar.i(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i8 = i10;
            i7 = i20;
        } else {
            rVar.t(32);
            int i25 = rVar.i(2);
            String str2 = i25 == 3 ? null : "audio/ac3";
            int i26 = rVar.i(6);
            int i27 = g[i26 / 2] * 1000;
            iH = h(i25, i26);
            rVar.t(8);
            int i28 = rVar.i(3);
            if ((i28 & 1) == 0 || i28 == 1) {
                i4 = 2;
            } else {
                i4 = 2;
                rVar.t(2);
            }
            if ((i28 & 4) != 0) {
                rVar.t(i4);
            }
            if (i28 == i4) {
                rVar.t(i4);
            }
            i16 = i25 < 3 ? iArr2[i25] : -1;
            i5 = iArr[i28] + (rVar.h() ? 1 : 0);
            i6 = 1536;
            str = str2;
            i7 = i27;
            i8 = i16;
        }
        return new C0393c(str, i5, i8, iH, i6, i7);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static c r(r rVar) {
        int i4;
        int i5;
        int i6 = rVar.i(16);
        int i7 = rVar.i(16);
        if (i7 == 65535) {
            i7 = rVar.i(24);
            i4 = 7;
        } else {
            i4 = 4;
        }
        int i8 = i7 + i4;
        if (i6 == 44097) {
            i8 += 2;
        }
        if (rVar.i(2) == 3) {
            do {
                rVar.i(2);
            } while (rVar.h());
        }
        int i9 = rVar.i(10);
        if (rVar.h() && rVar.i(3) > 0) {
            rVar.t(2);
        }
        int i10 = rVar.h() ? 48000 : 44100;
        int i11 = rVar.i(4);
        int[] iArr = f9299i;
        if (i10 == 44100 && i11 == 13) {
            i5 = iArr[i11];
        } else if (i10 != 48000 || i11 >= 14) {
            i5 = 0;
        } else {
            int i12 = iArr[i11];
            int i13 = i9 % 5;
            if (i13 == 1) {
                if (i11 != 3 || i11 == 8) {
                    i5 = i12 + 1;
                } else {
                    i5 = i12;
                }
            } else if (i13 != 2) {
                if (i13 == 3) {
                    if (i11 != 3) {
                    }
                    i5 = i12 + 1;
                } else if (i13 == 4 && (i11 == 3 || i11 == 8 || i11 == 11)) {
                    i5 = i12 + 1;
                } else {
                    i5 = i12;
                }
            } else if (i11 == 8 || i11 == 11) {
                i5 = i12 + 1;
            } else {
                i5 = i12;
            }
        }
        return new c(i10, i8, i5);
    }

    public static C0391a s(r rVar, boolean z4) throws H {
        int i4 = rVar.i(5);
        if (i4 == 31) {
            i4 = rVar.i(6) + 32;
        }
        int iP = p(rVar);
        int i5 = rVar.i(4);
        String strI = j.i(i4, "mp4a.40.");
        if (i4 == 5 || i4 == 29) {
            iP = p(rVar);
            int i6 = rVar.i(5);
            if (i6 == 31) {
                i6 = rVar.i(6) + 32;
            }
            i4 = i6;
            if (i4 == 22) {
                i5 = rVar.i(4);
            }
        }
        if (z4) {
            if (i4 != 1 && i4 != 2 && i4 != 3 && i4 != 4 && i4 != 6 && i4 != 7 && i4 != 17) {
                switch (i4) {
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw H.c("Unsupported audio object type: " + i4);
                }
            }
            if (rVar.h()) {
                AbstractC0126a.s("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (rVar.h()) {
                rVar.t(14);
            }
            boolean zH = rVar.h();
            if (i5 == 0) {
                throw new UnsupportedOperationException();
            }
            if (i4 == 6 || i4 == 20) {
                rVar.t(3);
            }
            if (zH) {
                if (i4 == 22) {
                    rVar.t(16);
                }
                if (i4 == 17 || i4 == 19 || i4 == 20 || i4 == 23) {
                    rVar.t(3);
                }
                rVar.t(1);
            }
            switch (i4) {
                case 17:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                    int i7 = rVar.i(2);
                    if (i7 == 2 || i7 == 3) {
                        throw H.c("Unsupported epConfig: " + i7);
                    }
                    break;
            }
        }
        int i8 = f9294b[i5];
        if (i8 != -1) {
            return new C0391a(iP, i8, strI);
        }
        throw H.a(null, null);
    }

    public static void t(r rVar, C0394d c0394d) throws H {
        int i4 = rVar.i(5);
        rVar.t(2);
        if (rVar.h()) {
            rVar.t(5);
        }
        if (i4 >= 7 && i4 <= 10) {
            rVar.s();
        }
        if (rVar.h()) {
            int i5 = rVar.i(3);
            if (c0394d.f9318b == -1 && i4 >= 0 && i4 <= 15 && (i5 == 0 || i5 == 1)) {
                c0394d.f9318b = i4;
            }
            if (rVar.h()) {
                A(rVar);
            }
        }
    }

    public static void u(r rVar, C0394d c0394d) throws H {
        rVar.t(2);
        boolean zH = rVar.h();
        int i4 = rVar.i(8);
        for (int i5 = 0; i5 < i4; i5++) {
            rVar.t(2);
            if (rVar.h()) {
                rVar.t(5);
            }
            if (zH) {
                rVar.t(24);
            } else {
                if (rVar.h()) {
                    if (!rVar.h()) {
                        rVar.t(4);
                    }
                    c0394d.f9319c = rVar.i(6) + 1;
                }
                rVar.t(4);
            }
        }
        if (rVar.h()) {
            rVar.t(3);
            if (rVar.h()) {
                A(rVar);
            }
        }
    }

    public static int v(r rVar, int[] iArr) {
        int i4 = 0;
        for (int i5 = 0; i5 < 3 && rVar.h(); i5++) {
            i4++;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            i6 += 1 << iArr[i7];
        }
        return rVar.i(iArr[i4]) + i6;
    }

    public static F w(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            String str = (String) list.get(i4);
            String str2 = G.f2730a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                AbstractC0126a.s("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(L0.a.d(new s(android.util.Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e5) {
                    AbstractC0126a.t("VorbisUtil", "Failed to parse vorbis picture", e5);
                }
            } else {
                arrayList.add(new Q0.a(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new F(arrayList);
    }

    public static int x(int i4, s sVar) {
        switch (i4) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return 576 << (i4 - 2);
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return sVar.z() + 1;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return sVar.G() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case SentryLockReason.ANY /* 15 */:
                return 256 << (i4 - 8);
            default:
                return -1;
        }
    }

    public static n y(s sVar) {
        sVar.N(1);
        int iC = sVar.C();
        long j4 = ((long) sVar.f2799b) + ((long) iC);
        int i4 = iC / 18;
        long[] jArrCopyOf = new long[i4];
        long[] jArrCopyOf2 = new long[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            long jT = sVar.t();
            if (jT == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i5);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i5);
                break;
            }
            jArrCopyOf[i5] = jT;
            jArrCopyOf2[i5] = sVar.t();
            sVar.N(2);
        }
        sVar.N((int) (j4 - ((long) sVar.f2799b)));
        return new n(jArrCopyOf, jArrCopyOf2);
    }

    public static u1.n z(s sVar, boolean z4, boolean z5) throws H {
        if (z4) {
            B(3, sVar, false);
        }
        sVar.x((int) sVar.q(), StandardCharsets.UTF_8);
        long jQ = sVar.q();
        String[] strArr = new String[(int) jQ];
        for (int i4 = 0; i4 < jQ; i4++) {
            strArr[i4] = sVar.x((int) sVar.q(), StandardCharsets.UTF_8);
        }
        if (z5 && (sVar.z() & 1) == 0) {
            throw H.a(null, "framing bit expected to be set");
        }
        return new u1.n(strArr);
    }
}
