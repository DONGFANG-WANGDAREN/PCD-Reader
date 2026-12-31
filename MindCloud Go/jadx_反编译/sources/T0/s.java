package T0;

import U.C0090o;
import U.C0091p;
import U.C0093s;
import U.E;
import U.H;
import io.sentry.SentryReplayEvent;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import p091v2.G;
import p091v2.I;
import p091v2.a0;
import p104z0.AbstractC0392b;
import p104z0.C;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class s implements p104z0.o {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f1930A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public p104z0.q f1931B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public r[] f1932C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long[][] f1933D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f1934E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public I0.b f1935F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W0.j f1936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1938c;
    public final X.s d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X.s f1939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X.s f1940f;
    public final X.s g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayDeque f1941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v f1942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f1943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a0 f1944k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1945l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1946m;
    public long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1947o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public X.s f1948p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1949q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1950r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1951s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1952t;
    public boolean u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1953v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1954w;
    public long x;
    public boolean y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1955z;

    public s(W0.j jVar, int i4) {
        this.f1936a = jVar;
        this.f1937b = i4;
        this.f1938c = (i4 & 256) != 0;
        G g = I.f8912l;
        this.f1944k = a0.f8942o;
        this.f1945l = (i4 & 4) != 0 ? 3 : 0;
        this.f1942i = new v();
        this.f1943j = new ArrayList();
        this.g = new X.s(16);
        this.f1941h = new ArrayDeque();
        this.d = new X.s(Y.q.f3075a);
        this.f1939e = new X.s(6);
        this.f1940f = new X.s();
        this.f1949q = -1;
        this.f1931B = p104z0.q.f9365i;
        this.f1932C = new r[0];
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        this.f1941h.clear();
        this.f1947o = 0;
        this.f1949q = -1;
        this.f1950r = 0;
        this.f1951s = 0;
        this.f1952t = 0;
        this.u = false;
        this.f1955z = false;
        if (j4 == 0) {
            if (this.f1945l != 3) {
                this.f1945l = 0;
                this.f1947o = 0;
                return;
            } else {
                v vVar = this.f1942i;
                vVar.f1960a.clear();
                vVar.f1961b = 0;
                this.f1943j.clear();
                return;
            }
        }
        for (r rVar : this.f1932C) {
            A a4 = rVar.f1926b;
            int iA = a4.a(j5);
            if (iA == -1) {
                iA = a4.b(j5);
            }
            rVar.f1928e = iA;
            p104z0.G g = rVar.d;
            if (g != null) {
                g.f9286b = false;
                g.f9287c = 0;
            }
        }
    }

    @Override // p104z0.o
    public final List b() {
        return this.f1944k;
    }

    @Override // p104z0.o
    public final boolean c(p104z0.p pVar) {
        a0 a0VarN;
        C cL = w.l(pVar, false, (this.f1937b & 2) != 0);
        if (cL != null) {
            a0VarN = I.n(cL);
        } else {
            G g = I.f8912l;
            a0VarN = a0.f8942o;
        }
        this.f1944k = a0VarN;
        return cL == null;
    }

    /* JADX WARN: Code duplicated, block: B:275:0x057a  */
    /* JADX WARN: Code duplicated, block: B:280:0x058e  */
    /* JADX WARN: Code duplicated, block: B:301:0x0601  */
    /* JADX WARN: Code duplicated, block: B:302:0x0614  */
    /* JADX WARN: Code duplicated, block: B:304:0x061a  */
    /* JADX WARN: Code duplicated, block: B:311:0x0630  */
    /* JADX WARN: Code duplicated, block: B:314:0x0644  */
    /* JADX WARN: Code duplicated, block: B:336:0x0683  */
    /* JADX WARN: Code duplicated, block: B:388:0x074e  */
    /* JADX WARN: Code duplicated, block: B:393:0x077b  */
    /* JADX WARN: Code duplicated, block: B:394:0x077f  */
    /* JADX WARN: Code duplicated, block: B:404:0x0591 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:0x0012 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:424:0x0166 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:69:0x010a  */
    /* JADX WARN: Code duplicated, block: B:71:0x011e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p104z0.o
    public final int d(p104z0.p pVar, C0093s c0093s) throws H {
        char c5;
        int i4;
        int i5;
        int i6;
        int iE;
        int i7;
        byte b5;
        char c6;
        int i8;
        ArrayList arrayList;
        List listL;
        int i9;
        List listL2;
        boolean z4;
        boolean z5;
        long j4;
        long length;
        Y.d dVar;
        long j5;
        long j6;
        int i10;
        boolean z6;
        long j7;
        long j8;
        long j9;
        boolean z7;
        if (!this.f1938c || !this.f1955z) {
            while (true) {
                int i11 = this.f1945l;
                ArrayDeque arrayDeque = this.f1941h;
                int i12 = this.f1937b;
                X.s sVar = this.f1940f;
                int i13 = 4;
                int i14 = 2;
                if (i11 == 0) {
                    int i15 = this.f1947o;
                    X.s sVar2 = this.g;
                    if (i15 != 0) {
                        j4 = this.n;
                        if (j4 == 1) {
                            pVar.readFully(sVar2.f2798a, 8, 8);
                            this.f1947o += 8;
                            this.n = sVar2.F();
                        } else if (j4 == 0) {
                            length = pVar.getLength();
                            if (length == -1 && (dVar = (Y.d) arrayDeque.peek()) != null) {
                                length = dVar.f3020m;
                            }
                            if (length != -1) {
                                this.n = (length - pVar.getPosition()) + ((long) this.f1947o);
                            }
                        }
                        j5 = this.n;
                        int i16 = this.f1947o;
                        j6 = i16;
                        if (j5 < j6) {
                            if (this.f1946m == 1718773093 || i16 != 8) {
                                throw H.c("Atom size less than header length (unsupported).");
                            }
                            this.n = j6;
                        }
                        i10 = this.f1946m;
                        if (i10 != 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1701082227 || i10 == 1835365473 || i10 == 1635284069) {
                            z6 = true;
                            long position = pVar.getPosition();
                            j7 = this.n;
                            j8 = this.f1947o;
                            j9 = (position + j7) - j8;
                            if (j7 != j8 && this.f1946m == 1835365473) {
                                sVar.J(8);
                                pVar.D(sVar.f2798a, 0, 8);
                                j.a(sVar);
                                pVar.q(sVar.f2799b);
                                pVar.p();
                            }
                            arrayDeque.push(new Y.d(j9, this.f1946m));
                            if (this.n == this.f1947o) {
                                f(j9);
                            } else {
                                this.f1945l = 0;
                                this.f1947o = 0;
                            }
                        } else if (i10 == 1835296868 || i10 == 1836476516 || i10 == 1751411826 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011571 || i10 == 1668576371 || i10 == 1701606260 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1953196132 || i10 == 1718909296 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124) {
                            p000a.a.u(i16 == 8);
                            p000a.a.u(this.n <= 2147483647L);
                            X.s sVar3 = new X.s((int) this.n);
                            System.arraycopy(sVar2.f2798a, 0, sVar3.f2798a, 0, 8);
                            this.f1948p = sVar3;
                            z6 = true;
                            this.f1945l = 1;
                        } else {
                            long position2 = pVar.getPosition();
                            long j10 = this.f1947o;
                            long j11 = position2 - j10;
                            if (this.f1946m == 1836086884) {
                                this.f1935F = new I0.b(0L, j11, -9223372036854775807L, j11 + j10, this.n - j10);
                            }
                            this.f1948p = null;
                            this.f1945l = 1;
                            z6 = true;
                        }
                        z7 = z6;
                    } else if (pVar.h(sVar2.f2798a, 0, 8, true)) {
                        this.f1947o = 8;
                        sVar2.M(0);
                        this.n = sVar2.B();
                        this.f1946m = sVar2.m();
                        j4 = this.n;
                        if (j4 == 1) {
                            pVar.readFully(sVar2.f2798a, 8, 8);
                            this.f1947o += 8;
                            this.n = sVar2.F();
                        } else if (j4 == 0) {
                            length = pVar.getLength();
                            if (length == -1) {
                                length = dVar.f3020m;
                            }
                            if (length != -1) {
                                this.n = (length - pVar.getPosition()) + ((long) this.f1947o);
                            }
                        }
                        j5 = this.n;
                        int i17 = this.f1947o;
                        j6 = i17;
                        if (j5 < j6) {
                            if (this.f1946m == 1718773093) {
                            }
                            throw H.c("Atom size less than header length (unsupported).");
                        }
                        i10 = this.f1946m;
                        if (i10 != 1836019574) {
                            z6 = true;
                            long position3 = pVar.getPosition();
                            j7 = this.n;
                            j8 = this.f1947o;
                            j9 = (position3 + j7) - j8;
                            if (j7 != j8) {
                                sVar.J(8);
                                pVar.D(sVar.f2798a, 0, 8);
                                j.a(sVar);
                                pVar.q(sVar.f2799b);
                                pVar.p();
                            }
                            arrayDeque.push(new Y.d(j9, this.f1946m));
                            if (this.n == this.f1947o) {
                                f(j9);
                            } else {
                                this.f1945l = 0;
                                this.f1947o = 0;
                            }
                        } else {
                            z6 = true;
                            long position4 = pVar.getPosition();
                            j7 = this.n;
                            j8 = this.f1947o;
                            j9 = (position4 + j7) - j8;
                            if (j7 != j8) {
                                sVar.J(8);
                                pVar.D(sVar.f2798a, 0, 8);
                                j.a(sVar);
                                pVar.q(sVar.f2799b);
                                pVar.p();
                            }
                            arrayDeque.push(new Y.d(j9, this.f1946m));
                            if (this.n == this.f1947o) {
                                f(j9);
                            } else {
                                this.f1945l = 0;
                                this.f1947o = 0;
                            }
                        }
                        z7 = z6;
                    } else {
                        if (this.f1934E == 2 && (i12 & 2) != 0) {
                            F fU = this.f1931B.u(0, 4);
                            I0.b bVar = this.f1935F;
                            U.F f3 = bVar == null ? null : new U.F(bVar);
                            C0090o c0090o = new C0090o();
                            c0090o.f2228k = f3;
                            A2.j.p(c0090o, fU);
                            this.f1931B.f();
                            this.f1931B.o(new B0.b(-9223372036854775807L));
                        }
                        z7 = false;
                    }
                    if (!z7) {
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            long position5 = pVar.getPosition();
                            if (this.f1949q == -1) {
                                int i18 = 0;
                                int i19 = -1;
                                int i20 = -1;
                                boolean z8 = true;
                                boolean z9 = true;
                                long j12 = Long.MAX_VALUE;
                                long j13 = Long.MAX_VALUE;
                                long j14 = Long.MAX_VALUE;
                                while (true) {
                                    r[] rVarArr = this.f1932C;
                                    if (i18 >= rVarArr.length) {
                                        break;
                                    }
                                    r rVar = rVarArr[i18];
                                    int i21 = rVar.f1928e;
                                    A a4 = rVar.f1926b;
                                    if (i21 != a4.f1828b) {
                                        long j15 = a4.f1829c[i21];
                                        long[][] jArr = this.f1933D;
                                        jArr.getClass();
                                        long j16 = jArr[i18][i21];
                                        long j17 = j15 - position5;
                                        boolean z10 = j17 < 0 || j17 >= 262144;
                                        if ((!z10 && z9) || (z10 == z9 && j17 < j14)) {
                                            z9 = z10;
                                            i20 = i18;
                                            j14 = j17;
                                            j13 = j16;
                                        }
                                        if (j16 < j12) {
                                            z8 = z10;
                                            i19 = i18;
                                            j12 = j16;
                                        }
                                    }
                                    i18++;
                                }
                                if (j12 == Long.MAX_VALUE || !z8 || j13 < j12 + SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE) {
                                    i19 = i20;
                                }
                                this.f1949q = i19;
                                if (i19 == -1) {
                                    return -1;
                                }
                            }
                            r rVar2 = this.f1932C[this.f1949q];
                            F f5 = rVar2.f1927c;
                            A a5 = rVar2.f1926b;
                            x xVar = rVar2.f1925a;
                            int i22 = rVar2.f1928e;
                            long[] jArr2 = a5.f1829c;
                            int[] iArr = a5.d;
                            long j18 = jArr2[i22] + this.f1930A;
                            int i23 = iArr[i22];
                            p104z0.G g = rVar2.d;
                            long j19 = (j18 - position5) + ((long) this.f1950r);
                            if (j19 < 0 || j19 >= 262144) {
                                c0093s.f2278a = j18;
                                return 1;
                            }
                            int i24 = xVar.f1969h;
                            int i25 = xVar.f1972k;
                            C0091p c0091p = xVar.g;
                            if (i24 == 1) {
                                j19 += 8;
                                i23 -= 8;
                            }
                            int i26 = i23;
                            pVar.q((int) j19);
                            String str = c0091p.n;
                            String str2 = c0091p.n;
                            if (!Objects.equals(str, "video/avc") ? !Objects.equals(str2, "video/hevc") || (i12 & 128) == 0 : (i12 & 32) == 0) {
                                c5 = 1;
                                this.u = true;
                            } else {
                                c5 = 1;
                            }
                            if (i25 != 0) {
                                X.s sVar4 = this.f1939e;
                                byte[] bArr = sVar4.f2798a;
                                bArr[0] = 0;
                                bArr[c5] = 0;
                                bArr[2] = 0;
                                int i27 = 4 - i25;
                                int i28 = i26 + i27;
                                while (this.f1951s < i28) {
                                    int i29 = this.f1952t;
                                    if (i29 == 0) {
                                        if (this.u || Y.q.e(c0091p) + i25 > iArr[i22] - this.f1950r) {
                                            i6 = i25;
                                            iE = 0;
                                        } else {
                                            iE = Y.q.e(c0091p);
                                            i6 = i25 + iE;
                                        }
                                        pVar.readFully(bArr, i27, i6);
                                        i5 = i28;
                                        this.f1950r += i6;
                                        sVar4.M(0);
                                        int iM = sVar4.m();
                                        if (iM < 0) {
                                            throw H.a(null, "Invalid NAL length");
                                        }
                                        this.f1952t = iM - iE;
                                        X.s sVar5 = this.d;
                                        sVar5.M(0);
                                        int i30 = iE;
                                        f5.e(4, sVar5);
                                        this.f1951s += 4;
                                        if (i30 > 0) {
                                            f5.e(i30, sVar4);
                                            this.f1951s += i30;
                                            if (Y.q.d(bArr, i30, c0091p)) {
                                                this.u = true;
                                            }
                                        }
                                    } else {
                                        i5 = i28;
                                        int iB = f5.b(pVar, i29, false);
                                        this.f1950r += iB;
                                        this.f1951s += iB;
                                        this.f1952t -= iB;
                                    }
                                    i28 = i5;
                                }
                                i4 = i28;
                            } else {
                                if ("audio/ac4".equals(str2)) {
                                    if (this.f1951s == 0) {
                                        AbstractC0392b.i(i26, sVar);
                                        f5.e(7, sVar);
                                        this.f1951s += 7;
                                    }
                                    i26 += 7;
                                } else if (rVar2.f1929f != null && Objects.equals(str2, "audio/mpeg")) {
                                    C0091p c0091p2 = rVar2.f1929f;
                                    sVar.J(4);
                                    pVar.D(sVar.f2798a, 0, 4);
                                    pVar.p();
                                    p004a3.e eVar = new p004a3.e();
                                    F f6 = rVar2.f1927c;
                                    if (eVar.a(sVar.m()) && !Objects.equals(c0091p2.n, (String) eVar.f3380b)) {
                                        C0090o c0090oA = c0091p2.a();
                                        String str3 = (String) eVar.f3380b;
                                        str3.getClass();
                                        c0090oA.f2230m = U.G.n(str3);
                                        c0091p2 = new C0091p(c0090oA);
                                    }
                                    f6.a(c0091p2);
                                    rVar2.f1929f = null;
                                } else if (g != null) {
                                    g.c(pVar);
                                }
                                while (true) {
                                    int i31 = this.f1951s;
                                    if (i31 >= i26) {
                                        break;
                                    }
                                    int iB2 = f5.b(pVar, i26 - i31, false);
                                    this.f1950r += iB2;
                                    this.f1951s += iB2;
                                    this.f1952t -= iB2;
                                }
                                i4 = i26;
                            }
                            long j20 = a5.f1831f[i22];
                            int i32 = a5.g[i22];
                            if (!this.u) {
                                i32 |= 67108864;
                            }
                            int i33 = i32;
                            if (g != null) {
                                g.b(f5, j20, i33, i4, 0, null);
                                if (i22 + 1 == a5.f1828b) {
                                    g.a(f5, null);
                                }
                            } else {
                                f5.g(j20, i33, i4, 0, null);
                            }
                            rVar2.f1928e++;
                            this.f1949q = -1;
                            this.f1950r = 0;
                            this.f1951s = 0;
                            this.f1952t = 0;
                            this.u = false;
                            return 0;
                        }
                        if (i11 != 3) {
                            throw new IllegalStateException();
                        }
                        v vVar = this.f1942i;
                        ArrayList arrayList2 = vVar.f1960a;
                        int i34 = vVar.f1961b;
                        if (i34 != 0) {
                            if (i34 != 1) {
                                short s4 = 2817;
                                int i35 = 8;
                                short s5 = 2192;
                                if (i34 == 2) {
                                    long length2 = pVar.getLength();
                                    int i36 = vVar.f1962c - 20;
                                    X.s sVar6 = new X.s(i36);
                                    pVar.readFully(sVar6.f2798a, 0, i36);
                                    int i37 = 0;
                                    while (i37 < i36 / 12) {
                                        sVar6.N(i14);
                                        sVar6.f(i14);
                                        byte[] bArr2 = sVar6.f2798a;
                                        int i38 = sVar6.f2799b;
                                        int i39 = i14;
                                        int i40 = i38 + 1;
                                        sVar6.f2799b = i40;
                                        int i41 = bArr2[i38] & 255;
                                        sVar6.f2799b = i38 + 2;
                                        short s6 = (short) (i41 | ((bArr2[i40] & 255) << 8));
                                        if (s6 != s5 && s6 != 2816 && s6 != s4) {
                                            if (s6 != 2819 && s6 != 2820) {
                                                sVar6.N(i35);
                                            }
                                            i37++;
                                            i36 = i36;
                                            i14 = i39;
                                            s4 = 2817;
                                            s5 = 2192;
                                            i35 = 8;
                                        }
                                        arrayList2.add(new u((length2 - ((long) vVar.f1962c)) - ((long) sVar6.o()), sVar6.o()));
                                        i37++;
                                        i36 = i36;
                                        i14 = i39;
                                        s4 = 2817;
                                        s5 = 2192;
                                        i35 = 8;
                                    }
                                    if (arrayList2.isEmpty()) {
                                        c0093s.f2278a = 0L;
                                    } else {
                                        vVar.f1961b = 3;
                                        c0093s.f2278a = ((u) arrayList2.get(0)).f1957a;
                                    }
                                } else {
                                    if (i34 != 3) {
                                        throw new IllegalStateException();
                                    }
                                    long position6 = pVar.getPosition();
                                    int length3 = (int) ((pVar.getLength() - pVar.getPosition()) - ((long) vVar.f1962c));
                                    X.s sVar7 = new X.s(length3);
                                    pVar.readFully(sVar7.f2798a, 0, length3);
                                    int i42 = 0;
                                    while (i42 < arrayList2.size()) {
                                        u uVar = (u) arrayList2.get(i42);
                                        sVar7.M((int) (uVar.f1957a - position6));
                                        sVar7.N(i13);
                                        int iO = sVar7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String strX = sVar7.x(iO, charset);
                                        switch (strX.hashCode()) {
                                            case -1711564334:
                                                if (strX.equals("SlowMotion_Data")) {
                                                    b5 = 0;
                                                }
                                                switch (b5) {
                                                    case 0:
                                                        c6 = 2192;
                                                        break;
                                                    case 1:
                                                        c6 = 2819;
                                                        break;
                                                    case 2:
                                                        c6 = 2816;
                                                        break;
                                                    case 3:
                                                        c6 = 2820;
                                                        break;
                                                    case 4:
                                                        c6 = 2817;
                                                        break;
                                                    default:
                                                        throw H.a(null, "Invalid SEF name");
                                                }
                                                i8 = uVar.f1958b - (iO + 8);
                                                if (c6 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listL = v.f1959e.l(sVar7.x(i8, charset));
                                                    for (i9 = 0; i9 < listL.size(); i9++) {
                                                        listL2 = v.d.l((CharSequence) listL.get(i9));
                                                        if (listL2.size() == 3) {
                                                            throw H.a(null, null);
                                                        }
                                                        try {
                                                            arrayList.add(new O0.a(1 << (Integer.parseInt((String) listL2.get(2)) - 1), Long.parseLong((String) listL2.get(0)), Long.parseLong((String) listL2.get(1))));
                                                        } catch (NumberFormatException e5) {
                                                            throw H.a(e5, null);
                                                        }
                                                    }
                                                    this.f1943j.add(new O0.b(arrayList));
                                                } else if (c6 != 2816 && c6 != 2817 && c6 != 2819 && c6 != 2820) {
                                                    throw new IllegalStateException();
                                                }
                                                i42++;
                                                i13 = 4;
                                                break;
                                            case -1332107749:
                                                if (strX.equals("Super_SlowMotion_Edit_Data")) {
                                                    b5 = 1;
                                                }
                                                switch (b5) {
                                                    case 0:
                                                        c6 = 2192;
                                                        break;
                                                    case 1:
                                                        c6 = 2819;
                                                        break;
                                                    case 2:
                                                        c6 = 2816;
                                                        break;
                                                    case 3:
                                                        c6 = 2820;
                                                        break;
                                                    case 4:
                                                        c6 = 2817;
                                                        break;
                                                    default:
                                                        throw H.a(null, "Invalid SEF name");
                                                }
                                                i8 = uVar.f1958b - (iO + 8);
                                                if (c6 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listL = v.f1959e.l(sVar7.x(i8, charset));
                                                    while (i9 < listL.size()) {
                                                        listL2 = v.d.l((CharSequence) listL.get(i9));
                                                        if (listL2.size() == 3) {
                                                            throw H.a(null, null);
                                                        }
                                                        arrayList.add(new O0.a(1 << (Integer.parseInt((String) listL2.get(2)) - 1), Long.parseLong((String) listL2.get(0)), Long.parseLong((String) listL2.get(1))));
                                                    }
                                                    this.f1943j.add(new O0.b(arrayList));
                                                } else if (c6 != 2816) {
                                                    continue;
                                                }
                                                i42++;
                                                i13 = 4;
                                                break;
                                            case -1251387154:
                                                if (strX.equals("Super_SlowMotion_Data")) {
                                                    b5 = 2;
                                                }
                                                switch (b5) {
                                                    case 0:
                                                        c6 = 2192;
                                                        break;
                                                    case 1:
                                                        c6 = 2819;
                                                        break;
                                                    case 2:
                                                        c6 = 2816;
                                                        break;
                                                    case 3:
                                                        c6 = 2820;
                                                        break;
                                                    case 4:
                                                        c6 = 2817;
                                                        break;
                                                    default:
                                                        throw H.a(null, "Invalid SEF name");
                                                }
                                                i8 = uVar.f1958b - (iO + 8);
                                                if (c6 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listL = v.f1959e.l(sVar7.x(i8, charset));
                                                    while (i9 < listL.size()) {
                                                        listL2 = v.d.l((CharSequence) listL.get(i9));
                                                        if (listL2.size() == 3) {
                                                            throw H.a(null, null);
                                                        }
                                                        arrayList.add(new O0.a(1 << (Integer.parseInt((String) listL2.get(2)) - 1), Long.parseLong((String) listL2.get(0)), Long.parseLong((String) listL2.get(1))));
                                                    }
                                                    this.f1943j.add(new O0.b(arrayList));
                                                } else if (c6 != 2816) {
                                                    continue;
                                                }
                                                i42++;
                                                i13 = 4;
                                                break;
                                            case -830665521:
                                                if (strX.equals("Super_SlowMotion_Deflickering_On")) {
                                                    b5 = 3;
                                                }
                                                switch (b5) {
                                                    case 0:
                                                        c6 = 2192;
                                                        break;
                                                    case 1:
                                                        c6 = 2819;
                                                        break;
                                                    case 2:
                                                        c6 = 2816;
                                                        break;
                                                    case 3:
                                                        c6 = 2820;
                                                        break;
                                                    case 4:
                                                        c6 = 2817;
                                                        break;
                                                    default:
                                                        throw H.a(null, "Invalid SEF name");
                                                }
                                                i8 = uVar.f1958b - (iO + 8);
                                                if (c6 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listL = v.f1959e.l(sVar7.x(i8, charset));
                                                    while (i9 < listL.size()) {
                                                        listL2 = v.d.l((CharSequence) listL.get(i9));
                                                        if (listL2.size() == 3) {
                                                            throw H.a(null, null);
                                                        }
                                                        arrayList.add(new O0.a(1 << (Integer.parseInt((String) listL2.get(2)) - 1), Long.parseLong((String) listL2.get(0)), Long.parseLong((String) listL2.get(1))));
                                                    }
                                                    this.f1943j.add(new O0.b(arrayList));
                                                } else if (c6 != 2816) {
                                                    continue;
                                                }
                                                i42++;
                                                i13 = 4;
                                                break;
                                            case 1760745220:
                                                if (strX.equals("Super_SlowMotion_BGM")) {
                                                    b5 = 4;
                                                }
                                                switch (b5) {
                                                    case 0:
                                                        c6 = 2192;
                                                        break;
                                                    case 1:
                                                        c6 = 2819;
                                                        break;
                                                    case 2:
                                                        c6 = 2816;
                                                        break;
                                                    case 3:
                                                        c6 = 2820;
                                                        break;
                                                    case 4:
                                                        c6 = 2817;
                                                        break;
                                                    default:
                                                        throw H.a(null, "Invalid SEF name");
                                                }
                                                i8 = uVar.f1958b - (iO + 8);
                                                if (c6 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listL = v.f1959e.l(sVar7.x(i8, charset));
                                                    while (i9 < listL.size()) {
                                                        listL2 = v.d.l((CharSequence) listL.get(i9));
                                                        if (listL2.size() == 3) {
                                                            throw H.a(null, null);
                                                        }
                                                        arrayList.add(new O0.a(1 << (Integer.parseInt((String) listL2.get(2)) - 1), Long.parseLong((String) listL2.get(0)), Long.parseLong((String) listL2.get(1))));
                                                    }
                                                    this.f1943j.add(new O0.b(arrayList));
                                                } else if (c6 != 2816) {
                                                    continue;
                                                }
                                                i42++;
                                                i13 = 4;
                                                break;
                                        }
                                        b5 = -1;
                                        switch (b5) {
                                            case 0:
                                                c6 = 2192;
                                                break;
                                            case 1:
                                                c6 = 2819;
                                                break;
                                            case 2:
                                                c6 = 2816;
                                                break;
                                            case 3:
                                                c6 = 2820;
                                                break;
                                            case 4:
                                                c6 = 2817;
                                                break;
                                            default:
                                                throw H.a(null, "Invalid SEF name");
                                        }
                                        i8 = uVar.f1958b - (iO + 8);
                                        if (c6 != 2192) {
                                            arrayList = new ArrayList();
                                            listL = v.f1959e.l(sVar7.x(i8, charset));
                                            while (i9 < listL.size()) {
                                                listL2 = v.d.l((CharSequence) listL.get(i9));
                                                if (listL2.size() == 3) {
                                                    throw H.a(null, null);
                                                }
                                                arrayList.add(new O0.a(1 << (Integer.parseInt((String) listL2.get(2)) - 1), Long.parseLong((String) listL2.get(0)), Long.parseLong((String) listL2.get(1))));
                                            }
                                            this.f1943j.add(new O0.b(arrayList));
                                        } else if (c6 != 2816) {
                                            continue;
                                        }
                                        i42++;
                                        i13 = 4;
                                    }
                                    c0093s.f2278a = 0L;
                                }
                            } else {
                                X.s sVar8 = new X.s(8);
                                pVar.readFully(sVar8.f2798a, 0, 8);
                                vVar.f1962c = sVar8.o() + 8;
                                if (sVar8.m() != 1397048916) {
                                    c0093s.f2278a = 0L;
                                } else {
                                    c0093s.f2278a = pVar.getPosition() - ((long) (vVar.f1962c - 12));
                                    vVar.f1961b = 2;
                                }
                            }
                            i7 = 1;
                        } else {
                            long length4 = pVar.getLength();
                            c0093s.f2278a = (length4 == -1 || length4 < 8) ? 0L : length4 - 8;
                            i7 = 1;
                            vVar.f1961b = 1;
                        }
                        if (c0093s.f2278a != 0) {
                            return i7;
                        }
                        this.f1945l = 0;
                        this.f1947o = 0;
                        return i7;
                    }
                    long j21 = this.n - ((long) this.f1947o);
                    long position7 = pVar.getPosition() + j21;
                    X.s sVar9 = this.f1948p;
                    if (sVar9 != null) {
                        pVar.readFully(sVar9.f2798a, this.f1947o, (int) j21);
                        if (this.f1946m == 1718909296) {
                            this.f1953v = true;
                            sVar9.M(8);
                            int iM2 = sVar9.m();
                            int i43 = iM2 != 1751476579 ? iM2 != 1903435808 ? 0 : 1 : 2;
                            if (i43 == 0) {
                                sVar9.N(4);
                                do {
                                    if (sVar9.a() <= 0) {
                                        i43 = 0;
                                        break;
                                    }
                                    int iM3 = sVar9.m();
                                    i43 = iM3 != 1751476579 ? iM3 != 1903435808 ? 0 : 1 : 2;
                                } while (i43 == 0);
                            }
                            this.f1934E = i43;
                        } else if (!arrayDeque.isEmpty()) {
                            ((Y.d) arrayDeque.peek()).n.add(new Y.e(this.f1946m, sVar9));
                        }
                    } else {
                        if (!this.f1953v && this.f1946m == 1835295092) {
                            this.f1934E = 1;
                        }
                        if (j21 < 262144) {
                            pVar.q((int) j21);
                        } else {
                            c0093s.f2278a = pVar.getPosition() + j21;
                            z4 = true;
                        }
                        f(position7);
                        if (this.f1954w) {
                            this.y = true;
                            c0093s.f2278a = this.x;
                            this.f1954w = false;
                            z4 = true;
                        }
                        if (z4 || this.f1945l == 2) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (z5) {
                            return 1;
                        }
                    }
                    z4 = false;
                    f(position7);
                    if (this.f1954w) {
                        this.y = true;
                        c0093s.f2278a = this.x;
                        this.f1954w = false;
                        z4 = true;
                    }
                    if (z4) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        return 1;
                    }
                }
            }
        }
        return -1;
    }

    @Override // p104z0.o
    public final void e(p104z0.q qVar) {
        if ((this.f1937b & 16) == 0) {
            qVar = new V.b(qVar, this.f1936a);
        }
        this.f1931B = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x031c  */
    /* JADX WARN: Code duplicated, block: B:163:0x032c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0347  */
    /* JADX WARN: Code duplicated, block: B:174:0x034d  */
    /* JADX WARN: Code duplicated, block: B:177:0x036a  */
    /* JADX WARN: Code duplicated, block: B:179:0x0373  */
    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:263:0x0134 A[EDGE_INSN: B:263:0x0134->B:74:0x0134 BREAK  A[LOOP:9: B:62:0x0102->B:72:0x012c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:72:0x012c A[LOOP:9: B:62:0x0102->B:72:0x012c, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(long j4) {
        int i4;
        ArrayList arrayList;
        U.F f3;
        boolean z4;
        ArrayDeque arrayDeque;
        boolean z5;
        U.F fK;
        long[][] jArr;
        int i5;
        String str;
        int i6;
        U.F f5;
        long j5;
        int i7;
        int i8;
        int i9;
        U.F f6;
        ArrayList arrayList2;
        U.F f7;
        U.F f8;
        U.F f9;
        U.F f10;
        int i10;
        int i11;
        int i12;
        E e5;
        E e6;
        E e7;
        int i13;
        while (true) {
            ArrayDeque arrayDeque2 = this.f1941h;
            int i14 = 0;
            if (arrayDeque2.isEmpty() || ((Y.d) arrayDeque2.peek()).f3020m != j4) {
                break;
            }
            Y.d dVar = (Y.d) arrayDeque2.pop();
            if (dVar.f3024l == 1836019574) {
                Y.d dVarE = dVar.e(1835365473);
                ArrayList arrayList3 = new ArrayList();
                boolean z6 = this.f1938c;
                long j6 = 0;
                int i15 = this.f1937b;
                if (dVarE != null) {
                    f3 = j.f(dVarE);
                    if (this.y) {
                        f3.getClass();
                        E[] eArr = f3.f2074a;
                        int length = eArr.length;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= length) {
                                e6 = null;
                                break;
                            }
                            E e8 = eArr[i16];
                            if (Y.b.class.isAssignableFrom(e8.getClass())) {
                                e6 = (E) Y.b.class.cast(e8);
                                if (!((Y.b) e6).f3016a.equals("auxiliary.tracks.interleaved")) {
                                    e6 = null;
                                }
                            } else {
                                e6 = null;
                            }
                            if (e6 != null) {
                                break;
                            } else {
                                i16++;
                            }
                        }
                        Y.b bVar = (Y.b) e6;
                        if (bVar != null && bVar.f3017b[0] == 0) {
                            this.f1930A = this.x + 16;
                        }
                        int length2 = eArr.length;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length2) {
                                e7 = null;
                                break;
                            }
                            E e9 = eArr[i17];
                            if (Y.b.class.isAssignableFrom(e9.getClass())) {
                                e7 = (E) Y.b.class.cast(e9);
                                if (!((Y.b) e7).f3016a.equals("auxiliary.tracks.map")) {
                                    e7 = null;
                                }
                            } else {
                                e7 = null;
                            }
                            if (e7 != null) {
                                break;
                            } else {
                                i17++;
                            }
                        }
                        Y.b bVar2 = (Y.b) e7;
                        bVar2.getClass();
                        ArrayList arrayListD = bVar2.d();
                        ArrayList arrayList4 = new ArrayList(arrayListD.size());
                        for (int i18 = 0; i18 < arrayListD.size(); i18++) {
                            int iIntValue = ((Integer) arrayListD.get(i18)).intValue();
                            if (iIntValue == 0) {
                                i13 = 1;
                            } else if (iIntValue != 1) {
                                i13 = 3;
                                if (iIntValue != 2) {
                                    i13 = iIntValue != 3 ? 0 : 4;
                                }
                            } else {
                                i13 = 2;
                            }
                            arrayList4.add(Integer.valueOf(i13));
                        }
                        i4 = 0;
                        arrayList = arrayList4;
                    } else {
                        if (f3 == null || (i15 & 64) == 0) {
                            i4 = 0;
                        } else {
                            E[] eArr2 = f3.f2074a;
                            int length3 = eArr2.length;
                            int i19 = 0;
                            while (true) {
                                if (i19 >= length3) {
                                    i4 = i14;
                                    e5 = null;
                                    break;
                                }
                                E e10 = eArr2[i19];
                                if (Y.b.class.isAssignableFrom(e10.getClass())) {
                                    e5 = (E) Y.b.class.cast(e10);
                                    i4 = i14;
                                    if (!((Y.b) e5).f3016a.equals("auxiliary.tracks.offset")) {
                                    }
                                    if (e5 != null) {
                                        break;
                                    }
                                    i19++;
                                    i14 = i4;
                                } else {
                                    i4 = i14;
                                }
                                e5 = null;
                                if (e5 != null) {
                                    break;
                                    break;
                                } else {
                                    i19++;
                                    i14 = i4;
                                }
                            }
                            Y.b bVar3 = (Y.b) e5;
                            if (bVar3 != null) {
                                long jF = new X.s(bVar3.f3017b).F();
                                if (jF > 0) {
                                    this.x = jF;
                                    this.f1954w = true;
                                    arrayDeque = arrayDeque2;
                                    z5 = true;
                                    z4 = z6;
                                }
                                arrayDeque.clear();
                                this.f1955z = z5;
                                if (this.f1954w && !z4) {
                                    this.f1945l = 2;
                                }
                            }
                        }
                        arrayList = arrayList3;
                    }
                } else {
                    i4 = 0;
                    arrayList = arrayList3;
                    f3 = null;
                }
                ArrayList arrayList5 = new ArrayList();
                boolean z7 = this.f1934E == 1 ? 1 : i4;
                p104z0.u uVar = new p104z0.u();
                Y.e eVarF = dVar.f(1969517665);
                if (eVarF != null) {
                    fK = j.k(eVarF);
                    uVar.b(fK);
                } else {
                    fK = null;
                }
                Y.e eVarF2 = dVar.f(1836476516);
                eVarF2.getClass();
                E[] eArr3 = new E[1];
                eArr3[i4] = j.g(eVarF2.f3022m);
                U.F f11 = new U.F(eArr3);
                U.F f12 = fK;
                ArrayList arrayListJ = j.j(dVar, uVar, -9223372036854775807L, null, (i15 & 1) != 0 ? 1 : i4, z7, new A0.a(7), this.f1938c);
                if (this.y) {
                    boolean z8 = arrayList.size() == arrayListJ.size() ? 1 : i4;
                    Locale locale = Locale.US;
                    p000a.a.t("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + arrayListJ.size() + ")", z8);
                }
                String strB = w.b(arrayListJ);
                int i20 = i4;
                int i21 = i20;
                long j7 = -9223372036854775807L;
                int size = -1;
                while (i20 < arrayListJ.size()) {
                    A a4 = (A) arrayListJ.get(i20);
                    int i22 = a4.f1828b;
                    ArrayDeque arrayDeque3 = arrayDeque2;
                    int i23 = a4.f1830e;
                    x xVar = a4.f1827a;
                    if (i22 == 0) {
                        arrayList = arrayList;
                        str = strB;
                        i6 = i20;
                        i5 = i21;
                        f8 = f12;
                        f9 = f11;
                        f10 = f3;
                    } else {
                        p104z0.q qVar = this.f1931B;
                        i5 = i21 + 1;
                        str = strB;
                        int i24 = xVar.f1965b;
                        C0091p c0091p = xVar.g;
                        F fU = qVar.u(i21, i24);
                        r rVar = new r(xVar, a4, fU);
                        U.F f13 = f3;
                        long j8 = xVar.f1967e;
                        if (j8 == -9223372036854775807L) {
                            j8 = a4.f1833i;
                        }
                        fU.f(j8);
                        long jMax = Math.max(j7, j8);
                        String str2 = c0091p.n;
                        String str3 = c0091p.n;
                        int i25 = "audio/true-hd".equals(str2) ? i23 * 16 : i23 + 30;
                        C0090o c0090oA = c0091p.a();
                        c0090oA.n = i25;
                        if (i24 == 2) {
                            int i26 = c0091p.f2259f;
                            if ((i15 & 8) != 0) {
                                i26 |= size == -1 ? 1 : 2;
                            }
                            int i27 = i26;
                            if (this.y) {
                                i12 = i27 | 32768;
                                c0090oA.g = ((Integer) arrayList.get(i20)).intValue();
                            } else {
                                i12 = i27;
                            }
                            c0090oA.f2224f = i12;
                        } else {
                            arrayList = arrayList;
                        }
                        long[] jArr2 = a4.f1831f;
                        int[] iArr = a4.f1832h;
                        boolean z9 = a4.f1834j;
                        if (U.G.m(str3)) {
                            int iMin = Math.min(z9 ? a4.f1828b : iArr.length, 20);
                            p000a.a.u(j8 != -9223372036854775807L ? 1 : i4);
                            i6 = i20;
                            f5 = f13;
                            long jMin = Math.min(j8, 10000000L);
                            int i28 = i4;
                            int i29 = i28;
                            int i30 = -1;
                            while (i28 < iMin) {
                                int i31 = z9 ? i28 : iArr[i28];
                                long j9 = jArr2[i31];
                                if (j9 > jMin) {
                                    break;
                                }
                                if (j9 >= 0 && (i8 = a4.d[(i7 = i31)]) > i29) {
                                    i29 = i8;
                                    i30 = i7;
                                }
                                i28++;
                            }
                            if (i30 != -1) {
                                j5 = jArr2[i30];
                            }
                            if (j5 != -9223372036854775807L) {
                                I0.c cVar = new I0.c(j5);
                                i9 = 1;
                                E[] eArr4 = new E[1];
                                eArr4[i4] = cVar;
                                f6 = new U.F(eArr4);
                            } else {
                                i9 = 1;
                                f6 = null;
                            }
                            if (i24 == i9 && (i10 = uVar.f9378a) != -1 && (i11 = uVar.f9379b) != -1) {
                                c0090oA.f2214H = i10;
                                c0090oA.f2215I = i11;
                            }
                            U.F f14 = c0091p.f2264l;
                            arrayList2 = this.f1943j;
                            if (arrayList2.isEmpty()) {
                                f7 = null;
                            } else {
                                f7 = new U.F(arrayList2);
                            }
                            f8 = f12;
                            f9 = f11;
                            U.F[] fArr = {f7, f8, f9, f6};
                            f10 = f5;
                            w.k(i24, f10, c0090oA, f14, fArr);
                            c0090oA.f2229l = U.G.n(str);
                            if (Objects.equals(str3, "audio/mpeg")) {
                                rVar.f1929f = new C0091p(c0090oA);
                            } else {
                                A2.j.p(c0090oA, rVar.f1927c);
                            }
                            if (i24 == 2 && size == -1) {
                                size = arrayList5.size();
                            }
                            arrayList5.add(rVar);
                            j7 = jMax;
                        } else {
                            i6 = i20;
                            f5 = f13;
                        }
                        j5 = -9223372036854775807L;
                        if (j5 != -9223372036854775807L) {
                            I0.c cVar2 = new I0.c(j5);
                            i9 = 1;
                            E[] eArr5 = new E[1];
                            eArr5[i4] = cVar2;
                            f6 = new U.F(eArr5);
                        } else {
                            i9 = 1;
                            f6 = null;
                        }
                        if (i24 == i9) {
                            c0090oA.f2214H = i10;
                            c0090oA.f2215I = i11;
                        }
                        U.F f15 = c0091p.f2264l;
                        arrayList2 = this.f1943j;
                        if (arrayList2.isEmpty()) {
                            f7 = null;
                        } else {
                            f7 = new U.F(arrayList2);
                        }
                        f8 = f12;
                        f9 = f11;
                        U.F[] fArr2 = {f7, f8, f9, f6};
                        f10 = f5;
                        w.k(i24, f10, c0090oA, f15, fArr2);
                        c0090oA.f2229l = U.G.n(str);
                        if (Objects.equals(str3, "audio/mpeg")) {
                            rVar.f1929f = new C0091p(c0090oA);
                        } else {
                            A2.j.p(c0090oA, rVar.f1927c);
                        }
                        if (i24 == 2) {
                            size = arrayList5.size();
                        }
                        arrayList5.add(rVar);
                        j7 = jMax;
                    }
                    int i32 = i6 + 1;
                    f12 = f8;
                    f3 = f10;
                    f11 = f9;
                    arrayDeque2 = arrayDeque3;
                    arrayListJ = arrayListJ;
                    i21 = i5;
                    strB = str;
                    z6 = z6;
                    i20 = i32;
                    arrayList = arrayList;
                }
                arrayDeque = arrayDeque2;
                z4 = z6;
                boolean z10 = true;
                int i33 = -1;
                r[] rVarArr = (r[]) arrayList5.toArray(new r[i4]);
                this.f1932C = rVarArr;
                if (z4) {
                    jArr = null;
                } else {
                    jArr = new long[rVarArr.length][];
                    int[] iArr2 = new int[rVarArr.length];
                    long[] jArr3 = new long[rVarArr.length];
                    boolean[] zArr = new boolean[rVarArr.length];
                    for (int i34 = 0; i34 < rVarArr.length; i34++) {
                        jArr[i34] = new long[rVarArr[i34].f1926b.f1828b];
                        jArr3[i34] = rVarArr[i34].f1926b.f1831f[0];
                    }
                    int i35 = 0;
                    while (i35 < rVarArr.length) {
                        long j10 = Long.MAX_VALUE;
                        int i36 = i33;
                        for (int i37 = 0; i37 < rVarArr.length; i37++) {
                            if (!zArr[i37]) {
                                long j11 = jArr3[i37];
                                if (j11 <= j10) {
                                    i36 = i37;
                                    j10 = j11;
                                }
                            }
                        }
                        int i38 = iArr2[i36];
                        long[] jArr4 = jArr[i36];
                        jArr4[i38] = j6;
                        A a5 = rVarArr[i36].f1926b;
                        boolean z11 = z10;
                        j6 += (long) a5.d[i38];
                        int i39 = i38 + 1;
                        iArr2[i36] = i39;
                        if (i39 < jArr4.length) {
                            jArr3[i36] = a5.f1831f[i39];
                        } else {
                            zArr[i36] = z11;
                            i35++;
                        }
                        z10 = z11;
                        i33 = -1;
                    }
                }
                z5 = z10;
                this.f1933D = jArr;
                this.f1931B.f();
                this.f1931B.o(new q(j7, this.f1932C, size));
                arrayDeque.clear();
                this.f1955z = z5;
                if (this.f1954w) {
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((Y.d) arrayDeque2.peek()).f3021o.add(dVar);
            }
        }
        if (this.f1945l != 2) {
            this.f1945l = 0;
            this.f1947o = 0;
        }
    }

    @Override // p104z0.o
    public final void release() {
    }
}
