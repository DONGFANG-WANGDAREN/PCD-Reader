package p032h0;

import L2.b0;
import U.C0087l;
import U.C0090o;
import U.C0091p;
import U.F;
import U.U;
import X.AbstractC0126a;
import X.E;
import X.G;
import X.s;
import Z.u;
import Z.y;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p006b0.O;
import p006b0.P;
import p011c0.m;
import p027g0.e;
import p030g3.n;
import p035i0.b;
import p035i0.c;
import p035i0.g;
import p035i0.j;
import p053n0.K;
import p072r0.C0315b;
import p072r0.C0332t;
import p072r0.a0;
import p072r0.e0;
import p072r0.k0;
import p077s0.f;
import p091v2.I;
import p094w0.a;
import p104z0.q;
import v0.h;
import v0.i;
import v0.k;
import v0.l;

/* JADX INFO: loaded from: classes.dex */
public final class r implements i, l, e0, q, a0 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final Set f5873i0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final o f5874A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Handler f5875B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ArrayList f5876C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Map f5877D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public f f5878E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public q[] f5879F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int[] f5880G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final HashSet f5881H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final SparseIntArray f5882I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public p f5883J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f5884K;
    public int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f5885M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f5886N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f5887O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public C0091p f5888P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public C0091p f5889Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f5890R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public k0 f5891S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Set f5892T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int[] f5893U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f5894V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f5895W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean[] f5896X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean[] f5897Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f5898Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f5899a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f5900b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f5901c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f5902d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f5903e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f5904f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public C0087l f5905g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public k f5906h0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f5907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n f5909m;
    public final j n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C1.i f5910o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0091p f5911p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p027g0.i f5912q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final e f5913r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final K f5914s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final v0.n f5915t;
    public final e u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f5916v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final f f5917w;
    public final ArrayList x;
    public final List y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final o f5918z;

    /* JADX WARN: Type inference failed for: r2v13, types: [h0.o] */
    /* JADX WARN: Type inference failed for: r2v14, types: [h0.o] */
    public r(String str, int i4, n nVar, j jVar, Map map, C1.i iVar, long j4, C0091p c0091p, p027g0.i iVar2, e eVar, K k4, e eVar2, int i5, a aVar) {
        this.f5907k = str;
        this.f5908l = i4;
        this.f5909m = nVar;
        this.n = jVar;
        this.f5877D = map;
        this.f5910o = iVar;
        this.f5911p = c0091p;
        this.f5912q = iVar2;
        this.f5913r = eVar;
        this.f5914s = k4;
        this.u = eVar2;
        this.f5916v = i5;
        this.f5915t = aVar != null ? new v0.n(aVar) : new v0.n("Loader:HlsSampleStreamWrapper");
        f fVar = new f();
        fVar.f5786l = null;
        final int i6 = 0;
        fVar.f5785k = false;
        fVar.f5787m = null;
        this.f5917w = fVar;
        this.f5880G = new int[0];
        Set set = f5873i0;
        this.f5881H = new HashSet(set.size());
        this.f5882I = new SparseIntArray(set.size());
        this.f5879F = new q[0];
        this.f5897Y = new boolean[0];
        this.f5896X = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.x = arrayList;
        this.y = Collections.unmodifiableList(arrayList);
        this.f5876C = new ArrayList();
        this.f5918z = new Runnable(this) { // from class: h0.o

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ r f5865l;

            {
                this.f5865l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i6) {
                    case 0:
                        this.f5865l.F();
                        break;
                    default:
                        r rVar = this.f5865l;
                        rVar.f5885M = true;
                        rVar.F();
                        break;
                }
            }
        };
        final int i7 = 1;
        this.f5874A = new Runnable(this) { // from class: h0.o

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ r f5865l;

            {
                this.f5865l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i7) {
                    case 0:
                        this.f5865l.F();
                        break;
                    default:
                        r rVar = this.f5865l;
                        rVar.f5885M = true;
                        rVar.F();
                        break;
                }
            }
        };
        this.f5875B = G.o(null);
        this.f5898Z = j4;
        this.f5899a0 = j4;
    }

    public static C0091p A(C0091p c0091p, C0091p c0091p2, boolean z4) {
        String strB;
        if (c0091p == null) {
            return c0091p2;
        }
        String str = c0091p.f2263k;
        String strD = c0091p2.n;
        int iH = U.G.h(strD);
        if (G.u(iH, str) == 1) {
            strB = G.v(iH, str);
            strD = U.G.d(strB);
        } else {
            strB = U.G.b(str, strD);
        }
        C0090o c0090oA = c0091p2.a();
        c0090oA.f2220a = c0091p.f2255a;
        c0090oA.f2221b = c0091p.f2256b;
        c0090oA.f2222c = I.j(c0091p.f2257c);
        c0090oA.d = c0091p.d;
        c0090oA.f2223e = c0091p.f2258e;
        c0090oA.f2224f = c0091p.f2259f;
        c0090oA.f2225h = z4 ? c0091p.f2260h : -1;
        c0090oA.f2226i = z4 ? c0091p.f2261i : -1;
        c0090oA.f2227j = strB;
        if (iH == 2) {
            c0090oA.f2236t = c0091p.u;
            c0090oA.u = c0091p.f2272v;
            c0090oA.x = c0091p.y;
        }
        if (strD != null) {
            c0090oA.f2230m = U.G.n(strD);
        }
        int i4 = c0091p.f2245F;
        if (i4 != -1 && iH == 1) {
            c0090oA.f2211E = i4;
        }
        F fB = c0091p.f2264l;
        if (fB != null) {
            F f3 = c0091p2.f2264l;
            if (f3 != null) {
                fB = f3.b(fB);
            }
            c0090oA.f2228k = fB;
        }
        return new C0091p(c0090oA);
    }

    public static int D(int i4) {
        if (i4 == 1) {
            return 2;
        }
        if (i4 != 2) {
            return i4 != 3 ? 0 : 1;
        }
        return 3;
    }

    public static p104z0.n y(int i4, int i5) {
        AbstractC0126a.s("HlsSampleStreamWrapper", "Unmapped track with id " + i4 + " of type " + i5);
        return new p104z0.n();
    }

    public final void B(int i4) {
        ArrayList arrayList;
        p000a.a.u(!this.f5915t.d());
        while (true) {
            arrayList = this.x;
            if (i4 >= arrayList.size()) {
                i4 = -1;
                break;
            } else if (p(i4)) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 == -1) {
            return;
        }
        long j4 = C().f8433r;
        k kVar = (k) arrayList.get(i4);
        G.R(arrayList, i4, arrayList.size());
        for (int i5 = 0; i5 < this.f5879F.length; i5++) {
            this.f5879F[i5].n(kVar.f(i5));
        }
        if (arrayList.isEmpty()) {
            this.f5899a0 = this.f5898Z;
        } else {
            ((k) p091v2.r.j(arrayList)).f5827T = true;
        }
        this.f5902d0 = false;
        this.u.i(this.f5884K, kVar.f8432q, j4);
    }

    public final k C() {
        ArrayList arrayList = this.x;
        return (k) arrayList.get(arrayList.size() - 1);
    }

    public final boolean E() {
        return this.f5899a0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F() {
        int i4;
        if (!this.f5890R && this.f5893U == null && this.f5885M) {
            int i5 = 0;
            for (q qVar : this.f5879F) {
                if (qVar.w() == null) {
                    return;
                }
            }
            k0 k0Var = this.f5891S;
            if (k0Var != null) {
                int i6 = k0Var.f8260a;
                int[] iArr = new int[i6];
                this.f5893U = iArr;
                Arrays.fill(iArr, -1);
                for (int i7 = 0; i7 < i6; i7++) {
                    int i8 = 0;
                    while (true) {
                        q[] qVarArr = this.f5879F;
                        if (i8 >= qVarArr.length) {
                            break;
                        }
                        C0091p c0091pW = qVarArr[i8].w();
                        c0091pW.getClass();
                        C0091p c0091p = this.f5891S.a(i7).d[0];
                        String str = c0091pW.n;
                        String str2 = c0091p.n;
                        int iH = U.G.h(str);
                        if (iH != 3) {
                            if (iH == U.G.h(str2)) {
                                this.f5893U[i7] = i8;
                                break;
                            }
                            i8++;
                        } else {
                            if (Objects.equals(str, str2) && (!("application/cea-608".equals(str) || "application/cea-708".equals(str)) || c0091pW.f2250K == c0091p.f2250K)) {
                                this.f5893U[i7] = i8;
                                break;
                                break;
                            }
                            i8++;
                        }
                    }
                }
                Iterator it = this.f5876C.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).b();
                }
                return;
            }
            int length = this.f5879F.length;
            int i9 = 0;
            int i10 = -1;
            int i11 = -2;
            while (true) {
                int i12 = 1;
                if (i9 >= length) {
                    break;
                }
                C0091p c0091pW2 = this.f5879F[i9].w();
                c0091pW2.getClass();
                String str3 = c0091pW2.n;
                if (U.G.m(str3)) {
                    i12 = 2;
                } else if (!U.G.i(str3)) {
                    i12 = U.G.l(str3) ? 3 : -2;
                }
                if (D(i12) > D(i11)) {
                    i10 = i9;
                    i11 = i12;
                } else if (i12 == i11 && i10 != -1) {
                    i10 = -1;
                }
                i9++;
            }
            U u = this.n.f5797h;
            int i13 = u.f2117a;
            this.f5894V = -1;
            this.f5893U = new int[length];
            for (int i14 = 0; i14 < length; i14++) {
                this.f5893U[i14] = i14;
            }
            U[] uArr = new U[length];
            int i15 = 0;
            while (i15 < length) {
                C0091p c0091pW3 = this.f5879F[i15].w();
                c0091pW3.getClass();
                String str4 = this.f5907k;
                C0091p c0091p2 = this.f5911p;
                if (i15 == i10) {
                    C0091p[] c0091pArr = new C0091p[i13];
                    for (int i16 = i5; i16 < i13; i16++) {
                        C0091p c0091pD = u.d[i16];
                        if (i11 == 1 && c0091p2 != null) {
                            c0091pD = c0091pD.d(c0091p2);
                        }
                        c0091pArr[i16] = i13 == 1 ? c0091pW3.d(c0091pD) : A(c0091pD, c0091pW3, true);
                    }
                    uArr[i15] = new U(str4, c0091pArr);
                    this.f5894V = i15;
                    i4 = 0;
                } else {
                    if (i11 != 2 || !U.G.i(c0091pW3.n)) {
                        c0091p2 = null;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str4);
                    sb.append(":muxed:");
                    sb.append(i15 < i10 ? i15 : i15 - 1);
                    i4 = 0;
                    uArr[i15] = new U(sb.toString(), A(c0091p2, c0091pW3, false));
                }
                i15++;
                i5 = i4;
            }
            int i17 = i5;
            this.f5891S = z(uArr);
            p000a.a.u(this.f5892T == null ? 1 : i17);
            this.f5892T = Collections.EMPTY_SET;
            this.f5886N = true;
            this.f5909m.y();
        }
    }

    public final void G() throws IOException {
        this.f5915t.a();
        j jVar = this.n;
        C0315b c0315b = jVar.n;
        if (c0315b != null) {
            throw c0315b;
        }
        Uri uri = jVar.f5803o;
        if (uri == null || !uri.equals(jVar.f5804p)) {
            return;
        }
        c cVar = jVar.g;
        b bVar = (b) cVar.n.get(jVar.f5803o);
        bVar.f6026l.a();
        IOException iOException = bVar.f6033t;
        if (iOException != null) {
            throw iOException;
        }
    }

    public final void H(U[] uArr, int... iArr) {
        this.f5891S = z(uArr);
        this.f5892T = new HashSet();
        for (int i4 : iArr) {
            this.f5892T.add(this.f5891S.a(i4));
        }
        this.f5894V = 0;
        this.f5875B.post(new b0(16, this.f5909m));
        this.f5886N = true;
    }

    public final void I() {
        for (q qVar : this.f5879F) {
            qVar.E(this.f5900b0);
        }
        this.f5900b0 = false;
    }

    public final boolean J(long j4, boolean z4) throws Throwable {
        k kVar;
        boolean z5;
        boolean zG;
        this.f5898Z = j4;
        if (E()) {
            this.f5899a0 = j4;
            return true;
        }
        boolean z6 = this.n.f5805q;
        ArrayList arrayList = this.x;
        if (!z6) {
            kVar = null;
            break;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                kVar = null;
                break;
            }
            kVar = (k) arrayList.get(i4);
            if (kVar.f8432q == j4) {
                break;
            }
            i4++;
        }
        if (this.f5885M && !z4 && !arrayList.isEmpty()) {
            int length = this.f5879F.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    z5 = true;
                    break;
                }
                q qVar = this.f5879F[i5];
                if (kVar != null) {
                    zG = qVar.F(kVar.f(i5));
                } else {
                    long jI = i();
                    zG = qVar.G(j4, jI == Long.MIN_VALUE || j4 < jI);
                }
                if (!zG && (this.f5897Y[i5] || !this.f5895W)) {
                    z5 = false;
                    break;
                }
                i5++;
            }
            if (z5) {
                return false;
            }
        }
        this.f5899a0 = j4;
        this.f5902d0 = false;
        arrayList.clear();
        v0.n nVar = this.f5915t;
        if (!nVar.d()) {
            nVar.f8881m = null;
            I();
            return true;
        }
        if (this.f5885M) {
            for (q qVar2 : this.f5879F) {
                qVar2.k();
            }
        }
        nVar.b();
        return true;
    }

    @Override // p072r0.a0
    public final void a() {
        this.f5875B.post(this.f5918z);
    }

    @Override // p072r0.e0
    public final boolean c() {
        return this.f5915t.d();
    }

    @Override // v0.i
    public final h1.e d(k kVar, long j4, long j5, IOException iOException, int i4) {
        boolean zF;
        h1.e eVar;
        int i5;
        f fVar = (f) kVar;
        boolean z4 = fVar instanceof k;
        if (z4 && !((k) fVar).g() && (iOException instanceof u) && ((i5 = ((u) iOException).f3261m) == 410 || i5 == 404)) {
            return v0.n.n;
        }
        long j6 = fVar.f8434s.f3271l;
        Z.k kVar2 = fVar.f8428l;
        y yVar = fVar.f8434s;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, j6);
        G.Z(fVar.f8432q);
        G.Z(fVar.f8433r);
        D.b bVar = new D.b(i4, 8, iOException);
        j jVar = this.n;
        h hVarE = p000a.a.E(jVar.f5806r);
        this.f5914s.getClass();
        h1.e eVarI = K.i(hVarE, bVar);
        if (eVarI == null || eVarI.f5957a != 2) {
            zF = false;
        } else {
            long j7 = eVarI.f5958b;
            p086u0.r rVar = jVar.f5806r;
            zF = rVar.f(j7, rVar.u(jVar.f5797h.a(fVar.n)));
        }
        if (zF) {
            if (z4 && j6 == 0) {
                ArrayList arrayList = this.x;
                p000a.a.u(((k) arrayList.remove(arrayList.size() - 1)) == fVar);
                if (arrayList.isEmpty()) {
                    this.f5899a0 = this.f5898Z;
                } else {
                    ((k) p091v2.r.j(arrayList)).f5827T = true;
                }
            }
            eVar = v0.n.f8877o;
        } else {
            long jK = K.k(bVar);
            eVar = jK != -9223372036854775807L ? new h1.e(0, jK, false) : v0.n.f8878p;
        }
        h1.e eVar2 = eVar;
        boolean zA = eVar2.a();
        this.u.f(c0332t, fVar.f8429m, this.f5908l, fVar.n, fVar.f8430o, fVar.f8431p, fVar.f8432q, fVar.f8433r, iOException, !zA);
        if (!zA) {
            this.f5878E = null;
        }
        if (zF) {
            if (!this.f5886N) {
                O o4 = new O();
                o4.f4083a = this.f5898Z;
                s(new P(o4));
                return eVar2;
            }
            this.f5909m.p(this);
        }
        return eVar2;
    }

    @Override // v0.i
    public final void e(k kVar, long j4, long j5, int i4) {
        C0332t c0332t;
        f fVar = (f) kVar;
        if (i4 == 0) {
            long j6 = fVar.f8427k;
            c0332t = new C0332t(fVar.f8428l, j4);
        } else {
            long j7 = fVar.f8427k;
            Z.k kVar2 = fVar.f8428l;
            y yVar = fVar.f8434s;
            c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        }
        this.u.h(c0332t, fVar.f8429m, this.f5908l, fVar.n, fVar.f8430o, fVar.f8431p, fVar.f8432q, fVar.f8433r, i4);
    }

    @Override // p104z0.q
    public final void f() {
        this.f5903e0 = true;
        this.f5875B.post(this.f5874A);
    }

    @Override // v0.i
    public final void g(k kVar, long j4, long j5, boolean z4) {
        f fVar = (f) kVar;
        this.f5878E = null;
        long j6 = fVar.f8427k;
        Z.k kVar2 = fVar.f8428l;
        y yVar = fVar.f8434s;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        this.f5914s.getClass();
        this.u.c(c0332t, fVar.f8429m, this.f5908l, fVar.n, fVar.f8430o, fVar.f8431p, fVar.f8432q, fVar.f8433r);
        if (z4) {
            return;
        }
        if (E() || this.f5887O == 0) {
            I();
        }
        if (this.f5887O > 0) {
            this.f5909m.p(this);
        }
    }

    @Override // v0.l
    public final void h() {
        for (q qVar : this.f5879F) {
            qVar.D();
        }
    }

    @Override // p072r0.e0
    public final long i() {
        if (E()) {
            return this.f5899a0;
        }
        if (this.f5902d0) {
            return Long.MIN_VALUE;
        }
        return C().f8433r;
    }

    public final void k() {
        p000a.a.u(this.f5886N);
        this.f5891S.getClass();
        this.f5892T.getClass();
    }

    public final boolean p(int i4) {
        int i5 = i4;
        while (true) {
            ArrayList arrayList = this.x;
            if (i5 >= arrayList.size()) {
                k kVar = (k) arrayList.get(i4);
                for (int i6 = 0; i6 < this.f5879F.length; i6++) {
                    if (this.f5879F[i6].t() > kVar.f(i6)) {
                        return false;
                    }
                }
                return true;
            }
            if (((k) arrayList.get(i5)).f5829V) {
                return false;
            }
            i5++;
        }
    }

    @Override // p072r0.e0
    public final long q() {
        if (this.f5902d0) {
            return Long.MIN_VALUE;
        }
        if (E()) {
            return this.f5899a0;
        }
        long jMax = this.f5898Z;
        k kVarC = C();
        if (!kVarC.f5825R) {
            ArrayList arrayList = this.x;
            kVarC = arrayList.size() > 1 ? (k) arrayList.get(arrayList.size() - 2) : null;
        }
        if (kVarC != null) {
            jMax = Math.max(jMax, kVarC.f8433r);
        }
        if (this.f5885M) {
            for (q qVar : this.f5879F) {
                jMax = Math.max(jMax, qVar.q());
            }
        }
        return jMax;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0212  */
    /* JADX WARN: Code duplicated, block: B:108:0x0236 A[PHI: r2
      0x0236: PHI (r2v14 h0.i) = (r2v13 h0.i), (r2v18 h0.i) binds: [B:98:0x0207, B:106:0x021c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:110:0x0246  */
    /* JADX WARN: Code duplicated, block: B:115:0x0253  */
    /* JADX WARN: Code duplicated, block: B:119:0x025e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0262  */
    /* JADX WARN: Code duplicated, block: B:123:0x0267  */
    /* JADX WARN: Code duplicated, block: B:127:0x0275  */
    /* JADX WARN: Code duplicated, block: B:129:0x0279  */
    /* JADX WARN: Code duplicated, block: B:131:0x0280  */
    /* JADX WARN: Code duplicated, block: B:136:0x028a  */
    /* JADX WARN: Code duplicated, block: B:137:0x028d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0291  */
    /* JADX WARN: Code duplicated, block: B:141:0x0296  */
    /* JADX WARN: Code duplicated, block: B:143:0x029e  */
    /* JADX WARN: Code duplicated, block: B:146:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:152:0x02af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:157:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:159:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:160:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:163:0x030f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0316  */
    /* JADX WARN: Code duplicated, block: B:168:0x032f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0332  */
    /* JADX WARN: Code duplicated, block: B:171:0x0336  */
    /* JADX WARN: Code duplicated, block: B:172:0x0340  */
    /* JADX WARN: Code duplicated, block: B:174:0x0343  */
    /* JADX WARN: Code duplicated, block: B:175:0x034e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0354 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0356  */
    /* JADX WARN: Code duplicated, block: B:180:0x0358  */
    /* JADX WARN: Code duplicated, block: B:182:0x035b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0367  */
    /* JADX WARN: Code duplicated, block: B:187:0x038e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0397  */
    /* JADX WARN: Code duplicated, block: B:190:0x039f  */
    /* JADX WARN: Code duplicated, block: B:193:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:195:0x03b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:206:0x03da  */
    /* JADX WARN: Code duplicated, block: B:209:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:212:0x03e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:221:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:224:0x0424  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:97:0x0203  */
    /* JADX WARN: Code duplicated, block: B:99:0x0209  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p072r0.e0
    public final boolean s(P p2) {
        long jMax;
        long j4;
        List list;
        f fVar;
        long j5;
        f fVar2;
        long j6;
        k kVar;
        p035i0.l lVar;
        Uri uri;
        j jVar;
        i iVarD;
        String str;
        boolean z4;
        long j7;
        i iVarD2;
        boolean z5;
        j jVar2;
        p035i0.i iVar;
        long j8;
        Uri uriQ;
        e eVarE;
        String str2;
        Uri uriQ2;
        e eVarE2;
        boolean z6;
        boolean z7;
        Z.h hVar;
        n nVar;
        byte[] bArr;
        byte[] bArr2;
        Map map;
        int i4;
        boolean z8;
        byte[] bArrD;
        Z.h aVar;
        p035i0.i iVar2;
        Z.k kVar2;
        Z.h hVar2;
        boolean z9;
        int i5;
        N0.h hVar3;
        s sVar;
        b bVar;
        SparseArray sparseArray;
        E e5;
        Z.k kVar3;
        boolean z10;
        boolean z11;
        b bVar2;
        boolean z12;
        byte[] bArrD2;
        Z.h aVar2;
        String str3;
        b bVar3;
        if (!this.f5902d0) {
            v0.n nVar2 = this.f5915t;
            if (!nVar2.d() && !nVar2.c()) {
                if (E()) {
                    List list2 = Collections.EMPTY_LIST;
                    jMax = this.f5899a0;
                    for (q qVar : this.f5879F) {
                        qVar.f8207t = this.f5899a0;
                    }
                    list = list2;
                    j4 = jMax;
                } else {
                    k kVarC = C();
                    boolean z13 = kVarC.f5825R;
                    long j9 = kVarC.f8432q;
                    if (z13 && kVarC.g()) {
                        long j10 = kVarC.f5828U;
                        jMax = j10 != -9223372036854775807L ? j9 + j10 : -9223372036854775807L;
                    } else {
                        jMax = Math.max(this.f5898Z, j9);
                    }
                    long jMax2 = this.f5898Z;
                    boolean z14 = this.f5885M;
                    List list3 = this.y;
                    if (z14) {
                        for (q qVar2 : this.f5879F) {
                            jMax2 = Math.max(jMax2, qVar2.r());
                        }
                    }
                    j4 = jMax2;
                    list = list3;
                }
                f fVar3 = this.f5917w;
                fVar3.f5786l = null;
                fVar3.f5785k = false;
                fVar3.f5787m = null;
                boolean z15 = this.f5886N || !list.isEmpty();
                j jVar3 = this.n;
                n nVar3 = jVar3.f5799j;
                Uri[] uriArr = jVar3.f5795e;
                c cVar = jVar3.g;
                k kVar4 = list.isEmpty() ? null : (k) p091v2.r.j(list);
                int iA = kVar4 == null ? -1 : jVar3.f5797h.a(kVar4.n);
                long j11 = p2.f4086a;
                long jMax3 = jMax - j11;
                long j12 = jVar3.f5807s;
                long jMax4 = j12 != -9223372036854775807L ? j12 - j11 : -9223372036854775807L;
                if (kVar4 == null || jVar3.f5805q) {
                    fVar = fVar3;
                    j5 = j11;
                } else {
                    fVar = fVar3;
                    long j13 = kVar4.f8433r - kVar4.f8432q;
                    j5 = j11;
                    jMax3 = Math.max(0L, jMax3 - j13);
                    if (jMax4 != -9223372036854775807L) {
                        jMax4 = Math.max(0L, jMax4 - j13);
                    }
                }
                long j14 = jMax;
                k kVar5 = kVar4;
                jVar3.f5806r.b(j5, jMax3, jMax4, list, jVar3.a(kVar4, jMax));
                int i6 = jVar3.f5806r.i();
                int i7 = iA;
                boolean z16 = iA != i6;
                Uri uri2 = uriArr[i6];
                if (cVar.c(uri2)) {
                    f fVar4 = fVar;
                    p035i0.l lVarA = cVar.a(true, uri2);
                    lVarA.getClass();
                    long j15 = lVarA.f6105h;
                    jVar3.f5805q = lVarA.f6136c;
                    jVar3.f5807s = lVarA.f6111o ? -9223372036854775807L : (lVarA.u + j15) - cVar.x;
                    long j16 = j15 - cVar.x;
                    fVar2 = fVar4;
                    Pair pairC = jVar3.c(kVar5, z16, lVarA, j16, j14);
                    long jLongValue = ((Long) pairC.first).longValue();
                    int iIntValue = ((Integer) pairC.second).intValue();
                    if (z16 && kVar5 != null) {
                        j6 = j16;
                        if (jLongValue < lVarA.f6108k || ((iVarD = j.d(lVarA, jLongValue, iIntValue)) != null && j6 + iVarD.f5789a.f6093o < j4)) {
                            Uri uri3 = uriArr[i7];
                            p035i0.l lVarA2 = cVar.a(true, uri3);
                            lVarA2.getClass();
                            long j17 = lVarA2.f6105h - cVar.x;
                            Pair pairC2 = jVar3.c(kVar5, false, lVarA2, j17, j14);
                            kVar = kVar5;
                            long jLongValue2 = ((Long) pairC2.first).longValue();
                            j6 = j17;
                            i6 = i7;
                            lVar = lVarA2;
                            uri = uri3;
                            iIntValue = ((Integer) pairC2.second).intValue();
                            jVar = jVar3;
                            jLongValue = jLongValue2;
                        }
                        str = lVar.f6134a;
                        z4 = lVar.f6136c;
                        j7 = lVar.f6108k;
                        I i8 = lVar.f6114r;
                        if (i6 != i7 && i7 != -1) {
                            bVar3 = (b) cVar.n.get(uriArr[i7]);
                            if (bVar3 != null) {
                                bVar3.u = false;
                            }
                        }
                        if (jLongValue < j7) {
                            jVar.n = new C0315b();
                        } else {
                            iVarD2 = j.d(lVar, jLongValue, iIntValue);
                            if (iVarD2 != null) {
                                z5 = iVarD2.d;
                                jVar2 = iVarD2.f5789a;
                                jVar.f5804p = null;
                                SystemClock.elapsedRealtime();
                                iVar = jVar2.f6091l;
                                j8 = jVar2.f6093o;
                                if (iVar != null || (str3 = iVar.f6095q) == null) {
                                    uriQ = null;
                                } else {
                                    uriQ = AbstractC0126a.q(str, str3);
                                }
                                eVarE = jVar.e(uriQ, i6, true);
                                fVar2.f5786l = eVarE;
                                if (eVarE == null) {
                                    str2 = jVar2.f6095q;
                                    if (str2 == null) {
                                        uriQ2 = null;
                                    } else {
                                        uriQ2 = AbstractC0126a.q(str, str2);
                                    }
                                    eVarE2 = jVar.e(uriQ2, i6, false);
                                    fVar2.f5786l = eVarE2;
                                    if (eVarE2 == null) {
                                        if (!(jVar2 instanceof g)) {
                                            z6 = z4;
                                        } else if (!((g) jVar2).f6083v || (iVarD2.f5791c == 0 && z4)) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (kVar == null) {
                                            AtomicInteger atomicInteger = k.f5808W;
                                        } else {
                                            if (uri.equals(kVar.f5831w) || !kVar.f5825R) {
                                                z7 = z6 || j6 + j8 < j14;
                                            }
                                            if (z7 || !z5) {
                                                c cVar2 = jVar.f5792a;
                                                hVar = jVar.f5793b;
                                                C0091p c0091p = jVar.f5796f[i6];
                                                List list4 = jVar.f5798i;
                                                int iL = jVar.f5806r.l();
                                                Object objO = jVar.f5806r.o();
                                                boolean z17 = jVar.f5801l;
                                                n nVar4 = jVar.d;
                                                if (uriQ2 == null) {
                                                    nVar3.getClass();
                                                    nVar = nVar3;
                                                    bArr = null;
                                                } else {
                                                    nVar = nVar3;
                                                    bArr = (byte[]) ((d) nVar.f5707l).get(uriQ2);
                                                }
                                                if (uriQ == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = (byte[]) ((d) nVar.f5707l).get(uriQ);
                                                }
                                                m mVar = jVar.f5800k;
                                                AtomicInteger atomicInteger2 = k.f5808W;
                                                map = Collections.EMPTY_MAP;
                                                Uri uriQ3 = AbstractC0126a.q(str, jVar2.f6090k);
                                                long j18 = jVar2.f6097s;
                                                long j19 = jVar2.f6098t;
                                                if (z5) {
                                                    i4 = 8;
                                                } else {
                                                    i4 = 0;
                                                }
                                                p000a.a.q(uriQ3, "The uri must be set.");
                                                Z.k kVar6 = new Z.k(uriQ3, 1, null, map, j18, j19, null, i4);
                                                if (bArr != null) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                if (z8) {
                                                    String str4 = jVar2.f6096r;
                                                    str4.getClass();
                                                    bArrD = k.d(str4);
                                                } else {
                                                    bArrD = null;
                                                }
                                                if (bArr != null) {
                                                    bArrD.getClass();
                                                    aVar = new a(hVar, bArr, bArrD);
                                                } else {
                                                    aVar = hVar;
                                                }
                                                iVar2 = jVar2.f6091l;
                                                if (iVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z12 = true;
                                                    } else {
                                                        z12 = false;
                                                    }
                                                    if (z12) {
                                                        String str5 = iVar2.f6096r;
                                                        str5.getClass();
                                                        bArrD2 = k.d(str5);
                                                    } else {
                                                        bArrD2 = null;
                                                    }
                                                    boolean z18 = z12;
                                                    Uri uriQ4 = AbstractC0126a.q(str, iVar2.f6090k);
                                                    long j20 = iVar2.f6097s;
                                                    long j21 = iVar2.f6098t;
                                                    p000a.a.q(uriQ4, "The uri must be set.");
                                                    Z.k kVar7 = new Z.k(uriQ4, 1, null, map, j20, j21, null, 0);
                                                    if (bArr2 != null) {
                                                        bArrD2.getClass();
                                                        aVar2 = new a(hVar, bArr2, bArrD2);
                                                    } else {
                                                        aVar2 = hVar;
                                                    }
                                                    z9 = z18;
                                                    hVar2 = aVar2;
                                                    kVar2 = kVar7;
                                                } else {
                                                    kVar2 = null;
                                                    hVar2 = null;
                                                    z9 = false;
                                                }
                                                long j22 = j6 + j8;
                                                long j23 = j22 + jVar2.f6092m;
                                                i5 = lVar.f6107j + jVar2.n;
                                                if (kVar != null) {
                                                    kVar3 = kVar.f5809A;
                                                    if (kVar2 != kVar3 || (kVar2 != null && kVar3 != null && kVar2.f3229a.equals(kVar3.f3229a) && kVar2.f3232e == kVar3.f3232e)) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    if (uri.equals(kVar.f5831w) || !kVar.f5825R) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = true;
                                                    }
                                                    hVar3 = kVar.f5817I;
                                                    sVar = kVar.f5818J;
                                                    if (z10 || !z11 || kVar.f5827T || kVar.f5830v != i5) {
                                                        bVar2 = null;
                                                    } else {
                                                        bVar2 = kVar.f5820M;
                                                    }
                                                    bVar = bVar2;
                                                } else {
                                                    hVar3 = new N0.h(null);
                                                    sVar = new s(10);
                                                    bVar = null;
                                                }
                                                N0.h hVar4 = hVar3;
                                                s sVar2 = sVar;
                                                long j24 = iVarD2.f5790b;
                                                int i9 = iVarD2.f5791c;
                                                boolean z19 = !z5;
                                                boolean z20 = jVar2.u;
                                                sparseArray = (SparseArray) nVar4.f5707l;
                                                e5 = (E) sparseArray.get(i5);
                                                if (e5 == null) {
                                                    e5 = new E(9223372036854775806L);
                                                    sparseArray.put(i5, e5);
                                                }
                                                fVar2 = fVar2;
                                                fVar2.f5786l = new k(cVar2, aVar, kVar6, c0091p, z8, hVar2, kVar2, z9, uri, list4, iL, objO, j22, j23, j24, i9, z19, i5, z20, z17, e5, jVar2.f6094p, bVar, hVar4, sVar2, z7, z6, mVar);
                                            }
                                        }
                                        if (z7) {
                                        }
                                        c cVar3 = jVar.f5792a;
                                        hVar = jVar.f5793b;
                                        C0091p c0091p2 = jVar.f5796f[i6];
                                        List list5 = jVar.f5798i;
                                        int iL2 = jVar.f5806r.l();
                                        Object objO2 = jVar.f5806r.o();
                                        boolean z110 = jVar.f5801l;
                                        n nVar5 = jVar.d;
                                        if (uriQ2 == null) {
                                            nVar3.getClass();
                                            nVar = nVar3;
                                            bArr = null;
                                        } else {
                                            nVar = nVar3;
                                            bArr = (byte[]) ((d) nVar.f5707l).get(uriQ2);
                                        }
                                        if (uriQ == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = (byte[]) ((d) nVar.f5707l).get(uriQ);
                                        }
                                        m mVar2 = jVar.f5800k;
                                        AtomicInteger atomicInteger3 = k.f5808W;
                                        map = Collections.EMPTY_MAP;
                                        Uri uriQ5 = AbstractC0126a.q(str, jVar2.f6090k);
                                        long j110 = jVar2.f6097s;
                                        long j111 = jVar2.f6098t;
                                        if (z5) {
                                            i4 = 8;
                                        } else {
                                            i4 = 0;
                                        }
                                        p000a.a.q(uriQ5, "The uri must be set.");
                                        Z.k kVar8 = new Z.k(uriQ5, 1, null, map, j110, j111, null, i4);
                                        if (bArr != null) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            String str6 = jVar2.f6096r;
                                            str6.getClass();
                                            bArrD = k.d(str6);
                                        } else {
                                            bArrD = null;
                                        }
                                        if (bArr != null) {
                                            bArrD.getClass();
                                            aVar = new a(hVar, bArr, bArrD);
                                        } else {
                                            aVar = hVar;
                                        }
                                        iVar2 = jVar2.f6091l;
                                        if (iVar2 != null) {
                                            if (bArr2 != null) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                String str7 = iVar2.f6096r;
                                                str7.getClass();
                                                bArrD2 = k.d(str7);
                                            } else {
                                                bArrD2 = null;
                                            }
                                            boolean z111 = z12;
                                            Uri uriQ6 = AbstractC0126a.q(str, iVar2.f6090k);
                                            long j25 = iVar2.f6097s;
                                            long j26 = iVar2.f6098t;
                                            p000a.a.q(uriQ6, "The uri must be set.");
                                            Z.k kVar9 = new Z.k(uriQ6, 1, null, map, j25, j26, null, 0);
                                            if (bArr2 != null) {
                                                bArrD2.getClass();
                                                aVar2 = new a(hVar, bArr2, bArrD2);
                                            } else {
                                                aVar2 = hVar;
                                            }
                                            z9 = z111;
                                            hVar2 = aVar2;
                                            kVar2 = kVar9;
                                        } else {
                                            kVar2 = null;
                                            hVar2 = null;
                                            z9 = false;
                                        }
                                        long j27 = j6 + j8;
                                        long j28 = j27 + jVar2.f6092m;
                                        i5 = lVar.f6107j + jVar2.n;
                                        if (kVar != null) {
                                            kVar3 = kVar.f5809A;
                                            if (kVar2 != kVar3) {
                                                z10 = true;
                                            } else {
                                                z10 = true;
                                            }
                                            if (uri.equals(kVar.f5831w)) {
                                                z11 = false;
                                            } else {
                                                z11 = false;
                                            }
                                            hVar3 = kVar.f5817I;
                                            sVar = kVar.f5818J;
                                            if (z10) {
                                                bVar2 = null;
                                            } else {
                                                bVar2 = null;
                                            }
                                            bVar = bVar2;
                                        } else {
                                            hVar3 = new N0.h(null);
                                            sVar = new s(10);
                                            bVar = null;
                                        }
                                        N0.h hVar5 = hVar3;
                                        s sVar3 = sVar;
                                        long j29 = iVarD2.f5790b;
                                        int i10 = iVarD2.f5791c;
                                        boolean z112 = !z5;
                                        boolean z21 = jVar2.u;
                                        sparseArray = (SparseArray) nVar5.f5707l;
                                        e5 = (E) sparseArray.get(i5);
                                        if (e5 == null) {
                                            e5 = new E(9223372036854775806L);
                                            sparseArray.put(i5, e5);
                                        }
                                        fVar2 = fVar2;
                                        fVar2.f5786l = new k(cVar3, aVar, kVar8, c0091p2, z8, hVar2, kVar2, z9, uri, list5, iL2, objO2, j27, j28, j29, i10, z112, i5, z21, z110, e5, jVar2.f6094p, bVar, hVar5, sVar3, z7, z6, mVar2);
                                    }
                                }
                            } else if (!lVar.f6111o) {
                                fVar2.f5787m = uri;
                                jVar.f5804p = uri;
                            } else if (!z15 || i8.isEmpty()) {
                                fVar2.f5785k = true;
                            } else {
                                iVarD2 = new i((j) p091v2.r.j(i8), (j7 + ((long) i8.size())) - 1, -1);
                                z5 = iVarD2.d;
                                jVar2 = iVarD2.f5789a;
                                jVar.f5804p = null;
                                SystemClock.elapsedRealtime();
                                iVar = jVar2.f6091l;
                                j8 = jVar2.f6093o;
                                if (iVar != null) {
                                    uriQ = null;
                                } else {
                                    uriQ = null;
                                }
                                eVarE = jVar.e(uriQ, i6, true);
                                fVar2.f5786l = eVarE;
                                if (eVarE == null) {
                                    str2 = jVar2.f6095q;
                                    if (str2 == null) {
                                        uriQ2 = null;
                                    } else {
                                        uriQ2 = AbstractC0126a.q(str, str2);
                                    }
                                    eVarE2 = jVar.e(uriQ2, i6, false);
                                    fVar2.f5786l = eVarE2;
                                    if (eVarE2 == null) {
                                        if (!(jVar2 instanceof g)) {
                                            z6 = z4;
                                        } else if (((g) jVar2).f6083v) {
                                            z6 = true;
                                        } else {
                                            z6 = true;
                                        }
                                        if (kVar == null) {
                                            AtomicInteger atomicInteger4 = k.f5808W;
                                        } else {
                                            if (uri.equals(kVar.f5831w)) {
                                                if (z6) {
                                                }
                                            } else if (z6) {
                                            }
                                            if (z7) {
                                            }
                                            c cVar4 = jVar.f5792a;
                                            hVar = jVar.f5793b;
                                            C0091p c0091p3 = jVar.f5796f[i6];
                                            List list6 = jVar.f5798i;
                                            int iL3 = jVar.f5806r.l();
                                            Object objO3 = jVar.f5806r.o();
                                            boolean z113 = jVar.f5801l;
                                            n nVar6 = jVar.d;
                                            if (uriQ2 == null) {
                                                nVar3.getClass();
                                                nVar = nVar3;
                                                bArr = null;
                                            } else {
                                                nVar = nVar3;
                                                bArr = (byte[]) ((d) nVar.f5707l).get(uriQ2);
                                            }
                                            if (uriQ == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = (byte[]) ((d) nVar.f5707l).get(uriQ);
                                            }
                                            m mVar3 = jVar.f5800k;
                                            AtomicInteger atomicInteger5 = k.f5808W;
                                            map = Collections.EMPTY_MAP;
                                            Uri uriQ7 = AbstractC0126a.q(str, jVar2.f6090k);
                                            long j112 = jVar2.f6097s;
                                            long j113 = jVar2.f6098t;
                                            if (z5) {
                                                i4 = 8;
                                            } else {
                                                i4 = 0;
                                            }
                                            p000a.a.q(uriQ7, "The uri must be set.");
                                            Z.k kVar10 = new Z.k(uriQ7, 1, null, map, j112, j113, null, i4);
                                            if (bArr != null) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            if (z8) {
                                                String str8 = jVar2.f6096r;
                                                str8.getClass();
                                                bArrD = k.d(str8);
                                            } else {
                                                bArrD = null;
                                            }
                                            if (bArr != null) {
                                                bArrD.getClass();
                                                aVar = new a(hVar, bArr, bArrD);
                                            } else {
                                                aVar = hVar;
                                            }
                                            iVar2 = jVar2.f6091l;
                                            if (iVar2 != null) {
                                                if (bArr2 != null) {
                                                    z12 = true;
                                                } else {
                                                    z12 = false;
                                                }
                                                if (z12) {
                                                    String str9 = iVar2.f6096r;
                                                    str9.getClass();
                                                    bArrD2 = k.d(str9);
                                                } else {
                                                    bArrD2 = null;
                                                }
                                                boolean z114 = z12;
                                                Uri uriQ8 = AbstractC0126a.q(str, iVar2.f6090k);
                                                long j210 = iVar2.f6097s;
                                                long j211 = iVar2.f6098t;
                                                p000a.a.q(uriQ8, "The uri must be set.");
                                                Z.k kVar11 = new Z.k(uriQ8, 1, null, map, j210, j211, null, 0);
                                                if (bArr2 != null) {
                                                    bArrD2.getClass();
                                                    aVar2 = new a(hVar, bArr2, bArrD2);
                                                } else {
                                                    aVar2 = hVar;
                                                }
                                                z9 = z114;
                                                hVar2 = aVar2;
                                                kVar2 = kVar11;
                                            } else {
                                                kVar2 = null;
                                                hVar2 = null;
                                                z9 = false;
                                            }
                                            long j212 = j6 + j8;
                                            long j213 = j212 + jVar2.f6092m;
                                            i5 = lVar.f6107j + jVar2.n;
                                            if (kVar != null) {
                                                kVar3 = kVar.f5809A;
                                                if (kVar2 != kVar3) {
                                                    z10 = true;
                                                } else {
                                                    z10 = true;
                                                }
                                                if (uri.equals(kVar.f5831w)) {
                                                    z11 = false;
                                                } else {
                                                    z11 = false;
                                                }
                                                hVar3 = kVar.f5817I;
                                                sVar = kVar.f5818J;
                                                if (z10) {
                                                    bVar2 = null;
                                                } else {
                                                    bVar2 = null;
                                                }
                                                bVar = bVar2;
                                            } else {
                                                hVar3 = new N0.h(null);
                                                sVar = new s(10);
                                                bVar = null;
                                            }
                                            N0.h hVar6 = hVar3;
                                            s sVar4 = sVar;
                                            long j214 = iVarD2.f5790b;
                                            int i11 = iVarD2.f5791c;
                                            boolean z115 = !z5;
                                            boolean z22 = jVar2.u;
                                            sparseArray = (SparseArray) nVar6.f5707l;
                                            e5 = (E) sparseArray.get(i5);
                                            if (e5 == null) {
                                                e5 = new E(9223372036854775806L);
                                                sparseArray.put(i5, e5);
                                            }
                                            fVar2 = fVar2;
                                            fVar2.f5786l = new k(cVar4, aVar, kVar10, c0091p3, z8, hVar2, kVar2, z9, uri, list6, iL3, objO3, j212, j213, j214, i11, z115, i5, z22, z113, e5, jVar2.f6094p, bVar, hVar6, sVar4, z7, z6, mVar3);
                                        }
                                        if (z7) {
                                        }
                                        c cVar5 = jVar.f5792a;
                                        hVar = jVar.f5793b;
                                        C0091p c0091p4 = jVar.f5796f[i6];
                                        List list7 = jVar.f5798i;
                                        int iL4 = jVar.f5806r.l();
                                        Object objO4 = jVar.f5806r.o();
                                        boolean z116 = jVar.f5801l;
                                        n nVar7 = jVar.d;
                                        if (uriQ2 == null) {
                                            nVar3.getClass();
                                            nVar = nVar3;
                                            bArr = null;
                                        } else {
                                            nVar = nVar3;
                                            bArr = (byte[]) ((d) nVar.f5707l).get(uriQ2);
                                        }
                                        if (uriQ == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = (byte[]) ((d) nVar.f5707l).get(uriQ);
                                        }
                                        m mVar4 = jVar.f5800k;
                                        AtomicInteger atomicInteger6 = k.f5808W;
                                        map = Collections.EMPTY_MAP;
                                        Uri uriQ9 = AbstractC0126a.q(str, jVar2.f6090k);
                                        long j114 = jVar2.f6097s;
                                        long j115 = jVar2.f6098t;
                                        if (z5) {
                                            i4 = 8;
                                        } else {
                                            i4 = 0;
                                        }
                                        p000a.a.q(uriQ9, "The uri must be set.");
                                        Z.k kVar12 = new Z.k(uriQ9, 1, null, map, j114, j115, null, i4);
                                        if (bArr != null) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            String str10 = jVar2.f6096r;
                                            str10.getClass();
                                            bArrD = k.d(str10);
                                        } else {
                                            bArrD = null;
                                        }
                                        if (bArr != null) {
                                            bArrD.getClass();
                                            aVar = new a(hVar, bArr, bArrD);
                                        } else {
                                            aVar = hVar;
                                        }
                                        iVar2 = jVar2.f6091l;
                                        if (iVar2 != null) {
                                            if (bArr2 != null) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                String str11 = iVar2.f6096r;
                                                str11.getClass();
                                                bArrD2 = k.d(str11);
                                            } else {
                                                bArrD2 = null;
                                            }
                                            boolean z117 = z12;
                                            Uri uriQ10 = AbstractC0126a.q(str, iVar2.f6090k);
                                            long j215 = iVar2.f6097s;
                                            long j216 = iVar2.f6098t;
                                            p000a.a.q(uriQ10, "The uri must be set.");
                                            Z.k kVar13 = new Z.k(uriQ10, 1, null, map, j215, j216, null, 0);
                                            if (bArr2 != null) {
                                                bArrD2.getClass();
                                                aVar2 = new a(hVar, bArr2, bArrD2);
                                            } else {
                                                aVar2 = hVar;
                                            }
                                            z9 = z117;
                                            hVar2 = aVar2;
                                            kVar2 = kVar13;
                                        } else {
                                            kVar2 = null;
                                            hVar2 = null;
                                            z9 = false;
                                        }
                                        long j217 = j6 + j8;
                                        long j218 = j217 + jVar2.f6092m;
                                        i5 = lVar.f6107j + jVar2.n;
                                        if (kVar != null) {
                                            kVar3 = kVar.f5809A;
                                            if (kVar2 != kVar3) {
                                                z10 = true;
                                            } else {
                                                z10 = true;
                                            }
                                            if (uri.equals(kVar.f5831w)) {
                                                z11 = false;
                                            } else {
                                                z11 = false;
                                            }
                                            hVar3 = kVar.f5817I;
                                            sVar = kVar.f5818J;
                                            if (z10) {
                                                bVar2 = null;
                                            } else {
                                                bVar2 = null;
                                            }
                                            bVar = bVar2;
                                        } else {
                                            hVar3 = new N0.h(null);
                                            sVar = new s(10);
                                            bVar = null;
                                        }
                                        N0.h hVar7 = hVar3;
                                        s sVar5 = sVar;
                                        long j219 = iVarD2.f5790b;
                                        int i12 = iVarD2.f5791c;
                                        boolean z118 = !z5;
                                        boolean z23 = jVar2.u;
                                        sparseArray = (SparseArray) nVar7.f5707l;
                                        e5 = (E) sparseArray.get(i5);
                                        if (e5 == null) {
                                            e5 = new E(9223372036854775806L);
                                            sparseArray.put(i5, e5);
                                        }
                                        fVar2 = fVar2;
                                        fVar2.f5786l = new k(cVar5, aVar, kVar12, c0091p4, z8, hVar2, kVar2, z9, uri, list7, iL4, objO4, j217, j218, j219, i12, z118, i5, z23, z116, e5, jVar2.f6094p, bVar, hVar7, sVar5, z7, z6, mVar4);
                                    }
                                }
                            }
                        }
                    } else {
                        j6 = j16;
                    }
                    kVar = kVar5;
                    jVar = jVar3;
                    lVar = lVarA;
                    uri = uri2;
                    str = lVar.f6134a;
                    z4 = lVar.f6136c;
                    j7 = lVar.f6108k;
                    I i13 = lVar.f6114r;
                    if (i6 != i7) {
                        bVar3 = (b) cVar.n.get(uriArr[i7]);
                        if (bVar3 != null) {
                            bVar3.u = false;
                        }
                    }
                    if (jLongValue < j7) {
                        jVar.n = new C0315b();
                    } else {
                        iVarD2 = j.d(lVar, jLongValue, iIntValue);
                        if (iVarD2 != null) {
                            z5 = iVarD2.d;
                            jVar2 = iVarD2.f5789a;
                            jVar.f5804p = null;
                            SystemClock.elapsedRealtime();
                            iVar = jVar2.f6091l;
                            j8 = jVar2.f6093o;
                            if (iVar != null) {
                                uriQ = null;
                            } else {
                                uriQ = null;
                            }
                            eVarE = jVar.e(uriQ, i6, true);
                            fVar2.f5786l = eVarE;
                            if (eVarE == null) {
                                str2 = jVar2.f6095q;
                                if (str2 == null) {
                                    uriQ2 = null;
                                } else {
                                    uriQ2 = AbstractC0126a.q(str, str2);
                                }
                                eVarE2 = jVar.e(uriQ2, i6, false);
                                fVar2.f5786l = eVarE2;
                                if (eVarE2 == null) {
                                    if (!(jVar2 instanceof g)) {
                                        z6 = z4;
                                    } else if (((g) jVar2).f6083v) {
                                        z6 = true;
                                    } else {
                                        z6 = true;
                                    }
                                    if (kVar == null) {
                                        AtomicInteger atomicInteger7 = k.f5808W;
                                    } else {
                                        if (uri.equals(kVar.f5831w)) {
                                            if (z6) {
                                            }
                                        } else if (z6) {
                                        }
                                        if (z7) {
                                        }
                                        c cVar6 = jVar.f5792a;
                                        hVar = jVar.f5793b;
                                        C0091p c0091p5 = jVar.f5796f[i6];
                                        List list8 = jVar.f5798i;
                                        int iL5 = jVar.f5806r.l();
                                        Object objO5 = jVar.f5806r.o();
                                        boolean z119 = jVar.f5801l;
                                        n nVar8 = jVar.d;
                                        if (uriQ2 == null) {
                                            nVar3.getClass();
                                            nVar = nVar3;
                                            bArr = null;
                                        } else {
                                            nVar = nVar3;
                                            bArr = (byte[]) ((d) nVar.f5707l).get(uriQ2);
                                        }
                                        if (uriQ == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = (byte[]) ((d) nVar.f5707l).get(uriQ);
                                        }
                                        m mVar5 = jVar.f5800k;
                                        AtomicInteger atomicInteger8 = k.f5808W;
                                        map = Collections.EMPTY_MAP;
                                        Uri uriQ11 = AbstractC0126a.q(str, jVar2.f6090k);
                                        long j116 = jVar2.f6097s;
                                        long j117 = jVar2.f6098t;
                                        if (z5) {
                                            i4 = 8;
                                        } else {
                                            i4 = 0;
                                        }
                                        p000a.a.q(uriQ11, "The uri must be set.");
                                        Z.k kVar14 = new Z.k(uriQ11, 1, null, map, j116, j117, null, i4);
                                        if (bArr != null) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            String str12 = jVar2.f6096r;
                                            str12.getClass();
                                            bArrD = k.d(str12);
                                        } else {
                                            bArrD = null;
                                        }
                                        if (bArr != null) {
                                            bArrD.getClass();
                                            aVar = new a(hVar, bArr, bArrD);
                                        } else {
                                            aVar = hVar;
                                        }
                                        iVar2 = jVar2.f6091l;
                                        if (iVar2 != null) {
                                            if (bArr2 != null) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                String str13 = iVar2.f6096r;
                                                str13.getClass();
                                                bArrD2 = k.d(str13);
                                            } else {
                                                bArrD2 = null;
                                            }
                                            boolean z1110 = z12;
                                            Uri uriQ12 = AbstractC0126a.q(str, iVar2.f6090k);
                                            long j2110 = iVar2.f6097s;
                                            long j2111 = iVar2.f6098t;
                                            p000a.a.q(uriQ12, "The uri must be set.");
                                            Z.k kVar15 = new Z.k(uriQ12, 1, null, map, j2110, j2111, null, 0);
                                            if (bArr2 != null) {
                                                bArrD2.getClass();
                                                aVar2 = new a(hVar, bArr2, bArrD2);
                                            } else {
                                                aVar2 = hVar;
                                            }
                                            z9 = z1110;
                                            hVar2 = aVar2;
                                            kVar2 = kVar15;
                                        } else {
                                            kVar2 = null;
                                            hVar2 = null;
                                            z9 = false;
                                        }
                                        long j2112 = j6 + j8;
                                        long j2113 = j2112 + jVar2.f6092m;
                                        i5 = lVar.f6107j + jVar2.n;
                                        if (kVar != null) {
                                            kVar3 = kVar.f5809A;
                                            if (kVar2 != kVar3) {
                                                z10 = true;
                                            } else {
                                                z10 = true;
                                            }
                                            if (uri.equals(kVar.f5831w)) {
                                                z11 = false;
                                            } else {
                                                z11 = false;
                                            }
                                            hVar3 = kVar.f5817I;
                                            sVar = kVar.f5818J;
                                            if (z10) {
                                                bVar2 = null;
                                            } else {
                                                bVar2 = null;
                                            }
                                            bVar = bVar2;
                                        } else {
                                            hVar3 = new N0.h(null);
                                            sVar = new s(10);
                                            bVar = null;
                                        }
                                        N0.h hVar8 = hVar3;
                                        s sVar6 = sVar;
                                        long j2114 = iVarD2.f5790b;
                                        int i14 = iVarD2.f5791c;
                                        boolean z1111 = !z5;
                                        boolean z24 = jVar2.u;
                                        sparseArray = (SparseArray) nVar8.f5707l;
                                        e5 = (E) sparseArray.get(i5);
                                        if (e5 == null) {
                                            e5 = new E(9223372036854775806L);
                                            sparseArray.put(i5, e5);
                                        }
                                        fVar2 = fVar2;
                                        fVar2.f5786l = new k(cVar6, aVar, kVar14, c0091p5, z8, hVar2, kVar2, z9, uri, list8, iL5, objO5, j2112, j2113, j2114, i14, z1111, i5, z24, z119, e5, jVar2.f6094p, bVar, hVar8, sVar6, z7, z6, mVar5);
                                    }
                                    if (z7) {
                                    }
                                    c cVar7 = jVar.f5792a;
                                    hVar = jVar.f5793b;
                                    C0091p c0091p6 = jVar.f5796f[i6];
                                    List list9 = jVar.f5798i;
                                    int iL6 = jVar.f5806r.l();
                                    Object objO6 = jVar.f5806r.o();
                                    boolean z1112 = jVar.f5801l;
                                    n nVar9 = jVar.d;
                                    if (uriQ2 == null) {
                                        nVar3.getClass();
                                        nVar = nVar3;
                                        bArr = null;
                                    } else {
                                        nVar = nVar3;
                                        bArr = (byte[]) ((d) nVar.f5707l).get(uriQ2);
                                    }
                                    if (uriQ == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((d) nVar.f5707l).get(uriQ);
                                    }
                                    m mVar6 = jVar.f5800k;
                                    AtomicInteger atomicInteger9 = k.f5808W;
                                    map = Collections.EMPTY_MAP;
                                    Uri uriQ13 = AbstractC0126a.q(str, jVar2.f6090k);
                                    long j118 = jVar2.f6097s;
                                    long j119 = jVar2.f6098t;
                                    if (z5) {
                                        i4 = 8;
                                    } else {
                                        i4 = 0;
                                    }
                                    p000a.a.q(uriQ13, "The uri must be set.");
                                    Z.k kVar16 = new Z.k(uriQ13, 1, null, map, j118, j119, null, i4);
                                    if (bArr != null) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        String str14 = jVar2.f6096r;
                                        str14.getClass();
                                        bArrD = k.d(str14);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        aVar = new a(hVar, bArr, bArrD);
                                    } else {
                                        aVar = hVar;
                                    }
                                    iVar2 = jVar2.f6091l;
                                    if (iVar2 != null) {
                                        if (bArr2 != null) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        if (z12) {
                                            String str15 = iVar2.f6096r;
                                            str15.getClass();
                                            bArrD2 = k.d(str15);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        boolean z1113 = z12;
                                        Uri uriQ14 = AbstractC0126a.q(str, iVar2.f6090k);
                                        long j2115 = iVar2.f6097s;
                                        long j2116 = iVar2.f6098t;
                                        p000a.a.q(uriQ14, "The uri must be set.");
                                        Z.k kVar17 = new Z.k(uriQ14, 1, null, map, j2115, j2116, null, 0);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            aVar2 = new a(hVar, bArr2, bArrD2);
                                        } else {
                                            aVar2 = hVar;
                                        }
                                        z9 = z1113;
                                        hVar2 = aVar2;
                                        kVar2 = kVar17;
                                    } else {
                                        kVar2 = null;
                                        hVar2 = null;
                                        z9 = false;
                                    }
                                    long j2117 = j6 + j8;
                                    long j2118 = j2117 + jVar2.f6092m;
                                    i5 = lVar.f6107j + jVar2.n;
                                    if (kVar != null) {
                                        kVar3 = kVar.f5809A;
                                        if (kVar2 != kVar3) {
                                            z10 = true;
                                        } else {
                                            z10 = true;
                                        }
                                        if (uri.equals(kVar.f5831w)) {
                                            z11 = false;
                                        } else {
                                            z11 = false;
                                        }
                                        hVar3 = kVar.f5817I;
                                        sVar = kVar.f5818J;
                                        if (z10) {
                                            bVar2 = null;
                                        } else {
                                            bVar2 = null;
                                        }
                                        bVar = bVar2;
                                    } else {
                                        hVar3 = new N0.h(null);
                                        sVar = new s(10);
                                        bVar = null;
                                    }
                                    N0.h hVar9 = hVar3;
                                    s sVar7 = sVar;
                                    long j2119 = iVarD2.f5790b;
                                    int i15 = iVarD2.f5791c;
                                    boolean z1114 = !z5;
                                    boolean z25 = jVar2.u;
                                    sparseArray = (SparseArray) nVar9.f5707l;
                                    e5 = (E) sparseArray.get(i5);
                                    if (e5 == null) {
                                        e5 = new E(9223372036854775806L);
                                        sparseArray.put(i5, e5);
                                    }
                                    fVar2 = fVar2;
                                    fVar2.f5786l = new k(cVar7, aVar, kVar16, c0091p6, z8, hVar2, kVar2, z9, uri, list9, iL6, objO6, j2117, j2118, j2119, i15, z1114, i5, z25, z1112, e5, jVar2.f6094p, bVar, hVar9, sVar7, z7, z6, mVar6);
                                }
                            }
                        } else if (!lVar.f6111o) {
                            fVar2.f5787m = uri;
                            jVar.f5804p = uri;
                        } else {
                            if (z15) {
                            }
                            fVar2.f5785k = true;
                        }
                    }
                } else {
                    f fVar5 = fVar;
                    fVar5.f5787m = uri2;
                    jVar3.f5804p = uri2;
                    fVar2 = fVar5;
                }
                boolean z26 = fVar2.f5785k;
                f fVar6 = (f) fVar2.f5786l;
                Uri uri4 = (Uri) fVar2.f5787m;
                if (z26) {
                    this.f5899a0 = -9223372036854775807L;
                    this.f5902d0 = true;
                    return true;
                }
                if (fVar6 == null) {
                    if (uri4 == null) {
                        return false;
                    }
                    ((b) ((l) this.f5909m.f5707l).f5841l.n.get(uri4)).c(true);
                    return false;
                }
                if (fVar6 instanceof k) {
                    k kVar18 = (k) fVar6;
                    ArrayList arrayList = this.x;
                    if (!arrayList.isEmpty()) {
                        if (!C().g()) {
                            B(arrayList.size() - 1);
                        }
                        if (kVar18.x && kVar18.f5829V) {
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                long j30 = ((k) arrayList.get(size)).f8432q;
                                long j31 = kVar18.f8432q;
                                if (j30 < j31) {
                                    break;
                                }
                                if (j30 == j31 && p(size)) {
                                    B(size);
                                    kVar18.f5829V = false;
                                    break;
                                }
                            }
                        }
                    }
                    this.f5906h0 = kVar18;
                    this.f5888P = kVar18.n;
                    this.f5899a0 = -9223372036854775807L;
                    arrayList.add(kVar18);
                    p091v2.F fI = I.i();
                    for (q qVar3 : this.f5879F) {
                        fI.b(Integer.valueOf(qVar3.f8204q + qVar3.f8203p));
                    }
                    p091v2.a0 a0VarF = fI.f();
                    kVar18.f5821N = this;
                    kVar18.f5826S = a0VarF;
                    for (q qVar4 : this.f5879F) {
                        qVar4.getClass();
                        qVar4.f8186C = kVar18.u;
                        if (kVar18.f5829V) {
                            qVar4.f8190G = true;
                        }
                    }
                }
                this.f5878E = fVar6;
                nVar2.f(fVar6, this, this.f5914s.j(fVar6.f8429m));
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [h0.q[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [h0.q[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z0.F] */
    /* JADX WARN: Type inference failed for: r5v4, types: [h0.q, r0.b0] */
    /* JADX WARN: Type inference failed for: r5v6, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // p104z0.q
    public final p104z0.F u(int i4, int i5) {
        Integer numValueOf = Integer.valueOf(i5);
        Set set = f5873i0;
        boolean zContains = set.contains(numValueOf);
        HashSet hashSet = this.f5881H;
        SparseIntArray sparseIntArray = this.f5882I;
        ?? qVar = 0;
        qVar = 0;
        if (zContains) {
            p000a.a.i(set.contains(Integer.valueOf(i5)));
            int i6 = sparseIntArray.get(i5, -1);
            if (i6 != -1) {
                if (hashSet.add(Integer.valueOf(i5))) {
                    this.f5880G[i6] = i4;
                }
                qVar = this.f5880G[i6] == i4 ? this.f5879F[i6] : y(i4, i5);
            }
        } else {
            int i7 = 0;
            while (true) {
                ?? r4 = this.f5879F;
                if (i7 >= r4.length) {
                    break;
                }
                if (this.f5880G[i7] == i4) {
                    qVar = r4[i7];
                    break;
                }
                i7++;
            }
        }
        if (qVar == 0) {
            if (this.f5903e0) {
                return y(i4, i5);
            }
            int length = this.f5879F.length;
            boolean z4 = i5 == 1 || i5 == 2;
            qVar = new q(this.f5910o, this.f5912q, this.f5913r, this.f5877D);
            qVar.f8207t = this.f5898Z;
            if (z4) {
                qVar.f5872I = this.f5905g0;
                qVar.f8210z = true;
            }
            long j4 = this.f5904f0;
            if (qVar.f8189F != j4) {
                qVar.f8189F = j4;
                qVar.f8210z = true;
            }
            k kVar = this.f5906h0;
            if (kVar != null) {
                qVar.f8186C = kVar.u;
            }
            qVar.f8195f = this;
            int i8 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.f5880G, i8);
            this.f5880G = iArrCopyOf;
            iArrCopyOf[length] = i4;
            q[] qVarArr = this.f5879F;
            String str = G.f2730a;
            ?? CopyOf = Arrays.copyOf(qVarArr, qVarArr.length + 1);
            CopyOf[qVarArr.length] = qVar;
            this.f5879F = (q[]) CopyOf;
            boolean[] zArrCopyOf = Arrays.copyOf(this.f5897Y, i8);
            this.f5897Y = zArrCopyOf;
            zArrCopyOf[length] = z4;
            this.f5895W |= z4;
            hashSet.add(Integer.valueOf(i5));
            sparseIntArray.append(i5, length);
            if (D(i5) > D(this.f5884K)) {
                this.L = length;
                this.f5884K = i5;
            }
            this.f5896X = Arrays.copyOf(this.f5896X, i8);
        }
        if (i5 != 5) {
            return qVar;
        }
        if (this.f5883J == null) {
            this.f5883J = new p(qVar, this.f5916v);
        }
        return this.f5883J;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v0.i
    public final void w(k kVar, long j4, long j5) {
        f fVar = (f) kVar;
        this.f5878E = null;
        if (fVar instanceof e) {
            e eVar = (e) fVar;
            byte[] bArr = eVar.f5783t;
            j jVar = this.n;
            jVar.f5802m = bArr;
            n nVar = jVar.f5799j;
            Uri uri = eVar.f8428l.f3229a;
            byte[] bArr2 = eVar.f5784v;
            bArr2.getClass();
            d dVar = (d) nVar.f5707l;
            uri.getClass();
        }
        long j6 = fVar.f8427k;
        Z.k kVar2 = fVar.f8428l;
        y yVar = fVar.f8434s;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        this.f5914s.getClass();
        this.u.e(c0332t, fVar.f8429m, this.f5908l, fVar.n, fVar.f8430o, fVar.f8431p, fVar.f8432q, fVar.f8433r);
        if (this.f5886N) {
            this.f5909m.p(this);
            return;
        }
        O o4 = new O();
        o4.f4083a = this.f5898Z;
        s(new P(o4));
    }

    @Override // p072r0.e0
    public final void x(long j4) {
        v0.n nVar = this.f5915t;
        if (nVar.c() || E()) {
            return;
        }
        boolean zD = nVar.d();
        j jVar = this.n;
        List list = this.y;
        if (zD) {
            this.f5878E.getClass();
            if (jVar.n != null ? false : jVar.f5806r.h(j4, this.f5878E, list)) {
                nVar.b();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && jVar.b((k) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            B(size);
        }
        int size2 = (jVar.n != null || jVar.f5806r.length() < 2) ? list.size() : jVar.f5806r.t(list, j4);
        if (size2 < this.x.size()) {
            B(size2);
        }
    }

    public final k0 z(U[] uArr) {
        for (int i4 = 0; i4 < uArr.length; i4++) {
            U u = uArr[i4];
            C0091p[] c0091pArr = new C0091p[u.f2117a];
            for (int i5 = 0; i5 < u.f2117a; i5++) {
                C0091p c0091p = u.d[i5];
                int iC = this.f5912q.c(c0091p);
                C0090o c0090oA = c0091p.a();
                c0090oA.f2219N = iC;
                c0091pArr[i5] = new C0091p(c0090oA);
            }
            uArr[i4] = new U(u.f2118b, c0091pArr);
        }
        return new k0(uArr);
    }

    @Override // p104z0.q
    public final void o(p104z0.y yVar) {
    }
}
