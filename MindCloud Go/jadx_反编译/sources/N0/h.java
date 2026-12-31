package N0;

import X.AbstractC0126a;
import X.G;
import X.r;
import X.s;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p091v2.F;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends d4.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A0.a f1276c = new A0.a(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.a f1277b;

    public h(A0.a aVar) {
        this.f1277b = aVar;
    }

    public static a d0(s sVar, int i4, int i5) {
        int iV0;
        String strConcat;
        int iZ = sVar.z();
        Charset charsetS0 = s0(iZ);
        int i6 = i4 - 1;
        byte[] bArr = new byte[i6];
        sVar.k(bArr, 0, i6);
        if (i5 == 2) {
            strConcat = "image/" + k2.a.R(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iV0 = 2;
        } else {
            iV0 = v0(bArr, 0);
            String strR = k2.a.R(new String(bArr, 0, iV0, StandardCharsets.ISO_8859_1));
            strConcat = strR.indexOf(47) == -1 ? "image/".concat(strR) : strR;
        }
        int i7 = bArr[iV0 + 1] & 255;
        int i8 = iV0 + 2;
        int iU0 = u0(bArr, i8, iZ);
        String str = new String(bArr, i8, iU0 - i8, charsetS0);
        int iR0 = r0(iZ) + iU0;
        return new a(strConcat, str, i7, i6 <= iR0 ? G.f2731b : Arrays.copyOfRange(bArr, iR0, i6));
    }

    public static c e0(s sVar, int i4, int i5, boolean z4, int i6, A0.a aVar) throws Throwable {
        int i7 = sVar.f2799b;
        int iV0 = v0(sVar.f2798a, i7);
        String str = new String(sVar.f2798a, i7, iV0 - i7, StandardCharsets.ISO_8859_1);
        sVar.M(iV0 + 1);
        int iM = sVar.m();
        int iM2 = sVar.m();
        long jB = sVar.B();
        if (jB == 4294967295L) {
            jB = -1;
        }
        long jB2 = sVar.B();
        long j4 = jB2 == 4294967295L ? -1L : jB2;
        ArrayList arrayList = new ArrayList();
        int i8 = i7 + i4;
        while (sVar.f2799b < i8) {
            i iVarH0 = h0(i5, sVar, z4, i6, aVar);
            if (iVarH0 != null) {
                arrayList.add(iVarH0);
            }
        }
        return new c(str, iM, iM2, jB, j4, (i[]) arrayList.toArray(new i[0]));
    }

    public static d f0(s sVar, int i4, int i5, boolean z4, int i6, A0.a aVar) throws Throwable {
        int i7 = sVar.f2799b;
        int iV0 = v0(sVar.f2798a, i7);
        String str = new String(sVar.f2798a, i7, iV0 - i7, StandardCharsets.ISO_8859_1);
        sVar.M(iV0 + 1);
        int iZ = sVar.z();
        boolean z5 = (iZ & 2) != 0;
        boolean z6 = (iZ & 1) != 0;
        int iZ2 = sVar.z();
        String[] strArr = new String[iZ2];
        for (int i8 = 0; i8 < iZ2; i8++) {
            int i9 = sVar.f2799b;
            int iV1 = v0(sVar.f2798a, i9);
            strArr[i8] = new String(sVar.f2798a, i9, iV1 - i9, StandardCharsets.ISO_8859_1);
            sVar.M(iV1 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i10 = i7 + i4;
        while (sVar.f2799b < i10) {
            i iVarH0 = h0(i5, sVar, z4, i6, aVar);
            if (iVarH0 != null) {
                arrayList.add(iVarH0);
            }
        }
        return new d(str, z5, z6, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    public static e g0(int i4, s sVar) {
        if (i4 < 4) {
            return null;
        }
        int iZ = sVar.z();
        Charset charsetS0 = s0(iZ);
        byte[] bArr = new byte[3];
        sVar.k(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i5 = i4 - 4;
        byte[] bArr2 = new byte[i5];
        sVar.k(bArr2, 0, i5);
        int iU0 = u0(bArr2, 0, iZ);
        String str2 = new String(bArr2, 0, iU0, charsetS0);
        int iR0 = r0(iZ) + iU0;
        return new e(str, str2, l0(bArr2, iR0, u0(bArr2, iR0, iZ), charsetS0));
    }

    /* JADX WARN: Code duplicated, block: B:153:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:177:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:183:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:185:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:191:0x020c A[Catch: all -> 0x012c, Exception -> 0x012f, OutOfMemoryError -> 0x0132, TRY_LEAVE, TryCatch #3 {Exception -> 0x012f, OutOfMemoryError -> 0x0132, all -> 0x012c, blocks: (B:107:0x0126, B:115:0x0137, B:122:0x014d, B:124:0x0155, B:132:0x016f, B:141:0x0187, B:152:0x01a2, B:159:0x01b4, B:182:0x01f2, B:190:0x0207, B:191:0x020c), top: B:205:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:198:0x022e  */
    /* JADX WARN: Instruction removed from duplicated block: B:198:0x022e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable] */
    public static i h0(int i4, s sVar, boolean z4, int i5, A0.a aVar) throws Throwable {
        int iD;
        i iVar;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        Object obj;
        i iVar2;
        ?? r4;
        i bVar;
        boolean z10;
        int i6 = i4;
        s sVar2 = sVar;
        int iZ = sVar2.z();
        int iZ2 = sVar2.z();
        int iZ3 = sVar2.z();
        int iZ4 = i6 >= 3 ? sVar2.z() : 0;
        if (i6 == 4) {
            iD = sVar2.D();
            if (!z4) {
                iD = (((iD >> 24) & 255) << 21) | (iD & 255) | (((iD >> 8) & 255) << 7) | (((iD >> 16) & 255) << 14);
            }
        } else {
            iD = i6 == 3 ? sVar2.D() : sVar2.C();
        }
        int iG = i6 >= 3 ? sVar2.G() : 0;
        if (iZ == 0 && iZ2 == 0 && iZ3 == 0 && iZ4 == 0 && iD == 0 && iG == 0) {
            sVar2.M(sVar2.f2800c);
            return null;
        }
        int i7 = sVar2.f2799b + iD;
        if (i7 > sVar2.f2800c) {
            AbstractC0126a.s("Id3Decoder", "Frame size exceeds remaining tag data");
            sVar2.M(sVar2.f2800c);
            return null;
        }
        if (aVar != null) {
            switch (aVar.f4k) {
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                    iVar = null;
                    break;
                default:
                    iVar = null;
                    z10 = (iZ == 67 && iZ2 == 79 && iZ3 == 77 && (iZ4 == 77 || i6 == 2)) || (iZ == 77 && iZ2 == 76 && iZ3 == 76 && (iZ4 == 84 || i6 == 2));
                    break;
            }
            if (!z10) {
                sVar2.M(i7);
                return iVar;
            }
        } else {
            iVar = null;
        }
        if (i6 == 3) {
            z5 = (iG & 128) != 0;
            z8 = (iG & 64) != 0;
            z9 = false;
            z7 = (iG & 32) != 0;
            z6 = z5;
        } else if (i6 == 4) {
            boolean z11 = (iG & 64) != 0;
            boolean z12 = (iG & 8) != 0;
            z8 = (iG & 4) != 0;
            z9 = (iG & 2) != 0;
            z6 = (iG & 1) != 0;
            boolean z13 = z12;
            z7 = z11;
            z5 = z13;
        } else {
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
        }
        if (z5 || z8) {
            AbstractC0126a.s("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            sVar2.M(i7);
            return iVar;
        }
        if (z7) {
            iD--;
            sVar2.N(1);
        }
        if (z6) {
            iD -= 4;
            sVar2.N(4);
        }
        if (z9) {
            iD = w0(iD, sVar2);
        }
        int i8 = iD;
        try {
            if (iZ == 84 && iZ2 == 88 && iZ3 == 88 && (i6 == 2 || iZ4 == 88)) {
                bVar = o0(i8, sVar2);
            } else if (iZ == 84) {
                bVar = m0(i8, sVar2, t0(i6, iZ, iZ2, iZ3, iZ4));
            } else if (iZ == 87 && iZ2 == 88 && iZ3 == 88 && (i6 == 2 || iZ4 == 88)) {
                bVar = q0(i8, sVar2);
            } else if (iZ == 87) {
                bVar = p0(i8, sVar2, t0(i6, iZ, iZ2, iZ3, iZ4));
            } else if (iZ == 80 && iZ2 == 82 && iZ3 == 73 && iZ4 == 86) {
                bVar = k0(i8, sVar2);
            } else {
                if (iZ != 71 || iZ2 != 69 || iZ3 != 79 || (iZ4 != 66 && i6 != 2)) {
                    if (i6 == 2) {
                        if (iZ == 80 && iZ2 == 73 && iZ3 == 67) {
                            bVar = d0(sVar2, i8, i6);
                        } else if (iZ != 67 && iZ2 == 79 && iZ3 == 77 && (iZ4 == 77 || i6 == 2)) {
                            bVar = g0(i8, sVar2);
                        } else if (iZ != 67 && iZ2 == 72 && iZ3 == 65 && iZ4 == 80) {
                            try {
                                bVar = e0(sVar2, i8, i6, z4, i5, aVar);
                                i6 = i4;
                                sVar2 = sVar;
                            } catch (Exception e5) {
                                e = e5;
                                i6 = i4;
                                sVar2 = sVar;
                                obj = e;
                                sVar2.M(i7);
                                iVar2 = iVar;
                                r4 = obj;
                            } catch (OutOfMemoryError e6) {
                                e = e6;
                                i6 = i4;
                                sVar2 = sVar;
                                obj = e;
                                sVar2.M(i7);
                                iVar2 = iVar;
                                r4 = obj;
                            } catch (Throwable th) {
                                th = th;
                                sVar2 = sVar;
                                sVar2.M(i7);
                                throw th;
                            }
                        } else if (iZ != 67 && iZ2 == 84 && iZ3 == 79 && iZ4 == 67) {
                            i6 = i4;
                            sVar2 = sVar;
                            bVar = f0(sVar2, i8, i6, z4, i5, aVar);
                        } else {
                            i6 = i4;
                            sVar2 = sVar;
                            if (iZ != 77 && iZ2 == 76 && iZ3 == 76 && iZ4 == 84) {
                                bVar = j0(i8, sVar2);
                            } else {
                                String strT0 = t0(i6, iZ, iZ2, iZ3, iZ4);
                                byte[] bArr = new byte[i8];
                                sVar2.k(bArr, 0, i8);
                                bVar = new b(bArr, strT0);
                            }
                        }
                        sVar2.M(i7);
                        iVar2 = bVar;
                        r4 = iVar;
                    } else if (iZ == 65 && iZ2 == 80 && iZ3 == 73 && iZ4 == 67) {
                        bVar = d0(sVar2, i8, i6);
                    } else {
                        if (iZ != 67) {
                            if (iZ != 67) {
                            }
                            if (iZ != 67) {
                                i6 = i4;
                                sVar2 = sVar;
                                if (iZ != 77) {
                                    String strT1 = t0(i6, iZ, iZ2, iZ3, iZ4);
                                    byte[] bArr2 = new byte[i8];
                                    sVar2.k(bArr2, 0, i8);
                                    bVar = new b(bArr2, strT1);
                                } else {
                                    String strT2 = t0(i6, iZ, iZ2, iZ3, iZ4);
                                    byte[] bArr3 = new byte[i8];
                                    sVar2.k(bArr3, 0, i8);
                                    bVar = new b(bArr3, strT2);
                                }
                            } else {
                                i6 = i4;
                                sVar2 = sVar;
                                if (iZ != 77) {
                                    String strT3 = t0(i6, iZ, iZ2, iZ3, iZ4);
                                    byte[] bArr4 = new byte[i8];
                                    sVar2.k(bArr4, 0, i8);
                                    bVar = new b(bArr4, strT3);
                                } else {
                                    String strT4 = t0(i6, iZ, iZ2, iZ3, iZ4);
                                    byte[] bArr5 = new byte[i8];
                                    sVar2.k(bArr5, 0, i8);
                                    bVar = new b(bArr5, strT4);
                                }
                            }
                        } else {
                            if (iZ != 67) {
                            }
                            if (iZ != 67) {
                                i6 = i4;
                                sVar2 = sVar;
                                if (iZ != 77) {
                                    String strT5 = t0(i6, iZ, iZ2, iZ3, iZ4);
                                    byte[] bArr6 = new byte[i8];
                                    sVar2.k(bArr6, 0, i8);
                                    bVar = new b(bArr6, strT5);
                                } else {
                                    String strT6 = t0(i6, iZ, iZ2, iZ3, iZ4);
                                    byte[] bArr7 = new byte[i8];
                                    sVar2.k(bArr7, 0, i8);
                                    bVar = new b(bArr7, strT6);
                                }
                            } else {
                                i6 = i4;
                                sVar2 = sVar;
                                if (iZ != 77) {
                                    String strT7 = t0(i6, iZ, iZ2, iZ3, iZ4);
                                    byte[] bArr8 = new byte[i8];
                                    sVar2.k(bArr8, 0, i8);
                                    bVar = new b(bArr8, strT7);
                                } else {
                                    String strT8 = t0(i6, iZ, iZ2, iZ3, iZ4);
                                    byte[] bArr9 = new byte[i8];
                                    sVar2.k(bArr9, 0, i8);
                                    bVar = new b(bArr9, strT8);
                                }
                            }
                        }
                        sVar2.M(i7);
                        iVar2 = bVar;
                        r4 = iVar;
                    }
                    if (iVar2 == null) {
                        AbstractC0126a.t("Id3Decoder", "Failed to decode frame: id=" + t0(i6, iZ, iZ2, iZ3, iZ4) + ", frameSize=" + i8, r4);
                    }
                    return iVar2;
                }
                bVar = i0(i8, sVar2);
            }
            sVar2.M(i7);
            iVar2 = bVar;
            r4 = iVar;
        } catch (Exception e7) {
            obj = e7;
        } catch (OutOfMemoryError e8) {
            obj = e8;
        } catch (Throwable th2) {
            th = th2;
        }
        if (iVar2 == null) {
            AbstractC0126a.t("Id3Decoder", "Failed to decode frame: id=" + t0(i6, iZ, iZ2, iZ3, iZ4) + ", frameSize=" + i8, r4);
        }
        return iVar2;
    }

    public static f i0(int i4, s sVar) {
        int iZ = sVar.z();
        Charset charsetS0 = s0(iZ);
        int i5 = i4 - 1;
        byte[] bArr = new byte[i5];
        sVar.k(bArr, 0, i5);
        int iV0 = v0(bArr, 0);
        String strN = U.G.n(new String(bArr, 0, iV0, StandardCharsets.ISO_8859_1));
        int i6 = iV0 + 1;
        int iU0 = u0(bArr, i6, iZ);
        String strL0 = l0(bArr, i6, iU0, charsetS0);
        int iR0 = r0(iZ) + iU0;
        int iU1 = u0(bArr, iR0, iZ);
        String strL1 = l0(bArr, iR0, iU1, charsetS0);
        int iR1 = r0(iZ) + iU1;
        return new f(strN, strL0, strL1, i5 <= iR1 ? G.f2731b : Arrays.copyOfRange(bArr, iR1, i5));
    }

    public static l j0(int i4, s sVar) {
        int iG = sVar.G();
        int iC = sVar.C();
        int iC2 = sVar.C();
        int iZ = sVar.z();
        int iZ2 = sVar.z();
        r rVar = new r();
        rVar.o(sVar);
        int i5 = ((i4 - 10) * 8) / (iZ + iZ2);
        int[] iArr = new int[i5];
        int[] iArr2 = new int[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = rVar.i(iZ);
            int i8 = rVar.i(iZ2);
            iArr[i6] = i7;
            iArr2[i6] = i8;
        }
        return new l(iG, iC, iC2, iArr, iArr2);
    }

    public static m k0(int i4, s sVar) {
        byte[] bArr = new byte[i4];
        sVar.k(bArr, 0, i4);
        int iV0 = v0(bArr, 0);
        String str = new String(bArr, 0, iV0, StandardCharsets.ISO_8859_1);
        int i5 = iV0 + 1;
        return new m(i4 <= i5 ? G.f2731b : Arrays.copyOfRange(bArr, i5, i4), str);
    }

    public static String l0(byte[] bArr, int i4, int i5, Charset charset) {
        return (i5 <= i4 || i5 > bArr.length) ? "" : new String(bArr, i4, i5 - i4, charset);
    }

    public static n m0(int i4, s sVar, String str) {
        if (i4 < 1) {
            return null;
        }
        int iZ = sVar.z();
        int i5 = i4 - 1;
        byte[] bArr = new byte[i5];
        sVar.k(bArr, 0, i5);
        return new n(str, null, n0(bArr, iZ, 0));
    }

    public static a0 n0(byte[] bArr, int i4, int i5) {
        if (i5 >= bArr.length) {
            return I.n("");
        }
        F fI = I.i();
        int iU0 = u0(bArr, i5, i4);
        while (i5 < iU0) {
            fI.b(new String(bArr, i5, iU0 - i5, s0(i4)));
            i5 = r0(i4) + iU0;
            iU0 = u0(bArr, i5, i4);
        }
        a0 a0VarF = fI.f();
        return a0VarF.isEmpty() ? I.n("") : a0VarF;
    }

    public static n o0(int i4, s sVar) {
        if (i4 < 1) {
            return null;
        }
        int iZ = sVar.z();
        int i5 = i4 - 1;
        byte[] bArr = new byte[i5];
        sVar.k(bArr, 0, i5);
        int iU0 = u0(bArr, 0, iZ);
        return new n("TXXX", new String(bArr, 0, iU0, s0(iZ)), n0(bArr, iZ, r0(iZ) + iU0));
    }

    public static o p0(int i4, s sVar, String str) {
        byte[] bArr = new byte[i4];
        sVar.k(bArr, 0, i4);
        return new o(str, null, new String(bArr, 0, v0(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    public static o q0(int i4, s sVar) {
        if (i4 < 1) {
            return null;
        }
        int iZ = sVar.z();
        int i5 = i4 - 1;
        byte[] bArr = new byte[i5];
        sVar.k(bArr, 0, i5);
        int iU0 = u0(bArr, 0, iZ);
        String str = new String(bArr, 0, iU0, s0(iZ));
        int iR0 = r0(iZ) + iU0;
        return new o("WXXX", str, l0(bArr, iR0, v0(bArr, iR0), StandardCharsets.ISO_8859_1));
    }

    public static int r0(int i4) {
        return (i4 == 0 || i4 == 3) ? 1 : 2;
    }

    public static Charset s0(int i4) {
        if (i4 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i4 != 2) {
            return i4 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    public static String t0(int i4, int i5, int i6, int i7, int i8) {
        return i4 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8));
    }

    public static int u0(byte[] bArr, int i4, int i5) {
        int iV0 = v0(bArr, i4);
        if (i5 == 0 || i5 == 3) {
            return iV0;
        }
        while (iV0 < bArr.length - 1) {
            if ((iV0 - i4) % 2 == 0 && bArr[iV0 + 1] == 0) {
                return iV0;
            }
            iV0 = v0(bArr, iV0 + 1);
        }
        return bArr.length;
    }

    public static int v0(byte[] bArr, int i4) {
        while (i4 < bArr.length) {
            if (bArr[i4] == 0) {
                return i4;
            }
            i4++;
        }
        return bArr.length;
    }

    public static int w0(int i4, s sVar) {
        byte[] bArr = sVar.f2798a;
        int i5 = sVar.f2799b;
        int i6 = i5;
        while (true) {
            int i7 = i6 + 1;
            if (i7 >= i5 + i4) {
                return i4;
            }
            if ((bArr[i6] & 255) == 255 && bArr[i7] == 0) {
                System.arraycopy(bArr, i6 + 2, bArr, i7, (i4 - (i6 - i5)) - 2);
                i4--;
            }
            i6 = i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007a A[PHI: r3
      0x007a: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0087, B:33:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean x0(s sVar, int i4, int i5, boolean z4) {
        int iC;
        long jC;
        int iG;
        int i6;
        int i7 = sVar.f2799b;
        while (true) {
            try {
                boolean z5 = true;
                if (sVar.a() < i5) {
                    sVar.M(i7);
                    return true;
                }
                if (i4 >= 3) {
                    iC = sVar.m();
                    jC = sVar.B();
                    iG = sVar.G();
                } else {
                    iC = sVar.C();
                    jC = sVar.C();
                    iG = 0;
                }
                if (iC == 0 && jC == 0 && iG == 0) {
                    sVar.M(i7);
                    return true;
                }
                if (i4 == 4 && !z4) {
                    if ((8421504 & jC) != 0) {
                        sVar.M(i7);
                        return false;
                    }
                    jC = (((jC >> 24) & 255) << 21) | (jC & 255) | (((jC >> 8) & 255) << 7) | (((jC >> 16) & 255) << 14);
                }
                if (i4 == 4) {
                    i6 = (iG & 64) != 0 ? 1 : 0;
                    if ((iG & 1) == 0) {
                        z5 = false;
                    }
                } else if (i4 == 3) {
                    i6 = (iG & 32) != 0 ? 1 : 0;
                    if ((iG & 128) == 0) {
                        z5 = false;
                    }
                } else {
                    i6 = 0;
                    z5 = false;
                }
                if (z5) {
                    i6 += 4;
                }
                if (jC < i6) {
                    sVar.M(i7);
                    return false;
                }
                if (sVar.a() < jC) {
                    sVar.M(i7);
                    return false;
                }
                sVar.N((int) jC);
            } catch (Throwable th) {
                sVar.M(i7);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c7 A[SYNTHETIC] */
    public final U.F c0(byte[] bArr, int i4) {
        boolean z4;
        g gVar;
        int i5;
        int i6;
        int iW0;
        i iVarH0;
        ArrayList arrayList = new ArrayList();
        s sVar = new s(bArr, i4);
        boolean z5 = false;
        if (sVar.a() < 10) {
            AbstractC0126a.s("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iC = sVar.C();
            if (iC == 4801587) {
                int iZ = sVar.z();
                sVar.N(1);
                int iZ2 = sVar.z();
                int iY = sVar.y();
                if (iZ != 2) {
                    if (iZ == 3) {
                        if ((iZ2 & 64) != 0) {
                            int iM = sVar.m();
                            sVar.N(iM);
                            iY -= iM + 4;
                        }
                    } else if (iZ == 4) {
                        if ((iZ2 & 64) != 0) {
                            int iY2 = sVar.y();
                            sVar.N(iY2 - 4);
                            iY -= iY2;
                        }
                        if ((iZ2 & 16) != 0) {
                            iY -= 10;
                        }
                    } else {
                        A2.j.s("Skipped ID3 tag with unsupported majorVersion=", iZ, "Id3Decoder");
                    }
                    if (iZ < 4) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    gVar = new g(iZ, iY, z4);
                } else if ((iZ2 & 64) != 0) {
                    AbstractC0126a.s("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iZ < 4 || (iZ2 & 128) == 0) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    gVar = new g(iZ, iY, z4);
                }
                if (gVar == null) {
                    return null;
                }
                i5 = gVar.f1273a;
                int i7 = sVar.f2799b;
                i6 = i5 == 2 ? 6 : 10;
                iW0 = gVar.f1275c;
                if (gVar.f1274b) {
                    iW0 = w0(iW0, sVar);
                }
                sVar.L(i7 + iW0);
                if (!x0(sVar, i5, i6, false)) {
                    if (i5 == 4 || !x0(sVar, 4, i6, true)) {
                        A2.j.s("Failed to validate ID3 tag with majorVersion=", i5, "Id3Decoder");
                        return null;
                    }
                    z5 = true;
                }
                while (sVar.a() >= i6) {
                    iVarH0 = h0(i5, sVar, z5, i6, this.f1277b);
                    if (iVarH0 != null) {
                        arrayList.add(iVarH0);
                    }
                }
                return new U.F(arrayList);
            }
            AbstractC0126a.s("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iC))));
        }
        gVar = null;
        if (gVar == null) {
            return null;
        }
        i5 = gVar.f1273a;
        int i8 = sVar.f2799b;
        if (i5 == 2) {
        }
        iW0 = gVar.f1275c;
        if (gVar.f1274b) {
            iW0 = w0(iW0, sVar);
        }
        sVar.L(i8 + iW0);
        if (!x0(sVar, i5, i6, false)) {
            if (i5 == 4) {
            }
            A2.j.s("Failed to validate ID3 tag with majorVersion=", i5, "Id3Decoder");
            return null;
        }
        while (sVar.a() >= i6) {
            iVarH0 = h0(i5, sVar, z5, i6, this.f1277b);
            if (iVarH0 != null) {
                arrayList.add(iVarH0);
            }
        }
        return new U.F(arrayList);
    }

    @Override // d4.a
    public final U.F k(I0.a aVar, ByteBuffer byteBuffer) {
        return c0(byteBuffer.array(), byteBuffer.limit());
    }
}
