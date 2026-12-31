package p020e0;

import A2.j;
import U.C0088m;
import U.C0090o;
import U.C0091p;
import U.U;
import Z.z;
import android.util.Pair;
import android.util.SparseArray;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p006b0.P;
import p006b0.o0;
import p011c0.d;
import p011c0.k;
import p011c0.m;
import p024f0.a;
import p024f0.c;
import p024f0.f;
import p027g0.e;
import p027g0.i;
import p053n0.K;
import p072r0.C0327n;
import p072r0.C0330q;
import p072r0.InterfaceC0337y;
import p072r0.InterfaceC0338z;
import p072r0.b0;
import p072r0.c0;
import p072r0.d0;
import p072r0.e0;
import p072r0.k0;
import p077s0.h;
import p091v2.G;
import p091v2.I;
import p091v2.a0;
import p091v2.r;
import p095w1.g;
import v0.o;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0338z, d0, h {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final Pattern f5028J = Pattern.compile("CC([1-4])=(.+)");

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final Pattern f5029K = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public InterfaceC0337y f5030A;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public C0327n f5033D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public c f5034E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f5035F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public List f5036G;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f5038I;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f5040l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final z f5041m;
    public final i n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final K f5042o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final B2.b f5043p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f5044q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final o f5045r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C1.i f5046s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final k0 f5047t;
    public final a[] u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final p054n1.k f5048v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final p f5049w;
    public final e y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final e f5050z;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f5037H = true;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public p077s0.i[] f5031B = new p077s0.i[0];

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public m[] f5032C = new m[0];
    public final IdentityHashMap x = new IdentityHashMap();

    public b(int i4, c cVar, B2.b bVar, int i5, k kVar, z zVar, i iVar, e eVar, K k4, e eVar2, long j4, o oVar, C1.i iVar2, p054n1.k kVar2, d dVar, m mVar) {
        int i6;
        int i7;
        int[][] iArr;
        boolean[] zArr;
        C0091p[][] c0091pArr;
        C0091p[] c0091pArrH;
        f fVarD;
        Integer num;
        this.f5039k = i4;
        this.f5034E = cVar;
        this.f5043p = bVar;
        this.f5035F = i5;
        this.f5040l = kVar;
        this.f5041m = zVar;
        this.n = iVar;
        this.f5050z = eVar;
        this.f5042o = k4;
        this.y = eVar2;
        this.f5044q = j4;
        this.f5045r = oVar;
        this.f5046s = iVar2;
        this.f5048v = kVar2;
        boolean z4 = true;
        this.f5049w = new p(cVar, dVar, iVar2);
        int i8 = 0;
        kVar2.getClass();
        G g = I.f8912l;
        a0 a0Var = a0.f8942o;
        this.f5033D = new C0327n(a0Var, a0Var);
        p024f0.h hVarB = cVar.b(i5);
        List list = hVarB.d;
        this.f5036G = list;
        List list2 = hVarB.f5282c;
        int size = list2.size();
        HashMap map = new HashMap(r.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i9 = 0; i9 < size; i9++) {
            map.put(Long.valueOf(((a) list2.get(i9)).f5245a), Integer.valueOf(i9));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i9));
            arrayList.add(arrayList2);
            sparseArray.put(i9, arrayList2);
        }
        int i10 = 0;
        while (i10 < size) {
            a aVar = (a) list2.get(i10);
            List list3 = aVar.f5248e;
            List list4 = aVar.f5249f;
            boolean z5 = z4;
            f fVarD2 = d("http://dashif.org/guidelines/trickmode", list3);
            fVarD2 = fVarD2 == null ? d("http://dashif.org/guidelines/trickmode", list4) : fVarD2;
            int iIntValue = (fVarD2 == null || (num = (Integer) map.get(Long.valueOf(Long.parseLong(fVarD2.f5275b)))) == null || !a(aVar, (a) list2.get(num.intValue()))) ? i10 : num.intValue();
            if (iIntValue == i10 && (fVarD = d("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = fVarD.f5275b;
                String str2 = X.G.f2730a;
                String[] strArrSplit = str.split(",", -1);
                int length = strArrSplit.length;
                for (int i11 = i8; i11 < length; i11++) {
                    Integer num2 = (Integer) map.get(Long.valueOf(Long.parseLong(strArrSplit[i11])));
                    if (num2 != null && a(aVar, (a) list2.get(num2.intValue()))) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i10) {
                List list5 = (List) sparseArray.get(i10);
                List list6 = (List) sparseArray.get(iIntValue);
                list6.addAll(list5);
                sparseArray.put(i10, list6);
                arrayList.remove(list5);
            }
            i10++;
            z4 = z5;
            i8 = 0;
        }
        boolean z6 = z4;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i12 = 0; i12 < size2; i12++) {
            int[] iArrO = g.o((Collection) arrayList.get(i12));
            iArr2[i12] = iArrO;
            Arrays.sort(iArrO);
        }
        boolean[] zArr2 = new boolean[size2];
        C0091p[][] c0091pArr2 = new C0091p[size2][];
        int i13 = 0;
        int i14 = 0;
        while (i13 < size2) {
            int[] iArr3 = iArr2[i13];
            int length2 = iArr3.length;
            int i15 = 0;
            while (true) {
                if (i15 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((a) list2.get(iArr3[i15])).f5247c;
                iArr = iArr2;
                for (int i16 = 0; i16 < list7.size(); i16++) {
                    if (!((p024f0.m) list7.get(i16)).n.isEmpty()) {
                        zArr2[i13] = z6;
                        i14++;
                        break;
                    }
                }
                i15++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i13];
            int length3 = iArr4.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length3) {
                    zArr = zArr2;
                    c0091pArr = c0091pArr2;
                    c0091pArrH = new C0091p[0];
                    break;
                }
                int i18 = iArr4[i17];
                a aVar2 = (a) list2.get(i18);
                List list8 = ((a) list2.get(i18)).d;
                int[] iArr5 = iArr4;
                int i19 = 0;
                while (i19 < list8.size()) {
                    f fVar = (f) list8.get(i19);
                    zArr = zArr2;
                    c0091pArr = c0091pArr2;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(fVar.f5274a)) {
                        C0090o c0090o = new C0090o();
                        c0090o.f2230m = U.G.n("application/cea-608");
                        c0090o.f2220a = aVar2.f5245a + ":cea608";
                        c0091pArrH = h(fVar, f5028J, new C0091p(c0090o));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(fVar.f5274a)) {
                        C0090o c0090o2 = new C0090o();
                        c0090o2.f2230m = U.G.n("application/cea-708");
                        c0090o2.f2220a = aVar2.f5245a + ":cea708";
                        c0091pArrH = h(fVar, f5029K, new C0091p(c0090o2));
                        break;
                    }
                    i19++;
                    c0091pArr2 = c0091pArr;
                    zArr2 = zArr;
                }
                i17++;
                iArr4 = iArr5;
            }
            c0091pArr[i13] = c0091pArrH;
            if (c0091pArrH.length != 0) {
                i14++;
            }
            i13++;
            c0091pArr2 = c0091pArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        C0091p[][] c0091pArr3 = c0091pArr2;
        int size3 = list.size() + i14 + size2;
        U[] uArr = new U[size3];
        a[] aVarArr = new a[size3];
        int i20 = 0;
        int i21 = 0;
        while (i20 < size2) {
            int[] iArr7 = iArr6[i20];
            ArrayList arrayList3 = new ArrayList();
            for (int i22 : iArr7) {
                arrayList3.addAll(((a) list2.get(i22)).f5247c);
            }
            int size4 = arrayList3.size();
            C0091p[] c0091pArr4 = new C0091p[size4];
            int i23 = 0;
            while (i23 < size4) {
                int i24 = size2;
                C0091p c0091p = ((p024f0.m) arrayList3.get(i23)).f5293k;
                int i25 = i21;
                C0090o c0090oA = c0091p.a();
                c0090oA.f2219N = iVar.c(c0091p);
                c0091pArr4[i23] = new C0091p(c0090oA);
                i23++;
                size2 = i24;
                i21 = i25;
            }
            int i26 = size2;
            int i27 = i21;
            a aVar3 = (a) list2.get(iArr7[0]);
            long j5 = aVar3.f5245a;
            String string = j5 != -1 ? Long.toString(j5) : j.i(i20, "unset:");
            int i28 = i27 + 1;
            if (zArr3[i20]) {
                i6 = i27 + 2;
            } else {
                i6 = i28;
                i28 = -1;
            }
            if (c0091pArr3[i20].length != 0) {
                i7 = i6 + 1;
            } else {
                i7 = i6;
                i6 = -1;
            }
            g(kVar, c0091pArr4);
            List list9 = list2;
            uArr[i27] = new U(string, c0091pArr4);
            int i29 = aVar3.f5246b;
            G g5 = I.f8912l;
            a0 a0Var2 = a0.f8942o;
            a aVar4 = new a(i29, 0, iArr7, i27, i28, i6, -1, a0Var2);
            int i30 = i27;
            aVarArr[i30] = aVar4;
            int i31 = -1;
            if (i28 != -1) {
                String strC = p066q.a.c(string, ":emsg");
                C0090o c0090o3 = new C0090o();
                c0090o3.f2220a = strC;
                c0090o3.f2230m = U.G.n("application/x-emsg");
                uArr[i28] = new U(strC, new C0091p(c0090o3));
                a aVar5 = new a(5, 1, iArr7, i30, -1, -1, -1, a0Var2);
                i30 = i30;
                aVarArr[i28] = aVar5;
                i31 = -1;
            }
            if (i6 != i31) {
                String strC2 = p066q.a.c(string, ":cc");
                aVarArr[i6] = new a(3, 1, iArr7, i30, -1, -1, -1, I.k(c0091pArr3[i20]));
                g(kVar, c0091pArr3[i20]);
                uArr[i6] = new U(strC2, c0091pArr3[i20]);
            }
            i20++;
            size2 = i26;
            i21 = i7;
            list2 = list9;
        }
        int i32 = 0;
        while (i32 < list.size()) {
            p024f0.g gVar = (p024f0.g) list.get(i32);
            C0090o c0090o4 = new C0090o();
            c0090o4.f2220a = gVar.a();
            c0090o4.f2230m = U.G.n("application/x-emsg");
            uArr[i21] = new U(gVar.a() + ":" + i32, new C0091p(c0090o4));
            G g6 = I.f8912l;
            aVarArr[i21] = new a(5, 2, new int[0], -1, -1, -1, i32, a0.f8942o);
            i32++;
            i21++;
        }
        Pair pairCreate = Pair.create(new k0(uArr), aVarArr);
        this.f5047t = (k0) pairCreate.first;
        this.u = (a[]) pairCreate.second;
    }

    public static boolean a(a aVar, a aVar2) {
        int i4 = aVar.f5246b;
        List list = aVar.f5247c;
        int i5 = aVar2.f5246b;
        List list2 = aVar2.f5247c;
        if (i4 == i5) {
            if (list.isEmpty() || list2.isEmpty()) {
                return true;
            }
            C0091p c0091p = ((p024f0.m) list.get(0)).f5293k;
            C0091p c0091p2 = ((p024f0.m) list2.get(0)).f5293k;
            int i6 = c0091p.f2259f & (-16385);
            int i7 = c0091p2.f2259f & (-16385);
            if (Objects.equals(c0091p.d, c0091p2.d) && i6 == i7) {
                return true;
            }
        }
        return false;
    }

    public static f d(String str, List list) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            f fVar = (f) list.get(i4);
            if (str.equals(fVar.f5274a)) {
                return fVar;
            }
        }
        return null;
    }

    public static void g(k kVar, C0091p[] c0091pArr) {
        for (int i4 = 0; i4 < c0091pArr.length; i4++) {
            C0091p c0091p = c0091pArr[i4];
            C0088m c0088m = (C0088m) kVar.f4443m;
            if (c0088m.f2204a && ((L1.g) c0088m.f2205b).b(c0091p)) {
                C0090o c0090oA = c0091p.a();
                String str = c0091p.f2263k;
                c0090oA.f2230m = U.G.n("application/x-media3-cues");
                c0090oA.f2217K = ((L1.g) c0088m.f2205b).c(c0091p);
                StringBuilder sb = new StringBuilder();
                sb.append(c0091p.n);
                sb.append(str != null ? " ".concat(str) : "");
                c0090oA.f2227j = sb.toString();
                c0090oA.f2234r = Long.MAX_VALUE;
                c0091p = new C0091p(c0090oA);
            }
            c0091pArr[i4] = c0091p;
        }
    }

    public static C0091p[] h(f fVar, Pattern pattern, C0091p c0091p) {
        String str = fVar.f5275b;
        if (str == null) {
            return new C0091p[]{c0091p};
        }
        String str2 = X.G.f2730a;
        String[] strArrSplit = str.split(";", -1);
        C0091p[] c0091pArr = new C0091p[strArrSplit.length];
        for (int i4 = 0; i4 < strArrSplit.length; i4++) {
            Matcher matcher = pattern.matcher(strArrSplit[i4]);
            if (!matcher.matches()) {
                return new C0091p[]{c0091p};
            }
            int i5 = Integer.parseInt(matcher.group(1));
            C0090o c0090oA = c0091p.a();
            c0090oA.f2220a = c0091p.f2255a + ":" + i5;
            c0090oA.f2216J = i5;
            c0090oA.d = matcher.group(2);
            c0091pArr[i4] = new C0091p(c0090oA);
        }
        return c0091pArr;
    }

    @Override // p072r0.InterfaceC0338z
    public final long b(long j4, o0 o0Var) {
        for (p077s0.i iVar : this.f5031B) {
            if (iVar.f8448k == 2) {
                return iVar.f8451o.b(j4, o0Var);
            }
        }
        return j4;
    }

    @Override // p072r0.e0
    public final boolean c() {
        return this.f5033D.c();
    }

    public final int f(int[] iArr, int i4) {
        int i5 = iArr[i4];
        if (i5 != -1) {
            a[] aVarArr = this.u;
            int i6 = aVarArr[i5].f5025e;
            for (int i7 = 0; i7 < iArr.length; i7++) {
                int i8 = iArr[i7];
                if (i8 == i6 && aVarArr[i8].f5024c == 0) {
                    return i7;
                }
            }
        }
        return -1;
    }

    @Override // p072r0.e0
    public final long i() {
        return this.f5033D.i();
    }

    @Override // p072r0.InterfaceC0338z
    public final long j() {
        for (p077s0.i iVar : this.f5031B) {
            iVar.getClass();
            try {
                boolean z4 = iVar.f8446H;
                iVar.f8446H = false;
                if (z4) {
                    return this.f5038I;
                }
            } catch (Throwable th) {
                iVar.f8446H = false;
                throw th;
            }
        }
        return -9223372036854775807L;
    }

    @Override // p072r0.InterfaceC0338z
    public final k0 l() {
        return this.f5047t;
    }

    @Override // p072r0.InterfaceC0338z
    public final void m(InterfaceC0337y interfaceC0337y, long j4) {
        this.f5030A = interfaceC0337y;
        interfaceC0337y.e(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p072r0.InterfaceC0338z
    public final long n(p086u0.r[] rVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j4) throws Throwable {
        int i4;
        U u;
        boolean z4;
        int[] iArr;
        int[] iArr2;
        int i5;
        int i6;
        int i7;
        U uA;
        I i8;
        int i9;
        o oVar;
        boolean z5;
        p086u0.r[] rVarArr2 = rVarArr;
        int[] iArr3 = new int[rVarArr2.length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i4 = -1;
            if (i11 >= rVarArr2.length) {
                break;
            }
            p086u0.r rVar = rVarArr2[i11];
            if (rVar != null) {
                iArr3[i11] = this.f5047t.b(rVar.j());
            } else {
                iArr3[i11] = -1;
            }
            i11++;
        }
        int i12 = 0;
        while (true) {
            u = null;
            if (i12 >= rVarArr2.length) {
                break;
            }
            if (rVarArr2[i12] == null || !zArr[i12]) {
                c0 c0Var = c0VarArr[i12];
                if (c0Var instanceof p077s0.i) {
                    ((p077s0.i) c0Var).C(this);
                } else if (c0Var instanceof p077s0.g) {
                    p077s0.g gVar = (p077s0.g) c0Var;
                    p077s0.i iVar = gVar.f8438o;
                    boolean[] zArr3 = iVar.n;
                    int i13 = gVar.f8437m;
                    p000a.a.u(zArr3[i13]);
                    iVar.n[i13] = false;
                }
                c0VarArr[i12] = null;
            }
            i12++;
        }
        int i14 = 0;
        while (true) {
            z4 = true;
            if (i14 >= rVarArr2.length) {
                break;
            }
            c0 c0Var2 = c0VarArr[i14];
            if ((c0Var2 instanceof C0330q) || (c0Var2 instanceof p077s0.g)) {
                int iF = f(iArr3, i14);
                if (iF == -1) {
                    z5 = c0VarArr[i14] instanceof C0330q;
                } else {
                    c0 c0Var3 = c0VarArr[i14];
                    z5 = (c0Var3 instanceof p077s0.g) && ((p077s0.g) c0Var3).f8435k == c0VarArr[iF];
                }
                if (!z5) {
                    c0 c0Var4 = c0VarArr[i14];
                    if (c0Var4 instanceof p077s0.g) {
                        p077s0.g gVar2 = (p077s0.g) c0Var4;
                        p077s0.i iVar2 = gVar2.f8438o;
                        boolean[] zArr4 = iVar2.n;
                        int i15 = gVar2.f8437m;
                        p000a.a.u(zArr4[i15]);
                        iVar2.n[i15] = false;
                    }
                    c0VarArr[i14] = null;
                }
            }
            i14++;
        }
        int i16 = 0;
        while (i16 < rVarArr2.length) {
            p086u0.r rVar2 = rVarArr2[i16];
            if (rVar2 == null) {
                iArr2 = iArr3;
                i5 = i10;
                i6 = i16;
            } else {
                c0 c0Var5 = c0VarArr[i16];
                if (c0Var5 == null) {
                    zArr2[i16] = z4;
                    a aVar = this.u[iArr3[i16]];
                    int i17 = aVar.f5024c;
                    if (i17 == 0) {
                        int i18 = aVar.f5026f;
                        boolean z6 = i18 != i4 ? z4 ? 1 : 0 : i10;
                        if (z6 != 0) {
                            uA = this.f5047t.a(i18);
                            i7 = z4 ? 1 : 0;
                        } else {
                            i7 = i10;
                            uA = u;
                        }
                        int i19 = aVar.g;
                        if (i19 != i4) {
                            i8 = this.u[i19].f5027h;
                        } else {
                            G g = I.f8912l;
                            i8 = a0.f8942o;
                        }
                        int size = i8.size() + i7;
                        C0091p[] c0091pArr = new C0091p[size];
                        int[] iArr4 = new int[size];
                        if (z6 != 0) {
                            c0091pArr[i10] = uA.d[i10];
                            iArr4[i10] = 5;
                            i9 = z4 ? 1 : 0;
                        } else {
                            i9 = i10;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i20 = i10; i20 < i8.size(); i20++) {
                            C0091p c0091p = (C0091p) i8.get(i20);
                            c0091pArr[i9] = c0091p;
                            iArr4[i9] = 3;
                            arrayList.add(c0091p);
                            i9 += z4 ? 1 : 0;
                        }
                        if (!this.f5034E.d || z6 == 0) {
                            oVar = u;
                        } else {
                            p pVar = this.f5049w;
                            oVar = new o(pVar, pVar.f5126k);
                        }
                        k kVar = this.f5040l;
                        o oVar2 = this.f5045r;
                        c cVar = this.f5034E;
                        B2.b bVar = this.f5043p;
                        int i21 = this.f5035F;
                        int[] iArr5 = aVar.f5022a;
                        int i22 = aVar.f5023b;
                        long j5 = this.f5044q;
                        int[] iArr6 = iArr3;
                        z zVar = this.f5041m;
                        Z.h hVarB = ((Z.g) kVar.f4442l).b();
                        if (zVar != null) {
                            hVarB.r(zVar);
                        }
                        l lVar = new l((C0088m) kVar.f4443m, oVar2, cVar, bVar, i21, iArr5, rVar2, i22, hVarB, j5, kVar.f4441k, z6, arrayList, oVar);
                        Object obj = oVar;
                        iArr2 = iArr6;
                        u = null;
                        i6 = i16;
                        p077s0.i iVar3 = new p077s0.i(aVar.f5023b, iArr4, c0091pArr, lVar, this, this.f5046s, j4, this.n, this.f5050z, this.f5042o, this.y, this.f5037H, null);
                        synchronized (this) {
                            this.x.put(iVar3, obj);
                        }
                        c0VarArr[i6] = iVar3;
                    } else {
                        iArr2 = iArr3;
                        i6 = i16;
                        if (i17 == 2) {
                            i5 = 0;
                            c0VarArr[i6] = new m((p024f0.g) this.f5036G.get(aVar.d), rVar2.j().d[0], this.f5034E.d);
                        }
                    }
                    i5 = 0;
                } else {
                    iArr2 = iArr3;
                    i5 = i10;
                    i6 = i16;
                    if (c0Var5 instanceof p077s0.i) {
                        ((l) ((p077s0.i) c0Var5).f8451o).f5109j = rVar2;
                    }
                }
            }
            i16 = i6 + 1;
            rVarArr2 = rVarArr;
            i10 = i5;
            iArr3 = iArr2;
            i4 = -1;
            z4 = true;
        }
        int[] iArr7 = iArr3;
        boolean z7 = i10;
        int i23 = z7 ? 1 : 0;
        while (i23 < rVarArr.length) {
            if (c0VarArr[i23] != null || rVarArr[i23] == null) {
                iArr = iArr7;
            } else {
                iArr = iArr7;
                a aVar2 = this.u[iArr[i23]];
                if (aVar2.f5024c == 1) {
                    int iF2 = f(iArr, i23);
                    if (iF2 == -1) {
                        c0VarArr[i23] = new C0330q();
                    } else {
                        p077s0.i iVar4 = (p077s0.i) c0VarArr[iF2];
                        int i24 = aVar2.f5023b;
                        boolean[] zArr5 = iVar4.n;
                        b0[] b0VarArr = iVar4.x;
                        int i25 = z7 ? 1 : 0;
                        while (true) {
                            if (i25 >= b0VarArr.length) {
                                throw new IllegalStateException();
                            }
                            if (iVar4.f8449l[i25] == i24) {
                                p000a.a.u(!zArr5[i25]);
                                zArr5[i25] = true;
                                b0VarArr[i25].G(j4, true);
                                c0VarArr[i23] = new p077s0.g(iVar4, iVar4, b0VarArr[i25], i25);
                                break;
                            }
                            i25++;
                        }
                    }
                }
                i23++;
                iArr7 = iArr;
            }
            i23++;
            iArr7 = iArr;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length = c0VarArr.length;
        for (int i26 = z7 ? 1 : 0; i26 < length; i26++) {
            c0 c0Var6 = c0VarArr[i26];
            if (c0Var6 instanceof p077s0.i) {
                arrayList2.add((p077s0.i) c0Var6);
            } else if (c0Var6 instanceof m) {
                arrayList3.add((m) c0Var6);
            }
        }
        p077s0.i[] iVarArr = new p077s0.i[arrayList2.size()];
        this.f5031B = iVarArr;
        arrayList2.toArray(iVarArr);
        m[] mVarArr = new m[arrayList3.size()];
        this.f5032C = mVarArr;
        arrayList3.toArray(mVarArr);
        p054n1.k kVar2 = this.f5048v;
        AbstractList abstractListU = r.u(arrayList2, new d(13));
        kVar2.getClass();
        this.f5033D = new C0327n(arrayList2, abstractListU);
        if (this.f5037H) {
            this.f5037H = z7;
            this.f5038I = j4;
        }
        return j4;
    }

    @Override // p072r0.d0
    public final void p(e0 e0Var) {
        this.f5030A.p(this);
    }

    @Override // p072r0.e0
    public final long q() {
        return this.f5033D.q();
    }

    @Override // p072r0.InterfaceC0338z
    public final void r() {
        this.f5045r.a();
    }

    @Override // p072r0.e0
    public final boolean s(P p2) {
        return this.f5033D.s(p2);
    }

    @Override // p072r0.InterfaceC0338z
    public final long t(long j4) {
        for (p077s0.i iVar : this.f5031B) {
            iVar.D(j4);
        }
        for (m mVar : this.f5032C) {
            int iB = X.G.b(mVar.f5115m, j4, true);
            mVar.f5118q = iB;
            mVar.f5119r = (mVar.n && iB == mVar.f5115m.length) ? j4 : -9223372036854775807L;
        }
        return j4;
    }

    @Override // p072r0.InterfaceC0338z
    public final void v(long j4) {
        for (p077s0.i iVar : this.f5031B) {
            iVar.v(j4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008e  */
    @Override // p072r0.e0
    public final void x(long j4) {
        int i4;
        p077s0.i[] iVarArr = this.f5031B;
        int length = iVarArr.length;
        int i5 = 0;
        while (i5 < length) {
            p077s0.i iVar = iVarArr[i5];
            if (iVar.f8455s.d()) {
                i4 = i5;
            } else {
                long jD = this.f5034E.d(this.f5035F);
                b0 b0Var = iVar.f8458w;
                p000a.a.u(!iVar.f8455s.d());
                if (iVar.z() || jD == -9223372036854775807L || iVar.u.isEmpty()) {
                    i4 = i5;
                } else {
                    p077s0.a aVarU = iVar.u();
                    long j5 = aVarU.f8407v;
                    if (j5 == -9223372036854775807L) {
                        j5 = aVarU.f8433r;
                    }
                    if (j5 <= jD) {
                        i4 = i5;
                    } else {
                        long jQ = b0Var.q();
                        if (jQ <= jD) {
                            i4 = i5;
                        } else {
                            b0Var.l(Math.max(jD, b0Var.r() + 1));
                            b0[] b0VarArr = iVar.x;
                            int length2 = b0VarArr.length;
                            int i6 = 0;
                            while (i6 < length2) {
                                b0 b0Var2 = b0VarArr[i6];
                                b0Var2.l(Math.max(jD, b0Var2.r() + 1));
                                i6++;
                                i5 = i5;
                            }
                            i4 = i5;
                            iVar.f8453q.i(iVar.f8448k, jD, jQ);
                        }
                    }
                }
            }
            i5 = i4 + 1;
        }
        this.f5033D.x(j4);
    }
}
