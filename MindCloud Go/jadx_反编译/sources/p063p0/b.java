package p063p0;

import L1.g;
import U.C0090o;
import U.C0091p;
import U.U;
import Z.h;
import Z.z;
import java.util.AbstractList;
import java.util.ArrayList;
import p006b0.P;
import p006b0.o0;
import p011c0.d;
import p027g0.e;
import p027g0.i;
import p032h0.f;
import p053n0.K;
import p054n1.k;
import p067q0.c;
import p072r0.C0327n;
import p072r0.InterfaceC0337y;
import p072r0.InterfaceC0338z;
import p072r0.c0;
import p072r0.d0;
import p072r0.e0;
import p072r0.k0;
import p086u0.r;
import p091v2.G;
import p091v2.I;
import p091v2.a0;
import v0.o;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0338z, d0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f7808k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z f7809l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o f7810m;
    public final i n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f7811o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final K f7812p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e f7813q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C1.i f7814r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final k0 f7815s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final k f7816t;
    public InterfaceC0337y u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c f7817v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public p077s0.i[] f7818w;
    public C0327n x;

    public b(c cVar, f fVar, z zVar, k kVar, i iVar, e eVar, K k4, e eVar2, o oVar, C1.i iVar2) {
        this.f7817v = cVar;
        this.f7808k = fVar;
        this.f7809l = zVar;
        this.f7810m = oVar;
        this.n = iVar;
        this.f7811o = eVar;
        this.f7812p = k4;
        this.f7813q = eVar2;
        this.f7814r = iVar2;
        this.f7816t = kVar;
        U[] uArr = new U[cVar.f7994f.length];
        int i4 = 0;
        while (true) {
            p067q0.b[] bVarArr = cVar.f7994f;
            if (i4 >= bVarArr.length) {
                this.f7815s = new k0(uArr);
                this.f7818w = new p077s0.i[0];
                kVar.getClass();
                G g = I.f8912l;
                a0 a0Var = a0.f8942o;
                this.x = new C0327n(a0Var, a0Var);
                return;
            }
            C0091p[] c0091pArr = bVarArr[i4].f7984j;
            C0091p[] c0091pArr2 = new C0091p[c0091pArr.length];
            for (int i5 = 0; i5 < c0091pArr.length; i5++) {
                C0091p c0091p = c0091pArr[i5];
                C0090o c0090oA = c0091p.a();
                c0090oA.f2219N = iVar.c(c0091p);
                C0091p c0091p2 = new C0091p(c0090oA);
                if (fVar.f5785k && ((g) fVar.f5787m).b(c0091p2)) {
                    C0090o c0090oA2 = c0091p2.a();
                    c0090oA2.f2230m = U.G.n("application/x-media3-cues");
                    c0090oA2.f2217K = ((g) fVar.f5787m).c(c0091p2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(c0091p2.n);
                    String str = c0091p2.f2263k;
                    sb.append(str != null ? " ".concat(str) : "");
                    c0090oA2.f2227j = sb.toString();
                    c0090oA2.f2234r = Long.MAX_VALUE;
                    c0091p2 = new C0091p(c0090oA2);
                }
                c0091pArr2[i5] = c0091p2;
            }
            uArr[i4] = new U(Integer.toString(i4), c0091pArr2);
            i4++;
        }
    }

    @Override // p072r0.InterfaceC0338z
    public final long b(long j4, o0 o0Var) {
        for (p077s0.i iVar : this.f7818w) {
            if (iVar.f8448k == 2) {
                return iVar.f8451o.b(j4, o0Var);
            }
        }
        return j4;
    }

    @Override // p072r0.e0
    public final boolean c() {
        return this.x.c();
    }

    @Override // p072r0.e0
    public final long i() {
        return this.x.i();
    }

    @Override // p072r0.InterfaceC0338z
    public final long j() {
        return -9223372036854775807L;
    }

    @Override // p072r0.InterfaceC0338z
    public final k0 l() {
        return this.f7815s;
    }

    @Override // p072r0.InterfaceC0338z
    public final void m(InterfaceC0337y interfaceC0337y, long j4) {
        this.u = interfaceC0337y;
        interfaceC0337y.e(this);
    }

    @Override // p072r0.InterfaceC0338z
    public final long n(r[] rVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j4) {
        ArrayList arrayList;
        int i4;
        r rVar;
        ArrayList arrayList2 = new ArrayList();
        int i5 = 0;
        while (i5 < rVarArr.length) {
            c0 c0Var = c0VarArr[i5];
            if (c0Var != null) {
                p077s0.i iVar = (p077s0.i) c0Var;
                r rVar2 = rVarArr[i5];
                if (rVar2 == null || !zArr[i5]) {
                    iVar.C(null);
                    c0VarArr[i5] = null;
                } else {
                    ((a) iVar.f8451o).f7805e = rVar2;
                    arrayList2.add(iVar);
                }
            }
            if (c0VarArr[i5] != null || (rVar = rVarArr[i5]) == null) {
                arrayList = arrayList2;
                i4 = i5;
            } else {
                int iB = this.f7815s.b(rVar.j());
                c cVar = this.f7817v;
                f fVar = this.f7808k;
                h hVarB = ((Z.g) fVar.f5786l).b();
                z zVar = this.f7809l;
                if (zVar != null) {
                    hVarB.r(zVar);
                }
                i4 = i5;
                arrayList = arrayList2;
                p077s0.i iVar2 = new p077s0.i(this.f7817v.f7994f[iB].f7977a, null, null, new a(this.f7810m, cVar, iB, rVar, hVarB, (g) fVar.f5787m, fVar.f5785k), this, this.f7814r, j4, this.n, this.f7811o, this.f7812p, this.f7813q, false, null);
                arrayList.add(iVar2);
                c0VarArr[i4] = iVar2;
                zArr2[i4] = true;
            }
            i5 = i4 + 1;
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = arrayList2;
        p077s0.i[] iVarArr = new p077s0.i[arrayList3.size()];
        this.f7818w = iVarArr;
        arrayList3.toArray(iVarArr);
        AbstractList abstractListU = p091v2.r.u(arrayList3, new d(27));
        this.f7816t.getClass();
        this.x = new C0327n(arrayList3, abstractListU);
        return j4;
    }

    @Override // p072r0.d0
    public final void p(e0 e0Var) {
        InterfaceC0337y interfaceC0337y = this.u;
        interfaceC0337y.getClass();
        interfaceC0337y.p(this);
    }

    @Override // p072r0.e0
    public final long q() {
        return this.x.q();
    }

    @Override // p072r0.InterfaceC0338z
    public final void r() {
        this.f7810m.a();
    }

    @Override // p072r0.e0
    public final boolean s(P p2) {
        return this.x.s(p2);
    }

    @Override // p072r0.InterfaceC0338z
    public final long t(long j4) {
        for (p077s0.i iVar : this.f7818w) {
            iVar.D(j4);
        }
        return j4;
    }

    @Override // p072r0.InterfaceC0338z
    public final void v(long j4) {
        for (p077s0.i iVar : this.f7818w) {
            iVar.v(j4);
        }
    }

    @Override // p072r0.e0
    public final void x(long j4) {
        this.x.x(j4);
    }
}
