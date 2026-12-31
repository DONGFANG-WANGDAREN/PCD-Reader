package p072r0;

import U.C0090o;
import U.C0091p;
import U.U;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import p000a.a;
import p006b0.P;
import p006b0.o0;
import p011c0.d;
import p054n1.k;
import p086u0.r;
import p091v2.G;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class J implements InterfaceC0338z, InterfaceC0337y {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC0338z[] f8076k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean[] f8077l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final IdentityHashMap f8078m;
    public final k n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f8079o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final HashMap f8080p = new HashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public InterfaceC0337y f8081q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public k0 f8082r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public InterfaceC0338z[] f8083s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0327n f8084t;

    public J(k kVar, long[] jArr, InterfaceC0338z... interfaceC0338zArr) {
        this.n = kVar;
        this.f8076k = interfaceC0338zArr;
        kVar.getClass();
        G g = I.f8912l;
        a0 a0Var = a0.f8942o;
        this.f8084t = new C0327n(a0Var, a0Var);
        this.f8078m = new IdentityHashMap();
        this.f8083s = new InterfaceC0338z[0];
        this.f8077l = new boolean[interfaceC0338zArr.length];
        for (int i4 = 0; i4 < interfaceC0338zArr.length; i4++) {
            long j4 = jArr[i4];
            if (j4 != 0) {
                this.f8077l[i4] = true;
                this.f8076k[i4] = new i0(interfaceC0338zArr[i4], j4);
            }
        }
    }

    @Override // p072r0.InterfaceC0338z
    public final long b(long j4, o0 o0Var) {
        InterfaceC0338z[] interfaceC0338zArr = this.f8083s;
        return (interfaceC0338zArr.length > 0 ? interfaceC0338zArr[0] : this.f8076k[0]).b(j4, o0Var);
    }

    @Override // p072r0.e0
    public final boolean c() {
        return this.f8084t.c();
    }

    @Override // p072r0.InterfaceC0337y
    public final void e(InterfaceC0338z interfaceC0338z) {
        ArrayList arrayList = this.f8079o;
        arrayList.remove(interfaceC0338z);
        if (arrayList.isEmpty()) {
            InterfaceC0338z[] interfaceC0338zArr = this.f8076k;
            int i4 = 0;
            for (InterfaceC0338z interfaceC0338z2 : interfaceC0338zArr) {
                i4 += interfaceC0338z2.l().f8260a;
            }
            U[] uArr = new U[i4];
            int i5 = 0;
            for (int i6 = 0; i6 < interfaceC0338zArr.length; i6++) {
                k0 k0VarL = interfaceC0338zArr[i6].l();
                int i7 = k0VarL.f8260a;
                int i8 = 0;
                while (i8 < i7) {
                    U uA = k0VarL.a(i8);
                    int i9 = uA.f2117a;
                    C0091p[] c0091pArr = new C0091p[i9];
                    for (int i10 = 0; i10 < i9; i10++) {
                        C0091p c0091p = uA.d[i10];
                        C0090o c0090oA = c0091p.a();
                        StringBuilder sb = new StringBuilder();
                        sb.append(i6);
                        sb.append(":");
                        String str = c0091p.f2255a;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        c0090oA.f2220a = sb.toString();
                        c0091pArr[i10] = new C0091p(c0090oA);
                    }
                    U u = new U(i6 + ":" + uA.f2118b, c0091pArr);
                    this.f8080p.put(u, uA);
                    uArr[i5] = u;
                    i8++;
                    i5++;
                }
            }
            this.f8082r = new k0(uArr);
            InterfaceC0337y interfaceC0337y = this.f8081q;
            interfaceC0337y.getClass();
            interfaceC0337y.e(this);
        }
    }

    @Override // p072r0.e0
    public final long i() {
        return this.f8084t.i();
    }

    @Override // p072r0.InterfaceC0338z
    public final long j() {
        long j4 = -9223372036854775807L;
        for (InterfaceC0338z interfaceC0338z : this.f8083s) {
            long j5 = interfaceC0338z.j();
            if (j5 == -9223372036854775807L) {
                if (j4 != -9223372036854775807L && interfaceC0338z.t(j4) != j4) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j4 == -9223372036854775807L) {
                for (InterfaceC0338z interfaceC0338z2 : this.f8083s) {
                    if (interfaceC0338z2 == interfaceC0338z) {
                        break;
                    }
                    if (interfaceC0338z2.t(j5) != j5) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j4 = j5;
            } else if (j5 != j4) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j4;
    }

    @Override // p072r0.InterfaceC0338z
    public final k0 l() {
        k0 k0Var = this.f8082r;
        k0Var.getClass();
        return k0Var;
    }

    @Override // p072r0.InterfaceC0338z
    public final void m(InterfaceC0337y interfaceC0337y, long j4) {
        this.f8081q = interfaceC0337y;
        ArrayList arrayList = this.f8079o;
        InterfaceC0338z[] interfaceC0338zArr = this.f8076k;
        Collections.addAll(arrayList, interfaceC0338zArr);
        for (InterfaceC0338z interfaceC0338z : interfaceC0338zArr) {
            interfaceC0338z.m(this, j4);
        }
    }

    @Override // p072r0.InterfaceC0338z
    public final long n(r[] rVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j4) {
        IdentityHashMap identityHashMap;
        int[] iArr = new int[rVarArr.length];
        int[] iArr2 = new int[rVarArr.length];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int length = rVarArr.length;
            identityHashMap = this.f8078m;
            if (i5 >= length) {
                break;
            }
            c0 c0Var = c0VarArr[i5];
            Integer num = c0Var == null ? null : (Integer) identityHashMap.get(c0Var);
            iArr[i5] = num == null ? -1 : num.intValue();
            r rVar = rVarArr[i5];
            if (rVar != null) {
                String str = rVar.j().f2118b;
                iArr2[i5] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i5] = -1;
            }
            i5++;
        }
        identityHashMap.clear();
        int length2 = rVarArr.length;
        c0[] c0VarArr2 = new c0[length2];
        c0[] c0VarArr3 = new c0[rVarArr.length];
        r[] rVarArr2 = new r[rVarArr.length];
        InterfaceC0338z[] interfaceC0338zArr = this.f8076k;
        ArrayList arrayList = new ArrayList(interfaceC0338zArr.length);
        long j5 = j4;
        int i6 = 0;
        while (i6 < interfaceC0338zArr.length) {
            int i7 = i4;
            while (i7 < rVarArr.length) {
                c0VarArr3[i7] = iArr[i7] == i6 ? c0VarArr[i7] : null;
                if (iArr2[i7] == i6) {
                    r rVar2 = rVarArr[i7];
                    rVar2.getClass();
                    U u = (U) this.f8080p.get(rVar2.j());
                    u.getClass();
                    rVarArr2[i7] = new I(rVar2, u);
                } else {
                    rVarArr2[i7] = null;
                }
                i7++;
                iArr = iArr;
            }
            int[] iArr3 = iArr;
            InterfaceC0338z[] interfaceC0338zArr2 = interfaceC0338zArr;
            int i8 = i6;
            long jN = interfaceC0338zArr2[i6].n(rVarArr2, zArr, c0VarArr3, zArr2, j5);
            if (i8 == 0) {
                j5 = jN;
            } else if (jN != j5) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z4 = false;
            for (int i9 = 0; i9 < rVarArr.length; i9++) {
                if (iArr2[i9] == i8) {
                    c0 c0Var2 = c0VarArr3[i9];
                    c0Var2.getClass();
                    c0VarArr2[i9] = c0VarArr3[i9];
                    identityHashMap.put(c0Var2, Integer.valueOf(i8));
                    z4 = true;
                } else if (iArr3[i9] == i8) {
                    a.u(c0VarArr3[i9] == null);
                }
            }
            if (z4) {
                arrayList.add(interfaceC0338zArr2[i8]);
            }
            i6 = i8 + 1;
            interfaceC0338zArr = interfaceC0338zArr2;
            iArr = iArr3;
            i4 = 0;
        }
        int i10 = i4;
        System.arraycopy(c0VarArr2, i10, c0VarArr, i10, length2);
        this.f8083s = (InterfaceC0338z[]) arrayList.toArray(new InterfaceC0338z[i10]);
        AbstractList abstractListU = p091v2.r.u(arrayList, new d(29));
        this.n.getClass();
        this.f8084t = new C0327n(arrayList, abstractListU);
        return j5;
    }

    @Override // p072r0.d0
    public final void p(e0 e0Var) {
        InterfaceC0337y interfaceC0337y = this.f8081q;
        interfaceC0337y.getClass();
        interfaceC0337y.p(this);
    }

    @Override // p072r0.e0
    public final long q() {
        return this.f8084t.q();
    }

    @Override // p072r0.InterfaceC0338z
    public final void r() {
        for (InterfaceC0338z interfaceC0338z : this.f8076k) {
            interfaceC0338z.r();
        }
    }

    @Override // p072r0.e0
    public final boolean s(P p2) {
        ArrayList arrayList = this.f8079o;
        if (arrayList.isEmpty()) {
            return this.f8084t.s(p2);
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((InterfaceC0338z) arrayList.get(i4)).s(p2);
        }
        return false;
    }

    @Override // p072r0.InterfaceC0338z
    public final long t(long j4) {
        long jT = this.f8083s[0].t(j4);
        int i4 = 1;
        while (true) {
            InterfaceC0338z[] interfaceC0338zArr = this.f8083s;
            if (i4 >= interfaceC0338zArr.length) {
                return jT;
            }
            if (interfaceC0338zArr[i4].t(jT) != jT) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i4++;
        }
    }

    @Override // p072r0.InterfaceC0338z
    public final void v(long j4) {
        for (InterfaceC0338z interfaceC0338z : this.f8083s) {
            interfaceC0338z.v(j4);
        }
    }

    @Override // p072r0.e0
    public final void x(long j4) {
        this.f8084t.x(j4);
    }
}
