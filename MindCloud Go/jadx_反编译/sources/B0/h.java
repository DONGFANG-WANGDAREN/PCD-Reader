package B0;

import U.C0090o;
import U.C0091p;
import X.AbstractC0126a;
import X.G;
import X.s;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p091v2.C;
import p091v2.I;
import p091v2.a0;
import p091v2.r;

/* JADX INFO: loaded from: classes.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f146b;

    public h(int i4, a0 a0Var) {
        this.f146b = i4;
        this.f145a = a0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static h b(int i4, s sVar) {
        String str;
        a iVar;
        String str2;
        int i5 = 4;
        r.d(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i6 = sVar.f2800c;
        int iA = -2;
        int i7 = 0;
        while (sVar.a() > 8) {
            int iO = sVar.o();
            int iO2 = sVar.f2799b + sVar.o();
            sVar.L(iO2);
            if (iO != 1414744396) {
                f fVar = null;
                switch (iO) {
                    case 1718776947:
                        if (iA != 2) {
                            if (iA == 1) {
                                int iS = sVar.s();
                                if (iS == 1) {
                                    str = "audio/raw";
                                } else if (iS == 85) {
                                    str = "audio/mpeg";
                                } else if (iS == 255) {
                                    str = "audio/mp4a-latm";
                                } else if (iS != 8192) {
                                    str = iS != 8193 ? null : "audio/vnd.dts";
                                } else {
                                    str = "audio/ac3";
                                }
                                if (str != null) {
                                    int iS2 = sVar.s();
                                    int iO3 = sVar.o();
                                    sVar.N(6);
                                    int iS3 = sVar.s();
                                    String str3 = G.f2730a;
                                    int iB = G.B(iS3, ByteOrder.LITTLE_ENDIAN);
                                    int iS4 = sVar.a() > 0 ? sVar.s() : 0;
                                    C0090o c0090o = new C0090o();
                                    c0090o.f2230m = U.G.n(str);
                                    c0090o.f2211E = iS2;
                                    c0090o.f2212F = iO3;
                                    if (str.equals("audio/raw") && iB != 0) {
                                        c0090o.f2213G = iB;
                                    }
                                    if (str.equals("audio/mp4a-latm") && iS4 > 0) {
                                        byte[] bArr = new byte[iS4];
                                        sVar.k(bArr, 0, iS4);
                                        c0090o.f2232p = I.n(bArr);
                                    }
                                    iVar = new i(new C0091p(c0090o));
                                } else {
                                    A2.j.s("Ignoring track with unsupported format tag ", iS, "StreamFormatChunk");
                                }
                            } else {
                                AbstractC0126a.s("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + G.E(iA));
                            }
                            iVar = fVar;
                            break;
                        } else {
                            sVar.N(i5);
                            int iO4 = sVar.o();
                            int iO5 = sVar.o();
                            sVar.N(i5);
                            int iO6 = sVar.o();
                            switch (iO6) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 != null) {
                                C0090o c0090o2 = new C0090o();
                                c0090o2.f2236t = iO4;
                                c0090o2.u = iO5;
                                c0090o2.f2230m = U.G.n(str2);
                                iVar = new i(new C0091p(c0090o2));
                            } else {
                                A2.j.s("Ignoring track with unsupported compression ", iO6, "StreamFormatChunk");
                                iVar = fVar;
                            }
                        }
                        break;
                    case 1751742049:
                        int iO7 = sVar.o();
                        sVar.N(8);
                        int iO8 = sVar.o();
                        int iO9 = sVar.o();
                        sVar.N(i5);
                        sVar.o();
                        sVar.N(12);
                        iVar = new e(iO7, iO8, iO9);
                        break;
                    case 1752331379:
                        int iO10 = sVar.o();
                        sVar.N(12);
                        sVar.o();
                        int iO11 = sVar.o();
                        int iO12 = sVar.o();
                        sVar.N(i5);
                        int iO13 = sVar.o();
                        int iO14 = sVar.o();
                        sVar.N(i5);
                        fVar = new f(iO10, iO11, iO12, iO13, iO14, sVar.o());
                        iVar = fVar;
                        break;
                    case 1852994675:
                        iVar = new j(sVar.x(sVar.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        iVar = fVar;
                        break;
                }
            } else {
                iVar = b(sVar.o(), sVar);
            }
            if (iVar != null) {
                if (iVar.getType() == 1752331379) {
                    iA = ((f) iVar).a();
                }
                int i8 = i7 + 1;
                int iE = C.e(objArrCopyOf.length, i8);
                if (iE > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
                }
                objArrCopyOf[i7] = iVar;
                i7 = i8;
            }
            sVar.M(iO2);
            sVar.L(i6);
            i5 = 4;
        }
        return new h(i4, I.h(i7, objArrCopyOf));
    }

    public final a a(Class cls) {
        p091v2.G gListIterator = this.f145a.listIterator(0);
        while (gListIterator.hasNext()) {
            a aVar = (a) gListIterator.next();
            if (aVar.getClass() == cls) {
                return aVar;
            }
        }
        return null;
    }

    @Override // B0.a
    public final int getType() {
        return this.f146b;
    }
}
