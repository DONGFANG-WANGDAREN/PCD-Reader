package T0;

import U.C0086k;
import U.C0087l;
import U.C0090o;
import U.C0091p;
import U.C0093s;
import U.G;
import U.H;
import X.AbstractC0126a;
import X.C0128c;
import X.E;
import android.util.Pair;
import android.util.SparseArray;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.UUID;
import p091v2.I;
import p091v2.a0;
import p104z0.AbstractC0392b;
import p104z0.C;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class o implements p104z0.o {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final byte[] f1883P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final C0091p f1884Q;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f1885A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f1886B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f1887C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public n f1888D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f1889E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f1890F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f1891G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f1892H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f1893I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public p104z0.q f1894J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public F[] f1895K;
    public F[] L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f1896M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f1897N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public long f1898O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W0.j f1899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f1901c;
    public final List d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f1905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final X.s f1906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final E f1907k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0128c f1911p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final F f1912q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p062p.b f1913r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a0 f1914s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1915t;
    public int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f1916v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1917w;
    public X.s x;
    public long y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1918z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final T2.d f1908l = new T2.d(5);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final X.s f1909m = new X.s(16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X.s f1903f = new X.s(Y.q.f3075a);
    public final X.s g = new X.s(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final X.s f1904h = new X.s();
    public final ArrayDeque n = new ArrayDeque();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayDeque f1910o = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f1902e = new SparseArray();

    static {
        C0090o c0090o = new C0090o();
        c0090o.f2230m = G.n("application/x-emsg");
        f1884Q = new C0091p(c0090o);
    }

    public o(W0.j jVar, int i4, E e5, x xVar, List list, p020e0.o oVar) {
        this.f1899a = jVar;
        this.f1900b = i4;
        this.f1907k = e5;
        this.f1901c = xVar;
        this.d = Collections.unmodifiableList(list);
        this.f1912q = oVar;
        byte[] bArr = new byte[16];
        this.f1905i = bArr;
        this.f1906j = new X.s(bArr);
        p091v2.G g = I.f8912l;
        this.f1914s = a0.f8942o;
        this.f1886B = -9223372036854775807L;
        this.f1885A = -9223372036854775807L;
        this.f1887C = -9223372036854775807L;
        this.f1894J = p104z0.q.f9365i;
        this.f1895K = new F[0];
        this.L = new F[0];
        this.f1911p = new C0128c(new l(this));
        this.f1913r = new p062p.b(1);
        this.f1898O = -1L;
    }

    public static C0087l g(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i4 = 0; i4 < size; i4++) {
            Y.e eVar = (Y.e) list.get(i4);
            if (eVar.f3024l == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = eVar.f3022m.f2798a;
                C1.l lVarI = w.i(bArr);
                UUID uuid = lVarI == null ? null : (UUID) lVarI.f215l;
                if (uuid == null) {
                    AbstractC0126a.s("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new C0086k(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new C0087l(null, false, (C0086k[]) arrayList.toArray(new C0086k[0]));
    }

    public static void h(X.s sVar, int i4, z zVar) throws H {
        sVar.M(i4 + 8);
        int iM = sVar.m();
        byte[] bArr = j.f1864a;
        if ((iM & 1) != 0) {
            throw H.c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z4 = (iM & 2) != 0;
        int iD = sVar.D();
        if (iD == 0) {
            Arrays.fill(zVar.f1987l, 0, zVar.f1981e, false);
            return;
        }
        int i5 = zVar.f1981e;
        X.s sVar2 = zVar.n;
        if (iD != i5) {
            throw H.a(null, "Senc sample count " + iD + " is different from fragment sample count" + zVar.f1981e);
        }
        Arrays.fill(zVar.f1987l, 0, iD, z4);
        sVar2.J(sVar.a());
        zVar.f1986k = true;
        zVar.f1989o = true;
        sVar.k(sVar2.f2798a, 0, sVar2.f2800c);
        sVar2.M(0);
        zVar.f1989o = false;
    }

    public static Pair i(long j4, X.s sVar) throws H {
        long jF;
        long jF2;
        X.s sVar2 = sVar;
        sVar2.M(8);
        int iE = j.e(sVar2.m());
        sVar2.N(4);
        long jB = sVar2.B();
        if (iE == 0) {
            jF = sVar2.B();
            jF2 = sVar2.B();
        } else {
            jF = sVar2.F();
            jF2 = sVar2.F();
        }
        long j5 = jF2 + j4;
        String str = X.G.f2730a;
        long jU = X.G.U(jF, 1000000L, jB, RoundingMode.DOWN);
        sVar2.N(2);
        int iG = sVar2.G();
        int[] iArr = new int[iG];
        long[] jArr = new long[iG];
        long[] jArr2 = new long[iG];
        long[] jArr3 = new long[iG];
        long j6 = j5;
        long j7 = jU;
        int i4 = 0;
        while (i4 < iG) {
            int iM = sVar2.m();
            if ((Integer.MIN_VALUE & iM) != 0) {
                throw H.a(null, "Unhandled indirect reference");
            }
            long jB2 = sVar2.B();
            iArr[i4] = iM & Integer.MAX_VALUE;
            jArr[i4] = j6;
            jArr3[i4] = j7;
            jF += jB2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jU2 = X.G.U(jF, 1000000L, jB, RoundingMode.DOWN);
            jArr4[i4] = jU2 - jArr5[i4];
            sVar2.N(4);
            j6 += (long) iArr[i4];
            i4++;
            iG = iG;
            sVar2 = sVar;
            j7 = jU2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jU), new p104z0.k(iArr, jArr, jArr2, jArr3));
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        SparseArray sparseArray = this.f1902e;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((n) sparseArray.valueAt(i4)).e();
        }
        this.f1910o.clear();
        this.f1918z = 0;
        ((PriorityQueue) this.f1911p.f2755e).clear();
        this.f1885A = j5;
        this.n.clear();
        f();
    }

    @Override // p104z0.o
    public final List b() {
        return this.f1914s;
    }

    @Override // p104z0.o
    public final boolean c(p104z0.p pVar) {
        a0 a0VarN;
        C cL = w.l(pVar, true, false);
        if (cL != null) {
            a0VarN = I.n(cL);
        } else {
            p091v2.G g = I.f8912l;
            a0VarN = a0.f8942o;
        }
        this.f1914s = a0VarN;
        return cL == null;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x020b  */
    /* JADX WARN: Code duplicated, block: B:131:0x027a  */
    /* JADX WARN: Code duplicated, block: B:522:0x0287 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // p104z0.o
    public final int d(p104z0.p pVar, C0093s c0093s) throws H {
        C0128c c0128c;
        X.s sVar;
        ArrayDeque arrayDeque;
        int i4;
        E e5;
        n nVar;
        boolean z4;
        int i5;
        n nVar2;
        String str;
        int i6;
        int iB;
        int i7;
        boolean z5;
        int i8;
        int i9;
        String strU;
        String strU2;
        long j4;
        long jA;
        long jU;
        long jB;
        while (true) {
            int i10 = this.f1915t;
            ArrayDeque arrayDeque2 = this.n;
            c0128c = this.f1911p;
            sVar = this.f1906j;
            p062p.b bVar = this.f1913r;
            SparseArray sparseArray = this.f1902e;
            boolean z6 = true;
            if (i10 != 0) {
                arrayDeque = this.f1910o;
                i4 = this.f1900b;
                e5 = this.f1907k;
                if (i10 != 1) {
                    long j5 = Long.MAX_VALUE;
                    if (i10 != 2) {
                        nVar = this.f1888D;
                        if (nVar != null) {
                            z4 = true;
                            i5 = 8;
                            break;
                        }
                        int size = sparseArray.size();
                        int i11 = 0;
                        n nVar3 = null;
                        while (i11 < size) {
                            n nVar4 = (n) sparseArray.valueAt(i11);
                            boolean z7 = z6;
                            boolean z8 = nVar4.f1882m;
                            z zVar = nVar4.f1873b;
                            if (z8) {
                                i9 = size;
                            } else {
                                i9 = size;
                                if (nVar4.f1876f != nVar4.d.f1828b) {
                                }
                                i11++;
                                z6 = z7;
                                size = i9;
                            }
                            if (!z8 || nVar4.f1877h != zVar.d) {
                                long j6 = !z8 ? nVar4.d.f1829c[nVar4.f1876f] : zVar.f1982f[nVar4.f1877h];
                                if (j6 < j5) {
                                    nVar3 = nVar4;
                                    j5 = j6;
                                }
                            }
                            i11++;
                            z6 = z7;
                            size = i9;
                        }
                        z4 = z6;
                        i5 = 8;
                        if (nVar3 != null) {
                            int position = (int) ((!nVar3.f1882m ? nVar3.d.f1829c[nVar3.f1876f] : nVar3.f1873b.f1982f[nVar3.f1877h]) - pVar.getPosition());
                            if (position < 0) {
                                AbstractC0126a.s("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                position = 0;
                            }
                            pVar.q(position);
                            this.f1888D = nVar3;
                            nVar = nVar3;
                            break;
                        }
                        int position2 = (int) (this.y - pVar.getPosition());
                        if (position2 < 0) {
                            throw H.a(null, "Offset to end of mdat was negative.");
                        }
                        pVar.q(position2);
                        f();
                    } else {
                        int size2 = sparseArray.size();
                        n nVar5 = null;
                        for (int i12 = 0; i12 < size2; i12++) {
                            z zVar2 = ((n) sparseArray.valueAt(i12)).f1873b;
                            if (zVar2.f1989o) {
                                long j7 = zVar2.f1980c;
                                if (j7 < j5) {
                                    nVar5 = (n) sparseArray.valueAt(i12);
                                    j5 = j7;
                                }
                            }
                        }
                        if (nVar5 == null) {
                            this.f1915t = 3;
                        } else {
                            int position3 = (int) (j5 - pVar.getPosition());
                            if (position3 < 0) {
                                throw H.a(null, "Offset to encryption data was negative.");
                            }
                            pVar.q(position3);
                            z zVar3 = nVar5.f1873b;
                            X.s sVar2 = zVar3.n;
                            pVar.readFully(sVar2.f2798a, 0, sVar2.f2800c);
                            sVar2.M(0);
                            zVar3.f1989o = false;
                        }
                    }
                } else {
                    int i13 = (int) (this.f1916v - ((long) this.f1917w));
                    X.s sVar3 = this.x;
                    if (sVar3 != null) {
                        pVar.readFully(sVar3.f2798a, 8, i13);
                        int i14 = this.u;
                        Y.e eVar = new Y.e(i14, sVar3);
                        if (!arrayDeque2.isEmpty()) {
                            ((Y.d) arrayDeque2.peek()).n.add(eVar);
                        } else if (i14 == 1936286840) {
                            Pair pairI = i(pVar.getPosition(), sVar3);
                            bVar.a((p104z0.k) pairI.second);
                            if (!this.f1896M) {
                                this.f1887C = ((Long) pairI.first).longValue();
                                this.f1894J.o((p104z0.y) pairI.second);
                                this.f1896M = true;
                            } else if ((i4 & 256) != 0 && !this.f1897N && bVar.f7801a.size() > 1) {
                                this.f1898O = pVar.getPosition();
                            }
                        } else if (i14 == 1701671783 && this.f1895K.length != 0) {
                            sVar3.M(8);
                            int iE = j.e(sVar3.m());
                            long j8 = -9223372036854775807L;
                            if (iE == 0) {
                                strU = sVar3.u();
                                strU.getClass();
                                strU2 = sVar3.u();
                                strU2.getClass();
                                long jB2 = sVar3.B();
                                long jB3 = sVar3.B();
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long jU2 = X.G.U(jB3, 1000000L, jB2, roundingMode);
                                long j9 = this.f1887C;
                                long j10 = j9 != -9223372036854775807L ? j9 + jU2 : -9223372036854775807L;
                                j4 = jU2;
                                jA = j10;
                                jU = X.G.U(sVar3.B(), 1000L, jB2, roundingMode);
                                jB = sVar3.B();
                            } else if (iE != 1) {
                                A2.j.s("Skipping unsupported emsg version: ", iE, "FragmentedMp4Extractor");
                            } else {
                                long jB4 = sVar3.B();
                                long jF = sVar3.F();
                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                jA = X.G.U(jF, 1000000L, jB4, roundingMode2);
                                long jU3 = X.G.U(sVar3.B(), 1000L, jB4, roundingMode2);
                                long jB5 = sVar3.B();
                                strU = sVar3.u();
                                strU.getClass();
                                strU2 = sVar3.u();
                                strU2.getClass();
                                jU = jU3;
                                jB = jB5;
                                j4 = -9223372036854775807L;
                            }
                            String str2 = strU;
                            String str3 = strU2;
                            byte[] bArr = new byte[sVar3.a()];
                            sVar3.k(bArr, 0, sVar3.a());
                            X.s sVar4 = new X.s(this.f1908l.h(new K0.a(str2, str3, jU, jB, bArr)));
                            int iA = sVar4.a();
                            F[] fArr = this.f1895K;
                            int length = fArr.length;
                            int i15 = 0;
                            while (i15 < length) {
                                F f3 = fArr[i15];
                                sVar4.M(0);
                                f3.e(iA, sVar4);
                                i15++;
                                j8 = j8;
                            }
                            if (jA == j8) {
                                arrayDeque.addLast(new m(iA, j4, true));
                                this.f1918z += iA;
                            } else if (!arrayDeque.isEmpty()) {
                                arrayDeque.addLast(new m(iA, jA, false));
                                this.f1918z += iA;
                            } else if (e5 == null || e5.e()) {
                                if (e5 != null) {
                                    jA = e5.a(jA);
                                }
                                long j11 = jA;
                                for (F f5 : this.f1895K) {
                                    f5.g(j11, 1, iA, 0, null);
                                }
                            } else {
                                arrayDeque.addLast(new m(iA, jA, false));
                                this.f1918z += iA;
                            }
                        }
                    } else {
                        pVar.q(i13);
                    }
                    j(pVar.getPosition());
                }
            } else {
                int i16 = this.f1917w;
                long length2 = 0;
                X.s sVar5 = this.f1909m;
                if (i16 == 0) {
                    if (!pVar.h(sVar5.f2798a, 0, 8, true)) {
                        long j12 = this.f1898O;
                        if (j12 == -1) {
                            c0128c.c(0);
                            return -1;
                        }
                        c0093s.f2278a = j12;
                        this.f1898O = -1L;
                        p104z0.q qVar = this.f1894J;
                        bVar.getClass();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        for (p104z0.k kVar : bVar.f7801a.values()) {
                            arrayList.add(kVar.f9347b);
                            arrayList2.add(kVar.f9348c);
                            arrayList3.add(kVar.d);
                            arrayList4.add(kVar.f9349e);
                        }
                        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
                        for (int[] iArr2 : iArr) {
                            length2 += (long) iArr2.length;
                        }
                        int i17 = (int) length2;
                        p000a.a.k(length2 == ((long) i17), "the total number of elements (%s) in the arrays must fit in an int", length2);
                        int[] iArr3 = new int[i17];
                        int length3 = 0;
                        for (int[] iArr4 : iArr) {
                            System.arraycopy(iArr4, 0, iArr3, length3, iArr4.length);
                            length3 += iArr4.length;
                        }
                        qVar.o(new p104z0.k(iArr3, p092v3.d.c((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), p092v3.d.c((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), p092v3.d.c((long[][]) arrayList4.toArray(new long[arrayList4.size()][]))));
                        this.f1897N = true;
                        return 1;
                    }
                    this.f1917w = 8;
                    sVar5.M(0);
                    this.f1916v = sVar5.B();
                    this.u = sVar5.m();
                }
                long j13 = this.f1916v;
                if (j13 == 1) {
                    pVar.readFully(sVar5.f2798a, 8, 8);
                    this.f1917w += 8;
                    this.f1916v = sVar5.F();
                } else if (j13 == 0) {
                    long length4 = pVar.getLength();
                    if (length4 == -1 && !arrayDeque2.isEmpty()) {
                        length4 = ((Y.d) arrayDeque2.peek()).f3020m;
                    }
                    if (length4 != -1) {
                        this.f1916v = (length4 - pVar.getPosition()) + ((long) this.f1917w);
                    }
                }
                long j14 = this.f1916v;
                int i18 = this.f1917w;
                long j15 = i18;
                if (j14 < j15) {
                    if (this.u != 1718773093 || i18 != 8) {
                        throw H.c("Atom size less than header length (unsupported).");
                    }
                    this.f1916v = j15;
                }
                if (this.f1898O != -1) {
                    if (this.u == 1936286840) {
                        sVar.J((int) this.f1916v);
                        System.arraycopy(sVar5.f2798a, 0, sVar.f2798a, 0, 8);
                        pVar.readFully(sVar.f2798a, 8, (int) (this.f1916v - ((long) this.f1917w)));
                        bVar.a((p104z0.k) i(pVar.B(), sVar).second);
                    } else {
                        pVar.w((int) (this.f1916v - j15), true);
                    }
                    f();
                } else {
                    long position4 = pVar.getPosition() - ((long) this.f1917w);
                    int i19 = this.u;
                    if ((i19 == 1836019558 || i19 == 1835295092) && !this.f1896M) {
                        this.f1894J.o(new B0.b(this.f1886B, position4));
                        this.f1896M = true;
                    }
                    if (this.u == 1836019558) {
                        int size3 = sparseArray.size();
                        for (int i20 = 0; i20 < size3; i20++) {
                            z zVar4 = ((n) sparseArray.valueAt(i20)).f1873b;
                            zVar4.getClass();
                            zVar4.f1980c = position4;
                            zVar4.f1979b = position4;
                        }
                    }
                    int i21 = this.u;
                    if (i21 == 1835295092) {
                        this.f1888D = null;
                        this.y = position4 + this.f1916v;
                        this.f1915t = 2;
                    } else if (i21 == 1836019574 || i21 == 1953653099 || i21 == 1835297121 || i21 == 1835626086 || i21 == 1937007212 || i21 == 1836019558 || i21 == 1953653094 || i21 == 1836475768 || i21 == 1701082227 || i21 == 1835365473) {
                        long position5 = pVar.getPosition();
                        long j16 = this.f1916v;
                        long j17 = (position5 + j16) - 8;
                        if (j16 != this.f1917w && this.u == 1835365473) {
                            sVar.J(8);
                            pVar.D(sVar.f2798a, 0, 8);
                            j.a(sVar);
                            pVar.q(sVar.f2799b);
                            pVar.p();
                        }
                        arrayDeque2.push(new Y.d(j17, this.u));
                        if (this.f1916v == this.f1917w) {
                            j(j17);
                        } else {
                            f();
                        }
                    } else if (i21 == 1751411826 || i21 == 1835296868 || i21 == 1836476516 || i21 == 1936286840 || i21 == 1937011556 || i21 == 1937011827 || i21 == 1668576371 || i21 == 1937011555 || i21 == 1937011578 || i21 == 1937013298 || i21 == 1937007471 || i21 == 1668232756 || i21 == 1937011571 || i21 == 1952867444 || i21 == 1952868452 || i21 == 1953196132 || i21 == 1953654136 || i21 == 1953658222 || i21 == 1886614376 || i21 == 1935763834 || i21 == 1935763823 || i21 == 1936027235 || i21 == 1970628964 || i21 == 1935828848 || i21 == 1936158820 || i21 == 1701606260 || i21 == 1835362404 || i21 == 1701671783 || i21 == 1969517665 || i21 == 1801812339 || i21 == 1768715124) {
                        if (this.f1917w != 8) {
                            throw H.c("Leaf atom defines extended atom size (unsupported).");
                        }
                        if (this.f1916v > 2147483647L) {
                            throw H.c("Leaf atom with length > 2147483647 (unsupported).");
                        }
                        X.s sVar6 = new X.s((int) this.f1916v);
                        System.arraycopy(sVar5.f2798a, 0, sVar6.f2798a, 0, 8);
                        this.x = sVar6;
                        this.f1915t = 1;
                    } else {
                        if (this.f1916v > 2147483647L) {
                            throw H.c("Skipping atom with length > 2147483647 (unsupported).");
                        }
                        this.x = null;
                        this.f1915t = 1;
                    }
                }
            }
        }
        z zVar5 = nVar.f1873b;
        String str4 = "video/avc";
        if (this.f1915t == 3) {
            this.f1889E = !nVar.f1882m ? nVar.d.d[nVar.f1876f] : zVar5.f1983h[nVar.f1876f];
            C0091p c0091p = nVar.d.f1827a.g;
            this.f1892H = !((!Objects.equals(c0091p.n, "video/avc") ? !(!Objects.equals(c0091p.n, "video/hevc") || (i4 & 128) == 0) : (i4 & 64) != 0) ? false : z4);
            if (nVar.f1876f < nVar.f1878i) {
                pVar.q(this.f1889E);
                y yVarB = nVar.b();
                if (yVarB != null) {
                    X.s sVar7 = zVar5.n;
                    int i22 = yVarB.d;
                    if (i22 != 0) {
                        sVar7.N(i22);
                    }
                    int i23 = nVar.f1876f;
                    if (zVar5.f1986k && zVar5.f1987l[i23]) {
                        sVar7.N(sVar7.G() * 6);
                    }
                }
                if (!nVar.c()) {
                    this.f1888D = null;
                }
                this.f1915t = 3;
                return 0;
            }
            if (nVar.d.f1827a.f1969h == z4) {
                this.f1889E -= 8;
                pVar.q(i5);
            }
            if ("audio/ac4".equals(nVar.d.f1827a.g.n)) {
                this.f1890F = nVar.d(this.f1889E, 7);
                AbstractC0392b.i(this.f1889E, sVar);
                nVar.f1872a.e(7, sVar);
                this.f1890F += 7;
                i8 = 0;
            } else {
                i8 = 0;
                this.f1890F = nVar.d(this.f1889E, 0);
            }
            this.f1889E += this.f1890F;
            this.f1915t = 4;
            this.f1891G = i8;
        }
        A a4 = nVar.d;
        x xVar = a4.f1827a;
        F f6 = nVar.f1872a;
        long jA2 = nVar.f1882m ? zVar5.f1984i[nVar.f1876f] : a4.f1831f[nVar.f1876f];
        if (e5 != null) {
            jA2 = e5.a(jA2);
        }
        int i24 = xVar.f1972k;
        C0091p c0091p2 = xVar.g;
        if (i24 == 0) {
            nVar2 = nVar;
            while (true) {
                int i25 = this.f1890F;
                int i26 = this.f1889E;
                if (i25 >= i26) {
                    break;
                }
                this.f1890F += f6.b(pVar, i26 - i25, false);
            }
        } else {
            X.s sVar8 = this.g;
            byte[] bArr2 = sVar8.f2798a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[2] = 0;
            int i27 = 4 - i24;
            nVar2 = nVar;
            while (true) {
                int i28 = i24;
                if (this.f1890F >= this.f1889E) {
                    break;
                }
                int i29 = this.f1891G;
                if (i29 == 0) {
                    if (this.L.length > 0 || !this.f1892H) {
                        int iE2 = Y.q.e(c0091p2);
                        if (i28 + iE2 <= this.f1889E - this.f1890F) {
                            i7 = iE2;
                        } else {
                            i7 = 0;
                        }
                    } else {
                        i7 = 0;
                    }
                    pVar.readFully(bArr2, i27, i28 + i7);
                    sVar8.M(0);
                    int iM = sVar8.m();
                    if (iM < 0) {
                        throw H.a(null, "Invalid NAL length");
                    }
                    this.f1891G = iM - i7;
                    X.s sVar9 = this.f1903f;
                    i6 = i27;
                    sVar9.M(0);
                    f6.e(4, sVar9);
                    this.f1890F += 4;
                    this.f1889E += i6;
                    if (this.L.length <= 0 || i7 <= 0) {
                        str = str4;
                    } else {
                        byte b5 = bArr2[4];
                        String strC = Y.q.c(c0091p2);
                        if (Objects.equals(strC, str4)) {
                            str = str4;
                            if ((b5 & 31) != 6) {
                            }
                            z5 = true;
                            this.f1893I = z5;
                            f6.e(i7, sVar8);
                            this.f1890F += i7;
                            if (i7 <= 0 && !this.f1892H && Y.q.d(bArr2, i7, c0091p2)) {
                                this.f1892H = true;
                            }
                        } else {
                            str = str4;
                        }
                        if (Objects.equals(strC, "video/hevc") && ((b5 & 126) >> 1) == 39) {
                            z5 = true;
                        }
                        this.f1893I = z5;
                        f6.e(i7, sVar8);
                        this.f1890F += i7;
                        if (i7 <= 0) {
                        }
                    }
                    z5 = false;
                    this.f1893I = z5;
                    f6.e(i7, sVar8);
                    this.f1890F += i7;
                    if (i7 <= 0) {
                    }
                } else {
                    str = str4;
                    i6 = i27;
                    if (this.f1893I) {
                        X.s sVar10 = this.f1904h;
                        sVar10.J(i29);
                        pVar.readFully(sVar10.f2798a, 0, this.f1891G);
                        f6.e(this.f1891G, sVar10);
                        int i30 = this.f1891G;
                        int iN = Y.q.n(sVar10.f2798a, sVar10.f2800c);
                        sVar10.M(0);
                        sVar10.L(iN);
                        int i31 = c0091p2.f2267p;
                        if (i31 == -1) {
                            if (c0128c.f2752a != 0) {
                                c0128c.h(0);
                            }
                        } else if (c0128c.f2752a != i31) {
                            c0128c.h(i31);
                        }
                        c0128c.a(jA2, sVar10);
                        if ((nVar2.a() & 4) != 0) {
                            c0128c.c(0);
                        }
                        iB = i30;
                    } else {
                        iB = f6.b(pVar, i29, false);
                    }
                    this.f1890F += iB;
                    this.f1891G -= iB;
                }
                i24 = i28;
                i27 = i6;
                str4 = str;
            }
        }
        int iA2 = nVar2.a();
        if (!this.f1892H) {
            iA2 |= 67108864;
        }
        int i32 = iA2;
        y yVarB2 = nVar2.b();
        long j18 = jA2;
        f6.g(j18, i32, this.f1889E, 0, yVarB2 != null ? yVarB2.f1976c : null);
        while (!arrayDeque.isEmpty()) {
            m mVar = (m) arrayDeque.removeFirst();
            this.f1918z -= mVar.f1871c;
            long jA3 = mVar.f1869a;
            if (mVar.f1870b) {
                jA3 += j18;
            }
            if (e5 != null) {
                jA3 = e5.a(jA3);
            }
            long j19 = jA3;
            for (F f7 : this.f1895K) {
                f7.g(j19, 1, mVar.f1871c, this.f1918z, null);
            }
        }
        if (!nVar2.c()) {
            this.f1888D = null;
        }
        this.f1915t = 3;
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    @Override // p104z0.o
    public final void e(p104z0.q qVar) {
        int i4;
        String str;
        int i5 = this.f1900b;
        this.f1894J = (i5 & 32) == 0 ? new V.b(qVar, this.f1899a) : qVar;
        f();
        F[] fArr = new F[2];
        this.f1895K = fArr;
        F f3 = this.f1912q;
        if (f3 != null) {
            fArr[0] = f3;
            i4 = 1;
        } else {
            i4 = 0;
        }
        int i6 = 100;
        if ((i5 & 4) != 0) {
            fArr[i4] = this.f1894J.u(100, 5);
            i6 = 101;
            i4++;
        }
        F[] fArr2 = (F[]) X.G.O(i4, this.f1895K);
        this.f1895K = fArr2;
        for (F f5 : fArr2) {
            f5.a(f1884Q);
        }
        List list = this.d;
        this.L = new F[list.size()];
        int i7 = 0;
        while (i7 < this.L.length) {
            F fU = this.f1894J.u(i6, 3);
            fU.a((C0091p) list.get(i7));
            this.L[i7] = fU;
            i7++;
            i6++;
        }
        x xVar = this.f1901c;
        if (xVar != null) {
            C0091p c0091p = xVar.g;
            C0090o c0090oA = c0091p.a();
            String str2 = c0091p.n;
            if (G.m(str2)) {
                str = "video/mp4";
            } else if (G.i(str2)) {
                str = "audio/mp4";
            } else if (!G.k(str2)) {
                str = "application/mp4";
            } else if (Objects.equals(str2, "image/heic")) {
                str = "image/heif";
            } else if (Objects.equals(str2, "image/avif")) {
                str = "image/avif";
            } else {
                str = "application/mp4";
            }
            c0090oA.f2229l = G.n(str);
            this.f1902e.put(0, new n(this.f1894J.u(0, xVar.f1965b), new A(this.f1901c, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0), new k(0, 0, 0, 0), new C0091p(c0090oA)));
            this.f1894J.f();
        }
    }

    public final void f() {
        this.f1915t = 0;
        this.f1917w = 0;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0445  */
    /* JADX WARN: Code duplicated, block: B:286:0x067a  */
    public final void j(long j4) throws H {
        U.F f3;
        int i4;
        long j5;
        k kVar;
        int i5;
        k kVar2;
        ArrayList arrayList;
        int i6;
        int i7;
        byte[] bArr;
        int i8;
        boolean z4;
        while (true) {
            ArrayDeque arrayDeque = this.n;
            if (arrayDeque.isEmpty() || ((Y.d) arrayDeque.peek()).f3020m != j4) {
                break;
            }
            Y.d dVar = (Y.d) arrayDeque.pop();
            int i9 = dVar.f3024l;
            ArrayList arrayList2 = dVar.f3021o;
            ArrayList arrayList3 = dVar.n;
            int i10 = this.f1900b;
            int i11 = 12;
            x xVar = this.f1901c;
            SparseArray sparseArray = this.f1902e;
            if (i9 == 1836019574) {
                p000a.a.t("Unexpected moov box.", xVar == null);
                C0087l c0087lG = g(arrayList3);
                Y.d dVarE = dVar.e(1836475768);
                dVarE.getClass();
                ArrayList arrayList4 = dVarE.n;
                SparseArray sparseArray2 = new SparseArray();
                int size = arrayList4.size();
                long jB = -9223372036854775807L;
                int i12 = 0;
                while (i12 < size) {
                    Y.e eVar = (Y.e) arrayList4.get(i12);
                    int i13 = eVar.f3024l;
                    X.s sVar = eVar.f3022m;
                    if (i13 == 1953654136) {
                        sVar.M(i11);
                        arrayList = arrayList4;
                        Pair pairCreate = Pair.create(Integer.valueOf(sVar.m()), new k(sVar.m() - 1, sVar.m(), sVar.m(), sVar.m()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (k) pairCreate.second);
                    } else {
                        arrayList = arrayList4;
                        if (i13 == 1835362404) {
                            sVar.M(8);
                            jB = j.e(sVar.m()) == 0 ? sVar.B() : sVar.F();
                        }
                    }
                    i12++;
                    arrayList4 = arrayList;
                    i11 = 12;
                }
                int i14 = 0;
                Y.d dVarE2 = dVar.e(1835365473);
                U.F f5 = dVarE2 != null ? j.f(dVarE2) : null;
                p104z0.u uVar = new p104z0.u();
                Y.e eVarF = dVar.f(1969517665);
                if (eVarF != null) {
                    U.F fK = j.k(eVarF);
                    uVar.b(fK);
                    f3 = fK;
                } else {
                    f3 = null;
                }
                Y.e eVarF2 = dVar.f(1836476516);
                eVarF2.getClass();
                U.F f6 = new U.F(j.g(eVarF2.f3022m));
                ArrayList arrayListJ = j.j(dVar, uVar, jB, c0087lG, (i10 & 16) != 0, false, new l(this), false);
                int size2 = arrayListJ.size();
                if (sparseArray.size() == 0) {
                    String strB = w.b(arrayListJ);
                    int i15 = 0;
                    while (i15 < size2) {
                        A a4 = (A) arrayListJ.get(i15);
                        x xVar2 = a4.f1827a;
                        p104z0.q qVar = this.f1894J;
                        int i16 = xVar2.f1965b;
                        int i17 = xVar2.f1964a;
                        String str = strB;
                        C0091p c0091p = xVar2.g;
                        long j6 = xVar2.f1967e;
                        F fU = qVar.u(i15, i16);
                        fU.f(j6);
                        int i18 = i15;
                        C0090o c0090oA = c0091p.a();
                        ArrayList arrayList5 = arrayListJ;
                        c0090oA.f2229l = G.n(str);
                        if (i16 == 1) {
                            int i19 = uVar.f9378a;
                            i4 = size2;
                            j5 = j6;
                            if (i19 != -1 && (i5 = uVar.f9379b) != -1) {
                                c0090oA.f2214H = i19;
                                c0090oA.f2215I = i5;
                            }
                        } else {
                            i4 = size2;
                            j5 = j6;
                        }
                        w.k(i16, f5, c0090oA, c0091p.f2264l, f3, f6);
                        if (sparseArray2.size() == 1) {
                            kVar = (k) sparseArray2.valueAt(i14);
                        } else {
                            kVar = (k) sparseArray2.get(i17);
                            kVar.getClass();
                        }
                        sparseArray.put(i17, new n(fU, a4, kVar, new C0091p(c0090oA)));
                        this.f1886B = Math.max(this.f1886B, j5);
                        i15 = i18 + 1;
                        strB = str;
                        arrayListJ = arrayList5;
                        size2 = i4;
                        i14 = 0;
                    }
                    this.f1894J.f();
                } else {
                    ArrayList arrayList6 = arrayListJ;
                    p000a.a.u(sparseArray.size() == size2);
                    int i20 = 0;
                    while (i20 < size2) {
                        ArrayList arrayList7 = arrayList6;
                        A a5 = (A) arrayList7.get(i20);
                        x xVar3 = a5.f1827a;
                        n nVar = (n) sparseArray.get(xVar3.f1964a);
                        int i21 = xVar3.f1964a;
                        if (sparseArray2.size() == 1) {
                            kVar2 = (k) sparseArray2.valueAt(0);
                        } else {
                            kVar2 = (k) sparseArray2.get(i21);
                            kVar2.getClass();
                        }
                        nVar.d = a5;
                        nVar.f1875e = kVar2;
                        nVar.f1872a.a(nVar.f1879j);
                        nVar.e();
                        i20++;
                        arrayList6 = arrayList7;
                    }
                }
            } else if (i9 == 1836019558) {
                boolean z5 = xVar != null;
                int size3 = arrayList2.size();
                int i22 = 0;
                while (i22 < size3) {
                    Y.d dVar2 = (Y.d) arrayList2.get(i22);
                    if (dVar2.f3024l == 1953653094) {
                        Y.e eVarF3 = dVar2.f(1952868452);
                        ArrayList arrayList8 = dVar2.n;
                        eVarF3.getClass();
                        X.s sVar2 = eVarF3.f3022m;
                        sVar2.M(8);
                        int iM = sVar2.m();
                        byte[] bArr2 = j.f1864a;
                        n nVar2 = (n) (z5 ? sparseArray.valueAt(0) : sparseArray.get(sVar2.m()));
                        if (nVar2 == null) {
                            size3 = size3;
                            i22 = i22;
                            arrayList2 = arrayList2;
                            arrayList3 = arrayList3;
                            nVar2 = null;
                        } else {
                            z zVar = nVar2.f1873b;
                            if ((iM & 1) != 0) {
                                long jF = sVar2.F();
                                zVar.f1979b = jF;
                                zVar.f1980c = jF;
                            }
                            k kVar3 = nVar2.f1875e;
                            zVar.f1978a = new k((iM & 2) != 0 ? sVar2.m() - 1 : kVar3.f1865a, (iM & 8) != 0 ? sVar2.m() : kVar3.f1866b, (iM & 16) != 0 ? sVar2.m() : kVar3.f1867c, (iM & 32) != 0 ? sVar2.m() : kVar3.d);
                        }
                        if (nVar2 != null) {
                            z zVar2 = nVar2.f1873b;
                            long j7 = zVar2.f1990p;
                            boolean z6 = zVar2.f1991q;
                            nVar2.e();
                            nVar2.f1882m = true;
                            Y.e eVarF4 = dVar2.f(1952867444);
                            if (eVarF4 == null || (i10 & 2) != 0) {
                                zVar2.f1990p = j7;
                                zVar2.f1991q = z6;
                            } else {
                                X.s sVar3 = eVarF4.f3022m;
                                sVar3.M(8);
                                zVar2.f1990p = j.e(sVar3.m()) == 1 ? sVar3.F() : sVar3.B();
                                zVar2.f1991q = true;
                            }
                            int size4 = arrayList8.size();
                            int i23 = 0;
                            int i24 = 0;
                            int i25 = 0;
                            while (true) {
                                i7 = 1953658222;
                                if (i23 >= size4) {
                                    break;
                                }
                                Y.e eVar2 = (Y.e) arrayList8.get(i23);
                                int i26 = i23;
                                if (eVar2.f3024l == 1953658222) {
                                    X.s sVar4 = eVar2.f3022m;
                                    sVar4.M(12);
                                    int iD = sVar4.D();
                                    if (iD > 0) {
                                        i25 += iD;
                                        i24++;
                                    }
                                }
                                i23 = i26 + 1;
                            }
                            nVar2.f1877h = 0;
                            nVar2.g = 0;
                            nVar2.f1876f = 0;
                            zVar2.d = i24;
                            zVar2.f1981e = i25;
                            if (zVar2.g.length < i24) {
                                zVar2.f1982f = new long[i24];
                                zVar2.g = new int[i24];
                            }
                            if (zVar2.f1983h.length < i25) {
                                int i27 = (i25 * 125) / 100;
                                zVar2.f1983h = new int[i27];
                                zVar2.f1984i = new long[i27];
                                zVar2.f1985j = new boolean[i27];
                                zVar2.f1987l = new boolean[i27];
                            }
                            int i28 = 0;
                            int i29 = 0;
                            int i30 = 0;
                            while (true) {
                                long j8 = 0;
                                if (i28 >= size4) {
                                    i6 = i10;
                                    x xVar4 = nVar2.d.f1827a;
                                    k kVar4 = zVar2.f1978a;
                                    kVar4.getClass();
                                    int i31 = kVar4.f1865a;
                                    y[] yVarArr = xVar4.f1973l;
                                    y yVar = yVarArr == null ? null : yVarArr[i31];
                                    Y.e eVarF5 = dVar2.f(1935763834);
                                    if (eVarF5 != null) {
                                        yVar.getClass();
                                        X.s sVar5 = eVarF5.f3022m;
                                        int i32 = yVar.d;
                                        sVar5.M(8);
                                        int iM2 = sVar5.m();
                                        byte[] bArr3 = j.f1864a;
                                        if ((iM2 & 1) == 1) {
                                            sVar5.N(8);
                                        }
                                        int iZ = sVar5.z();
                                        int iD2 = sVar5.D();
                                        if (iD2 > zVar2.f1981e) {
                                            throw H.a(null, "Saiz sample count " + iD2 + " is greater than fragment sample count" + zVar2.f1981e);
                                        }
                                        if (iZ == 0) {
                                            boolean[] zArr = zVar2.f1987l;
                                            i8 = 0;
                                            for (int i33 = 0; i33 < iD2; i33++) {
                                                int iZ2 = sVar5.z();
                                                i8 += iZ2;
                                                zArr[i33] = iZ2 > i32;
                                            }
                                            z4 = false;
                                        } else {
                                            i8 = iZ * iD2;
                                            z4 = false;
                                            Arrays.fill(zVar2.f1987l, 0, iD2, iZ > i32);
                                        }
                                        Arrays.fill(zVar2.f1987l, iD2, zVar2.f1981e, z4);
                                        if (i8 > 0) {
                                            zVar2.n.J(i8);
                                            zVar2.f1986k = true;
                                            zVar2.f1989o = true;
                                        }
                                    }
                                    Y.e eVarF6 = dVar2.f(1935763823);
                                    if (eVarF6 != null) {
                                        X.s sVar6 = eVarF6.f3022m;
                                        sVar6.M(8);
                                        int iM3 = sVar6.m();
                                        byte[] bArr4 = j.f1864a;
                                        if ((iM3 & 1) == 1) {
                                            sVar6.N(8);
                                        }
                                        int iD3 = sVar6.D();
                                        if (iD3 != 1) {
                                            throw H.a(null, "Unexpected saio entry count: " + iD3);
                                        }
                                        zVar2.f1980c += j.e(iM3) == 0 ? sVar6.B() : sVar6.F();
                                    }
                                    Y.e eVarF7 = dVar2.f(1936027235);
                                    if (eVarF7 != null) {
                                        h(eVarF7.f3022m, 0, zVar2);
                                    }
                                    String str2 = yVar != null ? yVar.f1975b : null;
                                    X.s sVar7 = null;
                                    X.s sVar8 = null;
                                    for (int i34 = 0; i34 < arrayList8.size(); i34++) {
                                        Y.e eVar3 = (Y.e) arrayList8.get(i34);
                                        X.s sVar9 = eVar3.f3022m;
                                        int i35 = eVar3.f3024l;
                                        if (i35 == 1935828848) {
                                            sVar9.M(12);
                                            if (sVar9.m() == 1936025959) {
                                                sVar7 = sVar9;
                                            }
                                        } else if (i35 == 1936158820) {
                                            sVar9.M(12);
                                            if (sVar9.m() == 1936025959) {
                                                sVar8 = sVar9;
                                            }
                                        }
                                    }
                                    if (sVar7 != null && sVar8 != null) {
                                        sVar7.M(8);
                                        int iE = j.e(sVar7.m());
                                        sVar7.N(4);
                                        if (iE == 1) {
                                            sVar7.N(4);
                                        }
                                        if (sVar7.m() != 1) {
                                            throw H.c("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        sVar8.M(8);
                                        int iE2 = j.e(sVar8.m());
                                        sVar8.N(4);
                                        if (iE2 == 1) {
                                            if (sVar8.B() == 0) {
                                                throw H.c("Variable length description in sgpd found (unsupported)");
                                            }
                                        } else if (iE2 >= 2) {
                                            sVar8.N(4);
                                        }
                                        if (sVar8.B() != 1) {
                                            throw H.c("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        sVar8.N(1);
                                        int iZ3 = sVar8.z();
                                        int i36 = (iZ3 & 240) >> 4;
                                        int i37 = iZ3 & 15;
                                        boolean z7 = sVar8.z() == 1;
                                        if (z7) {
                                            int iZ4 = sVar8.z();
                                            byte[] bArr5 = new byte[16];
                                            sVar8.k(bArr5, 0, 16);
                                            if (iZ4 == 0) {
                                                int iZ5 = sVar8.z();
                                                byte[] bArr6 = new byte[iZ5];
                                                sVar8.k(bArr6, 0, iZ5);
                                                bArr = bArr6;
                                            } else {
                                                bArr = null;
                                            }
                                            zVar2.f1986k = true;
                                            zVar2.f1988m = new y(z7, str2, iZ4, bArr5, i36, i37, bArr);
                                        }
                                    }
                                    int size5 = arrayList8.size();
                                    for (int i38 = 0; i38 < size5; i38++) {
                                        Y.e eVar4 = (Y.e) arrayList8.get(i38);
                                        if (eVar4.f3024l == 1970628964) {
                                            X.s sVar10 = eVar4.f3022m;
                                            sVar10.M(8);
                                            byte[] bArr7 = this.f1905i;
                                            sVar10.k(bArr7, 0, 16);
                                            if (Arrays.equals(bArr7, f1883P)) {
                                                h(sVar10, 16, zVar2);
                                            }
                                        }
                                    }
                                    break;
                                }
                                Y.e eVar5 = (Y.e) arrayList8.get(i28);
                                int i39 = size4;
                                if (eVar5.f3024l == i7) {
                                    int i40 = i29 + 1;
                                    X.s sVar11 = eVar5.f3022m;
                                    sVar11.M(8);
                                    int iM4 = sVar11.m();
                                    byte[] bArr8 = j.f1864a;
                                    x xVar5 = nVar2.d.f1827a;
                                    k kVar5 = zVar2.f1978a;
                                    String str3 = X.G.f2730a;
                                    int i41 = i29;
                                    zVar2.g[i41] = sVar11.D();
                                    long[] jArr = zVar2.f1982f;
                                    int i42 = i30;
                                    long j9 = zVar2.f1979b;
                                    jArr[i41] = j9;
                                    if ((iM4 & 1) != 0) {
                                        jArr[i41] = j9 + ((long) sVar11.m());
                                    }
                                    boolean z8 = (iM4 & 4) != 0;
                                    int iM5 = kVar5.d;
                                    if (z8) {
                                        iM5 = sVar11.m();
                                    }
                                    boolean z9 = z8;
                                    boolean z10 = (iM4 & 256) != 0;
                                    boolean z11 = (iM4 & 512) != 0;
                                    boolean z12 = (iM4 & 1024) != 0;
                                    boolean z13 = (iM4 & 2048) != 0;
                                    boolean z14 = z12;
                                    long[] jArr2 = xVar5.f1970i;
                                    int i43 = iM5;
                                    long[] jArr3 = xVar5.f1971j;
                                    if (jArr2 != null && jArr2.length == 1 && jArr3 != null) {
                                        long j10 = jArr2[0];
                                        if (j10 == 0) {
                                            j8 = jArr3[0];
                                        } else {
                                            long j11 = xVar5.d;
                                            RoundingMode roundingMode = RoundingMode.DOWN;
                                            if (X.G.U(j10, 1000000L, j11, roundingMode) + X.G.U(jArr3[0], 1000000L, xVar5.f1966c, roundingMode) >= xVar5.f1967e) {
                                                j8 = jArr3[0];
                                            }
                                        }
                                    }
                                    int[] iArr = zVar2.f1983h;
                                    long[] jArr4 = zVar2.f1984i;
                                    boolean[] zArr2 = zVar2.f1985j;
                                    boolean z15 = xVar5.f1965b == 2 && (i10 & 1) != 0;
                                    i30 = i42 + zVar2.g[i41];
                                    boolean z16 = z13;
                                    long j12 = xVar5.f1966c;
                                    long j13 = zVar2.f1990p;
                                    int i44 = i42;
                                    while (i44 < i30) {
                                        int iM6 = z10 ? sVar11.m() : kVar5.f1866b;
                                        boolean z17 = z15;
                                        if (iM6 < 0) {
                                            throw H.a(null, "Unexpected negative value: " + iM6);
                                        }
                                        int iM7 = z11 ? sVar11.m() : kVar5.f1867c;
                                        if (iM7 < 0) {
                                            throw H.a(null, "Unexpected negative value: " + iM7);
                                        }
                                        int iM8 = z14 ? sVar11.m() : (i44 == 0 && z9) ? i43 : kVar5.d;
                                        long jU = X.G.U((((long) (z16 ? sVar11.m() : 0)) + j13) - j8, 1000000L, j12, RoundingMode.DOWN);
                                        jArr4[i44] = jU;
                                        if (!zVar2.f1991q) {
                                            jArr4[i44] = jU + nVar2.d.f1833i;
                                        }
                                        iArr[i44] = iM7;
                                        zArr2[i44] = ((iM8 >> 16) & 1) == 0 && (!z17 || i44 == 0);
                                        j13 += (long) iM6;
                                        i44++;
                                        z15 = z17;
                                        i30 = i30;
                                        kVar5 = kVar5;
                                    }
                                    zVar2.f1990p = j13;
                                    i29 = i40;
                                }
                                i28++;
                                size4 = i39;
                                i10 = i10;
                                i7 = 1953658222;
                            }
                        } else {
                            i6 = i10;
                        }
                    } else {
                        size3 = size3;
                        i22 = i22;
                        arrayList2 = arrayList2;
                        arrayList3 = arrayList3;
                        i6 = i10;
                    }
                    i22++;
                    size3 = size3;
                    arrayList2 = arrayList2;
                    arrayList3 = arrayList3;
                    i10 = i6;
                }
                C0087l c0087lG2 = g(arrayList3);
                if (c0087lG2 != null) {
                    int size6 = sparseArray.size();
                    for (int i45 = 0; i45 < size6; i45++) {
                        n nVar3 = (n) sparseArray.valueAt(i45);
                        x xVar6 = nVar3.d.f1827a;
                        k kVar6 = nVar3.f1873b.f1978a;
                        String str4 = X.G.f2730a;
                        int i46 = kVar6.f1865a;
                        y[] yVarArr2 = xVar6.f1973l;
                        y yVar2 = yVarArr2 == null ? null : yVarArr2[i46];
                        C0087l c0087lA = c0087lG2.a(yVar2 != null ? yVar2.f1975b : null);
                        C0090o c0090oA2 = nVar3.f1879j.a();
                        c0090oA2.f2233q = c0087lA;
                        nVar3.f1872a.a(new C0091p(c0090oA2));
                    }
                }
                if (this.f1885A != -9223372036854775807L) {
                    int size7 = sparseArray.size();
                    for (int i47 = 0; i47 < size7; i47++) {
                        n nVar4 = (n) sparseArray.valueAt(i47);
                        long j14 = this.f1885A;
                        int i48 = nVar4.f1876f;
                        while (true) {
                            z zVar3 = nVar4.f1873b;
                            if (i48 >= zVar3.f1981e || zVar3.f1984i[i48] > j14) {
                                break;
                            }
                            if (zVar3.f1985j[i48]) {
                                nVar4.f1878i = i48;
                            }
                            i48++;
                        }
                    }
                    this.f1885A = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((Y.d) arrayDeque.peek()).f3021o.add(dVar);
            }
        }
        f();
    }

    @Override // p104z0.o
    public final void release() {
    }
}
