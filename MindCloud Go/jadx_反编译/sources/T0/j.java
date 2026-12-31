package T0;

import U.C0082g;
import U.C0087l;
import U.C0090o;
import U.C0091p;
import U.E;
import U.F;
import U.H;
import X.AbstractC0126a;
import X.AbstractC0129d;
import X.G;
import android.util.Pair;
import io.sentry.SentryLockReason;
import io.sentry.metrics.MetricsBatchProcessor;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import p091v2.I;
import p091v2.a0;
import p104z0.AbstractC0392b;
import p104z0.C0391a;
import p104z0.C0394d;
import p104z0.C0395e;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f1864a;

    static {
        String str = G.f2730a;
        f1864a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(X.s sVar) {
        int i4 = sVar.f2799b;
        sVar.N(4);
        if (sVar.m() != 1751411826) {
            i4 += 4;
        }
        sVar.M(i4);
    }

    /* JADX WARN: Code duplicated, block: B:202:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:273:0x0596  */
    /* JADX WARN: Code duplicated, block: B:285:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:291:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:368:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0176  */
    public static void b(X.s sVar, int i4, int i5, int i6, int i7, String str, boolean z4, C0087l c0087l, g gVar, int i8) throws H {
        int iG;
        int i9;
        int i10;
        int iG2;
        int iM;
        int i11;
        int i12;
        int i13;
        C0087l c0087lA;
        String str2;
        int i14;
        int i15;
        int i16;
        int i17;
        int iB;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean zH;
        int i26;
        int i27;
        int i28;
        int i29;
        boolean z5;
        boolean zH2;
        int i30;
        int i31;
        boolean z6;
        String str3;
        X.s sVar2 = sVar;
        int iIntValue = i4;
        int i32 = i6;
        int[] iArr = AbstractC0392b.f9297f;
        int[] iArr2 = AbstractC0392b.d;
        sVar2.M(i5 + 16);
        if (z4) {
            iG = sVar2.G();
            sVar2.N(6);
        } else {
            sVar2.N(8);
            iG = 0;
        }
        if (iG == 0 || iG == 1) {
            i9 = 2;
            i10 = 4;
            iG2 = sVar2.G();
            sVar2.N(6);
            int iA = sVar2.A();
            sVar2.M(sVar2.f2799b - 4);
            iM = sVar2.m();
            if (iG == 1) {
                sVar2.N(16);
            }
            i11 = iA;
            i12 = -1;
        } else {
            if (iG != 2) {
                return;
            }
            sVar2.N(16);
            i9 = 2;
            int iRound = (int) Math.round(Double.longBitsToDouble(sVar2.t()));
            int iD = sVar2.D();
            sVar2.N(4);
            i10 = 4;
            int iD2 = sVar2.D();
            int iD3 = sVar2.D();
            boolean z7 = (iD3 & 1) != 0;
            boolean z8 = (iD3 & 2) != 0;
            if (z7) {
                if (iD2 == 32) {
                    i12 = 4;
                } else {
                    i12 = -1;
                }
            } else if (iD2 == 8) {
                i12 = 3;
            } else if (iD2 == 16) {
                i12 = z8 ? 268435456 : 2;
            } else if (iD2 == 24) {
                i12 = z8 ? 1342177280 : 21;
            } else if (iD2 == 32) {
                i12 = z8 ? 1610612736 : 22;
            } else {
                i12 = -1;
            }
            sVar2.N(8);
            i11 = iRound;
            iG2 = iD;
            iM = 0;
        }
        if (iIntValue == 1767992678) {
            iG2 = -1;
            i11 = -1;
        } else {
            if (iIntValue != 1935764850) {
                i13 = iIntValue == 1935767394 ? 16000 : 8000;
            }
            i11 = i13;
            iG2 = 1;
        }
        int i33 = sVar2.f2799b;
        if (iIntValue == 1701733217) {
            Pair pairH = h(sVar2, i5, i32);
            if (pairH != null) {
                iIntValue = ((Integer) pairH.first).intValue();
                c0087lA = c0087l == null ? null : c0087l.a(((y) pairH.second).f1975b);
                ((y[]) gVar.f1855c)[i8] = (y) pairH.second;
            } else {
                c0087lA = c0087l;
            }
            sVar2.M(i33);
        } else {
            c0087lA = c0087l;
        }
        String str4 = "audio/mhm1";
        if (iIntValue == 1633889587) {
            str2 = "audio/ac3";
        } else if (iIntValue == 1700998451) {
            str2 = "audio/eac3";
        } else if (iIntValue == 1633889588) {
            str2 = "audio/ac4";
        } else if (iIntValue == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (iIntValue == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str2 = "audio/3gpp";
        } else if (iIntValue == 1935767394) {
            str2 = "audio/amr-wb";
        } else if (iIntValue == 1936684916) {
            i12 = i9;
            str2 = "audio/raw";
        } else if (iIntValue == 1953984371) {
            str2 = "audio/raw";
            i12 = 268435456;
        } else if (iIntValue == 1819304813) {
            if (i12 == -1) {
                i12 = i9;
            }
            str2 = "audio/raw";
        } else if (iIntValue == 778924082 || iIntValue == 778924083) {
            str2 = "audio/mpeg";
        } else if (iIntValue == 1835557169) {
            str2 = "audio/mha1";
        } else if (iIntValue == 1835560241) {
            str2 = "audio/mhm1";
        } else if (iIntValue == 1634492771) {
            str2 = "audio/alac";
        } else if (iIntValue == 1634492791) {
            str2 = "audio/g711-alaw";
        } else if (iIntValue == 1970037111) {
            str2 = "audio/g711-mlaw";
        } else if (iIntValue == 1332770163) {
            str2 = "audio/opus";
        } else if (iIntValue == 1716281667) {
            str2 = "audio/flac";
        } else if (iIntValue == 1835823201) {
            str2 = "audio/true-hd";
        } else {
            str2 = iIntValue == 1767992678 ? "audio/iamf" : null;
        }
        d dVarC = null;
        String str5 = null;
        List listN = null;
        b bVar = null;
        while (i33 - i5 < i32) {
            sVar2.M(i33);
            int iM2 = sVar2.m();
            int i34 = i12;
            AbstractC0392b.e("childAtomSize must be positive", iM2 > 0);
            int iM3 = sVar2.m();
            str5 = str5;
            if (iM3 == 1835557187) {
                sVar2.M(i33 + 8);
                sVar2.N(1);
                int iZ = sVar2.z();
                sVar2.N(1);
                String str6 = Objects.equals(str2, str4) ? String.format("mhm1.%02X", Integer.valueOf(iZ)) : String.format("mha1.%02X", Integer.valueOf(iZ));
                int iG3 = sVar2.G();
                byte[] bArr = new byte[iG3];
                String str7 = str6;
                sVar2.k(bArr, 0, iG3);
                str5 = str7;
                listN = listN == null ? I.n(bArr) : I.o(bArr, (byte[]) listN.get(0));
            } else if (iM3 == 1835557200) {
                sVar2.M(i33 + 8);
                int iZ2 = sVar2.z();
                if (iZ2 > 0) {
                    byte[] bArr2 = new byte[iZ2];
                    sVar2.k(bArr2, 0, iZ2);
                    listN = listN == null ? I.n(bArr2) : I.o((byte[]) listN.get(0), bArr2);
                }
                listN = listN;
                str5 = str5;
            } else {
                if (iM3 == 1702061171 || (z4 && iM3 == 2002876005)) {
                    String str8 = str2;
                    listN = listN;
                    int i35 = iM2;
                    int i36 = i33;
                    int i37 = iG2;
                    str4 = str4;
                    i14 = iIntValue;
                    if (iM3 == 1702061171) {
                        i16 = i35;
                        i15 = i36;
                        i33 = i15;
                    } else {
                        i15 = sVar2.f2799b;
                        i33 = i36;
                        AbstractC0392b.e(null, i15 >= i33);
                        while (true) {
                            i16 = i35;
                            if (i15 - i33 < i16) {
                                sVar2.M(i15);
                                int iM4 = sVar2.m();
                                AbstractC0392b.e("childAtomSize must be positive", iM4 > 0);
                                if (sVar2.m() != 1702061171) {
                                    i15 += iM4;
                                    i35 = i16;
                                }
                            } else {
                                i15 = -1;
                            }
                        }
                    }
                    if (i15 != -1) {
                        dVarC = c(i15, sVar2);
                        String str9 = (String) dVarC.f1849m;
                        byte[] bArr3 = (byte[]) dVarC.n;
                        if (bArr3 == null) {
                            iM2 = i16;
                        } else if ("audio/vorbis".equals(str9)) {
                            X.s sVar3 = new X.s(bArr3);
                            sVar3.N(1);
                            int i38 = 0;
                            while (sVar3.a() > 0 && sVar3.j() == 255) {
                                i38 += 255;
                                sVar3.N(1);
                            }
                            int iZ3 = sVar3.z() + i38;
                            int i39 = 0;
                            while (true) {
                                if (sVar3.a() > 0) {
                                    iM2 = i16;
                                    if (sVar3.j() == 255) {
                                        i39 += 255;
                                        sVar3.N(1);
                                        i16 = iM2;
                                    }
                                } else {
                                    iM2 = i16;
                                }
                            }
                            int iZ4 = sVar3.z() + i39;
                            byte[] bArr4 = new byte[iZ3];
                            int i40 = sVar3.f2799b;
                            System.arraycopy(bArr3, i40, bArr4, 0, iZ3);
                            int i41 = i40 + iZ3 + iZ4;
                            int length = bArr3.length - i41;
                            byte[] bArr5 = new byte[length];
                            System.arraycopy(bArr3, i41, bArr5, 0, length);
                            listN = I.o(bArr4, bArr5);
                        } else {
                            iM2 = i16;
                            if ("audio/mp4a-latm".equals(str9)) {
                                C0391a c0391aS = AbstractC0392b.s(new X.r(bArr3, bArr3.length), false);
                                i11 = c0391aS.f9291b;
                                iG2 = c0391aS.f9292c;
                                str5 = c0391aS.f9290a;
                            } else {
                                iG2 = i37;
                                str5 = str5;
                            }
                            listN = I.n(bArr3);
                            str2 = str9;
                        }
                        str2 = str9;
                        iG2 = i37;
                        str5 = str5;
                    } else {
                        iM2 = i16;
                        dVarC = dVarC;
                        iG2 = i37;
                        str5 = str5;
                        str2 = str8;
                    }
                } else if (iM3 == 1651798644) {
                    sVar2.M(i33 + 8);
                    sVar2.N(i10);
                    bVar = new b(sVar2.B(), sVar2.B());
                    listN = listN;
                    str5 = str5;
                    str2 = str2;
                } else {
                    str2 = str2;
                    str4 = str4;
                    if (iM3 == 1684103987) {
                        sVar2.M(i33 + 8);
                        String string = Integer.toString(i7);
                        X.r rVar = new X.r();
                        rVar.o(sVar2);
                        int i42 = iArr2[rVar.i(i9)];
                        rVar.t(8);
                        int i43 = iArr[rVar.i(3)];
                        if (rVar.i(1) != 0) {
                            i43++;
                        }
                        int i44 = AbstractC0392b.g[rVar.i(5)] * 1000;
                        rVar.c();
                        sVar2.M(rVar.f());
                        C0090o c0090o = new C0090o();
                        c0090o.f2220a = string;
                        c0090o.f2230m = U.G.n("audio/ac3");
                        c0090o.f2211E = i43;
                        c0090o.f2212F = i42;
                        c0090o.f2233q = c0087lA;
                        c0090o.d = str;
                        c0090o.f2225h = i44;
                        c0090o.f2226i = i44;
                        gVar.d = new C0091p(c0090o);
                        listN = listN;
                        iM2 = iM2;
                        i33 = i33;
                        i17 = iG2;
                        i14 = iIntValue;
                    } else if (iM3 == 1684366131) {
                        sVar2.M(i33 + 8);
                        String string2 = Integer.toString(i7);
                        X.r rVar2 = new X.r();
                        rVar2.o(sVar2);
                        int i45 = rVar2.i(13) * 1000;
                        rVar2.t(3);
                        int i46 = iArr2[rVar2.i(2)];
                        rVar2.t(10);
                        int i47 = iArr[rVar2.i(3)];
                        if (rVar2.i(1) != 0) {
                            i47++;
                        }
                        int i48 = i47;
                        rVar2.t(3);
                        int i49 = rVar2.i(4);
                        rVar2.t(1);
                        if (i49 > 0) {
                            rVar2.t(6);
                            if (rVar2.i(1) != 0) {
                                i48 += 2;
                            }
                            rVar2.t(1);
                        }
                        int i50 = i48;
                        iM2 = iM2;
                        if (rVar2.b() > 7) {
                            rVar2.t(7);
                            if (rVar2.i(1) != 0) {
                                str3 = "audio/eac3-joc";
                            } else {
                                str3 = "audio/eac3";
                            }
                        } else {
                            str3 = "audio/eac3";
                        }
                        rVar2.c();
                        sVar2.M(rVar2.f());
                        C0090o c0090o2 = new C0090o();
                        c0090o2.f2220a = string2;
                        c0090o2.f2230m = U.G.n(str3);
                        c0090o2.f2211E = i50;
                        c0090o2.f2212F = i46;
                        c0090o2.f2233q = c0087lA;
                        c0090o2.d = str;
                        c0090o2.f2226i = i45;
                        gVar.d = new C0091p(c0090o2);
                        i14 = iIntValue;
                        i17 = iG2;
                    } else {
                        listN = listN;
                        iM2 = iM2;
                        if (iM3 == 1684103988) {
                            sVar2.M(i33 + 8);
                            String string3 = Integer.toString(i7);
                            X.r rVar3 = new X.r();
                            rVar3.o(sVar2);
                            int iB2 = rVar3.b();
                            int i51 = rVar3.i(3);
                            if (i51 > 1) {
                                throw H.c("Unsupported AC-4 DSI version: " + i51);
                            }
                            int i52 = rVar3.i(7);
                            int i53 = rVar3.h() ? 48000 : 44100;
                            rVar3.t(4);
                            int i54 = rVar3.i(9);
                            if (i52 > 1) {
                                if (i51 == 0) {
                                    throw H.c("Invalid AC-4 DSI version: " + i51);
                                }
                                if (rVar3.h()) {
                                    rVar3.t(16);
                                    if (rVar3.h()) {
                                        rVar3.t(128);
                                    }
                                }
                            }
                            if (i51 == 1) {
                                if (rVar3.b() < 66) {
                                    throw H.c("Invalid AC-4 DSI bitrate.");
                                }
                                rVar3.t(66);
                                rVar3.c();
                            }
                            C0394d c0394d = new C0394d();
                            c0394d.f9317a = true;
                            c0394d.f9318b = -1;
                            c0394d.f9319c = -1;
                            c0394d.d = true;
                            c0394d.f9320e = 2;
                            c0394d.f9321f = 1;
                            c0394d.g = 0;
                            int i55 = 0;
                            while (true) {
                                if (i55 < i54) {
                                    if (i51 == 0) {
                                        i21 = i11;
                                        zH = rVar3.h();
                                        i26 = rVar3.i(5);
                                        i27 = rVar3.i(5);
                                        i28 = 0;
                                        i29 = 0;
                                        z5 = false;
                                    } else {
                                        int i56 = i54;
                                        int i57 = rVar3.i(8);
                                        i21 = i11;
                                        int i58 = rVar3.i(8);
                                        int i59 = i58 == 255 ? rVar3.i(16) + i58 : i58;
                                        if (i57 > 2) {
                                            rVar3.t(i59 * 8);
                                            i55++;
                                            i54 = i56;
                                            i11 = i21;
                                        } else {
                                            int iB3 = (iB2 - rVar3.b()) / 8;
                                            int i60 = rVar3.i(5);
                                            i29 = iB3;
                                            z5 = i60 == 31;
                                            zH = false;
                                            i27 = i57;
                                            i26 = i60;
                                            i28 = i59;
                                        }
                                    }
                                    c0394d.f9321f = i27;
                                    i20 = iG2;
                                    if (zH || z5 || i26 != 6) {
                                        c0394d.g = rVar3.i(3);
                                        if (rVar3.h()) {
                                            rVar3.t(5);
                                        }
                                        rVar3.t(2);
                                        int i61 = 1;
                                        if (i51 == 1 && (i27 == 1 || i27 == 2)) {
                                            rVar3.t(2);
                                        }
                                        rVar3.t(5);
                                        rVar3.t(10);
                                        if (i51 == 1) {
                                            if (i27 > 0) {
                                                c0394d.f9317a = rVar3.h();
                                            }
                                            if (c0394d.f9317a) {
                                                if (i27 != 1) {
                                                    i30 = 2;
                                                    if (i27 == 2) {
                                                        i31 = rVar3.i(5);
                                                        if (i31 >= 0 && i31 <= 15) {
                                                            c0394d.f9318b = i31;
                                                        }
                                                        if (i31 >= 11 || i31 > 14) {
                                                            i30 = 2;
                                                        } else {
                                                            c0394d.d = rVar3.h();
                                                            i30 = 2;
                                                            c0394d.f9320e = rVar3.i(2);
                                                        }
                                                    }
                                                } else {
                                                    i31 = rVar3.i(5);
                                                    if (i31 >= 0) {
                                                        c0394d.f9318b = i31;
                                                    }
                                                    if (i31 >= 11) {
                                                        i30 = 2;
                                                    } else {
                                                        i30 = 2;
                                                    }
                                                }
                                                rVar3.t(24);
                                                i61 = 1;
                                            } else {
                                                i30 = 2;
                                            }
                                            if (i27 == i61 || i27 == i30) {
                                                if (rVar3.h() && rVar3.h()) {
                                                    rVar3.t(i30);
                                                }
                                                if (rVar3.h()) {
                                                    rVar3.s();
                                                    int i62 = 8;
                                                    int i63 = rVar3.i(8);
                                                    int i64 = 0;
                                                    while (i64 < i63) {
                                                        rVar3.t(i62);
                                                        i64++;
                                                        i62 = 8;
                                                    }
                                                }
                                            }
                                        }
                                        if (!zH && !z5) {
                                            rVar3.s();
                                            if (i26 == 0 || i26 == 1 || i26 == 2) {
                                                if (i27 == 0) {
                                                    for (int i65 = 0; i65 < 2; i65++) {
                                                        AbstractC0392b.t(rVar3, c0394d);
                                                    }
                                                } else {
                                                    for (int i66 = 0; i66 < 2; i66++) {
                                                        AbstractC0392b.u(rVar3, c0394d);
                                                    }
                                                }
                                            } else if (i26 == 3 || i26 == 4) {
                                                if (i27 == 0) {
                                                    for (int i67 = 0; i67 < 3; i67++) {
                                                        AbstractC0392b.t(rVar3, c0394d);
                                                    }
                                                } else {
                                                    for (int i68 = 0; i68 < 3; i68++) {
                                                        AbstractC0392b.u(rVar3, c0394d);
                                                    }
                                                }
                                            } else if (i26 != 5) {
                                                int i69 = rVar3.i(7);
                                                for (int i70 = 0; i70 < i69; i70++) {
                                                    rVar3.t(8);
                                                }
                                            } else if (i27 == 0) {
                                                AbstractC0392b.t(rVar3, c0394d);
                                            } else {
                                                int i71 = rVar3.i(3);
                                                for (int i72 = 0; i72 < i71 + 2; i72++) {
                                                    AbstractC0392b.u(rVar3, c0394d);
                                                }
                                            }
                                        } else if (i27 == 0) {
                                            AbstractC0392b.t(rVar3, c0394d);
                                        } else {
                                            AbstractC0392b.u(rVar3, c0394d);
                                        }
                                        rVar3.s();
                                        zH2 = rVar3.h();
                                    } else {
                                        i27 = i27;
                                        zH2 = true;
                                    }
                                    if (zH2) {
                                        int i73 = rVar3.i(7);
                                        for (int i74 = 0; i74 < i73; i74++) {
                                            rVar3.t(15);
                                        }
                                    }
                                    if (i27 <= 0) {
                                        i22 = 8;
                                    } else {
                                        if (rVar3.h()) {
                                            if (rVar3.b() < 66) {
                                                z6 = false;
                                            } else {
                                                rVar3.t(66);
                                                z6 = true;
                                            }
                                            if (!z6) {
                                                throw H.c("Can't parse bitrate DSI.");
                                            }
                                        }
                                        if (rVar3.h()) {
                                            rVar3.c();
                                            rVar3.u(rVar3.i(16));
                                            int i75 = rVar3.i(5);
                                            for (int i76 = 0; i76 < i75; i76++) {
                                                rVar3.t(3);
                                                rVar3.t(8);
                                            }
                                            i22 = 8;
                                        } else {
                                            i22 = 8;
                                        }
                                    }
                                    rVar3.c();
                                    if (i51 == 1) {
                                        int iB4 = ((iB2 - rVar3.b()) / 8) - i29;
                                        if (i28 < iB4) {
                                            throw H.c("pres_bytes is smaller than presentation bytes read.");
                                        }
                                        rVar3.u(i28 - iB4);
                                    }
                                    if (c0394d.f9317a && c0394d.f9318b == -1) {
                                        throw H.c("Can't determine channel mode of presentation " + i55);
                                    }
                                } else {
                                    iIntValue = iIntValue;
                                    i20 = iG2;
                                    i21 = i11;
                                    i22 = 8;
                                }
                                if (c0394d.f9317a) {
                                    int i77 = c0394d.f9318b;
                                    boolean z9 = c0394d.d;
                                    int i78 = c0394d.f9320e;
                                    switch (i77) {
                                        case 0:
                                            i24 = 11;
                                            i25 = 1;
                                            break;
                                        case 1:
                                            i24 = 11;
                                            i25 = 2;
                                            break;
                                        case 2:
                                            i24 = 11;
                                            i25 = 3;
                                            break;
                                        case 3:
                                            i24 = 11;
                                            i25 = 5;
                                            break;
                                        case 4:
                                            i24 = 11;
                                            i25 = 6;
                                            break;
                                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                        case 9:
                                            i24 = 11;
                                            i25 = 7;
                                            break;
                                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        case 8:
                                        case 10:
                                            i25 = i22;
                                            i24 = 11;
                                            break;
                                        case 11:
                                            i24 = 11;
                                            i25 = 11;
                                            break;
                                        case 12:
                                            i25 = 12;
                                            i24 = 11;
                                            break;
                                        case 13:
                                            i24 = 11;
                                            i25 = 13;
                                            break;
                                        case 14:
                                            i24 = 11;
                                            i25 = 14;
                                            break;
                                        case SentryLockReason.ANY /* 15 */:
                                            i24 = 11;
                                            i25 = 24;
                                            break;
                                        default:
                                            i24 = 11;
                                            i25 = -1;
                                            break;
                                    }
                                    if (i77 == i24 || i77 == 12 || i77 == 13 || i77 == 14) {
                                        if (!z9) {
                                            i25 -= 2;
                                        }
                                        if (i78 == 0) {
                                            i25 -= 4;
                                        } else if (i78 == 1) {
                                            i25 -= 2;
                                        }
                                    }
                                    i23 = i25;
                                } else {
                                    int i79 = c0394d.f9319c;
                                    if (i79 > 0) {
                                        i23 = i79 + 1;
                                        if (c0394d.g == 4 && i23 == 17) {
                                            i23 = 21;
                                        }
                                    } else {
                                        int i80 = c0394d.g;
                                        if (i80 == 0) {
                                            i23 = 2;
                                        } else if (i80 == 1) {
                                            i23 = 6;
                                        } else if (i80 == 2) {
                                            i23 = i22;
                                        } else if (i80 == 3) {
                                            i23 = 10;
                                        } else if (i80 != 4) {
                                            AbstractC0126a.s("Ac4Util", "AC-4 level " + c0394d.g + " has not been defined.");
                                            i23 = 2;
                                        } else {
                                            i23 = 12;
                                        }
                                    }
                                }
                                if (i23 <= 0) {
                                    throw H.c("Cannot determine channel count of presentation.");
                                }
                                Object[] objArr = {Integer.valueOf(i52), Integer.valueOf(c0394d.f9321f), Integer.valueOf(c0394d.g)};
                                String str10 = G.f2730a;
                                String str11 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
                                C0090o c0090o3 = new C0090o();
                                c0090o3.f2220a = string3;
                                c0090o3.f2230m = U.G.n("audio/ac4");
                                c0090o3.f2211E = i23;
                                c0090o3.f2212F = i53;
                                c0090o3.f2233q = c0087lA;
                                c0090o3.d = str;
                                c0090o3.f2227j = str11;
                                gVar.d = new C0091p(c0090o3);
                                i11 = i21;
                                i17 = i20;
                                i14 = iIntValue;
                            }
                        } else {
                            i14 = iIntValue;
                            i33 = i33;
                            int i81 = iG2;
                            int i82 = i11;
                            if (iM3 == 1684892784) {
                                if (iM <= 0) {
                                    throw H.a(null, "Invalid sample rate for Dolby TrueHD MLP stream: " + iM);
                                }
                                i11 = iM;
                                iG2 = 2;
                            } else if (iM3 == 1684305011 || iM3 == 1969517683) {
                                i14 = i14;
                                C0090o c0090o4 = new C0090o();
                                c0090o4.f2220a = Integer.toString(i7);
                                c0090o4.f2230m = U.G.n(str2);
                                i17 = i81;
                                c0090o4.f2211E = i17;
                                i11 = i82;
                                c0090o4.f2212F = i11;
                                c0090o4.f2233q = c0087lA;
                                c0090o4.d = str;
                                gVar.d = new C0091p(c0090o4);
                            } else if (iM3 == 1682927731) {
                                int i83 = iM2 - 8;
                                byte[] bArr6 = f1864a;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr6, bArr6.length + i83);
                                sVar2.M(i33 + 8);
                                sVar2.k(bArrCopyOf, bArr6.length, i83);
                                listN = AbstractC0392b.c(bArrCopyOf);
                                i11 = i82;
                                iG2 = i81;
                            } else {
                                if (iM3 == 1684425825) {
                                    byte[] bArr7 = new byte[iM2 - 8];
                                    bArr7[0] = 102;
                                    bArr7[1] = 76;
                                    bArr7[2] = 97;
                                    bArr7[3] = 67;
                                    sVar2.M(i33 + 12);
                                    sVar2.k(bArr7, 4, iM2 - 12);
                                    listN = I.n(bArr7);
                                    str5 = str5;
                                } else if (iM3 == 1634492771) {
                                    int i84 = iM2 - 12;
                                    byte[] bArr8 = new byte[i84];
                                    sVar2.M(i33 + 12);
                                    sVar2.k(bArr8, 0, i84);
                                    byte[] bArr9 = AbstractC0129d.f2757a;
                                    X.s sVar4 = new X.s(bArr8);
                                    sVar4.M(5);
                                    int iZ5 = sVar4.z();
                                    sVar4.M(9);
                                    int iZ6 = sVar4.z();
                                    sVar4.M(20);
                                    int[] iArr3 = {sVar4.D(), iZ6, iZ5};
                                    int i85 = iArr3[0];
                                    int i86 = iArr3[1];
                                    int i87 = iArr3[2];
                                    String str12 = G.f2730a;
                                    int iB5 = G.B(i87, ByteOrder.LITTLE_ENDIAN);
                                    listN = I.n(bArr8);
                                    i34 = iB5;
                                    i11 = i85;
                                    iG2 = i86;
                                    str5 = str5;
                                    str2 = str2;
                                    i33 = i33;
                                    i14 = i14;
                                    dVarC = dVarC;
                                } else if (iM3 == 1767990114) {
                                    sVar2.M(i33 + 9);
                                    int iE = sVar2.E();
                                    byte[] bArr10 = new byte[iE];
                                    sVar2.k(bArr10, 0, iE);
                                    byte[] bArr11 = AbstractC0129d.f2757a;
                                    X.s sVar5 = new X.s(bArr10);
                                    String str13 = null;
                                    String strX = null;
                                    while (sVar5.a() > 0 && (str13 == null || strX == null)) {
                                        int iZ7 = sVar5.z();
                                        int i88 = iZ7 >> 3;
                                        boolean z10 = (iZ7 & 2) != 0;
                                        boolean z11 = (iZ7 & 1) != 0;
                                        int iE2 = sVar5.E();
                                        if (i88 > 4 && i88 < 24 && z10) {
                                            do {
                                            } while ((sVar5.z() & 128) != 0);
                                            for (i19 = 128; (sVar5.z() & i19) != 0; i19 = 128) {
                                            }
                                        }
                                        if (z11) {
                                            sVar5.N(sVar5.E());
                                        }
                                        int i89 = sVar5.f2799b + iE2;
                                        if (i88 == 31) {
                                            sVar5.N(4);
                                            Object[] objArr2 = {Integer.valueOf(sVar5.z()), Integer.valueOf(sVar5.z())};
                                            String str14 = G.f2730a;
                                            str13 = String.format(Locale.US, "iamf.%03X.%03X", objArr2);
                                        } else {
                                            if (i88 == 0) {
                                                while ((sVar5.z() & 128) != 0) {
                                                }
                                                strX = sVar5.x(4, StandardCharsets.UTF_8);
                                                if (strX.equals("mp4a")) {
                                                    while ((sVar5.z() & 128) != 0) {
                                                    }
                                                    sVar5.N(2);
                                                    X.r rVar4 = new X.r();
                                                    rVar4.o(sVar5);
                                                    int i90 = rVar4.i(5);
                                                    if (i90 == 31) {
                                                        i90 = rVar4.i(6) + 32;
                                                    }
                                                    strX = strX + ".40." + i90;
                                                }
                                            }
                                            sVar5.M(i89);
                                        }
                                        sVar5.M(i89);
                                    }
                                    str5 = (str13 == null || strX == null) ? null : str13 + "." + strX;
                                    listN = I.n(bArr10);
                                } else if (iM3 == 1885564227) {
                                    sVar2.M(i33 + 12);
                                    ByteOrder byteOrder = (sVar2.z() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                    int iZ8 = sVar2.z();
                                    i14 = i14;
                                    if (i14 == 1768973165) {
                                        iB = G.B(iZ8, byteOrder);
                                        i18 = -1;
                                    } else {
                                        iB = (i14 == 1718641517 && iZ8 == 32 && byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) ? 4 : i34;
                                        i18 = -1;
                                    }
                                    dVarC = dVarC;
                                    i34 = iB;
                                    str5 = str5;
                                    str2 = iB != i18 ? "audio/raw" : str2;
                                    i33 = i33;
                                    i11 = i82;
                                    iG2 = i81;
                                } else {
                                    i14 = i14;
                                    i11 = i82;
                                    i17 = i81;
                                }
                                str2 = str2;
                                i33 = i33;
                                i11 = i82;
                                iG2 = i81;
                                i14 = i14;
                            }
                        }
                    }
                    dVarC = dVarC;
                    iG2 = i17;
                    str5 = str5;
                    str2 = str2;
                    i33 = i33;
                }
                i33 += iM2;
                i10 = 4;
                i9 = 2;
                sVar2 = sVar;
                i32 = i6;
                iIntValue = i14;
                dVarC = dVarC;
                i12 = i34;
                str4 = str4;
                listN = listN;
            }
            dVarC = dVarC;
            i14 = iIntValue;
            i33 += iM2;
            i10 = 4;
            i9 = 2;
            sVar2 = sVar;
            i32 = i6;
            iIntValue = i14;
            dVarC = dVarC;
            i12 = i34;
            str4 = str4;
            listN = listN;
        }
        String str15 = str5;
        String str16 = str2;
        List list = listN;
        int i91 = iG2;
        int i92 = i12;
        if (((C0091p) gVar.d) != null || str16 == null) {
            return;
        }
        C0090o c0090o5 = new C0090o();
        c0090o5.f2220a = Integer.toString(i7);
        c0090o5.f2230m = U.G.n(str16);
        c0090o5.f2227j = str15;
        c0090o5.f2211E = i91;
        c0090o5.f2212F = i11;
        c0090o5.f2213G = i92;
        c0090o5.f2232p = list;
        c0090o5.f2233q = c0087lA;
        c0090o5.d = str;
        if (dVarC != null) {
            d dVar = dVarC;
            c0090o5.f2225h = p095w1.g.m(dVar.f1847k);
            c0090o5.f2226i = p095w1.g.m(dVar.f1848l);
        } else {
            b bVar2 = bVar;
            if (bVar2 != null) {
                c0090o5.f2225h = p095w1.g.m(bVar2.f1838a);
                c0090o5.f2226i = p095w1.g.m(bVar2.f1839b);
            }
        }
        gVar.d = new C0091p(c0090o5);
    }

    public static d c(int i4, X.s sVar) {
        sVar.M(i4 + 12);
        sVar.N(1);
        d(sVar);
        sVar.N(2);
        int iZ = sVar.z();
        if ((iZ & 128) != 0) {
            sVar.N(2);
        }
        if ((iZ & 64) != 0) {
            sVar.N(sVar.z());
        }
        if ((iZ & 32) != 0) {
            sVar.N(2);
        }
        sVar.N(1);
        d(sVar);
        String strE = U.G.e(sVar.z());
        if ("audio/mpeg".equals(strE) || "audio/vnd.dts".equals(strE) || "audio/vnd.dts.hd".equals(strE)) {
            return new d(strE, null, -1L, -1L);
        }
        sVar.N(4);
        long jB = sVar.B();
        long jB2 = sVar.B();
        sVar.N(1);
        int iD = d(sVar);
        long j4 = jB2;
        byte[] bArr = new byte[iD];
        sVar.k(bArr, 0, iD);
        if (j4 <= 0) {
            j4 = -1;
        }
        return new d(strE, bArr, j4, jB > 0 ? jB : -1L);
    }

    public static int d(X.s sVar) {
        int iZ = sVar.z();
        int i4 = iZ & 127;
        while ((iZ & 128) == 128) {
            iZ = sVar.z();
            i4 = (i4 << 7) | (iZ & 127);
        }
        return i4;
    }

    public static int e(int i4) {
        return (i4 >> 24) & 255;
    }

    public static F f(Y.d dVar) {
        Y.b bVar;
        Y.e eVarF = dVar.f(1751411826);
        Y.e eVarF2 = dVar.f(1801812339);
        Y.e eVarF3 = dVar.f(1768715124);
        if (eVarF != null && eVarF2 != null && eVarF3 != null) {
            X.s sVar = eVarF.f3022m;
            sVar.M(16);
            if (sVar.m() == 1835299937) {
                X.s sVar2 = eVarF2.f3022m;
                sVar2.M(12);
                int iM = sVar2.m();
                String[] strArr = new String[iM];
                for (int i4 = 0; i4 < iM; i4++) {
                    int iM2 = sVar2.m();
                    sVar2.N(4);
                    strArr[i4] = sVar2.x(iM2 - 8, StandardCharsets.UTF_8);
                }
                X.s sVar3 = eVarF3.f3022m;
                sVar3.M(8);
                ArrayList arrayList = new ArrayList();
                while (sVar3.a() > 8) {
                    int i5 = sVar3.f2799b;
                    int iM3 = sVar3.m();
                    int iM4 = sVar3.m() - 1;
                    if (iM4 < 0 || iM4 >= iM) {
                        A2.j.s("Skipped metadata with unknown key index: ", iM4, "BoxParsers");
                    } else {
                        String str = strArr[iM4];
                        int i6 = i5 + iM3;
                        while (true) {
                            int i7 = sVar3.f2799b;
                            if (i7 >= i6) {
                                bVar = null;
                                break;
                            }
                            int iM5 = sVar3.m();
                            if (sVar3.m() == 1684108385) {
                                int iM6 = sVar3.m();
                                int iM7 = sVar3.m();
                                int i8 = iM5 - 16;
                                byte[] bArr = new byte[i8];
                                sVar3.k(bArr, 0, i8);
                                bVar = new Y.b(str, bArr, iM7, iM6);
                                break;
                            }
                            sVar3.M(i7 + iM5);
                        }
                        if (bVar != null) {
                            arrayList.add(bVar);
                        }
                    }
                    sVar3.M(i5 + iM3);
                }
                if (!arrayList.isEmpty()) {
                    return new F(arrayList);
                }
            }
        }
        return null;
    }

    public static Y.h g(X.s sVar) {
        long jT;
        long jT2;
        sVar.M(8);
        if (e(sVar.m()) == 0) {
            jT = sVar.B();
            jT2 = sVar.B();
        } else {
            jT = sVar.t();
            jT2 = sVar.t();
        }
        return new Y.h(jT, jT2, sVar.B());
    }

    public static Pair h(X.s sVar, int i4, int i5) throws H {
        y yVar;
        Pair pairCreate;
        int i6;
        int i7;
        int i8 = sVar.f2799b;
        while (i8 - i4 < i5) {
            sVar.M(i8);
            int iM = sVar.m();
            AbstractC0392b.e("childAtomSize must be positive", iM > 0);
            if (sVar.m() == 1936289382) {
                int i9 = i8 + 8;
                int i10 = 0;
                int i11 = -1;
                Integer numValueOf = null;
                String strX = null;
                while (i9 - i8 < iM) {
                    sVar.M(i9);
                    int iM2 = sVar.m();
                    int iM3 = sVar.m();
                    if (iM3 == 1718775137) {
                        numValueOf = Integer.valueOf(sVar.m());
                    } else if (iM3 == 1935894637) {
                        sVar.N(4);
                        strX = sVar.x(4, StandardCharsets.UTF_8);
                    } else if (iM3 == 1935894633) {
                        i11 = i9;
                        i10 = iM2;
                    }
                    i9 += iM2;
                }
                byte[] bArr = null;
                if ("cenc".equals(strX) || "cbc1".equals(strX) || "cens".equals(strX) || "cbcs".equals(strX)) {
                    AbstractC0392b.e("frma atom is mandatory", numValueOf != null);
                    AbstractC0392b.e("schi atom is mandatory", i11 != -1);
                    int i12 = i11 + 8;
                    while (true) {
                        if (i12 - i11 >= i10) {
                            yVar = null;
                            break;
                        }
                        sVar.M(i12);
                        int iM4 = sVar.m();
                        if (sVar.m() == 1952804451) {
                            int iE = e(sVar.m());
                            sVar.N(1);
                            if (iE == 0) {
                                sVar.N(1);
                                i7 = 0;
                                i6 = 0;
                            } else {
                                int iZ = sVar.z();
                                i6 = iZ & 15;
                                i7 = (iZ & 240) >> 4;
                            }
                            boolean z4 = sVar.z() == 1;
                            int iZ2 = sVar.z();
                            byte[] bArr2 = new byte[16];
                            sVar.k(bArr2, 0, 16);
                            if (z4 && iZ2 == 0) {
                                int iZ3 = sVar.z();
                                byte[] bArr3 = new byte[iZ3];
                                sVar.k(bArr3, 0, iZ3);
                                bArr = bArr3;
                            }
                            yVar = new y(z4, strX, iZ2, bArr2, i7, i6, bArr);
                            break;
                        }
                        i12 += iM4;
                    }
                    AbstractC0392b.e("tenc atom is mandatory", yVar != null);
                    String str = G.f2730a;
                    pairCreate = Pair.create(numValueOf, yVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i8 += iM;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:371:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:373:0x081c  */
    /* JADX WARN: Code duplicated, block: B:375:0x0822  */
    /* JADX WARN: Code duplicated, block: B:376:0x0831  */
    /* JADX WARN: Code duplicated, block: B:381:0x0853  */
    /* JADX WARN: Code duplicated, block: B:383:0x0861  */
    /* JADX WARN: Code duplicated, block: B:384:0x0870  */
    /* JADX WARN: Code duplicated, block: B:386:0x0876  */
    /* JADX WARN: Code duplicated, block: B:387:0x0885  */
    /* JADX WARN: Code duplicated, block: B:389:0x088b  */
    /* JADX WARN: Code duplicated, block: B:390:0x089b  */
    /* JADX WARN: Code duplicated, block: B:392:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:394:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:398:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:399:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:402:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:405:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:406:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:408:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:413:0x0906  */
    /* JADX WARN: Code duplicated, block: B:416:0x0913 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:420:0x091b  */
    /* JADX WARN: Code duplicated, block: B:423:0x0923  */
    /* JADX WARN: Code duplicated, block: B:426:0x092a  */
    /* JADX WARN: Code duplicated, block: B:428:0x093b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:432:0x0943  */
    /* JADX WARN: Code duplicated, block: B:435:0x094f  */
    /* JADX WARN: Code duplicated, block: B:436:0x0952  */
    /* JADX WARN: Code duplicated, block: B:438:0x0961  */
    /* JADX WARN: Code duplicated, block: B:598:0x08b4 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:371:0x07fc, please report this as an issue */
    public static g i(X.s sVar, i iVar, String str, C0087l c0087l, boolean z4) throws H {
        int i4;
        C0087l c0087l2;
        String str2;
        int i5;
        int i6;
        int i7;
        boolean z5;
        char c5;
        String str3;
        int i8;
        int i9;
        int i10;
        byte[] bArrCopyOfRange;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean zH;
        int i15;
        int i16;
        int i17;
        int i18;
        char c6;
        int i19;
        boolean zH2;
        int i20;
        int i21;
        boolean z6;
        int i22;
        int iG;
        C0082g c0082g;
        int i23;
        int i24;
        C0082g c0082g2;
        int i25;
        int i26;
        C1.l lVar;
        C0087l c0087lA;
        int i27;
        String str4;
        a0 a0VarN;
        long j4;
        X.s sVar2 = sVar;
        i iVar2 = iVar;
        String str5 = str;
        int i28 = iVar2.f1860a;
        sVar2.M(12);
        int iM = sVar2.m();
        g gVar = new g();
        gVar.f1855c = new y[iM];
        boolean z7 = false;
        gVar.f1854b = 0;
        int i29 = 0;
        while (i29 < iM) {
            int i30 = sVar2.f2799b;
            int iM2 = sVar2.m();
            String str6 = "childAtomSize must be positive";
            AbstractC0392b.e("childAtomSize must be positive", iM2 > 0 ? true : z7);
            int iM3 = sVar2.m();
            byte b5 = 3;
            int i31 = 8;
            if (iM3 == 1635148593 || iM3 == 1635148595 || iM3 == 1701733238 || iM3 == 1831958048 || iM3 == 1836070006 || iM3 == 1752589105 || iM3 == 1751479857 || iM3 == 1932670515 || iM3 == 1211250227 || iM3 == 1748121139 || iM3 == 1987063864 || iM3 == 1987063865 || iM3 == 1635135537 || iM3 == 1685479798 || iM3 == 1685479729 || iM3 == 1685481573 || iM3 == 1685481521 || iM3 == 1634760241) {
                int i32 = iVar2.f1862c;
                sVar2.M(i30 + 16);
                sVar2.N(16);
                int iG2 = sVar2.G();
                int iG3 = sVar2.G();
                sVar2.N(50);
                int i33 = sVar2.f2799b;
                i4 = i29;
                if (iM3 == 1701733238) {
                    Pair pairH = h(sVar2, i30, iM2);
                    if (pairH != null) {
                        iM3 = ((Integer) pairH.first).intValue();
                        c0087lA = c0087l == null ? null : c0087l.a(((y) pairH.second).f1975b);
                        ((y[]) gVar.f1855c)[i4] = (y) pairH.second;
                    } else {
                        i30 = i30;
                        c0087lA = c0087l;
                    }
                    sVar2.M(i33);
                    c0087l2 = c0087lA;
                } else {
                    i30 = i30;
                    c0087l2 = c0087l;
                }
                if (iM3 == 1831958048) {
                    str2 = "video/mpeg";
                } else {
                    str2 = iM3 == 1211250227 ? "video/3gpp" : null;
                }
                C0087l c0087l3 = c0087l2;
                i5 = i28;
                i6 = iM;
                int i34 = 8;
                int i35 = 8;
                String str7 = str2;
                float fD = 1.0f;
                int i36 = -1;
                int i37 = -1;
                int iF = -1;
                List listN = null;
                B2.b bVar = null;
                ByteBuffer byteBufferOrder = null;
                String str8 = null;
                boolean z8 = false;
                int i38 = -1;
                int i39 = -1;
                byte[] bArr = null;
                int i40 = -1;
                int i41 = -1;
                Y.a aVarC = null;
                b bVar2 = null;
                d dVar = null;
                int i42 = i33;
                int iG4 = -1;
                while (i42 - i30 < iM2) {
                    sVar2.M(i42);
                    int i43 = sVar2.f2799b;
                    int i44 = i42;
                    int iM4 = sVar2.m();
                    if (iM4 == 0 && sVar2.f2799b - i30 == iM2) {
                        break;
                    }
                    AbstractC0392b.e(str6, iM4 > 0);
                    int iM5 = sVar2.m();
                    int i45 = iM2;
                    if (iM5 == 1635148611) {
                        AbstractC0392b.e(null, str7 == null);
                        sVar2.M(i43 + 8);
                        C0395e c0395eA = C0395e.a(sVar2);
                        listN = c0395eA.f9322a;
                        gVar.f1853a = c0395eA.f9323b;
                        float f3 = !z8 ? c0395eA.f9330k : fD;
                        String str9 = c0395eA.f9331l;
                        int i46 = c0395eA.f9329j;
                        iF = c0395eA.g;
                        int i47 = c0395eA.f9327h;
                        iG4 = c0395eA.f9328i;
                        int i48 = c0395eA.f9325e;
                        i34 = c0395eA.f9326f;
                        i39 = i46;
                        i8 = iM3;
                        i9 = i36;
                        fD = f3;
                        bVar = bVar;
                        str7 = "video/avc";
                        str8 = str9;
                        i37 = i47;
                        i35 = i48;
                    } else {
                        i8 = iM3;
                        if (iM5 == 1752589123) {
                            AbstractC0392b.e(null, str7 == null);
                            sVar2.M(i43 + 8);
                            p104z0.v vVarA = p104z0.v.a(sVar2, false, null);
                            listN = vVarA.f9380a;
                            gVar.f1853a = vVarA.f9381b;
                            float f5 = !z8 ? vVarA.f9389l : fD;
                            int i49 = vVarA.f9390m;
                            int i50 = vVarA.f9382c;
                            String str10 = vVarA.n;
                            int i51 = vVarA.f9388k;
                            if (i51 != -1) {
                                i36 = i51;
                            }
                            int i52 = vVarA.d;
                            int i53 = vVarA.f9383e;
                            iF = vVarA.f9385h;
                            int i54 = vVarA.f9386i;
                            int i55 = vVarA.f9387j;
                            int i56 = vVarA.f9384f;
                            int i57 = vVarA.g;
                            bVar = vVarA.f9391o;
                            i34 = i57;
                            str7 = "video/hevc";
                            fD = f5;
                            i41 = i52;
                            i40 = i53;
                            i37 = i54;
                            iG4 = i55;
                            i35 = i56;
                            i38 = i50;
                            i9 = i36;
                            i39 = i49;
                            str8 = str10;
                        } else {
                            int i58 = i36;
                            if (iM5 == 1818785347) {
                                AbstractC0392b.e("lhvC must follow hvcC atom", "video/hevc".equals(str7));
                                AbstractC0392b.e("must have at least two layers", bVar != null && ((I) bVar.f162l).size() >= 2);
                                sVar2.M(i43 + 8);
                                bVar.getClass();
                                p104z0.v vVarA2 = p104z0.v.a(sVar2, true, bVar);
                                AbstractC0392b.e("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", gVar.f1853a == vVarA2.f9381b);
                                int i59 = vVarA2.f9385h;
                                if (i59 != -1) {
                                    AbstractC0392b.e("colorSpace must be the same for both views", iF == i59);
                                }
                                int i60 = vVarA2.f9386i;
                                if (i60 != -1) {
                                    AbstractC0392b.e("colorRange must be the same for both views", i37 == i60);
                                }
                                int i61 = vVarA2.f9387j;
                                if (i61 != -1) {
                                    AbstractC0392b.e("colorTransfer must be the same for both views", iG4 == i61);
                                }
                                AbstractC0392b.e("bitdepthLuma must be the same for both views", i35 == vVarA2.f9384f);
                                AbstractC0392b.e("bitdepthChroma must be the same for both views", i34 == vVarA2.g);
                                if (listN != null) {
                                    p091v2.F fI = I.i();
                                    fI.c(listN);
                                    fI.c(vVarA2.f9380a);
                                    listN = fI.f();
                                } else {
                                    AbstractC0392b.e("initializationData must be already set from hvcC atom", false);
                                }
                                str8 = vVarA2.n;
                                str7 = "video/mv-hevc";
                                gVar = gVar;
                                bVar = bVar;
                                i31 = i31;
                                i9 = i58;
                                str6 = str6;
                            } else {
                                if (iM5 == 1986361461) {
                                    sVar2.M(i43 + 8);
                                    int i62 = sVar2.f2799b;
                                    C1.l lVar2 = null;
                                    while (i62 - i43 < iM4) {
                                        sVar2.M(i62);
                                        int iM6 = sVar2.m();
                                        AbstractC0392b.e(str6, iM6 > 0);
                                        int i63 = i34;
                                        if (sVar2.m() == 1702454643) {
                                            sVar2.M(i62 + 8);
                                            int i64 = sVar2.f2799b;
                                            while (true) {
                                                if (i64 - i62 >= iM6) {
                                                    lVar = null;
                                                    break;
                                                }
                                                sVar2.M(i64);
                                                int iM7 = sVar2.m();
                                                AbstractC0392b.e(str6, iM7 > 0);
                                                int i65 = i64;
                                                if (sVar2.m() == 1937011305) {
                                                    sVar2.N(4);
                                                    int iZ = sVar2.z();
                                                    boolean z9 = (iZ & 1) == 1;
                                                    boolean z10 = (iZ & 2) == 2;
                                                    boolean z11 = (iZ & 8) == i31;
                                                    f fVar = new f();
                                                    fVar.f1850a = z9;
                                                    fVar.f1851b = z10;
                                                    fVar.f1852c = z11;
                                                    lVar = new C1.l(17, fVar);
                                                    break;
                                                }
                                                i64 = i65 + iM7;
                                                i31 = 8;
                                            }
                                            lVar2 = lVar;
                                        } else {
                                            i35 = i35;
                                            i62 = i62;
                                            iM6 = iM6;
                                        }
                                        i62 += iM6;
                                        i34 = i63;
                                        i35 = i35;
                                        i31 = 8;
                                    }
                                    int i66 = i34;
                                    int i67 = i35;
                                    C1.l lVar3 = lVar2 == null ? null : new C1.l(18, lVar2);
                                    if (lVar3 != null) {
                                        f fVar2 = (f) ((C1.l) lVar3.f215l).f215l;
                                        boolean z12 = fVar2.f1852c;
                                        if (bVar == null || ((I) bVar.f162l).size() < 2) {
                                            i25 = i58;
                                            if (i25 == -1) {
                                                i26 = z12 ? 5 : 4;
                                            } else {
                                                i26 = i25;
                                            }
                                        } else {
                                            AbstractC0392b.e("both eye views must be marked as available", fVar2.f1850a && fVar2.f1851b);
                                            AbstractC0392b.e("for MV-HEVC, eye_views_reversed must be set to false", !z12);
                                            i25 = i58;
                                            i26 = i25;
                                        }
                                    } else {
                                        i25 = i58;
                                        i26 = i25;
                                    }
                                    i9 = i26;
                                    str7 = str7;
                                    i34 = i66;
                                    i35 = i67;
                                } else {
                                    i34 = i34;
                                    i35 = i35;
                                    i9 = i58;
                                    if (iM5 == 1685480259 || iM5 == 1685485123 || iM5 == 1685485379) {
                                        str6 = str6;
                                        str7 = str7;
                                        gVar = gVar;
                                        i10 = i37;
                                        bVar = bVar;
                                        i31 = 8;
                                        aVarC = Y.a.c(sVar2);
                                    } else {
                                        int i68 = 6;
                                        if (iM5 == 1987076931) {
                                            AbstractC0392b.e(null, str7 == null);
                                            String str11 = i8 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                            sVar2.M(i43 + 12);
                                            byte bZ = (byte) sVar2.z();
                                            byte bZ2 = (byte) sVar2.z();
                                            int iZ2 = sVar2.z();
                                            int i69 = iZ2 >> 4;
                                            byte b6 = (byte) ((iZ2 >> 1) & 7);
                                            if (str11.equals("video/x-vnd.on2.vp9")) {
                                                byte[] bArr2 = AbstractC0129d.f2757a;
                                                byte[] bArr3 = new byte[12];
                                                bArr3[0] = 1;
                                                bArr3[1] = 1;
                                                bArr3[2] = bZ;
                                                bArr3[b5] = 2;
                                                bArr3[4] = 1;
                                                bArr3[5] = bZ2;
                                                bArr3[6] = b5;
                                                bArr3[7] = 1;
                                                bArr3[8] = (byte) i69;
                                                bArr3[9] = 4;
                                                bArr3[10] = 1;
                                                bArr3[11] = b6;
                                                listN = I.n(bArr3);
                                            }
                                            boolean z13 = (iZ2 & 1) != 0;
                                            int iZ3 = sVar2.z();
                                            int iZ4 = sVar2.z();
                                            iF = C0082g.f(iZ3);
                                            int i70 = z13 ? 1 : 2;
                                            iG4 = C0082g.g(iZ4);
                                            i9 = i9;
                                            i8 = i8;
                                            i34 = i69;
                                            i35 = i34;
                                            str7 = str11;
                                            i37 = i70;
                                        } else {
                                            int i71 = 7;
                                            int i72 = 11;
                                            if (iM5 == 1635135811) {
                                                int i73 = iM4 - 8;
                                                byte[] bArr4 = new byte[i73];
                                                sVar2.k(bArr4, 0, i73);
                                                listN = I.n(bArr4);
                                                sVar2.M(i43 + 8);
                                                byte[] bArr5 = sVar2.f2798a;
                                                X.r rVar = new X.r(bArr5, bArr5.length);
                                                rVar.q(sVar2.f2799b * 8);
                                                rVar.u(1);
                                                int i74 = rVar.i(b5);
                                                rVar.t(6);
                                                boolean zH3 = rVar.h();
                                                boolean zH4 = rVar.h();
                                                int i75 = -1;
                                                if (i74 == 2 && zH3) {
                                                    int i76 = zH4 ? 12 : 10;
                                                    i13 = zH4 ? 12 : 10;
                                                    i11 = i76;
                                                } else {
                                                    if (i74 <= 2) {
                                                        int i77 = zH3 ? 10 : 8;
                                                        i13 = zH3 ? 10 : 8;
                                                        i11 = i77;
                                                    } else {
                                                        i11 = -1;
                                                        i12 = -1;
                                                    }
                                                    rVar.t(13);
                                                    rVar.s();
                                                    i14 = rVar.i(4);
                                                    if (i14 != 1) {
                                                        AbstractC0126a.j("BoxParsers", "Unsupported obu_type: " + i14);
                                                        c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                    } else if (rVar.h()) {
                                                        AbstractC0126a.j("BoxParsers", "Unsupported obu_extension_flag");
                                                        c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                    } else {
                                                        zH = rVar.h();
                                                        rVar.s();
                                                        if (zH || rVar.i(8) <= 127) {
                                                            i15 = rVar.i(3);
                                                            rVar.s();
                                                            if (rVar.h()) {
                                                                AbstractC0126a.j("BoxParsers", "Unsupported reduced_still_picture_header");
                                                                c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                            } else if (rVar.h()) {
                                                                AbstractC0126a.j("BoxParsers", "Unsupported timing_info_present_flag");
                                                                c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                            } else {
                                                                if (rVar.h()) {
                                                                    AbstractC0126a.j("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                                    c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                                } else {
                                                                    i16 = 5;
                                                                    i17 = rVar.i(5);
                                                                    i18 = 0;
                                                                    while (i18 <= i17) {
                                                                        rVar.t(12);
                                                                        if (rVar.i(i16) > i71) {
                                                                            rVar.s();
                                                                        }
                                                                        i18++;
                                                                        i16 = 5;
                                                                        i71 = 7;
                                                                    }
                                                                    c6 = '\f';
                                                                    int i78 = rVar.i(4);
                                                                    int i79 = rVar.i(4);
                                                                    rVar.t(i78 + 1);
                                                                    rVar.t(i79 + 1);
                                                                    if (rVar.h()) {
                                                                        i19 = 7;
                                                                        rVar.t(7);
                                                                    } else {
                                                                        i19 = 7;
                                                                    }
                                                                    rVar.t(i19);
                                                                    zH2 = rVar.h();
                                                                    if (zH2) {
                                                                        rVar.t(2);
                                                                    }
                                                                    if (rVar.h()) {
                                                                        i20 = 1;
                                                                        i21 = 2;
                                                                    } else {
                                                                        i20 = 1;
                                                                        i21 = rVar.i(1);
                                                                    }
                                                                    if (i21 > 0 && !rVar.h()) {
                                                                        rVar.t(i20);
                                                                    }
                                                                    if (zH2) {
                                                                        rVar.t(3);
                                                                    }
                                                                    rVar.t(3);
                                                                    boolean zH5 = rVar.h();
                                                                    if (i15 == 2 && zH5) {
                                                                        rVar.s();
                                                                    }
                                                                    if (i15 == 1 && rVar.h()) {
                                                                        z6 = true;
                                                                    } else {
                                                                        z6 = false;
                                                                    }
                                                                    if (rVar.h()) {
                                                                        int i80 = rVar.i(8);
                                                                        int i81 = rVar.i(8);
                                                                        int i82 = rVar.i(8);
                                                                        if (z6 && i80 == 1 && i81 == 13 && i82 == 0) {
                                                                            i23 = 1;
                                                                        } else {
                                                                            i23 = rVar.i(1);
                                                                        }
                                                                        int iF2 = C0082g.f(i80);
                                                                        if (i23 == 1) {
                                                                            i24 = 1;
                                                                        } else {
                                                                            i24 = 2;
                                                                        }
                                                                        i22 = iF2;
                                                                        iG = C0082g.g(i81);
                                                                        i75 = i24;
                                                                    } else {
                                                                        i22 = -1;
                                                                        iG = -1;
                                                                    }
                                                                    c0082g = new C0082g(i22, i75, iG, null, i11, i12);
                                                                }
                                                                int i83 = c0082g.f2191e;
                                                                int i84 = c0082g.f2192f;
                                                                iF = c0082g.f2188a;
                                                                i37 = c0082g.f2189b;
                                                                iG4 = c0082g.f2190c;
                                                                str7 = "video/av01";
                                                                i35 = i83;
                                                                str6 = str6;
                                                                gVar = gVar;
                                                                bVar = bVar;
                                                                i31 = 8;
                                                                i9 = i9;
                                                                i34 = i84;
                                                            }
                                                        } else {
                                                            AbstractC0126a.j("BoxParsers", "Excessive obu_size");
                                                            c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                        }
                                                    }
                                                    c0082g = c0082g2;
                                                    c6 = '\f';
                                                    int i85 = c0082g.f2191e;
                                                    int i86 = c0082g.f2192f;
                                                    iF = c0082g.f2188a;
                                                    i37 = c0082g.f2189b;
                                                    iG4 = c0082g.f2190c;
                                                    str7 = "video/av01";
                                                    i35 = i85;
                                                    str6 = str6;
                                                    gVar = gVar;
                                                    bVar = bVar;
                                                    i31 = 8;
                                                    i9 = i9;
                                                    i34 = i86;
                                                }
                                                i12 = i13;
                                                rVar.t(13);
                                                rVar.s();
                                                i14 = rVar.i(4);
                                                if (i14 != 1) {
                                                    AbstractC0126a.j("BoxParsers", "Unsupported obu_type: " + i14);
                                                    c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                } else if (rVar.h()) {
                                                    AbstractC0126a.j("BoxParsers", "Unsupported obu_extension_flag");
                                                    c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                } else {
                                                    zH = rVar.h();
                                                    rVar.s();
                                                    if (zH) {
                                                        i15 = rVar.i(3);
                                                        rVar.s();
                                                        if (rVar.h()) {
                                                            AbstractC0126a.j("BoxParsers", "Unsupported reduced_still_picture_header");
                                                            c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                        } else if (rVar.h()) {
                                                            AbstractC0126a.j("BoxParsers", "Unsupported timing_info_present_flag");
                                                            c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                        } else if (rVar.h()) {
                                                            AbstractC0126a.j("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                            c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                        } else {
                                                            i16 = 5;
                                                            i17 = rVar.i(5);
                                                            i18 = 0;
                                                            while (i18 <= i17) {
                                                                rVar.t(12);
                                                                if (rVar.i(i16) > i71) {
                                                                    rVar.s();
                                                                }
                                                                i18++;
                                                                i16 = 5;
                                                                i71 = 7;
                                                            }
                                                            c6 = '\f';
                                                            int i710 = rVar.i(4);
                                                            int i711 = rVar.i(4);
                                                            rVar.t(i710 + 1);
                                                            rVar.t(i711 + 1);
                                                            if (rVar.h()) {
                                                                i19 = 7;
                                                                rVar.t(7);
                                                            } else {
                                                                i19 = 7;
                                                            }
                                                            rVar.t(i19);
                                                            zH2 = rVar.h();
                                                            if (zH2) {
                                                                rVar.t(2);
                                                            }
                                                            if (rVar.h()) {
                                                                i20 = 1;
                                                                i21 = 2;
                                                            } else {
                                                                i20 = 1;
                                                                i21 = rVar.i(1);
                                                            }
                                                            if (i21 > 0) {
                                                                rVar.t(i20);
                                                            }
                                                            if (zH2) {
                                                                rVar.t(3);
                                                            }
                                                            rVar.t(3);
                                                            boolean zH6 = rVar.h();
                                                            if (i15 == 2) {
                                                                rVar.s();
                                                            }
                                                            if (i15 == 1) {
                                                                z6 = false;
                                                            } else {
                                                                z6 = false;
                                                            }
                                                            if (rVar.h()) {
                                                                int i87 = rVar.i(8);
                                                                int i88 = rVar.i(8);
                                                                int i89 = rVar.i(8);
                                                                if (z6) {
                                                                    i23 = rVar.i(1);
                                                                } else {
                                                                    i23 = rVar.i(1);
                                                                }
                                                                int iF3 = C0082g.f(i87);
                                                                if (i23 == 1) {
                                                                    i24 = 1;
                                                                } else {
                                                                    i24 = 2;
                                                                }
                                                                i22 = iF3;
                                                                iG = C0082g.g(i88);
                                                                i75 = i24;
                                                            } else {
                                                                i22 = -1;
                                                                iG = -1;
                                                            }
                                                            c0082g = new C0082g(i22, i75, iG, null, i11, i12);
                                                        }
                                                    } else {
                                                        i15 = rVar.i(3);
                                                        rVar.s();
                                                        if (rVar.h()) {
                                                            AbstractC0126a.j("BoxParsers", "Unsupported reduced_still_picture_header");
                                                            c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                        } else if (rVar.h()) {
                                                            AbstractC0126a.j("BoxParsers", "Unsupported timing_info_present_flag");
                                                            c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                        } else if (rVar.h()) {
                                                            AbstractC0126a.j("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                            c0082g2 = new C0082g(-1, -1, -1, null, i11, i12);
                                                        } else {
                                                            i16 = 5;
                                                            i17 = rVar.i(5);
                                                            i18 = 0;
                                                            while (i18 <= i17) {
                                                                rVar.t(12);
                                                                if (rVar.i(i16) > i71) {
                                                                    rVar.s();
                                                                }
                                                                i18++;
                                                                i16 = 5;
                                                                i71 = 7;
                                                            }
                                                            c6 = '\f';
                                                            int i712 = rVar.i(4);
                                                            int i713 = rVar.i(4);
                                                            rVar.t(i712 + 1);
                                                            rVar.t(i713 + 1);
                                                            if (rVar.h()) {
                                                                i19 = 7;
                                                                rVar.t(7);
                                                            } else {
                                                                i19 = 7;
                                                            }
                                                            rVar.t(i19);
                                                            zH2 = rVar.h();
                                                            if (zH2) {
                                                                rVar.t(2);
                                                            }
                                                            if (rVar.h()) {
                                                                i20 = 1;
                                                                i21 = 2;
                                                            } else {
                                                                i20 = 1;
                                                                i21 = rVar.i(1);
                                                            }
                                                            if (i21 > 0) {
                                                                rVar.t(i20);
                                                            }
                                                            if (zH2) {
                                                                rVar.t(3);
                                                            }
                                                            rVar.t(3);
                                                            boolean zH7 = rVar.h();
                                                            if (i15 == 2) {
                                                                rVar.s();
                                                            }
                                                            if (i15 == 1) {
                                                                z6 = false;
                                                            } else {
                                                                z6 = false;
                                                            }
                                                            if (rVar.h()) {
                                                                int i810 = rVar.i(8);
                                                                int i811 = rVar.i(8);
                                                                int i812 = rVar.i(8);
                                                                if (z6) {
                                                                    i23 = rVar.i(1);
                                                                } else {
                                                                    i23 = rVar.i(1);
                                                                }
                                                                int iF4 = C0082g.f(i810);
                                                                if (i23 == 1) {
                                                                    i24 = 1;
                                                                } else {
                                                                    i24 = 2;
                                                                }
                                                                i22 = iF4;
                                                                iG = C0082g.g(i811);
                                                                i75 = i24;
                                                            } else {
                                                                i22 = -1;
                                                                iG = -1;
                                                            }
                                                            c0082g = new C0082g(i22, i75, iG, null, i11, i12);
                                                        }
                                                    }
                                                    int i813 = c0082g.f2191e;
                                                    int i814 = c0082g.f2192f;
                                                    iF = c0082g.f2188a;
                                                    i37 = c0082g.f2189b;
                                                    iG4 = c0082g.f2190c;
                                                    str7 = "video/av01";
                                                    i35 = i813;
                                                    str6 = str6;
                                                    gVar = gVar;
                                                    bVar = bVar;
                                                    i31 = 8;
                                                    i9 = i9;
                                                    i34 = i814;
                                                }
                                                c0082g = c0082g2;
                                                c6 = '\f';
                                                int i815 = c0082g.f2191e;
                                                int i816 = c0082g.f2192f;
                                                iF = c0082g.f2188a;
                                                i37 = c0082g.f2189b;
                                                iG4 = c0082g.f2190c;
                                                str7 = "video/av01";
                                                i35 = i815;
                                                str6 = str6;
                                                gVar = gVar;
                                                bVar = bVar;
                                                i31 = 8;
                                                i9 = i9;
                                                i34 = i816;
                                            } else {
                                                if (iM5 == 1668050025) {
                                                    if (byteBufferOrder == null) {
                                                        byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                                    }
                                                    ByteBuffer byteBuffer = byteBufferOrder;
                                                    byteBuffer.position(21);
                                                    byteBuffer.putShort(sVar2.w());
                                                    byteBuffer.putShort(sVar2.w());
                                                    byteBufferOrder = byteBuffer;
                                                } else if (iM5 == 1835295606) {
                                                    if (byteBufferOrder == null) {
                                                        byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                                    }
                                                    ByteBuffer byteBuffer2 = byteBufferOrder;
                                                    short sW = sVar2.w();
                                                    short sW2 = sVar2.w();
                                                    short sW3 = sVar2.w();
                                                    short sW4 = sVar2.w();
                                                    short sW5 = sVar2.w();
                                                    short sW6 = sVar2.w();
                                                    int i90 = i37;
                                                    short sW7 = sVar2.w();
                                                    short sW8 = sVar2.w();
                                                    long jB = sVar2.B();
                                                    long jB2 = sVar2.B();
                                                    byteBuffer2.position(1);
                                                    byteBuffer2.putShort(sW5);
                                                    byteBuffer2.putShort(sW6);
                                                    byteBuffer2.putShort(sW);
                                                    byteBuffer2.putShort(sW2);
                                                    byteBuffer2.putShort(sW3);
                                                    byteBuffer2.putShort(sW4);
                                                    byteBuffer2.putShort(sW7);
                                                    byteBuffer2.putShort(sW8);
                                                    byteBuffer2.putShort((short) (jB / 10000));
                                                    byteBuffer2.putShort((short) (jB2 / 10000));
                                                    byteBufferOrder = byteBuffer2;
                                                    i37 = i90;
                                                } else {
                                                    str6 = str6;
                                                    str7 = str7;
                                                    gVar = gVar;
                                                    i10 = i37;
                                                    bVar = bVar;
                                                    if (iM5 == 1681012275) {
                                                        AbstractC0392b.e(null, str7 == null);
                                                        i9 = i9;
                                                        str7 = "video/3gpp";
                                                        i34 = i34;
                                                        i35 = i35;
                                                        i37 = i10;
                                                    } else if (iM5 == 1702061171) {
                                                        AbstractC0392b.e(null, str7 == null);
                                                        d dVarC = c(i43, sVar2);
                                                        String str12 = (String) dVarC.f1849m;
                                                        byte[] bArr6 = (byte[]) dVarC.n;
                                                        if (bArr6 != null) {
                                                            listN = I.n(bArr6);
                                                        }
                                                        dVar = dVarC;
                                                        str7 = str12;
                                                        i35 = i35;
                                                        i37 = i10;
                                                        i31 = 8;
                                                        i9 = i9;
                                                        i34 = i34;
                                                    } else {
                                                        if (iM5 == 1651798644) {
                                                            sVar2.M(i43 + 8);
                                                            sVar2.N(4);
                                                            i9 = i9;
                                                            bVar2 = new b(sVar2.B(), sVar2.B());
                                                        } else if (iM5 == 1885434736) {
                                                            sVar2.M(i43 + 8);
                                                            i9 = i9;
                                                            fD = sVar2.D() / sVar2.D();
                                                            i34 = i34;
                                                            i35 = i35;
                                                            i37 = i10;
                                                            i31 = 8;
                                                            z8 = true;
                                                        } else if (iM5 == 1937126244) {
                                                            int i91 = i43 + 8;
                                                            while (true) {
                                                                if (i91 - i43 >= iM4) {
                                                                    bArrCopyOfRange = null;
                                                                    break;
                                                                }
                                                                sVar2.M(i91);
                                                                int iM8 = sVar2.m();
                                                                if (sVar2.m() == 1886547818) {
                                                                    bArrCopyOfRange = Arrays.copyOfRange(sVar2.f2798a, i91, iM8 + i91);
                                                                    break;
                                                                }
                                                                i91 += iM8;
                                                            }
                                                            i9 = i9;
                                                            bArr = bArrCopyOfRange;
                                                        } else if (iM5 == 1936995172) {
                                                            int iZ5 = sVar2.z();
                                                            sVar2.N(3);
                                                            if (iZ5 == 0) {
                                                                int iZ6 = sVar2.z();
                                                                if (iZ6 == 0) {
                                                                    i9 = 0;
                                                                } else if (iZ6 == 1) {
                                                                    i9 = 1;
                                                                } else if (iZ6 == 2) {
                                                                    i9 = 2;
                                                                } else if (iZ6 == 3) {
                                                                    i9 = 3;
                                                                }
                                                            }
                                                            i9 = i9;
                                                        } else if (iM5 == 1634760259) {
                                                            int i92 = iM4 - 12;
                                                            byte[] bArr7 = new byte[i92];
                                                            sVar2.M(i43 + 12);
                                                            sVar2.k(bArr7, 0, i92);
                                                            byte[] bArr8 = AbstractC0129d.f2757a;
                                                            p000a.a.g(i92, "Invalid APV CSD length: %s", i92 >= 17);
                                                            byte b7 = bArr7[0];
                                                            p000a.a.g(b7, "Invalid APV CSD version: %s", b7 == 1);
                                                            byte b8 = bArr7[5];
                                                            byte b9 = bArr7[6];
                                                            byte b10 = bArr7[7];
                                                            String str13 = G.f2730a;
                                                            Locale locale = Locale.US;
                                                            str8 = "apv1.apvf" + ((int) b8) + ".apvl" + ((int) b9) + ".apvb" + ((int) b10);
                                                            listN = I.n(bArr7);
                                                            X.s sVar3 = new X.s(bArr7);
                                                            X.r rVar2 = new X.r(bArr7, i92);
                                                            i31 = 8;
                                                            rVar2.q(sVar3.f2799b * 8);
                                                            rVar2.u(1);
                                                            int i93 = rVar2.i(8);
                                                            int i94 = 0;
                                                            int i95 = -1;
                                                            int i96 = -1;
                                                            int i97 = -1;
                                                            int i98 = -1;
                                                            int i99 = -1;
                                                            while (i94 < i93) {
                                                                rVar2.u(1);
                                                                int i100 = rVar2.i(8);
                                                                int iG5 = i99;
                                                                int i101 = i98;
                                                                int i102 = i97;
                                                                int i103 = i96;
                                                                int i104 = i95;
                                                                int i105 = 0;
                                                                while (i105 < i100) {
                                                                    rVar2.t(i68);
                                                                    boolean zH8 = rVar2.h();
                                                                    rVar2.s();
                                                                    rVar2.u(i72);
                                                                    rVar2.t(4);
                                                                    i103 = rVar2.i(4) + 8;
                                                                    rVar2.u(1);
                                                                    if (zH8) {
                                                                        int i106 = rVar2.i(8);
                                                                        int i107 = rVar2.i(8);
                                                                        rVar2.u(1);
                                                                        boolean zH9 = rVar2.h();
                                                                        int iF5 = C0082g.f(i106);
                                                                        int i108 = zH9 ? 1 : 2;
                                                                        iG5 = C0082g.g(i107);
                                                                        i102 = i108;
                                                                        i101 = iF5;
                                                                    }
                                                                    i105++;
                                                                    i104 = i103;
                                                                    i68 = 6;
                                                                    i72 = 11;
                                                                }
                                                                i94++;
                                                                i95 = i104;
                                                                i96 = i103;
                                                                i97 = i102;
                                                                i98 = i101;
                                                                i99 = iG5;
                                                                i68 = 6;
                                                                i72 = 11;
                                                            }
                                                            str7 = "video/apv";
                                                            i35 = i96;
                                                            i37 = i97;
                                                            iF = i98;
                                                            iG4 = i99;
                                                            i9 = i9;
                                                            i34 = i95;
                                                        } else {
                                                            i31 = 8;
                                                            if (iM5 == 1668246642 && iF == -1 && iG4 == -1) {
                                                                int iM9 = sVar2.m();
                                                                if (iM9 == 1852009592 || iM9 == 1852009571) {
                                                                    int iG6 = sVar2.G();
                                                                    int iG7 = sVar2.G();
                                                                    sVar2.N(2);
                                                                    boolean z14 = iM4 == 19 && (sVar2.z() & 128) != 0;
                                                                    iF = C0082g.f(iG6);
                                                                    i37 = z14 ? 1 : 2;
                                                                    iG4 = C0082g.g(iG7);
                                                                    i9 = i9;
                                                                    i34 = i34;
                                                                    i35 = i35;
                                                                } else {
                                                                    AbstractC0126a.s("BoxParsers", "Unsupported color type: " + Y.f.c(iM9));
                                                                }
                                                            }
                                                        }
                                                        i34 = i34;
                                                        i35 = i35;
                                                        i37 = i10;
                                                    }
                                                    i31 = 8;
                                                }
                                                i31 = 8;
                                            }
                                        }
                                    }
                                    i34 = i34;
                                    i35 = i35;
                                    i37 = i10;
                                }
                                i31 = 8;
                            }
                        }
                        i42 = i44 + iM4;
                        i36 = i9;
                        i31 = i31;
                        iM2 = i45;
                        iM3 = i8;
                        str6 = str6;
                        str7 = str7;
                        bVar = bVar;
                        gVar = gVar;
                        b5 = 3;
                    }
                    i42 = i44 + iM4;
                    i36 = i9;
                    i31 = i31;
                    iM2 = i45;
                    iM3 = i8;
                    str6 = str6;
                    str7 = str7;
                    bVar = bVar;
                    gVar = gVar;
                    b5 = 3;
                }
                int i109 = i34;
                int i110 = i35;
                i7 = iM2;
                int i111 = i36;
                String str14 = str7;
                g gVar2 = gVar;
                int i112 = i37;
                z5 = false;
                c5 = '\f';
                if (aVarC != null) {
                    str3 = aVarC.f3015b;
                    str14 = "video/dolby-vision";
                } else {
                    str3 = str8;
                }
                if (str14 == null) {
                    str5 = str;
                    gVar = gVar2;
                } else {
                    C0090o c0090o = new C0090o();
                    c0090o.f2220a = Integer.toString(i5);
                    c0090o.f2230m = U.G.n(str14);
                    c0090o.f2227j = str3;
                    c0090o.f2236t = iG2;
                    c0090o.u = iG3;
                    c0090o.f2237v = i41;
                    c0090o.f2238w = i40;
                    c0090o.f2239z = fD;
                    c0090o.y = i32;
                    c0090o.f2207A = bArr;
                    c0090o.f2208B = i111;
                    c0090o.f2232p = listN;
                    c0090o.f2231o = i39;
                    c0090o.f2210D = i38;
                    c0090o.f2233q = c0087l3;
                    str5 = str;
                    c0090o.d = str5;
                    c0090o.f2209C = new C0082g(iF, i112, iG4, byteBufferOrder != null ? byteBufferOrder.array() : null, i110, i109);
                    b bVar3 = bVar2;
                    if (bVar3 != null) {
                        c0090o.f2225h = p095w1.g.m(bVar3.f1838a);
                        c0090o.f2226i = p095w1.g.m(bVar3.f1839b);
                    } else {
                        d dVar2 = dVar;
                        if (dVar2 != null) {
                            c0090o.f2225h = p095w1.g.m(dVar2.f1847k);
                            c0090o.f2226i = p095w1.g.m(dVar2.f1848l);
                        }
                    }
                    gVar = gVar2;
                    gVar.d = new C0091p(c0090o);
                }
            } else {
                if (iM3 == 1836069985 || iM3 == 1701733217 || iM3 == 1633889587 || iM3 == 1700998451 || iM3 == 1633889588 || iM3 == 1835823201 || iM3 == 1685353315 || iM3 == 1685353317 || iM3 == 1685353320 || iM3 == 1685353324 || iM3 == 1685353336 || iM3 == 1935764850 || iM3 == 1935767394 || iM3 == 1819304813 || iM3 == 1936684916 || iM3 == 1953984371 || iM3 == 778924082 || iM3 == 778924083 || iM3 == 1835557169 || iM3 == 1835560241 || iM3 == 1634492771 || iM3 == 1634492791 || iM3 == 1970037111 || iM3 == 1332770163 || iM3 == 1716281667 || iM3 == 1767992678 || iM3 == 1768973165 || iM3 == 1718641517) {
                    sVar2 = sVar;
                    i30 = i30;
                    b(sVar2, iM3, i30, iM2, iVar2.f1860a, str5, z4, c0087l, gVar, i29);
                    str5 = str;
                } else if (iM3 == 1414810956 || iM3 == 1954034535 || iM3 == 2004251764 || iM3 == 1937010800 || iM3 == 1664495672 || iM3 == 1836070003) {
                    sVar2.M(i30 + 16);
                    String str15 = "application/ttml+xml";
                    long j5 = Long.MAX_VALUE;
                    if (iM3 != 1414810956) {
                        if (iM3 == 1954034535) {
                            int i113 = iM2 - 16;
                            byte[] bArr9 = new byte[i113];
                            sVar2.k(bArr9, 0, i113);
                            a0VarN = I.n(bArr9);
                            str15 = "application/x-quicktime-tx3g";
                            i27 = i30;
                        } else {
                            if (iM3 == 2004251764) {
                                str15 = "application/x-mp4-vtt";
                            } else if (iM3 == 1937010800) {
                                j5 = 0;
                            } else if (iM3 == 1664495672) {
                                gVar.f1854b = 1;
                                str15 = "application/x-mp4-cea-608";
                            } else {
                                if (iM3 != 1836070003) {
                                    throw new IllegalStateException();
                                }
                                int i114 = sVar2.f2799b;
                                sVar2.N(4);
                                if (sVar2.m() == 1702061171) {
                                    byte[] bArr10 = (byte[]) c(i114, sVar2).n;
                                    if (bArr10 == null || bArr10.length != 64) {
                                        i27 = i30;
                                    } else {
                                        int i115 = iVar2.d;
                                        int i116 = iVar2.f1863e;
                                        p000a.a.u(bArr10.length == 64);
                                        ArrayList arrayList = new ArrayList(16);
                                        int i117 = 0;
                                        while (i117 < bArr10.length - 3) {
                                            byte[] bArr11 = bArr10;
                                            int iH = p095w1.g.h(bArr10[i117], bArr10[i117 + 1], bArr10[i117 + 2], bArr11[i117 + 3]);
                                            int i118 = (iH >> 16) & 255;
                                            int i119 = ((iH >> 8) & 255) - 128;
                                            int i120 = (iH & 255) - 128;
                                            arrayList.add(String.format("%06x", Integer.valueOf(G.j(((i120 * 17790) / MetricsBatchProcessor.MAX_QUEUE_SIZE) + i118, 0, 255) | (G.j((i118 - ((i120 * 3455) / MetricsBatchProcessor.MAX_QUEUE_SIZE)) - ((i119 * 7169) / MetricsBatchProcessor.MAX_QUEUE_SIZE), 0, 255) << 8) | (G.j(((i119 * 14075) / MetricsBatchProcessor.MAX_QUEUE_SIZE) + i118, 0, 255) << 16))));
                                            i117 += 4;
                                            bArr10 = bArr11;
                                            i30 = i30;
                                        }
                                        i27 = i30;
                                        String str16 = "size: " + i115 + "x" + i116 + "\npalette: " + new Y.a(", ").b(arrayList) + "\n";
                                        String str17 = G.f2730a;
                                        a0VarN = I.n(str16.getBytes(StandardCharsets.UTF_8));
                                        str4 = "application/vobsub";
                                    }
                                } else {
                                    i27 = i30;
                                    str4 = null;
                                    a0VarN = null;
                                }
                                str15 = str4;
                            }
                            i27 = i30;
                            j4 = j5;
                            a0VarN = null;
                            if (str15 != null) {
                                C0090o c0090o2 = new C0090o();
                                c0090o2.f2220a = Integer.toString(i28);
                                c0090o2.f2230m = U.G.n(str15);
                                c0090o2.d = str5;
                                c0090o2.f2234r = j4;
                                c0090o2.f2232p = a0VarN;
                                gVar.d = new C0091p(c0090o2);
                            }
                        }
                        j4 = Long.MAX_VALUE;
                        if (str15 != null) {
                            C0090o c0090o3 = new C0090o();
                            c0090o3.f2220a = Integer.toString(i28);
                            c0090o3.f2230m = U.G.n(str15);
                            c0090o3.d = str5;
                            c0090o3.f2234r = j4;
                            c0090o3.f2232p = a0VarN;
                            gVar.d = new C0091p(c0090o3);
                        }
                    } else {
                        i27 = i30;
                        j4 = j5;
                        a0VarN = null;
                        if (str15 != null) {
                            C0090o c0090o4 = new C0090o();
                            c0090o4.f2220a = Integer.toString(i28);
                            c0090o4.f2230m = U.G.n(str15);
                            c0090o4.d = str5;
                            c0090o4.f2234r = j4;
                            c0090o4.f2232p = a0VarN;
                            gVar.d = new C0091p(c0090o4);
                        }
                    }
                    z5 = false;
                    c5 = '\f';
                    sVar2 = sVar;
                    i7 = iM2;
                    i4 = i29;
                    i5 = i28;
                    i6 = iM;
                    i30 = i27;
                } else if (iM3 == 1835365492) {
                    sVar2.M(i30 + 16);
                    if (iM3 == 1835365492) {
                        sVar2.u();
                        String strU = sVar2.u();
                        if (strU != null) {
                            C0090o c0090o5 = new C0090o();
                            c0090o5.f2220a = Integer.toString(i28);
                            c0090o5.f2230m = U.G.n(strU);
                            gVar.d = new C0091p(c0090o5);
                        }
                    }
                } else if (iM3 == 1667329389) {
                    C0090o c0090o6 = new C0090o();
                    c0090o6.f2220a = Integer.toString(i28);
                    c0090o6.f2230m = U.G.n("application/x-camera-motion");
                    gVar.d = new C0091p(c0090o6);
                }
                i30 = i30;
                i7 = iM2;
                i4 = i29;
                i5 = i28;
                i6 = iM;
                z5 = false;
                c5 = '\f';
            }
            sVar2.M(i30 + i7);
            i29 = i4 + 1;
            iVar2 = iVar;
            z7 = z5;
            i28 = i5;
            iM = i6;
        }
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:102:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f4 A[EDGE_INSN: B:106:0x01f4->B:105:0x01f1 BREAK  A[LOOP:18: B:96:0x01d4->B:107:0x0200]] */
    /* JADX WARN: Code duplicated, block: B:107:0x0200 A[LOOP:18: B:96:0x01d4->B:107:0x0200, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x022d  */
    /* JADX WARN: Code duplicated, block: B:121:0x024b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0255  */
    /* JADX WARN: Code duplicated, block: B:148:0x02de  */
    /* JADX WARN: Code duplicated, block: B:152:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:154:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:157:0x0309  */
    /* JADX WARN: Code duplicated, block: B:159:0x031d  */
    /* JADX WARN: Code duplicated, block: B:214:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:217:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:218:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:220:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:223:0x04c4 A[LOOP:1: B:221:0x04be->B:223:0x04c4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:226:0x04d7 A[LOOP:2: B:225:0x04d5->B:226:0x04d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:229:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:231:0x050c A[LOOP:4: B:230:0x050a->B:231:0x050c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:235:0x054f  */
    /* JADX WARN: Code duplicated, block: B:237:0x0553  */
    /* JADX WARN: Code duplicated, block: B:239:0x0557  */
    /* JADX WARN: Code duplicated, block: B:241:0x055b  */
    /* JADX WARN: Code duplicated, block: B:244:0x056c  */
    /* JADX WARN: Code duplicated, block: B:246:0x056f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0572  */
    /* JADX WARN: Code duplicated, block: B:250:0x0578  */
    /* JADX WARN: Code duplicated, block: B:251:0x057b  */
    /* JADX WARN: Code duplicated, block: B:254:0x0581  */
    /* JADX WARN: Code duplicated, block: B:255:0x0584  */
    /* JADX WARN: Code duplicated, block: B:258:0x058a  */
    /* JADX WARN: Code duplicated, block: B:259:0x058d  */
    /* JADX WARN: Code duplicated, block: B:262:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:264:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:266:0x05b8 A[LOOP:14: B:263:0x05b0->B:266:0x05b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:271:0x05d6 A[EDGE_INSN: B:271:0x05d6->B:303:0x068d BREAK  A[LOOP:13: B:261:0x05ac->B:301:0x066e]] */
    /* JADX WARN: Code duplicated, block: B:272:0x05f0 A[EDGE_INSN: B:272:0x05f0->B:303:0x068d BREAK  A[LOOP:13: B:261:0x05ac->B:301:0x066e]] */
    /* JADX WARN: Code duplicated, block: B:273:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:275:0x05fe A[ADDED_TO_REGION, LOOP:15: B:275:0x05fe->B:277:0x0602, LOOP_START, PHI: r3 r23 r24
      0x05fe: PHI (r3v21 int) = (r3v19 int), (r3v22 int) binds: [B:274:0x05fc, B:277:0x0602] A[DONT_GENERATE, DONT_INLINE]
      0x05fe: PHI (r23v11 int) = (r23v8 int), (r23v13 int) binds: [B:274:0x05fc, B:277:0x0602] A[DONT_GENERATE, DONT_INLINE]
      0x05fe: PHI (r24v8 int) = (r24v4 int), (r24v9 int) binds: [B:274:0x05fc, B:277:0x0602] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:281:0x061c  */
    /* JADX WARN: Code duplicated, block: B:283:0x061f  */
    /* JADX WARN: Code duplicated, block: B:285:0x062d  */
    /* JADX WARN: Code duplicated, block: B:286:0x062f  */
    /* JADX WARN: Code duplicated, block: B:289:0x0634  */
    /* JADX WARN: Code duplicated, block: B:290:0x0640  */
    /* JADX WARN: Code duplicated, block: B:295:0x064b  */
    /* JADX WARN: Code duplicated, block: B:296:0x0657  */
    /* JADX WARN: Code duplicated, block: B:305:0x0692 A[DONT_INVERT, LOOP:16: B:305:0x0692->B:309:0x069c, LOOP_START, PHI: r24
      0x0692: PHI (r24v5 int) = (r24v4 int), (r24v6 int) binds: [B:304:0x0690, B:309:0x069c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:306:0x0694  */
    /* JADX WARN: Code duplicated, block: B:309:0x069c A[LOOP:16: B:305:0x0692->B:309:0x069c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:310:0x06a2 A[EDGE_INSN: B:310:0x06a2->B:311:0x06a3 BREAK  A[LOOP:16: B:305:0x0692->B:309:0x069c]] */
    /* JADX WARN: Code duplicated, block: B:317:0x06af  */
    /* JADX WARN: Code duplicated, block: B:319:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:320:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:325:0x070d  */
    /* JADX WARN: Code duplicated, block: B:332:0x074f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:333:0x0751  */
    /* JADX WARN: Code duplicated, block: B:336:0x0763  */
    /* JADX WARN: Code duplicated, block: B:338:0x0769  */
    /* JADX WARN: Code duplicated, block: B:344:0x078a  */
    /* JADX WARN: Code duplicated, block: B:347:0x0791  */
    /* JADX WARN: Code duplicated, block: B:349:0x0797  */
    /* JADX WARN: Code duplicated, block: B:353:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:382:0x0874  */
    /* JADX WARN: Code duplicated, block: B:385:0x0880  */
    /* JADX WARN: Code duplicated, block: B:394:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:395:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:399:0x08e1  */
    /* JADX WARN: Code duplicated, block: B:401:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:404:0x0916  */
    /* JADX WARN: Code duplicated, block: B:406:0x091c  */
    /* JADX WARN: Code duplicated, block: B:407:0x091e  */
    /* JADX WARN: Code duplicated, block: B:414:0x0932  */
    /* JADX WARN: Code duplicated, block: B:420:0x0945  */
    /* JADX WARN: Code duplicated, block: B:425:0x0953  */
    /* JADX WARN: Code duplicated, block: B:430:0x0969  */
    /* JADX WARN: Code duplicated, block: B:431:0x096b  */
    /* JADX WARN: Code duplicated, block: B:433:0x0973  */
    /* JADX WARN: Code duplicated, block: B:437:0x0991  */
    /* JADX WARN: Code duplicated, block: B:438:0x0993  */
    /* JADX WARN: Code duplicated, block: B:441:0x0999  */
    /* JADX WARN: Code duplicated, block: B:442:0x099c  */
    /* JADX WARN: Code duplicated, block: B:444:0x099f  */
    /* JADX WARN: Code duplicated, block: B:445:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:447:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:449:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:450:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:452:0x09af  */
    /* JADX WARN: Code duplicated, block: B:453:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:457:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:459:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:462:0x09df  */
    /* JADX WARN: Code duplicated, block: B:464:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:467:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:471:0x0a18 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:479:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:499:0x079a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:505:0x0928 A[EDGE_INSN: B:505:0x0928->B:411:0x0928 BREAK  A[LOOP:8: B:402:0x0913->B:410:0x0925], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x0925 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x093f A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:510:0x0960 A[ADDED_TO_REGION, EDGE_INSN: B:510:0x0960->B:428:0x0960 BREAK  A[LOOP:10: B:423:0x094d->B:427:0x0959], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:515:0x0a29 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:518:0x067f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:519:0x05cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:524:0x05c9 A[EDGE_INSN: B:524:0x05c9->B:267:0x05c9 BREAK  A[LOOP:14: B:263:0x05b0->B:266:0x05b8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:527:0x06a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:528:0x069a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:531:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:532:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:535:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x016a  */
    /* JADX WARN: Code duplicated, block: B:81:0x016d  */
    /* JADX WARN: Code duplicated, block: B:84:0x017b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0183  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d6  */
    public static ArrayList j(Y.d dVar, p104z0.u uVar, long j4, C0087l c0087l, boolean z4, boolean z5, p087u2.d dVar2, boolean z6) {
        int i4;
        int i5;
        long j5;
        long jU;
        long jB;
        ArrayList arrayList;
        int i6;
        i iVar;
        long j6;
        long j7;
        long j8;
        long jU2;
        X.s sVar;
        int iE;
        int i7;
        long jB2;
        int i8;
        int i9;
        int i10;
        long j9;
        char[] cArr;
        int i11;
        String str;
        Y.e eVarF;
        g gVarI;
        long[] jArr;
        long[] jArr2;
        C0091p c0091p;
        int i12;
        C0091p c0091p2;
        x xVar;
        Y.c cVar;
        F f3;
        F f5;
        Y.d dVarE;
        Pair pairCreate;
        char c5;
        long jF;
        long j10;
        e aVar;
        boolean z7;
        int iD;
        int iD2;
        int iD3;
        int iA;
        X.s sVar2;
        boolean z8;
        ArrayList arrayList2;
        boolean z9;
        long[] jArrCopyOf;
        int[] iArr;
        e eVar;
        long[] jArr3;
        int[] iArr2;
        int i13;
        int i14;
        int i15;
        long j11;
        long j12;
        long j13;
        int i16;
        int iM;
        int i17;
        int iD4;
        int iM2;
        int iD5;
        int iD6;
        X.s sVar3;
        int i18;
        int i19;
        long[] jArr4;
        int[] iArrCopyOf;
        int[] iArr3;
        int i20;
        int i21;
        long j14;
        boolean z10;
        String str2;
        int i22;
        long[] jArr5;
        int i23;
        long j15;
        boolean zA;
        int i24;
        int iC;
        int[] iArr4;
        int i25;
        long[] jArr6;
        int i26;
        int i27;
        int[] iArr5;
        long[] jArr7;
        int[] iArr6;
        long j16;
        int i28;
        long j17;
        C0091p c0091p3;
        long[] jArr8;
        long[] jArr9;
        long jU3;
        int[] iArrO;
        long[] jArr10;
        ArrayList arrayList3;
        long j18;
        long[] jArr11;
        int i29;
        boolean z11;
        int[] iArr7;
        int[] iArr8;
        ArrayList arrayList4;
        int i30;
        int i31;
        int i32;
        boolean z12;
        int[] iArr9;
        long[] jArr12;
        boolean z13;
        boolean z14;
        long[] jArr13;
        int[] iArr10;
        int[] iArr11;
        ArrayList arrayList5;
        long[] jArr14;
        int i33;
        boolean z15;
        int i34;
        long j19;
        C0091p c0091p4;
        A a4;
        long j20;
        int i35;
        boolean z16;
        int i36;
        int i37;
        int i38;
        long jU4;
        int[] iArr12;
        int i39;
        long j21;
        int[] iArr13;
        long jU5;
        int iB;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        boolean z17;
        int i45;
        A a5;
        long j22;
        int i46;
        long jU6;
        long jU7;
        int i47;
        long[] jArr15;
        int[] iArr14;
        long j23;
        int i48;
        int i49;
        int iG;
        long[] jArr16;
        int i50;
        int i51;
        int i52;
        int i53;
        int i54;
        long j24;
        int iMax;
        int i55;
        int i56;
        Y.d dVar3 = dVar;
        ArrayList arrayList6 = new ArrayList();
        int i57 = 0;
        for (ArrayList arrayList7 = dVar3.f3021o; i57 < arrayList7.size(); arrayList7 = arrayList) {
            Y.d dVar4 = (Y.d) arrayList7.get(i57);
            if (dVar4.f3024l != 1953653099) {
                arrayList = arrayList7;
                arrayList6 = arrayList6;
                i5 = i57;
            } else {
                Y.e eVarF2 = dVar3.f(1836476516);
                eVarF2.getClass();
                Y.d dVarE2 = dVar4.e(1835297121);
                dVarE2.getClass();
                Y.e eVarF3 = dVarE2.f(1751411826);
                eVarF3.getClass();
                X.s sVar4 = eVarF3.f3022m;
                sVar4.M(16);
                int iM3 = sVar4.m();
                if (iM3 == 1936684398) {
                    i4 = 1;
                } else if (iM3 == 1986618469) {
                    i4 = 2;
                } else if (iM3 == 1952807028 || iM3 == 1935832172 || iM3 == 1937072756 || iM3 == 1668047728 || iM3 == 1937072752) {
                    i4 = 3;
                } else {
                    i4 = iM3 == 1835365473 ? 5 : -1;
                }
                int i58 = 1;
                i5 = i57;
                if (i4 == -1) {
                    arrayList = arrayList7;
                    xVar = null;
                    j5 = 0;
                } else {
                    j5 = 0;
                    Y.e eVarF4 = dVar4.f(1953196132);
                    eVarF4.getClass();
                    X.s sVar5 = eVarF4.f3022m;
                    sVar5.M(8);
                    int iE2 = e(sVar5.m());
                    sVar5.N(iE2 != 0 ? 16 : 8);
                    int iM4 = sVar5.m();
                    sVar5.N(4);
                    int i59 = sVar5.f2799b;
                    int i60 = iE2 == 0 ? 4 : 8;
                    int i61 = 0;
                    while (true) {
                        jU = -9223372036854775807L;
                        if (i61 >= i60) {
                            sVar5.N(i60);
                        } else {
                            if (sVar5.f2798a[i59 + i61] != -1) {
                                jB = iE2 == 0 ? sVar5.B() : sVar5.F();
                                if (jB != 0) {
                                    break;
                                }
                                break;
                            }
                            i61++;
                        }
                        jB = -9223372036854775807L;
                        break;
                    }
                    sVar5.N(10);
                    int iG2 = sVar5.G();
                    sVar5.N(4);
                    int iM5 = sVar5.m();
                    int iM6 = sVar5.m();
                    sVar5.N(4);
                    int iM7 = sVar5.m();
                    int iM8 = sVar5.m();
                    if (iM5 == 0 && iM6 == 65536) {
                        arrayList = arrayList7;
                        if ((iM7 == -65536 || iM7 == 65536) && iM8 == 0) {
                            i6 = 90;
                        }
                        sVar5.N(16);
                        short sW = sVar5.w();
                        sVar5.N(2);
                        short sW2 = sVar5.w();
                        iVar = new i();
                        iVar.f1860a = iM4;
                        iVar.f1861b = iG2;
                        iVar.f1862c = i6;
                        iVar.d = sW;
                        iVar.f1863e = sW2;
                        if (j4 == -9223372036854775807L) {
                            j6 = jB;
                        } else {
                            j6 = j4;
                        }
                        j7 = g(eVarF2.f3022m).f3029c;
                        if (j6 == -9223372036854775807L) {
                            j8 = j7;
                            jU2 = -9223372036854775807L;
                        } else {
                            String str3 = G.f2730a;
                            j8 = j7;
                            jU2 = G.U(j6, 1000000L, j8, RoundingMode.DOWN);
                        }
                        Y.d dVarE3 = dVarE2.e(1835626086);
                        dVarE3.getClass();
                        Y.d dVarE4 = dVarE3.e(1937007212);
                        dVarE4.getClass();
                        Y.e eVarF5 = dVarE2.f(1835296868);
                        eVarF5.getClass();
                        sVar = eVarF5.f3022m;
                        sVar.M(8);
                        iE = e(sVar.m());
                        if (iE == 0) {
                            i7 = 8;
                        } else {
                            i7 = 16;
                        }
                        sVar.N(i7);
                        jB2 = sVar.B();
                        i8 = sVar.f2799b;
                        if (iE == 0) {
                            i9 = 4;
                        } else {
                            i9 = 8;
                        }
                        i10 = 0;
                        while (true) {
                            if (i10 < i9) {
                                sVar.N(i9);
                                break;
                            }
                            if (sVar.f2798a[i8 + i10] != -1) {
                                if (iE == 0) {
                                    jF = sVar.B();
                                } else {
                                    jF = sVar.F();
                                }
                                j10 = jF;
                                if (j10 != 0) {
                                    break;
                                }
                                String str4 = G.f2730a;
                                jU = G.U(j10, 1000000L, jB2, RoundingMode.DOWN);
                                break;
                            }
                            i10++;
                        }
                        j9 = jU;
                        int iG3 = sVar.G();
                        cArr = new char[]{(char) (((iG3 >> 10) & 31) + 96), (char) (((iG3 >> 5) & 31) + 96), (char) ((iG3 & 31) + 96)};
                        i11 = 0;
                        while (true) {
                            if (i11 < 3) {
                                str = new String(cArr);
                                break;
                            }
                            c5 = cArr[i11];
                            if (c5 >= 'a' || c5 > 'z') {
                                str = null;
                                break;
                            }
                            i11++;
                        }
                        eVarF = dVarE4.f(1937011556);
                        if (eVarF == null) {
                            AbstractC0126a.s("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                        } else {
                            gVarI = i(eVarF.f3022m, iVar, str, c0087l, z5);
                            if (!z4 || (dVarE = dVar4.e(1701082227)) == null) {
                                jArr = null;
                                jArr2 = null;
                            } else {
                                Y.e eVarF6 = dVarE.f(1701606260);
                                if (eVarF6 == null) {
                                    pairCreate = null;
                                } else {
                                    X.s sVar6 = eVarF6.f3022m;
                                    sVar6.M(8);
                                    int iE3 = e(sVar6.m());
                                    int iD7 = sVar6.D();
                                    long[] jArr17 = new long[iD7];
                                    long[] jArr18 = new long[iD7];
                                    int i62 = 0;
                                    while (i62 < iD7) {
                                        int i63 = i58;
                                        jArr17[i62] = iE3 == i63 ? sVar6.F() : sVar6.B();
                                        jArr18[i62] = iE3 == i63 ? sVar6.t() : sVar6.m();
                                        if (sVar6.w() != 1) {
                                            throw new IllegalArgumentException("Unsupported media rate.");
                                        }
                                        sVar6.N(2);
                                        i62++;
                                        i58 = 1;
                                    }
                                    pairCreate = Pair.create(jArr17, jArr18);
                                }
                                if (pairCreate != null) {
                                    long[] jArr19 = (long[]) pairCreate.first;
                                    jArr2 = (long[]) pairCreate.second;
                                    jArr = jArr19;
                                } else {
                                    jArr = null;
                                    jArr2 = null;
                                }
                            }
                            c0091p = (C0091p) gVarI.d;
                            if (c0091p == null) {
                                i12 = iVar.f1861b;
                                if (i12 != 0) {
                                    cVar = new Y.c(i12);
                                    C0090o c0090oA = c0091p.a();
                                    f3 = ((C0091p) gVarI.d).f2264l;
                                    if (f3 != null) {
                                        f5 = f3.a(cVar);
                                    } else {
                                        f5 = new F(cVar);
                                    }
                                    c0090oA.f2228k = f5;
                                    c0091p2 = new C0091p(c0090oA);
                                } else {
                                    c0091p2 = c0091p;
                                }
                                xVar = new x(iVar.f1860a, i4, jB2, j8, jU2, j9, c0091p2, gVarI.f1854b, (y[]) gVarI.f1855c, gVarI.f1853a, jArr, jArr2);
                            }
                        }
                        xVar = null;
                    } else {
                        arrayList = arrayList7;
                    }
                    i6 = (iM5 == 0 && iM6 == -65536 && (iM7 == 65536 || iM7 == -65536) && iM8 == 0) ? 270 : ((iM5 == -65536 || iM5 == 65536) && iM6 == 0 && iM7 == 0 && iM8 == -65536) ? 180 : 0;
                    sVar5.N(16);
                    short sW3 = sVar5.w();
                    sVar5.N(2);
                    short sW4 = sVar5.w();
                    iVar = new i();
                    iVar.f1860a = iM4;
                    iVar.f1861b = iG2;
                    iVar.f1862c = i6;
                    iVar.d = sW3;
                    iVar.f1863e = sW4;
                    if (j4 == -9223372036854775807L) {
                        j6 = jB;
                    } else {
                        j6 = j4;
                    }
                    j7 = g(eVarF2.f3022m).f3029c;
                    if (j6 == -9223372036854775807L) {
                        j8 = j7;
                        jU2 = -9223372036854775807L;
                    } else {
                        String str5 = G.f2730a;
                        j8 = j7;
                        jU2 = G.U(j6, 1000000L, j8, RoundingMode.DOWN);
                    }
                    Y.d dVarE5 = dVarE2.e(1835626086);
                    dVarE5.getClass();
                    Y.d dVarE6 = dVarE5.e(1937007212);
                    dVarE6.getClass();
                    Y.e eVarF7 = dVarE2.f(1835296868);
                    eVarF7.getClass();
                    sVar = eVarF7.f3022m;
                    sVar.M(8);
                    iE = e(sVar.m());
                    if (iE == 0) {
                        i7 = 8;
                    } else {
                        i7 = 16;
                    }
                    sVar.N(i7);
                    jB2 = sVar.B();
                    i8 = sVar.f2799b;
                    if (iE == 0) {
                        i9 = 4;
                    } else {
                        i9 = 8;
                    }
                    i10 = 0;
                    while (true) {
                        if (i10 < i9) {
                            sVar.N(i9);
                            break;
                        }
                        if (sVar.f2798a[i8 + i10] != -1) {
                            if (iE == 0) {
                                jF = sVar.B();
                            } else {
                                jF = sVar.F();
                            }
                            j10 = jF;
                            if (j10 != 0) {
                                break;
                            }
                            String str6 = G.f2730a;
                            jU = G.U(j10, 1000000L, jB2, RoundingMode.DOWN);
                            break;
                        }
                        i10++;
                    }
                    j9 = jU;
                    int iG4 = sVar.G();
                    cArr = new char[]{(char) (((iG4 >> 10) & 31) + 96), (char) (((iG4 >> 5) & 31) + 96), (char) ((iG4 & 31) + 96)};
                    i11 = 0;
                    while (true) {
                        if (i11 < 3) {
                            c5 = cArr[i11];
                            if (c5 >= 'a') {
                            }
                            str = null;
                            break;
                        }
                        str = new String(cArr);
                        break;
                        i11++;
                    }
                    eVarF = dVarE6.f(1937011556);
                    if (eVarF == null) {
                        AbstractC0126a.s("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                    } else {
                        gVarI = i(eVarF.f3022m, iVar, str, c0087l, z5);
                        if (z4) {
                            jArr = null;
                            jArr2 = null;
                        } else {
                            jArr = null;
                            jArr2 = null;
                        }
                        c0091p = (C0091p) gVarI.d;
                        if (c0091p == null) {
                            i12 = iVar.f1861b;
                            if (i12 != 0) {
                                cVar = new Y.c(i12);
                                C0090o c0090oA2 = c0091p.a();
                                f3 = ((C0091p) gVarI.d).f2264l;
                                if (f3 != null) {
                                    f5 = f3.a(cVar);
                                } else {
                                    f5 = new F(cVar);
                                }
                                c0090oA2.f2228k = f5;
                                c0091p2 = new C0091p(c0090oA2);
                            } else {
                                c0091p2 = c0091p;
                            }
                            xVar = new x(iVar.f1860a, i4, jB2, j8, jU2, j9, c0091p2, gVarI.f1854b, (y[]) gVarI.f1855c, gVarI.f1853a, jArr, jArr2);
                        }
                    }
                    xVar = null;
                }
                x xVarA = (x) dVar2.apply(xVar);
                if (xVarA == null) {
                    arrayList6 = arrayList6;
                } else {
                    C0091p c0091p5 = xVarA.g;
                    Y.d dVarE7 = dVar4.e(1835297121);
                    dVarE7.getClass();
                    Y.d dVarE8 = dVarE7.e(1835626086);
                    dVarE8.getClass();
                    Y.d dVarE9 = dVarE8.e(1937007212);
                    dVarE9.getClass();
                    Y.e eVarF8 = dVarE9.f(1937011578);
                    if (eVarF8 != null) {
                        aVar = new G1.a(eVarF8, c0091p5);
                    } else {
                        Y.e eVarF9 = dVarE9.f(1937013298);
                        if (eVarF9 == null) {
                            throw H.a(null, "Track has no sample table size information");
                        }
                        h hVar = new h();
                        X.s sVar7 = eVarF9.f3022m;
                        hVar.f1859e = sVar7;
                        sVar7.M(12);
                        hVar.f1857b = sVar7.D() & 255;
                        hVar.f1856a = sVar7.D();
                        aVar = hVar;
                    }
                    int iB2 = aVar.b();
                    if (iB2 == 0) {
                        a4 = new A(xVarA, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
                    } else {
                        if (xVarA.f1965b == 2) {
                            long j25 = xVarA.f1968f;
                            if (j25 > j5) {
                                C0090o c0090oA3 = c0091p5.a();
                                c0090oA3.x = iB2 / (j25 / 1000000.0f);
                                xVarA = xVarA.a(new C0091p(c0090oA3));
                            }
                        }
                        C0091p c0091p6 = xVarA.g;
                        Y.e eVarF10 = dVarE9.f(1937007471);
                        if (eVarF10 == null) {
                            eVarF10 = dVarE9.f(1668232756);
                            eVarF10.getClass();
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        X.s sVar8 = eVarF10.f3022m;
                        Y.e eVarF11 = dVarE9.f(1937011555);
                        eVarF11.getClass();
                        X.s sVar9 = eVarF11.f3022m;
                        Y.e eVarF12 = dVarE9.f(1937011827);
                        eVarF12.getClass();
                        X.s sVar10 = eVarF12.f3022m;
                        Y.e eVarF13 = dVarE9.f(1937011571);
                        X.s sVar11 = eVarF13 != null ? eVarF13.f3022m : null;
                        Y.e eVarF14 = dVarE9.f(1668576371);
                        X.s sVar12 = eVarF14 != null ? eVarF14.f3022m : null;
                        c cVar2 = new c(sVar9, sVar8, z7);
                        sVar10.M(12);
                        int iD8 = sVar10.D() - 1;
                        int iD9 = sVar10.D();
                        int iD10 = sVar10.D();
                        if (sVar12 != null) {
                            sVar12.M(12);
                            iD = sVar12.D();
                        } else {
                            iD = 0;
                        }
                        if (sVar11 != null) {
                            sVar11.M(12);
                            iD2 = sVar11.D();
                            if (iD2 > 0) {
                                iD3 = sVar11.D() - 1;
                            } else {
                                sVar11 = null;
                            }
                            iA = aVar.a();
                            sVar2 = sVar12;
                            String str7 = c0091p6.n;
                            if (iA == -1 && (("audio/raw".equals(str7) || "audio/g711-mlaw".equals(str7) || "audio/g711-alaw".equals(str7)) && iD8 == 0 && iD == 0 && iD2 == 0)) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            arrayList2 = new ArrayList();
                            if (sVar11 == null) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (z8) {
                                i47 = cVar2.f1840a;
                                jArr15 = new long[i47];
                                iArr14 = new int[i47];
                                while (cVar2.a()) {
                                    int i64 = cVar2.f1841b;
                                    jArr15[i64] = cVar2.d;
                                    iArr14[i64] = cVar2.f1842c;
                                }
                                j23 = iD10;
                                i48 = 8192 / iA;
                                iG = 0;
                                for (i49 = 0; i49 < i47; i49++) {
                                    iG += G.g(iArr14[i49], i48);
                                }
                                jArr16 = new long[iG];
                                iArr3 = new int[iG];
                                jArr4 = new long[iG];
                                iArrCopyOf = new int[iG];
                                i50 = 0;
                                i51 = 0;
                                i52 = 0;
                                i53 = 0;
                                i54 = 0;
                                while (i50 < i47) {
                                    int i65 = iArr14[i50];
                                    j24 = jArr15[i50];
                                    int i66 = i54;
                                    int i67 = i50;
                                    iMax = i53;
                                    i55 = i66;
                                    int i68 = i47;
                                    i56 = i65;
                                    while (i56 > 0) {
                                        int iMin = Math.min(i48, i56);
                                        jArr16[i55] = j24;
                                        int i69 = i56;
                                        int i70 = iA * iMin;
                                        iArr3[i55] = i70;
                                        iMax = Math.max(iMax, i70);
                                        long j26 = j23;
                                        jArr4[i55] = j26 * ((long) i51);
                                        iArrCopyOf[i55] = 1;
                                        j24 += (long) iArr3[i55];
                                        i51 += iMin;
                                        i55++;
                                        i52 += i70;
                                        i56 = i69 - iMin;
                                        j23 = j26;
                                    }
                                    int i71 = i67 + 1;
                                    i54 = i55;
                                    i53 = iMax;
                                    i50 = i71;
                                    i47 = i68;
                                }
                                j14 = ((long) i51) * j23;
                                j15 = i52;
                                if (z6) {
                                    jArr16 = new long[0];
                                }
                                if (z6) {
                                    iArr3 = new int[0];
                                }
                                if (z6) {
                                    jArr4 = new long[0];
                                }
                                if (z6) {
                                    iArrCopyOf = new int[0];
                                }
                                jArr5 = jArr16;
                                i23 = iG;
                                i22 = i53;
                            } else {
                                if (z6) {
                                    jArrCopyOf = new long[0];
                                } else {
                                    jArrCopyOf = new long[iB2];
                                }
                                int i72 = iD2;
                                if (z6) {
                                    iArr = new int[0];
                                } else {
                                    iArr = new int[iB2];
                                }
                                eVar = aVar;
                                if (z6) {
                                    jArr3 = new long[0];
                                } else {
                                    jArr3 = new long[iB2];
                                }
                                if (z6) {
                                    iArr2 = new int[0];
                                } else {
                                    iArr2 = new int[iB2];
                                }
                                i13 = iD;
                                i14 = i72;
                                i15 = iD8;
                                j11 = j5;
                                j12 = j11;
                                j13 = j12;
                                i16 = 0;
                                iM = 0;
                                i17 = 0;
                                iD4 = 0;
                                iM2 = iD10;
                                iD5 = iD9;
                                iD6 = iD3;
                                sVar3 = sVar11;
                                i18 = 0;
                                while (true) {
                                    if (i18 < iB2) {
                                        i19 = i14;
                                        jArr4 = jArr3;
                                        iArrCopyOf = iArr2;
                                        iArr3 = iArr;
                                        i20 = iM;
                                        i21 = i17;
                                        break;
                                    }
                                    zA = true;
                                    while (i17 == 0) {
                                        zA = cVar2.a();
                                        if (zA) {
                                            break;
                                        }
                                        j13 = cVar2.d;
                                        i17 = cVar2.f1842c;
                                        i14 = i14;
                                        iM = iM;
                                    }
                                    i24 = iM;
                                    i19 = i14;
                                    if (!zA) {
                                        AbstractC0126a.s("BoxParsers", "Unexpected end of chunk data");
                                        if (z6) {
                                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i18);
                                            int[] iArrCopyOf2 = Arrays.copyOf(iArr, i18);
                                            long[] jArrCopyOf2 = Arrays.copyOf(jArr3, i18);
                                            iArr3 = iArrCopyOf2;
                                            iArrCopyOf = Arrays.copyOf(iArr2, i18);
                                            iB2 = i18;
                                            i21 = i17;
                                            jArr4 = jArrCopyOf2;
                                            i20 = i24;
                                            break;
                                        }
                                        iArr3 = iArr;
                                        iArrCopyOf = iArr2;
                                        iB2 = i18;
                                        i21 = i17;
                                        i20 = i24;
                                        jArr4 = jArr3;
                                        break;
                                    }
                                    iM = i24;
                                    if (sVar2 != null) {
                                        while (iD4 == 0 && i13 > 0) {
                                            iD4 = sVar2.D();
                                            iM = sVar2.m();
                                            i13--;
                                        }
                                        iD4--;
                                    }
                                    iC = eVar.c();
                                    int i73 = iB2;
                                    iArr4 = iArr;
                                    long j27 = iC;
                                    j12 += j27;
                                    if (iC > i16) {
                                        i16 = iC;
                                    }
                                    if (z6) {
                                        i25 = i16;
                                        jArr6 = jArrCopyOf;
                                    } else {
                                        jArrCopyOf[i18] = j13;
                                        iArr4[i18] = iC;
                                        i25 = i16;
                                        jArr6 = jArrCopyOf;
                                        jArr3[i18] = j11 + ((long) iM);
                                        if (sVar3 == null) {
                                            i27 = 1;
                                        } else {
                                            i27 = 0;
                                        }
                                        iArr2[i18] = i27;
                                        if (i18 == iD6) {
                                            iArr2[i18] = 1;
                                            arrayList2.add(Integer.valueOf(i18));
                                        }
                                    }
                                    if (sVar3 != null && i18 == iD6) {
                                        i26 = i19 - 1;
                                        if (i26 > 0) {
                                            i19 = i26;
                                            iD6 = sVar3.D() - 1;
                                        } else {
                                            i19 = i26;
                                        }
                                    }
                                    j11 += (long) iM2;
                                    iD5--;
                                    if (iD5 != 0 && i15 > 0) {
                                        i15--;
                                        iD5 = sVar10.D();
                                        iM2 = sVar10.m();
                                    }
                                    j13 += j27;
                                    i17--;
                                    i18++;
                                    jArrCopyOf = jArr6;
                                    iB2 = i73;
                                    i14 = i19;
                                    i16 = i25;
                                    iArr = iArr4;
                                }
                                j14 = j11 + ((long) i20);
                                if (sVar2 != null) {
                                    z10 = true;
                                    break;
                                }
                                while (true) {
                                    if (i13 > 0) {
                                        z10 = true;
                                        break;
                                    }
                                    if (sVar2.D() != 0) {
                                        z10 = false;
                                        break;
                                    }
                                    sVar2.m();
                                    i13--;
                                }
                                if (i19 == 0 || iD5 != 0 || i21 != 0 || i15 != 0 || iD4 != 0 || !z10) {
                                    StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                    sb.append(xVarA.f1964a);
                                    sb.append(": remainingSynchronizationSamples ");
                                    sb.append(i19);
                                    sb.append(", remainingSamplesAtTimestampDelta ");
                                    sb.append(iD5);
                                    sb.append(", remainingSamplesInChunk ");
                                    sb.append(i21);
                                    sb.append(", remainingTimestampDeltaChanges ");
                                    sb.append(i15);
                                    sb.append(", remainingSamplesAtTimestampOffset ");
                                    sb.append(iD4);
                                    if (z10) {
                                        str2 = "";
                                    } else {
                                        str2 = ", ctts invalid";
                                    }
                                    sb.append(str2);
                                    AbstractC0126a.s("BoxParsers", sb.toString());
                                }
                                i22 = i16;
                                jArr5 = jArrCopyOf;
                                i23 = iB2;
                                j15 = j12;
                            }
                            iArr5 = iArr3;
                            jArr7 = jArr4;
                            iArr6 = iArrCopyOf;
                            j16 = xVarA.f1968f;
                            if (j16 > j5) {
                                jU7 = G.U(j15 * 8, 1000000L, j16, RoundingMode.HALF_DOWN);
                                if (jU7 > j5 && jU7 < 2147483647L) {
                                    C0090o c0090oA4 = c0091p6.a();
                                    c0090oA4.f2225h = (int) jU7;
                                    xVarA = xVarA.a(new C0091p(c0090oA4));
                                }
                            }
                            i28 = xVarA.f1965b;
                            j17 = xVarA.f1966c;
                            c0091p3 = xVarA.g;
                            jArr8 = xVarA.f1971j;
                            jArr9 = xVarA.f1970i;
                            RoundingMode roundingMode = RoundingMode.DOWN;
                            jU3 = G.U(j14, 1000000L, j17, roundingMode);
                            iArrO = p095w1.g.o(arrayList2);
                            if (jArr9 == null) {
                                if (!z6) {
                                    G.T(jArr7, j17);
                                }
                                a5 = new A(xVarA, jArr5, iArr5, i22, jArr7, iArr6, iArrO, z9, jU3, i23);
                            } else if (z6) {
                                jArr8.getClass();
                                if (jArr9.length == 1 || jArr9[0] != j5) {
                                    j22 = j5;
                                    for (i46 = 0; i46 < jArr9.length; i46++) {
                                        if (jArr8[i46] != -1) {
                                            j22 += jArr9[i46];
                                        }
                                    }
                                    jU6 = G.U(j22, 1000000L, xVarA.d, RoundingMode.DOWN);
                                } else {
                                    jU6 = G.U(j14 - jArr8[0], 1000000L, xVarA.f1966c, roundingMode);
                                }
                                a5 = new A(xVarA, jArr5, iArr5, i22, jArr7, iArr6, iArrO, z9, jU6, i23);
                            } else {
                                jArr10 = jArr8;
                                if (jArr9.length == 1 || i28 != 1 || jArr7.length < 2) {
                                    arrayList3 = arrayList2;
                                    j18 = -1;
                                } else {
                                    jArr10.getClass();
                                    long j28 = jArr10[0];
                                    j18 = -1;
                                    arrayList3 = arrayList2;
                                    long jU8 = j28 + G.U(jArr9[0], xVarA.f1966c, xVarA.d, roundingMode);
                                    int length = jArr7.length - 1;
                                    if (jArr7[0] <= j28 && j28 < jArr7[G.j(4, 0, length)] && jArr7[G.j(jArr7.length + (-4), 0, length)] < jU8 && jU8 <= 2 + j14) {
                                        long jMax = Math.max(j5, j14 - jU8);
                                        long jU9 = G.U(j28 - jArr7[0], c0091p3.f2246G, xVarA.f1966c, roundingMode);
                                        j14 = j14;
                                        long jU10 = G.U(jMax, c0091p3.f2246G, xVarA.f1966c, roundingMode);
                                        if (!(jU9 == j5 && jU10 == j5) && jU9 <= 2147483647L && jU10 <= 2147483647L) {
                                            uVar.f9378a = (int) jU9;
                                            uVar.f9379b = (int) jU10;
                                            G.T(jArr7, j17);
                                            a5 = new A(xVarA, jArr5, iArr5, i22, jArr7, iArr6, iArrO, z9, G.U(jArr9[0], 1000000L, xVarA.d, roundingMode), i23);
                                        } else {
                                            if (jArr9.length == 1 || jArr9[0] != 0) {
                                                jArr11 = jArr5;
                                                i29 = i23;
                                                if (i28 == 1) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                iArr7 = new int[jArr9.length];
                                                iArr8 = new int[jArr9.length];
                                                jArr10.getClass();
                                                arrayList4 = arrayList3;
                                                i30 = 0;
                                                i31 = 0;
                                                i32 = 0;
                                                z12 = false;
                                                while (i32 < jArr9.length) {
                                                    iArr12 = iArr8;
                                                    i39 = i32;
                                                    j21 = jArr10[i39];
                                                    if (j21 != j18) {
                                                        boolean z18 = z12;
                                                        jU5 = G.U(jArr9[i39], xVarA.f1966c, xVarA.d, RoundingMode.DOWN) + j21;
                                                        iArr13 = iArr12;
                                                        iArr7[i39] = G.f(jArr7, j21, true);
                                                        iB = G.b(jArr7, jU5, z11) - 1;
                                                        i41 = 0;
                                                        for (i40 = r5; i40 < jArr7.length; i40++) {
                                                            if (jArr7[i40] < jU5) {
                                                                i41++;
                                                                if (i41 > c0091p3.f2267p) {
                                                                    break;
                                                                }
                                                            } else {
                                                                iB = i40;
                                                            }
                                                        }
                                                        iArr13[i39] = iB + 1;
                                                        i42 = iArr7[i39];
                                                        while (true) {
                                                            i43 = iArr7[i39];
                                                            if (i43 > 0 || (iArr6[i43] & 1) != 0) {
                                                                break;
                                                                break;
                                                            }
                                                            iArr7[i39] = i43 - 1;
                                                        }
                                                        if (i43 == 0 && (iArr6[0] & 1) == 0) {
                                                            iArr7[i39] = i42;
                                                            while (true) {
                                                                i45 = iArr7[i39];
                                                                if (i45 >= iArr13[i39] || (iArr6[i45] & 1) != 0) {
                                                                    break;
                                                                }
                                                                iArr7[i39] = i45 + 1;
                                                            }
                                                        }
                                                        int i74 = iArr13[i39];
                                                        i44 = iArr7[i39];
                                                        int i75 = (i74 - i44) + i30;
                                                        if (i31 != i44) {
                                                            z17 = true;
                                                        } else {
                                                            z17 = false;
                                                        }
                                                        z12 = z18 | z17;
                                                        i31 = i74;
                                                        i30 = i75;
                                                    } else {
                                                        iArr13 = iArr12;
                                                    }
                                                    i32 = i39 + 1;
                                                    jArr10 = jArr10;
                                                    iArr8 = iArr13;
                                                    z11 = z11;
                                                }
                                                iArr9 = iArr8;
                                                jArr12 = jArr10;
                                                boolean z19 = z12;
                                                if (i30 != i29) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                                z14 = z19 | z13;
                                                if (z14) {
                                                    jArr13 = new long[i30];
                                                } else {
                                                    jArr13 = jArr11;
                                                }
                                                if (z14) {
                                                    iArr10 = new int[i30];
                                                } else {
                                                    iArr10 = iArr5;
                                                }
                                                if (z14) {
                                                    i22 = 0;
                                                }
                                                if (z14) {
                                                    iArr11 = new int[i30];
                                                } else {
                                                    iArr11 = iArr6;
                                                }
                                                if (z14) {
                                                    arrayList5 = new ArrayList();
                                                } else {
                                                    arrayList5 = arrayList4;
                                                }
                                                jArr14 = new long[i30];
                                                i33 = 0;
                                                z15 = false;
                                                i34 = 0;
                                                j19 = 0;
                                                while (i33 < jArr9.length) {
                                                    j20 = jArr12[i33];
                                                    i35 = iArr7[i33];
                                                    z16 = z14;
                                                    i36 = iArr9[i33];
                                                    C0091p c0091p7 = c0091p3;
                                                    if (z16) {
                                                        int i76 = i36 - i35;
                                                        System.arraycopy(jArr11, i35, jArr13, i34, i76);
                                                        System.arraycopy(iArr5, i35, iArr10, i34, i76);
                                                        System.arraycopy(iArr6, i35, iArr11, i34, i76);
                                                    }
                                                    i37 = i22;
                                                    while (i35 < i36) {
                                                        i38 = i35;
                                                        int i77 = i36;
                                                        long j29 = xVarA.d;
                                                        RoundingMode roundingMode2 = RoundingMode.DOWN;
                                                        long jU11 = G.U(j19, 1000000L, j29, roundingMode2);
                                                        jU4 = G.U(jArr7[i38] - j20, 1000000L, xVarA.f1966c, roundingMode2);
                                                        if (jU4 < 0) {
                                                            z15 = true;
                                                        }
                                                        jArr14[i34] = jU11 + jU4;
                                                        if (z16 && iArr10[i34] > i37) {
                                                            i37 = iArr5[i38];
                                                        }
                                                        if (!z16 && !z9 && (iArr11[i34] & 1) != 0) {
                                                            arrayList5.add(Integer.valueOf(i34));
                                                        }
                                                        i34++;
                                                        i35 = i38 + 1;
                                                        i36 = i77;
                                                    }
                                                    j19 += jArr9[i33];
                                                    i33++;
                                                    i22 = i37;
                                                    z14 = z16;
                                                    c0091p3 = c0091p7;
                                                }
                                                c0091p4 = c0091p3;
                                                long jU12 = G.U(j19, 1000000L, xVarA.d, RoundingMode.DOWN);
                                                if (z15) {
                                                    C0090o c0090oA5 = c0091p4.a();
                                                    c0090oA5.f2235s = true;
                                                    xVarA = xVarA.a(new C0091p(c0090oA5));
                                                }
                                                a4 = new A(xVarA, jArr13, iArr10, i22, jArr14, iArr11, p095w1.g.o(arrayList5), z9, jU12, jArr13.length);
                                                arrayList6 = arrayList6;
                                            } else {
                                                jArr10.getClass();
                                                long j30 = jArr10[0];
                                                for (int i78 = 0; i78 < jArr7.length; i78++) {
                                                    jArr7[i78] = G.U(jArr7[i78] - j30, 1000000L, xVarA.f1966c, RoundingMode.DOWN);
                                                }
                                                a5 = new A(xVarA, jArr5, iArr5, i22, jArr7, iArr6, iArrO, z9, G.U(j14 - j30, 1000000L, xVarA.f1966c, RoundingMode.DOWN), i23);
                                            }
                                            arrayList6.add(a4);
                                        }
                                    }
                                }
                                if (jArr9.length == 1) {
                                }
                                jArr11 = jArr5;
                                i29 = i23;
                                if (i28 == 1) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                iArr7 = new int[jArr9.length];
                                iArr8 = new int[jArr9.length];
                                jArr10.getClass();
                                arrayList4 = arrayList3;
                                i30 = 0;
                                i31 = 0;
                                i32 = 0;
                                z12 = false;
                                while (i32 < jArr9.length) {
                                    iArr12 = iArr8;
                                    i39 = i32;
                                    j21 = jArr10[i39];
                                    if (j21 != j18) {
                                        boolean z110 = z12;
                                        jU5 = G.U(jArr9[i39], xVarA.f1966c, xVarA.d, RoundingMode.DOWN) + j21;
                                        iArr13 = iArr12;
                                        iArr7[i39] = G.f(jArr7, j21, true);
                                        iB = G.b(jArr7, jU5, z11) - 1;
                                        i41 = 0;
                                        while (i40 < jArr7.length) {
                                            if (jArr7[i40] < jU5) {
                                                i41++;
                                                if (i41 > c0091p3.f2267p) {
                                                    break;
                                                    break;
                                                }
                                            } else {
                                                iB = i40;
                                            }
                                        }
                                        iArr13[i39] = iB + 1;
                                        i42 = iArr7[i39];
                                        while (true) {
                                            i43 = iArr7[i39];
                                            if (i43 > 0) {
                                                break;
                                            }
                                            iArr7[i39] = i43 - 1;
                                        }
                                        if (i43 == 0) {
                                            iArr7[i39] = i42;
                                            while (true) {
                                                i45 = iArr7[i39];
                                                if (i45 >= iArr13[i39]) {
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr7[i39] = i45 + 1;
                                            }
                                        }
                                        int i79 = iArr13[i39];
                                        i44 = iArr7[i39];
                                        int i710 = (i79 - i44) + i30;
                                        if (i31 != i44) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                        z12 = z110 | z17;
                                        i31 = i79;
                                        i30 = i710;
                                    } else {
                                        iArr13 = iArr12;
                                    }
                                    i32 = i39 + 1;
                                    jArr10 = jArr10;
                                    iArr8 = iArr13;
                                    z11 = z11;
                                }
                                iArr9 = iArr8;
                                jArr12 = jArr10;
                                boolean z111 = z12;
                                if (i30 != i29) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                z14 = z111 | z13;
                                if (z14) {
                                    jArr13 = new long[i30];
                                } else {
                                    jArr13 = jArr11;
                                }
                                if (z14) {
                                    iArr10 = new int[i30];
                                } else {
                                    iArr10 = iArr5;
                                }
                                if (z14) {
                                    i22 = 0;
                                }
                                if (z14) {
                                    iArr11 = new int[i30];
                                } else {
                                    iArr11 = iArr6;
                                }
                                if (z14) {
                                    arrayList5 = new ArrayList();
                                } else {
                                    arrayList5 = arrayList4;
                                }
                                jArr14 = new long[i30];
                                i33 = 0;
                                z15 = false;
                                i34 = 0;
                                j19 = 0;
                                while (i33 < jArr9.length) {
                                    j20 = jArr12[i33];
                                    i35 = iArr7[i33];
                                    z16 = z14;
                                    i36 = iArr9[i33];
                                    C0091p c0091p8 = c0091p3;
                                    if (z16) {
                                        int i711 = i36 - i35;
                                        System.arraycopy(jArr11, i35, jArr13, i34, i711);
                                        System.arraycopy(iArr5, i35, iArr10, i34, i711);
                                        System.arraycopy(iArr6, i35, iArr11, i34, i711);
                                    }
                                    i37 = i22;
                                    while (i35 < i36) {
                                        i38 = i35;
                                        int i712 = i36;
                                        long j210 = xVarA.d;
                                        RoundingMode roundingMode3 = RoundingMode.DOWN;
                                        long jU13 = G.U(j19, 1000000L, j210, roundingMode3);
                                        jU4 = G.U(jArr7[i38] - j20, 1000000L, xVarA.f1966c, roundingMode3);
                                        if (jU4 < 0) {
                                            z15 = true;
                                        }
                                        jArr14[i34] = jU13 + jU4;
                                        if (z16) {
                                            i37 = iArr5[i38];
                                        }
                                        if (!z16) {
                                        }
                                        i34++;
                                        i35 = i38 + 1;
                                        i36 = i712;
                                    }
                                    j19 += jArr9[i33];
                                    i33++;
                                    i22 = i37;
                                    z14 = z16;
                                    c0091p3 = c0091p8;
                                }
                                c0091p4 = c0091p3;
                                long jU14 = G.U(j19, 1000000L, xVarA.d, RoundingMode.DOWN);
                                if (z15) {
                                    C0090o c0090oA6 = c0091p4.a();
                                    c0090oA6.f2235s = true;
                                    xVarA = xVarA.a(new C0091p(c0090oA6));
                                }
                                a4 = new A(xVarA, jArr13, iArr10, i22, jArr14, iArr11, p095w1.g.o(arrayList5), z9, jU14, jArr13.length);
                                arrayList6 = arrayList6;
                                arrayList6.add(a4);
                            }
                            a4 = a5;
                        } else {
                            iD2 = 0;
                        }
                        iD3 = -1;
                        iA = aVar.a();
                        sVar2 = sVar12;
                        String str8 = c0091p6.n;
                        if (iA == -1) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        arrayList2 = new ArrayList();
                        if (sVar11 == null) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z8) {
                            i47 = cVar2.f1840a;
                            jArr15 = new long[i47];
                            iArr14 = new int[i47];
                            while (cVar2.a()) {
                                int i610 = cVar2.f1841b;
                                jArr15[i610] = cVar2.d;
                                iArr14[i610] = cVar2.f1842c;
                            }
                            j23 = iD10;
                            i48 = 8192 / iA;
                            iG = 0;
                            while (i49 < i47) {
                                iG += G.g(iArr14[i49], i48);
                            }
                            jArr16 = new long[iG];
                            iArr3 = new int[iG];
                            jArr4 = new long[iG];
                            iArrCopyOf = new int[iG];
                            i50 = 0;
                            i51 = 0;
                            i52 = 0;
                            i53 = 0;
                            i54 = 0;
                            while (i50 < i47) {
                                int i611 = iArr14[i50];
                                j24 = jArr15[i50];
                                int i612 = i54;
                                int i613 = i50;
                                iMax = i53;
                                i55 = i612;
                                int i614 = i47;
                                i56 = i611;
                                while (i56 > 0) {
                                    int iMin2 = Math.min(i48, i56);
                                    jArr16[i55] = j24;
                                    int i615 = i56;
                                    int i713 = iA * iMin2;
                                    iArr3[i55] = i713;
                                    iMax = Math.max(iMax, i713);
                                    long j211 = j23;
                                    jArr4[i55] = j211 * ((long) i51);
                                    iArrCopyOf[i55] = 1;
                                    j24 += (long) iArr3[i55];
                                    i51 += iMin2;
                                    i55++;
                                    i52 += i713;
                                    i56 = i615 - iMin2;
                                    j23 = j211;
                                }
                                int i714 = i613 + 1;
                                i54 = i55;
                                i53 = iMax;
                                i50 = i714;
                                i47 = i614;
                            }
                            j14 = ((long) i51) * j23;
                            j15 = i52;
                            if (z6) {
                                jArr16 = new long[0];
                            }
                            if (z6) {
                                iArr3 = new int[0];
                            }
                            if (z6) {
                                jArr4 = new long[0];
                            }
                            if (z6) {
                                iArrCopyOf = new int[0];
                            }
                            jArr5 = jArr16;
                            i23 = iG;
                            i22 = i53;
                        } else {
                            if (z6) {
                                jArrCopyOf = new long[0];
                            } else {
                                jArrCopyOf = new long[iB2];
                            }
                            int i715 = iD2;
                            if (z6) {
                                iArr = new int[0];
                            } else {
                                iArr = new int[iB2];
                            }
                            eVar = aVar;
                            if (z6) {
                                jArr3 = new long[0];
                            } else {
                                jArr3 = new long[iB2];
                            }
                            if (z6) {
                                iArr2 = new int[0];
                            } else {
                                iArr2 = new int[iB2];
                            }
                            i13 = iD;
                            i14 = i715;
                            i15 = iD8;
                            j11 = j5;
                            j12 = j11;
                            j13 = j12;
                            i16 = 0;
                            iM = 0;
                            i17 = 0;
                            iD4 = 0;
                            iM2 = iD10;
                            iD5 = iD9;
                            iD6 = iD3;
                            sVar3 = sVar11;
                            i18 = 0;
                            while (true) {
                                if (i18 < iB2) {
                                    i19 = i14;
                                    jArr4 = jArr3;
                                    iArrCopyOf = iArr2;
                                    iArr3 = iArr;
                                    i20 = iM;
                                    i21 = i17;
                                    break;
                                }
                                zA = true;
                                while (i17 == 0) {
                                    zA = cVar2.a();
                                    if (zA) {
                                        break;
                                        break;
                                    }
                                    j13 = cVar2.d;
                                    i17 = cVar2.f1842c;
                                    i14 = i14;
                                    iM = iM;
                                }
                                i24 = iM;
                                i19 = i14;
                                if (!zA) {
                                    AbstractC0126a.s("BoxParsers", "Unexpected end of chunk data");
                                    if (z6) {
                                        iArr3 = iArr;
                                        iArrCopyOf = iArr2;
                                        iB2 = i18;
                                        i21 = i17;
                                        i20 = i24;
                                        jArr4 = jArr3;
                                        break;
                                    }
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i18);
                                    int[] iArrCopyOf3 = Arrays.copyOf(iArr, i18);
                                    long[] jArrCopyOf3 = Arrays.copyOf(jArr3, i18);
                                    iArr3 = iArrCopyOf3;
                                    iArrCopyOf = Arrays.copyOf(iArr2, i18);
                                    iB2 = i18;
                                    i21 = i17;
                                    jArr4 = jArrCopyOf3;
                                    i20 = i24;
                                    break;
                                }
                                iM = i24;
                                if (sVar2 != null) {
                                    while (iD4 == 0) {
                                        iD4 = sVar2.D();
                                        iM = sVar2.m();
                                        i13--;
                                    }
                                    iD4--;
                                }
                                iC = eVar.c();
                                int i716 = iB2;
                                iArr4 = iArr;
                                long j212 = iC;
                                j12 += j212;
                                if (iC > i16) {
                                    i16 = iC;
                                }
                                if (z6) {
                                    jArrCopyOf[i18] = j13;
                                    iArr4[i18] = iC;
                                    i25 = i16;
                                    jArr6 = jArrCopyOf;
                                    jArr3[i18] = j11 + ((long) iM);
                                    if (sVar3 == null) {
                                        i27 = 1;
                                    } else {
                                        i27 = 0;
                                    }
                                    iArr2[i18] = i27;
                                    if (i18 == iD6) {
                                        iArr2[i18] = 1;
                                        arrayList2.add(Integer.valueOf(i18));
                                    }
                                } else {
                                    i25 = i16;
                                    jArr6 = jArrCopyOf;
                                }
                                if (sVar3 != null) {
                                    i26 = i19 - 1;
                                    if (i26 > 0) {
                                        i19 = i26;
                                        iD6 = sVar3.D() - 1;
                                    } else {
                                        i19 = i26;
                                    }
                                }
                                j11 += (long) iM2;
                                iD5--;
                                if (iD5 != 0) {
                                }
                                j13 += j212;
                                i17--;
                                i18++;
                                jArrCopyOf = jArr6;
                                iB2 = i716;
                                i14 = i19;
                                i16 = i25;
                                iArr = iArr4;
                            }
                            j14 = j11 + ((long) i20);
                            if (sVar2 != null) {
                                z10 = true;
                                break;
                            }
                            while (true) {
                                if (i13 > 0) {
                                    z10 = true;
                                    break;
                                }
                                if (sVar2.D() != 0) {
                                    z10 = false;
                                    break;
                                }
                                sVar2.m();
                                i13--;
                            }
                            if (i19 == 0) {
                                StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                                sb2.append(xVarA.f1964a);
                                sb2.append(": remainingSynchronizationSamples ");
                                sb2.append(i19);
                                sb2.append(", remainingSamplesAtTimestampDelta ");
                                sb2.append(iD5);
                                sb2.append(", remainingSamplesInChunk ");
                                sb2.append(i21);
                                sb2.append(", remainingTimestampDeltaChanges ");
                                sb2.append(i15);
                                sb2.append(", remainingSamplesAtTimestampOffset ");
                                sb2.append(iD4);
                                if (z10) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb2.append(str2);
                                AbstractC0126a.s("BoxParsers", sb2.toString());
                            } else {
                                StringBuilder sb3 = new StringBuilder("Inconsistent stbl box for track ");
                                sb3.append(xVarA.f1964a);
                                sb3.append(": remainingSynchronizationSamples ");
                                sb3.append(i19);
                                sb3.append(", remainingSamplesAtTimestampDelta ");
                                sb3.append(iD5);
                                sb3.append(", remainingSamplesInChunk ");
                                sb3.append(i21);
                                sb3.append(", remainingTimestampDeltaChanges ");
                                sb3.append(i15);
                                sb3.append(", remainingSamplesAtTimestampOffset ");
                                sb3.append(iD4);
                                if (z10) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb3.append(str2);
                                AbstractC0126a.s("BoxParsers", sb3.toString());
                            }
                            i22 = i16;
                            jArr5 = jArrCopyOf;
                            i23 = iB2;
                            j15 = j12;
                        }
                        iArr5 = iArr3;
                        jArr7 = jArr4;
                        iArr6 = iArrCopyOf;
                        j16 = xVarA.f1968f;
                        if (j16 > j5) {
                            jU7 = G.U(j15 * 8, 1000000L, j16, RoundingMode.HALF_DOWN);
                            if (jU7 > j5) {
                                C0090o c0090oA7 = c0091p6.a();
                                c0090oA7.f2225h = (int) jU7;
                                xVarA = xVarA.a(new C0091p(c0090oA7));
                            }
                        }
                        i28 = xVarA.f1965b;
                        j17 = xVarA.f1966c;
                        c0091p3 = xVarA.g;
                        jArr8 = xVarA.f1971j;
                        jArr9 = xVarA.f1970i;
                        RoundingMode roundingMode4 = RoundingMode.DOWN;
                        jU3 = G.U(j14, 1000000L, j17, roundingMode4);
                        iArrO = p095w1.g.o(arrayList2);
                        if (jArr9 == null) {
                            if (!z6) {
                                G.T(jArr7, j17);
                            }
                            a5 = new A(xVarA, jArr5, iArr5, i22, jArr7, iArr6, iArrO, z9, jU3, i23);
                        } else if (z6) {
                            jArr8.getClass();
                            if (jArr9.length == 1) {
                                j22 = j5;
                                while (i46 < jArr9.length) {
                                    if (jArr8[i46] != -1) {
                                        j22 += jArr9[i46];
                                    }
                                }
                                jU6 = G.U(j22, 1000000L, xVarA.d, RoundingMode.DOWN);
                            } else {
                                j22 = j5;
                                while (i46 < jArr9.length) {
                                    if (jArr8[i46] != -1) {
                                        j22 += jArr9[i46];
                                    }
                                }
                                jU6 = G.U(j22, 1000000L, xVarA.d, RoundingMode.DOWN);
                            }
                            a5 = new A(xVarA, jArr5, iArr5, i22, jArr7, iArr6, iArrO, z9, jU6, i23);
                        } else {
                            jArr10 = jArr8;
                            if (jArr9.length == 1) {
                                arrayList3 = arrayList2;
                                j18 = -1;
                                if (jArr9.length == 1) {
                                }
                                jArr11 = jArr5;
                                i29 = i23;
                                if (i28 == 1) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                iArr7 = new int[jArr9.length];
                                iArr8 = new int[jArr9.length];
                                jArr10.getClass();
                                arrayList4 = arrayList3;
                                i30 = 0;
                                i31 = 0;
                                i32 = 0;
                                z12 = false;
                                while (i32 < jArr9.length) {
                                    iArr12 = iArr8;
                                    i39 = i32;
                                    j21 = jArr10[i39];
                                    if (j21 != j18) {
                                        boolean z112 = z12;
                                        jU5 = G.U(jArr9[i39], xVarA.f1966c, xVarA.d, RoundingMode.DOWN) + j21;
                                        iArr13 = iArr12;
                                        iArr7[i39] = G.f(jArr7, j21, true);
                                        iB = G.b(jArr7, jU5, z11) - 1;
                                        i41 = 0;
                                        while (i40 < jArr7.length) {
                                            if (jArr7[i40] < jU5) {
                                                i41++;
                                                if (i41 > c0091p3.f2267p) {
                                                    break;
                                                    break;
                                                }
                                            } else {
                                                iB = i40;
                                            }
                                        }
                                        iArr13[i39] = iB + 1;
                                        i42 = iArr7[i39];
                                        while (true) {
                                            i43 = iArr7[i39];
                                            if (i43 > 0) {
                                                break;
                                                break;
                                            }
                                            iArr7[i39] = i43 - 1;
                                        }
                                        if (i43 == 0) {
                                            iArr7[i39] = i42;
                                            while (true) {
                                                i45 = iArr7[i39];
                                                if (i45 >= iArr13[i39]) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr7[i39] = i45 + 1;
                                            }
                                        }
                                        int i717 = iArr13[i39];
                                        i44 = iArr7[i39];
                                        int i718 = (i717 - i44) + i30;
                                        if (i31 != i44) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                        z12 = z112 | z17;
                                        i31 = i717;
                                        i30 = i718;
                                    } else {
                                        iArr13 = iArr12;
                                    }
                                    i32 = i39 + 1;
                                    jArr10 = jArr10;
                                    iArr8 = iArr13;
                                    z11 = z11;
                                }
                                iArr9 = iArr8;
                                jArr12 = jArr10;
                                boolean z113 = z12;
                                if (i30 != i29) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                z14 = z113 | z13;
                                if (z14) {
                                    jArr13 = new long[i30];
                                } else {
                                    jArr13 = jArr11;
                                }
                                if (z14) {
                                    iArr10 = new int[i30];
                                } else {
                                    iArr10 = iArr5;
                                }
                                if (z14) {
                                    i22 = 0;
                                }
                                if (z14) {
                                    iArr11 = new int[i30];
                                } else {
                                    iArr11 = iArr6;
                                }
                                if (z14) {
                                    arrayList5 = new ArrayList();
                                } else {
                                    arrayList5 = arrayList4;
                                }
                                jArr14 = new long[i30];
                                i33 = 0;
                                z15 = false;
                                i34 = 0;
                                j19 = 0;
                                while (i33 < jArr9.length) {
                                    j20 = jArr12[i33];
                                    i35 = iArr7[i33];
                                    z16 = z14;
                                    i36 = iArr9[i33];
                                    C0091p c0091p9 = c0091p3;
                                    if (z16) {
                                        int i719 = i36 - i35;
                                        System.arraycopy(jArr11, i35, jArr13, i34, i719);
                                        System.arraycopy(iArr5, i35, iArr10, i34, i719);
                                        System.arraycopy(iArr6, i35, iArr11, i34, i719);
                                    }
                                    i37 = i22;
                                    while (i35 < i36) {
                                        i38 = i35;
                                        int i7110 = i36;
                                        long j213 = xVarA.d;
                                        RoundingMode roundingMode5 = RoundingMode.DOWN;
                                        long jU15 = G.U(j19, 1000000L, j213, roundingMode5);
                                        jU4 = G.U(jArr7[i38] - j20, 1000000L, xVarA.f1966c, roundingMode5);
                                        if (jU4 < 0) {
                                            z15 = true;
                                        }
                                        jArr14[i34] = jU15 + jU4;
                                        if (z16) {
                                            i37 = iArr5[i38];
                                        }
                                        if (!z16) {
                                        }
                                        i34++;
                                        i35 = i38 + 1;
                                        i36 = i7110;
                                    }
                                    j19 += jArr9[i33];
                                    i33++;
                                    i22 = i37;
                                    z14 = z16;
                                    c0091p3 = c0091p9;
                                }
                                c0091p4 = c0091p3;
                                long jU16 = G.U(j19, 1000000L, xVarA.d, RoundingMode.DOWN);
                                if (z15) {
                                    C0090o c0090oA8 = c0091p4.a();
                                    c0090oA8.f2235s = true;
                                    xVarA = xVarA.a(new C0091p(c0090oA8));
                                }
                                a4 = new A(xVarA, jArr13, iArr10, i22, jArr14, iArr11, p095w1.g.o(arrayList5), z9, jU16, jArr13.length);
                                arrayList6 = arrayList6;
                                arrayList6.add(a4);
                            } else {
                                arrayList3 = arrayList2;
                                j18 = -1;
                                if (jArr9.length == 1) {
                                }
                                jArr11 = jArr5;
                                i29 = i23;
                                if (i28 == 1) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                iArr7 = new int[jArr9.length];
                                iArr8 = new int[jArr9.length];
                                jArr10.getClass();
                                arrayList4 = arrayList3;
                                i30 = 0;
                                i31 = 0;
                                i32 = 0;
                                z12 = false;
                                while (i32 < jArr9.length) {
                                    iArr12 = iArr8;
                                    i39 = i32;
                                    j21 = jArr10[i39];
                                    if (j21 != j18) {
                                        boolean z114 = z12;
                                        jU5 = G.U(jArr9[i39], xVarA.f1966c, xVarA.d, RoundingMode.DOWN) + j21;
                                        iArr13 = iArr12;
                                        iArr7[i39] = G.f(jArr7, j21, true);
                                        iB = G.b(jArr7, jU5, z11) - 1;
                                        i41 = 0;
                                        while (i40 < jArr7.length) {
                                            if (jArr7[i40] < jU5) {
                                                i41++;
                                                if (i41 > c0091p3.f2267p) {
                                                    break;
                                                    break;
                                                }
                                            } else {
                                                iB = i40;
                                            }
                                        }
                                        iArr13[i39] = iB + 1;
                                        i42 = iArr7[i39];
                                        while (true) {
                                            i43 = iArr7[i39];
                                            if (i43 > 0) {
                                                break;
                                                break;
                                            }
                                            iArr7[i39] = i43 - 1;
                                        }
                                        if (i43 == 0) {
                                            iArr7[i39] = i42;
                                            while (true) {
                                                i45 = iArr7[i39];
                                                if (i45 >= iArr13[i39]) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr7[i39] = i45 + 1;
                                            }
                                        }
                                        int i7111 = iArr13[i39];
                                        i44 = iArr7[i39];
                                        int i7112 = (i7111 - i44) + i30;
                                        if (i31 != i44) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                        z12 = z114 | z17;
                                        i31 = i7111;
                                        i30 = i7112;
                                    } else {
                                        iArr13 = iArr12;
                                    }
                                    i32 = i39 + 1;
                                    jArr10 = jArr10;
                                    iArr8 = iArr13;
                                    z11 = z11;
                                }
                                iArr9 = iArr8;
                                jArr12 = jArr10;
                                boolean z115 = z12;
                                if (i30 != i29) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                z14 = z115 | z13;
                                if (z14) {
                                    jArr13 = new long[i30];
                                } else {
                                    jArr13 = jArr11;
                                }
                                if (z14) {
                                    iArr10 = new int[i30];
                                } else {
                                    iArr10 = iArr5;
                                }
                                if (z14) {
                                    i22 = 0;
                                }
                                if (z14) {
                                    iArr11 = new int[i30];
                                } else {
                                    iArr11 = iArr6;
                                }
                                if (z14) {
                                    arrayList5 = new ArrayList();
                                } else {
                                    arrayList5 = arrayList4;
                                }
                                jArr14 = new long[i30];
                                i33 = 0;
                                z15 = false;
                                i34 = 0;
                                j19 = 0;
                                while (i33 < jArr9.length) {
                                    j20 = jArr12[i33];
                                    i35 = iArr7[i33];
                                    z16 = z14;
                                    i36 = iArr9[i33];
                                    C0091p c0091p10 = c0091p3;
                                    if (z16) {
                                        int i7113 = i36 - i35;
                                        System.arraycopy(jArr11, i35, jArr13, i34, i7113);
                                        System.arraycopy(iArr5, i35, iArr10, i34, i7113);
                                        System.arraycopy(iArr6, i35, iArr11, i34, i7113);
                                    }
                                    i37 = i22;
                                    while (i35 < i36) {
                                        i38 = i35;
                                        int i7114 = i36;
                                        long j214 = xVarA.d;
                                        RoundingMode roundingMode6 = RoundingMode.DOWN;
                                        long jU17 = G.U(j19, 1000000L, j214, roundingMode6);
                                        jU4 = G.U(jArr7[i38] - j20, 1000000L, xVarA.f1966c, roundingMode6);
                                        if (jU4 < 0) {
                                            z15 = true;
                                        }
                                        jArr14[i34] = jU17 + jU4;
                                        if (z16) {
                                            i37 = iArr5[i38];
                                        }
                                        if (!z16) {
                                        }
                                        i34++;
                                        i35 = i38 + 1;
                                        i36 = i7114;
                                    }
                                    j19 += jArr9[i33];
                                    i33++;
                                    i22 = i37;
                                    z14 = z16;
                                    c0091p3 = c0091p10;
                                }
                                c0091p4 = c0091p3;
                                long jU18 = G.U(j19, 1000000L, xVarA.d, RoundingMode.DOWN);
                                if (z15) {
                                    C0090o c0090oA9 = c0091p4.a();
                                    c0090oA9.f2235s = true;
                                    xVarA = xVarA.a(new C0091p(c0090oA9));
                                }
                                a4 = new A(xVarA, jArr13, iArr10, i22, jArr14, iArr11, p095w1.g.o(arrayList5), z9, jU18, jArr13.length);
                                arrayList6 = arrayList6;
                                arrayList6.add(a4);
                            }
                        }
                        a4 = a5;
                    }
                    arrayList6.add(a4);
                }
            }
            i57 = i5 + 1;
            dVar3 = dVar;
            arrayList6 = arrayList6;
        }
        return arrayList6;
    }

    /* JADX WARN: Code duplicated, block: B:198:0x0327  */
    /* JADX WARN: Code duplicated, block: B:201:0x032c A[EDGE_INSN: B:201:0x032c->B:204:0x034c BREAK  A[LOOP:4: B:162:0x02b8->B:202:0x033e]] */
    public static F k(Y.e eVar) {
        int i4;
        boolean z4;
        F f3;
        F f5;
        int iA;
        F f6;
        Object objJ;
        X.s sVar = eVar.f3022m;
        int i5 = 8;
        sVar.M(8);
        boolean z5 = false;
        F f7 = new F(new E[0]);
        while (sVar.a() >= i5) {
            int i6 = sVar.f2799b;
            int iM = sVar.m();
            int iM2 = sVar.m();
            String str = null;
            if (iM2 == 1835365473) {
                sVar.M(i6);
                int i7 = i6 + iM;
                sVar.N(i5);
                a(sVar);
                while (true) {
                    int i8 = sVar.f2799b;
                    if (i8 < i7) {
                        int iM3 = sVar.m();
                        if (sVar.m() == 1768715124) {
                            sVar.M(i8);
                            int i9 = i8 + iM3;
                            sVar.N(i5);
                            ArrayList arrayList = new ArrayList();
                            while (true) {
                                int i10 = sVar.f2799b;
                                if (i10 >= i9) {
                                    break;
                                }
                                int iM4 = sVar.m() + i10;
                                int iM5 = sVar.m();
                                int i11 = (iM5 >> 24) & 255;
                                if (i11 == 169 || i11 == 253) {
                                    int i12 = 16777215 & iM5;
                                    if (i12 == 6516084) {
                                        objJ = w.d(iM5, sVar);
                                    } else if (i12 == 7233901 || i12 == 7631467) {
                                        objJ = w.j(iM5, sVar, "TIT2");
                                    } else if (i12 == 6516589 || i12 == 7828084) {
                                        objJ = w.j(iM5, sVar, "TCOM");
                                    } else if (i12 == 6578553) {
                                        objJ = w.j(iM5, sVar, "TDRC");
                                    } else if (i12 == 4280916) {
                                        objJ = w.j(iM5, sVar, "TPE1");
                                    } else if (i12 == 7630703) {
                                        objJ = w.j(iM5, sVar, "TSSE");
                                    } else if (i12 == 6384738) {
                                        objJ = w.j(iM5, sVar, "TALB");
                                    } else if (i12 == 7108978) {
                                        objJ = w.j(iM5, sVar, "USLT");
                                    } else if (i12 == 6776174) {
                                        objJ = w.j(iM5, sVar, "TCON");
                                    } else if (i12 == 6779504) {
                                        objJ = w.j(iM5, sVar, "TIT1");
                                    } else if (i12 == 7173742) {
                                        objJ = w.j(iM5, sVar, "MVNM");
                                    } else if (i12 == 7173737) {
                                        objJ = w.h(iM5, "MVIN", sVar, true, false);
                                    } else {
                                        AbstractC0126a.d("MetadataUtil", "Skipped unknown metadata entry: " + Y.f.c(iM5));
                                        sVar.M(iM4);
                                        objJ = null;
                                    }
                                    sVar.M(iM4);
                                } else {
                                    if (iM5 == 1735291493) {
                                        try {
                                            String strA = N0.j.a(w.g(sVar) - 1);
                                            if (strA != null) {
                                                objJ = new N0.n("TCON", str, I.n(strA));
                                            } else {
                                                AbstractC0126a.s("MetadataUtil", "Failed to parse standard genre code");
                                                objJ = str;
                                            }
                                        } catch (Throwable th) {
                                            sVar.M(iM4);
                                            throw th;
                                        }
                                    } else if (iM5 == 1684632427) {
                                        objJ = w.f(iM5, sVar, "TPOS");
                                    } else if (iM5 == 1953655662) {
                                        objJ = w.f(iM5, sVar, "TRCK");
                                    } else if (iM5 == 1953329263) {
                                        objJ = w.h(iM5, "TBPM", sVar, true, z5);
                                    } else if (iM5 == 1668311404) {
                                        objJ = w.h(iM5, "TCMP", sVar, true, true);
                                    } else if (iM5 == 1668249202) {
                                        objJ = w.e(sVar);
                                    } else if (iM5 == 1631670868) {
                                        objJ = w.j(iM5, sVar, "TPE2");
                                    } else if (iM5 == 1936682605) {
                                        objJ = w.j(iM5, sVar, "TSOT");
                                    } else if (iM5 == 1936679276) {
                                        objJ = w.j(iM5, sVar, "TSOA");
                                    } else if (iM5 == 1936679282) {
                                        objJ = w.j(iM5, sVar, "TSOP");
                                    } else if (iM5 == 1936679265) {
                                        objJ = w.j(iM5, sVar, "TSO2");
                                    } else if (iM5 == 1936679791) {
                                        objJ = w.j(iM5, sVar, "TSOC");
                                    } else if (iM5 == 1920233063) {
                                        objJ = w.h(iM5, "ITUNESADVISORY", sVar, z5, z5);
                                    } else if (iM5 == 1885823344) {
                                        objJ = w.h(iM5, "ITUNESGAPLESS", sVar, z5, true);
                                    } else if (iM5 == 1936683886) {
                                        objJ = w.j(iM5, sVar, "TVSHOWSORT");
                                    } else if (iM5 == 1953919848) {
                                        objJ = w.j(iM5, sVar, "TVSHOW");
                                    } else if (iM5 == 757935405) {
                                        String strV = str;
                                        String strV2 = strV;
                                        int i13 = -1;
                                        int i14 = -1;
                                        while (true) {
                                            int i15 = sVar.f2799b;
                                            if (i15 >= iM4) {
                                                break;
                                            }
                                            int iM6 = sVar.m();
                                            int iM7 = sVar.m();
                                            sVar.N(4);
                                            if (iM7 == 1835360622) {
                                                strV = sVar.v(iM6 - 12);
                                            } else if (iM7 == 1851878757) {
                                                strV2 = sVar.v(iM6 - 12);
                                            } else {
                                                if (iM7 == 1684108385) {
                                                    i13 = i15;
                                                    i14 = iM6;
                                                }
                                                sVar.N(iM6 - 12);
                                            }
                                        }
                                        if (strV == null || strV2 == null || i13 == -1) {
                                            objJ = null;
                                        } else {
                                            sVar.M(i13);
                                            sVar.N(16);
                                            objJ = new N0.k(strV, strV2, sVar.v(i14 - 16));
                                        }
                                        sVar.M(iM4);
                                    } else {
                                        AbstractC0126a.d("MetadataUtil", "Skipped unknown metadata entry: " + Y.f.c(iM5));
                                        sVar.M(iM4);
                                        objJ = null;
                                    }
                                    sVar.M(iM4);
                                }
                                if (objJ != null) {
                                    arrayList.add(objJ);
                                }
                                z5 = false;
                                str = null;
                            }
                            if (!arrayList.isEmpty()) {
                                f6 = new F(arrayList);
                                break;
                            }
                            break;
                        }
                        sVar.M(i8 + iM3);
                        i5 = 8;
                        z5 = false;
                        str = null;
                    }
                    f6 = null;
                    break;
                }
                f7 = f7.b(f6);
                i4 = 8;
            } else if (iM2 == 1936553057) {
                sVar.M(i6);
                int i16 = i6 + iM;
                sVar.N(12);
                while (true) {
                    int i17 = sVar.f2799b;
                    if (i17 < i16) {
                        int iM8 = sVar.m();
                        if (sVar.m() == 1935766900) {
                            if (iM8 >= 16) {
                                sVar.N(4);
                                int i18 = -1;
                                int i19 = 0;
                                for (int i20 = 0; i20 < 2; i20++) {
                                    int iZ = sVar.z();
                                    int iZ2 = sVar.z();
                                    if (iZ == 0) {
                                        i18 = iZ2;
                                    } else if (iZ == 1) {
                                        i19 = iZ2;
                                    }
                                }
                                if (i18 != 12) {
                                    if (i18 != 13) {
                                        if (i18 != 21) {
                                            iA = -2147483647;
                                        } else {
                                            i4 = 8;
                                            if (sVar.a() < 8 || sVar.f2799b + 8 > i16) {
                                                iA = -2147483647;
                                            } else {
                                                int iM9 = sVar.m();
                                                int iM10 = sVar.m();
                                                if (iM9 < 12 || iM10 != 1936877170) {
                                                    iA = -2147483647;
                                                } else {
                                                    iA = sVar.A();
                                                }
                                            }
                                        }
                                        if (iA == -2147483647) {
                                            f5 = new F(new O0.c(iA, i19));
                                            break;
                                        }
                                        break;
                                    }
                                    iA = 120;
                                } else {
                                    iA = 240;
                                }
                                i4 = 8;
                                if (iA == -2147483647) {
                                    f5 = new F(new O0.c(iA, i19));
                                    break;
                                }
                                break;
                            }
                            f5 = null;
                            i4 = 8;
                            break;
                        }
                        sVar.M(i17 + iM8);
                    } else {
                        i4 = 8;
                    }
                    f5 = null;
                    break;
                }
                f7 = f7.b(f5);
            } else {
                i4 = 8;
                if (iM2 == -1451722374) {
                    short sW = sVar.w();
                    sVar.N(2);
                    String strX = sVar.x(sW, StandardCharsets.UTF_8);
                    int iMax = Math.max(strX.lastIndexOf(43), strX.lastIndexOf(45));
                    try {
                        try {
                            Y.g gVar = new Y.g(Float.parseFloat(strX.substring(0, iMax)), Float.parseFloat(strX.substring(iMax, strX.length() - 1)));
                            E[] eArr = new E[1];
                            z4 = false;
                            try {
                                eArr[0] = gVar;
                                f3 = new F(eArr);
                            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                f3 = null;
                            }
                        } catch (IndexOutOfBoundsException | NumberFormatException unused2) {
                            z4 = false;
                        }
                    } catch (IndexOutOfBoundsException | NumberFormatException unused3) {
                        z4 = false;
                    }
                    f7 = f7.b(f3);
                }
                sVar.M(i6 + iM);
                i5 = i4;
                z5 = z4;
            }
            z4 = false;
            sVar.M(i6 + iM);
            i5 = i4;
            z5 = z4;
        }
        return f7;
    }
}
