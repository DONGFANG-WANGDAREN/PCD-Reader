package p032h0;

import L1.g;
import N0.h;
import S0.d;
import U.C0087l;
import U.C0090o;
import U.C0091p;
import U.F;
import W0.j;
import X.E;
import X.s;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import k2.a;
import p028g1.C;
import p028g1.C0208a;
import p028g1.C0210c;
import p028g1.C0211d;
import p077s0.m;
import p091v2.G;
import p091v2.I;
import p091v2.a0;
import p104z0.l;
import p104z0.o;

/* JADX INFO: loaded from: classes.dex */
public final class k extends m {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final AtomicInteger f5808W = new AtomicInteger();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Z.k f5809A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final b f5810B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final boolean f5811C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final boolean f5812D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final E f5813E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final c f5814F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final List f5815G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C0087l f5816H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final h f5817I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final s f5818J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final boolean f5819K;
    public final boolean L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public b f5820M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public r f5821N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f5822O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f5823P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public volatile boolean f5824Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f5825R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public I f5826S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f5827T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f5828U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f5829V;
    public final int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f5830v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Uri f5831w;
    public final boolean x;
    public final int y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Z.h f5832z;

    public k(c cVar, Z.h hVar, Z.k kVar, C0091p c0091p, boolean z4, Z.h hVar2, Z.k kVar2, boolean z5, Uri uri, List list, int i4, Object obj, long j4, long j5, long j6, int i5, boolean z6, int i6, boolean z7, boolean z8, E e5, C0087l c0087l, b bVar, h hVar3, s sVar, boolean z9, boolean z10, p011c0.m mVar) {
        super(hVar, kVar, c0091p, i4, obj, j4, j5, j6);
        this.f5819K = z4;
        this.y = i5;
        this.f5828U = z6 ? j5 - j4 : -9223372036854775807L;
        this.f5830v = i6;
        this.f5809A = kVar2;
        this.f5832z = hVar2;
        this.f5823P = kVar2 != null;
        this.L = z5;
        this.f5831w = uri;
        this.f5811C = z8;
        this.f5813E = e5;
        this.f5812D = z7;
        this.f5814F = cVar;
        this.f5815G = list;
        this.f5816H = c0087l;
        this.f5810B = bVar;
        this.f5817I = hVar3;
        this.f5818J = sVar;
        this.f5829V = z9;
        this.x = z10;
        G g = I.f8912l;
        this.f5826S = a0.f8942o;
        this.u = f5808W.getAndIncrement();
    }

    public static byte[] d(String str) {
        if (a.R(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // p077s0.m
    public final boolean b() {
        throw null;
    }

    public final void c(Z.h hVar, Z.k kVar, boolean z4, boolean z5) {
        Z.k kVarA;
        boolean z6;
        long j4;
        long j5;
        if (z4) {
            z6 = this.f5822O != 0;
            kVarA = kVar;
        } else {
            kVarA = kVar.a(this.f5822O);
            z6 = false;
        }
        try {
            l lVarH = h(hVar, kVarA, z5);
            if (z6) {
                lVarH.w(this.f5822O, false);
            }
            while (!this.f5824Q && this.f5820M.f5776a.d(lVarH, b.f5775f) == 0) {
                try {
                    try {
                    } catch (Throwable th) {
                        this.f5822O = (int) (lVarH.n - kVar.f3232e);
                        throw th;
                    }
                } catch (EOFException e5) {
                    if ((this.n.f2259f & 16384) == 0) {
                        throw e5;
                    }
                    this.f5820M.f5776a.a(0L, 0L);
                    j4 = lVarH.n;
                    j5 = kVar.f3232e;
                }
            }
            j4 = lVarH.n;
            j5 = kVar.f3232e;
            this.f5822O = (int) (j4 - j5);
            d4.a.c(hVar);
        } catch (Throwable th2) {
            d4.a.c(hVar);
            throw th2;
        }
    }

    @Override // v0.k
    public final void e() {
        this.f5824Q = true;
    }

    public final int f(int i4) {
        p000a.a.u(!this.f5829V);
        if (i4 >= this.f5826S.size()) {
            return 0;
        }
        return ((Integer) this.f5826S.get(i4)).intValue();
    }

    public final boolean g() {
        return this.f5828U != -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:138:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:140:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:143:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:23:0x0080 A[PHI: r16
      0x0080: PHI (r16v1 long) = (r16v0 long), (r16v3 long), (r16v3 long) binds: [B:40:0x00d0, B:22:0x007e, B:37:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    public final l h(Z.h hVar, Z.k kVar, boolean z4) throws IOException {
        int i4;
        long j4;
        long jT;
        b bVar;
        E e5;
        o c0208a;
        boolean zC;
        g gVar;
        boolean z5;
        U.E e6;
        int i5;
        j jVar;
        o oVar;
        List list;
        List listSingletonList;
        int i6;
        o dVar;
        U.E e7;
        long jG = hVar.g(kVar);
        long j5 = this.f8432q;
        E e8 = this.f5813E;
        if (z4) {
            try {
                e8.g(j5, this.f5811C);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e9) {
                throw new IOException(e9);
            }
        }
        l lVar = new l(hVar, kVar.f3232e, jG);
        if (this.f5820M == null) {
            s sVar = this.f5818J;
            lVar.f9355p = 0;
            try {
                sVar.J(10);
                lVar.y(sVar.f2798a, 0, 10, false);
                if (sVar.C() != 4801587) {
                    jT = -9223372036854775807L;
                    j4 = -9223372036854775807L;
                } else {
                    sVar.N(3);
                    int iY = sVar.y();
                    int i7 = iY + 10;
                    byte[] bArr = sVar.f2798a;
                    j4 = -9223372036854775807L;
                    if (i7 > bArr.length) {
                        sVar.J(i7);
                        System.arraycopy(bArr, 0, sVar.f2798a, 0, 10);
                    }
                    lVar.y(sVar.f2798a, 10, iY, false);
                    F fC0 = this.f5817I.c0(sVar.f2798a, iY);
                    if (fC0 == null) {
                        jT = j4;
                    } else {
                        U.E[] eArr = fC0.f2074a;
                        int length = eArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= length) {
                                e7 = null;
                                break;
                            }
                            U.E e10 = eArr[i8];
                            if (N0.m.class.isAssignableFrom(e10.getClass())) {
                                e7 = (U.E) N0.m.class.cast(e10);
                                if (!((N0.m) e7).f1286b.equals("com.apple.streaming.transportStreamTimestamp")) {
                                    e7 = null;
                                }
                            } else {
                                e7 = null;
                            }
                            if (e7 != null) {
                                break;
                            }
                            i8++;
                        }
                        N0.m mVar = (N0.m) e7;
                        if (mVar == null) {
                            jT = j4;
                        } else {
                            System.arraycopy(mVar.f1287c, 0, sVar.f2798a, 0, 8);
                            sVar.M(0);
                            sVar.L(8);
                            jT = sVar.t() & 8589934591L;
                        }
                    }
                }
            } catch (EOFException unused2) {
                j4 = -9223372036854775807L;
            }
            lVar.f9355p = 0;
            b bVar2 = this.f5810B;
            if (bVar2 == null) {
                Uri uri = kVar.f3229a;
                Map mapL = hVar.l();
                c cVar = this.f5814F;
                cVar.getClass();
                C0091p c0091p = this.n;
                int iS = p000a.a.S(c0091p.n);
                List list2 = (List) mapL.get("Content-Type");
                int iS2 = p000a.a.S((list2 == null || list2.isEmpty()) ? null : (String) list2.get(0));
                int iT = p000a.a.T(uri);
                ArrayList arrayList = new ArrayList(7);
                c.a(iS, arrayList);
                c.a(iS2, arrayList);
                c.a(iT, arrayList);
                int i9 = 0;
                for (int i10 = 7; i9 < i10; i10 = 7) {
                    c.a(c.f5780c[i9], arrayList);
                    i9++;
                }
                lVar.f9355p = 0;
                int i11 = 0;
                o oVar2 = null;
                while (true) {
                    int size = arrayList.size();
                    E e11 = this.f5813E;
                    if (i11 >= size) {
                        j5 = j5;
                        i4 = 0;
                        oVar2.getClass();
                        bVar = new b(oVar2, c0091p, e11, cVar.f5781a, cVar.f5782b);
                        break;
                    }
                    int iIntValue = ((Integer) arrayList.get(i11)).intValue();
                    int i12 = i11;
                    if (iIntValue == 0) {
                        e5 = e11;
                        j5 = j5;
                        arrayList = arrayList;
                        c0208a = new C0208a();
                    } else if (iIntValue == 1) {
                        e5 = e11;
                        j5 = j5;
                        arrayList = arrayList;
                        c0208a = new C0210c();
                    } else if (iIntValue == 2) {
                        e5 = e11;
                        j5 = j5;
                        arrayList = arrayList;
                        c0208a = new C0211d(0);
                    } else if (iIntValue != 7) {
                        List list3 = this.f5815G;
                        p008b2.g gVar2 = j.f2583a;
                        if (iIntValue == 8) {
                            g gVar3 = cVar.f5781a;
                            boolean z6 = cVar.f5782b;
                            F f3 = c0091p.f2264l;
                            if (f3 == null) {
                                gVar = gVar3;
                                z5 = z6;
                            } else {
                                U.E[] eArr2 = f3.f2074a;
                                int length2 = eArr2.length;
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= length2) {
                                        gVar = gVar3;
                                        z5 = z6;
                                        e6 = null;
                                        break;
                                    }
                                    gVar = gVar3;
                                    U.E e12 = eArr2[i13];
                                    z5 = z6;
                                    U.E[] eArr3 = eArr2;
                                    if (t.class.isAssignableFrom(e12.getClass())) {
                                        e6 = (U.E) t.class.cast(e12);
                                        if (((t) e6).f5926c.isEmpty()) {
                                            e6 = null;
                                        }
                                    } else {
                                        e6 = null;
                                    }
                                    if (e6 != null) {
                                        break;
                                    }
                                    i13++;
                                    gVar3 = gVar;
                                    z6 = z5;
                                    eArr2 = eArr3;
                                }
                                i5 = e6 != null ? 4 : 0;
                                if (z5) {
                                    jVar = gVar;
                                } else {
                                    i5 |= 32;
                                    jVar = gVar2;
                                }
                                int i14 = i5;
                                if (list3 != null) {
                                    list = list3;
                                } else {
                                    list = a0.f8942o;
                                }
                                oVar = new T0.o(jVar, i14, e11, null, list, null);
                                e5 = e11;
                            }
                            if (z5) {
                                i5 |= 32;
                                jVar = gVar2;
                            } else {
                                jVar = gVar;
                            }
                            int i15 = i5;
                            if (list3 != null) {
                                list = list3;
                            } else {
                                list = a0.f8942o;
                            }
                            oVar = new T0.o(jVar, i15, e11, null, list, null);
                            e5 = e11;
                        } else if (iIntValue == 11) {
                            g gVar4 = cVar.f5781a;
                            boolean z7 = cVar.f5782b;
                            if (list3 != null) {
                                i6 = 48;
                                listSingletonList = list3;
                            } else {
                                C0090o c0090o = new C0090o();
                                c0090o.f2230m = U.G.n("application/cea-608");
                                listSingletonList = Collections.singletonList(new C0091p(c0090o));
                                i6 = 16;
                            }
                            String str = c0091p.f2263k;
                            e5 = e11;
                            if (!TextUtils.isEmpty(str)) {
                                if (U.G.b(str, "audio/mp4a-latm") == null) {
                                    i6 |= 2;
                                }
                                if (U.G.b(str, "video/avc") == null) {
                                    i6 |= 4;
                                }
                            }
                            oVar = new C(2, !z7 ? 1 : 0, !z7 ? gVar2 : gVar4, e5, new B.k(i6, listSingletonList));
                        } else if (iIntValue != 13) {
                            e5 = e11;
                            j5 = j5;
                            arrayList = arrayList;
                            c0208a = null;
                        } else {
                            j5 = j5;
                            arrayList = arrayList;
                            c0208a = new u(c0091p.d, e11, cVar.f5781a, cVar.f5782b);
                            e5 = e11;
                        }
                        c0208a = oVar;
                    } else {
                        e5 = e11;
                        j5 = j5;
                        arrayList = arrayList;
                        c0208a = new d(0L);
                    }
                    c0208a.getClass();
                    try {
                        zC = c0208a.c(lVar);
                        i4 = 0;
                        lVar.f9355p = 0;
                    } catch (EOFException unused3) {
                        i4 = 0;
                        lVar.f9355p = 0;
                        zC = false;
                    } catch (Throwable th) {
                        lVar.f9355p = 0;
                        throw th;
                    }
                    if (zC) {
                        bVar = new b(c0208a, c0091p, e5, cVar.f5781a, cVar.f5782b);
                        break;
                    }
                    C0091p c0091p2 = c0091p;
                    if (oVar2 == null && (iIntValue == iS || iIntValue == iS2 || iIntValue == iT || iIntValue == 11)) {
                        oVar2 = c0208a;
                    }
                    i11 = i12 + 1;
                    c0091p = c0091p2;
                    arrayList = arrayList;
                    j5 = j5;
                }
            } else {
                o oVar3 = bVar2.f5776a;
                p000a.a.u(!((oVar3 instanceof C) || (oVar3 instanceof T0.o)));
                if (oVar3 instanceof u) {
                    dVar = new u(bVar2.f5777b.d, bVar2.f5778c, bVar2.d, bVar2.f5779e);
                } else if (oVar3 instanceof C0211d) {
                    dVar = new C0211d(0);
                } else if (oVar3 instanceof C0208a) {
                    dVar = new C0208a();
                } else if (oVar3 instanceof C0210c) {
                    dVar = new C0210c();
                } else {
                    if (!(oVar3 instanceof d)) {
                        throw new IllegalStateException("Unexpected extractor type for recreation: ".concat(oVar3.getClass().getSimpleName()));
                    }
                    dVar = new d(0);
                }
                bVar = new b(dVar, bVar2.f5777b, bVar2.f5778c, bVar2.d, bVar2.f5779e);
                j5 = j5;
                i4 = 0;
            }
            b bVar3 = bVar;
            this.f5820M = bVar3;
            o oVar4 = bVar3.f5776a;
            if ((((oVar4 instanceof C0211d) || (oVar4 instanceof C0208a) || (oVar4 instanceof C0210c) || (oVar4 instanceof d)) ? 1 : i4) != 0) {
                r rVar = this.f5821N;
                long jB = jT != j4 ? e8.b(jT) : j5;
                if (rVar.f5904f0 != jB) {
                    rVar.f5904f0 = jB;
                    q[] qVarArr = rVar.f5879F;
                    int length3 = qVarArr.length;
                    for (int i16 = i4; i16 < length3; i16++) {
                        q qVar = qVarArr[i16];
                        if (qVar.f8189F != jB) {
                            qVar.f8189F = jB;
                            qVar.f8210z = true;
                        }
                    }
                }
            } else {
                r rVar2 = this.f5821N;
                if (rVar2.f5904f0 != 0) {
                    rVar2.f5904f0 = 0L;
                    q[] qVarArr2 = rVar2.f5879F;
                    int length4 = qVarArr2.length;
                    for (int i17 = i4; i17 < length4; i17++) {
                        q qVar2 = qVarArr2[i17];
                        if (qVar2.f8189F != 0) {
                            qVar2.f8189F = 0L;
                            qVar2.f8210z = true;
                        }
                    }
                }
            }
            this.f5821N.f5881H.clear();
            this.f5820M.f5776a.e(this.f5821N);
        } else {
            i4 = 0;
        }
        r rVar3 = this.f5821N;
        C0087l c0087l = rVar3.f5905g0;
        C0087l c0087l2 = this.f5816H;
        if (!Objects.equals(c0087l, c0087l2)) {
            rVar3.f5905g0 = c0087l2;
            int i18 = i4;
            while (true) {
                q[] qVarArr3 = rVar3.f5879F;
                if (i18 >= qVarArr3.length) {
                    break;
                }
                if (rVar3.f5897Y[i18]) {
                    q qVar3 = qVarArr3[i18];
                    qVar3.f5872I = c0087l2;
                    qVar3.f8210z = true;
                }
                i18++;
            }
        }
        return lVar;
    }

    @Override // v0.k
    public final void load() {
        b bVar;
        this.f5821N.getClass();
        if (this.f5820M == null && (bVar = this.f5810B) != null) {
            o oVar = bVar.f5776a;
            if ((oVar instanceof C) || (oVar instanceof T0.o)) {
                this.f5820M = bVar;
                this.f5823P = false;
            }
        }
        Z.k kVar = this.f5809A;
        Z.h hVar = this.f5832z;
        if (this.f5823P) {
            hVar.getClass();
            kVar.getClass();
            c(hVar, kVar, this.L, false);
            this.f5822O = 0;
            this.f5823P = false;
        }
        if (this.f5824Q) {
            return;
        }
        if (!this.f5812D) {
            c(this.f8434s, this.f8428l, this.f5819K, true);
        }
        this.f5825R = !this.f5824Q;
    }
}
