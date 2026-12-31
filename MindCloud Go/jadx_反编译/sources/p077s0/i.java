package p077s0;

import T2.d;
import U.C0088m;
import U.C0091p;
import X.AbstractC0126a;
import X.G;
import Z.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p001a0.f;
import p006b0.P;
import p020e0.b;
import p020e0.o;
import p027g0.e;
import p053n0.K;
import p072r0.C0332t;
import p072r0.b0;
import p072r0.c0;
import p072r0.d0;
import p072r0.e0;
import p094w0.a;
import v0.k;
import v0.l;
import v0.n;

/* JADX INFO: loaded from: classes.dex */
public final class i implements c0, e0, v0.i, l {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public C0091p f8439A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public h f8440B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f8441C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f8442D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f8443E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public a f8444F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f8445G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f8446H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f8447I;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8448k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f8449l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0091p[] f8450m;
    public final boolean[] n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final j f8451o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f8452p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e f8453q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final K f8454r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final n f8455s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0088m f8456t;
    public final ArrayList u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final List f8457v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final b0 f8458w;
    public final b0[] x;
    public final p053n0.n y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public f f8459z;

    public i(int i4, int[] iArr, C0091p[] c0091pArr, j jVar, d0 d0Var, C1.i iVar, long j4, p027g0.i iVar2, e eVar, K k4, e eVar2, boolean z4, a aVar) {
        this.f8448k = i4;
        int i5 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f8449l = iArr;
        this.f8450m = c0091pArr == null ? new C0091p[0] : c0091pArr;
        this.f8451o = jVar;
        this.f8452p = d0Var;
        this.f8453q = eVar2;
        this.f8454r = k4;
        this.f8445G = z4;
        this.f8455s = aVar != null ? new n(aVar) : new n("ChunkSampleStream");
        this.f8456t = new C0088m();
        ArrayList arrayList = new ArrayList();
        this.u = arrayList;
        this.f8457v = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.x = new b0[length];
        this.n = new boolean[length];
        int i6 = length + 1;
        int[] iArr2 = new int[i6];
        b0[] b0VarArr = new b0[i6];
        iVar2.getClass();
        b0 b0Var = new b0(iVar, iVar2, eVar);
        this.f8458w = b0Var;
        iArr2[0] = i4;
        b0VarArr[0] = b0Var;
        while (i5 < length) {
            b0 b0Var2 = new b0(iVar, null, null);
            this.x[i5] = b0Var2;
            int i7 = i5 + 1;
            b0VarArr[i7] = b0Var2;
            iArr2[i7] = this.f8449l[i5];
            i5 = i7;
        }
        this.y = new p053n0.n(iArr2, b0VarArr);
        this.f8441C = j4;
        this.f8442D = j4;
    }

    public final void A() {
        int iB = B(this.f8458w.t(), this.f8443E - 1);
        while (true) {
            int i4 = this.f8443E;
            if (i4 > iB) {
                return;
            }
            this.f8443E = i4 + 1;
            a aVar = (a) this.u.get(i4);
            C0091p c0091p = aVar.n;
            if (!c0091p.equals(this.f8439A)) {
                this.f8453q.b(this.f8448k, c0091p, aVar.f8430o, aVar.f8431p, aVar.f8432q);
            }
            this.f8439A = c0091p;
        }
    }

    public final int B(int i4, int i5) {
        ArrayList arrayList;
        do {
            i5++;
            arrayList = this.u;
            if (i5 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((a) arrayList.get(i5)).c(0) <= i4);
        return i5 - 1;
    }

    public final void C(b bVar) {
        this.f8440B = bVar;
        b0 b0Var = this.f8458w;
        b0Var.k();
        p004a3.b bVar2 = b0Var.f8196h;
        if (bVar2 != null) {
            bVar2.w(b0Var.f8194e);
            b0Var.f8196h = null;
            b0Var.g = null;
        }
        for (b0 b0Var2 : this.x) {
            b0Var2.k();
            p004a3.b bVar3 = b0Var2.f8196h;
            if (bVar3 != null) {
                bVar3.w(b0Var2.f8194e);
                b0Var2.f8196h = null;
                b0Var2.g = null;
            }
        }
        this.f8455s.e(this);
    }

    public final void D(long j4) {
        ArrayList arrayList;
        a aVar;
        boolean zG;
        this.f8442D = j4;
        int i4 = 0;
        this.f8445G = false;
        if (z()) {
            this.f8441C = j4;
            return;
        }
        int i5 = 0;
        while (true) {
            arrayList = this.u;
            if (i5 < arrayList.size()) {
                aVar = (a) arrayList.get(i5);
                long j5 = aVar.f8432q;
                if (j5 == j4 && aVar.u == -9223372036854775807L) {
                    break;
                } else if (j5 <= j4) {
                    i5++;
                }
            }
            aVar = null;
            break;
        }
        b0 b0Var = this.f8458w;
        if (aVar != null) {
            zG = b0Var.F(aVar.c(0));
        } else {
            long jI = i();
            zG = b0Var.G(j4, jI == Long.MIN_VALUE || j4 < jI);
        }
        b0[] b0VarArr = this.x;
        if (zG) {
            this.f8443E = B(b0Var.t(), 0);
            int length = b0VarArr.length;
            while (i4 < length) {
                b0VarArr[i4].G(j4, true);
                i4++;
            }
            return;
        }
        this.f8441C = j4;
        this.f8447I = false;
        arrayList.clear();
        this.f8443E = 0;
        n nVar = this.f8455s;
        if (nVar.d()) {
            b0Var.k();
            int length2 = b0VarArr.length;
            while (i4 < length2) {
                b0VarArr[i4].k();
                i4++;
            }
            nVar.b();
            return;
        }
        nVar.f8881m = null;
        b0Var.E(false);
        for (b0 b0Var2 : b0VarArr) {
            b0Var2.E(false);
        }
    }

    @Override // p072r0.c0
    public final void a() throws IOException {
        n nVar = this.f8455s;
        nVar.a();
        this.f8458w.z();
        if (nVar.d()) {
            return;
        }
        this.f8451o.a();
    }

    @Override // p072r0.e0
    public final boolean c() {
        return this.f8455s.d();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, r0.d0] */
    @Override // v0.i
    public final h1.e d(k kVar, long j4, long j5, IOException iOException, int i4) {
        h1.e eVar;
        f fVar = (f) kVar;
        long j6 = fVar.f8434s.f3271l;
        boolean z4 = fVar instanceof a;
        ArrayList arrayList = this.u;
        int size = arrayList.size() - 1;
        boolean z5 = (j6 != 0 && z4 && y(size)) ? false : true;
        Z.k kVar2 = fVar.f8428l;
        y yVar = fVar.f8434s;
        boolean z6 = z5;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, j6);
        G.Z(fVar.f8432q);
        G.Z(fVar.f8433r);
        D.b bVar = new D.b(i4, 8, iOException);
        j jVar = this.f8451o;
        K k4 = this.f8454r;
        if (!jVar.e(fVar, z6, bVar, k4)) {
            eVar = null;
        } else if (z6) {
            if (z4) {
                p000a.a.u(p(size) == fVar);
                if (arrayList.isEmpty()) {
                    this.f8441C = this.f8442D;
                }
            }
            eVar = n.f8877o;
        } else {
            AbstractC0126a.s("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            eVar = null;
        }
        if (eVar == null) {
            k4.getClass();
            long jK = K.k(bVar);
            eVar = jK != -9223372036854775807L ? new h1.e(0, jK, false) : n.f8878p;
        }
        boolean zA = eVar.a();
        this.f8453q.f(c0332t, fVar.f8429m, this.f8448k, fVar.n, fVar.f8430o, fVar.f8431p, fVar.f8432q, fVar.f8433r, iOException, !zA);
        if (!zA) {
            this.f8459z = null;
            k4.getClass();
            this.f8452p.p(this);
        }
        return eVar;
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
        this.f8453q.h(c0332t, fVar.f8429m, this.f8448k, fVar.n, fVar.f8430o, fVar.f8431p, fVar.f8432q, fVar.f8433r, i4);
    }

    @Override // p072r0.c0
    public final int f(d dVar, f fVar, int i4) {
        if (z()) {
            return -3;
        }
        a aVar = this.f8444F;
        b0 b0Var = this.f8458w;
        if (aVar != null && aVar.c(0) <= b0Var.t()) {
            return -3;
        }
        A();
        return b0Var.C(dVar, fVar, i4, this.f8447I);
    }

    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Object, r0.d0] */
    @Override // v0.i
    public final void g(k kVar, long j4, long j5, boolean z4) {
        f fVar = (f) kVar;
        this.f8459z = null;
        this.f8444F = null;
        long j6 = fVar.f8427k;
        Z.k kVar2 = fVar.f8428l;
        y yVar = fVar.f8434s;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        this.f8454r.getClass();
        this.f8453q.c(c0332t, fVar.f8429m, this.f8448k, fVar.n, fVar.f8430o, fVar.f8431p, fVar.f8432q, fVar.f8433r);
        if (z4) {
            return;
        }
        if (z()) {
            this.f8458w.E(false);
            for (b0 b0Var : this.x) {
                b0Var.E(false);
            }
        } else if (fVar instanceof a) {
            ArrayList arrayList = this.u;
            p(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.f8441C = this.f8442D;
            }
        }
        this.f8452p.p(this);
    }

    @Override // v0.l
    public final void h() {
        this.f8458w.D();
        for (b0 b0Var : this.x) {
            b0Var.D();
        }
        this.f8451o.release();
        h hVar = this.f8440B;
        if (hVar != null) {
            b bVar = (b) hVar;
            synchronized (bVar) {
                o oVar = (o) bVar.x.remove(this);
                if (oVar != null) {
                    oVar.f5122a.D();
                }
            }
        }
    }

    @Override // p072r0.e0
    public final long i() {
        if (z()) {
            return this.f8441C;
        }
        if (this.f8447I) {
            return Long.MIN_VALUE;
        }
        return u().f8433r;
    }

    @Override // p072r0.c0
    public final boolean k() {
        return !z() && this.f8458w.x(this.f8447I);
    }

    @Override // p072r0.c0
    public final int o(long j4) {
        if (z()) {
            return 0;
        }
        boolean z4 = this.f8447I;
        b0 b0Var = this.f8458w;
        int iV = b0Var.v(j4, z4);
        a aVar = this.f8444F;
        if (aVar != null) {
            iV = Math.min(iV, aVar.c(0) - b0Var.t());
        }
        b0Var.H(iV);
        A();
        return iV;
    }

    public final a p(int i4) {
        ArrayList arrayList = this.u;
        a aVar = (a) arrayList.get(i4);
        G.R(arrayList, i4, arrayList.size());
        this.f8443E = Math.max(this.f8443E, arrayList.size());
        int i5 = 0;
        this.f8458w.n(aVar.c(0));
        while (true) {
            b0[] b0VarArr = this.x;
            if (i5 >= b0VarArr.length) {
                return aVar;
            }
            b0 b0Var = b0VarArr[i5];
            i5++;
            b0Var.n(aVar.c(i5));
        }
    }

    @Override // p072r0.e0
    public final long q() {
        if (this.f8447I) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.f8441C;
        }
        long jMax = this.f8442D;
        a aVarU = u();
        if (!aVarU.b()) {
            ArrayList arrayList = this.u;
            aVarU = arrayList.size() > 1 ? (a) arrayList.get(arrayList.size() - 2) : null;
        }
        if (aVarU != null) {
            jMax = Math.max(jMax, aVarU.f8433r);
        }
        return Math.max(jMax, this.f8458w.q());
    }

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
        long j4;
        List list;
        if (!this.f8447I) {
            n nVar = this.f8455s;
            if (!nVar.d() && !nVar.c()) {
                boolean z4 = z();
                if (z4) {
                    list = Collections.EMPTY_LIST;
                    j4 = this.f8441C;
                } else {
                    j4 = u().f8433r;
                    list = this.f8457v;
                }
                this.f8451o.f(p2, j4, list, this.f8456t);
                C0088m c0088m = this.f8456t;
                boolean z5 = c0088m.f2204a;
                f fVar = (f) c0088m.f2205b;
                c0088m.f2205b = null;
                c0088m.f2204a = false;
                if (z5) {
                    this.f8441C = -9223372036854775807L;
                    this.f8447I = true;
                    return true;
                }
                if (fVar != null) {
                    this.f8459z = fVar;
                    boolean z6 = fVar instanceof a;
                    p053n0.n nVar2 = this.y;
                    if (z6) {
                        a aVar = (a) fVar;
                        if (z4) {
                            long j5 = aVar.f8432q;
                            long j6 = this.f8441C;
                            if (j5 < j6) {
                                this.f8458w.f8207t = j6;
                                for (b0 b0Var : this.x) {
                                    b0Var.f8207t = this.f8441C;
                                }
                                if (this.f8445G) {
                                    C0091p c0091p = aVar.n;
                                    this.f8446H = !U.G.a(c0091p.n, c0091p.f2263k);
                                }
                            }
                            this.f8445G = false;
                            this.f8441C = -9223372036854775807L;
                        }
                        aVar.f8408w = nVar2;
                        b0[] b0VarArr = (b0[]) nVar2.f7455l;
                        int[] iArr = new int[b0VarArr.length];
                        for (int i4 = 0; i4 < b0VarArr.length; i4++) {
                            b0 b0Var2 = b0VarArr[i4];
                            iArr[i4] = b0Var2.f8204q + b0Var2.f8203p;
                        }
                        aVar.x = iArr;
                        this.u.add(aVar);
                    } else if (fVar instanceof l) {
                        ((l) fVar).u = nVar2;
                    }
                    nVar.f(fVar, this, this.f8454r.j(fVar.f8429m));
                    return true;
                }
            }
        }
        return false;
    }

    public final a u() {
        ArrayList arrayList = this.u;
        return (a) arrayList.get(arrayList.size() - 1);
    }

    public final void v(long j4) {
        long j5;
        if (z()) {
            return;
        }
        b0 b0Var = this.f8458w;
        int i4 = b0Var.f8204q;
        b0Var.j(j4, true);
        b0 b0Var2 = this.f8458w;
        int i5 = b0Var2.f8204q;
        if (i5 > i4) {
            synchronized (b0Var2) {
                j5 = b0Var2.f8203p == 0 ? Long.MIN_VALUE : b0Var2.n[b0Var2.f8205r];
            }
            int i6 = 0;
            while (true) {
                b0[] b0VarArr = this.x;
                if (i6 >= b0VarArr.length) {
                    break;
                }
                b0VarArr[i6].j(j5, this.n[i6]);
                i6++;
            }
        }
        int iMin = Math.min(B(i5, 0), this.f8443E);
        if (iMin > 0) {
            G.R(this.u, 0, iMin);
            this.f8443E -= iMin;
        }
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object, r0.d0] */
    @Override // v0.i
    public final void w(k kVar, long j4, long j5) {
        f fVar = (f) kVar;
        this.f8459z = null;
        this.f8451o.d(fVar);
        long j6 = fVar.f8427k;
        Z.k kVar2 = fVar.f8428l;
        y yVar = fVar.f8434s;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        this.f8454r.getClass();
        this.f8453q.e(c0332t, fVar.f8429m, this.f8448k, fVar.n, fVar.f8430o, fVar.f8431p, fVar.f8432q, fVar.f8433r);
        this.f8452p.p(this);
    }

    @Override // p072r0.e0
    public final void x(long j4) {
        n nVar = this.f8455s;
        if (nVar.c() || z()) {
            return;
        }
        boolean zD = nVar.d();
        List list = this.f8457v;
        j jVar = this.f8451o;
        ArrayList arrayList = this.u;
        if (zD) {
            f fVar = this.f8459z;
            fVar.getClass();
            boolean z4 = fVar instanceof a;
            if (!(z4 && y(arrayList.size() - 1)) && jVar.c(j4, fVar, list)) {
                nVar.b();
                if (z4) {
                    this.f8444F = (a) fVar;
                    return;
                }
                return;
            }
            return;
        }
        int iG = jVar.g(list, j4);
        if (iG < arrayList.size()) {
            p000a.a.u(!nVar.d());
            int size = arrayList.size();
            while (true) {
                if (iG >= size) {
                    iG = -1;
                    break;
                } else if (!y(iG)) {
                    break;
                } else {
                    iG++;
                }
            }
            if (iG == -1) {
                return;
            }
            long j5 = u().f8433r;
            a aVarP = p(iG);
            if (arrayList.isEmpty()) {
                this.f8441C = this.f8442D;
            }
            this.f8447I = false;
            this.f8453q.i(this.f8448k, aVarP.f8432q, j5);
        }
    }

    public final boolean y(int i4) {
        int iT;
        a aVar = (a) this.u.get(i4);
        if (this.f8458w.t() > aVar.c(0)) {
            return true;
        }
        int i5 = 0;
        do {
            b0[] b0VarArr = this.x;
            if (i5 >= b0VarArr.length) {
                return false;
            }
            iT = b0VarArr[i5].t();
            i5++;
        } while (iT <= aVar.c(i5));
        return true;
    }

    public final boolean z() {
        return this.f8441C != -9223372036854775807L;
    }
}
