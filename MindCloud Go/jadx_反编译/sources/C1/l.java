package C1;

import K.C0027c;
import K.C0042s;
import K.a0;
import K.c0;
import K.k0;
import K.l0;
import U.C0082g;
import U.C0088m;
import U.H;
import X.s;
import X3.q;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.LinkProperties;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.util.SparseArray;
import android.widget.TextView;
import h3.o;
import io.sentry.MeasurementUnit;
import io.sentry.protocol.Request;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;
import p042k.AbstractC0253m;
import p104z0.E;
import p104z0.p;

/* JADX INFO: loaded from: classes.dex */
public final class l implements X3.d, h3.h, h3.n, W0.d, h3.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f214k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f215l;

    public /* synthetic */ l(int i4, Object obj) {
        this.f214k = i4;
        this.f215l = obj;
    }

    public static ArrayList j(NetworkCapabilities networkCapabilities) {
        ArrayList arrayList = new ArrayList();
        if (networkCapabilities == null || !networkCapabilities.hasCapability(12)) {
            arrayList.add(MeasurementUnit.NONE);
            return arrayList;
        }
        if (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(5)) {
            arrayList.add("wifi");
        }
        if (networkCapabilities.hasTransport(3)) {
            arrayList.add("ethernet");
        }
        if (networkCapabilities.hasTransport(4)) {
            arrayList.add("vpn");
        }
        if (networkCapabilities.hasTransport(0)) {
            arrayList.add("mobile");
        }
        if (networkCapabilities.hasTransport(2)) {
            arrayList.add("bluetooth");
        }
        if (arrayList.isEmpty() && networkCapabilities.hasCapability(12)) {
            arrayList.add(Request.JsonKeys.OTHER);
        }
        if (arrayList.isEmpty()) {
            arrayList.add(MeasurementUnit.NONE);
        }
        return arrayList;
    }

    @Override // W0.d
    public int a(long j4) {
        return j4 < 0 ? 0 : -1;
    }

    @Override // h3.f
    public void b(String str, h3.d dVar) {
        ((Y2.i) this.f215l).e(str, dVar, null);
    }

    @Override // h3.f
    public L1.g c(h3.k kVar) {
        return ((Y2.i) this.f215l).c(kVar);
    }

    @Override // h3.f
    public void d(String str, ByteBuffer byteBuffer) {
        ((Y2.i) this.f215l).f(str, byteBuffer, null);
    }

    @Override // h3.f
    public void e(String str, h3.d dVar, L1.g gVar) {
        ((Y2.i) this.f215l).e(str, dVar, gVar);
    }

    @Override // h3.f
    public void f(String str, ByteBuffer byteBuffer, h3.e eVar) {
        ((Y2.i) this.f215l).f(str, byteBuffer, eVar);
    }

    @Override // W0.d
    public long g(int i4) {
        p000a.a.i(i4 == 0);
        return 0L;
    }

    public void h(int i4, boolean z4) {
        C0088m c0088m = (C0088m) this.f215l;
        if (z4) {
            c0088m.a(i4);
        } else {
            c0088m.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x02ab  */
    public void i(int i4, int i5, p pVar) throws H {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        long j4;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        R0.f fVar = (R0.f) this.f215l;
        R0.g gVar = fVar.f1583b;
        SparseArray sparseArray = fVar.f1585c;
        s sVar = fVar.f1599k;
        s sVar2 = fVar.f1595i;
        int i16 = 2;
        int i17 = 0;
        int i18 = 1;
        if (i4 != 161 && i4 != 163) {
            if (i4 == 165) {
                if (fVar.f1569O != 2) {
                    return;
                }
                R0.e eVar = (R0.e) sparseArray.get(fVar.f1575U);
                int i19 = fVar.f1578X;
                s sVar3 = fVar.f1603p;
                if (i19 != 4 || !"V_VP9".equals(eVar.f1531c)) {
                    pVar.q(i5);
                    return;
                } else {
                    sVar3.J(i5);
                    pVar.readFully(sVar3.f2798a, 0, i5);
                    return;
                }
            }
            if (i4 == 16877) {
                fVar.g(i4);
                R0.e eVar2 = fVar.y;
                int i20 = eVar2.f1535h;
                if (i20 != 1685485123 && i20 != 1685480259) {
                    pVar.q(i5);
                    return;
                }
                byte[] bArr = new byte[i5];
                eVar2.f1516P = bArr;
                pVar.readFully(bArr, 0, i5);
                return;
            }
            if (i4 == 16981) {
                fVar.g(i4);
                byte[] bArr2 = new byte[i5];
                fVar.y.f1537j = bArr2;
                pVar.readFully(bArr2, 0, i5);
                return;
            }
            if (i4 == 18402) {
                byte[] bArr3 = new byte[i5];
                pVar.readFully(bArr3, 0, i5);
                fVar.g(i4);
                fVar.y.f1538k = new E(bArr3, 1, 0, 0);
                return;
            }
            if (i4 == 21419) {
                Arrays.fill(sVar.f2798a, (byte) 0);
                pVar.readFully(sVar.f2798a, 4 - i5, i5);
                sVar.M(0);
                fVar.f1556A = (int) sVar.B();
                return;
            }
            if (i4 == 25506) {
                fVar.g(i4);
                byte[] bArr4 = new byte[i5];
                fVar.y.f1539l = bArr4;
                pVar.readFully(bArr4, 0, i5);
                return;
            }
            if (i4 != 30322) {
                throw H.a(null, "Unexpected id: " + i4);
            }
            fVar.g(i4);
            byte[] bArr5 = new byte[i5];
            fVar.y.x = bArr5;
            pVar.readFully(bArr5, 0, i5);
            return;
        }
        if (fVar.f1569O == 0) {
            fVar.f1575U = (int) gVar.b(pVar, false, true, 8);
            fVar.f1576V = gVar.f1613c;
            fVar.f1571Q = -9223372036854775807L;
            fVar.f1569O = 1;
            sVar2.J(0);
        }
        R0.e eVar3 = (R0.e) sparseArray.get(fVar.f1575U);
        if (eVar3 == null) {
            pVar.q(i5 - fVar.f1576V);
            fVar.f1569O = 0;
            return;
        }
        eVar3.f1528a0.getClass();
        if (fVar.f1569O == 1) {
            fVar.k(pVar, 3);
            int i21 = (sVar2.f2798a[2] & 6) >> 1;
            byte b5 = 255;
            if (i21 == 0) {
                fVar.f1573S = 1;
                int[] iArr = fVar.f1574T;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                fVar.f1574T = iArr;
                iArr[0] = (i5 - fVar.f1576V) - 3;
            } else {
                fVar.k(pVar, 4);
                int i22 = (sVar2.f2798a[3] & 255) + 1;
                fVar.f1573S = i22;
                int[] iArr2 = fVar.f1574T;
                if (iArr2 == null) {
                    iArr2 = new int[i22];
                } else if (iArr2.length < i22) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i22)];
                }
                fVar.f1574T = iArr2;
                if (i21 == 2) {
                    int i23 = (i5 - fVar.f1576V) - 4;
                    int i24 = fVar.f1573S;
                    Arrays.fill(iArr2, 0, i24, i23 / i24);
                } else {
                    if (i21 == 1) {
                        int i25 = 0;
                        int i26 = 0;
                        int i27 = 4;
                        while (true) {
                            i12 = fVar.f1573S - 1;
                            if (i25 >= i12) {
                                break;
                            }
                            fVar.f1574T[i25] = 0;
                            while (true) {
                                i13 = i27 + 1;
                                fVar.k(pVar, i13);
                                int i28 = sVar2.f2798a[i27] & 255;
                                int[] iArr3 = fVar.f1574T;
                                i14 = iArr3[i25] + i28;
                                iArr3[i25] = i14;
                                if (i28 != 255) {
                                    break;
                                } else {
                                    i27 = i13;
                                }
                            }
                            i26 += i14;
                            i25++;
                            i27 = i13;
                        }
                        fVar.f1574T[i12] = ((i5 - fVar.f1576V) - i27) - i26;
                    } else {
                        if (i21 != 3) {
                            throw H.a(null, "Unexpected lacing value: " + i21);
                        }
                        int i29 = 0;
                        int i30 = 0;
                        int i31 = 4;
                        while (true) {
                            int i32 = fVar.f1573S - i18;
                            if (i29 >= i32) {
                                i6 = i16;
                                i7 = i17;
                                i8 = i18;
                                fVar.f1574T[i32] = ((i5 - fVar.f1576V) - i31) - i30;
                                break;
                            }
                            fVar.f1574T[i29] = i17;
                            int i33 = i31 + 1;
                            fVar.k(pVar, i33);
                            if (sVar2.f2798a[i31] == 0) {
                                throw H.a(null, "No valid varint length mask found");
                            }
                            int i34 = i17;
                            while (true) {
                                if (i34 >= 8) {
                                    i9 = i16;
                                    i10 = i18;
                                    j4 = 0;
                                    i11 = i33;
                                    break;
                                }
                                int i35 = i18 << (7 - i34);
                                i9 = i16;
                                if ((sVar2.f2798a[i31] & i35) != 0) {
                                    int i36 = i33 + i34;
                                    fVar.k(pVar, i36);
                                    i10 = i18;
                                    j4 = sVar2.f2798a[i31] & b5 & (~i35);
                                    while (i33 < i36) {
                                        j4 = (j4 << 8) | ((long) (sVar2.f2798a[i33] & b5));
                                        i33++;
                                        i36 = i36;
                                        b5 = 255;
                                    }
                                    i11 = i36;
                                    if (i29 <= 0) {
                                        break;
                                    }
                                    j4 -= (1 << ((i34 * 7) + 6)) - 1;
                                    break;
                                }
                                i34++;
                                i16 = i9;
                                b5 = 255;
                            }
                            if (j4 < -2147483648L || j4 > 2147483647L) {
                                throw H.a(null, "EBML lacing sample size out of range.");
                            }
                            int i37 = (int) j4;
                            int[] iArr4 = fVar.f1574T;
                            if (i29 != 0) {
                                i37 += iArr4[i29 - 1];
                            }
                            iArr4[i29] = i37;
                            i30 += i37;
                            i29++;
                            i17 = i34;
                            i16 = i9;
                            i18 = i10;
                            i31 = i11;
                            b5 = 255;
                        }
                    }
                    byte[] bArr6 = sVar2.f2798a;
                    fVar.f1570P = fVar.m((bArr6[i8] & 255) | (bArr6[i7] << 8)) + fVar.f1567M;
                    if (eVar3.f1533e != i8 || (i4 == 163 && (sVar2.f2798a[i6] & 128) == 128)) {
                        i15 = 1;
                    } else {
                        i15 = i7;
                    }
                    fVar.f1577W = i15;
                    fVar.f1569O = i6;
                    fVar.f1572R = i7;
                }
            }
            i6 = 2;
            i7 = 0;
            i8 = 1;
            byte[] bArr7 = sVar2.f2798a;
            fVar.f1570P = fVar.m((bArr7[i8] & 255) | (bArr7[i7] << 8)) + fVar.f1567M;
            if (eVar3.f1533e != i8) {
                i15 = 1;
            } else {
                i15 = 1;
            }
            fVar.f1577W = i15;
            fVar.f1569O = i6;
            fVar.f1572R = i7;
        }
        if (i4 == 163) {
            while (true) {
                int i38 = fVar.f1572R;
                if (i38 >= fVar.f1573S) {
                    fVar.f1569O = 0;
                    return;
                }
                fVar.h(eVar3, ((long) ((fVar.f1572R * eVar3.f1534f) / 1000)) + fVar.f1570P, fVar.f1577W, fVar.n(pVar, eVar3, fVar.f1574T[i38], false), 0);
                fVar.f1572R++;
            }
        } else {
            while (true) {
                int i39 = fVar.f1572R;
                if (i39 >= fVar.f1573S) {
                    return;
                }
                int[] iArr5 = fVar.f1574T;
                iArr5[i39] = fVar.n(pVar, eVar3, iArr5[i39], true);
                fVar.f1572R++;
            }
        }
    }

    public k0 k() {
        return (k0) ((q) this.f215l).a();
    }

    public void l(long j4, int i4) throws H {
        R0.f fVar = (R0.f) this.f215l;
        if (i4 == 240) {
            if (fVar.f1610z) {
                return;
            }
            fVar.f(i4);
            if (fVar.f1563H == -1) {
                fVar.f1563H = j4;
                return;
            }
            return;
        }
        if (i4 == 241) {
            if (fVar.f1610z) {
                return;
            }
            fVar.f(i4);
            if (fVar.f1562G == -1) {
                fVar.f1562G = j4;
                return;
            }
            return;
        }
        if (i4 == 20529) {
            if (j4 == 0) {
                return;
            }
            throw H.a(null, "ContentEncodingOrder " + j4 + " not supported");
        }
        if (i4 == 20530) {
            if (j4 == 1) {
                return;
            }
            throw H.a(null, "ContentEncodingScope " + j4 + " not supported");
        }
        switch (i4) {
            case 131:
                int i5 = (int) j4;
                if (i5 == 1) {
                    fVar.g(i4);
                    fVar.y.f1533e = 2;
                    return;
                }
                if (i5 == 2) {
                    fVar.g(i4);
                    fVar.y.f1533e = 1;
                    return;
                } else if (i5 == 17) {
                    fVar.g(i4);
                    fVar.y.f1533e = 3;
                    return;
                } else if (i5 != 33) {
                    fVar.g(i4);
                    fVar.y.f1533e = -1;
                    return;
                } else {
                    fVar.g(i4);
                    fVar.y.f1533e = 5;
                    return;
                }
            case 136:
                fVar.g(i4);
                fVar.y.f1525Y = j4 == 1;
                return;
            case 155:
                fVar.f1571Q = fVar.m(j4);
                return;
            case 159:
                fVar.g(i4);
                fVar.y.f1517Q = (int) j4;
                return;
            case 176:
                fVar.g(i4);
                fVar.y.n = (int) j4;
                return;
            case 179:
                if (fVar.f1610z) {
                    return;
                }
                fVar.f(i4);
                fVar.f1560E = fVar.m(j4);
                return;
            case 186:
                fVar.g(i4);
                fVar.y.f1541o = (int) j4;
                return;
            case 215:
                fVar.g(i4);
                fVar.y.d = (int) j4;
                return;
            case 231:
                fVar.f1567M = fVar.m(j4);
                return;
            case 238:
                fVar.f1578X = (int) j4;
                return;
            case 247:
                if (fVar.f1610z) {
                    return;
                }
                fVar.f(i4);
                fVar.f1561F = (int) j4;
                return;
            case 251:
                fVar.f1579Y = true;
                return;
            case 16871:
                fVar.g(i4);
                fVar.y.f1535h = (int) j4;
                return;
            case 16980:
                if (j4 == 3) {
                    return;
                }
                throw H.a(null, "ContentCompAlgo " + j4 + " not supported");
            case 17029:
                if (j4 < 1 || j4 > 2) {
                    throw H.a(null, "DocTypeReadVersion " + j4 + " not supported");
                }
                return;
            case 17143:
                if (j4 == 1) {
                    return;
                }
                throw H.a(null, "EBMLReadVersion " + j4 + " not supported");
            case 18401:
                if (j4 == 5) {
                    return;
                }
                throw H.a(null, "ContentEncAlgo " + j4 + " not supported");
            case 18408:
                if (j4 == 1) {
                    return;
                }
                throw H.a(null, "AESSettingsCipherMode " + j4 + " not supported");
            case 21420:
                fVar.f1557B = j4 + fVar.f1606s;
                return;
            case 21432:
                int i6 = (int) j4;
                fVar.g(i4);
                if (i6 == 0) {
                    fVar.y.y = 0;
                    return;
                }
                if (i6 == 1) {
                    fVar.y.y = 2;
                    return;
                } else if (i6 == 3) {
                    fVar.y.y = 1;
                    return;
                } else {
                    if (i6 != 15) {
                        return;
                    }
                    fVar.y.y = 3;
                    return;
                }
            case 21680:
                fVar.g(i4);
                fVar.y.f1543q = (int) j4;
                return;
            case 21682:
                fVar.g(i4);
                fVar.y.f1545s = (int) j4;
                return;
            case 21690:
                fVar.g(i4);
                fVar.y.f1544r = (int) j4;
                return;
            case 21930:
                fVar.g(i4);
                fVar.y.f1524X = j4 == 1;
                return;
            case 21938:
                fVar.g(i4);
                R0.e eVar = fVar.y;
                eVar.f1549z = true;
                eVar.f1542p = (int) j4;
                return;
            case 21998:
                fVar.g(i4);
                fVar.y.g = (int) j4;
                return;
            case 22186:
                fVar.g(i4);
                fVar.y.f1520T = j4;
                return;
            case 22203:
                fVar.g(i4);
                fVar.y.f1521U = j4;
                return;
            case 25188:
                fVar.g(i4);
                fVar.y.f1518R = (int) j4;
                return;
            case 30114:
                fVar.f1580Z = j4;
                return;
            case 30321:
                fVar.g(i4);
                int i7 = (int) j4;
                if (i7 == 0) {
                    fVar.y.f1546t = 0;
                    return;
                }
                if (i7 == 1) {
                    fVar.y.f1546t = 1;
                    return;
                } else if (i7 == 2) {
                    fVar.y.f1546t = 2;
                    return;
                } else {
                    if (i7 != 3) {
                        return;
                    }
                    fVar.y.f1546t = 3;
                    return;
                }
            case 2352003:
                fVar.g(i4);
                fVar.y.f1534f = (int) j4;
                return;
            case 2807729:
                fVar.f1607t = j4;
                return;
            default:
                switch (i4) {
                    case 21945:
                        fVar.g(i4);
                        int i8 = (int) j4;
                        if (i8 == 1) {
                            fVar.y.f1504C = 2;
                            return;
                        } else {
                            if (i8 != 2) {
                                return;
                            }
                            fVar.y.f1504C = 1;
                            return;
                        }
                    case 21946:
                        fVar.g(i4);
                        int iG = C0082g.g((int) j4);
                        if (iG != -1) {
                            fVar.y.f1503B = iG;
                            return;
                        }
                        return;
                    case 21947:
                        fVar.g(i4);
                        fVar.y.f1549z = true;
                        int iF = C0082g.f((int) j4);
                        if (iF != -1) {
                            fVar.y.f1502A = iF;
                            return;
                        }
                        return;
                    case 21948:
                        fVar.g(i4);
                        fVar.y.f1505D = (int) j4;
                        return;
                    case 21949:
                        fVar.g(i4);
                        fVar.y.f1506E = (int) j4;
                        return;
                    default:
                        return;
                }
        }
    }

    public void m(int i4, long j4, long j5) throws H {
        R0.f fVar = (R0.f) this.f215l;
        fVar.f1598j0.getClass();
        if (i4 == 160) {
            fVar.f1579Y = false;
            fVar.f1580Z = 0L;
            return;
        }
        if (i4 == 174) {
            R0.e eVar = new R0.e();
            eVar.n = -1;
            eVar.f1541o = -1;
            eVar.f1542p = -1;
            eVar.f1543q = -1;
            eVar.f1544r = -1;
            eVar.f1545s = 0;
            eVar.f1546t = -1;
            eVar.u = 0.0f;
            eVar.f1547v = 0.0f;
            eVar.f1548w = 0.0f;
            eVar.x = null;
            eVar.y = -1;
            eVar.f1549z = false;
            eVar.f1502A = -1;
            eVar.f1503B = -1;
            eVar.f1504C = -1;
            eVar.f1505D = 1000;
            eVar.f1506E = 200;
            eVar.f1507F = -1.0f;
            eVar.f1508G = -1.0f;
            eVar.f1509H = -1.0f;
            eVar.f1510I = -1.0f;
            eVar.f1511J = -1.0f;
            eVar.f1512K = -1.0f;
            eVar.L = -1.0f;
            eVar.f1513M = -1.0f;
            eVar.f1514N = -1.0f;
            eVar.f1515O = -1.0f;
            eVar.f1517Q = 1;
            eVar.f1518R = -1;
            eVar.f1519S = 8000;
            eVar.f1520T = 0L;
            eVar.f1521U = 0L;
            eVar.f1523W = false;
            eVar.f1525Y = true;
            eVar.f1526Z = "eng";
            fVar.y = eVar;
            eVar.f1527a = fVar.f1609w;
            return;
        }
        if (i4 == 183) {
            if (fVar.f1610z) {
                return;
            }
            fVar.f(i4);
            fVar.f1561F = -1;
            fVar.f1562G = -1L;
            fVar.f1563H = -1L;
            return;
        }
        if (i4 == 187) {
            if (fVar.f1610z) {
                return;
            }
            fVar.f(i4);
            fVar.f1560E = -9223372036854775807L;
            return;
        }
        if (i4 == 19899) {
            fVar.f1556A = -1;
            fVar.f1557B = -1L;
            return;
        }
        if (i4 == 20533) {
            fVar.g(i4);
            fVar.y.f1536i = true;
            return;
        }
        if (i4 == 21968) {
            fVar.g(i4);
            fVar.y.f1549z = true;
            return;
        }
        if (i4 == 408125543) {
            long j6 = fVar.f1606s;
            if (j6 != -1 && j6 != j4) {
                throw H.a(null, "Multiple Segment elements not supported");
            }
            fVar.f1606s = j4;
            fVar.f1605r = j5;
            return;
        }
        if (i4 == 475249515) {
            if (fVar.f1610z) {
                return;
            }
            fVar.f1559D = true;
        } else if (i4 == 524531317 && !fVar.f1610z) {
            if (fVar.d && fVar.f1566K != -1) {
                fVar.f1565J = true;
            } else {
                fVar.f1598j0.o(new B0.b(fVar.f1608v));
                fVar.f1610z = true;
            }
        }
    }

    public void n(int i4, String str) throws H {
        R0.f fVar = (R0.f) this.f215l;
        if (i4 == 134) {
            fVar.g(i4);
            fVar.y.f1531c = str;
            return;
        }
        if (i4 == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                fVar.f1609w = str.equals("webm");
                return;
            }
            throw H.a(null, "DocType " + str + " not supported");
        }
        if (i4 == 21358) {
            fVar.g(i4);
            fVar.y.f1529b = str;
        } else {
            if (i4 != 2274716) {
                return;
            }
            fVar.g(i4);
            fVar.y.f1526Z = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Type inference failed for: r7v6, types: [B3.h, kotlin.jvm.functions.Function2] */
    @Override // X3.d
    public Object o(X3.e eVar, p106z3.c cVar) throws Throwable {
        X3.a aVar;
        Throwable th;
        Y3.l lVar;
        switch (this.f214k) {
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                Object objO = ((T2.d) this.f215l).o(new C0042s(eVar, 0), cVar);
                return objO == A3.a.f67k ? objO : p097w3.h.f9088a;
            default:
                if (cVar instanceof X3.a) {
                    aVar = (X3.a) cVar;
                    int i4 = aVar.f2963q;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        aVar.f2963q = i4 - Integer.MIN_VALUE;
                    } else {
                        aVar = new X3.a(this, cVar);
                    }
                } else {
                    aVar = new X3.a(this, cVar);
                }
                Object obj = aVar.f2961o;
                A3.a aVar2 = A3.a.f67k;
                int i5 = aVar.f2963q;
                p097w3.h hVar = p097w3.h.f9088a;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    lVar = aVar.n;
                    try {
                        p095w1.g.n(obj);
                        lVar.g();
                        return hVar;
                    } catch (Throwable th2) {
                        th = th2;
                        lVar.g();
                        throw th;
                    }
                }
                p095w1.g.n(obj);
                p106z3.h hVar2 = aVar.f184l;
                K3.i.b(hVar2);
                Y3.l lVar2 = new Y3.l(eVar, hVar2);
                try {
                    aVar.n = lVar2;
                    aVar.f2963q = 1;
                    Object objInvoke = ((B3.h) this.f215l).invoke(lVar2, aVar);
                    if (objInvoke != aVar2) {
                        objInvoke = hVar;
                    }
                    if (objInvoke == aVar2) {
                        return aVar2;
                    }
                    lVar = lVar2;
                    lVar.g();
                    return hVar;
                } catch (Throwable th3) {
                    th = th3;
                    lVar = lVar2;
                    lVar.g();
                    throw th;
                }
        }
    }

    @Override // h3.h
    public void onCancel() {
        ((M2.g) this.f215l).f1237l.f1222s = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // h3.n
    public void onMethodCall(h3.m mVar, o oVar) throws UnknownHostException {
        String hostAddress;
        String hostAddress2;
        Inet4Address dhcpServerAddress;
        switch (this.f214k) {
            case 11:
                if ("check".equals(mVar.f5976a)) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) ((l) this.f215l).f215l;
                    ((M2.f) oVar).c(j(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
                } else {
                    ((M2.f) oVar).a();
                }
                break;
            default:
                T2.d dVar = (T2.d) this.f215l;
                WifiManager wifiManager = (WifiManager) dVar.f2005l;
                K3.i.e(mVar, "call");
                String str = mVar.f5976a;
                if (str != null) {
                    String hostAddress3 = null;
                    switch (str.hashCode()) {
                        case -1560837844:
                            if (str.equals("wifiBroadcast")) {
                                List<InterfaceAddress> interfaceAddresses = NetworkInterface.getByInetAddress(InetAddress.getByName(dVar.p())).getInterfaceAddresses();
                                K3.i.d(interfaceAddresses, "getInterfaceAddresses(...)");
                                for (InterfaceAddress interfaceAddress : interfaceAddresses) {
                                    if (!interfaceAddress.getAddress().isLoopbackAddress() && interfaceAddress.getBroadcast() != null) {
                                        hostAddress3 = interfaceAddress.getBroadcast().getHostAddress();
                                        ((M2.f) oVar).c(hostAddress3);
                                        break;
                                    }
                                }
                                ((M2.f) oVar).c(hostAddress3);
                            }
                            break;
                        case -1340798144:
                            if (str.equals("wifiName")) {
                                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                                K3.i.d(connectionInfo, "getConnectionInfo(...)");
                                ((M2.f) oVar).c(connectionInfo.getSSID());
                            }
                            break;
                        case -989025832:
                            if (str.equals("wifiIPv6Address")) {
                                Iterator<InterfaceAddress> it = NetworkInterface.getByInetAddress(InetAddress.getByName(dVar.p())).getInterfaceAddresses().iterator();
                                while (it.hasNext()) {
                                    InetAddress address = it.next().getAddress();
                                    if (!address.isLoopbackAddress() && (address instanceof Inet6Address) && (hostAddress = ((Inet6Address) address).getHostAddress()) != null) {
                                        hostAddress3 = ((String[]) T3.o.h0(hostAddress, new String[]{"%"}, 6).toArray(new String[0]))[0];
                                        ((M2.f) oVar).c(hostAddress3);
                                        break;
                                    }
                                }
                                ((M2.f) oVar).c(hostAddress3);
                            }
                            break;
                        case 183655511:
                            if (str.equals("wifiSubmask")) {
                                InetAddress byName = InetAddress.getByName(dVar.p());
                                K3.i.b(byName);
                                for (InterfaceAddress interfaceAddress2 : NetworkInterface.getByInetAddress(byName).getInterfaceAddresses()) {
                                    if (!interfaceAddress2.getAddress().isLoopbackAddress() && (interfaceAddress2.getAddress() instanceof Inet4Address)) {
                                        int i4 = Integer.MIN_VALUE;
                                        for (int networkPrefixLength = interfaceAddress2.getNetworkPrefixLength() - 1; networkPrefixLength > 0; networkPrefixLength--) {
                                            i4 >>= 1;
                                        }
                                        InetAddress byName2 = InetAddress.getByName(((i4 >> 24) & 255) + "." + ((i4 >> 16) & 255) + "." + ((i4 >> 8) & 255) + "." + (i4 & 255));
                                        if (byName2 != null) {
                                            hostAddress2 = byName2.getHostAddress();
                                            K3.i.b(hostAddress2);
                                            ((M2.f) oVar).c(hostAddress2);
                                            break;
                                        }
                                    }
                                }
                                hostAddress2 = "";
                                ((M2.f) oVar).c(hostAddress2);
                            }
                            break;
                        case 1373405384:
                            if (str.equals("wifiBSSID")) {
                                WifiInfo connectionInfo2 = wifiManager.getConnectionInfo();
                                K3.i.d(connectionInfo2, "getConnectionInfo(...)");
                                ((M2.f) oVar).c(connectionInfo2.getBSSID());
                            }
                            break;
                        case 1674251141:
                            if (str.equals("wifiGatewayAddress")) {
                                if (Build.VERSION.SDK_INT >= 31) {
                                    ConnectivityManager connectivityManager2 = (ConnectivityManager) dVar.f2006m;
                                    LinkProperties linkProperties = connectivityManager2 != null ? connectivityManager2.getLinkProperties(connectivityManager2.getActiveNetwork()) : null;
                                    if (linkProperties != null && (dhcpServerAddress = linkProperties.getDhcpServerAddress()) != null) {
                                        hostAddress3 = dhcpServerAddress.getHostAddress();
                                    }
                                } else {
                                    DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
                                    Integer numValueOf = dhcpInfo != null ? Integer.valueOf(dhcpInfo.gateway) : null;
                                    if (numValueOf != null) {
                                        hostAddress3 = T2.d.i(numValueOf.intValue());
                                    }
                                }
                                ((M2.f) oVar).c(hostAddress3);
                            }
                            break;
                        case 1756715352:
                            if (str.equals("wifiIPAddress")) {
                                ((M2.f) oVar).c(dVar.p());
                            }
                            break;
                    }
                }
                ((M2.f) oVar).a();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    public void p(k0 k0Var) {
        Object objA;
        Object obj;
        K3.i.e(k0Var, "newState");
        q qVar = (q) this.f215l;
        do {
            objA = qVar.a();
            k0 k0Var2 = (k0) objA;
            if (k0Var2 instanceof c0 ? true : K3.i.a(k0Var2, l0.f833b)) {
                obj = k0Var;
            } else if (k0Var2 instanceof C0027c) {
                int i4 = k0Var.f824a;
                int i5 = k0Var2.f824a;
                obj = k0Var2;
                if (i4 > i5) {
                    obj = k0Var;
                }
            } else {
                boolean z4 = k0Var2 instanceof a0;
                obj = k0Var2;
                if (!z4) {
                    throw new Q1.a();
                }
            }
            Y.a aVar = Y3.k.f3184a;
            if (objA == null) {
                objA = aVar;
            }
            if (obj == null) {
                obj = aVar;
            }
        } while (!qVar.d(objA, obj));
    }

    @Override // W0.d
    public List r(long j4) {
        return j4 >= 0 ? (List) this.f215l : Collections.EMPTY_LIST;
    }

    @Override // h3.h
    public void s(Object obj, h3.g gVar) {
        ((M2.g) this.f215l).f1237l.f1222s = gVar;
    }

    @Override // W0.d
    public int x() {
        return 1;
    }

    public /* synthetic */ l(int i4, boolean z4) {
        this.f214k = i4;
    }

    public l(int i4) {
        this.f214k = i4;
        switch (i4) {
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f215l = new q(l0.f833b);
                break;
            case 20:
                this.f215l = new C0088m();
                break;
            default:
                this.f215l = new AtomicInteger(0);
                break;
        }
    }

    public l(boolean z4) {
        this.f214k = 9;
        this.f215l = new AtomicBoolean(z4);
    }

    public l(TextView textView) {
        this.f214k = 14;
        this.f215l = new Q.g(textView);
    }

    public l(AbstractC0253m abstractC0253m) {
        this.f214k = 13;
        this.f215l = new T2.d(abstractC0253m);
    }

    public l(UUID uuid, int i4, byte[] bArr, UUID[] uuidArr) {
        this.f214k = 19;
        this.f215l = uuid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(Function2 function2) {
        this.f214k = 27;
        this.f215l = (B3.h) function2;
    }
}
