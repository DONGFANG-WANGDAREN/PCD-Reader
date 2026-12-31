package p006b0;

import C1.i;
import C1.l;
import E.C0008i;
import F0.e;
import L2.b0;
import M.j;
import R1.c;
import T2.d;
import U.C0079d;
import U.C0084i;
import U.C0088m;
import U.C0089n;
import U.C0091p;
import U.D;
import U.F;
import U.K;
import U.L;
import U.M;
import U.Q;
import U.S;
import U.T;
import U.a0;
import U.e0;
import V.b;
import X.AbstractC0126a;
import X.B;
import X.C;
import X.C0128c;
import X.C0131f;
import X.G;
import X.k;
import X.n;
import X.t;
import X.z;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import p000a.a;
import p011c0.f;
import p011c0.m;
import p072r0.A;
import p072r0.f0;
import p072r0.k0;
import p086u0.r;
import p086u0.u;
import p086u0.v;
import p091v2.C0377q;
import p091v2.I;
import v0.g;

/* JADX INFO: loaded from: classes.dex */
public final class E extends e implements InterfaceC0180o {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final c f3953A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final c f3954B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final long f3955C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C0128c f3956D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final z f3957E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final i f3958F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final d f3959G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final d f3960H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f3961I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f3962J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f3963K;
    public boolean L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final n0 f3964M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final o0 f3965N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public f0 f3966O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final C0179n f3967P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public K f3968Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public D f3969R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public C0091p f3970S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Object f3971T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Surface f3972U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public SurfaceHolder f3973V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f3974W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final int f3975X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public t f3976Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public C0079d f3977Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f3978a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f3979b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f3980c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f3981c0;
    public final K d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f3982d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0131f f3983e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f3984e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f3985f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f3986f0;
    public final E g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public e0 f3987g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractC0166a[] f3988h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public D f3989h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC0166a[] f3990i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public e0 f3991i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u f3992j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f3993j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final X.D f3994k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f3995k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0183s f3996l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final L f3997m;
    public final n n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArraySet f3998o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Q f3999p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f4000q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f4001r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final A f4002s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final f f4003t;
    public final Looper u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final v0.d f4004v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final B f4005w;
    public final SurfaceHolderCallbackC0190z x;
    public final A y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final b f4006z;

    static {
        U.B.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public E(C0178m c0178m) {
        i iVar;
        super(2);
        this.f3983e = new C0131f();
        try {
            AbstractC0126a.j("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.9.2] [" + G.f2730a + "]");
            Context context = c0178m.f4265a;
            Looper looper = c0178m.g;
            B b5 = c0178m.f4266b;
            this.f3985f = context.getApplicationContext();
            this.f4003t = new f(b5);
            this.f3984e0 = c0178m.f4270h;
            this.f3977Z = c0178m.f4271i;
            this.f3975X = c0178m.f4272j;
            this.f3979b0 = false;
            this.f3955C = c0178m.f4277p;
            SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z = new SurfaceHolderCallbackC0190z(this);
            this.x = surfaceHolderCallbackC0190z;
            this.y = new A();
            AbstractC0166a[] abstractC0166aArrA = ((C0173h) c0178m.f4267c.get()).a(new Handler(looper), surfaceHolderCallbackC0190z, surfaceHolderCallbackC0190z, surfaceHolderCallbackC0190z, surfaceHolderCallbackC0190z);
            this.f3988h = abstractC0166aArrA;
            a.u(abstractC0166aArrA.length > 0);
            this.f3990i = new AbstractC0166a[abstractC0166aArrA.length];
            int i4 = 0;
            while (true) {
                AbstractC0166a[] abstractC0166aArr = this.f3990i;
                if (i4 >= abstractC0166aArr.length) {
                    break;
                }
                int i5 = this.f3988h[i4].f4140l;
                abstractC0166aArr[i4] = null;
                i4++;
            }
            this.f3992j = (u) c0178m.f4268e.get();
            this.f4002s = (A) c0178m.d.get();
            this.f4004v = (v0.d) c0178m.f4269f.get();
            this.f4001r = c0178m.f4273k;
            this.f3965N = c0178m.f4274l;
            this.f3964M = c0178m.f4275m;
            this.u = looper;
            this.f4005w = b5;
            this.g = this;
            this.n = new n(new CopyOnWriteArraySet(), looper, looper.getThread(), b5, new A0.a(this), true);
            this.f3998o = new CopyOnWriteArraySet();
            this.f4000q = new ArrayList();
            this.f3966O = new f0();
            this.f3967P = C0179n.f4289a;
            AbstractC0166a[] abstractC0166aArr2 = this.f3988h;
            this.f3980c = new v(new l0[abstractC0166aArr2.length], new r[abstractC0166aArr2.length], a0.f2170b, null);
            this.f3999p = new Q();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            for (int i6 = 0; i6 < 20; i6++) {
                int i7 = iArr[i6];
                a.u(!false);
                sparseBooleanArray.append(i7, true);
            }
            this.f3992j.getClass();
            a.u(!false);
            sparseBooleanArray.append(29, true);
            a.u(!false);
            C0089n c0089n = new C0089n(sparseBooleanArray);
            SparseBooleanArray sparseBooleanArray2 = c0089n.f2206a;
            this.d = new K(c0089n);
            SparseBooleanArray sparseBooleanArray3 = new SparseBooleanArray();
            for (int i8 = 0; i8 < sparseBooleanArray2.size(); i8++) {
                a.o(i8, sparseBooleanArray2.size());
                int iKeyAt = sparseBooleanArray2.keyAt(i8);
                a.u(!false);
                sparseBooleanArray3.append(iKeyAt, true);
            }
            a.u(!false);
            sparseBooleanArray3.append(4, true);
            a.u(!false);
            sparseBooleanArray3.append(10, true);
            a.u(!false);
            this.f3968Q = new K(new C0089n(sparseBooleanArray3));
            this.f3994k = this.f4005w.a(this.u, null);
            C0183s c0183s = new C0183s(this);
            this.f3996l = c0183s;
            this.f3991i0 = e0.k(this.f3980c);
            this.f4003t.M(this.g, this.u);
            m mVar = new m(c0178m.f4283w);
            L l3 = new L(this.f3985f, this.f3988h, this.f3990i, this.f3992j, this.f3980c, new C0172g(), this.f4004v, this.f3961I, this.f4003t, this.f3965N, c0178m.n, c0178m.f4276o, this.u, this.f4005w, c0183s, mVar, this.f3967P, this.y, c0178m.x);
            X.D d = l3.f4073r;
            this.f3997m = l3;
            Looper looper2 = l3.f4075t;
            this.f3978a0 = 1.0f;
            this.f3961I = 0;
            D d5 = D.f2052B;
            this.f3969R = d5;
            this.f3989h0 = d5;
            this.f3993j0 = -1;
            C0377q c0377q = W.c.f2546b;
            this.f3981c0 = true;
            f fVar = this.f4003t;
            n nVar = this.n;
            fVar.getClass();
            nVar.a(fVar);
            v0.d dVar = this.f4004v;
            Handler handler = new Handler(this.u);
            f fVar2 = this.f4003t;
            g gVar = (g) dVar;
            gVar.getClass();
            fVar2.getClass();
            C0008i c0008i = gVar.f8855c;
            c0008i.getClass();
            CopyOnWriteArrayList<v0.c> copyOnWriteArrayList = c0008i.f299a;
            for (v0.c cVar : copyOnWriteArrayList) {
                if (cVar.f8839b == fVar2) {
                    cVar.f8840c = true;
                    copyOnWriteArrayList.remove(cVar);
                }
            }
            copyOnWriteArrayList.add(new v0.c(handler, fVar2));
            this.f3998o.add(this.x);
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 31) {
                iVar = null;
                this.f4005w.a(l3.f4075t, null).c(new RunnableC0187w(this.f3985f, c0178m.u, this, mVar));
            } else {
                iVar = null;
            }
            i iVar2 = iVar;
            C0128c c0128c = new C0128c(0, looper2, this.u, this.f4005w, new C0183s(this));
            this.f3956D = c0128c;
            c0128c.f(new b0(9, this));
            b bVar = new b(c0178m.f4265a, looper2, c0178m.g, this.x, this.f4005w);
            this.f4006z = bVar;
            bVar.a();
            boolean z4 = (c0178m.f4278q == Integer.MAX_VALUE || c0178m.f4279r == Integer.MAX_VALUE || c0178m.f4280s == Integer.MAX_VALUE || c0178m.f4281t == Integer.MAX_VALUE) ? 0 : 1;
            c cVar2 = new c(context, looper2, this.f4005w, 1);
            this.f3953A = cVar2;
            if (cVar2.f1620b != z4) {
                cVar2.f1620b = z4;
                cVar2.b(z4, cVar2.f1621c);
            }
            c cVar3 = new c(context, looper2, this.f4005w, 2);
            this.f3954B = cVar3;
            boolean z5 = z4 == 2;
            if (cVar3.f1620b != z5) {
                cVar3.f1620b = z5;
                cVar3.c(z5, cVar3.f1621c);
            }
            int i10 = C0084i.f2193c;
            this.f3987g0 = e0.d;
            this.f3976Y = t.f2801c;
            this.f3958F = i9 >= 34 ? new i(this, context) : iVar2;
            this.f3959G = new d(26);
            this.f3960H = new d(26);
            this.f3957E = new z(this, this.x, this.f4005w, c0178m.f4278q, c0178m.f4279r, c0178m.f4280s, c0178m.f4281t);
            d.a(38, this.f3964M).b();
            C0079d c0079d = this.f3977Z;
            d.getClass();
            C cB = X.D.b();
            cB.f2724a = d.f2726a.obtainMessage(31, 0, 0, c0079d);
            cB.b();
            F(1, 3, this.f3977Z);
            F(2, 4, Integer.valueOf(this.f3975X));
            F(2, 5, 0);
            F(1, 9, Boolean.valueOf(this.f3979b0));
            F(6, 8, this.y);
            F(-1, 16, Integer.valueOf(this.f3984e0));
        } finally {
            this.f3983e.c();
        }
    }

    public static long x(e0 e0Var) {
        S s4 = new S();
        Q q4 = new Q();
        e0Var.f4197a.g(e0Var.f4198b.f8058a, q4);
        long j4 = e0Var.f4199c;
        return j4 == -9223372036854775807L ? e0Var.f4197a.m(q4.f2098c, s4, 0L).f2112l : q4.f2099e + j4;
    }

    public static e0 z(e0 e0Var, int i4) {
        e0 e0VarH = e0Var.h(i4);
        return (i4 == 1 || i4 == 4) ? e0VarH.b(false) : e0VarH;
    }

    public final e0 A(e0 e0Var, T t4, Pair pair) {
        List list;
        a.i(t4.p() || pair != null);
        T t5 = e0Var.f4197a;
        long jL = l(e0Var);
        e0 e0VarJ = e0Var.j(t4);
        if (t4.p()) {
            p072r0.B b5 = e0.u;
            long jM = G.M(this.f3995k0);
            e0 e0VarC = e0VarJ.d(b5, jM, jM, jM, 0L, k0.d, this.f3980c, p091v2.a0.f8942o).c(b5);
            e0VarC.f4210q = e0VarC.f4212s;
            return e0VarC;
        }
        Object obj = e0VarJ.f4198b.f8058a;
        boolean zEquals = obj.equals(pair.first);
        p072r0.B b6 = !zEquals ? new p072r0.B(pair.first) : e0VarJ.f4198b;
        long jLongValue = ((Long) pair.second).longValue();
        long jM2 = G.M(jL);
        if (!t5.p()) {
            jM2 -= t5.g(obj, this.f3999p).f2099e;
            if (zEquals && jM2 - jLongValue == 1 && jM2 == t5.g(obj, this.f3999p).d) {
                jM2--;
            }
        }
        if (!zEquals || jLongValue < jM2) {
            p072r0.B b7 = b6;
            a.u(!b7.b());
            k0 k0Var = !zEquals ? k0.d : e0VarJ.f4202h;
            v vVar = !zEquals ? this.f3980c : e0VarJ.f4203i;
            if (zEquals) {
                list = e0VarJ.f4204j;
            } else {
                p091v2.G g = I.f8912l;
                list = p091v2.a0.f8942o;
            }
            e0 e0VarC2 = e0VarJ.d(b7, jLongValue, jLongValue, jLongValue, 0L, k0Var, vVar, list).c(b7);
            e0VarC2.f4210q = jLongValue;
            return e0VarC2;
        }
        if (jLongValue != jM2) {
            p072r0.B b8 = b6;
            a.u(!b8.b());
            long jMax = Math.max(0L, e0VarJ.f4211r - (jLongValue - jM2));
            long j4 = e0VarJ.f4210q;
            if (e0VarJ.f4205k.equals(e0VarJ.f4198b)) {
                j4 = jLongValue + jMax;
            }
            e0 e0VarD = e0VarJ.d(b8, jLongValue, jLongValue, jLongValue, jMax, e0VarJ.f4202h, e0VarJ.f4203i, e0VarJ.f4204j);
            e0VarD.f4210q = j4;
            return e0VarD;
        }
        int iB = t4.b(e0VarJ.f4205k.f8058a);
        if (iB != -1 && t4.f(iB, this.f3999p, false).f2098c == t4.g(b6.f8058a, this.f3999p).f2098c) {
            return e0VarJ;
        }
        t4.g(b6.f8058a, this.f3999p);
        long jA = b6.b() ? this.f3999p.a(b6.f8059b, b6.f8060c) : this.f3999p.d;
        p072r0.B b9 = b6;
        e0 e0VarC3 = e0VarJ.d(b9, e0VarJ.f4212s, e0VarJ.f4212s, e0VarJ.d, jA - e0VarJ.f4212s, e0VarJ.f4202h, e0VarJ.f4203i, e0VarJ.f4204j).c(b9);
        e0VarC3.f4210q = jA;
        return e0VarC3;
    }

    public final Pair B(T t4, int i4, long j4) {
        if (t4.p()) {
            this.f3993j0 = i4;
            if (j4 == -9223372036854775807L) {
                j4 = 0;
            }
            this.f3995k0 = j4;
            return null;
        }
        if (i4 == -1 || i4 >= t4.o()) {
            i4 = t4.a(false);
            j4 = G.Z(t4.m(i4, (S) this.f381b, 0L).f2112l);
        }
        return t4.i((S) this.f381b, this.f3999p, i4, G.M(j4));
    }

    public final void C(final int i4, final int i5) {
        t tVar = this.f3976Y;
        if (i4 == tVar.f2802a && i5 == tVar.f2803b) {
            return;
        }
        this.f3976Y = new t(i4, i5);
        this.n.e(24, new k() { // from class: b0.r
            @Override // X.k
            public final void invoke(Object obj) {
                ((L) obj).A(i4, i5);
            }
        });
        F(2, 14, new t(i4, i5));
    }

    public final void D() {
        N();
        e0 e0Var = this.f3991i0;
        if (e0Var.f4200e != 1) {
            return;
        }
        e0 e0VarF = e0Var.f(null);
        e0 e0VarZ = z(e0VarF, e0VarF.f4197a.p() ? 4 : 2);
        this.f3962J++;
        X.D d = this.f3997m.f4073r;
        d.getClass();
        C cB = X.D.b();
        cB.f2724a = d.f2726a.obtainMessage(29);
        cB.b();
        L(e0VarZ, 1, false, 5, -9223372036854775807L, -1);
    }

    public final void E() {
        SurfaceHolder surfaceHolder = this.f3973V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.x);
            this.f3973V = null;
        }
    }

    public final void F(int i4, int i5, Object obj) {
        L l3;
        AbstractC0166a[] abstractC0166aArr = this.f3988h;
        int length = abstractC0166aArr.length;
        int i6 = 0;
        while (true) {
            l3 = this.f3997m;
            if (i6 >= length) {
                break;
            }
            AbstractC0166a abstractC0166a = abstractC0166aArr[i6];
            if (i4 == -1 || abstractC0166a.f4140l == i4) {
                int iT = t(this.f3991i0);
                T t4 = this.f3991i0.f4197a;
                if (iT == -1) {
                    iT = 0;
                }
                i0 i0Var = new i0(l3, abstractC0166a, t4, iT, l3.f4075t);
                a.u(!i0Var.f4243f);
                i0Var.f4241c = i5;
                a.u(!i0Var.f4243f);
                i0Var.d = obj;
                i0Var.b();
            }
            i6++;
        }
        for (AbstractC0166a abstractC0166a2 : this.f3990i) {
            if (abstractC0166a2 != null && (i4 == -1 || abstractC0166a2.f4140l == i4)) {
                int iT2 = t(this.f3991i0);
                T t5 = this.f3991i0.f4197a;
                if (iT2 == -1) {
                    iT2 = 0;
                }
                i0 i0Var2 = new i0(l3, abstractC0166a2, t5, iT2, l3.f4075t);
                a.u(!i0Var2.f4243f);
                i0Var2.f4241c = i5;
                a.u(!i0Var2.f4243f);
                i0Var2.d = obj;
                i0Var2.b();
            }
        }
    }

    public final void G(Surface surface) {
        Object obj = this.f3971T;
        boolean zB = true;
        boolean z4 = (obj == null || obj == surface) ? false : true;
        long j4 = z4 ? this.f3955C : -9223372036854775807L;
        L l3 = this.f3997m;
        if (!l3.f4044T && l3.f4075t.getThread().isAlive()) {
            C0131f c0131f = new C0131f(l3.f4078z);
            l3.f4073r.a(30, new Pair(surface, c0131f)).b();
            if (j4 != -9223372036854775807L) {
                zB = c0131f.b(j4);
            }
        }
        if (z4) {
            Object obj2 = this.f3971T;
            Surface surface2 = this.f3972U;
            if (obj2 == surface2) {
                surface2.release();
                this.f3972U = null;
            }
        }
        this.f3971T = surface;
        if (zB) {
            return;
        }
        I(new C0175j(2, new Q1.a("Detaching surface timed out."), 1003));
    }

    public final void H(Surface surface) {
        N();
        E();
        G(surface);
        int i4 = surface == null ? 0 : -1;
        C(i4, i4);
    }

    public final void I(C0175j c0175j) {
        e0 e0Var = this.f3991i0;
        e0 e0VarC = e0Var.c(e0Var.f4198b);
        e0VarC.f4210q = e0VarC.f4212s;
        e0VarC.f4211r = 0L;
        e0 e0VarF = z(e0VarC, 1).f(c0175j);
        this.f3962J++;
        X.D d = this.f3997m.f4073r;
        d.getClass();
        C cB = X.D.b();
        cB.f2724a = d.f2726a.obtainMessage(6);
        cB.b();
        L(e0VarF, 0, false, 5, -9223372036854775807L, -1);
    }

    public final void J() {
        int iK;
        int iE;
        K k4 = this.f3968Q;
        String str = G.f2730a;
        E e5 = this.g;
        boolean zY = e5.y();
        S s4 = (S) e5.f381b;
        T tS = e5.s();
        boolean z4 = false;
        boolean z5 = !tS.p() && tS.m(e5.o(), s4, 0L).f2108h;
        T tS2 = e5.s();
        if (tS2.p()) {
            iK = -1;
        } else {
            int iO = e5.o();
            e5.N();
            int i4 = e5.f3961I;
            if (i4 == 1) {
                i4 = 0;
            }
            e5.N();
            iK = tS2.k(iO, i4);
        }
        boolean z6 = iK != -1;
        T tS3 = e5.s();
        if (tS3.p()) {
            iE = -1;
        } else {
            int iO2 = e5.o();
            e5.N();
            int i5 = e5.f3961I;
            if (i5 == 1) {
                i5 = 0;
            }
            e5.N();
            iE = tS3.e(iO2, i5, false);
        }
        boolean z7 = iE != -1;
        T tS4 = e5.s();
        boolean z8 = !tS4.p() && tS4.m(e5.o(), s4, 0L).a();
        T tS5 = e5.s();
        boolean z9 = !tS5.p() && tS5.m(e5.o(), s4, 0L).f2109i;
        boolean zP = e5.s().p();
        l lVar = new l(20);
        C0088m c0088m = (C0088m) lVar.f215l;
        SparseBooleanArray sparseBooleanArray = this.d.f2085a.f2206a;
        c0088m.getClass();
        for (int i6 = 0; i6 < sparseBooleanArray.size(); i6++) {
            a.o(i6, sparseBooleanArray.size());
            c0088m.a(sparseBooleanArray.keyAt(i6));
        }
        boolean z10 = !zY;
        lVar.h(4, z10);
        lVar.h(5, z5 && !zY);
        lVar.h(6, z6 && !zY);
        lVar.h(7, !zP && (z6 || !z8 || z5) && !zY);
        lVar.h(8, z7 && !zY);
        lVar.h(9, !zP && (z7 || (z8 && z9)) && !zY);
        lVar.h(10, z10);
        lVar.h(11, z5 && !zY);
        if (z5 && !zY) {
            z4 = true;
        }
        lVar.h(12, z4);
        K k5 = new K(c0088m.b());
        this.f3968Q = k5;
        if (k5.equals(k4)) {
            return;
        }
        this.n.c(13, new C0183s(this));
    }

    public final void K(int i4, boolean z4) {
        e0 e0VarA = this.f3991i0;
        int i5 = e0VarA.n;
        int i6 = (i5 != 1 || z4) ? 0 : 1;
        if (e0VarA.f4206l == z4 && i5 == i6 && e0VarA.f4207m == i4) {
            return;
        }
        this.f3962J++;
        if (e0VarA.f4209p) {
            e0VarA = e0VarA.a();
        }
        e0 e0VarE = e0VarA.e(i4, i6, z4);
        X.D d = this.f3997m.f4073r;
        d.getClass();
        C cB = X.D.b();
        cB.f2724a = d.f2726a.obtainMessage(1, z4 ? 1 : 0, i4 | (i6 << 4));
        cB.b();
        L(e0VarE, 0, false, 5, -9223372036854775807L, -1);
    }

    public final void L(final e0 e0Var, final int i4, boolean z4, final int i5, long j4, int i6) {
        Pair pair;
        int i7;
        final U.A a4;
        int i8;
        int i9;
        Object obj;
        U.A a5;
        Object obj2;
        long j5;
        long j6;
        long jX;
        long jX2;
        Object obj3;
        U.A a6;
        Object obj4;
        e0 e0Var2 = this.f3991i0;
        this.f3991i0 = e0Var;
        boolean zEquals = e0Var2.f4197a.equals(e0Var.f4197a);
        S s4 = (S) this.f381b;
        Q q4 = this.f3999p;
        T t4 = e0Var2.f4197a;
        p072r0.B b5 = e0Var2.f4198b;
        T t5 = e0Var.f4197a;
        p072r0.B b6 = e0Var.f4198b;
        if (t5.p() && t4.p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (t5.p() != t4.p()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (t4.m(t4.g(b5.f8058a, q4).f2098c, s4, 0L).f2103a.equals(t5.m(t5.g(b6.f8058a, q4).f2098c, s4, 0L).f2103a)) {
            pair = (z4 && i5 == 0 && b5.d < b6.d) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
        } else {
            if (z4 && i5 == 0) {
                i7 = 1;
            } else if (z4 && i5 == 1) {
                i7 = 2;
            } else {
                if (zEquals) {
                    throw new IllegalStateException();
                }
                i7 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i7));
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        final int iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            a4 = e0Var.f4197a.p() ? null : e0Var.f4197a.m(e0Var.f4197a.g(e0Var.f4198b.f8058a, this.f3999p).f2098c, (S) this.f381b, 0L).f2105c;
            this.f3989h0 = D.f2052B;
        } else {
            a4 = null;
        }
        if (zBooleanValue || !e0Var2.f4204j.equals(e0Var.f4204j)) {
            U.C cA = this.f3989h0.a();
            List list = e0Var.f4204j;
            for (int i10 = 0; i10 < list.size(); i10++) {
                F f3 = (F) list.get(i10);
                int i11 = 0;
                while (true) {
                    U.E[] eArr = f3.f2074a;
                    if (i11 < eArr.length) {
                        eArr[i11].c(cA);
                        i11++;
                    }
                }
            }
            this.f3989h0 = new D(cA);
        }
        D dJ = j();
        boolean zEquals2 = dJ.equals(this.f3969R);
        this.f3969R = dJ;
        boolean z5 = e0Var2.f4206l != e0Var.f4206l;
        boolean z6 = e0Var2.f4200e != e0Var.f4200e;
        if (z6 || z5) {
            M();
        }
        boolean z7 = e0Var2.g != e0Var.g;
        if (!zEquals) {
            final int i12 = 0;
            this.n.c(0, new k() { // from class: b0.p
                @Override // X.k
                public final void invoke(Object obj5) {
                    switch (i12) {
                        case 0:
                            T t6 = ((e0) e0Var).f4197a;
                            ((L) obj5).c(i4);
                            break;
                        default:
                            ((L) obj5).s((U.A) e0Var, i4);
                            break;
                    }
                }
            });
        }
        if (z4) {
            Q q5 = new Q();
            if (e0Var2.f4197a.p()) {
                i8 = i6;
                i9 = i8;
                obj = null;
                a5 = null;
                obj2 = null;
            } else {
                Object obj5 = e0Var2.f4198b.f8058a;
                e0Var2.f4197a.g(obj5, q5);
                int i13 = q5.f2098c;
                int iB = e0Var2.f4197a.b(obj5);
                obj = e0Var2.f4197a.m(i13, (S) this.f381b, 0L).f2103a;
                a5 = ((S) this.f381b).f2105c;
                obj2 = obj5;
                i8 = i13;
                i9 = iB;
            }
            if (i5 == 0) {
                if (e0Var2.f4198b.b()) {
                    p072r0.B b7 = e0Var2.f4198b;
                    jX = q5.a(b7.f8059b, b7.f8060c);
                    jX2 = x(e0Var2);
                } else {
                    if (e0Var2.f4198b.f8061e != -1) {
                        jX = x(this.f3991i0);
                    } else {
                        j5 = q5.f2099e;
                        j6 = q5.d;
                        jX = j5 + j6;
                    }
                    jX2 = jX;
                }
            } else if (e0Var2.f4198b.b()) {
                jX = e0Var2.f4212s;
                jX2 = x(e0Var2);
            } else {
                j5 = q5.f2099e;
                j6 = e0Var2.f4212s;
                jX = j5 + j6;
                jX2 = jX;
            }
            long jZ = G.Z(jX);
            long jZ2 = G.Z(jX2);
            p072r0.B b8 = e0Var2.f4198b;
            final M m4 = new M(obj, i8, a5, obj2, i9, jZ, jZ2, b8.f8059b, b8.f8060c);
            S s5 = (S) this.f381b;
            int iO = o();
            int iP = p();
            if (this.f3991i0.f4197a.p()) {
                obj3 = null;
                a6 = null;
                obj4 = null;
            } else {
                e0 e0Var3 = this.f3991i0;
                Object obj6 = e0Var3.f4198b.f8058a;
                e0Var3.f4197a.g(obj6, this.f3999p);
                iP = this.f3991i0.f4197a.b(obj6);
                Object obj7 = this.f3991i0.f4197a.m(iO, s5, 0L).f2103a;
                a6 = s5.f2105c;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i14 = iP;
            long jZ3 = G.Z(j4);
            long jZ4 = this.f3991i0.f4198b.b() ? G.Z(x(this.f3991i0)) : jZ3;
            p072r0.B b9 = this.f3991i0.f4198b;
            final M m5 = new M(obj3, iO, a6, obj4, i14, jZ3, jZ4, b9.f8059b, b9.f8060c);
            this.n.c(11, new k() { // from class: b0.v
                @Override // X.k
                public final void invoke(Object obj8) {
                    L l3 = (L) obj8;
                    l3.getClass();
                    l3.w(i5, m4, m5);
                }
            });
        } else {
            zBooleanValue = zBooleanValue;
            zEquals2 = zEquals2;
            z6 = z6;
        }
        if (zBooleanValue) {
            final int i15 = 1;
            this.n.c(1, new k() { // from class: b0.p
                @Override // X.k
                public final void invoke(Object obj8) {
                    switch (i15) {
                        case 0:
                            T t6 = ((e0) a4).f4197a;
                            ((L) obj8).c(iIntValue);
                            break;
                        default:
                            ((L) obj8).s((U.A) a4, iIntValue);
                            break;
                    }
                }
            });
        }
        if (e0Var2.f4201f != e0Var.f4201f) {
            final int i16 = 7;
            this.n.c(10, new k() { // from class: b0.q
                @Override // X.k
                public final void invoke(Object obj8) {
                    L l3 = (L) obj8;
                    switch (i16) {
                        case 0:
                            e0 e0Var4 = e0Var;
                            boolean z8 = e0Var4.g;
                            l3.getClass();
                            l3.j(e0Var4.g);
                            break;
                        case 1:
                            e0 e0Var5 = e0Var;
                            l3.n(e0Var5.f4200e, e0Var5.f4206l);
                            break;
                        case 2:
                            l3.u(e0Var.f4200e);
                            break;
                        case 3:
                            e0 e0Var6 = e0Var;
                            l3.p(e0Var6.f4207m, e0Var6.f4206l);
                            break;
                        case 4:
                            l3.b(e0Var.n);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            l3.F(e0Var.m());
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            l3.i(e0Var.f4208o);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            l3.B(e0Var.f4201f);
                            break;
                        case 8:
                            l3.r(e0Var.f4201f);
                            break;
                        default:
                            l3.m(e0Var.f4203i.d);
                            break;
                    }
                }
            });
            if (e0Var.f4201f != null) {
                final int i17 = 8;
                this.n.c(10, new k() { // from class: b0.q
                    @Override // X.k
                    public final void invoke(Object obj8) {
                        L l3 = (L) obj8;
                        switch (i17) {
                            case 0:
                                e0 e0Var4 = e0Var;
                                boolean z8 = e0Var4.g;
                                l3.getClass();
                                l3.j(e0Var4.g);
                                break;
                            case 1:
                                e0 e0Var5 = e0Var;
                                l3.n(e0Var5.f4200e, e0Var5.f4206l);
                                break;
                            case 2:
                                l3.u(e0Var.f4200e);
                                break;
                            case 3:
                                e0 e0Var6 = e0Var;
                                l3.p(e0Var6.f4207m, e0Var6.f4206l);
                                break;
                            case 4:
                                l3.b(e0Var.n);
                                break;
                            case j.STRING_FIELD_NUMBER /* 5 */:
                                l3.F(e0Var.m());
                                break;
                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                l3.i(e0Var.f4208o);
                                break;
                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                l3.B(e0Var.f4201f);
                                break;
                            case 8:
                                l3.r(e0Var.f4201f);
                                break;
                            default:
                                l3.m(e0Var.f4203i.d);
                                break;
                        }
                    }
                });
            }
        }
        v vVar = e0Var2.f4203i;
        v vVar2 = e0Var.f4203i;
        if (vVar != vVar2) {
            u uVar = this.f3992j;
            Object obj8 = vVar2.f8644e;
            uVar.getClass();
            final int i18 = 9;
            this.n.c(2, new k() { // from class: b0.q
                @Override // X.k
                public final void invoke(Object obj9) {
                    L l3 = (L) obj9;
                    switch (i18) {
                        case 0:
                            e0 e0Var4 = e0Var;
                            boolean z8 = e0Var4.g;
                            l3.getClass();
                            l3.j(e0Var4.g);
                            break;
                        case 1:
                            e0 e0Var5 = e0Var;
                            l3.n(e0Var5.f4200e, e0Var5.f4206l);
                            break;
                        case 2:
                            l3.u(e0Var.f4200e);
                            break;
                        case 3:
                            e0 e0Var6 = e0Var;
                            l3.p(e0Var6.f4207m, e0Var6.f4206l);
                            break;
                        case 4:
                            l3.b(e0Var.n);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            l3.F(e0Var.m());
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            l3.i(e0Var.f4208o);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            l3.B(e0Var.f4201f);
                            break;
                        case 8:
                            l3.r(e0Var.f4201f);
                            break;
                        default:
                            l3.m(e0Var.f4203i.d);
                            break;
                    }
                }
            });
        }
        if (!zEquals2) {
            this.n.c(14, new E0.a(9, this.f3969R));
        }
        if (z7) {
            final int i19 = 0;
            this.n.c(3, new k() { // from class: b0.q
                @Override // X.k
                public final void invoke(Object obj9) {
                    L l3 = (L) obj9;
                    switch (i19) {
                        case 0:
                            e0 e0Var4 = e0Var;
                            boolean z8 = e0Var4.g;
                            l3.getClass();
                            l3.j(e0Var4.g);
                            break;
                        case 1:
                            e0 e0Var5 = e0Var;
                            l3.n(e0Var5.f4200e, e0Var5.f4206l);
                            break;
                        case 2:
                            l3.u(e0Var.f4200e);
                            break;
                        case 3:
                            e0 e0Var6 = e0Var;
                            l3.p(e0Var6.f4207m, e0Var6.f4206l);
                            break;
                        case 4:
                            l3.b(e0Var.n);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            l3.F(e0Var.m());
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            l3.i(e0Var.f4208o);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            l3.B(e0Var.f4201f);
                            break;
                        case 8:
                            l3.r(e0Var.f4201f);
                            break;
                        default:
                            l3.m(e0Var.f4203i.d);
                            break;
                    }
                }
            });
        }
        if (z6 || z5) {
            final int i20 = 1;
            this.n.c(-1, new k() { // from class: b0.q
                @Override // X.k
                public final void invoke(Object obj9) {
                    L l3 = (L) obj9;
                    switch (i20) {
                        case 0:
                            e0 e0Var4 = e0Var;
                            boolean z8 = e0Var4.g;
                            l3.getClass();
                            l3.j(e0Var4.g);
                            break;
                        case 1:
                            e0 e0Var5 = e0Var;
                            l3.n(e0Var5.f4200e, e0Var5.f4206l);
                            break;
                        case 2:
                            l3.u(e0Var.f4200e);
                            break;
                        case 3:
                            e0 e0Var6 = e0Var;
                            l3.p(e0Var6.f4207m, e0Var6.f4206l);
                            break;
                        case 4:
                            l3.b(e0Var.n);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            l3.F(e0Var.m());
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            l3.i(e0Var.f4208o);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            l3.B(e0Var.f4201f);
                            break;
                        case 8:
                            l3.r(e0Var.f4201f);
                            break;
                        default:
                            l3.m(e0Var.f4203i.d);
                            break;
                    }
                }
            });
        }
        if (z6) {
            final int i21 = 2;
            this.n.c(4, new k() { // from class: b0.q
                @Override // X.k
                public final void invoke(Object obj9) {
                    L l3 = (L) obj9;
                    switch (i21) {
                        case 0:
                            e0 e0Var4 = e0Var;
                            boolean z8 = e0Var4.g;
                            l3.getClass();
                            l3.j(e0Var4.g);
                            break;
                        case 1:
                            e0 e0Var5 = e0Var;
                            l3.n(e0Var5.f4200e, e0Var5.f4206l);
                            break;
                        case 2:
                            l3.u(e0Var.f4200e);
                            break;
                        case 3:
                            e0 e0Var6 = e0Var;
                            l3.p(e0Var6.f4207m, e0Var6.f4206l);
                            break;
                        case 4:
                            l3.b(e0Var.n);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            l3.F(e0Var.m());
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            l3.i(e0Var.f4208o);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            l3.B(e0Var.f4201f);
                            break;
                        case 8:
                            l3.r(e0Var.f4201f);
                            break;
                        default:
                            l3.m(e0Var.f4203i.d);
                            break;
                    }
                }
            });
        }
        if (z5 || e0Var2.f4207m != e0Var.f4207m) {
            final int i22 = 3;
            this.n.c(5, new k() { // from class: b0.q
                @Override // X.k
                public final void invoke(Object obj9) {
                    L l3 = (L) obj9;
                    switch (i22) {
                        case 0:
                            e0 e0Var4 = e0Var;
                            boolean z8 = e0Var4.g;
                            l3.getClass();
                            l3.j(e0Var4.g);
                            break;
                        case 1:
                            e0 e0Var5 = e0Var;
                            l3.n(e0Var5.f4200e, e0Var5.f4206l);
                            break;
                        case 2:
                            l3.u(e0Var.f4200e);
                            break;
                        case 3:
                            e0 e0Var6 = e0Var;
                            l3.p(e0Var6.f4207m, e0Var6.f4206l);
                            break;
                        case 4:
                            l3.b(e0Var.n);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            l3.F(e0Var.m());
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            l3.i(e0Var.f4208o);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            l3.B(e0Var.f4201f);
                            break;
                        case 8:
                            l3.r(e0Var.f4201f);
                            break;
                        default:
                            l3.m(e0Var.f4203i.d);
                            break;
                    }
                }
            });
        }
        if (e0Var2.n != e0Var.n) {
            final int i23 = 4;
            this.n.c(6, new k() { // from class: b0.q
                @Override // X.k
                public final void invoke(Object obj9) {
                    L l3 = (L) obj9;
                    switch (i23) {
                        case 0:
                            e0 e0Var4 = e0Var;
                            boolean z8 = e0Var4.g;
                            l3.getClass();
                            l3.j(e0Var4.g);
                            break;
                        case 1:
                            e0 e0Var5 = e0Var;
                            l3.n(e0Var5.f4200e, e0Var5.f4206l);
                            break;
                        case 2:
                            l3.u(e0Var.f4200e);
                            break;
                        case 3:
                            e0 e0Var6 = e0Var;
                            l3.p(e0Var6.f4207m, e0Var6.f4206l);
                            break;
                        case 4:
                            l3.b(e0Var.n);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            l3.F(e0Var.m());
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            l3.i(e0Var.f4208o);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            l3.B(e0Var.f4201f);
                            break;
                        case 8:
                            l3.r(e0Var.f4201f);
                            break;
                        default:
                            l3.m(e0Var.f4203i.d);
                            break;
                    }
                }
            });
        }
        if (e0Var2.m() != e0Var.m()) {
            final int i24 = 5;
            this.n.c(7, new k() { // from class: b0.q
                @Override // X.k
                public final void invoke(Object obj9) {
                    L l3 = (L) obj9;
                    switch (i24) {
                        case 0:
                            e0 e0Var4 = e0Var;
                            boolean z8 = e0Var4.g;
                            l3.getClass();
                            l3.j(e0Var4.g);
                            break;
                        case 1:
                            e0 e0Var5 = e0Var;
                            l3.n(e0Var5.f4200e, e0Var5.f4206l);
                            break;
                        case 2:
                            l3.u(e0Var.f4200e);
                            break;
                        case 3:
                            e0 e0Var6 = e0Var;
                            l3.p(e0Var6.f4207m, e0Var6.f4206l);
                            break;
                        case 4:
                            l3.b(e0Var.n);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            l3.F(e0Var.m());
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            l3.i(e0Var.f4208o);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            l3.B(e0Var.f4201f);
                            break;
                        case 8:
                            l3.r(e0Var.f4201f);
                            break;
                        default:
                            l3.m(e0Var.f4203i.d);
                            break;
                    }
                }
            });
        }
        if (!e0Var2.f4208o.equals(e0Var.f4208o)) {
            final int i25 = 6;
            this.n.c(12, new k() { // from class: b0.q
                @Override // X.k
                public final void invoke(Object obj9) {
                    L l3 = (L) obj9;
                    switch (i25) {
                        case 0:
                            e0 e0Var4 = e0Var;
                            boolean z8 = e0Var4.g;
                            l3.getClass();
                            l3.j(e0Var4.g);
                            break;
                        case 1:
                            e0 e0Var5 = e0Var;
                            l3.n(e0Var5.f4200e, e0Var5.f4206l);
                            break;
                        case 2:
                            l3.u(e0Var.f4200e);
                            break;
                        case 3:
                            e0 e0Var6 = e0Var;
                            l3.p(e0Var6.f4207m, e0Var6.f4206l);
                            break;
                        case 4:
                            l3.b(e0Var.n);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            l3.F(e0Var.m());
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            l3.i(e0Var.f4208o);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            l3.B(e0Var.f4201f);
                            break;
                        case 8:
                            l3.r(e0Var.f4201f);
                            break;
                        default:
                            l3.m(e0Var.f4203i.d);
                            break;
                    }
                }
            });
        }
        J();
        this.n.b();
        if (e0Var2.f4209p != e0Var.f4209p) {
            Iterator it = this.f3998o.iterator();
            while (it.hasNext()) {
                ((SurfaceHolderCallbackC0190z) it.next()).f4322k.M();
            }
        }
    }

    public final void M() {
        int iW = w();
        c cVar = this.f3954B;
        c cVar2 = this.f3953A;
        boolean z4 = false;
        if (iW != 1) {
            if (iW == 2 || iW == 3) {
                N();
                boolean z5 = this.f3991i0.f4209p;
                if (v() && !z5) {
                    z4 = true;
                }
                cVar2.d(z4);
                cVar.d(v());
                return;
            }
            if (iW != 4) {
                throw new IllegalStateException();
            }
        }
        cVar2.d(false);
        cVar.d(false);
    }

    public final void N() {
        this.f3983e.a();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.u;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = G.f2730a;
            Locale locale = Locale.US;
            String str2 = "Player is accessed on the wrong thread.\nCurrent thread: '" + name + "'\nExpected thread: '" + name2 + "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread";
            if (this.f3981c0) {
                throw new IllegalStateException(str2);
            }
            AbstractC0126a.t("ExoPlayerImpl", str2, this.f3982d0 ? null : new IllegalStateException());
            this.f3982d0 = true;
        }
    }

    @Override // F0.e
    public final void i(long j4, int i4) {
        N();
        if (i4 == -1) {
            return;
        }
        a.i(i4 >= 0);
        T t4 = this.f3991i0.f4197a;
        if (t4.p() || i4 < t4.o()) {
            f fVar = this.f4003t;
            if (!fVar.f4428i) {
                p011c0.a aVarG = fVar.G();
                fVar.f4428i = true;
                fVar.L(aVarG, -1, new p011c0.c(8));
            }
            this.f3962J++;
            if (y()) {
                AbstractC0126a.s("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                I i5 = new I(this.f3991i0);
                i5.c(1);
                E e5 = this.f3996l.f4307k;
                e5.f3994k.c(new G2.b(16, e5, i5));
                return;
            }
            e0 e0VarH = this.f3991i0;
            int i6 = e0VarH.f4200e;
            if (i6 == 3 || (i6 == 4 && !t4.p())) {
                e0VarH = this.f3991i0.h(2);
            }
            int iO = o();
            e0 e0VarA = A(e0VarH, t4, B(t4, i4, j4));
            this.f3997m.f4073r.a(3, new K(t4, i4, G.M(j4))).b();
            L(e0VarA, 0, true, 1, r(e0VarA), iO);
        }
    }

    public final D j() {
        T tS = s();
        if (tS.p()) {
            return this.f3989h0;
        }
        U.A a4 = tS.m(o(), (S) this.f381b, 0L).f2105c;
        U.C cA = this.f3989h0.a();
        D d = a4.d;
        if (d != null) {
            I i4 = d.f2053A;
            byte[] bArr = d.f2058f;
            CharSequence charSequence = d.f2054a;
            if (charSequence != null) {
                cA.f2032a = charSequence;
            }
            CharSequence charSequence2 = d.f2055b;
            if (charSequence2 != null) {
                cA.f2033b = charSequence2;
            }
            CharSequence charSequence3 = d.f2056c;
            if (charSequence3 != null) {
                cA.f2034c = charSequence3;
            }
            CharSequence charSequence4 = d.d;
            if (charSequence4 != null) {
                cA.d = charSequence4;
            }
            CharSequence charSequence5 = d.f2057e;
            if (charSequence5 != null) {
                cA.f2035e = charSequence5;
            }
            if (bArr != null) {
                Integer num = d.g;
                cA.f2036f = bArr == null ? null : (byte[]) bArr.clone();
                cA.g = num;
            }
            Integer num2 = d.f2059h;
            if (num2 != null) {
                cA.f2037h = num2;
            }
            Integer num3 = d.f2060i;
            if (num3 != null) {
                cA.f2038i = num3;
            }
            Integer num4 = d.f2061j;
            if (num4 != null) {
                cA.f2039j = num4;
            }
            Boolean bool = d.f2062k;
            if (bool != null) {
                cA.f2040k = bool;
            }
            Integer num5 = d.f2063l;
            if (num5 != null) {
                cA.f2041l = num5;
            }
            Integer num6 = d.f2064m;
            if (num6 != null) {
                cA.f2041l = num6;
            }
            Integer num7 = d.n;
            if (num7 != null) {
                cA.f2042m = num7;
            }
            Integer num8 = d.f2065o;
            if (num8 != null) {
                cA.n = num8;
            }
            Integer num9 = d.f2066p;
            if (num9 != null) {
                cA.f2043o = num9;
            }
            Integer num10 = d.f2067q;
            if (num10 != null) {
                cA.f2044p = num10;
            }
            Integer num11 = d.f2068r;
            if (num11 != null) {
                cA.f2045q = num11;
            }
            CharSequence charSequence6 = d.f2069s;
            if (charSequence6 != null) {
                cA.f2046r = charSequence6;
            }
            CharSequence charSequence7 = d.f2070t;
            if (charSequence7 != null) {
                cA.f2047s = charSequence7;
            }
            CharSequence charSequence8 = d.u;
            if (charSequence8 != null) {
                cA.f2048t = charSequence8;
            }
            Integer num12 = d.f2071v;
            if (num12 != null) {
                cA.u = num12;
            }
            Integer num13 = d.f2072w;
            if (num13 != null) {
                cA.f2049v = num13;
            }
            CharSequence charSequence9 = d.x;
            if (charSequence9 != null) {
                cA.f2050w = charSequence9;
            }
            CharSequence charSequence10 = d.y;
            if (charSequence10 != null) {
                cA.x = charSequence10;
            }
            Integer num14 = d.f2073z;
            if (num14 != null) {
                cA.y = num14;
            }
            if (!i4.isEmpty()) {
                cA.f2051z = I.j(i4);
            }
        }
        return new D(cA);
    }

    public final long k() {
        N();
        if (y()) {
            e0 e0Var = this.f3991i0;
            return e0Var.f4205k.equals(e0Var.f4198b) ? G.Z(this.f3991i0.f4210q) : u();
        }
        N();
        if (this.f3991i0.f4197a.p()) {
            return this.f3995k0;
        }
        e0 e0Var2 = this.f3991i0;
        long j4 = 0;
        if (e0Var2.f4205k.d != e0Var2.f4198b.d) {
            return G.Z(e0Var2.f4197a.m(o(), (S) this.f381b, 0L).f2113m);
        }
        long j5 = e0Var2.f4210q;
        if (this.f3991i0.f4205k.b()) {
            e0 e0Var3 = this.f3991i0;
            e0Var3.f4197a.g(e0Var3.f4205k.f8058a, this.f3999p).d(this.f3991i0.f4205k.f8059b);
        } else {
            j4 = j5;
        }
        e0 e0Var4 = this.f3991i0;
        T t4 = e0Var4.f4197a;
        Object obj = e0Var4.f4205k.f8058a;
        Q q4 = this.f3999p;
        t4.g(obj, q4);
        return G.Z(j4 + q4.f2099e);
    }

    public final long l(e0 e0Var) {
        p072r0.B b5 = e0Var.f4198b;
        long j4 = e0Var.f4199c;
        T t4 = e0Var.f4197a;
        if (!b5.b()) {
            return G.Z(r(e0Var));
        }
        Object obj = e0Var.f4198b.f8058a;
        Q q4 = this.f3999p;
        t4.g(obj, q4);
        if (j4 == -9223372036854775807L) {
            return G.Z(t4.m(t(e0Var), (S) this.f381b, 0L).f2112l);
        }
        return G.Z(j4) + G.Z(q4.f2099e);
    }

    public final int m() {
        N();
        if (y()) {
            return this.f3991i0.f4198b.f8059b;
        }
        return -1;
    }

    public final int n() {
        N();
        if (y()) {
            return this.f3991i0.f4198b.f8060c;
        }
        return -1;
    }

    public final int o() {
        N();
        int iT = t(this.f3991i0);
        if (iT == -1) {
            return 0;
        }
        return iT;
    }

    public final int p() {
        N();
        if (!this.f3991i0.f4197a.p()) {
            e0 e0Var = this.f3991i0;
            return e0Var.f4197a.b(e0Var.f4198b.f8058a);
        }
        int i4 = this.f3993j0;
        if (i4 == -1) {
            return 0;
        }
        return i4;
    }

    public final long q() {
        N();
        return G.Z(r(this.f3991i0));
    }

    public final long r(e0 e0Var) {
        if (e0Var.f4197a.p()) {
            return G.M(this.f3995k0);
        }
        long jL = e0Var.f4209p ? e0Var.l() : e0Var.f4212s;
        if (e0Var.f4198b.b()) {
            return jL;
        }
        T t4 = e0Var.f4197a;
        Object obj = e0Var.f4198b.f8058a;
        Q q4 = this.f3999p;
        t4.g(obj, q4);
        return jL + q4.f2099e;
    }

    public final T s() {
        N();
        return this.f3991i0.f4197a;
    }

    public final int t(e0 e0Var) {
        return e0Var.f4197a.p() ? this.f3993j0 : e0Var.f4197a.g(e0Var.f4198b.f8058a, this.f3999p).f2098c;
    }

    public final long u() {
        N();
        if (!y()) {
            T tS = s();
            if (tS.p()) {
                return -9223372036854775807L;
            }
            return G.Z(tS.m(o(), (S) this.f381b, 0L).f2113m);
        }
        e0 e0Var = this.f3991i0;
        p072r0.B b5 = e0Var.f4198b;
        T t4 = e0Var.f4197a;
        Object obj = b5.f8058a;
        Q q4 = this.f3999p;
        t4.g(obj, q4);
        return G.Z(q4.a(b5.f8059b, b5.f8060c));
    }

    public final boolean v() {
        N();
        return this.f3991i0.f4206l;
    }

    public final int w() {
        N();
        return this.f3991i0.f4200e;
    }

    public final boolean y() {
        N();
        return this.f3991i0.f4198b.b();
    }
}
