package T0;

import U.C0090o;
import U.E;
import U.F;
import U.G;
import X.AbstractC0126a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import p091v2.I;
import p104z0.C;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f1963a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static byte[] a(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static String b(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        boolean z4 = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = ((A) it.next()).f1827a.g.n;
            if (G.m(str2)) {
                return "video/mp4";
            }
            if (G.i(str2)) {
                z4 = true;
            } else if (G.k(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z4) {
            return "audio/mp4";
        }
        return str != null ? str : "application/mp4";
    }

    public static boolean c(int i4, boolean z4) {
        if ((i4 >>> 8) == 3368816) {
            return true;
        }
        if (i4 == 1751476579 && z4) {
            return true;
        }
        for (int i5 = 0; i5 < 29; i5++) {
            if (f1963a[i5] == i4) {
                return true;
            }
        }
        return false;
    }

    public static N0.e d(int i4, X.s sVar) {
        int iM = sVar.m();
        if (sVar.m() == 1684108385) {
            sVar.N(8);
            String strV = sVar.v(iM - 16);
            return new N0.e("und", strV, strV);
        }
        AbstractC0126a.s("MetadataUtil", "Failed to parse comment attribute: " + Y.f.c(i4));
        return null;
    }

    public static N0.a e(X.s sVar) {
        String str;
        int iM = sVar.m();
        if (sVar.m() != 1684108385) {
            AbstractC0126a.s("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM2 = sVar.m();
        byte[] bArr = j.f1864a;
        int i4 = iM2 & 16777215;
        if (i4 == 13) {
            str = "image/jpeg";
        } else {
            str = i4 == 14 ? "image/png" : null;
        }
        if (str == null) {
            A2.j.s("Unrecognized cover art flags: ", i4, "MetadataUtil");
            return null;
        }
        sVar.N(4);
        int i5 = iM - 16;
        byte[] bArr2 = new byte[i5];
        sVar.k(bArr2, 0, i5);
        return new N0.a(str, null, 3, bArr2);
    }

    public static N0.n f(int i4, X.s sVar, String str) {
        int iM = sVar.m();
        if (sVar.m() == 1684108385 && iM >= 22) {
            sVar.N(10);
            int iG = sVar.G();
            if (iG > 0) {
                String strI = A2.j.i(iG, "");
                int iG2 = sVar.G();
                if (iG2 > 0) {
                    strI = strI + "/" + iG2;
                }
                return new N0.n(str, null, I.n(strI));
            }
        }
        AbstractC0126a.s("MetadataUtil", "Failed to parse index/count attribute: " + Y.f.c(i4));
        return null;
    }

    public static int g(X.s sVar) {
        int iM = sVar.m();
        if (sVar.m() == 1684108385) {
            sVar.N(8);
            int i4 = iM - 16;
            if (i4 == 1) {
                return sVar.z();
            }
            if (i4 == 2) {
                return sVar.G();
            }
            if (i4 == 3) {
                return sVar.C();
            }
            if (i4 == 4 && (sVar.j() & 128) == 0) {
                return sVar.D();
            }
        }
        AbstractC0126a.s("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static N0.i h(int i4, String str, X.s sVar, boolean z4, boolean z5) {
        int iG = g(sVar);
        if (z5) {
            iG = Math.min(1, iG);
        }
        if (iG >= 0) {
            return z4 ? new N0.n(str, null, I.n(Integer.toString(iG))) : new N0.e("und", str, Integer.toString(iG));
        }
        AbstractC0126a.s("MetadataUtil", "Failed to parse uint8 attribute: " + Y.f.c(i4));
        return null;
    }

    public static C1.l i(byte[] bArr) {
        UUID[] uuidArr;
        X.s sVar = new X.s(bArr);
        if (sVar.f2800c < 32) {
            return null;
        }
        sVar.M(0);
        int iA = sVar.a();
        int iM = sVar.m();
        if (iM != iA) {
            AbstractC0126a.s("PsshAtomUtil", "Advertised atom size (" + iM + ") does not match buffer size: " + iA);
            return null;
        }
        int iM2 = sVar.m();
        if (iM2 != 1886614376) {
            A2.j.s("Atom type is not pssh: ", iM2, "PsshAtomUtil");
            return null;
        }
        int iE = j.e(sVar.m());
        if (iE > 1) {
            A2.j.s("Unsupported pssh version: ", iE, "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(sVar.t(), sVar.t());
        if (iE == 1) {
            int iD = sVar.D();
            uuidArr = new UUID[iD];
            for (int i4 = 0; i4 < iD; i4++) {
                uuidArr[i4] = new UUID(sVar.t(), sVar.t());
            }
        } else {
            uuidArr = null;
        }
        int iD2 = sVar.D();
        int iA2 = sVar.a();
        if (iD2 == iA2) {
            byte[] bArr2 = new byte[iD2];
            sVar.k(bArr2, 0, iD2);
            return new C1.l(uuid, iE, bArr2, uuidArr);
        }
        AbstractC0126a.s("PsshAtomUtil", "Atom data size (" + iD2 + ") does not match the bytes left: " + iA2);
        return null;
    }

    public static N0.n j(int i4, X.s sVar, String str) {
        int iM = sVar.m();
        if (sVar.m() == 1684108385) {
            sVar.N(8);
            return new N0.n(str, null, I.n(sVar.v(iM - 16)));
        }
        AbstractC0126a.s("MetadataUtil", "Failed to parse text attribute: " + Y.f.c(i4));
        return null;
    }

    public static void k(int i4, F f3, C0090o c0090o, F f5, F... fArr) {
        if (f5 == null) {
            f5 = new F(new E[0]);
        }
        if (f3 != null) {
            p091v2.F fI = I.i();
            for (E e5 : f3.f2074a) {
                if (Y.b.class.isAssignableFrom(e5.getClass())) {
                    fI.b((E) Y.b.class.cast(e5));
                }
            }
            p091v2.G gListIterator = fI.f().listIterator(0);
            while (gListIterator.hasNext()) {
                Y.b bVar = (Y.b) gListIterator.next();
                if (!bVar.f3016a.equals("com.android.capture.fps") || i4 == 2) {
                    f5 = f5.a(bVar);
                }
            }
        }
        for (F f6 : fArr) {
            f5 = f5.b(f6);
        }
        if (f5.f2074a.length > 0) {
            c0090o.f2228k = f5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0163  */
    /* JADX WARN: Code duplicated, block: B:104:0x0166  */
    /* JADX WARN: Code duplicated, block: B:106:0x0169 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:97:0x015a  */
    /* JADX WARN: Code duplicated, block: B:99:0x015d  */
    /* JADX WARN: Multi-variable type inference failed */
    public static C l(p104z0.p pVar, boolean z4, boolean z5) {
        C c5;
        int i4;
        int i5;
        long j4;
        int i6;
        int[] iArr;
        long length = pVar.getLength();
        long j5 = -1;
        long j6 = 4096;
        if (length != -1 && length <= 4096) {
            j6 = length;
        }
        int i7 = (int) j6;
        X.s sVar = new X.s(64);
        int i8 = 0;
        int i9 = 0;
        boolean z6 = false;
        while (true) {
            if (i9 < i7) {
                sVar.J(8);
                boolean z7 = true;
                if (pVar.y(sVar.f2798a, i8, 8, true)) {
                    long jB = sVar.B();
                    int iM = sVar.m();
                    if (jB == 1) {
                        j5 = j5;
                        pVar.D(sVar.f2798a, 8, 8);
                        i5 = 16;
                        sVar.L(16);
                        jB = sVar.t();
                        i9 = i9;
                    } else {
                        j5 = j5;
                        if (jB == 0) {
                            long length2 = pVar.getLength();
                            if (length2 != j5) {
                                jB = (length2 - pVar.B()) + ((long) 8);
                            }
                        }
                        i5 = 8;
                    }
                    long j7 = jB;
                    c5 = null;
                    long j8 = i5;
                    if (j7 < j8) {
                        if (iM != 1718773093 || i5 != 8) {
                            return new C0075a(j7, iM, i5);
                        }
                        j7 = j8;
                    }
                    int i10 = i9 + i5;
                    if (iM == 1836019574) {
                        i7 += (int) j7;
                        if (length != -1 && i7 > length) {
                            i7 = (int) length;
                        }
                        i9 = i10;
                        i8 = 0;
                    } else {
                        if (iM == 1953653099 || iM == 1835297121 || iM == 1835626086) {
                            j4 = length;
                            i6 = 0;
                            i9 = i10;
                        } else if (iM == 1836019558 || iM == 1836475768) {
                            i4 = 1;
                        } else {
                            if (iM == 1835295092) {
                                z6 = true;
                            }
                            if (iM != 1937007212 || j7 <= 1000000) {
                                j4 = length;
                                if ((((long) i10) + j7) - j8 < i7) {
                                    int i11 = (int) (j7 - j8);
                                    i9 = i10 + i11;
                                    if (iM != 1718909296) {
                                        i6 = 0;
                                        if (i11 != 0) {
                                            pVar.E(i11);
                                        }
                                    } else {
                                        if (i11 < 8) {
                                            return new C0075a(i11, iM, 8);
                                        }
                                        sVar.J(i11);
                                        i6 = 0;
                                        pVar.D(sVar.f2798a, 0, i11);
                                        int iM2 = sVar.m();
                                        if (c(iM2, z5)) {
                                            z6 = true;
                                        }
                                        sVar.N(4);
                                        int iA = sVar.a() / 4;
                                        if (!z6 && iA > 0) {
                                            iArr = new int[iA];
                                            int i12 = 0;
                                            while (true) {
                                                if (i12 >= iA) {
                                                    z7 = z6;
                                                    break;
                                                }
                                                int iM3 = sVar.m();
                                                iArr[i12] = iM3;
                                                if (c(iM3, z5)) {
                                                    break;
                                                }
                                                i12++;
                                            }
                                        } else {
                                            z7 = z6;
                                            iArr = c5;
                                        }
                                        if (!z7) {
                                            return new D.b(iArr, iM2);
                                        }
                                        z6 = z7;
                                    }
                                }
                            }
                            i4 = 0;
                        }
                        i8 = i6;
                        length = j4;
                    }
                }
                if (!z6) {
                    return t.f1956k;
                }
                if (z4 != i4) {
                    return i4 != 0 ? p.f1919l : p.f1920m;
                }
                return c5;
            }
            c5 = null;
            i4 = i8;
            if (!z6) {
                return t.f1956k;
            }
            if (z4 != i4) {
                if (i4 != 0) {
                }
            }
            return c5;
        }
    }
}
