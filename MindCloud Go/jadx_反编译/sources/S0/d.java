package S0;

import N0.l;
import U.C0090o;
import U.C0091p;
import U.C0093s;
import U.E;
import X.AbstractC0126a;
import X.G;
import X.s;
import java.io.EOFException;
import java.math.RoundingMode;
import p087u2.k;
import p104z0.AbstractC0392b;
import p104z0.F;
import p104z0.n;
import p104z0.o;
import p104z0.p;
import p104z0.q;
import p104z0.u;

/* JADX INFO: loaded from: classes.dex */
public final class d implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f1770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p004a3.e f1771c;
    public final u d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p025f1.a f1772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f1773f;
    public q g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F f1774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public F f1775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1776j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public U.F f1777k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public U.F f1778l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1779m;
    public long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f1780o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f1781p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1782q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public h f1783r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1784s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1785t;
    public long u;

    public d(int i4) {
        this(-9223372036854775807L);
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        this.f1776j = 0;
        this.f1779m = -9223372036854775807L;
        this.n = 0L;
        this.f1782q = 0;
        this.f1781p = -1L;
        this.u = j5;
        h hVar = this.f1783r;
        if (hVar instanceof b) {
            ((b) hVar).getClass();
            throw null;
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        return h(pVar, true);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0241 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x024b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0256  */
    /* JADX WARN: Code duplicated, block: B:109:0x0267  */
    /* JADX WARN: Code duplicated, block: B:114:0x029c  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:11:0x0043  */
    /* JADX WARN: Code duplicated, block: B:123:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:128:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:130:0x02db  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:13:0x0047  */
    /* JADX WARN: Code duplicated, block: B:140:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:142:0x0301  */
    /* JADX WARN: Code duplicated, block: B:144:0x0305  */
    /* JADX WARN: Code duplicated, block: B:148:0x033c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0340  */
    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    /* JADX WARN: Code duplicated, block: B:151:0x0347  */
    /* JADX WARN: Code duplicated, block: B:153:0x0355  */
    /* JADX WARN: Code duplicated, block: B:156:0x0364  */
    /* JADX WARN: Code duplicated, block: B:159:0x0369 A[LOOP:0: B:150:0x0345->B:159:0x0369, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x0373  */
    /* JADX WARN: Code duplicated, block: B:166:0x037b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0389  */
    /* JADX WARN: Code duplicated, block: B:171:0x039d  */
    /* JADX WARN: Code duplicated, block: B:174:0x03a2 A[LOOP:1: B:165:0x0379->B:174:0x03a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:178:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:179:0x03af  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:182:0x03d0 A[LOOP:2: B:181:0x03ce->B:182:0x03d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x0400  */
    /* JADX WARN: Code duplicated, block: B:187:0x040e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0412  */
    /* JADX WARN: Code duplicated, block: B:190:0x0415 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x0418  */
    /* JADX WARN: Code duplicated, block: B:194:0x041c  */
    /* JADX WARN: Code duplicated, block: B:195:0x044d  */
    /* JADX WARN: Code duplicated, block: B:199:0x0470  */
    /* JADX WARN: Code duplicated, block: B:201:0x0474  */
    /* JADX WARN: Code duplicated, block: B:202:0x0479  */
    /* JADX WARN: Code duplicated, block: B:205:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:207:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:209:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    /* JADX WARN: Code duplicated, block: B:211:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:214:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:217:0x0501  */
    /* JADX WARN: Code duplicated, block: B:234:0x0575  */
    /* JADX WARN: Code duplicated, block: B:236:0x0580  */
    /* JADX WARN: Code duplicated, block: B:237:0x0583  */
    /* JADX WARN: Code duplicated, block: B:240:0x058b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:252:0x036c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x036e A[EDGE_INSN: B:253:0x036e->B:161:0x036e BREAK  A[LOOP:0: B:150:0x0345->B:159:0x0369], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x03a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x03a7 A[EDGE_INSN: B:255:0x03a7->B:176:0x03a7 BREAK  A[LOOP:1: B:165:0x0379->B:174:0x03a2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:32:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:43:0x0106  */
    /* JADX WARN: Code duplicated, block: B:45:0x0109  */
    /* JADX WARN: Code duplicated, block: B:47:0x010c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0115  */
    /* JADX WARN: Code duplicated, block: B:51:0x011a  */
    /* JADX WARN: Code duplicated, block: B:52:0x011f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0124  */
    /* JADX WARN: Code duplicated, block: B:60:0x0161  */
    /* JADX WARN: Code duplicated, block: B:63:0x0167  */
    /* JADX WARN: Code duplicated, block: B:64:0x018a  */
    /* JADX WARN: Code duplicated, block: B:69:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x01af  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c9 A[LOOP:4: B:78:0x01c7->B:79:0x01c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:89:0x020a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0212  */
    /* JADX WARN: Code duplicated, block: B:95:0x0228  */
    /* JADX WARN: Code duplicated, block: B:98:0x023c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0167, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws Throwable {
        p004a3.e eVar;
        Throwable th;
        int i4;
        long j4;
        h hVar;
        s sVar;
        boolean z4;
        long j5;
        long j6;
        long position;
        long j7;
        ?? r4;
        int iB;
        int i5;
        int iM;
        s sVar2;
        int i6;
        int iM2;
        u uVar;
        p004a3.e eVar2;
        int i7;
        int iM3;
        int iD;
        long jB;
        long[] jArr;
        f fVar;
        int i8;
        int i9;
        long j8;
        int i10;
        int i11;
        U.F f3;
        long position2;
        long j9;
        long length;
        long jS;
        long j10;
        h aVar;
        long jS2;
        float fIntBitsToFloat;
        e eVarA;
        e eVarA2;
        long[] jArr2;
        int i12;
        U.F f5;
        long position3;
        E[] eArr;
        int length2;
        int i13;
        E e5;
        l lVar;
        int[] iArr;
        E[] eArr2;
        int length3;
        int i14;
        E e6;
        N0.n nVar;
        char c5;
        long jM;
        int length4;
        long[] jArr3;
        long[] jArr4;
        long j11;
        int i15;
        c cVar;
        E e7;
        E e8;
        boolean z5;
        h gVar;
        boolean z6;
        U.F fB;
        C0090o c0090o;
        U.F f6;
        long length5;
        long position4;
        long j12;
        long j13;
        int iM4;
        long jS3;
        int iG;
        int iG2;
        int iG3;
        long[] jArr5;
        long[] jArr6;
        p004a3.e eVar3;
        long j14;
        int i16;
        long j15;
        long jMax;
        p004a3.e eVar4;
        int iZ;
        this.f1774h.getClass();
        String str = G.f2730a;
        int i17 = this.f1776j;
        int i18 = 0;
        p004a3.e eVar5 = this.f1771c;
        if (i17 == 0) {
            try {
                h(pVar, false);
                hVar = this.f1783r;
                sVar = this.f1770b;
                if (hVar == null) {
                    sVar2 = new s(eVar5.f3381c);
                    th = null;
                    pVar.D(sVar2.f2798a, 0, eVar5.f3381c);
                    i6 = 21;
                    j4 = 1000000;
                    if ((eVar5.f3379a & 1) != 0) {
                        if (eVar5.f3382e != 1) {
                            i6 = 36;
                        }
                    } else if (eVar5.f3382e == 1) {
                        i6 = 13;
                    }
                    j5 = -9223372036854775807L;
                    if (sVar2.f2800c >= i6 + 4) {
                        sVar2.M(i6);
                        iM2 = sVar2.m();
                        if (iM2 != 1483304551 && iM2 != 1231971951) {
                            if (sVar2.f2800c >= 40) {
                                sVar2.M(36);
                                if (sVar2.m() == 1447187017) {
                                    iM2 = 1447187017;
                                } else {
                                    iM2 = 0;
                                }
                            } else {
                                iM2 = 0;
                            }
                        }
                    } else if (sVar2.f2800c >= 40) {
                        sVar2.M(36);
                        if (sVar2.m() == 1447187017) {
                            iM2 = 1447187017;
                        } else {
                            iM2 = 0;
                        }
                    } else {
                        iM2 = 0;
                    }
                    uVar = this.d;
                    if (iM2 == 1231971951) {
                        eVar2 = eVar5;
                        i7 = 0;
                        iM3 = sVar2.m();
                        if ((iM3 & 1) != 0) {
                            iD = sVar2.D();
                        } else {
                            iD = -1;
                        }
                        if ((iM3 & 2) != 0) {
                            jB = sVar2.B();
                        } else {
                            jB = -1;
                        }
                        if ((iM3 & 4) == 4) {
                            jArr2 = new long[100];
                            for (i12 = 0; i12 < 100; i12++) {
                                jArr2[i12] = sVar2.z();
                            }
                            jArr = jArr2;
                        } else {
                            jArr = null;
                        }
                        if ((iM3 & 8) != 0) {
                            sVar2.N(4);
                        }
                        if (sVar2.a() >= 24) {
                            sVar2.N(11);
                            fIntBitsToFloat = Float.intBitsToFloat(sVar2.m());
                            int iG4 = sVar2.G();
                            int iG5 = sVar2.G();
                            eVarA = e.a(iG4);
                            eVarA2 = e.a(iG5);
                            if (fIntBitsToFloat > 0.0f && eVarA == null && eVarA2 == null) {
                                fVar = null;
                            } else {
                                fVar = new f(fIntBitsToFloat, eVarA, eVarA2);
                            }
                            sVar2.N(2);
                            int iC = sVar2.C();
                            i9 = (16773120 & iC) >> 12;
                            i8 = iC & 4095;
                        } else {
                            fVar = null;
                            i8 = -1;
                            i9 = -1;
                        }
                        j8 = iD;
                        i10 = eVar2.f3381c;
                        int i19 = eVar2.d;
                        i11 = eVar2.f3383f;
                        int i20 = eVar2.g;
                        if ((uVar.f9378a != -1 || uVar.f9379b == -1) && i9 != -1 && i8 != -1) {
                            uVar.f9378a = i9;
                            uVar.f9379b = i8;
                        }
                        if (fVar != null) {
                            f3 = new U.F(fVar);
                        } else {
                            f3 = null;
                        }
                        this.f1778l = f3;
                        position2 = pVar.getPosition();
                        if (pVar.getLength() != -1 || jB == -1) {
                            j9 = j8;
                        } else {
                            j9 = j8;
                            long j16 = position2 + jB;
                            if (pVar.getLength() != j16) {
                                AbstractC0126a.j("Mp3Extractor", "Data size mismatch between stream (" + pVar.getLength() + ") and Xing frame (" + j16 + "), using Xing value.");
                            }
                        }
                        pVar.q(eVar2.f3381c);
                        if (iM2 == 1483304551) {
                            if (j9 != -1 || j9 == 0) {
                                jS2 = -9223372036854775807L;
                            } else {
                                jS2 = G.S((j9 * ((long) i20)) - 1, i19);
                            }
                            if (jS2 == -9223372036854775807L) {
                                aVar = null;
                            } else {
                                aVar = new j(position2, i10, jS2, i11, jB, jArr);
                            }
                        } else {
                            length = pVar.getLength();
                            if (j9 != -1 || j9 == 0) {
                                jS = -9223372036854775807L;
                            } else {
                                jS = G.S((((long) i20) * j9) - 1, i19);
                            }
                            if (jS != -9223372036854775807L) {
                                if (jB != -1) {
                                    length = position2 + jB;
                                    j10 = jB - ((long) i10);
                                } else if (length != -1) {
                                    j10 = (length - position2) - ((long) i10);
                                } else {
                                    aVar = null;
                                }
                                long j17 = length;
                                long j18 = j10;
                                RoundingMode roundingMode = RoundingMode.HALF_UP;
                                aVar = new a(j17, position2 + ((long) i10), p095w1.g.c(G.U(j18, 8000000L, jS, roundingMode)), p095w1.g.c(p092v3.d.d(j18, j9, roundingMode)), false, true);
                            } else {
                                aVar = null;
                            }
                        }
                    } else if (iM2 != 1447187017) {
                        length5 = pVar.getLength();
                        position4 = pVar.getPosition();
                        sVar2.N(6);
                        int iM5 = sVar2.m();
                        i7 = 0;
                        j12 = position4 + ((long) eVar5.f3381c);
                        j13 = j12 + ((long) iM5);
                        iM4 = sVar2.m();
                        if (iM4 <= 0) {
                            jS3 = G.S((((long) iM4) * ((long) eVar5.g)) - 1, eVar5.d);
                            iG = sVar2.G();
                            iG2 = sVar2.G();
                            iG3 = sVar2.G();
                            sVar2.N(2);
                            jArr5 = new long[iG];
                            jArr6 = new long[iG];
                            eVar3 = eVar5;
                            j14 = position4 + ((long) eVar5.f3381c);
                            i16 = 0;
                            while (true) {
                                if (i16 < iG) {
                                    long[] jArr7 = jArr5;
                                    long[] jArr8 = jArr6;
                                    p004a3.e eVar6 = eVar3;
                                    if (length5 != -1 || length5 == j13) {
                                        j15 = j13;
                                    } else {
                                        StringBuilder sb = new StringBuilder("VBRI data size mismatch: ");
                                        sb.append(length5);
                                        sb.append(", ");
                                        j15 = j13;
                                        sb.append(j15);
                                        AbstractC0126a.s("VbriSeeker", sb.toString());
                                    }
                                    if (j15 != j14) {
                                        AbstractC0126a.s("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + j15 + ", " + j14 + "\nSeeking will be inaccurate.");
                                        jMax = Math.max(j15, j14);
                                    } else {
                                        jMax = j15;
                                    }
                                    eVar2 = eVar6;
                                    aVar = new i(jArr7, jArr8, jS3, j12, jMax, eVar2.f3383f);
                                    break;
                                }
                                long[] jArr9 = jArr6;
                                eVar4 = eVar3;
                                int i21 = i16;
                                long[] jArr10 = jArr5;
                                jArr10[i21] = (((long) i16) * jS3) / ((long) iG);
                                jArr9[i21] = j14;
                                if (iG3 != 1) {
                                    iZ = sVar2.z();
                                } else if (iG3 != 2) {
                                    iZ = sVar2.G();
                                } else if (iG3 != 3) {
                                    iZ = sVar2.C();
                                } else {
                                    if (iG3 != 4) {
                                        aVar = null;
                                        eVar2 = eVar4;
                                        break;
                                    }
                                    iZ = sVar2.D();
                                }
                                j14 += ((long) iZ) * ((long) iG2);
                                i16 = i21 + 1;
                                jArr6 = jArr9;
                                eVar3 = eVar4;
                                jArr5 = jArr10;
                            }
                        } else {
                            aVar = null;
                            eVar2 = eVar5;
                        }
                        pVar.q(eVar2.f3381c);
                    } else if (iM2 != 1483304551) {
                        pVar.p();
                        aVar = null;
                        eVar2 = eVar5;
                        i7 = 0;
                    } else {
                        eVar2 = eVar5;
                        i7 = 0;
                        iM3 = sVar2.m();
                        if ((iM3 & 1) != 0) {
                            iD = sVar2.D();
                        } else {
                            iD = -1;
                        }
                        if ((iM3 & 2) != 0) {
                            jB = sVar2.B();
                        } else {
                            jB = -1;
                        }
                        if ((iM3 & 4) == 4) {
                            jArr2 = new long[100];
                            while (i12 < 100) {
                                jArr2[i12] = sVar2.z();
                            }
                            jArr = jArr2;
                        } else {
                            jArr = null;
                        }
                        if ((iM3 & 8) != 0) {
                            sVar2.N(4);
                        }
                        if (sVar2.a() >= 24) {
                            sVar2.N(11);
                            fIntBitsToFloat = Float.intBitsToFloat(sVar2.m());
                            int iG6 = sVar2.G();
                            int iG7 = sVar2.G();
                            eVarA = e.a(iG6);
                            eVarA2 = e.a(iG7);
                            if (fIntBitsToFloat > 0.0f) {
                                fVar = new f(fIntBitsToFloat, eVarA, eVarA2);
                            } else {
                                fVar = new f(fIntBitsToFloat, eVarA, eVarA2);
                            }
                            sVar2.N(2);
                            int iC2 = sVar2.C();
                            i9 = (16773120 & iC2) >> 12;
                            i8 = iC2 & 4095;
                        } else {
                            fVar = null;
                            i8 = -1;
                            i9 = -1;
                        }
                        j8 = iD;
                        i10 = eVar2.f3381c;
                        int i110 = eVar2.d;
                        i11 = eVar2.f3383f;
                        int i22 = eVar2.g;
                        if (uVar.f9378a != -1) {
                            uVar.f9378a = i9;
                            uVar.f9379b = i8;
                        } else {
                            uVar.f9378a = i9;
                            uVar.f9379b = i8;
                        }
                        if (fVar != null) {
                            f3 = new U.F(fVar);
                        } else {
                            f3 = null;
                        }
                        this.f1778l = f3;
                        position2 = pVar.getPosition();
                        if (pVar.getLength() != -1) {
                            j9 = j8;
                        } else {
                            j9 = j8;
                        }
                        pVar.q(eVar2.f3381c);
                        if (iM2 == 1483304551) {
                            if (j9 != -1) {
                                jS2 = -9223372036854775807L;
                            } else {
                                jS2 = -9223372036854775807L;
                            }
                            if (jS2 == -9223372036854775807L) {
                                aVar = null;
                            } else {
                                aVar = new j(position2, i10, jS2, i11, jB, jArr);
                            }
                        } else {
                            length = pVar.getLength();
                            if (j9 != -1) {
                                jS = -9223372036854775807L;
                            } else {
                                jS = -9223372036854775807L;
                            }
                            if (jS != -9223372036854775807L) {
                                if (jB != -1) {
                                    length = position2 + jB;
                                    j10 = jB - ((long) i10);
                                } else if (length != -1) {
                                    j10 = (length - position2) - ((long) i10);
                                } else {
                                    aVar = null;
                                }
                                long j19 = length;
                                long j110 = j10;
                                RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                                aVar = new a(j19, position2 + ((long) i10), p095w1.g.c(G.U(j110, 8000000L, jS, roundingMode2)), p095w1.g.c(p092v3.d.d(j110, j9, roundingMode2)), false, true);
                            } else {
                                aVar = null;
                            }
                        }
                    }
                    f5 = this.f1777k;
                    position3 = pVar.getPosition();
                    if (f5 == null) {
                        cVar = null;
                    } else {
                        eArr = f5.f2074a;
                        length2 = eArr.length;
                        i13 = i7;
                        while (true) {
                            if (i13 < length2) {
                                e5 = null;
                                break;
                            }
                            e8 = eArr[i13];
                            if (l.class.isAssignableFrom(e8.getClass())) {
                                e5 = (E) l.class.cast(e8);
                                if (!k.f8661k.apply(e5)) {
                                    e5 = null;
                                }
                            } else {
                                e5 = null;
                            }
                            if (e5 != null) {
                                break;
                            }
                            i13++;
                        }
                        lVar = (l) e5;
                        if (lVar == null) {
                            cVar = null;
                        } else {
                            iArr = lVar.f1284e;
                            eArr2 = f5.f2074a;
                            length3 = eArr2.length;
                            i14 = 0;
                            while (true) {
                                if (i14 < length3) {
                                    e6 = null;
                                    break;
                                }
                                e7 = eArr2[i14];
                                if (N0.n.class.isAssignableFrom(e7.getClass())) {
                                    e6 = (E) N0.n.class.cast(e7);
                                    if (!((N0.n) e6).f1278a.equals("TLEN")) {
                                        e6 = null;
                                    }
                                } else {
                                    e6 = null;
                                }
                                if (e6 != null) {
                                    break;
                                }
                                i14++;
                            }
                            nVar = (N0.n) e6;
                            if (nVar == null) {
                                jM = -9223372036854775807L;
                                c5 = 0;
                            } else {
                                c5 = 0;
                                jM = G.M(Long.parseLong((String) nVar.f1289c.get(0)));
                            }
                            length4 = iArr.length;
                            int i23 = length4 + 1;
                            jArr3 = new long[i23];
                            jArr4 = new long[i23];
                            jArr3[c5] = position3;
                            jArr4[c5] = 0;
                            j11 = 0;
                            i15 = 1;
                            while (i15 <= length4) {
                                int i24 = i15 - 1;
                                long j20 = position3 + ((long) (lVar.f1283c + iArr[i24]));
                                j11 += (long) (lVar.d + lVar.f1285f[i24]);
                                jArr3[i15] = j20;
                                jArr4[i15] = j11;
                                i15++;
                                length4 = length4;
                                position3 = j20;
                            }
                            cVar = new c(jM, jArr3, jArr4);
                        }
                    }
                    if (this.f1784s) {
                        gVar = new g(-9223372036854775807L);
                        sVar = sVar;
                        uVar = uVar;
                        eVar = eVar2;
                        z6 = true;
                        i18 = 0;
                    } else {
                        j5 = -9223372036854775807L;
                        if (cVar != null) {
                            aVar = cVar;
                        } else if (aVar == null) {
                            aVar = null;
                        }
                        if (aVar == null) {
                            int i25 = i7;
                            pVar.D(sVar.f2798a, i25, 4);
                            sVar.M(i25);
                            eVar2.a(sVar.m());
                            eVar = eVar2;
                            z5 = true;
                            i18 = 0;
                            aVar = new a(pVar.getLength(), pVar.getPosition(), eVar2.f3383f, eVar2.f3381c, false, true);
                        } else {
                            eVar = eVar2;
                            z5 = true;
                            i18 = 0;
                        }
                        aVar.d();
                        aVar.d();
                        this.f1774h.f(aVar.g());
                        gVar = aVar;
                        z6 = z5;
                    }
                    this.f1783r = gVar;
                    this.g.o(gVar);
                    fB = this.f1777k;
                    if (fB != null) {
                        f6 = this.f1778l;
                        if (f6 != null) {
                            fB = fB.b(f6);
                        }
                    } else {
                        fB = this.f1778l;
                    }
                    c0090o = new C0090o();
                    c0090o.f2229l = U.G.n("audio/mpeg");
                    c0090o.f2230m = U.G.n((String) eVar.f3380b);
                    c0090o.n = 4096;
                    c0090o.f2211E = eVar.f3382e;
                    c0090o.f2212F = eVar.d;
                    c0090o.f2214H = uVar.f9378a;
                    c0090o.f2215I = uVar.f9379b;
                    c0090o.f2228k = fB;
                    if (this.f1783r.f() != -2147483647) {
                        c0090o.f2225h = this.f1783r.f();
                    }
                    this.f1775i.a(new C0091p(c0090o));
                    this.f1780o = pVar.getPosition();
                    j6 = 0;
                    r4 = z6;
                } else {
                    eVar = eVar5;
                    sVar = sVar;
                    z4 = true;
                    th = null;
                    j4 = 1000000;
                    j5 = -9223372036854775807L;
                    j6 = 0;
                    r4 = z4;
                    if (this.f1780o != 0) {
                        position = pVar.getPosition();
                        j7 = this.f1780o;
                        r4 = z4;
                        if (position < j7) {
                            pVar.q((int) (j7 - position));
                            r4 = z4;
                        }
                    }
                }
                if (this.f1782q == 0) {
                    pVar.p();
                    if (g(pVar)) {
                        i4 = -1;
                        i18 = -1;
                    } else {
                        sVar.M(i18);
                        iM = sVar.m();
                        if (((-128000) & iM) == (((long) this.f1776j) & (-128000)) || AbstractC0392b.k(iM) == -1) {
                            pVar.q(r4);
                            this.f1776j = i18;
                        } else {
                            eVar.a(iM);
                            if (this.f1779m == j5) {
                                this.f1779m = this.f1783r.a(pVar.getPosition());
                                long j21 = this.f1769a;
                                if (j21 != j5) {
                                    this.f1779m = (j21 - this.f1783r.a(j6)) + this.f1779m;
                                }
                            }
                            this.f1782q = eVar.f3381c;
                            this.f1781p = pVar.getPosition() + ((long) eVar.f3381c);
                            h hVar2 = this.f1783r;
                            if (hVar2 instanceof b) {
                                long j22 = ((this.n + ((long) eVar.g)) * j4) / ((long) eVar.d);
                                ((b) hVar2).getClass();
                                throw th;
                            }
                            iB = this.f1775i.b(pVar, this.f1782q, r4);
                            if (iB == -1) {
                                i4 = -1;
                                i18 = -1;
                            } else {
                                i5 = this.f1782q - iB;
                                this.f1782q = i5;
                                if (i5 <= 0) {
                                    this.f1775i.g(this.f1779m + ((this.n * j4) / ((long) eVar.d)), 1, eVar.f3381c, 0, null);
                                    this.n += (long) eVar.g;
                                    this.f1782q = i18;
                                }
                            }
                        }
                        i4 = -1;
                    }
                } else {
                    iB = this.f1775i.b(pVar, this.f1782q, r4);
                    if (iB == -1) {
                        i4 = -1;
                        i18 = -1;
                    } else {
                        i5 = this.f1782q - iB;
                        this.f1782q = i5;
                        if (i5 <= 0) {
                            this.f1775i.g(this.f1779m + ((this.n * j4) / ((long) eVar.d)), 1, eVar.f3381c, 0, null);
                            this.n += (long) eVar.g;
                            this.f1782q = i18;
                        }
                        i4 = -1;
                    }
                }
            } catch (EOFException unused) {
                eVar = eVar5;
                th = null;
                i4 = -1;
                i18 = -1;
                j4 = 1000000;
            }
        } else {
            hVar = this.f1783r;
            sVar = this.f1770b;
            if (hVar == null) {
                sVar2 = new s(eVar5.f3381c);
                th = null;
                pVar.D(sVar2.f2798a, 0, eVar5.f3381c);
                i6 = 21;
                j4 = 1000000;
                if ((eVar5.f3379a & 1) != 0) {
                    if (eVar5.f3382e != 1) {
                        i6 = 36;
                    }
                } else if (eVar5.f3382e == 1) {
                    i6 = 13;
                }
                j5 = -9223372036854775807L;
                if (sVar2.f2800c >= i6 + 4) {
                    sVar2.M(i6);
                    iM2 = sVar2.m();
                    if (iM2 != 1483304551) {
                        if (sVar2.f2800c >= 40) {
                            sVar2.M(36);
                            if (sVar2.m() == 1447187017) {
                                iM2 = 1447187017;
                            } else {
                                iM2 = 0;
                            }
                        } else {
                            iM2 = 0;
                        }
                    }
                } else if (sVar2.f2800c >= 40) {
                    sVar2.M(36);
                    if (sVar2.m() == 1447187017) {
                        iM2 = 1447187017;
                    } else {
                        iM2 = 0;
                    }
                } else {
                    iM2 = 0;
                }
                uVar = this.d;
                if (iM2 == 1231971951) {
                    eVar2 = eVar5;
                    i7 = 0;
                    iM3 = sVar2.m();
                    if ((iM3 & 1) != 0) {
                        iD = sVar2.D();
                    } else {
                        iD = -1;
                    }
                    if ((iM3 & 2) != 0) {
                        jB = sVar2.B();
                    } else {
                        jB = -1;
                    }
                    if ((iM3 & 4) == 4) {
                        jArr2 = new long[100];
                        while (i12 < 100) {
                            jArr2[i12] = sVar2.z();
                        }
                        jArr = jArr2;
                    } else {
                        jArr = null;
                    }
                    if ((iM3 & 8) != 0) {
                        sVar2.N(4);
                    }
                    if (sVar2.a() >= 24) {
                        sVar2.N(11);
                        fIntBitsToFloat = Float.intBitsToFloat(sVar2.m());
                        int iG8 = sVar2.G();
                        int iG9 = sVar2.G();
                        eVarA = e.a(iG8);
                        eVarA2 = e.a(iG9);
                        if (fIntBitsToFloat > 0.0f) {
                            fVar = new f(fIntBitsToFloat, eVarA, eVarA2);
                        } else {
                            fVar = new f(fIntBitsToFloat, eVarA, eVarA2);
                        }
                        sVar2.N(2);
                        int iC3 = sVar2.C();
                        i9 = (16773120 & iC3) >> 12;
                        i8 = iC3 & 4095;
                    } else {
                        fVar = null;
                        i8 = -1;
                        i9 = -1;
                    }
                    j8 = iD;
                    i10 = eVar2.f3381c;
                    int i111 = eVar2.d;
                    i11 = eVar2.f3383f;
                    int i26 = eVar2.g;
                    if (uVar.f9378a != -1) {
                        uVar.f9378a = i9;
                        uVar.f9379b = i8;
                    } else {
                        uVar.f9378a = i9;
                        uVar.f9379b = i8;
                    }
                    if (fVar != null) {
                        f3 = new U.F(fVar);
                    } else {
                        f3 = null;
                    }
                    this.f1778l = f3;
                    position2 = pVar.getPosition();
                    if (pVar.getLength() != -1) {
                        j9 = j8;
                    } else {
                        j9 = j8;
                    }
                    pVar.q(eVar2.f3381c);
                    if (iM2 == 1483304551) {
                        if (j9 != -1) {
                            jS2 = -9223372036854775807L;
                        } else {
                            jS2 = -9223372036854775807L;
                        }
                        if (jS2 == -9223372036854775807L) {
                            aVar = null;
                        } else {
                            aVar = new j(position2, i10, jS2, i11, jB, jArr);
                        }
                    } else {
                        length = pVar.getLength();
                        if (j9 != -1) {
                            jS = -9223372036854775807L;
                        } else {
                            jS = -9223372036854775807L;
                        }
                        if (jS != -9223372036854775807L) {
                            if (jB != -1) {
                                length = position2 + jB;
                                j10 = jB - ((long) i10);
                            } else if (length != -1) {
                                j10 = (length - position2) - ((long) i10);
                            } else {
                                aVar = null;
                            }
                            long j111 = length;
                            long j112 = j10;
                            RoundingMode roundingMode3 = RoundingMode.HALF_UP;
                            aVar = new a(j111, position2 + ((long) i10), p095w1.g.c(G.U(j112, 8000000L, jS, roundingMode3)), p095w1.g.c(p092v3.d.d(j112, j9, roundingMode3)), false, true);
                        } else {
                            aVar = null;
                        }
                    }
                } else if (iM2 != 1447187017) {
                    length5 = pVar.getLength();
                    position4 = pVar.getPosition();
                    sVar2.N(6);
                    int iM6 = sVar2.m();
                    i7 = 0;
                    j12 = position4 + ((long) eVar5.f3381c);
                    j13 = j12 + ((long) iM6);
                    iM4 = sVar2.m();
                    if (iM4 <= 0) {
                        jS3 = G.S((((long) iM4) * ((long) eVar5.g)) - 1, eVar5.d);
                        iG = sVar2.G();
                        iG2 = sVar2.G();
                        iG3 = sVar2.G();
                        sVar2.N(2);
                        jArr5 = new long[iG];
                        jArr6 = new long[iG];
                        eVar3 = eVar5;
                        j14 = position4 + ((long) eVar5.f3381c);
                        i16 = 0;
                        while (true) {
                            if (i16 < iG) {
                                long[] jArr11 = jArr5;
                                long[] jArr12 = jArr6;
                                p004a3.e eVar7 = eVar3;
                                if (length5 != -1) {
                                    j15 = j13;
                                } else {
                                    j15 = j13;
                                }
                                if (j15 != j14) {
                                    AbstractC0126a.s("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + j15 + ", " + j14 + "\nSeeking will be inaccurate.");
                                    jMax = Math.max(j15, j14);
                                } else {
                                    jMax = j15;
                                }
                                eVar2 = eVar7;
                                aVar = new i(jArr11, jArr12, jS3, j12, jMax, eVar2.f3383f);
                                break;
                            }
                            long[] jArr13 = jArr6;
                            eVar4 = eVar3;
                            int i27 = i16;
                            long[] jArr14 = jArr5;
                            jArr14[i27] = (((long) i16) * jS3) / ((long) iG);
                            jArr13[i27] = j14;
                            if (iG3 != 1) {
                                iZ = sVar2.z();
                            } else if (iG3 != 2) {
                                iZ = sVar2.G();
                            } else if (iG3 != 3) {
                                iZ = sVar2.C();
                            } else {
                                if (iG3 != 4) {
                                    aVar = null;
                                    eVar2 = eVar4;
                                    break;
                                }
                                iZ = sVar2.D();
                            }
                            j14 += ((long) iZ) * ((long) iG2);
                            i16 = i27 + 1;
                            jArr6 = jArr13;
                            eVar3 = eVar4;
                            jArr5 = jArr14;
                        }
                    } else {
                        aVar = null;
                        eVar2 = eVar5;
                    }
                    pVar.q(eVar2.f3381c);
                } else if (iM2 != 1483304551) {
                    pVar.p();
                    aVar = null;
                    eVar2 = eVar5;
                    i7 = 0;
                } else {
                    eVar2 = eVar5;
                    i7 = 0;
                    iM3 = sVar2.m();
                    if ((iM3 & 1) != 0) {
                        iD = sVar2.D();
                    } else {
                        iD = -1;
                    }
                    if ((iM3 & 2) != 0) {
                        jB = sVar2.B();
                    } else {
                        jB = -1;
                    }
                    if ((iM3 & 4) == 4) {
                        jArr2 = new long[100];
                        while (i12 < 100) {
                            jArr2[i12] = sVar2.z();
                        }
                        jArr = jArr2;
                    } else {
                        jArr = null;
                    }
                    if ((iM3 & 8) != 0) {
                        sVar2.N(4);
                    }
                    if (sVar2.a() >= 24) {
                        sVar2.N(11);
                        fIntBitsToFloat = Float.intBitsToFloat(sVar2.m());
                        int iG10 = sVar2.G();
                        int iG11 = sVar2.G();
                        eVarA = e.a(iG10);
                        eVarA2 = e.a(iG11);
                        if (fIntBitsToFloat > 0.0f) {
                            fVar = new f(fIntBitsToFloat, eVarA, eVarA2);
                        } else {
                            fVar = new f(fIntBitsToFloat, eVarA, eVarA2);
                        }
                        sVar2.N(2);
                        int iC4 = sVar2.C();
                        i9 = (16773120 & iC4) >> 12;
                        i8 = iC4 & 4095;
                    } else {
                        fVar = null;
                        i8 = -1;
                        i9 = -1;
                    }
                    j8 = iD;
                    i10 = eVar2.f3381c;
                    int i112 = eVar2.d;
                    i11 = eVar2.f3383f;
                    int i28 = eVar2.g;
                    if (uVar.f9378a != -1) {
                        uVar.f9378a = i9;
                        uVar.f9379b = i8;
                    } else {
                        uVar.f9378a = i9;
                        uVar.f9379b = i8;
                    }
                    if (fVar != null) {
                        f3 = new U.F(fVar);
                    } else {
                        f3 = null;
                    }
                    this.f1778l = f3;
                    position2 = pVar.getPosition();
                    if (pVar.getLength() != -1) {
                        j9 = j8;
                    } else {
                        j9 = j8;
                    }
                    pVar.q(eVar2.f3381c);
                    if (iM2 == 1483304551) {
                        if (j9 != -1) {
                            jS2 = -9223372036854775807L;
                        } else {
                            jS2 = -9223372036854775807L;
                        }
                        if (jS2 == -9223372036854775807L) {
                            aVar = null;
                        } else {
                            aVar = new j(position2, i10, jS2, i11, jB, jArr);
                        }
                    } else {
                        length = pVar.getLength();
                        if (j9 != -1) {
                            jS = -9223372036854775807L;
                        } else {
                            jS = -9223372036854775807L;
                        }
                        if (jS != -9223372036854775807L) {
                            if (jB != -1) {
                                length = position2 + jB;
                                j10 = jB - ((long) i10);
                            } else if (length != -1) {
                                j10 = (length - position2) - ((long) i10);
                            } else {
                                aVar = null;
                            }
                            long j113 = length;
                            long j114 = j10;
                            RoundingMode roundingMode4 = RoundingMode.HALF_UP;
                            aVar = new a(j113, position2 + ((long) i10), p095w1.g.c(G.U(j114, 8000000L, jS, roundingMode4)), p095w1.g.c(p092v3.d.d(j114, j9, roundingMode4)), false, true);
                        } else {
                            aVar = null;
                        }
                    }
                }
                f5 = this.f1777k;
                position3 = pVar.getPosition();
                if (f5 == null) {
                    cVar = null;
                } else {
                    eArr = f5.f2074a;
                    length2 = eArr.length;
                    i13 = i7;
                    while (true) {
                        if (i13 < length2) {
                            e5 = null;
                            break;
                        }
                        e8 = eArr[i13];
                        if (l.class.isAssignableFrom(e8.getClass())) {
                            e5 = (E) l.class.cast(e8);
                            if (!k.f8661k.apply(e5)) {
                                e5 = null;
                            }
                        } else {
                            e5 = null;
                        }
                        if (e5 != null) {
                            break;
                            break;
                        }
                        i13++;
                    }
                    lVar = (l) e5;
                    if (lVar == null) {
                        cVar = null;
                    } else {
                        iArr = lVar.f1284e;
                        eArr2 = f5.f2074a;
                        length3 = eArr2.length;
                        i14 = 0;
                        while (true) {
                            if (i14 < length3) {
                                e6 = null;
                                break;
                            }
                            e7 = eArr2[i14];
                            if (N0.n.class.isAssignableFrom(e7.getClass())) {
                                e6 = (E) N0.n.class.cast(e7);
                                if (!((N0.n) e6).f1278a.equals("TLEN")) {
                                    e6 = null;
                                }
                            } else {
                                e6 = null;
                            }
                            if (e6 != null) {
                                break;
                                break;
                            }
                            i14++;
                        }
                        nVar = (N0.n) e6;
                        if (nVar == null) {
                            jM = -9223372036854775807L;
                            c5 = 0;
                        } else {
                            c5 = 0;
                            jM = G.M(Long.parseLong((String) nVar.f1289c.get(0)));
                        }
                        length4 = iArr.length;
                        int i29 = length4 + 1;
                        jArr3 = new long[i29];
                        jArr4 = new long[i29];
                        jArr3[c5] = position3;
                        jArr4[c5] = 0;
                        j11 = 0;
                        i15 = 1;
                        while (i15 <= length4) {
                            int i210 = i15 - 1;
                            long j23 = position3 + ((long) (lVar.f1283c + iArr[i210]));
                            j11 += (long) (lVar.d + lVar.f1285f[i210]);
                            jArr3[i15] = j23;
                            jArr4[i15] = j11;
                            i15++;
                            length4 = length4;
                            position3 = j23;
                        }
                        cVar = new c(jM, jArr3, jArr4);
                    }
                }
                if (this.f1784s) {
                    gVar = new g(-9223372036854775807L);
                    sVar = sVar;
                    uVar = uVar;
                    eVar = eVar2;
                    z6 = true;
                    i18 = 0;
                } else {
                    j5 = -9223372036854775807L;
                    if (cVar != null) {
                        aVar = cVar;
                    } else if (aVar == null) {
                        aVar = null;
                    }
                    if (aVar == null) {
                        int i211 = i7;
                        pVar.D(sVar.f2798a, i211, 4);
                        sVar.M(i211);
                        eVar2.a(sVar.m());
                        eVar = eVar2;
                        z5 = true;
                        i18 = 0;
                        aVar = new a(pVar.getLength(), pVar.getPosition(), eVar2.f3383f, eVar2.f3381c, false, true);
                    } else {
                        eVar = eVar2;
                        z5 = true;
                        i18 = 0;
                    }
                    aVar.d();
                    aVar.d();
                    this.f1774h.f(aVar.g());
                    gVar = aVar;
                    z6 = z5;
                }
                this.f1783r = gVar;
                this.g.o(gVar);
                fB = this.f1777k;
                if (fB != null) {
                    f6 = this.f1778l;
                    if (f6 != null) {
                        fB = fB.b(f6);
                    }
                } else {
                    fB = this.f1778l;
                }
                c0090o = new C0090o();
                c0090o.f2229l = U.G.n("audio/mpeg");
                c0090o.f2230m = U.G.n((String) eVar.f3380b);
                c0090o.n = 4096;
                c0090o.f2211E = eVar.f3382e;
                c0090o.f2212F = eVar.d;
                c0090o.f2214H = uVar.f9378a;
                c0090o.f2215I = uVar.f9379b;
                c0090o.f2228k = fB;
                if (this.f1783r.f() != -2147483647) {
                    c0090o.f2225h = this.f1783r.f();
                }
                this.f1775i.a(new C0091p(c0090o));
                this.f1780o = pVar.getPosition();
                j6 = 0;
                r4 = z6;
            } else {
                eVar = eVar5;
                sVar = sVar;
                z4 = true;
                th = null;
                j4 = 1000000;
                j5 = -9223372036854775807L;
                j6 = 0;
                r4 = z4;
                if (this.f1780o != 0) {
                    position = pVar.getPosition();
                    j7 = this.f1780o;
                    r4 = z4;
                    if (position < j7) {
                        pVar.q((int) (j7 - position));
                        r4 = z4;
                    }
                }
            }
            if (this.f1782q == 0) {
                pVar.p();
                if (g(pVar)) {
                    i4 = -1;
                    i18 = -1;
                } else {
                    sVar.M(i18);
                    iM = sVar.m();
                    if (((-128000) & iM) == (((long) this.f1776j) & (-128000))) {
                    }
                    pVar.q(r4);
                    this.f1776j = i18;
                    i4 = -1;
                }
            } else {
                iB = this.f1775i.b(pVar, this.f1782q, r4);
                if (iB == -1) {
                    i4 = -1;
                    i18 = -1;
                } else {
                    i5 = this.f1782q - iB;
                    this.f1782q = i5;
                    if (i5 <= 0) {
                        this.f1775i.g(this.f1779m + ((this.n * j4) / ((long) eVar.d)), 1, eVar.f3381c, 0, null);
                        this.n += (long) eVar.g;
                        this.f1782q = i18;
                    }
                    i4 = -1;
                }
            }
        }
        if (i18 == i4) {
            h hVar3 = this.f1783r;
            if (hVar3 instanceof b) {
                if (hVar3.g() != ((this.n * j4) / ((long) eVar.d)) + this.f1779m) {
                    ((b) this.f1783r).getClass();
                    throw th;
                }
            }
        }
        return i18;
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.g = qVar;
        F fU = qVar.u(0, 1);
        this.f1774h = fU;
        this.f1775i = fU;
        this.g.f();
    }

    public final void f() {
        h hVar = this.f1783r;
        if ((hVar instanceof a) && ((a) hVar).d()) {
            long j4 = this.f1781p;
            if (j4 == -1 || j4 == this.f1783r.b()) {
                return;
            }
            a aVar = (a) this.f1783r;
            this.f1783r = new a(this.f1781p, aVar.f1761i, aVar.f1762j, aVar.f1763k, aVar.f1764l, false);
            q qVar = this.g;
            qVar.getClass();
            qVar.o(this.f1783r);
            F f3 = this.f1774h;
            f3.getClass();
            f3.f(this.f1783r.g());
        }
    }

    public final boolean g(p pVar) {
        h hVar = this.f1783r;
        if (hVar != null) {
            long jB = hVar.b();
            if (jB == -1 || pVar.B() <= jB - 4) {
            }
            return true;
        }
        try {
            return !pVar.y(this.f1770b.f2798a, 0, 4, true);
        } catch (EOFException unused) {
        }
    }

    public final boolean h(p pVar, boolean z4) throws EOFException {
        int iB;
        int i4;
        int iK;
        pVar.p();
        if (pVar.getPosition() == 0) {
            U.F fD = this.f1772e.d(pVar, null, 131072);
            this.f1777k = fD;
            if (fD != null) {
                this.d.b(fD);
            }
            iB = (int) pVar.B();
            if (!z4) {
                pVar.q(iB);
            }
            i4 = 0;
        } else {
            iB = 0;
            i4 = 0;
        }
        int i5 = i4;
        int i6 = i5;
        while (true) {
            if (g(pVar)) {
                if (i5 > 0) {
                    break;
                }
                f();
                throw new EOFException();
            }
            s sVar = this.f1770b;
            sVar.M(0);
            int iM = sVar.m();
            if ((i4 == 0 || ((-128000) & iM) == (((long) i4) & (-128000))) && (iK = AbstractC0392b.k(iM)) != -1) {
                i5++;
                if (i5 != 1) {
                    if (i5 == 4) {
                        break;
                    }
                } else {
                    this.f1771c.a(iM);
                    i4 = iM;
                }
                pVar.E(iK - 4);
            } else {
                int i7 = i6 + 1;
                if (i6 == 131072) {
                    if (z4) {
                        return false;
                    }
                    f();
                    throw new EOFException();
                }
                if (z4) {
                    pVar.p();
                    pVar.E(iB + i7);
                } else {
                    pVar.q(1);
                }
                i5 = 0;
                i6 = i7;
                i4 = 0;
            }
        }
        if (z4) {
            pVar.q(iB + i6);
        } else {
            pVar.p();
        }
        this.f1776j = i4;
        return true;
    }

    public d(long j4) {
        this.f1769a = j4;
        this.f1770b = new s(10);
        this.f1771c = new p004a3.e();
        this.d = new u();
        this.f1779m = -9223372036854775807L;
        this.f1772e = new p025f1.a(1);
        n nVar = new n();
        this.f1773f = nVar;
        this.f1775i = nVar;
        this.f1781p = -1L;
    }

    @Override // p104z0.o
    public final void release() {
    }
}
