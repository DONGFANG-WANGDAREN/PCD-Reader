package p072r0;

import M0.b;
import U.C0090o;
import U.C0091p;
import U.F;
import U.G;
import U.H;
import X.AbstractC0126a;
import X.C0131f;
import Z.h;
import Z.r;
import android.net.Uri;
import android.os.Handler;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p006b0.P;
import p006b0.o0;
import p027g0.e;
import p053n0.K;
import p094w0.a;
import p104z0.o;
import p104z0.q;
import p104z0.w;
import p104z0.x;
import p104z0.y;
import v0.i;
import v0.j;
import v0.k;
import v0.l;
import v0.m;
import v0.n;

/* JADX INFO: loaded from: classes.dex */
public final class U implements InterfaceC0338z, q, i, l, a0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final Map f8117a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final C0091p f8118b0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Handler f8119A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public InterfaceC0337y f8120B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public b f8121C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public P[] f8122D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public b0[] f8123E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public T[] f8124F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f8125G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f8126H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f8127I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f8128J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public B2.b f8129K;
    public y L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f8130M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f8131N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f8132O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f8133P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f8134Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f8135R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f8136S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f8137T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f8138U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public long f8139V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f8140W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f8141X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f8142Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f8143Z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f8144k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f8145l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p027g0.i f8146m;
    public final K n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f8147o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e f8148p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final W f8149q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C1.i f8150r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f8151s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0091p f8152t;
    public final long u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final n f8153v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C1.i f8154w;
    public final C0131f x;
    public final M y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final M f8155z;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        f8117a0 = Collections.unmodifiableMap(map);
        C0090o c0090o = new C0090o();
        c0090o.f2220a = "icy";
        c0090o.f2230m = G.n("application/x-icy");
        f8118b0 = new C0091p(c0090o);
    }

    public U(Uri uri, h hVar, C1.i iVar, p027g0.i iVar2, e eVar, K k4, e eVar2, W w4, C1.i iVar3, int i4, C0091p c0091p, long j4, a aVar) {
        this.f8144k = uri;
        this.f8145l = hVar;
        this.f8146m = iVar2;
        this.f8148p = eVar;
        this.n = k4;
        this.f8147o = eVar2;
        this.f8149q = w4;
        this.f8150r = iVar3;
        this.f8151s = i4;
        this.f8152t = c0091p;
        this.f8153v = aVar != null ? new n(aVar) : new n("ProgressiveMediaPeriod");
        this.f8154w = iVar;
        this.u = j4;
        this.x = new C0131f();
        this.y = new M(this, 1);
        this.f8155z = new M(this, 2);
        this.f8119A = X.G.o(null);
        this.f8124F = new T[0];
        this.f8123E = new b0[0];
        this.f8122D = new P[0];
        this.f8139V = -9223372036854775807L;
        this.f8132O = 1;
    }

    public final void A() {
        long j4 = this.u;
        if (this.f8143Z || this.f8126H || !this.f8125G || this.L == null) {
            return;
        }
        for (b0 b0Var : this.f8123E) {
            if (b0Var.w() == null) {
                return;
            }
        }
        C0131f c0131f = this.x;
        synchronized (c0131f) {
            c0131f.f2764b = false;
        }
        int length = this.f8123E.length;
        U.U[] uArr = new U.U[length];
        boolean[] zArr = new boolean[length];
        for (int i4 = 0; i4 < length; i4++) {
            C0091p c0091pW = this.f8123E[i4].w();
            c0091pW.getClass();
            String str = c0091pW.n;
            boolean zI = G.i(str);
            boolean z4 = zI || G.m(str);
            zArr[i4] = z4;
            this.f8127I = z4 | this.f8127I;
            this.f8128J = j4 != -9223372036854775807L && length == 1 && G.k(str);
            b bVar = this.f8121C;
            if (bVar != null) {
                int i5 = bVar.f1197a;
                if (zI || this.f8124F[i4].f8116b) {
                    F f3 = c0091pW.f2264l;
                    F f5 = f3 == null ? new F(bVar) : f3.a(bVar);
                    C0090o c0090oA = c0091pW.a();
                    c0090oA.f2228k = f5;
                    c0091pW = new C0091p(c0090oA);
                }
                if (zI && c0091pW.f2260h == -1 && c0091pW.f2261i == -1 && i5 != -1) {
                    C0090o c0090oA2 = c0091pW.a();
                    c0090oA2.f2225h = i5;
                    c0091pW = new C0091p(c0090oA2);
                }
            }
            int iC = this.f8146m.c(c0091pW);
            C0090o c0090oA3 = c0091pW.a();
            c0090oA3.f2219N = iC;
            C0091p c0091p = new C0091p(c0090oA3);
            uArr[i4] = new U.U(Integer.toString(i4), c0091p);
            this.f8135R = c0091p.f2271t | this.f8135R;
        }
        this.f8129K = new B2.b(new k0(uArr), zArr);
        if (this.f8128J && this.f8130M == -9223372036854775807L) {
            this.f8130M = j4;
            this.L = new N(this, this.L);
        }
        this.f8149q.y(this.f8130M, this.L, this.f8131N);
        this.f8126H = true;
        InterfaceC0337y interfaceC0337y = this.f8120B;
        interfaceC0337y.getClass();
        interfaceC0337y.e(this);
    }

    public final void B(int i4) {
        k();
        B2.b bVar = this.f8129K;
        boolean[] zArr = (boolean[]) bVar.f164o;
        if (zArr[i4]) {
            return;
        }
        C0091p c0091p = ((k0) bVar.f162l).a(i4).d[0];
        this.f8147o.b(G.h(c0091p.n), c0091p, 0, null, this.f8138U);
        zArr[i4] = true;
    }

    public final void C(int i4) {
        k();
        if (this.f8140W) {
            if ((!this.f8127I || ((boolean[]) this.f8129K.f163m)[i4]) && !this.f8123E[i4].x(false)) {
                this.f8139V = 0L;
                this.f8140W = false;
                this.f8134Q = true;
                this.f8138U = 0L;
                this.f8141X = 0;
                for (b0 b0Var : this.f8123E) {
                    b0Var.E(false);
                }
                InterfaceC0337y interfaceC0337y = this.f8120B;
                interfaceC0337y.getClass();
                interfaceC0337y.p(this);
            }
        }
    }

    public final p104z0.F D(T t4) {
        int length = this.f8123E.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (t4.equals(this.f8124F[i4])) {
                return this.f8123E[i4];
            }
        }
        if (this.f8125G) {
            AbstractC0126a.s("ProgressiveMediaPeriod", "Extractor added new track (id=" + t4.f8115a + ") after finishing tracks.");
            return new p104z0.n();
        }
        p027g0.i iVar = this.f8146m;
        iVar.getClass();
        b0 b0Var = new b0(this.f8150r, iVar, this.f8148p);
        P p2 = new P(b0Var);
        b0Var.f8195f = this;
        int i5 = length + 1;
        T[] tArr = (T[]) Arrays.copyOf(this.f8124F, i5);
        tArr[length] = t4;
        this.f8124F = tArr;
        b0[] b0VarArr = (b0[]) Arrays.copyOf(this.f8123E, i5);
        b0VarArr[length] = b0Var;
        this.f8123E = b0VarArr;
        P[] pArr = (P[]) Arrays.copyOf(this.f8122D, i5);
        pArr[length] = p2;
        this.f8122D = pArr;
        return p2;
    }

    public final void E(y yVar) {
        this.L = this.f8121C == null ? yVar : new B0.b(-9223372036854775807L);
        this.f8130M = yVar.g();
        boolean z4 = !this.f8137T && yVar.g() == -9223372036854775807L;
        this.f8131N = z4;
        this.f8132O = z4 ? 7 : 1;
        if (this.f8126H) {
            this.f8149q.y(this.f8130M, yVar, z4);
        } else {
            A();
        }
    }

    public final void F() {
        Q q4 = new Q(this, this.f8144k, this.f8145l, this.f8154w, this, this.x);
        if (this.f8126H) {
            p000a.a.u(z());
            long j4 = this.f8130M;
            if (j4 != -9223372036854775807L && this.f8139V > j4) {
                this.f8142Y = true;
                this.f8139V = -9223372036854775807L;
                return;
            }
            y yVar = this.L;
            yVar.getClass();
            long j5 = yVar.e(this.f8139V).f9395a.f9399b;
            long j6 = this.f8139V;
            q4.f8106p.f2278a = j5;
            q4.f8109s = j6;
            q4.f8108r = true;
            q4.f8111v = false;
            for (b0 b0Var : this.f8123E) {
                b0Var.f8207t = this.f8139V;
            }
            this.f8139V = -9223372036854775807L;
        }
        this.f8141X = p();
        this.f8153v.f(q4, this, this.n.j(this.f8132O));
    }

    public final boolean G() {
        return this.f8134Q || z();
    }

    @Override // p072r0.a0
    public final void a() {
        this.f8119A.post(this.y);
    }

    @Override // p072r0.InterfaceC0338z
    public final long b(long j4, o0 o0Var) {
        k();
        if (!this.L.d()) {
            return 0L;
        }
        x xVarE = this.L.e(j4);
        return o0Var.a(j4, xVarE.f9395a.f9398a, xVarE.f9396b.f9398a);
    }

    @Override // p072r0.e0
    public final boolean c() {
        boolean z4;
        if (!this.f8153v.d()) {
            return false;
        }
        C0131f c0131f = this.x;
        synchronized (c0131f) {
            z4 = c0131f.f2764b;
        }
        return z4;
    }

    @Override // v0.i
    public final h1.e d(k kVar, long j4, long j5, IOException iOException, int i4) {
        long jMin;
        h1.e eVar;
        y yVar;
        Q q4 = (Q) kVar;
        Z.y yVar2 = q4.f8103l;
        C0332t c0332t = new C0332t(q4.f8110t, yVar2.f3272m, yVar2.n, j4, j5, yVar2.f3271l);
        String str = X.G.f2730a;
        this.n.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i4 - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof H) || (cause instanceof FileNotFoundException) || (cause instanceof r) || (cause instanceof m) || ((cause instanceof Z.i) && ((Z.i) cause).f3223k == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        if (jMin == -9223372036854775807L) {
            eVar = n.f8878p;
        } else {
            int iP = p();
            int i5 = iP > this.f8141X ? 1 : 0;
            if (this.f8137T || !((yVar = this.L) == null || yVar.g() == -9223372036854775807L)) {
                this.f8141X = iP;
            } else if (!this.f8126H || G()) {
                this.f8134Q = this.f8126H;
                this.f8138U = 0L;
                this.f8141X = 0;
                for (b0 b0Var : this.f8123E) {
                    b0Var.E(false);
                }
                q4.f8106p.f2278a = 0L;
                q4.f8109s = 0L;
                q4.f8108r = true;
                q4.f8111v = false;
            } else {
                this.f8140W = true;
                eVar = n.f8877o;
            }
            eVar = new h1.e(i5, jMin, false);
        }
        this.f8147o.f(c0332t, 1, -1, null, 0, null, q4.f8109s, this.f8130M, iOException, !eVar.a());
        return eVar;
    }

    @Override // v0.i
    public final void e(k kVar, long j4, long j5, int i4) {
        Q q4 = (Q) kVar;
        Z.y yVar = q4.f8103l;
        this.f8147o.h(i4 == 0 ? new C0332t(q4.f8110t, j4) : new C0332t(q4.f8110t, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l), 1, -1, null, 0, null, q4.f8109s, this.f8130M, i4);
    }

    @Override // p104z0.q
    public final void f() {
        this.f8125G = true;
        this.f8119A.post(this.y);
    }

    @Override // v0.i
    public final void g(k kVar, long j4, long j5, boolean z4) {
        Q q4 = (Q) kVar;
        Z.y yVar = q4.f8103l;
        C0332t c0332t = new C0332t(q4.f8110t, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        this.n.getClass();
        this.f8147o.c(c0332t, 1, -1, null, 0, null, q4.f8109s, this.f8130M);
        if (z4) {
            return;
        }
        for (b0 b0Var : this.f8123E) {
            b0Var.E(false);
        }
        if (this.f8136S > 0) {
            InterfaceC0337y interfaceC0337y = this.f8120B;
            interfaceC0337y.getClass();
            interfaceC0337y.p(this);
        }
    }

    @Override // v0.l
    public final void h() {
        for (b0 b0Var : this.f8123E) {
            b0Var.D();
        }
        C1.i iVar = this.f8154w;
        o oVar = (o) iVar.f206m;
        if (oVar != null) {
            oVar.release();
            iVar.f206m = null;
        }
        iVar.n = null;
    }

    @Override // p072r0.e0
    public final long i() {
        return q();
    }

    @Override // p072r0.InterfaceC0338z
    public final long j() {
        if (this.f8135R) {
            this.f8135R = false;
            return this.f8138U;
        }
        if (!this.f8134Q) {
            return -9223372036854775807L;
        }
        if (!this.f8142Y && p() <= this.f8141X) {
            return -9223372036854775807L;
        }
        this.f8134Q = false;
        return this.f8138U;
    }

    public final void k() {
        p000a.a.u(this.f8126H);
        this.f8129K.getClass();
        this.L.getClass();
    }

    @Override // p072r0.InterfaceC0338z
    public final k0 l() {
        k();
        return (k0) this.f8129K.f162l;
    }

    @Override // p072r0.InterfaceC0338z
    public final void m(InterfaceC0337y interfaceC0337y, long j4) {
        this.f8120B = interfaceC0337y;
        C0091p c0091p = this.f8152t;
        if (c0091p == null) {
            this.x.c();
            F();
        } else {
            u(0, 3).a(c0091p);
            E(new w(-9223372036854775807L, new long[]{0}, new long[]{0}));
            f();
            this.f8139V = j4;
        }
    }

    @Override // p072r0.InterfaceC0338z
    public final long n(p086u0.r[] rVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j4) {
        p086u0.r rVar;
        k();
        B2.b bVar = this.f8129K;
        k0 k0Var = (k0) bVar.f162l;
        boolean[] zArr3 = (boolean[]) bVar.n;
        int i4 = this.f8136S;
        int i5 = 0;
        for (int i6 = 0; i6 < rVarArr.length; i6++) {
            c0 c0Var = c0VarArr[i6];
            if (c0Var != null && (rVarArr[i6] == null || !zArr[i6])) {
                int i7 = ((S) c0Var).f8113k;
                p000a.a.u(zArr3[i7]);
                this.f8136S--;
                zArr3[i7] = false;
                c0VarArr[i6] = null;
            }
        }
        boolean z4 = !this.f8133P ? j4 == 0 || this.f8128J : i4 != 0;
        for (int i8 = 0; i8 < rVarArr.length; i8++) {
            if (c0VarArr[i8] == null && (rVar = rVarArr[i8]) != null) {
                p000a.a.u(rVar.length() == 1);
                p000a.a.u(rVar.e(0) == 0);
                int iB = k0Var.b(rVar.j());
                p000a.a.u(!zArr3[iB]);
                this.f8136S++;
                zArr3[iB] = true;
                this.f8135R = rVar.k().f2271t | this.f8135R;
                c0VarArr[i8] = new S(this, iB);
                zArr2[i8] = true;
                if (!z4) {
                    b0 b0Var = this.f8123E[iB];
                    z4 = (b0Var.t() == 0 || b0Var.G(j4, true)) ? false : true;
                }
            }
        }
        if (this.f8136S == 0) {
            this.f8140W = false;
            this.f8134Q = false;
            this.f8135R = false;
            n nVar = this.f8153v;
            if (nVar.d()) {
                b0[] b0VarArr = this.f8123E;
                int length = b0VarArr.length;
                while (i5 < length) {
                    b0VarArr[i5].k();
                    i5++;
                }
                nVar.b();
            } else {
                this.f8142Y = false;
                for (b0 b0Var2 : this.f8123E) {
                    b0Var2.E(false);
                }
            }
        } else if (z4) {
            j4 = t(j4);
            while (i5 < c0VarArr.length) {
                if (c0VarArr[i5] != null) {
                    zArr2[i5] = true;
                }
                i5++;
            }
        }
        this.f8133P = true;
        return j4;
    }

    @Override // p104z0.q
    public final void o(y yVar) {
        this.f8119A.post(new io.sentry.android.ndk.a(20, this, yVar));
    }

    public final int p() {
        int i4 = 0;
        for (b0 b0Var : this.f8123E) {
            i4 += b0Var.f8204q + b0Var.f8203p;
        }
        return i4;
    }

    @Override // p072r0.e0
    public final long q() {
        long jY;
        boolean z4;
        k();
        if (this.f8142Y || this.f8136S == 0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.f8139V;
        }
        if (this.f8127I) {
            int length = this.f8123E.length;
            jY = Long.MAX_VALUE;
            for (int i4 = 0; i4 < length; i4++) {
                B2.b bVar = this.f8129K;
                if (((boolean[]) bVar.f163m)[i4] && ((boolean[]) bVar.n)[i4]) {
                    b0 b0Var = this.f8123E[i4];
                    synchronized (b0Var) {
                        z4 = b0Var.f8209w;
                    }
                    if (!z4) {
                        jY = Math.min(jY, this.f8123E[i4].q());
                    }
                }
            }
        } else {
            jY = Long.MAX_VALUE;
        }
        if (jY == Long.MAX_VALUE) {
            jY = y(false);
        }
        return jY == Long.MIN_VALUE ? this.f8138U : jY;
    }

    @Override // p072r0.InterfaceC0338z
    public final void r() throws IOException {
        int iJ = this.n.j(this.f8132O);
        n nVar = this.f8153v;
        IOException iOException = nVar.f8881m;
        if (iOException != null) {
            throw iOException;
        }
        j jVar = nVar.f8880l;
        if (jVar != null) {
            if (iJ == Integer.MIN_VALUE) {
                iJ = jVar.f8868k;
            }
            IOException iOException2 = jVar.f8871o;
            if (iOException2 != null && jVar.f8872p > iJ) {
                throw iOException2;
            }
        }
        if (this.f8142Y && !this.f8126H) {
            throw H.a(null, "Loading finished before preparation is complete.");
        }
    }

    @Override // p072r0.e0
    public final boolean s(P p2) {
        if (this.f8142Y) {
            return false;
        }
        n nVar = this.f8153v;
        if (nVar.c() || this.f8140W) {
            return false;
        }
        if ((this.f8126H || this.f8152t != null) && this.f8136S == 0) {
            return false;
        }
        boolean zC = this.x.c();
        if (nVar.d()) {
            return zC;
        }
        F();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094 A[LOOP:1: B:44:0x0092->B:45:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9 A[LOOP:2: B:49:0x00a7->B:50:0x00a9, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x008f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x00a0, please report this as an issue */
    @Override // p072r0.InterfaceC0338z
    public final long t(long j4) {
        int i4;
        k();
        boolean[] zArr = (boolean[]) this.f8129K.f163m;
        if (!this.L.d()) {
            j4 = 0;
        }
        this.f8134Q = false;
        boolean z4 = true;
        boolean z5 = this.f8138U == j4;
        this.f8138U = j4;
        if (z()) {
            this.f8139V = j4;
            return j4;
        }
        int i5 = this.f8132O;
        n nVar = this.f8153v;
        if (i5 == 7 || !(this.f8142Y || nVar.d())) {
            this.f8140W = false;
            this.f8139V = j4;
            this.f8142Y = false;
            this.f8135R = false;
            if (nVar.d()) {
                for (b0 b0Var : this.f8123E) {
                    b0Var.k();
                }
                nVar.b();
                return j4;
            }
            nVar.f8881m = null;
            for (b0 b0Var2 : this.f8123E) {
                b0Var2.E(false);
            }
        } else {
            int length = this.f8123E.length;
            for (int i6 = 0; i6 < length; i6++) {
                b0 b0Var3 = this.f8123E[i6];
                if (this.f8122D[i6].d.get() == O.f8096k && (b0Var3.t() != 0 || !z5)) {
                    if (!(this.f8128J ? b0Var3.F(b0Var3.f8204q) : b0Var3.G(j4, this.f8142Y)) && (zArr[i6] || !this.f8127I)) {
                        z4 = false;
                        break;
                    }
                }
            }
            if (!z4) {
                this.f8140W = false;
                this.f8139V = j4;
                this.f8142Y = false;
                this.f8135R = false;
                if (nVar.d()) {
                    while (i < r2) {
                        b0Var.k();
                    }
                    nVar.b();
                    return j4;
                }
                nVar.f8881m = null;
                while (i4 < r2) {
                    b0Var2.E(false);
                }
            }
        }
        return j4;
    }

    @Override // p104z0.q
    public final p104z0.F u(int i4, int i5) {
        return D(new T(i4, false));
    }

    @Override // p072r0.InterfaceC0338z
    public final void v(long j4) {
        if (this.f8128J) {
            return;
        }
        k();
        if (z()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.f8129K.n;
        int length = this.f8123E.length;
        for (int i4 = 0; i4 < length; i4++) {
            this.f8123E[i4].j(j4, zArr[i4]);
        }
    }

    @Override // v0.i
    public final void w(k kVar, long j4, long j5) {
        Q q4 = (Q) kVar;
        if (this.f8130M == -9223372036854775807L && this.L != null) {
            long jY = y(true);
            long j6 = jY == Long.MIN_VALUE ? 0L : jY + 10000;
            this.f8130M = j6;
            this.f8149q.y(j6, this.L, this.f8131N);
        }
        Z.y yVar = q4.f8103l;
        C0332t c0332t = new C0332t(q4.f8110t, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        this.n.getClass();
        this.f8147o.e(c0332t, 1, -1, null, 0, null, q4.f8109s, this.f8130M);
        this.f8142Y = true;
        InterfaceC0337y interfaceC0337y = this.f8120B;
        interfaceC0337y.getClass();
        interfaceC0337y.p(this);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final long y(boolean z4) {
        long jMax = Long.MIN_VALUE;
        for (int i4 = 0; i4 < this.f8123E.length; i4++) {
            if (z4) {
                jMax = Math.max(jMax, this.f8123E[i4].q());
            } else {
                B2.b bVar = this.f8129K;
                bVar.getClass();
                if (((boolean[]) bVar.n)[i4]) {
                    jMax = Math.max(jMax, this.f8123E[i4].q());
                }
            }
        }
        return jMax;
    }

    public final boolean z() {
        return this.f8139V != -9223372036854775807L;
    }

    @Override // p072r0.e0
    public final void x(long j4) {
    }
}
