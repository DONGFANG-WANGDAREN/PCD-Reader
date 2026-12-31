package p020e0;

import B2.b;
import U.A;
import U.B;
import U.C0096v;
import U.C0097w;
import U.C0098x;
import X.AbstractC0126a;
import X.G;
import Z.g;
import Z.y;
import Z.z;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p011c0.k;
import p024f0.a;
import p024f0.c;
import p024f0.m;
import p027g0.e;
import p027g0.i;
import p053n0.K;
import p072r0.AbstractC0314a;
import p072r0.C0315b;
import p072r0.C0332t;
import p072r0.InterfaceC0338z;
import p092v3.d;
import v0.n;
import v0.o;
import v0.p;
import v0.q;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC0314a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final e f5065A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final p f5066B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final d f5067C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Object f5068D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final SparseArray f5069E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final c f5070F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final c f5071G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final d f5072H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final o f5073I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public Z.h f5074J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public n f5075K;
    public z L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public IOException f5076M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public Handler f5077N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Uri f5078O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final Uri f5079P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public c f5080Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f5081R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public long f5082S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f5083T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f5084U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f5085V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public long f5086W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f5087X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public A f5088Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public C0097w f5089Z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f5090r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g f5091s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final k f5092t;
    public final p054n1.k u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final i f5093v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final K f5094w;
    public final b x;
    public final long y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final long f5095z;

    static {
        B.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [e0.c] */
    /* JADX WARN: Type inference failed for: r2v12, types: [e0.c] */
    public h(A a4, g gVar, p pVar, k kVar, p054n1.k kVar2, i iVar, K k4, long j4, long j5) {
        this.f5088Y = a4;
        this.f5089Z = a4.f2027c;
        C0098x c0098x = a4.f2026b;
        c0098x.getClass();
        Uri uri = c0098x.f2288a;
        this.f5078O = uri;
        this.f5079P = uri;
        this.f5080Q = null;
        this.f5091s = gVar;
        this.f5066B = pVar;
        this.f5092t = kVar;
        this.f5093v = iVar;
        this.f5094w = k4;
        this.y = j4;
        this.f5095z = j5;
        this.u = kVar2;
        this.x = new b(11);
        this.f5090r = false;
        this.f5065A = a(null);
        this.f5068D = new Object();
        this.f5069E = new SparseArray();
        this.f5072H = new d(this);
        this.f5086W = -9223372036854775807L;
        this.f5084U = -9223372036854775807L;
        this.f5067C = new d(this);
        this.f5073I = new d(this);
        final int i4 = 0;
        this.f5070F = new Runnable(this) { // from class: e0.c

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ h f5052l;

            {
                this.f5052l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i4) {
                    case 0:
                        this.f5052l.D();
                        break;
                    default:
                        h hVar = this.f5052l;
                        hVar.getClass();
                        try {
                            hVar.B(false);
                        } catch (Exception e5) {
                            hVar.f5076M = new IOException(e5);
                        }
                        break;
                }
            }
        };
        final int i5 = 1;
        this.f5071G = new Runnable(this) { // from class: e0.c

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ h f5052l;

            {
                this.f5052l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i5) {
                    case 0:
                        this.f5052l.D();
                        break;
                    default:
                        h hVar = this.f5052l;
                        hVar.getClass();
                        try {
                            hVar.B(false);
                        } catch (Exception e5) {
                            hVar.f5076M = new IOException(e5);
                        }
                        break;
                }
            }
        };
    }

    public static boolean x(p024f0.h hVar) {
        List list = hVar.f5282c;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int i5 = ((a) list.get(i4)).f5246b;
            if (i5 == 1 || i5 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(IOException iOException) {
        AbstractC0126a.f("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.f5084U = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        B(true);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x028e  */
    /* JADX WARN: Code duplicated, block: B:133:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:166:0x0340  */
    /* JADX WARN: Code duplicated, block: B:169:0x0347  */
    /* JADX WARN: Code duplicated, block: B:211:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:213:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:236:0x0445  */
    /* JADX WARN: Code duplicated, block: B:238:0x044e  */
    /* JADX WARN: Code duplicated, block: B:243:0x048e  */
    /* JADX WARN: Code duplicated, block: B:247:0x0497  */
    /* JADX WARN: Code duplicated, block: B:249:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:250:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:252:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:266:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:267:0x04f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:268:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:270:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:272:0x0501  */
    /* JADX WARN: Code duplicated, block: B:274:0x0505  */
    /* JADX WARN: Code duplicated, block: B:281:0x03d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x03cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x04dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:? A[RETURN, SYNTHETIC] */
    public final void B(boolean z4) {
        p024f0.h hVar;
        long j4;
        long j5;
        boolean z5;
        long jMax;
        boolean z6;
        long j6;
        long j7;
        long j8;
        C0097w c0097w;
        c cVar;
        long j9;
        List list;
        long jM;
        long jD;
        long jM2;
        long jM3;
        long jM4;
        int i4;
        List list2;
        int i5;
        i iVarD;
        long jM5;
        long jMin;
        C0097w c0097w2;
        long j10;
        float f3;
        C0097w c0097w3;
        long jM6;
        long jMin2;
        SparseArray sparseArray;
        int i6;
        boolean z7;
        SparseArray sparseArray2;
        p077s0.i[] iVarArr;
        c cVar2 = this.f5071G;
        long j11 = this.f5095z;
        SparseArray sparseArray3 = this.f5069E;
        boolean z8 = false;
        int i7 = 0;
        while (i7 < sparseArray3.size()) {
            int iKeyAt = sparseArray3.keyAt(i7);
            if (iKeyAt >= this.f5087X) {
                b bVar = (b) sparseArray3.valueAt(i7);
                c cVar3 = this.f5080Q;
                int i8 = iKeyAt - this.f5087X;
                bVar.f5034E = cVar3;
                bVar.f5035F = i8;
                p pVar = bVar.f5049w;
                pVar.f5132r = z8;
                pVar.f5130p = cVar3;
                Iterator it = pVar.f5129o.entrySet().iterator();
                while (it.hasNext()) {
                    int i9 = i7;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < pVar.f5130p.f5258h) {
                        it.remove();
                    }
                    i7 = i9;
                }
                i6 = i7;
                p077s0.i[] iVarArr2 = bVar.f5031B;
                if (iVarArr2 != null) {
                    int length = iVarArr2.length;
                    int i10 = 0;
                    while (i10 < length) {
                        l lVar = (l) iVarArr2[i10].f8451o;
                        j[] jVarArr = lVar.f5108i;
                        try {
                            lVar.f5110k = cVar3;
                            lVar.f5111l = i8;
                            long jD2 = cVar3.d(i8);
                            try {
                                ArrayList arrayListH = lVar.h();
                                sparseArray2 = sparseArray3;
                                iVarArr = iVarArr2;
                                int i11 = 0;
                                while (i11 < jVarArr.length) {
                                    try {
                                        j[] jVarArr2 = jVarArr;
                                        jVarArr2[i11] = jVarArr2[i11].a(jD2, (m) arrayListH.get(lVar.f5109j.e(i11)));
                                        i11++;
                                        jVarArr = jVarArr2;
                                    } catch (C0315b e5) {
                                        e = e5;
                                        lVar.f5112m = e;
                                    }
                                }
                            } catch (C0315b e6) {
                                e = e6;
                                sparseArray2 = sparseArray3;
                                iVarArr = iVarArr2;
                            }
                        } catch (C0315b e7) {
                            e = e7;
                            sparseArray2 = sparseArray3;
                            iVarArr = iVarArr2;
                        }
                        i10++;
                        sparseArray3 = sparseArray2;
                        iVarArr2 = iVarArr;
                    }
                    sparseArray = sparseArray3;
                    z7 = true;
                    bVar.f5030A.p(bVar);
                } else {
                    sparseArray = sparseArray3;
                    z7 = true;
                }
                bVar.f5036G = cVar3.b(i8).d;
                for (m mVar : bVar.f5032C) {
                    for (p024f0.g gVar : bVar.f5036G) {
                        if (gVar.a().equals(mVar.f5116o.a())) {
                            mVar.b(gVar, (cVar3.d && i8 == cVar3.f5263m.size() + (-1)) ? z7 : false);
                            break;
                        }
                    }
                }
            } else {
                sparseArray = sparseArray3;
                i6 = i7;
            }
            i7 = i6 + 1;
            sparseArray3 = sparseArray;
            z8 = false;
        }
        int i12 = 1;
        p024f0.h hVarB = this.f5080Q.b(0);
        int size = this.f5080Q.f5263m.size() - 1;
        p024f0.h hVarB2 = this.f5080Q.b(size);
        long jD3 = this.f5080Q.d(size);
        long jM7 = G.M(G.A(this.f5084U));
        long jD4 = this.f5080Q.d(0);
        long j12 = hVarB.f5281b;
        List list3 = hVarB.f5282c;
        long jM8 = G.M(j12);
        boolean zX = x(hVarB);
        int i13 = 0;
        while (true) {
            hVar = hVarB;
            if (i13 >= list3.size()) {
                j4 = 0;
                break;
            }
            a aVar = (a) list3.get(i13);
            j4 = 0;
            List list4 = aVar.f5247c;
            int i14 = aVar.f5246b;
            boolean z9 = (i14 == i12 || i14 == 2) ? false : true;
            if ((!zX || !z9) && !list4.isEmpty()) {
                i iVarD2 = ((m) list4.get(0)).d();
                if (iVarD2 == null || iVarD2.A(jD4, jM7) == 0) {
                    jM8 = jM8;
                    break;
                }
                jM8 = Math.max(jM8, iVarD2.a(iVarD2.j(jD4, jM7)) + jM8);
            }
            i13++;
            i12 = 1;
            hVarB = hVar;
        }
        long j13 = hVarB2.f5281b;
        List list5 = hVarB2.f5282c;
        long jM9 = G.M(j13);
        boolean zX2 = x(hVarB2);
        long jMin3 = Long.MAX_VALUE;
        int i15 = 0;
        while (true) {
            if (i15 >= list5.size()) {
                j5 = jMin3;
                break;
            }
            a aVar2 = (a) list5.get(i15);
            long j14 = jM9;
            List list6 = aVar2.f5247c;
            int i16 = aVar2.f5246b;
            boolean z10 = (i16 == 1 || i16 == 2) ? false : true;
            if ((!zX2 || !z10) && !list6.isEmpty()) {
                i iVarD3 = ((m) list6.get(0)).d();
                if (iVarD3 == null) {
                    j5 = j14 + jD3;
                    break;
                }
                long jA = iVarD3.A(jD3, jM7);
                if (jA == j4) {
                    j5 = j14;
                    break;
                } else {
                    long j15 = (iVarD3.j(jD3, jM7) + jA) - 1;
                    jMin3 = Math.min(jMin3, iVarD3.e(j15, jD3) + iVarD3.a(j15) + j14);
                }
            }
            i15++;
            jM9 = j14;
            jM8 = jM8;
        }
        if (!this.f5080Q.d) {
            z5 = false;
            break;
        }
        int i17 = 0;
        while (true) {
            if (i17 >= list5.size()) {
                z5 = true;
                break;
            }
            i iVarD4 = ((m) ((a) list5.get(i17)).f5247c.get(0)).d();
            if (iVarD4 == null || iVarD4.s()) {
                z5 = false;
                break;
            }
            i17++;
        }
        if (z5) {
            long j16 = this.f5080Q.f5257f;
            if (j16 != -9223372036854775807L) {
                jMax = Math.max(jM8, j5 - G.M(j16));
            } else {
                jMax = jM8;
            }
        } else {
            jMax = jM8;
        }
        long j17 = j5 - jMax;
        c cVar4 = this.f5080Q;
        if (cVar4.d) {
            p000a.a.u(cVar4.f5253a != -9223372036854775807L);
            long jM10 = (jM7 - G.M(this.f5080Q.f5253a)) - jMax;
            C0097w c0097w4 = k().f2027c;
            long jZ = G.Z(jM10);
            j6 = -9223372036854775807L;
            long j18 = c0097w4.f2286c;
            if (j18 != -9223372036854775807L) {
                jMin = Math.min(jZ, j18);
            } else {
                C0096v c0096v = this.f5080Q.f5260j;
                if (c0096v != null) {
                    long j19 = c0096v.f2282c;
                    if (j19 != -9223372036854775807L) {
                        jMin = Math.min(jZ, j19);
                    } else {
                        jMin = jZ;
                    }
                } else {
                    jMin = jZ;
                }
            }
            long jZ2 = G.Z(jM10 - j17);
            if (jZ2 < j4 && jMin > j4) {
                jZ2 = j4;
            }
            boolean z11 = z5;
            long j20 = this.f5080Q.f5255c;
            if (j20 != -9223372036854775807L) {
                jZ2 = Math.min(jZ2 + j20, jZ);
            }
            long jK = jZ2;
            long j21 = c0097w4.f2285b;
            if (j21 != -9223372036854775807L) {
                jK = G.k(j21, jK, jZ);
            } else {
                C0096v c0096v2 = this.f5080Q.f5260j;
                if (c0096v2 != null) {
                    long j22 = c0096v2.f2281b;
                    if (j22 != -9223372036854775807L) {
                        jK = G.k(j22, jK, jZ);
                    }
                }
            }
            long j23 = jK;
            long j24 = j23 > jMin ? j23 : jMin;
            synchronized (this) {
                c0097w2 = this.f5089Z;
            }
            long jK2 = c0097w2.f2284a;
            if (jK2 == -9223372036854775807L) {
                c cVar5 = this.f5080Q;
                C0096v c0096v3 = cVar5.f5260j;
                if (c0096v3 != null) {
                    long j25 = c0096v3.f2280a;
                    if (j25 != -9223372036854775807L) {
                        jK2 = j25;
                    } else {
                        jK2 = cVar5.g;
                        if (jK2 == -9223372036854775807L) {
                            jK2 = this.y;
                        }
                    }
                } else {
                    jK2 = cVar5.g;
                    if (jK2 == -9223372036854775807L) {
                        jK2 = this.y;
                    }
                }
            }
            if (jK2 < j23) {
                jK2 = j23;
            }
            if (jK2 > j24) {
                jK2 = G.k(G.Z(jM10 - Math.min(j11, j17 / 2)), j23, j24);
            }
            long j26 = j24;
            float f5 = c0097w4.d;
            if (f5 == -3.4028235E38f) {
                C0096v c0096v4 = this.f5080Q.f5260j;
                f5 = c0096v4 != null ? c0096v4.d : -3.4028235E38f;
            }
            float f6 = c0097w4.f2287e;
            if (f6 == -3.4028235E38f) {
                C0096v c0096v5 = this.f5080Q.f5260j;
                f6 = c0096v5 != null ? c0096v5.f2283e : -3.4028235E38f;
            }
            if (f5 == -3.4028235E38f && f6 == -3.4028235E38f) {
                C0096v c0096v6 = this.f5080Q.f5260j;
                j10 = jM10;
                z6 = z11;
                if (c0096v6 == null || c0096v6.f2280a == -9223372036854775807L) {
                    f5 = 1.0f;
                    f3 = 1.0f;
                }
                C0096v c0096v7 = new C0096v();
                c0096v7.f2280a = jK2;
                c0096v7.f2281b = j23;
                c0096v7.f2282c = j26;
                c0096v7.d = f5;
                c0096v7.f2283e = f3;
                c0097w3 = new C0097w(c0096v7);
                synchronized (this) {
                    this.f5089Z = c0097w3;
                }
                long jZ3 = G.Z(jMax) + this.f5080Q.f5253a;
                synchronized (this) {
                    C0097w c0097w5 = this.f5089Z;
                }
                jM6 = j10 - G.M(c0097w5.f2284a);
                jMin2 = Math.min(j11, j17 / 2);
                if (jM6 < jMin2) {
                    j8 = jMin2;
                } else {
                    j8 = jM6;
                }
                j7 = jZ3;
            } else {
                j10 = jM10;
                z6 = z11;
            }
            f3 = f6;
            C0096v c0096v8 = new C0096v();
            c0096v8.f2280a = jK2;
            c0096v8.f2281b = j23;
            c0096v8.f2282c = j26;
            c0096v8.d = f5;
            c0096v8.f2283e = f3;
            c0097w3 = new C0097w(c0096v8);
            synchronized (this) {
                this.f5089Z = c0097w3;
                long jZ4 = G.Z(jMax) + this.f5080Q.f5253a;
                synchronized (this) {
                    C0097w c0097w6 = this.f5089Z;
                    jM6 = j10 - G.M(c0097w6.f2284a);
                    jMin2 = Math.min(j11, j17 / 2);
                    if (jM6 < jMin2) {
                        j8 = jMin2;
                    } else {
                        j8 = jM6;
                    }
                    j7 = jZ4;
                }
            }
            p(new e(j, j7, j, i, jM, j17, j8, cVar, aK, c0097w));
            if (this.f5090r) {
            }
            this.f5077N.removeCallbacks(cVar2);
            if (z6) {
                Handler handler = this.f5077N;
                c cVar6 = this.f5080Q;
                long jA2 = G.A(this.f5084U);
                int size2 = cVar6.f5263m.size() - 1;
                p024f0.h hVarB3 = cVar6.b(size2);
                long j27 = hVarB3.f5281b;
                list = hVarB3.f5282c;
                jM = G.M(j27);
                jD = cVar6.d(size2);
                jM2 = G.M(jA2);
                jM3 = G.M(cVar6.f5253a);
                jM4 = G.M(cVar6.f5256e);
                if (jM4 != j6 || jM4 >= 5000000) {
                    jM4 = 5000000;
                }
                i4 = 0;
                while (i4 < list.size()) {
                    list2 = ((a) list.get(i4)).f5247c;
                    if (list2.isEmpty()) {
                        i5 = i4;
                    } else {
                        i5 = i4;
                        iVarD = ((m) list2.get(0)).d();
                        if (iVarD != null) {
                            jM5 = (iVarD.m(jD, jM2) + (jM3 + jM)) - jM2;
                            if (jM5 > j4 && (jM5 < jM4 - 100000 || (jM5 > jM4 && jM5 < jM4 + 100000))) {
                                jM4 = jM5;
                            }
                        }
                    }
                    i4 = i5 + 1;
                }
                handler.postDelayed(cVar2, d.d(jM4, 1000L, RoundingMode.CEILING));
            }
            if (this.f5081R) {
                D();
                return;
            }
            if (z4) {
                cVar = this.f5080Q;
                if (cVar.d) {
                    j9 = cVar.f5256e;
                    if (j9 != j6) {
                        if (j9 == j4) {
                            j9 = 5000;
                        }
                        this.f5077N.postDelayed(this.f5070F, Math.max(j4, (this.f5082S + j9) - SystemClock.elapsedRealtime()));
                    }
                }
            }
        }
        z6 = z5;
        j6 = -9223372036854775807L;
        j7 = -9223372036854775807L;
        j8 = j4;
        long jM11 = jMax - G.M(hVar.f5281b);
        c cVar7 = this.f5080Q;
        long j28 = cVar7.f5253a;
        long j29 = this.f5084U;
        int i18 = this.f5087X;
        A aK = k();
        if (this.f5080Q.d) {
            synchronized (this) {
                c0097w = this.f5089Z;
            }
        } else {
            c0097w = null;
        }
        p(new e(j28, j7, j29, i18, jM11, j17, j8, cVar7, aK, c0097w));
        if (this.f5090r) {
            this.f5077N.removeCallbacks(cVar2);
            if (z6) {
                Handler handler2 = this.f5077N;
                c cVar8 = this.f5080Q;
                long jA3 = G.A(this.f5084U);
                int size3 = cVar8.f5263m.size() - 1;
                p024f0.h hVarB4 = cVar8.b(size3);
                long j210 = hVarB4.f5281b;
                list = hVarB4.f5282c;
                jM = G.M(j210);
                jD = cVar8.d(size3);
                jM2 = G.M(jA3);
                jM3 = G.M(cVar8.f5253a);
                jM4 = G.M(cVar8.f5256e);
                if (jM4 != j6) {
                    jM4 = 5000000;
                } else {
                    jM4 = 5000000;
                }
                i4 = 0;
                while (i4 < list.size()) {
                    list2 = ((a) list.get(i4)).f5247c;
                    if (list2.isEmpty()) {
                        i5 = i4;
                    } else {
                        i5 = i4;
                        iVarD = ((m) list2.get(0)).d();
                        if (iVarD != null) {
                            jM5 = (iVarD.m(jD, jM2) + (jM3 + jM)) - jM2;
                            if (jM5 > j4) {
                                jM4 = jM5;
                            }
                        }
                    }
                    i4 = i5 + 1;
                }
                handler2.postDelayed(cVar2, d.d(jM4, 1000L, RoundingMode.CEILING));
            }
            if (this.f5081R) {
                D();
                return;
            }
            if (z4) {
                cVar = this.f5080Q;
                if (cVar.d) {
                    j9 = cVar.f5256e;
                    if (j9 != j6) {
                        if (j9 == j4) {
                            j9 = 5000;
                        }
                        this.f5077N.postDelayed(this.f5070F, Math.max(j4, (this.f5082S + j9) - SystemClock.elapsedRealtime()));
                    }
                }
            }
        }
    }

    public final void C(L1.a aVar, p pVar) {
        Z.h hVar = this.f5074J;
        Uri uri = Uri.parse(aVar.f910c);
        Map map = Collections.EMPTY_MAP;
        p000a.a.q(uri, "The uri must be set.");
        this.f5075K.f(new q(hVar, new Z.k(uri, 1, null, map, 0L, -1L, null, 1), 5, pVar), new g(0, this), 1);
    }

    public final void D() {
        Uri uri;
        this.f5077N.removeCallbacks(this.f5070F);
        if (this.f5075K.c()) {
            return;
        }
        if (this.f5075K.d()) {
            this.f5081R = true;
            return;
        }
        synchronized (this.f5068D) {
            uri = this.f5078O;
        }
        this.f5081R = false;
        Map map = Collections.EMPTY_MAP;
        p000a.a.q(uri, "The uri must be set.");
        q qVar = new q(this.f5074J, new Z.k(uri, 1, null, map, 0L, -1L, null, 1), 4, this.f5066B);
        d dVar = this.f5067C;
        this.f5094w.getClass();
        this.f5075K.f(qVar, dVar, 3);
    }

    @Override // p072r0.AbstractC0314a
    public final InterfaceC0338z b(p072r0.B b5, C1.i iVar, long j4) {
        int iIntValue = ((Integer) b5.f8058a).intValue() - this.f5087X;
        e eVarA = a(b5);
        e eVar = new e(this.n.f5377c, 0, b5);
        int i4 = this.f5087X + iIntValue;
        c cVar = this.f5080Q;
        z zVar = this.L;
        long j5 = this.f5084U;
        p011c0.m mVar = this.f8183q;
        mVar.getClass();
        b bVar = new b(i4, cVar, this.x, iIntValue, this.f5092t, zVar, this.f5093v, eVar, this.f5094w, eVarA, j5, this.f5073I, iVar, this.u, this.f5072H, mVar);
        this.f5069E.put(i4, bVar);
        return bVar;
    }

    @Override // p072r0.AbstractC0314a
    public final synchronized A k() {
        return this.f5088Y;
    }

    @Override // p072r0.AbstractC0314a
    public final void m() {
        this.f5073I.a();
    }

    @Override // p072r0.AbstractC0314a
    public final void o(z zVar) {
        this.L = zVar;
        Looper looperMyLooper = Looper.myLooper();
        p011c0.m mVar = this.f8183q;
        mVar.getClass();
        i iVar = this.f5093v;
        iVar.d(looperMyLooper, mVar);
        iVar.a();
        if (this.f5090r) {
            B(false);
            return;
        }
        this.f5074J = this.f5091s.b();
        this.f5075K = new n("DashMediaSource");
        this.f5077N = G.o(null);
        D();
    }

    @Override // p072r0.AbstractC0314a
    public final void q(InterfaceC0338z interfaceC0338z) {
        b bVar = (b) interfaceC0338z;
        p pVar = bVar.f5049w;
        pVar.f5133s = true;
        pVar.n.removeCallbacksAndMessages(null);
        for (p077s0.i iVar : bVar.f5031B) {
            iVar.C(bVar);
        }
        bVar.f5030A = null;
        this.f5069E.remove(bVar.f5039k);
    }

    @Override // p072r0.AbstractC0314a
    public final void s() {
        this.f5081R = false;
        this.f5074J = null;
        n nVar = this.f5075K;
        if (nVar != null) {
            nVar.e(null);
            this.f5075K = null;
        }
        C0097w c0097w = k().f2027c;
        synchronized (this) {
            this.f5089Z = c0097w;
        }
        this.f5082S = 0L;
        this.f5083T = 0L;
        this.f5078O = this.f5079P;
        this.f5076M = null;
        Handler handler = this.f5077N;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f5077N = null;
        }
        this.f5084U = -9223372036854775807L;
        this.f5085V = 0;
        this.f5086W = -9223372036854775807L;
        this.f5069E.clear();
        b bVar = this.x;
        ((HashMap) bVar.f162l).clear();
        ((HashMap) bVar.f163m).clear();
        ((HashMap) bVar.n).clear();
        this.f5093v.release();
    }

    @Override // p072r0.AbstractC0314a
    public final synchronized void v(A a4) {
        this.f5088Y = a4;
        this.f5089Z = a4.f2027c;
    }

    public final void y() {
        boolean z4;
        n nVar = this.f5075K;
        d dVar = new d(this);
        synchronized (p094w0.b.f9044b) {
            z4 = p094w0.b.f9045c;
        }
        if (z4) {
            dVar.b();
            return;
        }
        if (nVar == null) {
            nVar = new n("SntpClient");
        }
        nVar.f(new K(), new g(2, dVar), 1);
    }

    public final void z(q qVar, long j4, long j5) {
        long j6 = qVar.f8882k;
        Z.k kVar = qVar.f8883l;
        y yVar = qVar.n;
        C0332t c0332t = new C0332t(kVar, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        this.f5094w.getClass();
        this.f5065A.c(c0332t, qVar.f8884m, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
