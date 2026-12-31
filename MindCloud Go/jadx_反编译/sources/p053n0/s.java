package p053n0;

import C1.i;
import D.b;
import G3.c;
import U.C0091p;
import U.U;
import X.G;
import android.net.Uri;
import android.os.Handler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import javax.net.SocketFactory;
import p000a.a;
import p006b0.P;
import p006b0.o0;
import p011c0.k;
import p017d2.j;
import p020e0.g;
import p030g3.n;
import p072r0.InterfaceC0337y;
import p072r0.InterfaceC0338z;
import p072r0.b0;
import p072r0.c0;
import p072r0.k0;
import p091v2.C;
import p091v2.I;
import p091v2.a0;
import p091v2.f0;
import p091v2.r;

/* JADX INFO: loaded from: classes.dex */
public final class s implements InterfaceC0338z {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f7467A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f7468B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f7469C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f7470D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f7471E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f7472F;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f7473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f7474l = G.o(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g f7475m;
    public final m n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f7476o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f7477p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final n f7478q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final InterfaceC0283d f7479r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public InterfaceC0337y f7480s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a0 f7481t;
    public IOException u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c f7482v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f7483w;
    public long x;
    public long y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f7484z;

    public s(i iVar, InterfaceC0283d interfaceC0283d, Uri uri, n nVar, String str, SocketFactory socketFactory) {
        this.f7473k = iVar;
        this.f7479r = interfaceC0283d;
        this.f7478q = nVar;
        g gVar = new g(1, this);
        this.f7475m = gVar;
        this.n = new m(gVar, gVar, str, uri, socketFactory);
        this.f7476o = new ArrayList();
        this.f7477p = new ArrayList();
        this.x = -9223372036854775807L;
        this.f7483w = -9223372036854775807L;
        this.y = -9223372036854775807L;
    }

    public static void a(s sVar) {
        ArrayList arrayList = sVar.f7476o;
        sVar.f7484z = true;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            sVar.f7484z &= ((r) arrayList.get(i4)).d;
        }
    }

    public static void d(s sVar) {
        ArrayList arrayList = sVar.f7476o;
        if (sVar.f7468B || sVar.f7469C) {
            return;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            if (((r) arrayList.get(i5)).f7464c.w() == null) {
                return;
            }
        }
        sVar.f7469C = true;
        I iJ = I.j(arrayList);
        r.d(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i6 = 0;
        while (i4 < iJ.size()) {
            b0 b0Var = ((r) iJ.get(i4)).f7464c;
            String string = Integer.toString(i4);
            C0091p c0091pW = b0Var.w();
            c0091pW.getClass();
            U u = new U(string, c0091pW);
            int i7 = i6 + 1;
            int iE = C.e(objArrCopyOf.length, i7);
            if (iE > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
            }
            objArrCopyOf[i6] = u;
            i4++;
            i6 = i7;
        }
        sVar.f7481t = I.h(i6, objArrCopyOf);
        InterfaceC0337y interfaceC0337y = sVar.f7480s;
        interfaceC0337y.getClass();
        interfaceC0337y.e(sVar);
    }

    public static void e(s sVar) {
        ArrayList arrayList = sVar.f7477p;
        ArrayList arrayList2 = sVar.f7476o;
        sVar.f7472F = true;
        m mVar = sVar.n;
        mVar.getClass();
        try {
            mVar.close();
            z zVar = new z(new j(mVar));
            mVar.f7449s = zVar;
            zVar.a(mVar.c(mVar.f7448r));
            mVar.u = null;
            mVar.f7439A = false;
            mVar.x = null;
        } catch (IOException e5) {
            mVar.f7443l.c(new c(e5));
        }
        InterfaceC0283d interfaceC0283dC = sVar.f7479r.c();
        if (interfaceC0283dC == null) {
            sVar.f7482v = new c("No fallback data channel factory for TCP retry");
            return;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            r rVar = (r) arrayList2.get(i4);
            boolean z4 = rVar.d;
            q qVar = rVar.f7462a;
            if (z4) {
                arrayList3.add(rVar);
            } else {
                r rVar2 = new r(sVar, qVar.f7459a, i4, interfaceC0283dC);
                arrayList3.add(rVar2);
                q qVar2 = rVar2.f7462a;
                rVar2.f7463b.f(qVar2.f7460b, sVar.f7475m, 0);
                if (arrayList.contains(qVar)) {
                    arrayList4.add(qVar2);
                }
            }
        }
        I iJ = I.j(arrayList2);
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
        arrayList.clear();
        arrayList.addAll(arrayList4);
        for (int i5 = 0; i5 < iJ.size(); i5++) {
            ((r) iJ.get(i5)).a();
        }
    }

    @Override // p072r0.e0
    public final boolean c() {
        if (this.f7484z) {
            return false;
        }
        int i4 = this.n.y;
        return i4 == 2 || i4 == 1;
    }

    public final boolean f() {
        return this.x != -9223372036854775807L;
    }

    public final void g() {
        ArrayList arrayList;
        boolean z4 = true;
        int i4 = 0;
        while (true) {
            arrayList = this.f7477p;
            if (i4 >= arrayList.size()) {
                break;
            }
            z4 &= ((q) arrayList.get(i4)).f7461c != null;
            i4++;
        }
        if (z4 && this.f7470D) {
            m mVar = this.n;
            mVar.f7445o.addAll(arrayList);
            mVar.b();
        }
    }

    @Override // p072r0.e0
    public final long i() {
        return q();
    }

    @Override // p072r0.InterfaceC0338z
    public final long j() {
        if (!this.f7467A) {
            return -9223372036854775807L;
        }
        this.f7467A = false;
        return 0L;
    }

    @Override // p072r0.InterfaceC0338z
    public final k0 l() {
        a.u(this.f7469C);
        a0 a0Var = this.f7481t;
        a0Var.getClass();
        return new k0((U[]) a0Var.toArray(new U[0]));
    }

    @Override // p072r0.InterfaceC0338z
    public final void m(InterfaceC0337y interfaceC0337y, long j4) {
        m mVar = this.n;
        this.f7480s = interfaceC0337y;
        try {
            mVar.getClass();
            try {
                mVar.f7449s.a(mVar.c(mVar.f7448r));
                k kVar = mVar.f7447q;
                kVar.j(kVar.e(4, mVar.u, f0.f8960q, mVar.f7448r));
            } catch (IOException e5) {
                G.h(mVar.f7449s);
                throw e5;
            }
        } catch (IOException e6) {
            this.u = e6;
            G.h(mVar);
        }
    }

    @Override // p072r0.InterfaceC0338z
    public final long n(p086u0.r[] rVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j4) {
        ArrayList arrayList;
        for (int i4 = 0; i4 < rVarArr.length; i4++) {
            if (c0VarArr[i4] != null && (rVarArr[i4] == null || !zArr[i4])) {
                c0VarArr[i4] = null;
            }
        }
        ArrayList arrayList2 = this.f7477p;
        arrayList2.clear();
        int i5 = 0;
        while (true) {
            int length = rVarArr.length;
            arrayList = this.f7476o;
            if (i5 >= length) {
                break;
            }
            p086u0.r rVar = rVarArr[i5];
            if (rVar != null) {
                U uJ = rVar.j();
                a0 a0Var = this.f7481t;
                a0Var.getClass();
                int iIndexOf = a0Var.indexOf(uJ);
                r rVar2 = (r) arrayList.get(iIndexOf);
                rVar2.getClass();
                arrayList2.add(rVar2.f7462a);
                if (this.f7481t.contains(uJ) && c0VarArr[i5] == null) {
                    c0VarArr[i5] = new b(iIndexOf, 7, this);
                    zArr2[i5] = true;
                }
            }
            i5++;
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            r rVar3 = (r) arrayList.get(i6);
            if (!arrayList2.contains(rVar3.f7462a)) {
                rVar3.a();
            }
        }
        this.f7470D = true;
        if (j4 != 0) {
            this.f7483w = j4;
            this.x = j4;
            this.y = j4;
        }
        g();
        return j4;
    }

    @Override // p072r0.e0
    public final long q() {
        if (!this.f7484z) {
            ArrayList arrayList = this.f7476o;
            if (!arrayList.isEmpty()) {
                long j4 = this.f7483w;
                if (j4 != -9223372036854775807L) {
                    return j4;
                }
                boolean z4 = true;
                long jMin = Long.MAX_VALUE;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    r rVar = (r) arrayList.get(i4);
                    if (!rVar.d) {
                        jMin = Math.min(jMin, rVar.f7464c.q());
                        z4 = false;
                    }
                }
                if (z4 || jMin == Long.MIN_VALUE) {
                    return 0L;
                }
                return jMin;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p072r0.InterfaceC0338z
    public final void r() throws IOException {
        IOException iOException = this.u;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // p072r0.e0
    public final boolean s(P p2) {
        return c();
    }

    @Override // p072r0.InterfaceC0338z
    public final long t(long j4) {
        if (q() == 0 && !this.f7472F) {
            this.y = j4;
            return j4;
        }
        v(j4);
        this.f7483w = j4;
        if (f()) {
            m mVar = this.n;
            int i4 = mVar.y;
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException();
                }
                this.x = j4;
                mVar.d(j4);
                return j4;
            }
        } else {
            ArrayList arrayList = this.f7476o;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                if (!((r) arrayList.get(i5)).f7464c.G(j4, this.f7484z)) {
                    this.x = j4;
                    if (this.f7484z) {
                        for (int i6 = 0; i6 < this.f7476o.size(); i6++) {
                            r rVar = (r) this.f7476o.get(i6);
                            a.u(rVar.d);
                            rVar.d = false;
                            a(rVar.f7466f);
                            rVar.f7463b.f(rVar.f7462a.f7460b, rVar.f7466f.f7475m, 0);
                        }
                        if (this.f7472F) {
                            this.n.e(G.Z(j4));
                        } else {
                            this.n.d(j4);
                        }
                    } else {
                        this.n.d(j4);
                    }
                    for (int i7 = 0; i7 < this.f7476o.size(); i7++) {
                        r rVar2 = (r) this.f7476o.get(i7);
                        if (!rVar2.d) {
                            C0286g c0286g = rVar2.f7462a.f7460b.f7405r;
                            c0286g.getClass();
                            synchronized (c0286g.f7412e) {
                                c0286g.f7417k = true;
                            }
                            rVar2.f7464c.E(false);
                            rVar2.f7464c.f8207t = j4;
                        }
                    }
                    break;
                }
            }
        }
        return j4;
    }

    @Override // p072r0.InterfaceC0338z
    public final void v(long j4) {
        if (f()) {
            return;
        }
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f7476o;
            if (i4 >= arrayList.size()) {
                return;
            }
            r rVar = (r) arrayList.get(i4);
            if (!rVar.d) {
                rVar.f7464c.j(j4, true);
            }
            i4++;
        }
    }

    @Override // p072r0.e0
    public final void x(long j4) {
    }

    @Override // p072r0.InterfaceC0338z
    public final long b(long j4, o0 o0Var) {
        return j4;
    }
}
