package p032h0;

import A2.j;
import G2.b;
import U.C0090o;
import U.C0091p;
import U.F;
import U.H;
import U.U;
import Z.z;
import android.net.Uri;
import android.util.SparseArray;
import io.sentry.protocol.SentryThread;
import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p000a.a;
import p006b0.O;
import p006b0.P;
import p006b0.o0;
import p011c0.d;
import p011c0.m;
import p027g0.e;
import p027g0.i;
import p030g3.n;
import p035i0.c;
import p035i0.g;
import p035i0.o;
import p035i0.t;
import p053n0.K;
import p054n1.k;
import p072r0.C0327n;
import p072r0.InterfaceC0337y;
import p072r0.InterfaceC0338z;
import p072r0.c0;
import p072r0.k0;
import p091v2.G;
import p091v2.I;
import p091v2.a0;
import p091v2.r;
import v0.h;

/* JADX INFO: loaded from: classes.dex */
public final class l implements InterfaceC0338z, t {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public InterfaceC0337y f5833A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f5834B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public k0 f5835C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public r[] f5836D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public r[] f5837E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f5838F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public C0327n f5839G;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f5840k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f5841l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n f5842m;
    public final z n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i f5843o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e f5844p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final K f5845q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final e f5846r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C1.i f5847s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final IdentityHashMap f5848t;
    public final n u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final k f5849v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f5850w;
    public final int x;
    public final m y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final n f5851z = new n(3, this);

    public l(c cVar, c cVar2, n nVar, z zVar, i iVar, e eVar, K k4, e eVar2, C1.i iVar2, k kVar, boolean z4, int i4, m mVar) {
        this.f5840k = cVar;
        this.f5841l = cVar2;
        this.f5842m = nVar;
        this.n = zVar;
        this.f5843o = iVar;
        this.f5844p = eVar;
        this.f5845q = k4;
        this.f5846r = eVar2;
        this.f5847s = iVar2;
        this.f5849v = kVar;
        this.f5850w = z4;
        this.x = i4;
        this.y = mVar;
        kVar.getClass();
        G g = I.f8912l;
        a0 a0Var = a0.f8942o;
        this.f5839G = new C0327n(a0Var, a0Var);
        this.f5848t = new IdentityHashMap();
        this.u = new n(4);
        this.f5836D = new r[0];
        this.f5837E = new r[0];
    }

    public static C0091p f(C0091p c0091p, C0091p c0091p2, boolean z4) {
        F f3;
        int i4;
        String str;
        String str2;
        I i5;
        int i6;
        int i7;
        String str3;
        G g = I.f8912l;
        a0 a0Var = a0.f8942o;
        if (c0091p2 != null) {
            str2 = c0091p2.f2263k;
            f3 = c0091p2.f2264l;
            i6 = c0091p2.f2245F;
            i4 = c0091p2.f2258e;
            i7 = c0091p2.f2259f;
            str = c0091p2.d;
            str3 = c0091p2.f2256b;
            i5 = c0091p2.f2257c;
        } else {
            String strV = X.G.v(1, c0091p.f2263k);
            f3 = c0091p.f2264l;
            if (z4) {
                i6 = c0091p.f2245F;
                i4 = c0091p.f2258e;
                i7 = c0091p.f2259f;
                str = c0091p.d;
                str3 = c0091p.f2256b;
                str2 = strV;
                i5 = c0091p.f2257c;
            } else {
                i4 = 0;
                str = null;
                str2 = strV;
                i5 = a0Var;
                i6 = -1;
                i7 = 0;
                str3 = null;
            }
        }
        String strD = U.G.d(str2);
        int i8 = z4 ? c0091p.f2260h : -1;
        int i9 = z4 ? c0091p.f2261i : -1;
        C0090o c0090o = new C0090o();
        c0090o.f2220a = c0091p.f2255a;
        c0090o.f2221b = str3;
        c0090o.f2222c = I.j(i5);
        c0090o.f2229l = U.G.n(c0091p.f2265m);
        c0090o.f2230m = U.G.n(strD);
        c0090o.f2227j = str2;
        c0090o.f2228k = f3;
        c0090o.f2225h = i8;
        c0090o.f2226i = i9;
        c0090o.f2211E = i6;
        c0090o.f2223e = i4;
        c0090o.f2224f = i7;
        c0090o.d = str;
        return new C0091p(c0090o);
    }

    @Override // p035i0.t
    public final void a() {
        for (r rVar : this.f5836D) {
            v0.n nVar = rVar.f5915t;
            j jVar = rVar.n;
            ArrayList arrayList = rVar.x;
            if (!arrayList.isEmpty()) {
                k kVar = (k) r.j(arrayList);
                int iB = jVar.b(kVar);
                int i4 = kVar.y;
                if (iB == 1) {
                    if (!kVar.g()) {
                        a.u(i4 != -1);
                        p035i0.l lVarA = jVar.g.a(false, jVar.f5795e[jVar.f5797h.a(kVar.n)]);
                        lVarA.getClass();
                        I i5 = lVarA.f6114r;
                        int i6 = (int) (kVar.f8468t - lVarA.f6108k);
                        kVar.f5828U = i6 < 0 ? 0L : ((g) (i6 < i5.size() ? ((p035i0.i) i5.get(i6)).f6089w : lVarA.f6115s).get(i4)).f6092m;
                    }
                } else if (iB == 0) {
                    rVar.f5875B.post(new b(26, rVar, kVar));
                } else if (iB == 2 && !rVar.f5902d0 && nVar.d()) {
                    nVar.b();
                }
            }
        }
        this.f5833A.p(this);
    }

    @Override // p072r0.InterfaceC0338z
    public final long b(long j4, o0 o0Var) {
        for (r rVar : this.f5837E) {
            if (rVar.f5884K == 2) {
                j jVar = rVar.n;
                c cVar = jVar.g;
                int iM = jVar.f5806r.m();
                Uri[] uriArr = jVar.f5795e;
                p035i0.l lVarA = (iM >= uriArr.length || iM == -1) ? null : cVar.a(true, uriArr[jVar.f5806r.i()]);
                if (lVarA == null) {
                    break;
                }
                I i4 = lVarA.f6114r;
                if (i4.isEmpty()) {
                    break;
                }
                long j5 = lVarA.f6105h - cVar.x;
                long j6 = j4 - j5;
                int iD = X.G.d(i4, Long.valueOf(j6), true);
                long j7 = ((p035i0.i) i4.get(iD)).f6093o;
                return o0Var.a(j6, j7, (!lVarA.f6136c || iD == i4.size() - 1) ? j7 : ((p035i0.i) i4.get(iD + 1)).f6093o) + j5;
            }
        }
        return j4;
    }

    @Override // p072r0.e0
    public final boolean c() {
        return this.f5839G.c();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f A[LOOP:1: B:18:0x0042->B:23:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0053 A[EDGE_INSN: B:48:0x0053->B:25:0x0053 BREAK  A[LOOP:1: B:18:0x0042->B:23:0x004f], SYNTHETIC] */
    @Override // p035i0.t
    public final boolean d(Uri uri, D.b bVar, boolean z4) {
        long j4;
        int i4;
        int iU;
        boolean z5;
        p035i0.b bVar2;
        boolean zA;
        boolean z6 = true;
        for (r rVar : this.f5836D) {
            j jVar = rVar.n;
            Uri[] uriArr = jVar.f5795e;
            if (X.G.m(uriArr, uri)) {
                if (!z4) {
                    K k4 = rVar.f5914s;
                    h hVarE = a.E(jVar.f5806r);
                    k4.getClass();
                    h1.e eVarI = K.i(hVarE, bVar);
                    if (eVarI != null && eVarI.f5957a == 2) {
                        j4 = eVarI.f5958b;
                    }
                    i4 = 0;
                    while (true) {
                        if (i4 < uriArr.length) {
                            i4 = -1;
                            break;
                        }
                        if (uriArr[i4].equals(uri)) {
                            break;
                        }
                        i4++;
                    }
                    if (i4 != -1 && (iU = jVar.f5806r.u(i4)) != -1) {
                        jVar.f5803o = uri;
                        if (j4 != -9223372036854775807L && jVar.f5806r.f(j4, iU)) {
                            bVar2 = (p035i0.b) jVar.g.n.get(uri);
                            if (bVar2 != null) {
                                zA = p035i0.b.a(bVar2, j4);
                            } else {
                                zA = false;
                            }
                            if (zA) {
                            }
                        }
                        z5 = false;
                    }
                    z6 &= z5;
                }
                j4 = -9223372036854775807L;
                i4 = 0;
                while (true) {
                    if (i4 < uriArr.length) {
                        i4 = -1;
                        break;
                    }
                    if (uriArr[i4].equals(uri)) {
                        break;
                        break;
                    }
                    i4++;
                }
                if (i4 != -1) {
                    jVar.f5803o = uri;
                    if (j4 != -9223372036854775807L) {
                        bVar2 = (p035i0.b) jVar.g.n.get(uri);
                        if (bVar2 != null) {
                            zA = p035i0.b.a(bVar2, j4);
                        } else {
                            zA = false;
                        }
                        if (zA) {
                        }
                    }
                    z5 = false;
                }
                z6 &= z5;
            }
            z5 = true;
            z6 &= z5;
        }
        this.f5833A.p(this);
        return z6;
    }

    public final r e(String str, int i4, Uri[] uriArr, C0091p[] c0091pArr, C0091p c0091p, List list, Map map, long j4) {
        return new r(str, i4, this.f5851z, new j(this.f5840k, this.f5841l, uriArr, c0091pArr, this.f5842m, this.n, this.u, list, this.y), map, this.f5847s, j4, c0091p, this.f5843o, this.f5844p, this.f5845q, this.f5846r, this.x, null);
    }

    @Override // p072r0.e0
    public final long i() {
        return this.f5839G.i();
    }

    @Override // p072r0.InterfaceC0338z
    public final long j() {
        return -9223372036854775807L;
    }

    @Override // p072r0.InterfaceC0338z
    public final k0 l() {
        k0 k0Var = this.f5835C;
        k0Var.getClass();
        return k0Var;
    }

    @Override // p072r0.InterfaceC0338z
    public final void m(InterfaceC0337y interfaceC0337y, long j4) {
        c cVar;
        boolean z4;
        List list;
        List list2;
        HashSet hashSet;
        int i4;
        HashSet hashSet2;
        int i5;
        boolean z5;
        int i6;
        boolean z6;
        Uri[] uriArr;
        this.f5833A = interfaceC0337y;
        c cVar2 = this.f5841l;
        cVar2.getClass();
        cVar2.f6038o.add(this);
        o oVar = cVar2.f6043t;
        oVar.getClass();
        List list3 = oVar.f6129f;
        List list4 = oVar.f6128e;
        Map map = Collections.EMPTY_MAP;
        boolean zIsEmpty = list4.isEmpty();
        List list5 = oVar.g;
        int i7 = 0;
        this.f5834B = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c cVar3 = this.f5840k;
        boolean z7 = this.f5850w;
        if (zIsEmpty) {
            cVar = cVar3;
            z4 = z7;
            list = list3;
            list2 = list5;
        } else {
            C0091p c0091p = oVar.f6130h;
            int size = list4.size();
            int[] iArr = new int[size];
            int i8 = 0;
            int i9 = 0;
            while (true) {
                list2 = list5;
                if (i8 >= list4.size()) {
                    break;
                }
                C0091p c0091p2 = ((p035i0.n) list4.get(i8)).f6123b;
                int i10 = c0091p2.f2272v;
                String str = c0091p2.f2263k;
                if (i10 > 0 || X.G.v(2, str) != null) {
                    iArr[i8] = 2;
                    i9++;
                } else if (X.G.v(1, str) != null) {
                    iArr[i8] = 1;
                    i7++;
                } else {
                    iArr[i8] = -1;
                }
                i8++;
                list5 = list2;
            }
            if (i9 > 0) {
                z6 = false;
                i6 = i9;
                z5 = true;
            } else if (i7 < size) {
                z5 = false;
                i6 = size - i7;
                z6 = true;
            } else {
                z5 = false;
                i6 = size;
                z6 = false;
            }
            Uri[] uriArr2 = new Uri[i6];
            C0091p[] c0091pArr = new C0091p[i6];
            int[] iArr2 = new int[i6];
            int i11 = 0;
            int i12 = 0;
            while (i11 < list4.size()) {
                if (z5) {
                    uriArr = uriArr2;
                    if (iArr[i11] == 2) {
                    }
                    i11++;
                    uriArr2 = uriArr;
                } else {
                    uriArr = uriArr2;
                }
                if (!z6 || iArr[i11] != 1) {
                    p035i0.n nVar = (p035i0.n) list4.get(i11);
                    uriArr[i12] = nVar.f6122a;
                    c0091pArr[i12] = nVar.f6123b;
                    iArr2[i12] = i11;
                    i12++;
                }
                i11++;
                uriArr2 = uriArr;
            }
            Uri[] uriArr3 = uriArr2;
            String str2 = c0091pArr[0].f2263k;
            int iU = X.G.u(2, str2);
            int iU2 = X.G.u(1, str2);
            boolean z8 = (iU2 == 1 || (iU2 == 0 && list3.isEmpty())) && iU <= 1 && iU2 + iU > 0;
            cVar = cVar3;
            list = list3;
            z4 = z7;
            r rVarE = e(SentryThread.JsonKeys.MAIN, (z5 || iU2 <= 0) ? 0 : 1, uriArr3, c0091pArr, oVar.f6130h, oVar.f6131i, map, j4);
            arrayList.add(rVarE);
            arrayList2.add(iArr2);
            if (z4 && z8) {
                ArrayList arrayList3 = new ArrayList();
                if (iU > 0) {
                    C0091p[] c0091pArr2 = new C0091p[i6];
                    int i13 = 0;
                    while (i13 < i6) {
                        C0091p c0091p3 = c0091pArr[i13];
                        String strV = X.G.v(2, c0091p3.f2263k);
                        String strD = U.G.d(strV);
                        C0090o c0090o = new C0090o();
                        c0090o.f2220a = c0091p3.f2255a;
                        c0090o.f2221b = c0091p3.f2256b;
                        c0090o.f2222c = I.j(c0091p3.f2257c);
                        c0090o.f2229l = U.G.n(c0091p3.f2265m);
                        c0090o.f2230m = U.G.n(strD);
                        c0090o.f2227j = strV;
                        c0090o.f2228k = c0091p3.f2264l;
                        c0090o.f2225h = c0091p3.f2260h;
                        c0090o.f2226i = c0091p3.f2261i;
                        c0090o.f2236t = c0091p3.u;
                        c0090o.u = c0091p3.f2272v;
                        c0090o.x = c0091p3.y;
                        c0090o.f2223e = c0091p3.f2258e;
                        c0090o.f2224f = c0091p3.f2259f;
                        c0091pArr2[i13] = new C0091p(c0090o);
                        i13++;
                        c0091pArr = c0091pArr;
                    }
                    C0091p[] c0091pArr3 = c0091pArr;
                    arrayList3.add(new U(SentryThread.JsonKeys.MAIN, c0091pArr2));
                    if (iU2 > 0 && (c0091p != null || list.isEmpty())) {
                        arrayList3.add(new U("main:audio", f(c0091pArr3[0], c0091p, false)));
                    }
                    List list6 = oVar.f6131i;
                    if (list6 != null) {
                        for (int i14 = 0; i14 < list6.size(); i14++) {
                            arrayList3.add(new U(j.i(i14, "main:cc:"), cVar.b((C0091p) list6.get(i14))));
                        }
                    }
                } else {
                    C0091p[] c0091pArr4 = new C0091p[i6];
                    for (int i15 = 0; i15 < i6; i15++) {
                        c0091pArr4[i15] = f(c0091pArr[i15], c0091p, true);
                    }
                    arrayList3.add(new U(SentryThread.JsonKeys.MAIN, c0091pArr4));
                }
                C0090o c0090o2 = new C0090o();
                c0090o2.f2220a = "ID3";
                c0090o2.f2230m = U.G.n("application/id3");
                U u = new U("main:id3", new C0091p(c0090o2));
                arrayList3.add(u);
                rVarE.H((U[]) arrayList3.toArray(new U[0]), arrayList3.indexOf(u));
            } else {
                cVar = cVar;
            }
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        ArrayList arrayList5 = new ArrayList(list.size());
        ArrayList arrayList6 = new ArrayList(list.size());
        HashSet hashSet3 = new HashSet();
        int i16 = 0;
        while (i16 < list.size()) {
            List list7 = list;
            String str3 = ((p035i0.m) list7.get(i16)).f6121c;
            if (hashSet3.add(str3)) {
                arrayList4.clear();
                arrayList5.clear();
                arrayList6.clear();
                boolean z9 = true;
                for (int i17 = 0; i17 < list7.size(); i17++) {
                    if (str3.equals(((p035i0.m) list7.get(i17)).f6121c)) {
                        p035i0.m mVar = (p035i0.m) list7.get(i17);
                        arrayList6.add(Integer.valueOf(i17));
                        Uri uri = mVar.f6119a;
                        C0091p c0091p4 = mVar.f6120b;
                        arrayList4.add(uri);
                        arrayList5.add(c0091p4);
                        z9 &= X.G.u(1, c0091p4.f2263k) == 1;
                    }
                }
                String strConcat = "audio:".concat(str3);
                String str4 = X.G.f2730a;
                list = list7;
                hashSet2 = hashSet3;
                i5 = i16;
                r rVarE2 = e(strConcat, 1, (Uri[]) arrayList4.toArray(new Uri[0]), (C0091p[]) arrayList5.toArray(new C0091p[0]), null, Collections.EMPTY_LIST, map, j4);
                arrayList2.add(p095w1.g.o(arrayList6));
                arrayList.add(rVarE2);
                if (z4 && z9) {
                    rVarE2.H(new U[]{new U(strConcat, (C0091p[]) arrayList5.toArray(new C0091p[0]))}, new int[0]);
                }
            } else {
                hashSet2 = hashSet3;
                i5 = i16;
                list = list7;
            }
            i16 = i5 + 1;
            hashSet3 = hashSet2;
        }
        this.f5838F = arrayList.size();
        ArrayList arrayList7 = new ArrayList(list2.size());
        ArrayList arrayList8 = new ArrayList(list2.size());
        ArrayList arrayList9 = new ArrayList(list2.size());
        HashSet hashSet4 = new HashSet();
        int i18 = 0;
        while (i18 < list2.size()) {
            list2 = list2;
            String str5 = ((p035i0.m) list2.get(i18)).f6121c;
            if (hashSet4.add(str5)) {
                arrayList7.clear();
                arrayList8.clear();
                arrayList9.clear();
                for (int i19 = 0; i19 < list2.size(); i19++) {
                    if (str5.equals(((p035i0.m) list2.get(i19)).f6121c)) {
                        p035i0.m mVar2 = (p035i0.m) list2.get(i19);
                        arrayList9.add(Integer.valueOf(i19));
                        arrayList7.add(mVar2.f6119a);
                        arrayList8.add(mVar2.f6120b);
                    }
                }
                String strConcat2 = "subtitle:".concat(str5);
                C0091p[] c0091pArr5 = (C0091p[]) arrayList8.toArray(new C0091p[0]);
                String str6 = X.G.f2730a;
                Uri[] uriArr4 = (Uri[]) arrayList7.toArray(new Uri[0]);
                G g = I.f8912l;
                hashSet = hashSet4;
                i4 = i18;
                r rVarE3 = e(strConcat2, 3, uriArr4, c0091pArr5, null, a0.f8942o, map, j4);
                arrayList2.add(p095w1.g.o(arrayList9));
                arrayList.add(rVarE3);
                int length = c0091pArr5.length;
                C0091p[] c0091pArr6 = new C0091p[length];
                for (int i20 = 0; i20 < length; i20++) {
                    c0091pArr6[i20] = cVar.b(c0091pArr5[i20]);
                }
                rVarE3.H(new U[]{new U(strConcat2, c0091pArr6)}, new int[0]);
            } else {
                hashSet = hashSet4;
                i4 = i18;
            }
            i18 = i4 + 1;
            hashSet4 = hashSet;
        }
        this.f5836D = (r[]) arrayList.toArray(new r[0]);
        this.f5834B = this.f5836D.length;
        for (int i21 = 0; i21 < this.f5838F; i21++) {
            this.f5836D[i21].n.f5801l = true;
        }
        for (r rVar : this.f5836D) {
            if (!rVar.f5886N) {
                O o4 = new O();
                o4.f4083a = rVar.f5898Z;
                rVar.s(new P(o4));
            }
        }
        this.f5837E = this.f5836D;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x027f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0287  */
    /* JADX WARN: Code duplicated, block: B:124:0x028b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0291  */
    /* JADX WARN: Code duplicated, block: B:156:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:195:0x028d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0199  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3, types: [int] */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // p072r0.InterfaceC0338z
    public final long n(p086u0.r[] rVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j4) throws Throwable {
        IdentityHashMap identityHashMap;
        Object[] objArr;
        int[] iArr;
        boolean z4;
        j jVar;
        int i4;
        int i5;
        Object[] objArr2;
        int i6;
        int[] iArr2;
        r[] rVarArr2;
        r rVar;
        boolean z5;
        boolean z6;
        Object[] objArr3;
        int i7;
        int i8;
        Object[] objArr4;
        Object[] objArr5;
        int i9;
        ?? r30;
        int[] iArr3 = new int[rVarArr.length];
        int[] iArr4 = new int[rVarArr.length];
        int i10 = 0;
        while (true) {
            int length = rVarArr.length;
            identityHashMap = this.f5848t;
            if (i10 >= length) {
                break;
            }
            c0 c0Var = c0VarArr[i10];
            iArr3[i10] = c0Var == null ? -1 : ((Integer) identityHashMap.get(c0Var)).intValue();
            iArr4[i10] = -1;
            p086u0.r rVar2 = rVarArr[i10];
            if (rVar2 != null) {
                U uJ = rVar2.j();
                int i11 = 0;
                while (true) {
                    r[] rVarArr3 = this.f5836D;
                    if (i11 >= rVarArr3.length) {
                        break;
                    }
                    r rVar3 = rVarArr3[i11];
                    rVar3.k();
                    if (rVar3.f5891S.b(uJ) != -1) {
                        iArr4[i10] = i11;
                        break;
                    }
                    i11++;
                }
            }
            i10++;
        }
        identityHashMap.clear();
        int length2 = rVarArr.length;
        int length3 = rVarArr.length;
        c0[] c0VarArr2 = new c0[length3];
        int length4 = rVarArr.length;
        p086u0.r[] rVarArr4 = new p086u0.r[length4];
        boolean z7 = false;
        r[] rVarArr5 = new r[this.f5836D.length];
        int i12 = length3;
        int i13 = 0;
        int i14 = 0;
        boolean z8 = false;
        Object[] objArr6 = new c0[length2];
        Object[] objArr7 = c0VarArr2;
        while (i13 < this.f5836D.length) {
            int i15 = length2;
            ?? r7 = z7;
            Object[] objArr8 = objArr6;
            while (true) {
                objArr = objArr8;
                if (r7 >= rVarArr.length) {
                    break;
                }
                objArr7[r7] = iArr3[r7] == i13 ? c0VarArr[r7] : null;
                rVarArr4[r7] = iArr4[r7] == i13 ? rVarArr[r7] : null;
                objArr8 = objArr;
                r7++;
            }
            r rVar4 = this.f5836D[i13];
            v0.n nVar = rVar4.f5915t;
            int i16 = i13;
            j jVar2 = rVar4.n;
            Uri[] uriArr = jVar2.f5795e;
            c cVar = jVar2.g;
            ArrayList arrayList = rVar4.x;
            rVar4.k();
            int i17 = rVar4.f5887O;
            Object[] objArr9 = objArr7;
            ?? r8 = z7;
            while (r8 < length4) {
                n nVar2 = (n) objArr9[r8];
                if (nVar2 == null || (rVarArr4[r8] != null && zArr[r8])) {
                    r30 = r8;
                } else {
                    r30 = r8;
                    rVar4.f5887O--;
                    if (nVar2.f5863m != -1) {
                        r rVar5 = nVar2.f5862l;
                        int i18 = nVar2.f5861k;
                        rVar5.k();
                        rVar5.f5893U.getClass();
                        int i19 = rVar5.f5893U[i18];
                        a.u(rVar5.f5896X[i19]);
                        rVar5.f5896X[i19] = z7;
                        nVar2.f5863m = -1;
                    }
                    objArr9[r30 == true ? 1 : 0] = null;
                }
                rVarArr4 = rVarArr4;
                r8 = r30 + 1;
            }
            p086u0.r[] rVarArr6 = rVarArr4;
            boolean z9 = true;
            if (z8) {
                iArr = iArr3;
                z4 = true;
            } else {
                if (rVar4.f5901c0) {
                    if (i17 != 0) {
                        iArr = iArr3;
                    }
                    iArr = iArr3;
                    z4 = true;
                } else {
                    iArr = iArr3;
                    if (j4 != rVar4.f5898Z) {
                        z4 = true;
                    }
                }
                z4 = z7;
            }
            p086u0.r rVar6 = jVar2.f5806r;
            boolean z10 = z4;
            p086u0.r rVar7 = rVar6;
            ?? r9 = z7;
            while (r9 < length4) {
                ?? r31 = r9;
                p086u0.r rVar8 = rVarArr6[r31 == true ? 1 : 0];
                if (rVar8 == null) {
                    i9 = length4;
                } else {
                    i9 = length4;
                    boolean z11 = z10;
                    int iB = rVar4.f5891S.b(rVar8.j());
                    if (iB == rVar4.f5894V) {
                        p035i0.b bVar = (p035i0.b) cVar.n.get(uriArr[jVar2.f5806r.i()]);
                        if (bVar != null) {
                            bVar.u = z7;
                        }
                        jVar2.f5806r = rVar8;
                        rVar7 = rVar8;
                    }
                    if (objArr9[r31 == true ? 1 : 0] == null) {
                        rVar4.f5887O++;
                        n nVar3 = new n(rVar4, iB);
                        objArr9[r31 == true ? 1 : 0] = nVar3;
                        zArr2[r31 == true ? 1 : 0] = z9;
                        if (rVar4.f5893U != null) {
                            nVar3.b();
                            if (z11) {
                                z10 = z11;
                            } else {
                                q qVar = rVar4.f5879F[rVar4.f5893U[iB]];
                                z10 = (qVar.t() == 0 || qVar.G(j4, z9)) ? false : true;
                            }
                        } else {
                            z10 = z11;
                        }
                    } else {
                        z10 = z11;
                    }
                }
                length4 = i9;
                z7 = false;
                z9 = true;
                r9 = (r31 == true ? 1 : 0) + 1;
            }
            int i20 = length4;
            boolean z12 = z10;
            if (rVar4.f5887O == 0) {
                p035i0.b bVar2 = (p035i0.b) cVar.n.get(uriArr[jVar2.f5806r.i()]);
                if (bVar2 != null) {
                    bVar2.u = false;
                }
                jVar2.n = null;
                rVar4.f5889Q = null;
                rVar4.f5900b0 = true;
                arrayList.clear();
                if (nVar.d()) {
                    if (rVar4.f5885M) {
                        for (q qVar2 : rVar4.f5879F) {
                            qVar2.k();
                        }
                    }
                    nVar.b();
                } else {
                    rVar4.I();
                }
                jVar = jVar2;
                i7 = i12;
                i5 = i15;
                objArr3 = objArr;
                i6 = i16;
                z6 = z12;
                iArr2 = iArr4;
                rVarArr2 = rVarArr5;
                rVar = rVar4;
            } else {
                boolean z13 = true;
                if (arrayList.isEmpty() || Objects.equals(rVar7, rVar6)) {
                    jVar = jVar2;
                    i4 = i12;
                    i5 = i15;
                    objArr2 = objArr;
                    i6 = i16;
                    iArr2 = iArr4;
                    rVarArr2 = rVarArr5;
                    rVar = rVar4;
                } else {
                    if (rVar4.f5901c0) {
                        jVar = jVar2;
                        i4 = i12;
                        i5 = i15;
                        objArr4 = objArr;
                        i6 = i16;
                        iArr2 = iArr4;
                        rVarArr2 = rVarArr5;
                        rVar = rVar4;
                    } else {
                        long j5 = j4 < 0 ? -j4 : 0L;
                        k kVarC = rVar4.C();
                        long j6 = j5;
                        p077s0.n[] nVarArrA = jVar2.a(kVarC, j4);
                        jVar = jVar2;
                        List list = rVar4.y;
                        i4 = i12;
                        i5 = i15;
                        Object[] objArr10 = objArr;
                        i6 = i16;
                        iArr2 = iArr4;
                        rVarArr2 = rVarArr5;
                        rVar = rVar4;
                        p086u0.r rVar9 = rVar7;
                        rVar9.b(j4, j6, -9223372036854775807L, list, nVarArrA);
                        if (rVar9.i() != jVar.f5797h.a(kVarC.n)) {
                            z13 = true;
                            objArr4 = objArr10;
                        } else {
                            z13 = true;
                            objArr2 = objArr10;
                        }
                    }
                    rVar.f5900b0 = z13;
                    z5 = z13;
                    z6 = z5;
                    objArr3 = objArr4;
                    if (z6) {
                        rVar.J(j4, z5);
                        i7 = i4;
                        i8 = 0;
                        while (i8 < i7) {
                            if (objArr9[i8] != null) {
                                zArr2[i8] = z13;
                            }
                            i8++;
                            z13 = true;
                        }
                    } else {
                        i7 = i4;
                    }
                }
                z5 = z8;
                z6 = z12;
                objArr3 = objArr2;
                if (z6) {
                    rVar.J(j4, z5);
                    i7 = i4;
                    i8 = 0;
                    while (i8 < i7) {
                        if (objArr9[i8] != null) {
                            zArr2[i8] = z13;
                        }
                        i8++;
                        z13 = true;
                    }
                } else {
                    i7 = i4;
                }
            }
            ArrayList arrayList2 = rVar.f5876C;
            arrayList2.clear();
            for (int i21 = 0; i21 < i7; i21++) {
                Object obj = objArr9[i21];
                if (obj != null) {
                    arrayList2.add((n) obj);
                }
            }
            rVar.f5901c0 = true;
            int i22 = 0;
            boolean z14 = false;
            Object[] objArr11 = objArr3;
            while (i22 < rVarArr.length) {
                Object obj2 = objArr9[i22];
                int i23 = i6;
                if (iArr2[i22] == i23) {
                    obj2.getClass();
                    objArr5 = objArr11;
                    objArr5[i22] = obj2;
                    identityHashMap.put(obj2, Integer.valueOf(i23));
                    z14 = true;
                } else {
                    objArr5 = objArr11;
                    if (iArr[i22] == i23) {
                        a.u(obj2 == null);
                    }
                }
                i22++;
                objArr11 = objArr5;
                i6 = i23;
            }
            Object[] objArr12 = objArr11;
            int i24 = i6;
            int i25 = i14;
            if (z14) {
                rVarArr2[i25] = rVar;
                i14 = i25 + 1;
                if (i25 == 0) {
                    jVar.f5801l = true;
                    if (z6) {
                        ((SparseArray) this.u.f5707l).clear();
                        z8 = true;
                    } else {
                        r[] rVarArr7 = this.f5837E;
                        if (rVarArr7.length == 0 || rVar != rVarArr7[0]) {
                            ((SparseArray) this.u.f5707l).clear();
                            z8 = true;
                        }
                    }
                } else {
                    jVar.f5801l = i24 < this.f5838F;
                }
            }
            i13 = i24 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            rVarArr5 = rVarArr2;
            objArr7 = objArr9;
            rVarArr4 = rVarArr6;
            length2 = i5;
            z7 = false;
            i12 = i7;
            objArr6 = objArr12;
            length4 = i20;
        }
        boolean z15 = z7;
        System.arraycopy(objArr6, z15 ? 1 : 0, c0VarArr, z15 ? 1 : 0, length2);
        r[] rVarArr8 = (r[]) X.G.O(i14, rVarArr5);
        this.f5837E = rVarArr8;
        a0 a0VarK = I.k(rVarArr8);
        AbstractList abstractListU = r.u(a0VarK, new d(19));
        this.f5849v.getClass();
        this.f5839G = new C0327n(a0VarK, abstractListU);
        return j4;
    }

    @Override // p072r0.e0
    public final long q() {
        return this.f5839G.q();
    }

    @Override // p072r0.InterfaceC0338z
    public final void r() throws IOException {
        for (r rVar : this.f5836D) {
            rVar.G();
            if (rVar.f5902d0 && !rVar.f5886N) {
                throw H.a(null, "Loading finished before preparation is complete.");
            }
        }
    }

    @Override // p072r0.e0
    public final boolean s(P p2) {
        if (this.f5835C != null) {
            return this.f5839G.s(p2);
        }
        for (r rVar : this.f5836D) {
            if (!rVar.f5886N) {
                O o4 = new O();
                o4.f4083a = rVar.f5898Z;
                rVar.s(new P(o4));
            }
        }
        return false;
    }

    @Override // p072r0.InterfaceC0338z
    public final long t(long j4) throws Throwable {
        r[] rVarArr = this.f5837E;
        if (rVarArr.length > 0) {
            boolean zJ = rVarArr[0].J(j4, false);
            int i4 = 1;
            while (true) {
                r[] rVarArr2 = this.f5837E;
                if (i4 >= rVarArr2.length) {
                    break;
                }
                rVarArr2[i4].J(j4, zJ);
                i4++;
            }
            if (zJ) {
                ((SparseArray) this.u.f5707l).clear();
            }
        }
        return j4;
    }

    @Override // p072r0.InterfaceC0338z
    public final void v(long j4) {
        for (r rVar : this.f5837E) {
            if (rVar.f5885M && !rVar.E()) {
                int length = rVar.f5879F.length;
                for (int i4 = 0; i4 < length; i4++) {
                    rVar.f5879F[i4].j(j4, rVar.f5896X[i4]);
                }
            }
        }
    }

    @Override // p072r0.e0
    public final void x(long j4) {
        this.f5839G.x(j4);
    }
}
