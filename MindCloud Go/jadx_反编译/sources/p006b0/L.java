package p006b0;

import A2.j;
import G2.b;
import L2.RunnableC0052c;
import L2.b0;
import U.C0076a;
import U.C0079d;
import U.C0091p;
import U.C0097w;
import U.C0098x;
import U.E;
import U.H;
import U.J;
import U.P;
import U.Q;
import U.S;
import U.T;
import V.e;
import X.A;
import X.AbstractC0126a;
import X.B;
import X.C;
import X.C0131f;
import X.D;
import X.G;
import X2.h;
import Z.i;
import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Pair;
import io.sentry.SentryLockReason;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.vendor.Base64;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;
import p000a.a;
import p011c0.f;
import p011c0.m;
import p027g0.c;
import p072r0.AbstractC0314a;
import p072r0.C0315b;
import p072r0.InterfaceC0337y;
import p072r0.InterfaceC0338z;
import p072r0.c0;
import p072r0.e0;
import p072r0.f0;
import p072r0.k0;
import p086u0.p;
import p086u0.r;
import p086u0.u;
import p086u0.v;
import p091v2.F;
import p091v2.I;
import p091v2.a0;
import p098x0.s;
import v0.d;
import v0.g;

/* JADX INFO: loaded from: classes.dex */
public final class L implements Handler.Callback, InterfaceC0337y, g0, s {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final long f4025q0 = G.Z(10000);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C0183s f4026A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final U f4027B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final d0 f4028C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C0170e f4029D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final long f4030E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final m f4031F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final f f4032G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final D f4033H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final boolean f4034I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final e f4035J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final boolean f4036K;
    public o0 L;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f4038N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f4039O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public K f4040P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f4041Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public e0 f4042R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public I f4043S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f4044T;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f4046V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f4047W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f4049Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f4050Z;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f4052b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f4053c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f4054d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f4055e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public K f4056f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f4057g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f4058h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f4059i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f4060j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m0[] f4061k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public C0175j f4062k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AbstractC0166a[] f4063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean[] f4065m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public C0179n f4066m0;
    public final u n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final v f4068o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f4069o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final N f4070p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f4072q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final D f4073r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f0 f4074s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Looper f4075t;
    public final S u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Q f4076v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f4077w;
    public final h x;
    public final ArrayList y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final B f4078z;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f4067n0 = -9223372036854775807L;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f4051a0 = false;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f4045U = false;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public float f4071p0 = 1.0f;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public n0 f4037M = n0.f4290b;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f4064l0 = -9223372036854775807L;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f4048X = -9223372036854775807L;

    public L(Context context, AbstractC0166a[] abstractC0166aArr, AbstractC0166a[] abstractC0166aArr2, u uVar, v vVar, N n, d dVar, int i4, f fVar, o0 o0Var, C0170e c0170e, long j4, Looper looper, B b5, C0183s c0183s, m mVar, C0179n c0179n, final s sVar, boolean z4) {
        Looper looper2;
        this.f4026A = c0183s;
        this.n = uVar;
        this.f4068o = vVar;
        this.f4070p = n;
        this.f4072q = dVar;
        this.f4050Z = i4;
        boolean z5 = false;
        this.L = o0Var;
        this.f4029D = c0170e;
        this.f4030E = j4;
        this.f4078z = b5;
        this.f4031F = mVar;
        this.f4066m0 = c0179n;
        this.f4032G = fVar;
        this.f4036K = z4;
        this.f4077w = ((C0172g) n).n;
        P p2 = T.f2116a;
        e0 e0VarK = e0.k(vVar);
        this.f4042R = e0VarK;
        this.f4043S = new I(e0VarK);
        this.f4063l = new AbstractC0166a[abstractC0166aArr.length];
        this.f4065m = new boolean[abstractC0166aArr.length];
        p pVar = (p) uVar;
        pVar.getClass();
        this.f4061k = new m0[abstractC0166aArr.length];
        boolean z6 = false;
        for (int i5 = 0; i5 < abstractC0166aArr.length; i5++) {
            AbstractC0166a abstractC0166a = abstractC0166aArr[i5];
            abstractC0166a.f4142o = i5;
            abstractC0166a.f4143p = mVar;
            abstractC0166a.f4144q = b5;
            this.f4063l[i5] = abstractC0166a;
            AbstractC0166a abstractC0166a2 = this.f4063l[i5];
            synchronized (abstractC0166a2.f4139k) {
                abstractC0166a2.f4138B = pVar;
            }
            AbstractC0166a abstractC0166a3 = abstractC0166aArr2[i5];
            if (abstractC0166a3 != null) {
                abstractC0166a3.f4142o = i5;
                abstractC0166a3.f4143p = mVar;
                abstractC0166a3.f4144q = b5;
                z6 = true;
            }
            this.f4061k[i5] = new m0(abstractC0166aArr[i5], abstractC0166a3, i5);
        }
        this.f4034I = z6;
        this.x = new h(this, b5);
        this.y = new ArrayList();
        this.u = new S();
        this.f4076v = new Q();
        a.u(uVar.f8639a == null);
        uVar.f8639a = this;
        uVar.f8640b = dVar;
        this.f4060j0 = true;
        D dA = b5.a(looper, null);
        this.f4033H = dA;
        this.f4027B = new U(fVar, dA, new E0.a(15, this), c0179n);
        this.f4028C = new d0(this, fVar, dA, mVar);
        f0 f0Var = new f0();
        f0Var.f4220b = new Object();
        f0Var.f4221c = null;
        f0Var.d = null;
        f0Var.f4219a = 0;
        this.f4074s = f0Var;
        synchronized (f0Var.f4220b) {
            try {
                if (((Looper) f0Var.f4221c) == null) {
                    if (f0Var.f4219a == 0 && ((HandlerThread) f0Var.d) == null) {
                        z5 = true;
                    }
                    a.u(z5);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    f0Var.d = handlerThread;
                    handlerThread.start();
                    f0Var.f4221c = ((HandlerThread) f0Var.d).getLooper();
                }
                f0Var.f4219a++;
                looper2 = (Looper) f0Var.f4221c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f4075t = looper2;
        D dA2 = b5.a(looper2, this);
        this.f4073r = dA2;
        this.f4035J = new e(context, looper2, this);
        dA2.a(35, new s() { // from class: b0.F
            @Override // p098x0.s
            public final void a(long j5, long j6, C0091p c0091p, MediaFormat mediaFormat) {
                L l3 = this.f4007k;
                l3.getClass();
                sVar.a(j5, j6, c0091p, mediaFormat);
                l3.a(j5, j6, c0091p, mediaFormat);
            }
        }).b();
    }

    public static Pair S(T t4, K k4, boolean z4, int i4, boolean z5, S s4, Q q4) {
        int iT;
        T t5 = k4.f4022a;
        if (t4.p()) {
            return null;
        }
        T t6 = t5.p() ? t4 : t5;
        try {
            Pair pairI = t6.i(s4, q4, k4.f4023b, k4.f4024c);
            if (!t4.equals(t6)) {
                if (t4.b(pairI.first) == -1) {
                    if (!z4 || (iT = T(s4, q4, i4, z5, pairI.first, t6, t4)) == -1) {
                        return null;
                    }
                    return t4.i(s4, q4, iT, -9223372036854775807L);
                }
                if (t6.g(pairI.first, q4).f2100f && t6.m(q4.f2098c, s4, 0L).n == t6.b(pairI.first)) {
                    return t4.i(s4, q4, t4.g(pairI.first, q4).f2098c, k4.f4024c);
                }
            }
            return pairI;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(S s4, Q q4, int i4, boolean z4, Object obj, T t4, T t5) {
        T t6 = t4;
        Object obj2 = t6.m(t6.g(obj, q4).f2098c, s4, 0L).f2103a;
        for (int i5 = 0; i5 < t5.o(); i5++) {
            if (t5.m(i5, s4, 0L).f2103a.equals(obj2)) {
                return i5;
            }
        }
        int iB = t6.b(obj);
        int iH = t6.h();
        int iB2 = -1;
        int i6 = 0;
        while (i6 < iH && iB2 == -1) {
            T t7 = t6;
            int iD = t7.d(iB, q4, s4, i4, z4);
            if (iD == -1) {
                break;
            }
            iB2 = t5.b(t7.l(iD));
            i6++;
            t6 = t7;
            iB = iD;
        }
        if (iB2 == -1) {
            return -1;
        }
        return t5.f(iB2, q4, false).f2098c;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, r0.e0, r0.z] */
    public static boolean z(S s4) {
        if (s4 != null) {
            try {
                ?? r4 = s4.f4089a;
                if (s4.f4092e) {
                    for (c0 c0Var : s4.f4091c) {
                        if (c0Var != null) {
                            c0Var.a();
                        }
                    }
                } else {
                    r4.r();
                }
                if ((!s4.f4092e ? 0L : r4.i()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i4, p072r0.B b5) {
        U u = this.f4027B;
        S s4 = u.f4118k;
        if (s4 != null && s4.g.f4102a.equals(b5)) {
            m0 m0Var = this.f4061k[i4];
            S s5 = u.f4118k;
            int i5 = m0Var.d;
            boolean z4 = (i5 == 2 || i5 == 4) && m0Var.d(s5) == m0Var.f4284a;
            boolean z5 = m0Var.d == 3 && m0Var.d(s5) == m0Var.f4286c;
            if (z4 || z5) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object, r0.z] */
    public final void A0() {
        J jD;
        long j4;
        float f3;
        S s4 = this.f4027B.f4116i;
        if (s4 == null) {
            return;
        }
        long j5 = s4.f4092e ? s4.f4089a.j() : -9223372036854775807L;
        if (j5 != -9223372036854775807L) {
            if (!s4.g()) {
                this.f4027B.n(s4);
                u(false);
                C();
            }
            Q(j5, true);
            if (j5 != this.f4042R.f4212s) {
                e0 e0Var = this.f4042R;
                this.f4042R = y(e0Var.f4198b, j5, e0Var.f4199c, j5, true, 5);
            }
        } else {
            h hVar = this.x;
            boolean z4 = s4 != this.f4027B.f4117j;
            p0 p0Var = (p0) hVar.f2953m;
            AbstractC0166a abstractC0166a = (AbstractC0166a) hVar.f2954o;
            if (abstractC0166a == null || abstractC0166a.m() || ((z4 && ((AbstractC0166a) hVar.f2954o).f4145r != 2) || (!((AbstractC0166a) hVar.f2954o).o() && (z4 || ((AbstractC0166a) hVar.f2954o).l())))) {
                hVar.f2951k = true;
                if (hVar.f2952l) {
                    p0Var.f();
                }
            } else {
                Q q4 = (Q) hVar.f2955p;
                q4.getClass();
                long jE = q4.e();
                if (!hVar.f2951k) {
                    p0Var.b(jE);
                    jD = q4.d();
                    if (!jD.equals(p0Var.f4302o)) {
                        p0Var.c(jD);
                        ((L) hVar.n).f4073r.a(16, jD).b();
                    }
                } else if (jE >= p0Var.e()) {
                    hVar.f2951k = false;
                    if (hVar.f2952l) {
                        p0Var.f();
                    }
                    p0Var.b(jE);
                    jD = q4.d();
                    if (!jD.equals(p0Var.f4302o)) {
                        p0Var.c(jD);
                        ((L) hVar.n).f4073r.a(16, jD).b();
                    }
                } else if (p0Var.f4300l) {
                    p0Var.b(p0Var.e());
                    p0Var.f4300l = false;
                }
            }
            long jE2 = hVar.e();
            this.f4057g0 = jE2;
            long j6 = jE2 - s4.f4101p;
            long j7 = this.f4042R.f4212s;
            if (!this.y.isEmpty() && !this.f4042R.f4198b.b()) {
                if (this.f4060j0) {
                    this.f4060j0 = false;
                }
                e0 e0Var2 = this.f4042R;
                e0Var2.f4197a.b(e0Var2.f4198b.f8058a);
                int iMin = Math.min(this.f4059i0, this.y.size());
                if (iMin > 0 && this.y.get(iMin - 1) != null) {
                    throw new ClassCastException();
                }
                if (iMin < this.y.size() && this.y.get(iMin) != null) {
                    throw new ClassCastException();
                }
                this.f4059i0 = iMin;
            }
            if (this.x.a()) {
                boolean z5 = !this.f4043S.f4015c;
                e0 e0Var3 = this.f4042R;
                this.f4042R = y(e0Var3.f4198b, j6, e0Var3.f4199c, j6, z5, 6);
            } else {
                e0 e0Var4 = this.f4042R;
                e0Var4.f4212s = j6;
                e0Var4.f4213t = SystemClock.elapsedRealtime();
            }
        }
        this.f4042R.f4210q = this.f4027B.f4119l.d();
        e0 e0Var5 = this.f4042R;
        e0Var5.f4211r = o(e0Var5.f4210q);
        e0 e0Var6 = this.f4042R;
        if (e0Var6.f4206l && e0Var6.f4200e == 3 && r0(e0Var6.f4197a, e0Var6.f4198b)) {
            e0 e0Var7 = this.f4042R;
            float f5 = 1.0f;
            if (e0Var7.f4208o.f2082a == 1.0f) {
                C0170e c0170e = this.f4029D;
                long jL = l(e0Var7.f4197a, e0Var7.f4198b.f8058a, e0Var7.f4212s);
                long j8 = this.f4042R.f4211r;
                if (c0170e.f4188c != -9223372036854775807L) {
                    long j9 = jL - j8;
                    long j10 = c0170e.f4196m;
                    if (j10 == -9223372036854775807L) {
                        c0170e.f4196m = j9;
                        c0170e.n = 0L;
                    } else {
                        long jMax = Math.max(j9, (long) ((j9 * 9.999871E-4f) + (j10 * 0.999f)));
                        c0170e.f4196m = jMax;
                        c0170e.n = (long) ((9.999871E-4f * Math.abs(j9 - jMax)) + (c0170e.n * 0.999f));
                    }
                    if (c0170e.f4195l != -9223372036854775807L) {
                        j4 = 1000;
                        if (SystemClock.elapsedRealtime() - c0170e.f4195l < 1000) {
                            f5 = c0170e.f4194k;
                        }
                    } else {
                        j4 = 1000;
                    }
                    c0170e.f4195l = SystemClock.elapsedRealtime();
                    long j11 = (c0170e.n * 3) + c0170e.f4196m;
                    if (c0170e.f4191h > j11) {
                        float fM = G.M(j4);
                        f3 = 1.0E-7f;
                        long[] jArr = {j11, c0170e.f4189e, c0170e.f4191h - (((long) ((c0170e.f4194k - 1.0f) * fM)) + ((long) ((c0170e.f4192i - 1.0f) * fM)))};
                        long j12 = jArr[0];
                        for (int i4 = 1; i4 < 3; i4++) {
                            long j13 = jArr[i4];
                            if (j13 > j12) {
                                j12 = j13;
                            }
                        }
                        c0170e.f4191h = j12;
                    } else {
                        f3 = 1.0E-7f;
                        long jK = G.k(jL - ((long) (Math.max(0.0f, c0170e.f4194k - 1.0f) / 1.0E-7f)), c0170e.f4191h, j11);
                        c0170e.f4191h = jK;
                        long j14 = c0170e.g;
                        if (j14 != -9223372036854775807L && jK > j14) {
                            c0170e.f4191h = j14;
                        }
                    }
                    long j15 = jL - c0170e.f4191h;
                    if (Math.abs(j15) < c0170e.f4186a) {
                        c0170e.f4194k = 1.0f;
                    } else {
                        c0170e.f4194k = G.i((f3 * j15) + 1.0f, c0170e.f4193j, c0170e.f4192i);
                    }
                    f5 = c0170e.f4194k;
                }
                if (this.x.d().f2082a != f5) {
                    J j16 = new J(f5, this.f4042R.f4208o.f2083b);
                    this.f4073r.d(16);
                    this.x.c(j16);
                    x(this.f4042R.f4208o, this.x.d().f2082a, false, false);
                }
            }
        }
    }

    public final boolean B() {
        S s4 = this.f4027B.f4116i;
        long j4 = s4.g.f4105e;
        if (s4.f4092e) {
            return j4 == -9223372036854775807L || this.f4042R.f4212s < j4 || !q0();
        }
        return false;
    }

    public final void B0(T t4, p072r0.B b5, T t5, p072r0.B b6, long j4, boolean z4) {
        boolean zR0 = r0(t4, b5);
        Object obj = b5.f8058a;
        if (!zR0) {
            J j5 = b5.b() ? J.d : this.f4042R.f4208o;
            h hVar = this.x;
            if (hVar.d().equals(j5)) {
                return;
            }
            this.f4073r.d(16);
            hVar.c(j5);
            x(this.f4042R.f4208o, j5.f2082a, false, false);
            return;
        }
        Q q4 = this.f4076v;
        int i4 = t4.g(obj, q4).f2098c;
        S s4 = this.u;
        t4.n(i4, s4);
        C0097w c0097w = s4.f2110j;
        C0170e c0170e = this.f4029D;
        c0170e.getClass();
        c0170e.f4188c = G.M(c0097w.f2284a);
        c0170e.f4190f = G.M(c0097w.f2285b);
        c0170e.g = G.M(c0097w.f2286c);
        float f3 = c0097w.d;
        if (f3 == -3.4028235E38f) {
            f3 = 0.97f;
        }
        c0170e.f4193j = f3;
        float f5 = c0097w.f2287e;
        if (f5 == -3.4028235E38f) {
            f5 = 1.03f;
        }
        c0170e.f4192i = f5;
        if (f3 == 1.0f && f5 == 1.0f) {
            c0170e.f4188c = -9223372036854775807L;
        }
        c0170e.a();
        if (j4 != -9223372036854775807L) {
            c0170e.d = l(t4, obj, j4);
            c0170e.a();
            return;
        }
        if (!Objects.equals(!t5.p() ? t5.m(t5.g(b6.f8058a, q4).f2098c, s4, 0L).f2103a : null, s4.f2103a) || z4) {
            c0170e.d = -9223372036854775807L;
            c0170e.a();
        }
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object, r0.z] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, r0.e0] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, r0.e0] */
    public final void C() {
        boolean zB;
        if (z(this.f4027B.f4119l)) {
            S s4 = this.f4027B.f4119l;
            long jO = o(!s4.f4092e ? 0L : s4.f4089a.i());
            S s5 = this.f4027B.f4116i;
            long j4 = r0(this.f4042R.f4197a, s4.g.f4102a) ? this.f4029D.f4191h : -9223372036854775807L;
            m mVar = this.f4031F;
            T t4 = this.f4042R.f4197a;
            p072r0.B b5 = s4.g.f4102a;
            float f3 = this.x.d().f2082a;
            boolean z4 = this.f4042R.f4206l;
            M m4 = new M(mVar, t4, b5, jO, f3, this.f4047W, j4);
            zB = ((C0172g) this.f4070p).b(m4);
            S s6 = this.f4027B.f4116i;
            if (!zB && s6.f4092e && jO < 500000 && this.f4077w > 0) {
                s6.f4089a.v(this.f4042R.f4212s);
                zB = ((C0172g) this.f4070p).b(m4);
            }
        } else {
            zB = false;
        }
        this.f4049Y = zB;
        if (zB) {
            S s7 = this.f4027B.f4119l;
            s7.getClass();
            O o4 = new O();
            o4.f4083a = this.f4057g0 - s7.f4101p;
            float f5 = this.x.d().f2082a;
            a.i(f5 > 0.0f || f5 == -3.4028235E38f);
            o4.f4084b = f5;
            long j5 = this.f4048X;
            a.i(j5 >= 0 || j5 == -9223372036854775807L);
            o4.f4085c = j5;
            P p2 = new P(o4);
            a.u(s7.f4099m == null);
            s7.f4089a.s(p2);
        }
        v0();
    }

    public final void C0(boolean z4, boolean z5) {
        long jElapsedRealtime;
        this.f4047W = z4;
        if (!z4 || z5) {
            jElapsedRealtime = -9223372036854775807L;
        } else {
            this.f4078z.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.f4048X = jElapsedRealtime;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, r0.e0, r0.z] */
    public final void D() {
        U u = this.f4027B;
        u.k();
        S s4 = u.f4120m;
        if (s4 != null) {
            ?? r4 = s4.f4089a;
            if ((!s4.d || s4.f4092e) && !r4.c()) {
                T t4 = this.f4042R.f4197a;
                if (s4.f4092e) {
                    r4.q();
                }
                Iterator it = ((C0172g) this.f4070p).f4235p.values().iterator();
                while (it.hasNext()) {
                    if (((C0171f) it.next()).f4215b) {
                        return;
                    }
                }
                if (!s4.d) {
                    long j4 = s4.g.f4103b;
                    s4.d = true;
                    r4.m(this, j4);
                    return;
                }
                O o4 = new O();
                o4.f4083a = this.f4057g0 - s4.f4101p;
                float f3 = this.x.d().f2082a;
                a.i(f3 > 0.0f || f3 == -3.4028235E38f);
                o4.f4084b = f3;
                long j5 = this.f4048X;
                a.i(j5 >= 0 || j5 == -9223372036854775807L);
                o4.f4085c = j5;
                P p2 = new P(o4);
                a.u(s4.f4099m == null);
                r4.s(p2);
            }
        }
    }

    public final void E() {
        I i4 = this.f4043S;
        e0 e0Var = this.f4042R;
        boolean z4 = i4.f4014b | (((e0) i4.f4016e) != e0Var);
        i4.f4014b = z4;
        i4.f4016e = e0Var;
        if (z4) {
            E e5 = this.f4026A.f4307k;
            e5.f3994k.c(new b(16, e5, i4));
            this.f4043S = new I(this.f4042R);
        }
    }

    public final void F(int i4) {
        m0 m0Var = this.f4061k[i4];
        try {
            S s4 = this.f4027B.f4116i;
            s4.getClass();
            AbstractC0166a abstractC0166aD = m0Var.d(s4);
            abstractC0166aD.getClass();
            c0 c0Var = abstractC0166aD.f4146s;
            c0Var.getClass();
            c0Var.a();
        } catch (IOException | RuntimeException e5) {
            int i5 = m0Var.f4284a.f4140l;
            if (i5 != 3 && i5 != 5) {
                throw e5;
            }
            v vVar = this.f4027B.f4116i.f4100o;
            AbstractC0126a.f("ExoPlayerImplInternal", "Disabling track due to error: " + C0091p.c(vVar.f8643c[i4].k()), e5);
            v vVar2 = new v((l0[]) vVar.f8642b.clone(), (r[]) vVar.f8643c.clone(), vVar.d, vVar.f8644e);
            vVar2.f8642b[i4] = null;
            vVar2.f8643c[i4] = null;
            h(i4);
            S s5 = this.f4027B.f4116i;
            s5.a(vVar2, this.f4042R.f4212s, false, new boolean[s5.f4096j.length]);
        }
    }

    public final void G(int i4, boolean z4) {
        boolean[] zArr = this.f4065m;
        if (zArr[i4] != z4) {
            zArr[i4] = z4;
            this.f4033H.c(new RunnableC0052c(this, i4, z4));
        }
    }

    public final void H() throws Throwable {
        v(this.f4028C.b(), true);
    }

    public final void I() {
        this.f4043S.c(1);
        throw null;
    }

    public final void J() {
        this.f4043S.c(1);
        O(false, false, false, true);
        C0172g c0172g = (C0172g) this.f4070p;
        ConcurrentHashMap concurrentHashMap = c0172g.f4235p;
        long id = Thread.currentThread().getId();
        long j4 = c0172g.f4236q;
        a.t("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j4 == -1 || j4 == id);
        c0172g.f4236q = id;
        m mVar = this.f4031F;
        C0171f c0171f = (C0171f) concurrentHashMap.get(mVar);
        if (c0171f == null) {
            C0171f c0171f2 = new C0171f();
            c0171f2.f4214a = 1;
            concurrentHashMap.put(mVar, c0171f2);
        } else {
            c0171f.f4214a++;
        }
        C0171f c0171f3 = (C0171f) concurrentHashMap.get(mVar);
        c0171f3.getClass();
        Integer num = (Integer) c0172g.f4234o.get(mVar.f4467a);
        int iIntValue = (num == null || num.intValue() == -1) ? c0172g.f4232l : num.intValue();
        if (iIntValue == -1) {
            iIntValue = 13107200;
        }
        c0171f3.f4216c = iIntValue;
        c0171f3.f4215b = false;
        m0(this.f4042R.f4197a.p() ? 4 : 2);
        e0 e0Var = this.f4042R;
        boolean z4 = e0Var.f4206l;
        z0(this.f4035J.d(e0Var.f4200e, z4), e0Var.n, e0Var.f4207m, z4);
        g gVar = (g) this.f4072q;
        gVar.getClass();
        d0 d0Var = this.f4028C;
        ArrayList arrayList = d0Var.f4177b;
        a.u(!d0Var.f4184k);
        d0Var.f4185l = gVar;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            c0 c0Var = (c0) arrayList.get(i4);
            d0Var.e(c0Var);
            d0Var.g.add(c0Var);
        }
        d0Var.f4184k = true;
        this.f4073r.e(2);
    }

    public final void K(C0131f c0131f) {
        f0 f0Var = this.f4074s;
        D d = this.f4073r;
        try {
            O(true, false, true, false);
            L();
            N n = this.f4070p;
            m mVar = this.f4031F;
            C0172g c0172g = (C0172g) n;
            ConcurrentHashMap concurrentHashMap = c0172g.f4235p;
            C0171f c0171f = (C0171f) concurrentHashMap.get(mVar);
            if (c0171f != null) {
                int i4 = c0171f.f4214a - 1;
                c0171f.f4214a = i4;
                if (i4 == 0) {
                    concurrentHashMap.remove(mVar);
                    c0172g.c();
                }
            }
            if (c0172g.f4235p.isEmpty()) {
                c0172g.f4236q = -1L;
            }
            e eVar = this.f4035J;
            eVar.f2423c = null;
            eVar.a();
            eVar.c(0);
            this.n.a();
            m0(1);
        } finally {
            d.f2726a.removeCallbacksAndMessages(null);
            f0Var.d();
            c0131f.c();
        }
    }

    public final void L() {
        for (int i4 = 0; i4 < this.f4061k.length; i4++) {
            AbstractC0166a abstractC0166a = this.f4063l[i4];
            synchronized (abstractC0166a.f4139k) {
                abstractC0166a.f4138B = null;
            }
            m0 m0Var = this.f4061k[i4];
            AbstractC0166a abstractC0166a2 = m0Var.f4284a;
            a.u(abstractC0166a2.f4145r == 0);
            abstractC0166a2.s();
            m0Var.f4287e = false;
            AbstractC0166a abstractC0166a3 = m0Var.f4286c;
            if (abstractC0166a3 != null) {
                a.u(abstractC0166a3.f4145r == 0);
                abstractC0166a3.s();
                m0Var.f4288f = false;
            }
        }
    }

    public final void M(int i4, int i5, f0 f0Var) throws Throwable {
        this.f4043S.c(1);
        d0 d0Var = this.f4028C;
        d0Var.getClass();
        a.i(i4 >= 0 && i4 <= i5 && i5 <= d0Var.f4177b.size());
        d0Var.f4183j = f0Var;
        d0Var.g(i4, i5);
        v(d0Var.b(), false);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0164  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public final void N() {
        int i4;
        int i5;
        float f3 = this.x.d().f2082a;
        U u = this.f4027B;
        S s4 = u.f4116i;
        S s5 = u.f4117j;
        v vVar = null;
        S s6 = s4;
        boolean z4 = true;
        while (s6 != null && s6.f4092e) {
            e0 e0Var = this.f4042R;
            v vVarJ = s6.j(f3, e0Var.f4197a, e0Var.f4206l);
            v vVar2 = s6 == this.f4027B.f4116i ? vVarJ : vVar;
            v vVar3 = s6.f4100o;
            r[] rVarArr = vVarJ.f8643c;
            if (vVar3 != null && vVar3.f8643c.length == rVarArr.length) {
                int i6 = 0;
                while (true) {
                    if (i6 >= rVarArr.length) {
                        if (s6 == s5) {
                            z4 = false;
                        }
                        s6 = s6.f4099m;
                        vVar = vVar2;
                    } else if (vVarJ.a(vVar3, i6)) {
                        i6++;
                    }
                }
            }
            if (!z4) {
                i4 = 4;
                this.f4027B.n(s6);
                if (s6.f4092e) {
                    long jMax = Math.max(s6.g.f4103b, this.f4057g0 - s6.f4101p);
                    if (this.f4034I && d() && this.f4027B.f4118k == s6) {
                        g();
                    }
                    i5 = 4;
                    s6.a(vVarJ, jMax, false, new boolean[s6.f4096j.length]);
                }
                u(true);
                if (this.f4042R.f4200e != i5) {
                    C();
                    A0();
                    this.f4073r.e(2);
                    return;
                }
                return;
            }
            U u4 = this.f4027B;
            S s7 = u4.f4116i;
            boolean z5 = (u4.n(s7) & 1) != 0;
            boolean[] zArr = new boolean[this.f4061k.length];
            vVar2.getClass();
            long jA = s7.a(vVar2, this.f4042R.f4212s, z5, zArr);
            e0 e0Var2 = this.f4042R;
            boolean z6 = (e0Var2.f4200e == 4 || jA == e0Var2.f4212s) ? false : true;
            e0 e0Var3 = this.f4042R;
            i4 = 4;
            this.f4042R = y(e0Var3.f4198b, jA, e0Var3.f4199c, e0Var3.d, z6, 5);
            if (z6) {
                Q(jA, true);
            }
            g();
            boolean[] zArr2 = new boolean[this.f4061k.length];
            int i7 = 0;
            while (true) {
                m0[] m0VarArr = this.f4061k;
                if (i7 >= m0VarArr.length) {
                    break;
                }
                int iC = m0VarArr[i7].c();
                zArr2[i7] = this.f4061k[i7].g();
                m0 m0Var = this.f4061k[i7];
                c0 c0Var = s7.f4091c[i7];
                h hVar = this.x;
                long j4 = this.f4057g0;
                boolean z7 = zArr[i7];
                AbstractC0166a abstractC0166a = m0Var.f4284a;
                if (m0.h(abstractC0166a)) {
                    if (c0Var != abstractC0166a.f4146s) {
                        m0Var.a(abstractC0166a, hVar);
                    } else if (z7) {
                        abstractC0166a.B(j4, false, true);
                    }
                }
                AbstractC0166a abstractC0166a2 = m0Var.f4286c;
                if (abstractC0166a2 != null && m0.h(abstractC0166a2)) {
                    if (c0Var != abstractC0166a2.f4146s) {
                        m0Var.a(abstractC0166a2, hVar);
                    } else if (z7) {
                        abstractC0166a2.B(j4, false, true);
                    }
                }
                if (iC - this.f4061k[i7].c() > 0) {
                    G(i7, false);
                }
                this.f4055e0 -= iC - this.f4061k[i7].c();
                i7++;
            }
            k(zArr2, this.f4057g0);
            s7.f4094h = true;
            i5 = i4;
            u(true);
            if (this.f4042R.f4200e != i5) {
                C();
                A0();
                this.f4073r.e(2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0137  */
    /* JADX WARN: Code duplicated, block: B:62:0x0139  */
    /* JADX WARN: Code duplicated, block: B:64:0x013e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0143  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148  */
    /* JADX WARN: Code duplicated, block: B:70:0x014d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0152  */
    /* JADX WARN: Code duplicated, block: B:74:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180  */
    /* JADX WARN: Code duplicated, block: B:79:0x018a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0198 A[LOOP:3: B:80:0x0190->B:82:0x0198, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x01bf  */
    public final void O(boolean z4, boolean z5, boolean z6, boolean z7) {
        long j4;
        long j5;
        long j6;
        boolean z8;
        T k0Var;
        p072r0.B b5;
        e0 e0Var;
        C0175j c0175j;
        k0 k0Var2;
        v vVar;
        List list;
        U u;
        int i4;
        this.f4073r.d(2);
        this.f4039O = false;
        if (this.f4040P != null) {
            this.f4043S.c(1);
            this.f4040P = null;
        }
        this.f4062k0 = null;
        C0(false, true);
        h hVar = this.x;
        hVar.f2952l = false;
        p0 p0Var = (p0) hVar.f2953m;
        if (p0Var.f4300l) {
            p0Var.b(p0Var.e());
            p0Var.f4300l = false;
        }
        this.f4057g0 = 1000000000000L;
        for (int i5 = 0; i5 < this.f4061k.length; i5++) {
            try {
                h(i5);
            } catch (C0175j e5) {
                e = e5;
                AbstractC0126a.f("ExoPlayerImplInternal", "Disable failed.", e);
            } catch (RuntimeException e6) {
                e = e6;
                AbstractC0126a.f("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.f4067n0 = -9223372036854775807L;
        if (z4) {
            for (m0 m0Var : this.f4061k) {
                try {
                    m0Var.k();
                } catch (RuntimeException e7) {
                    AbstractC0126a.f("ExoPlayerImplInternal", "Reset failed.", e7);
                }
            }
        }
        this.f4055e0 = 0;
        e0 e0Var2 = this.f4042R;
        p072r0.B b6 = e0Var2.f4198b;
        long j7 = e0Var2.f4212s;
        if (this.f4042R.f4198b.b()) {
            j4 = this.f4042R.f4199c;
        } else {
            e0 e0Var3 = this.f4042R;
            Q q4 = this.f4076v;
            p072r0.B b7 = e0Var3.f4198b;
            T t4 = e0Var3.f4197a;
            if (t4.p() || t4.g(b7.f8058a, q4).f2100f) {
                j4 = this.f4042R.f4199c;
            } else {
                j4 = this.f4042R.f4212s;
            }
        }
        if (z5) {
            this.f4056f0 = null;
            Pair pairN = n(this.f4042R.f4197a);
            b6 = (p072r0.B) pairN.first;
            long jLongValue = ((Long) pairN.second).longValue();
            z8 = b6.equals(this.f4042R.f4198b) ? false : true;
            j5 = jLongValue;
            j6 = -9223372036854775807L;
        } else {
            j5 = j7;
            j6 = j4;
            z8 = false;
        }
        this.f4027B.b();
        this.f4049Y = false;
        T t5 = this.f4042R.f4197a;
        if (z6 && (t5 instanceof k0)) {
            k0 k0Var3 = (k0) t5;
            f0 f0Var = this.f4028C.f4183j;
            T[] tArr = k0Var3.f4258h;
            T[] tArr2 = new T[tArr.length];
            for (int i6 = 0; i6 < tArr.length; i6++) {
                tArr2[i6] = new j0(tArr[i6]);
            }
            k0Var = new k0(tArr2, k0Var3.f4259i, f0Var);
            if (b6.f8059b != -1) {
                k0Var.g(b6.f8058a, this.f4076v);
                int i7 = this.f4076v.f2098c;
                S s4 = this.u;
                k0Var.m(i7, s4, 0L);
                if (s4.a()) {
                    b5 = new p072r0.B(b6.d, b6.f8058a);
                }
            }
            e0Var = this.f4042R;
            int i8 = e0Var.f4200e;
            if (z7) {
                c0175j = null;
            } else {
                c0175j = e0Var.f4201f;
            }
            if (z8) {
                k0Var2 = k0.d;
            } else {
                k0Var2 = e0Var.f4202h;
            }
            k0 k0Var4 = k0Var2;
            if (z8) {
                vVar = this.f4068o;
            } else {
                vVar = e0Var.f4203i;
            }
            v vVar2 = vVar;
            if (z8) {
                p091v2.G g = I.f8912l;
                list = a0.f8942o;
            } else {
                list = e0Var.f4204j;
            }
            this.f4042R = new e0(k0Var, b5, j6, j5, i8, c0175j, false, k0Var4, vVar2, list, b5, e0Var.f4206l, e0Var.f4207m, e0Var.n, e0Var.f4208o, j5, 0L, j5, 0L, false);
            if (z6) {
                u = this.f4027B;
                if (!u.f4123q.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (i4 = 0; i4 < u.f4123q.size(); i4++) {
                        ((S) u.f4123q.get(i4)).i();
                    }
                    u.f4123q = arrayList;
                    u.f4120m = null;
                    u.k();
                }
                d0 d0Var = this.f4028C;
                HashMap map = d0Var.f4180f;
                for (b0 b0Var : map.values()) {
                    try {
                        b0Var.f4155a.r(b0Var.f4156b);
                    } catch (RuntimeException e8) {
                        AbstractC0126a.f("MediaSourceList", "Failed to release child source.", e8);
                    }
                    AbstractC0314a abstractC0314a = b0Var.f4155a;
                    a0 a0Var = b0Var.f4157c;
                    abstractC0314a.u(a0Var);
                    b0Var.f4155a.t(a0Var);
                }
                map.clear();
                d0Var.g.clear();
                d0Var.f4184k = false;
            }
        }
        k0Var = t5;
        b5 = b6;
        e0Var = this.f4042R;
        int i9 = e0Var.f4200e;
        if (z7) {
            c0175j = null;
        } else {
            c0175j = e0Var.f4201f;
        }
        if (z8) {
            k0Var2 = k0.d;
        } else {
            k0Var2 = e0Var.f4202h;
        }
        k0 k0Var5 = k0Var2;
        if (z8) {
            vVar = this.f4068o;
        } else {
            vVar = e0Var.f4203i;
        }
        v vVar3 = vVar;
        if (z8) {
            p091v2.G g5 = I.f8912l;
            list = a0.f8942o;
        } else {
            list = e0Var.f4204j;
        }
        this.f4042R = new e0(k0Var, b5, j6, j5, i9, c0175j, false, k0Var5, vVar3, list, b5, e0Var.f4206l, e0Var.f4207m, e0Var.n, e0Var.f4208o, j5, 0L, j5, 0L, false);
        if (z6) {
            u = this.f4027B;
            if (!u.f4123q.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                while (i4 < u.f4123q.size()) {
                    ((S) u.f4123q.get(i4)).i();
                }
                u.f4123q = arrayList2;
                u.f4120m = null;
                u.k();
            }
            d0 d0Var2 = this.f4028C;
            HashMap map2 = d0Var2.f4180f;
            while (r5.hasNext()) {
                b0Var.f4155a.r(b0Var.f4156b);
                AbstractC0314a abstractC0314a2 = b0Var.f4155a;
                a0 a0Var2 = b0Var.f4157c;
                abstractC0314a2.u(a0Var2);
                b0Var.f4155a.t(a0Var2);
            }
            map2.clear();
            d0Var2.g.clear();
            d0Var2.f4184k = false;
        }
    }

    public final void P() {
        S s4 = this.f4027B.f4116i;
        this.f4046V = s4 != null && s4.g.f4108i && this.f4045U;
    }

    public final void Q(long j4, boolean z4) {
        S s4 = this.f4027B.f4116i;
        long j5 = j4 + (s4 == null ? 1000000000000L : s4.f4101p);
        this.f4057g0 = j5;
        ((p0) this.x.f2953m).b(j5);
        for (m0 m0Var : this.f4061k) {
            long j6 = this.f4057g0;
            AbstractC0166a abstractC0166aD = m0Var.d(s4);
            if (abstractC0166aD != null) {
                abstractC0166aD.B(j6, false, z4);
            }
        }
        for (S s5 = r0.f4116i; s5 != null; s5 = s5.f4099m) {
            for (r rVar : s5.f4100o.f8643c) {
                if (rVar != null) {
                    rVar.p();
                }
            }
        }
    }

    public final void R(T t4, T t5) {
        if (t4.p() && t5.p()) {
            return;
        }
        ArrayList arrayList = this.y;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            j.r(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j4) {
        boolean z4 = this.f4038N;
        long jMin = 1000;
        long j5 = f4025q0;
        if (z4) {
            this.f4037M.getClass();
            jMin = this.f4042R.f4200e != 3 ? j5 : 1000L;
            for (m0 m0Var : this.f4061k) {
                long j6 = this.f4057g0;
                long j7 = this.f4058h0;
                AbstractC0166a abstractC0166a = m0Var.f4286c;
                AbstractC0166a abstractC0166a2 = m0Var.f4284a;
                long jI = m0.h(abstractC0166a2) ? abstractC0166a2.i(j6, j7) : Long.MAX_VALUE;
                if (abstractC0166a != null && abstractC0166a.f4145r != 0) {
                    jI = Math.min(jI, abstractC0166a.i(j6, j7));
                }
                jMin = Math.min(jMin, G.Z(jI));
            }
            if (this.f4042R.m()) {
                S s4 = this.f4027B.f4116i;
                S s5 = s4 != null ? s4.f4099m : null;
                if (s5 != null) {
                    if ((G.M(jMin) * this.f4042R.f4208o.f2082a) + this.f4057g0 >= s5.e()) {
                        jMin = Math.min(jMin, j5);
                    }
                }
            }
        } else if (this.f4042R.f4200e != 3 || q0()) {
            jMin = j5;
        }
        this.f4073r.f2726a.sendEmptyMessageAtTime(2, j4 + jMin);
    }

    public final void V(boolean z4) {
        p072r0.B b5 = this.f4027B.f4116i.g.f4102a;
        long jX = X(b5, this.f4042R.f4212s, true, false);
        if (jX != this.f4042R.f4212s) {
            e0 e0Var = this.f4042R;
            this.f4042R = y(b5, jX, e0Var.f4199c, e0Var.d, z4, 5);
        }
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [java.lang.Object, r0.z] */
    public final void W(K k4) throws Throwable {
        long jLongValue;
        long jMax;
        p072r0.B bP;
        long j4;
        boolean z4;
        long j5;
        long j6;
        long jB;
        boolean z5;
        p072r0.B b5;
        long j7;
        long j8;
        e0 e0Var;
        int i4;
        int i5;
        long j9;
        L l3 = this;
        if (l3.f4039O) {
            if (l3.f4040P != null) {
                l3.f4041Q++;
                l3.f4043S.c(1);
            }
            l3.f4040P = k4;
            return;
        }
        l3.f4043S.c(1);
        Pair pairS = S(l3.f4042R.f4197a, k4, true, l3.f4050Z, l3.f4051a0, l3.u, l3.f4076v);
        if (pairS == null) {
            Pair pairN = l3.n(l3.f4042R.f4197a);
            bP = (p072r0.B) pairN.first;
            jLongValue = ((Long) pairN.second).longValue();
            z4 = !l3.f4042R.f4197a.p();
            j4 = 0;
            jMax = -9223372036854775807L;
        } else {
            Object obj = pairS.first;
            jLongValue = ((Long) pairS.second).longValue();
            jMax = k4.f4024c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
            bP = l3.f4027B.p(l3.f4042R.f4197a, obj, jLongValue);
            if (bP.b()) {
                l3.f4042R.f4197a.g(bP.f8058a, l3.f4076v);
                if (l3.f4076v.e(bP.f8059b) == bP.f8060c) {
                    l3.f4076v.g.getClass();
                }
                l3.f4076v.g.a(bP.f8059b).getClass();
                jMax = Math.max(jMax, 0L);
                jLongValue = 0;
                j4 = 0;
            } else {
                j4 = 0;
                if (k4.f4024c != -9223372036854775807L) {
                    z4 = false;
                }
            }
            z4 = true;
        }
        try {
            try {
                if (!l3.f4042R.f4197a.p()) {
                    if (pairS == null) {
                        if (l3.f4042R.f4200e != 1) {
                            l3.m0(4);
                        }
                        l3.O(false, true, false, true);
                    } else {
                        if (bP.equals(l3.f4042R.f4198b)) {
                            S s4 = l3.f4027B.f4116i;
                            if (s4 == null || !s4.f4092e || jLongValue == j4) {
                                jB = jLongValue;
                            } else {
                                ?? r4 = s4.f4089a;
                                long j10 = l3.u.f2113m;
                                if (l3.f4038N && j10 != -9223372036854775807L) {
                                    l3.f4037M.getClass();
                                }
                                jB = r4.b(jLongValue, l3.L);
                            }
                            if (G.Z(jB) == G.Z(l3.f4042R.f4212s) && ((i4 = (e0Var = l3.f4042R).f4200e) == 2 || i4 == 3)) {
                                j8 = e0Var.f4212s;
                                z4 = z4;
                                b5 = bP;
                                i5 = 2;
                                j9 = j8;
                                j7 = jMax;
                            }
                        } else {
                            jB = jLongValue;
                        }
                        try {
                            if (!l3.f4038N) {
                                z5 = true;
                                break;
                            }
                            try {
                                m0[] m0VarArr = l3.f4061k;
                                int length = m0VarArr.length;
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= length) {
                                        z5 = true;
                                        break;
                                    }
                                    m0 m0Var = m0VarArr[i6];
                                    if (m0Var.g() && m0Var.f4284a.f4140l == 2) {
                                        z5 = true;
                                        l3.f4039O = true;
                                        break;
                                    }
                                    i6++;
                                    l3.f4042R = l3.y(bP, j6, j5, j6, z4, 2);
                                    throw th;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j6 = jLongValue;
                                j5 = jMax;
                            }
                            boolean z6 = l3.f4042R.f4200e == 4 ? z5 : false;
                            try {
                                U u = l3.f4027B;
                                long jX = l3.X(bP, jB, u.f4116i != u.f4117j ? z5 : false, z6);
                                z4 |= jLongValue != jX ? z5 : false;
                                try {
                                    e0 e0Var2 = l3.f4042R;
                                    p072r0.B b6 = bP;
                                    try {
                                        T t4 = e0Var2.f4197a;
                                        long j11 = jMax;
                                        try {
                                            l3.B0(t4, b6, t4, e0Var2.f4198b, j11, true);
                                            b5 = b6;
                                            j7 = j11;
                                            j8 = jX;
                                            i5 = 2;
                                            j9 = j8;
                                            l3 = this;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bP = b6;
                                            j5 = j11;
                                            j6 = jX;
                                            l3.f4042R = l3.y(bP, j6, j5, j6, z4, 2);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        bP = b6;
                                        j5 = jMax;
                                        j6 = jX;
                                        l3.f4042R = l3.y(bP, j6, j5, j6, z4, 2);
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                j5 = jMax;
                                j6 = jLongValue;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                    l3.f4042R = l3.y(b5, j8, j7, j9, z4, i5);
                }
                l3.f4056f0 = k4;
                z4 = z4;
                b5 = bP;
                j8 = jLongValue;
                j7 = jMax;
                i5 = 2;
                j9 = j8;
                l3 = this;
                l3.f4042R = l3.y(b5, j8, j7, j9, z4, i5);
            } catch (Throwable th7) {
                th = th7;
                z4 = z4;
                bP = bP;
            }
        } catch (Throwable th8) {
            th = th8;
            z4 = z4;
            bP = bP;
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.Object, r0.z] */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.lang.Object, r0.z] */
    /* JADX WARN: Type inference failed for: r10v24, types: [java.lang.Object, r0.z] */
    /* JADX WARN: Type inference failed for: r10v25, types: [java.lang.Object, r0.z] */
    public final long X(p072r0.B b5, long j4, boolean z4, boolean z5) {
        U u;
        u0();
        boolean z6 = true;
        C0(false, true);
        if (z5 || this.f4042R.f4200e == 3) {
            m0(2);
        }
        S s4 = this.f4027B.f4116i;
        S s5 = s4;
        while (s5 != null && !b5.equals(s5.g.f4102a)) {
            s5 = s5.f4099m;
        }
        if (z4 || s4 != s5 || (s5 != null && s5.f4101p + j4 < 0)) {
            for (int i4 = 0; i4 < this.f4061k.length; i4++) {
                h(i4);
            }
            this.f4067n0 = -9223372036854775807L;
            if (s5 != null) {
                while (true) {
                    u = this.f4027B;
                    if (u.f4116i == s5) {
                        break;
                    }
                    u.a();
                }
                u.n(s5);
                s5.f4101p = 1000000000000L;
                k(new boolean[this.f4061k.length], this.f4027B.f4117j.e());
                s5.f4094h = true;
            }
        }
        g();
        if (s5 != null) {
            this.f4027B.n(s5);
            if (!s5.f4092e) {
                s5.g = s5.g.b(j4);
            } else if (s5.f4093f) {
                if (this.f4038N) {
                    this.f4037M.getClass();
                    if (this.f4042R.f4197a.p() || !s5.g.f4102a.equals(this.f4042R.f4198b)) {
                        j4 = s5.f4089a.t(j4);
                        s5.f4089a.v(j4 - this.f4077w);
                    } else {
                        long j5 = s5.f4101p + j4;
                        boolean z7 = true;
                        for (m0 m0Var : this.f4061k) {
                            if (m0Var.g()) {
                                AbstractC0166a abstractC0166aD = m0Var.d(s5);
                                z7 &= abstractC0166aD != null && abstractC0166aD.F(j5);
                            }
                        }
                        if (z7) {
                            ?? r10 = s5.f4089a;
                            long j6 = this.f4042R.f4212s;
                            o0 o0Var = o0.f4293c;
                            if (r10.b(j6, o0Var) == s5.f4089a.b(j4, o0Var)) {
                                z6 = false;
                            } else {
                                j4 = s5.f4089a.t(j4);
                                s5.f4089a.v(j4 - this.f4077w);
                            }
                        } else {
                            j4 = s5.f4089a.t(j4);
                            s5.f4089a.v(j4 - this.f4077w);
                        }
                    }
                } else {
                    j4 = s5.f4089a.t(j4);
                    s5.f4089a.v(j4 - this.f4077w);
                }
            }
            Q(j4, z6);
            C();
        } else {
            this.f4027B.b();
            Q(j4, true);
        }
        u(false);
        this.f4073r.e(2);
        return j4;
    }

    public final void Y(i0 i0Var) {
        i0Var.getClass();
        D d = this.f4073r;
        if (i0Var.f4242e != this.f4075t) {
            d.a(15, i0Var).b();
            return;
        }
        synchronized (i0Var) {
        }
        try {
            i0Var.f4239a.b(i0Var.f4241c, i0Var.d);
            i0Var.a(true);
            int i4 = this.f4042R.f4200e;
            if (i4 == 3 || i4 == 2) {
                d.e(2);
            }
        } catch (Throwable th) {
            i0Var.a(true);
            throw th;
        }
    }

    public final void Z(i0 i0Var) {
        Looper looper = i0Var.f4242e;
        if (looper.getThread().isAlive()) {
            this.f4078z.a(looper, null).c(new b0(this, i0Var));
        } else {
            AbstractC0126a.s("TAG", "Trying to send message on a dead thread.");
            i0Var.a(false);
        }
    }

    @Override // p098x0.s
    public final void a(long j4, long j5, C0091p c0091p, MediaFormat mediaFormat) {
        if (this.f4039O) {
            D d = this.f4073r;
            d.getClass();
            C cB = D.b();
            cB.f2724a = d.f2726a.obtainMessage(37);
            cB.b();
        }
    }

    public final void a0(C0079d c0079d, boolean z4) {
        p pVar = (p) this.n;
        if (!pVar.f8630i.equals(c0079d)) {
            pVar.f8630i = c0079d;
            pVar.e();
        }
        if (!z4) {
            c0079d = null;
        }
        e eVar = this.f4035J;
        if (!Objects.equals(eVar.d, c0079d)) {
            eVar.d = c0079d;
            int i4 = c0079d == null ? 0 : 1;
            eVar.f2425f = i4;
            a.h("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i4 == 1 || i4 == 0);
        }
        e0 e0Var = this.f4042R;
        boolean z5 = e0Var.f4206l;
        z0(eVar.d(e0Var.f4200e, z5), e0Var.n, e0Var.f4207m, z5);
    }

    public final void b(H h5, int i4) throws Throwable {
        this.f4043S.c(1);
        d0 d0Var = this.f4028C;
        if (i4 == -1) {
            i4 = d0Var.f4177b.size();
        }
        v(d0Var.a(i4, h5.f4010a, h5.f4011b), false);
    }

    public final void b0(boolean z4, C0131f c0131f) {
        if (this.f4052b0 != z4) {
            this.f4052b0 = z4;
            if (!z4) {
                for (m0 m0Var : this.f4061k) {
                    m0Var.k();
                }
            }
        }
        if (c0131f != null) {
            c0131f.c();
        }
    }

    public final void c() {
        for (m0 m0Var : this.f4061k) {
            n0 n0Var = this.f4038N ? this.f4037M : null;
            m0Var.f4284a.b(18, n0Var);
            AbstractC0166a abstractC0166a = m0Var.f4286c;
            if (abstractC0166a != null) {
                abstractC0166a.b(18, n0Var);
            }
        }
    }

    public final void c0(H h5) throws Throwable {
        this.f4043S.c(1);
        int i4 = h5.f4012c;
        f0 f0Var = h5.f4011b;
        ArrayList arrayList = h5.f4010a;
        if (i4 != -1) {
            this.f4056f0 = new K(new k0(arrayList, f0Var), h5.f4012c, h5.d);
        }
        d0 d0Var = this.f4028C;
        ArrayList arrayList2 = d0Var.f4177b;
        d0Var.g(0, arrayList2.size());
        v(d0Var.a(arrayList2.size(), arrayList, f0Var), false);
    }

    public final boolean d() {
        if (!this.f4034I) {
            return false;
        }
        for (m0 m0Var : this.f4061k) {
            if (m0Var.f()) {
                return true;
            }
        }
        return false;
    }

    public final void d0(boolean z4) {
        this.f4045U = z4;
        P();
        if (this.f4046V) {
            U u = this.f4027B;
            if (u.f4117j != u.f4116i) {
                V(true);
                u(false);
            }
        }
    }

    @Override // p072r0.InterfaceC0337y
    public final void e(InterfaceC0338z interfaceC0338z) {
        this.f4073r.a(8, interfaceC0338z).b();
    }

    public final void e0(J j4) {
        this.f4073r.d(16);
        h hVar = this.x;
        hVar.c(j4);
        J jD = hVar.d();
        x(jD, jD.f2082a, true, true);
    }

    public final void f() {
        N();
        V(true);
    }

    public final void f0(C0179n c0179n) {
        this.f4066m0 = c0179n;
        T t4 = this.f4042R.f4197a;
        U u = this.f4027B;
        u.getClass();
        c0179n.getClass();
        if (u.f4123q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < u.f4123q.size(); i4++) {
            ((S) u.f4123q.get(i4)).i();
        }
        u.f4123q = arrayList;
        u.f4120m = null;
        u.k();
    }

    public final void g() {
        AbstractC0166a abstractC0166a;
        if (this.f4034I && d()) {
            for (m0 m0Var : this.f4061k) {
                int iC = m0Var.c();
                if (m0Var.f()) {
                    int i4 = m0Var.d;
                    boolean z4 = i4 == 4 || i4 == 2;
                    int i5 = i4 != 4 ? 0 : 1;
                    if (z4) {
                        abstractC0166a = m0Var.f4284a;
                    } else {
                        abstractC0166a = m0Var.f4286c;
                        abstractC0166a.getClass();
                    }
                    m0Var.a(abstractC0166a, this.x);
                    m0Var.i(z4);
                    m0Var.d = i5;
                }
                this.f4055e0 -= iC - m0Var.c();
            }
            this.f4067n0 = -9223372036854775807L;
        }
    }

    public final void g0(int i4) {
        this.f4050Z = i4;
        T t4 = this.f4042R.f4197a;
        U u = this.f4027B;
        u.g = i4;
        int iR = u.r(t4);
        if ((iR & 1) != 0) {
            V(true);
        } else if ((iR & 2) != 0) {
            g();
        }
        u(false);
    }

    public final void h(int i4) {
        m0[] m0VarArr = this.f4061k;
        int iC = m0VarArr[i4].c();
        m0 m0Var = m0VarArr[i4];
        AbstractC0166a abstractC0166a = m0Var.f4284a;
        h hVar = this.x;
        m0Var.a(abstractC0166a, hVar);
        AbstractC0166a abstractC0166a2 = m0Var.f4286c;
        if (abstractC0166a2 != null) {
            boolean z4 = (abstractC0166a2.f4145r == 0 || m0Var.d == 3) ? false : true;
            m0Var.a(abstractC0166a2, hVar);
            m0Var.i(false);
            if (z4) {
                AbstractC0166a abstractC0166a3 = m0Var.f4284a;
                abstractC0166a2.getClass();
                abstractC0166a2.b(17, abstractC0166a3);
            }
        }
        m0Var.d = 0;
        G(i4, false);
        this.f4055e0 -= iC;
    }

    public final void h0(boolean z4) throws Throwable {
        if (!z4) {
            K k4 = this.f4040P;
            D d = this.f4073r;
            if (k4 != null && this.f4039O && !d.f2726a.hasMessages(37)) {
                this.f4041Q++;
            }
            int i4 = this.f4041Q;
            if (i4 > 0) {
                this.f4033H.c(new b0(this, i4));
            }
            this.f4041Q = 0;
            this.f4039O = false;
            d.d(37);
            K k5 = this.f4040P;
            if (k5 != null) {
                W(k5);
                this.f4040P = null;
                this.f4039O = false;
            }
        }
        this.f4038N = z4;
        c();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        int i4;
        S s4;
        p072r0.B b5;
        S s5;
        int i5;
        int i6 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z4 = message.arg1 != 0;
                    int i7 = message.arg2;
                    this.f4043S.c(1);
                    z0(this.f4035J.d(this.f4042R.f4200e, z4), i7 >> 4, i7 & 15, z4);
                    break;
                case 2:
                    i();
                    break;
                case 3:
                    W((K) message.obj);
                    break;
                case 4:
                    e0((J) message.obj);
                    break;
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                    j0((o0) message.obj);
                    break;
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    t0(false, true);
                    break;
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    K((C0131f) message.obj);
                    return true;
                case 8:
                    w((InterfaceC0338z) message.obj);
                    break;
                case 9:
                    s((InterfaceC0338z) message.obj);
                    break;
                case 10:
                    N();
                    break;
                case 11:
                    g0(message.arg1);
                    break;
                case 12:
                    k0(message.arg1 != 0);
                    break;
                case 13:
                    b0(message.arg1 != 0, (C0131f) message.obj);
                    break;
                case 14:
                    Y((i0) message.obj);
                    break;
                case SentryLockReason.ANY /* 15 */:
                    Z((i0) message.obj);
                    break;
                case 16:
                    J j4 = (J) message.obj;
                    x(j4, j4.f2082a, true, false);
                    break;
                case 17:
                    c0((H) message.obj);
                    break;
                case 18:
                    b((H) message.obj, message.arg1);
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    j.r(message.obj);
                    I();
                    throw null;
                case 20:
                    M(message.arg1, message.arg2, (f0) message.obj);
                    break;
                case 21:
                    l0((f0) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    d0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    f();
                    break;
                case 26:
                    N();
                    V(true);
                    break;
                case 27:
                    x0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    f0((C0179n) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    o0(pair.first, (C0131f) pair.second);
                    break;
                case 31:
                    a0((C0079d) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    p0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    q(message.arg1);
                    break;
                case 34:
                    r();
                    break;
                case 35:
                    n0((s) message.obj);
                    break;
                case 36:
                    h0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.f4039O = false;
                    K k4 = this.f4040P;
                    if (k4 != null) {
                        W(k4);
                        this.f4040P = null;
                    }
                    break;
                case 38:
                    i0((n0) message.obj);
                    break;
            }
        } catch (H e5) {
            boolean z5 = e5.f2078k;
            int i8 = e5.f2079l;
            if (i8 == 1) {
                i5 = z5 ? 3001 : 3003;
            } else {
                if (i8 == 4) {
                    i5 = z5 ? 3002 : 3004;
                }
                t(e5, i6);
            }
            i6 = i5;
            t(e5, i6);
        } catch (i e6) {
            t(e6, e6.f3223k);
        } catch (C0175j e7) {
            e = e7;
            int i9 = e.f4244m;
            U u = this.f4027B;
            if (i9 == 1 && (s5 = u.f4117j) != null && e.f4248r == null) {
                e = e.a(s5.g.f4102a);
            }
            int i10 = e.f4244m;
            D d = this.f4073r;
            if (i10 == 1 && (b5 = e.f4248r) != null && A(e.f4245o, b5)) {
                this.f4069o0 = true;
                g();
                S sG = u.g();
                S s6 = u.f4116i;
                if (s6 != sG) {
                    while (s6 != null) {
                        S s7 = s6.f4099m;
                        if (s7 == sG) {
                            break;
                        }
                        s6 = s7;
                    }
                }
                u.n(s6);
                if (this.f4042R.f4200e != 4) {
                    C();
                    d.e(2);
                }
            } else {
                C0175j c0175j = this.f4062k0;
                if (c0175j != null) {
                    c0175j.addSuppressed(e);
                    e = this.f4062k0;
                }
                if (e.f4244m == 1 && u.f4116i != u.f4117j) {
                    while (true) {
                        s4 = u.f4116i;
                        if (s4 == u.f4117j) {
                            break;
                        }
                        u.a();
                    }
                    a.p(s4);
                    E();
                    T t4 = s4.g;
                    p072r0.B b6 = t4.f4102a;
                    long j5 = t4.f4103b;
                    this.f4042R = y(b6, j5, t4.f4104c, j5, true, 0);
                }
                if (e.f4249s && (this.f4062k0 == null || (i4 = e.f2080k) == 5004 || i4 == 5003)) {
                    AbstractC0126a.t("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.f4062k0 == null) {
                        this.f4062k0 = e;
                    }
                    C cA = d.a(25, e);
                    Handler handler = d.f2726a;
                    Message message2 = cA.f2724a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    cA.a();
                } else {
                    AbstractC0126a.f("ExoPlayerImplInternal", "Playback error", e);
                    t0(true, false);
                    this.f4042R = this.f4042R.f(e);
                }
            }
        } catch (c e8) {
            t(e8, e8.f5373k);
        } catch (IOException e9) {
            t(e9, 2000);
        } catch (RuntimeException e10) {
            C0175j c0175j2 = new C0175j(2, e10, ((e10 instanceof IllegalStateException) || (e10 instanceof IllegalArgumentException)) ? 1004 : 1000);
            AbstractC0126a.f("ExoPlayerImplInternal", "Playback error", c0175j2);
            t0(true, false);
            this.f4042R = this.f4042R.f(c0175j2);
        } catch (C0315b e11) {
            t(e11, 1002);
        }
        E();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:153:0x0246  */
    /* JADX WARN: Code duplicated, block: B:155:0x0253  */
    /* JADX WARN: Code duplicated, block: B:189:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:192:0x02da  */
    /* JADX WARN: Code duplicated, block: B:194:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:195:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:197:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:201:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:208:0x030e  */
    /* JADX WARN: Code duplicated, block: B:210:0x0311  */
    /* JADX WARN: Code duplicated, block: B:211:0x0319  */
    /* JADX WARN: Code duplicated, block: B:213:0x0324  */
    /* JADX WARN: Code duplicated, block: B:214:0x0330  */
    /* JADX WARN: Code duplicated, block: B:218:0x0348  */
    /* JADX WARN: Code duplicated, block: B:221:0x0351  */
    /* JADX WARN: Code duplicated, block: B:224:0x0356  */
    /* JADX WARN: Code duplicated, block: B:228:0x035d  */
    /* JADX WARN: Code duplicated, block: B:231:0x0364  */
    /* JADX WARN: Code duplicated, block: B:234:0x036f  */
    /* JADX WARN: Code duplicated, block: B:247:0x038a  */
    /* JADX WARN: Code duplicated, block: B:256:0x02ed A[EDGE_INSN: B:256:0x02ed->B:199:0x02ed BREAK  A[LOOP:1: B:190:0x02d5->B:198:0x02ea], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x02ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:93:0x0150  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, r0.z] */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.lang.Object, r0.z] */
    public final void i() {
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        boolean zB;
        int i4;
        boolean z8;
        boolean z9;
        e0 e0Var;
        int i5;
        int i6;
        m0[] m0VarArr;
        e0 e0Var2;
        boolean z10;
        this.f4078z.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f4073r.d(2);
        if (!this.f4036K) {
            y0();
        }
        int i7 = this.f4042R.f4200e;
        if (i7 == 1 || i7 == 4) {
            return;
        }
        if (this.f4036K) {
            y0();
        }
        S s4 = this.f4027B.f4116i;
        if (s4 == null) {
            U(jUptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        A0();
        if (s4.f4092e) {
            this.f4078z.getClass();
            this.f4058h0 = G.M(SystemClock.elapsedRealtime());
            s4.f4089a.v(this.f4042R.f4212s - this.f4077w);
            z4 = true;
            z5 = true;
            int i8 = 0;
            while (true) {
                m0[] m0VarArr2 = this.f4061k;
                if (i8 >= m0VarArr2.length) {
                    break;
                }
                m0 m0Var = m0VarArr2[i8];
                if (m0Var.c() == 0) {
                    G(i8, false);
                } else {
                    long j5 = this.f4057g0;
                    long j6 = this.f4058h0;
                    AbstractC0166a abstractC0166a = m0Var.f4286c;
                    AbstractC0166a abstractC0166a2 = m0Var.f4284a;
                    if (m0.h(abstractC0166a2)) {
                        abstractC0166a2.z(j5, j6);
                    }
                    if (abstractC0166a != null && abstractC0166a.f4145r != 0) {
                        abstractC0166a.z(j5, j6);
                    }
                    if (z4) {
                        AbstractC0166a abstractC0166a3 = m0Var.f4286c;
                        AbstractC0166a abstractC0166a4 = m0Var.f4284a;
                        boolean zM = m0.h(abstractC0166a4) ? abstractC0166a4.m() : true;
                        if (abstractC0166a3 != null && abstractC0166a3.f4145r != 0) {
                            zM &= abstractC0166a3.m();
                        }
                        if (zM) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = false;
                    }
                    AbstractC0166a abstractC0166aD = m0Var.d(s4);
                    boolean z11 = abstractC0166aD == null || abstractC0166aD.l() || abstractC0166aD.o() || abstractC0166aD.m();
                    G(i8, z11);
                    z5 = z5 && z11;
                    if (!z11) {
                        F(i8);
                    }
                }
                i8++;
            }
        } else {
            s4.f4089a.r();
            z4 = true;
            z5 = true;
        }
        long j7 = s4.g.f4105e;
        boolean z12 = z4 && s4.f4092e && (j7 == -9223372036854775807L || j7 <= this.f4042R.f4212s);
        if (z12 && this.f4046V) {
            this.f4046V = false;
            int i9 = this.f4042R.n;
            this.f4043S.c(0);
            z0(this.f4035J.d(this.f4042R.f4200e, false), i9, 5, false);
        }
        if (!z12 || !s4.g.f4109j) {
            e0 e0Var3 = this.f4042R;
            if (e0Var3.f4200e == 2) {
                U u = this.f4027B;
                if (this.f4055e0 != 0) {
                    if (!z5) {
                        zB = false;
                    } else if (e0Var3.g) {
                        S s5 = u.f4116i;
                        long j8 = r0(e0Var3.f4197a, s5.g.f4102a) ? this.f4029D.f4191h : -9223372036854775807L;
                        S s6 = u.f4119l;
                        boolean z13 = s6.g() && s6.g.f4109j;
                        boolean z14 = s6.g.f4102a.b() && !s6.f4092e;
                        if (z13 || z14) {
                            j4 = -9223372036854775807L;
                        } else {
                            long jO = o(s6.d());
                            N n = this.f4070p;
                            m mVar = this.f4031F;
                            j4 = -9223372036854775807L;
                            T t4 = this.f4042R.f4197a;
                            p072r0.B b5 = s5.g.f4102a;
                            float f3 = this.x.d().f2082a;
                            boolean z15 = this.f4042R.f4206l;
                            boolean z16 = this.f4047W;
                            C0172g c0172g = (C0172g) n;
                            c0172g.getClass();
                            long j9 = j8;
                            C0098x c0098x = t4.m(t4.g(b5.f8058a, c0172g.f4224b).f2098c, c0172g.f4223a, 0L).f2105c.f2026b;
                            if (c0098x == null) {
                                z7 = false;
                            } else {
                                String scheme = c0098x.f2288a.getScheme();
                                if (TextUtils.isEmpty(scheme) || C0172g.f4222r.contains(scheme)) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                            }
                            long jC = G.C(jO, f3);
                            long jMin = z16 ? z7 ? c0172g.f4231k : c0172g.f4230j : z7 ? c0172g.f4229i : c0172g.f4228h;
                            if (j9 != -9223372036854775807L) {
                                jMin = Math.min(j9 / 2, jMin);
                            }
                            if (jMin > 0 && jC < jMin) {
                                if (!(z7 ? c0172g.f4233m : false)) {
                                    C0171f c0171f = (C0171f) c0172g.f4235p.get(mVar);
                                    c0171f.getClass();
                                    synchronized (c0171f) {
                                        i4 = c0171f.d;
                                    }
                                    int i10 = i4 * c0172g.f4225c.f8842b;
                                    C0171f c0171f2 = (C0171f) c0172g.f4235p.get(mVar);
                                    c0171f2.getClass();
                                    if (i10 >= c0171f2.f4216c) {
                                    }
                                }
                                zB = false;
                            }
                        }
                        zB = true;
                    } else {
                        j4 = -9223372036854775807L;
                        zB = true;
                    }
                    if (zB) {
                        m0(3);
                        this.f4062k0 = null;
                        if (q0()) {
                            C0(false, false);
                            h hVar = this.x;
                            z6 = true;
                            hVar.f2952l = true;
                            ((p0) hVar.f2953m).f();
                            s0();
                        }
                    }
                    if (this.f4042R.f4200e == 2) {
                        i6 = 0;
                        while (true) {
                            m0VarArr = this.f4061k;
                            if (i6 < m0VarArr.length) {
                                break;
                            }
                            if (m0VarArr[i6].d(s4) != null) {
                                z10 = z6;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                F(i6);
                            }
                            i6++;
                        }
                        e0Var2 = this.f4042R;
                        if (e0Var2.g && e0Var2.f4211r < 500000 && z(this.f4027B.f4119l) && q0()) {
                            z8 = z6;
                        } else {
                            z8 = false;
                        }
                    } else {
                        z8 = false;
                    }
                    if (!z8) {
                        this.f4064l0 = -9223372036854775807L;
                    } else if (this.f4064l0 == -9223372036854775807L) {
                        this.f4078z.getClass();
                        this.f4064l0 = SystemClock.elapsedRealtime();
                    } else {
                        this.f4078z.getClass();
                        if (SystemClock.elapsedRealtime() - this.f4064l0 >= AnrProfilingIntegration.THRESHOLD_ANR_MS) {
                            throw new A(0, 4000);
                        }
                    }
                    if (q0() || this.f4042R.f4200e != 3) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if (this.f4054d0 || !this.f4053c0 || !z9) {
                        z6 = false;
                    }
                    e0Var = this.f4042R;
                    if (e0Var.f4209p != z6) {
                        this.f4042R = e0Var.i(z6);
                    }
                    this.f4053c0 = false;
                    if (!z6 && (i5 = this.f4042R.f4200e) != 4 && (z9 || i5 == 2 || (i5 == 3 && this.f4055e0 != 0))) {
                        U(jUptimeMillis);
                    }
                    Trace.endSection();
                }
                zB = B();
                j4 = -9223372036854775807L;
                if (zB) {
                    m0(3);
                    this.f4062k0 = null;
                    if (q0()) {
                        C0(false, false);
                        h hVar2 = this.x;
                        z6 = true;
                        hVar2.f2952l = true;
                        ((p0) hVar2.f2953m).f();
                        s0();
                    }
                }
                if (this.f4042R.f4200e == 2) {
                    i6 = 0;
                    while (true) {
                        m0VarArr = this.f4061k;
                        if (i6 < m0VarArr.length) {
                            break;
                            break;
                        }
                        if (m0VarArr[i6].d(s4) != null) {
                            z10 = z6;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            F(i6);
                        }
                        i6++;
                    }
                    e0Var2 = this.f4042R;
                    if (e0Var2.g) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                } else {
                    z8 = false;
                }
                if (!z8) {
                    this.f4064l0 = -9223372036854775807L;
                } else if (this.f4064l0 == -9223372036854775807L) {
                    this.f4078z.getClass();
                    this.f4064l0 = SystemClock.elapsedRealtime();
                } else {
                    this.f4078z.getClass();
                    if (SystemClock.elapsedRealtime() - this.f4064l0 >= AnrProfilingIntegration.THRESHOLD_ANR_MS) {
                        throw new A(0, 4000);
                    }
                }
                if (q0()) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (this.f4054d0) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                e0Var = this.f4042R;
                if (e0Var.f4209p != z6) {
                    this.f4042R = e0Var.i(z6);
                }
                this.f4053c0 = false;
                if (!z6) {
                    U(jUptimeMillis);
                }
                Trace.endSection();
            }
            j4 = -9223372036854775807L;
            z6 = true;
            if (this.f4042R.f4200e == 3 && (this.f4055e0 != 0 ? !z5 : !B())) {
                C0(q0(), false);
                m0(2);
                if (this.f4047W) {
                    for (S s7 = this.f4027B.f4116i; s7 != null; s7 = s7.f4099m) {
                        for (r rVar : s7.f4100o.f8643c) {
                            if (rVar != null) {
                                rVar.s();
                            }
                        }
                    }
                    C0170e c0170e = this.f4029D;
                    long j10 = c0170e.f4191h;
                    if (j10 != j4) {
                        long j11 = j10 + c0170e.f4187b;
                        c0170e.f4191h = j11;
                        long j12 = c0170e.g;
                        if (j12 != j4 && j11 > j12) {
                            c0170e.f4191h = j12;
                        }
                        c0170e.f4195l = j4;
                    }
                }
                u0();
            }
            if (this.f4042R.f4200e == 2) {
                i6 = 0;
                while (true) {
                    m0VarArr = this.f4061k;
                    if (i6 < m0VarArr.length) {
                        break;
                        break;
                    }
                    if (m0VarArr[i6].d(s4) != null) {
                        z10 = z6;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        F(i6);
                    }
                    i6++;
                }
                e0Var2 = this.f4042R;
                if (e0Var2.g) {
                    z8 = false;
                } else {
                    z8 = false;
                }
            } else {
                z8 = false;
            }
            if (!z8) {
                this.f4064l0 = -9223372036854775807L;
            } else if (this.f4064l0 == -9223372036854775807L) {
                this.f4078z.getClass();
                this.f4064l0 = SystemClock.elapsedRealtime();
            } else {
                this.f4078z.getClass();
                if (SystemClock.elapsedRealtime() - this.f4064l0 >= AnrProfilingIntegration.THRESHOLD_ANR_MS) {
                    throw new A(0, 4000);
                }
            }
            if (q0()) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (this.f4054d0) {
                z6 = false;
            } else {
                z6 = false;
            }
            e0Var = this.f4042R;
            if (e0Var.f4209p != z6) {
                this.f4042R = e0Var.i(z6);
            }
            this.f4053c0 = false;
            if (!z6) {
                U(jUptimeMillis);
            }
            Trace.endSection();
        }
        m0(4);
        u0();
        z6 = true;
        if (this.f4042R.f4200e == 2) {
            i6 = 0;
            while (true) {
                m0VarArr = this.f4061k;
                if (i6 < m0VarArr.length) {
                    break;
                    break;
                }
                if (m0VarArr[i6].d(s4) != null) {
                    z10 = z6;
                } else {
                    z10 = false;
                }
                if (z10) {
                    F(i6);
                }
                i6++;
            }
            e0Var2 = this.f4042R;
            if (e0Var2.g) {
                z8 = false;
            } else {
                z8 = false;
            }
        } else {
            z8 = false;
        }
        if (!z8) {
            this.f4064l0 = -9223372036854775807L;
        } else if (this.f4064l0 == -9223372036854775807L) {
            this.f4078z.getClass();
            this.f4064l0 = SystemClock.elapsedRealtime();
        } else {
            this.f4078z.getClass();
            if (SystemClock.elapsedRealtime() - this.f4064l0 >= AnrProfilingIntegration.THRESHOLD_ANR_MS) {
                throw new A(0, 4000);
            }
        }
        if (q0()) {
            z9 = false;
        } else {
            z9 = false;
        }
        if (this.f4054d0) {
            z6 = false;
        } else {
            z6 = false;
        }
        e0Var = this.f4042R;
        if (e0Var.f4209p != z6) {
            this.f4042R = e0Var.i(z6);
        }
        this.f4053c0 = false;
        if (!z6) {
            U(jUptimeMillis);
        }
        Trace.endSection();
    }

    public final void i0(n0 n0Var) {
        this.f4037M = n0Var;
        c();
    }

    public final void j(S s4, int i4, boolean z4, long j4) {
        m0 m0Var = this.f4061k[i4];
        boolean zG = m0Var.g();
        AbstractC0166a abstractC0166a = m0Var.f4284a;
        if (zG) {
            return;
        }
        boolean z5 = s4 == this.f4027B.f4116i;
        v vVar = s4.f4100o;
        l0 l0Var = vVar.f8642b[i4];
        r rVar = vVar.f8643c[i4];
        boolean z6 = q0() && this.f4042R.f4200e == 3;
        boolean z7 = !z4 && z6;
        this.f4055e0++;
        c0 c0Var = s4.f4091c[i4];
        long j5 = s4.f4101p;
        p072r0.B b5 = s4.g.f4102a;
        AbstractC0166a abstractC0166a2 = m0Var.f4286c;
        int length = rVar != null ? rVar.length() : 0;
        C0091p[] c0091pArr = new C0091p[length];
        for (int i5 = 0; i5 < length; i5++) {
            rVar.getClass();
            c0091pArr[i5] = rVar.c(i5);
        }
        int i6 = m0Var.d;
        h hVar = this.x;
        if (i6 == 0 || i6 == 2 || i6 == 4) {
            m0Var.f4287e = true;
            a.u(abstractC0166a.f4145r == 0);
            abstractC0166a.n = l0Var;
            abstractC0166a.f4137A = b5;
            abstractC0166a.f4145r = 1;
            abstractC0166a.q(z7, z5);
            abstractC0166a.A(c0091pArr, c0Var, j4, j5, b5);
            abstractC0166a.B(j4, z7, true);
            hVar.b(abstractC0166a);
        } else {
            m0Var.f4288f = true;
            abstractC0166a2.getClass();
            a.u(abstractC0166a2.f4145r == 0);
            abstractC0166a2.n = l0Var;
            abstractC0166a2.f4137A = b5;
            abstractC0166a2.f4145r = 1;
            abstractC0166a2.q(z7, z5);
            abstractC0166a2.A(c0091pArr, c0Var, j4, j5, b5);
            abstractC0166a2.B(j4, z7, true);
            hVar.b(abstractC0166a2);
        }
        G g = new G(this);
        AbstractC0166a abstractC0166aD = m0Var.d(s4);
        abstractC0166aD.getClass();
        abstractC0166aD.b(11, g);
        if (z6 && z5) {
            m0Var.m();
        }
    }

    public final void j0(o0 o0Var) {
        this.L = o0Var;
    }

    public final void k(boolean[] zArr, long j4) {
        m0[] m0VarArr;
        long j5;
        S s4 = this.f4027B.f4117j;
        v vVar = s4.f4100o;
        int i4 = 0;
        while (true) {
            m0VarArr = this.f4061k;
            if (i4 >= m0VarArr.length) {
                break;
            }
            if (!vVar.b(i4)) {
                m0VarArr[i4].k();
            }
            i4++;
        }
        int i5 = 0;
        while (i5 < m0VarArr.length) {
            if (vVar.b(i5) && m0VarArr[i5].d(s4) == null) {
                j5 = j4;
                j(s4, i5, zArr[i5], j5);
            } else {
                j5 = j4;
            }
            i5++;
            j4 = j5;
        }
    }

    public final void k0(boolean z4) {
        this.f4051a0 = z4;
        T t4 = this.f4042R.f4197a;
        U u = this.f4027B;
        u.f4115h = z4;
        int iR = u.r(t4);
        if ((iR & 1) != 0) {
            V(true);
        } else if ((iR & 2) != 0) {
            g();
        }
        u(false);
    }

    public final long l(T t4, Object obj, long j4) {
        Q q4 = this.f4076v;
        int i4 = t4.g(obj, q4).f2098c;
        S s4 = this.u;
        t4.n(i4, s4);
        if (s4.f2107f != -9223372036854775807L && s4.a() && s4.f2109i) {
            return G.M(G.A(s4.g) - s4.f2107f) - (j4 + q4.f2099e);
        }
        return -9223372036854775807L;
    }

    public final void l0(f0 f0Var) throws Throwable {
        this.f4043S.c(1);
        d0 d0Var = this.f4028C;
        int size = d0Var.f4177b.size();
        if (f0Var.f8228b.length != size) {
            f0Var = new f0(new Random(f0Var.f8227a.nextLong())).a(size);
        }
        d0Var.f4183j = f0Var;
        v(d0Var.b(), false);
    }

    public final long m(S s4) {
        if (s4 == null) {
            return 0L;
        }
        long jMax = s4.f4101p;
        if (!s4.f4092e) {
            return jMax;
        }
        int i4 = 0;
        while (true) {
            m0[] m0VarArr = this.f4061k;
            if (i4 >= m0VarArr.length) {
                return jMax;
            }
            if (m0VarArr[i4].d(s4) != null) {
                AbstractC0166a abstractC0166aD = m0VarArr[i4].d(s4);
                Objects.requireNonNull(abstractC0166aD);
                long j4 = abstractC0166aD.f4149w;
                if (j4 == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jMax = Math.max(j4, jMax);
            }
            i4++;
        }
    }

    public final void m0(int i4) {
        e0 e0Var = this.f4042R;
        if (e0Var.f4200e != i4) {
            if (i4 != 2) {
                this.f4064l0 = -9223372036854775807L;
            }
            if (i4 != 3 && e0Var.f4209p) {
                this.f4042R = e0Var.i(false);
            }
            this.f4042R = this.f4042R.h(i4);
        }
    }

    public final Pair n(T t4) {
        long j4 = 0;
        if (t4.p()) {
            return Pair.create(e0.u, 0L);
        }
        int iA = t4.a(this.f4051a0);
        Pair pairI = t4.i(this.u, this.f4076v, iA, -9223372036854775807L);
        p072r0.B bP = this.f4027B.p(t4, pairI.first, 0L);
        long jLongValue = ((Long) pairI.second).longValue();
        if (bP.b()) {
            Object obj = bP.f8058a;
            Q q4 = this.f4076v;
            t4.g(obj, q4);
            if (bP.f8060c == q4.e(bP.f8059b)) {
                q4.g.getClass();
            }
        } else {
            j4 = jLongValue;
        }
        return Pair.create(bP, Long.valueOf(j4));
    }

    public final void n0(s sVar) {
        for (m0 m0Var : this.f4061k) {
            AbstractC0166a abstractC0166a = m0Var.f4284a;
            int i4 = abstractC0166a.f4140l;
            if (i4 == 2 || i4 == 4) {
                abstractC0166a.b(7, sVar);
                AbstractC0166a abstractC0166a2 = m0Var.f4286c;
                if (abstractC0166a2 != null) {
                    abstractC0166a2.b(7, sVar);
                }
            }
        }
    }

    public final long o(long j4) {
        S s4 = this.f4027B.f4119l;
        if (s4 == null) {
            return 0L;
        }
        return Math.max(0L, j4 - (this.f4057g0 - s4.f4101p));
    }

    public final void o0(Object obj, C0131f c0131f) {
        for (m0 m0Var : this.f4061k) {
            AbstractC0166a abstractC0166a = m0Var.f4284a;
            if (abstractC0166a.f4140l == 2) {
                int i4 = m0Var.d;
                if (i4 == 4 || i4 == 1) {
                    AbstractC0166a abstractC0166a2 = m0Var.f4286c;
                    abstractC0166a2.getClass();
                    abstractC0166a2.b(1, obj);
                } else {
                    abstractC0166a.b(1, obj);
                }
            }
        }
        int i5 = this.f4042R.f4200e;
        if (i5 == 3 || i5 == 2) {
            this.f4073r.e(2);
        }
        if (c0131f != null) {
            c0131f.c();
        }
    }

    @Override // p072r0.d0
    public final void p(e0 e0Var) {
        this.f4073r.a(9, (InterfaceC0338z) e0Var).b();
    }

    public final void p0(float f3) {
        this.f4071p0 = f3;
        float f5 = f3 * this.f4035J.g;
        for (m0 m0Var : this.f4061k) {
            AbstractC0166a abstractC0166a = m0Var.f4284a;
            if (abstractC0166a.f4140l == 1) {
                abstractC0166a.b(2, Float.valueOf(f5));
                AbstractC0166a abstractC0166a2 = m0Var.f4286c;
                if (abstractC0166a2 != null) {
                    abstractC0166a2.b(2, Float.valueOf(f5));
                }
            }
        }
    }

    public final void q(int i4) {
        e0 e0Var = this.f4042R;
        z0(i4, e0Var.n, e0Var.f4207m, e0Var.f4206l);
    }

    public final boolean q0() {
        e0 e0Var = this.f4042R;
        return e0Var.f4206l && e0Var.n == 0;
    }

    public final void r() {
        p0(this.f4071p0);
    }

    public final boolean r0(T t4, p072r0.B b5) {
        if (b5.b() || t4.p()) {
            return false;
        }
        int i4 = t4.g(b5.f8058a, this.f4076v).f2098c;
        S s4 = this.u;
        t4.n(i4, s4);
        return s4.a() && s4.f2109i && s4.f2107f != -9223372036854775807L;
    }

    public final void s(InterfaceC0338z interfaceC0338z) {
        U u = this.f4027B;
        S s4 = u.f4119l;
        if (s4 != null && s4.f4089a == interfaceC0338z) {
            u.m(this.f4057g0);
            C();
            return;
        }
        S s5 = u.f4120m;
        if (s5 == null || s5.f4089a != interfaceC0338z) {
            return;
        }
        D();
    }

    public final void s0() {
        S s4 = this.f4027B.f4116i;
        if (s4 == null) {
            return;
        }
        v vVar = s4.f4100o;
        int i4 = 0;
        while (true) {
            m0[] m0VarArr = this.f4061k;
            if (i4 >= m0VarArr.length) {
                return;
            }
            if (vVar.b(i4)) {
                m0VarArr[i4].m();
            }
            i4++;
        }
    }

    public final void t(IOException iOException, int i4) {
        C0175j c0175j = new C0175j(0, iOException, i4);
        S s4 = this.f4027B.f4116i;
        if (s4 != null) {
            c0175j = c0175j.a(s4.g.f4102a);
        }
        AbstractC0126a.f("ExoPlayerImplInternal", "Playback error", c0175j);
        t0(false, false);
        this.f4042R = this.f4042R.f(c0175j);
    }

    public final void t0(boolean z4, boolean z5) {
        O(z4 || !this.f4052b0, false, true, false);
        this.f4043S.c(z5 ? 1 : 0);
        C0172g c0172g = (C0172g) this.f4070p;
        ConcurrentHashMap concurrentHashMap = c0172g.f4235p;
        m mVar = this.f4031F;
        C0171f c0171f = (C0171f) concurrentHashMap.get(mVar);
        if (c0171f != null) {
            int i4 = c0171f.f4214a - 1;
            c0171f.f4214a = i4;
            if (i4 == 0) {
                concurrentHashMap.remove(mVar);
                c0172g.c();
            }
        }
        this.f4035J.d(1, this.f4042R.f4206l);
        m0(1);
    }

    public final void u(boolean z4) {
        S s4 = this.f4027B.f4119l;
        p072r0.B b5 = s4 == null ? this.f4042R.f4198b : s4.g.f4102a;
        boolean zEquals = this.f4042R.f4205k.equals(b5);
        if (!zEquals) {
            this.f4042R = this.f4042R.c(b5);
        }
        e0 e0Var = this.f4042R;
        e0Var.f4210q = s4 == null ? e0Var.f4212s : s4.d();
        e0 e0Var2 = this.f4042R;
        e0Var2.f4211r = o(e0Var2.f4210q);
        if ((!zEquals || z4) && s4 != null && s4.f4092e) {
            w0(s4.g.f4102a, s4.f4100o);
        }
    }

    public final void u0() {
        h hVar = this.x;
        hVar.f2952l = false;
        p0 p0Var = (p0) hVar.f2953m;
        if (p0Var.f4300l) {
            p0Var.b(p0Var.e());
            p0Var.f4300l = false;
        }
        for (m0 m0Var : this.f4061k) {
            AbstractC0166a abstractC0166a = m0Var.f4286c;
            AbstractC0166a abstractC0166a2 = m0Var.f4284a;
            if (m0.h(abstractC0166a2)) {
                m0.b(abstractC0166a2);
            }
            if (abstractC0166a != null && abstractC0166a.f4145r != 0) {
                m0.b(abstractC0166a);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:223:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:224:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:229:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:231:0x03e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:237:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:239:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:240:0x0400  */
    /* JADX WARN: Code duplicated, block: B:243:0x040c  */
    /* JADX WARN: Code duplicated, block: B:245:0x0412  */
    /* JADX WARN: Code duplicated, block: B:249:0x0433  */
    /* JADX WARN: Code duplicated, block: B:256:0x0457  */
    /* JADX WARN: Code duplicated, block: B:257:0x0459  */
    /* JADX WARN: Code duplicated, block: B:260:0x0464  */
    /* JADX WARN: Code duplicated, block: B:262:0x046c  */
    /* JADX WARN: Code duplicated, block: B:264:0x0476 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:270:0x048b  */
    /* JADX WARN: Code duplicated, block: B:272:0x048e  */
    /* JADX WARN: Code duplicated, block: B:273:0x0490  */
    /* JADX WARN: Code duplicated, block: B:276:0x049c  */
    /* JADX WARN: Code duplicated, block: B:278:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:282:0x04c3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [int] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [int] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [U.T] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v7, types: [long] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [b0.K] */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v16 */
    /* JADX WARN: Type inference failed for: r20v20 */
    /* JADX WARN: Type inference failed for: r20v21 */
    /* JADX WARN: Type inference failed for: r20v23 */
    /* JADX WARN: Type inference failed for: r20v24 */
    /* JADX WARN: Type inference failed for: r20v25 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v14, types: [long] */
    /* JADX WARN: Type inference failed for: r22v15 */
    /* JADX WARN: Type inference failed for: r22v16 */
    /* JADX WARN: Type inference failed for: r22v17 */
    /* JADX WARN: Type inference failed for: r22v19 */
    /* JADX WARN: Type inference failed for: r22v23 */
    /* JADX WARN: Type inference failed for: r22v24 */
    /* JADX WARN: Type inference failed for: r22v25 */
    /* JADX WARN: Type inference failed for: r22v26 */
    /* JADX WARN: Type inference failed for: r22v27 */
    /* JADX WARN: Type inference failed for: r22v28 */
    /* JADX WARN: Type inference failed for: r22v29 */
    /* JADX WARN: Type inference failed for: r22v30 */
    /* JADX WARN: Type inference failed for: r22v31 */
    /* JADX WARN: Type inference failed for: r22v32 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r22v8, types: [long] */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r2v10, types: [U.T] */
    /* JADX WARN: Type inference failed for: r2v15, types: [b0.e0] */
    /* JADX WARN: Type inference failed for: r2v22, types: [b0.U] */
    /* JADX WARN: Type inference failed for: r2v33, types: [b0.U] */
    /* JADX WARN: Type inference failed for: r43v0, types: [b0.L] */
    /* JADX WARN: Type inference failed for: r5v34, types: [long] */
    /* JADX WARN: Type inference failed for: r5v46, types: [long] */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39, types: [long] */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [long] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v21, types: [U.T] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void v(T t4, boolean z4) throws Throwable {
        p072r0.B b5;
        int i4;
        long j4;
        T t5;
        S s4;
        int iA;
        long jK;
        long j5;
        boolean z5;
        boolean z6;
        boolean z7;
        int iA2;
        boolean z8;
        long j6;
        long jLongValue;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        long j12;
        J j13;
        int i5;
        boolean z9;
        long jLongValue2;
        boolean z10;
        boolean z11;
        boolean z12;
        long j14;
        float f3;
        ?? r22;
        ?? r20;
        ?? r11;
        p072r0.B b6;
        ?? r23;
        ?? r12;
        ?? r21;
        float f5;
        long j15;
        p072r0.B b7;
        Object obj;
        ?? r9;
        long j16;
        ?? r10;
        boolean z13;
        char c5;
        float f6;
        ?? r24;
        ?? r25;
        ?? r13;
        ?? r8;
        T t6;
        S s5;
        float f7;
        ?? r26;
        boolean z14;
        K k4;
        long j17;
        p072r0.B b8;
        Object obj2;
        boolean z15;
        long j18;
        ?? r14;
        float f8;
        ?? r27;
        e0 e0Var = this.f4042R;
        K k5 = this.f4056f0;
        U u = this.f4027B;
        int i6 = this.f4050Z;
        boolean z16 = this.f4051a0;
        S s6 = this.u;
        Q q4 = this.f4076v;
        if (t4.p()) {
            r20 = 0;
            f3 = 0.0f;
            t5 = t4;
            j13 = new J(e0.u, 0L, -9223372036854775807L, false, true, false);
            r22 = 0;
        } else {
            p072r0.B b9 = e0Var.f4198b;
            Object obj3 = b9.f8058a;
            T t7 = e0Var.f4197a;
            boolean zP = t7.p();
            boolean z17 = zP || t7.g(b9.f8058a, q4).f2100f;
            long j19 = (e0Var.f4198b.b() || z17) ? e0Var.f4199c : e0Var.f4212s;
            if (k5 != null) {
                b5 = b9;
                i4 = -1;
                j4 = 1;
                t5 = t4;
                Pair pairS = S(t5, k5, true, i6, z16, s6, q4);
                if (pairS == null) {
                    iA = t5.a(z16);
                    j14 = j19;
                    z12 = true;
                    z10 = false;
                    z11 = false;
                } else {
                    if (k5.f4024c == -9223372036854775807L) {
                        iA = t5.g(pairS.first, q4).f2098c;
                        jLongValue2 = j19;
                        z9 = false;
                    } else {
                        obj3 = pairS.first;
                        iA = -1;
                        z9 = true;
                        jLongValue2 = ((Long) pairS.second).longValue();
                    }
                    z10 = e0Var.f4200e == 4;
                    z11 = z9;
                    z12 = false;
                    j14 = jLongValue2;
                }
                z6 = z12;
                z5 = z10;
                z7 = z11;
                long j20 = j14;
                s4 = s6;
                j5 = j20;
            } else {
                b5 = b9;
                i4 = -1;
                j4 = 1;
                t5 = t4;
                if (e0Var.f4197a.p()) {
                    iA = t5.a(z16);
                    s4 = s6;
                } else if (t5.b(obj3) == -1) {
                    int iT = T(s6, q4, i6, z16, obj3, e0Var.f4197a, t5);
                    s4 = s6;
                    t5 = t5;
                    q4 = q4;
                    if (iT == -1) {
                        iA2 = t5.a(z16);
                        z8 = true;
                    } else {
                        iA2 = iT;
                        z8 = false;
                    }
                    z6 = z8;
                    obj3 = obj3;
                    iA = iA2;
                    j6 = j19;
                    z5 = false;
                    z7 = false;
                    j5 = j6;
                } else {
                    s4 = s6;
                    if (j19 == -9223372036854775807L) {
                        int i7 = t5.g(obj3, q4).f2098c;
                        obj3 = obj3;
                        iA = i7;
                    } else if (z17) {
                        e0Var.f4197a.g(b5.f8058a, q4);
                        if (e0Var.f4197a.m(q4.f2098c, s4, 0L).n == e0Var.f4197a.b(b5.f8058a)) {
                            Pair pairI = t5.i(s4, q4, t5.g(obj3, q4).f2098c, j19 + q4.f2099e);
                            obj3 = pairI.first;
                            jK = ((Long) pairI.second).longValue();
                        } else if (t5.g(obj3, q4).d != -9223372036854775807L) {
                            obj3 = obj3;
                            jK = G.k(j19, 0L, q4.d - 1);
                        } else {
                            obj3 = obj3;
                            jK = j19;
                        }
                        j5 = jK;
                        iA = -1;
                        i4 = -1;
                        z5 = false;
                        z6 = false;
                        z7 = true;
                    } else {
                        obj3 = obj3;
                        iA = -1;
                        i4 = -1;
                        z5 = false;
                        z6 = false;
                        j6 = j19;
                        z7 = false;
                        j5 = j6;
                    }
                }
                z5 = false;
                z6 = false;
                j6 = j19;
                z7 = false;
                j5 = j6;
            }
            if (iA != i4) {
                Pair pairI2 = t5.i(s4, q4, iA, -9223372036854775807L);
                obj3 = pairI2.first;
                j7 = -9223372036854775807L;
                jLongValue = ((Long) pairI2.second).longValue();
            } else {
                jLongValue = j5;
                j7 = j5;
            }
            p072r0.B bP = u.p(t5, obj3, jLongValue);
            int i8 = bP.f8061e;
            boolean z18 = i8 == i4 || ((i5 = b5.f8061e) != i4 && i8 >= i5);
            boolean zEquals = b5.f8058a.equals(obj3);
            boolean z19 = zEquals && !b5.b() && !bP.b() && z18;
            Q qG = t5.g(obj3, q4);
            if (z17 || j19 != j7) {
                j8 = j7;
            } else {
                Object obj4 = b5.f8058a;
                int i9 = b5.f8059b;
                long j21 = j7;
                j8 = j21;
                if (obj4.equals(bP.f8058a)) {
                    if (b5.b()) {
                        qG.g(i9);
                    }
                    j8 = j21;
                    if (bP.b()) {
                        qG.g(bP.f8059b);
                        j8 = j21;
                    }
                }
            }
            p072r0.B b10 = !z19 ? bP : b5;
            if (!b10.b()) {
                if (zEquals && b5.b()) {
                    C0076a c0076aA = t5.g(obj3, q4).g.a(b5.f8059b);
                    c0076aA.getClass();
                    long j22 = e0Var.f4199c;
                    j9 = 0;
                    j9 = 0;
                    j12 = 0;
                    j9 = 0;
                    if (j22 == -9223372036854775807L || 0 > j22) {
                        int i10 = c0076aA.f2164a;
                        int i11 = b5.f8060c;
                        if (i10 > i11 && c0076aA.f2167e[i11] == 2) {
                            long j23 = t5.g(obj3, q4).d;
                            long jMin = jLongValue;
                            if (j23 != -9223372036854775807L) {
                                jMin = Math.min(j23 - j4, jLongValue);
                            }
                            long j24 = jMin;
                            j11 = j24;
                            j10 = j24;
                        }
                    }
                } else {
                    j9 = 0;
                }
                j10 = jLongValue;
                j11 = j8;
                j12 = j9;
            } else if (b10.equals(b5)) {
                j10 = e0Var.f4212s;
                j11 = j8;
                j12 = 0;
            } else {
                t5.g(b10.f8058a, q4);
                if (b10.f8060c == q4.e(b10.f8059b)) {
                    q4.g.getClass();
                }
                j11 = j8;
                j12 = 0;
                j10 = 0;
            }
            j13 = new J(b10, j10, j11, z5, z6, z7);
            r20 = zP;
            r22 = j12;
            f3 = j19;
        }
        p072r0.B b11 = j13.f4017a;
        ?? r15 = j13.f4019c;
        boolean z20 = j13.d;
        long jX = j13.f4018b;
        boolean z21 = (this.f4042R.f4198b.equals(b11) && jX == this.f4042R.f4212s) ? false : true;
        try {
            if (j13.f4020e) {
                try {
                    z13 = true;
                    if (this.f4042R.f4200e != 1) {
                        c5 = 4;
                        try {
                            m0(4);
                        } catch (Throwable th) {
                            th = th;
                            r11 = t5;
                            b6 = b11;
                            r21 = z13;
                            f5 = c5;
                            r23 = r15;
                            r12 = 0;
                        }
                    } else {
                        c5 = 4;
                    }
                    O(false, false, false, true);
                } catch (Throwable th2) {
                    th = th2;
                    z13 = true;
                    c5 = 4;
                    r11 = t5;
                    b6 = b11;
                    r21 = z13;
                    f5 = c5;
                    r23 = r15;
                    r12 = 0;
                }
            } else {
                z13 = true;
                c5 = 4;
            }
            m0[] m0VarArr = this.f4061k;
            int length = m0VarArr.length;
            ?? r16 = 0;
            while (r16 < length) {
                try {
                    m0 m0Var = m0VarArr[r16];
                    AbstractC0166a abstractC0166a = m0Var.f4284a;
                    if (!Objects.equals(abstractC0166a.f4150z, t5)) {
                        abstractC0166a.f4150z = t5;
                        abstractC0166a.x();
                    }
                    AbstractC0166a abstractC0166a2 = m0Var.f4286c;
                    if (abstractC0166a2 != null && !Objects.equals(abstractC0166a2.f4150z, t5)) {
                        abstractC0166a2.f4150z = t5;
                        abstractC0166a2.x();
                    }
                    r16++;
                } catch (Throwable th3) {
                    th = th3;
                    r11 = t5;
                    b6 = b11;
                    f5 = c5;
                    r23 = r15;
                    r12 = 0;
                    r21 = 1;
                }
            }
            try {
                if (z21) {
                    r16 = t5;
                    f3 = c5;
                    r22 = r15;
                    k4 = null;
                    k4 = null;
                    r13 = 0;
                    r15 = 0;
                    z14 = true;
                    z14 = true;
                    r25 = 1;
                    r20 = 1;
                    r27 = r22;
                    f8 = f3;
                    if (r16.p()) {
                        b6 = b11;
                        r26 = r27;
                        f7 = f8;
                    } else {
                        for (S s7 = this.f4027B.f4116i; s7 != null; s7 = s7.f4099m) {
                            if (s7.g.f4102a.equals(b11)) {
                                s7.g = this.f4027B.h(r16, s7.g);
                                s7.k();
                            }
                        }
                        try {
                            U u4 = this.f4027B;
                            b6 = b11;
                            try {
                                jX = X(b6, jX, u4.f4116i != u4.f4117j, z20);
                                r26 = r22;
                                f7 = f3;
                            } catch (Throwable th4) {
                                th = th4;
                                jX = jX;
                                r8 = r16;
                                r24 = r22;
                                f6 = f3;
                                r11 = r8;
                                r12 = r13;
                                r21 = r25;
                                r23 = r24;
                                f5 = f6;
                                e0 e0Var2 = this.f4042R;
                                T t8 = e0Var2.f4197a;
                                p072r0.B b12 = e0Var2.f4198b;
                                if (j13.f4021f) {
                                    j15 = jX;
                                } else {
                                    j15 = -9223372036854775807L;
                                }
                                b7 = b6;
                                B0(r11, b7, t8, b12, j15, false);
                                if (z21) {
                                    e0 e0Var3 = this.f4042R;
                                    obj = e0Var3.f4198b.f8058a;
                                    T t9 = e0Var3.f4197a;
                                    if (z21) {
                                        r9 = 0;
                                    } else {
                                        r9 = 0;
                                    }
                                    if (r9 != 0) {
                                        j16 = jX;
                                    } else {
                                        j16 = this.f4042R.d;
                                    }
                                    if (r11.b(obj) == -1) {
                                        r10 = f5;
                                    } else {
                                        r10 = 3;
                                    }
                                    this.f4042R = y(b7, jX, r23, j16, r9, r10);
                                } else {
                                    e0 e0Var4 = this.f4042R;
                                    obj = e0Var4.f4198b.f8058a;
                                    T t10 = e0Var4.f4197a;
                                    if (z21) {
                                        r9 = 0;
                                    } else {
                                        r9 = 0;
                                    }
                                    if (r9 != 0) {
                                        j16 = jX;
                                    } else {
                                        j16 = this.f4042R.d;
                                    }
                                    if (r11.b(obj) == -1) {
                                        r10 = f5;
                                    } else {
                                        r10 = 3;
                                    }
                                    this.f4042R = y(b7, jX, r23, j16, r9, r10);
                                }
                                P();
                                R(r11, this.f4042R.f4197a);
                                this.f4042R = this.f4042R.j(r11);
                                if (!r11.p()) {
                                    this.f4056f0 = r12;
                                }
                                u(false);
                                this.f4073r.e(2);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            b6 = b11;
                            r8 = r16;
                            r13 = r15;
                            r25 = r20;
                            r24 = r22;
                            f6 = f3;
                            r11 = r8;
                            r12 = r13;
                            r21 = r25;
                            r23 = r24;
                            f5 = f6;
                            e0 e0Var5 = this.f4042R;
                            T t11 = e0Var5.f4197a;
                            p072r0.B b13 = e0Var5.f4198b;
                            if (j13.f4021f) {
                                j15 = jX;
                            } else {
                                j15 = -9223372036854775807L;
                            }
                            b7 = b6;
                            B0(r11, b7, t11, b13, j15, false);
                            if (z21) {
                                e0 e0Var6 = this.f4042R;
                                obj = e0Var6.f4198b.f8058a;
                                T t12 = e0Var6.f4197a;
                                if (z21) {
                                    r9 = 0;
                                } else {
                                    r9 = 0;
                                }
                                if (r9 != 0) {
                                    j16 = jX;
                                } else {
                                    j16 = this.f4042R.d;
                                }
                                if (r11.b(obj) == -1) {
                                    r10 = f5;
                                } else {
                                    r10 = 3;
                                }
                                this.f4042R = y(b7, jX, r23, j16, r9, r10);
                            } else {
                                e0 e0Var7 = this.f4042R;
                                obj = e0Var7.f4198b.f8058a;
                                T t13 = e0Var7.f4197a;
                                if (z21) {
                                    r9 = 0;
                                } else {
                                    r9 = 0;
                                }
                                if (r9 != 0) {
                                    j16 = jX;
                                } else {
                                    j16 = this.f4042R.d;
                                }
                                if (r11.b(obj) == -1) {
                                    r10 = f5;
                                } else {
                                    r10 = 3;
                                }
                                this.f4042R = y(b7, jX, r23, j16, r9, r10);
                            }
                            P();
                            R(r11, this.f4042R.f4197a);
                            this.f4042R = this.f4042R.j(r11);
                            if (!r11.p()) {
                                this.f4056f0 = r12;
                            }
                            u(false);
                            this.f4073r.e(2);
                            throw th;
                        }
                    }
                    e0 e0Var8 = this.f4042R;
                    T t14 = e0Var8.f4197a;
                    p072r0.B b14 = e0Var8.f4198b;
                    if (j13.f4021f) {
                        j17 = jX;
                    } else {
                        j17 = -9223372036854775807L;
                    }
                    b8 = b6;
                    B0(t4, b8, t14, b14, j17, false);
                    if (z21) {
                        e0 e0Var9 = this.f4042R;
                        obj2 = e0Var9.f4198b.f8058a;
                        T t15 = e0Var9.f4197a;
                        if (z21) {
                            z15 = false;
                        } else {
                            z15 = false;
                        }
                        if (z15) {
                            j18 = jX;
                        } else {
                            j18 = this.f4042R.d;
                        }
                        if (t4.b(obj2) == -1) {
                            r14 = f7;
                        } else {
                            r14 = 3;
                        }
                        this.f4042R = y(b8, jX, r26, j18, z15, r14);
                    } else {
                        e0 e0Var10 = this.f4042R;
                        obj2 = e0Var10.f4198b.f8058a;
                        T t16 = e0Var10.f4197a;
                        if (z21) {
                            z15 = false;
                        } else {
                            z15 = false;
                        }
                        if (z15) {
                            j18 = jX;
                        } else {
                            j18 = this.f4042R.d;
                        }
                        if (t4.b(obj2) == -1) {
                            r14 = f7;
                        } else {
                            r14 = 3;
                        }
                        this.f4042R = y(b8, jX, r26, j18, z15, r14);
                    }
                    P();
                    R(t4, this.f4042R.f4197a);
                    this.f4042R = this.f4042R.j(t4);
                    if (!t4.p()) {
                        this.f4056f0 = k4;
                    }
                    u(false);
                    this.f4073r.e(2);
                    return;
                }
                try {
                    S s8 = this.f4027B.f4117j;
                    ?? M3 = s8 == null ? r22 : m(s8);
                    ?? M4 = (!d() || (s5 = this.f4027B.f4118k) == null) ? r22 : m(s5);
                    try {
                        char c6 = c5;
                        try {
                            f3 = c6;
                            r22 = r15;
                            r15 = 0;
                            k4 = null;
                            k4 = null;
                            k4 = null;
                            r20 = 1;
                            z14 = true;
                            z14 = true;
                            z14 = true;
                            try {
                                int iS = this.f4027B.s(t4, this.f4057g0, M3, M4);
                                if ((iS & 1) != 0) {
                                    V(false);
                                    r27 = r22;
                                    f8 = f3;
                                } else {
                                    r27 = r22;
                                    f8 = f3;
                                    if ((iS & 2) != 0) {
                                        g();
                                        r27 = r22;
                                        f8 = f3;
                                    }
                                }
                                b6 = b11;
                                r26 = r27;
                                f7 = f8;
                                e0 e0Var11 = this.f4042R;
                                T t17 = e0Var11.f4197a;
                                p072r0.B b15 = e0Var11.f4198b;
                                if (j13.f4021f) {
                                    j17 = jX;
                                } else {
                                    j17 = -9223372036854775807L;
                                }
                                b8 = b6;
                                B0(t4, b8, t17, b15, j17, false);
                                if (z21 || r26 != this.f4042R.f4199c) {
                                    e0 e0Var12 = this.f4042R;
                                    obj2 = e0Var12.f4198b.f8058a;
                                    T t18 = e0Var12.f4197a;
                                    if (z21 || !z4 || t18.p() || t18.g(obj2, this.f4076v).f2100f) {
                                        z15 = false;
                                    } else {
                                        z15 = z14;
                                    }
                                    if (z15) {
                                        j18 = jX;
                                    } else {
                                        j18 = this.f4042R.d;
                                    }
                                    if (t4.b(obj2) == -1) {
                                        r14 = f7;
                                    } else {
                                        r14 = 3;
                                    }
                                    this.f4042R = y(b8, jX, r26, j18, z15, r14);
                                }
                                P();
                                R(t4, this.f4042R.f4197a);
                                this.f4042R = this.f4042R.j(t4);
                                if (!t4.p()) {
                                    this.f4056f0 = k4;
                                }
                                u(false);
                                this.f4073r.e(2);
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                                r16 = t4;
                                b6 = b11;
                                r8 = r16;
                                r13 = r15;
                                r25 = r20;
                                r24 = r22;
                                f6 = f3;
                                r11 = r8;
                                r12 = r13;
                                r21 = r25;
                                r23 = r24;
                                f5 = f6;
                                e0 e0Var13 = this.f4042R;
                                T t19 = e0Var13.f4197a;
                                p072r0.B b16 = e0Var13.f4198b;
                                if (j13.f4021f) {
                                    j15 = jX;
                                } else {
                                    j15 = -9223372036854775807L;
                                }
                                b7 = b6;
                                B0(r11, b7, t19, b16, j15, false);
                                if (z21) {
                                    e0 e0Var14 = this.f4042R;
                                    obj = e0Var14.f4198b.f8058a;
                                    T t110 = e0Var14.f4197a;
                                    if (z21) {
                                        r9 = 0;
                                    } else {
                                        r9 = 0;
                                    }
                                    if (r9 != 0) {
                                        j16 = jX;
                                    } else {
                                        j16 = this.f4042R.d;
                                    }
                                    if (r11.b(obj) == -1) {
                                        r10 = f5;
                                    } else {
                                        r10 = 3;
                                    }
                                    this.f4042R = y(b7, jX, r23, j16, r9, r10);
                                } else {
                                    e0 e0Var15 = this.f4042R;
                                    obj = e0Var15.f4198b.f8058a;
                                    T t111 = e0Var15.f4197a;
                                    if (z21) {
                                        r9 = 0;
                                    } else {
                                        r9 = 0;
                                    }
                                    if (r9 != 0) {
                                        j16 = jX;
                                    } else {
                                        j16 = this.f4042R.d;
                                    }
                                    if (r11.b(obj) == -1) {
                                        r10 = f5;
                                    } else {
                                        r10 = 3;
                                    }
                                    this.f4042R = y(b7, jX, r23, j16, r9, r10);
                                }
                                P();
                                R(r11, this.f4042R.f4197a);
                                this.f4042R = this.f4042R.j(r11);
                                if (!r11.p()) {
                                    this.f4056f0 = r12;
                                }
                                u(false);
                                this.f4073r.e(2);
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            r16 = t4;
                            f3 = c6;
                            r22 = r15;
                            r15 = 0;
                            r20 = 1;
                            b6 = b11;
                            r8 = r16;
                            r13 = r15;
                            r25 = r20;
                            r24 = r22;
                            f6 = f3;
                            r11 = r8;
                            r12 = r13;
                            r21 = r25;
                            r23 = r24;
                            f5 = f6;
                            e0 e0Var16 = this.f4042R;
                            T t112 = e0Var16.f4197a;
                            p072r0.B b17 = e0Var16.f4198b;
                            if (j13.f4021f) {
                                j15 = jX;
                            } else {
                                j15 = -9223372036854775807L;
                            }
                            b7 = b6;
                            B0(r11, b7, t112, b17, j15, false);
                            if (z21) {
                                e0 e0Var17 = this.f4042R;
                                obj = e0Var17.f4198b.f8058a;
                                T t113 = e0Var17.f4197a;
                                if (z21) {
                                    r9 = 0;
                                } else {
                                    r9 = 0;
                                }
                                if (r9 != 0) {
                                    j16 = jX;
                                } else {
                                    j16 = this.f4042R.d;
                                }
                                if (r11.b(obj) == -1) {
                                    r10 = f5;
                                } else {
                                    r10 = 3;
                                }
                                this.f4042R = y(b7, jX, r23, j16, r9, r10);
                            } else {
                                e0 e0Var18 = this.f4042R;
                                obj = e0Var18.f4198b.f8058a;
                                T t114 = e0Var18.f4197a;
                                if (z21) {
                                    r9 = 0;
                                } else {
                                    r9 = 0;
                                }
                                if (r9 != 0) {
                                    j16 = jX;
                                } else {
                                    j16 = this.f4042R.d;
                                }
                                if (r11.b(obj) == -1) {
                                    r10 = f5;
                                } else {
                                    r10 = 3;
                                }
                                this.f4042R = y(b7, jX, r23, j16, r9, r10);
                            }
                            P();
                            R(r11, this.f4042R.f4197a);
                            this.f4042R = this.f4042R.j(r11);
                            if (!r11.p()) {
                                this.f4056f0 = r12;
                            }
                            u(false);
                            this.f4073r.e(2);
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        t6 = t4;
                        f3 = c5;
                        r16 = t6;
                        r22 = r15;
                        r15 = 0;
                        r20 = 1;
                        b6 = b11;
                        r8 = r16;
                        r13 = r15;
                        r25 = r20;
                        r24 = r22;
                        f6 = f3;
                        r11 = r8;
                        r12 = r13;
                        r21 = r25;
                        r23 = r24;
                        f5 = f6;
                        e0 e0Var19 = this.f4042R;
                        T t115 = e0Var19.f4197a;
                        p072r0.B b18 = e0Var19.f4198b;
                        if (j13.f4021f) {
                            j15 = jX;
                        } else {
                            j15 = -9223372036854775807L;
                        }
                        b7 = b6;
                        B0(r11, b7, t115, b18, j15, false);
                        if (z21) {
                            e0 e0Var110 = this.f4042R;
                            obj = e0Var110.f4198b.f8058a;
                            T t116 = e0Var110.f4197a;
                            if (z21) {
                                r9 = 0;
                            } else {
                                r9 = 0;
                            }
                            if (r9 != 0) {
                                j16 = jX;
                            } else {
                                j16 = this.f4042R.d;
                            }
                            if (r11.b(obj) == -1) {
                                r10 = f5;
                            } else {
                                r10 = 3;
                            }
                            this.f4042R = y(b7, jX, r23, j16, r9, r10);
                        } else {
                            e0 e0Var111 = this.f4042R;
                            obj = e0Var111.f4198b.f8058a;
                            T t117 = e0Var111.f4197a;
                            if (z21) {
                                r9 = 0;
                            } else {
                                r9 = 0;
                            }
                            if (r9 != 0) {
                                j16 = jX;
                            } else {
                                j16 = this.f4042R.d;
                            }
                            if (r11.b(obj) == -1) {
                                r10 = f5;
                            } else {
                                r10 = 3;
                            }
                            this.f4042R = y(b7, jX, r23, j16, r9, r10);
                        }
                        P();
                        R(r11, this.f4042R.f4197a);
                        this.f4042R = this.f4042R.j(r11);
                        if (!r11.p()) {
                            this.f4056f0 = r12;
                        }
                        u(false);
                        this.f4073r.e(2);
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    t6 = t5;
                }
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (Throwable th11) {
            th = th11;
            r11 = t5;
            b6 = b11;
            r23 = r15;
            r12 = 0;
            r21 = 1;
            f5 = 5.6E-45f;
        }
        e0 e0Var112 = this.f4042R;
        T t118 = e0Var112.f4197a;
        p072r0.B b19 = e0Var112.f4198b;
        if (j13.f4021f) {
            j15 = jX;
        } else {
            j15 = -9223372036854775807L;
        }
        b7 = b6;
        B0(r11, b7, t118, b19, j15, false);
        if (z21 || r23 != this.f4042R.f4199c) {
            e0 e0Var113 = this.f4042R;
            obj = e0Var113.f4198b.f8058a;
            T t119 = e0Var113.f4197a;
            if (z21 || !z4 || t119.p() || t119.g(obj, this.f4076v).f2100f) {
                r9 = 0;
            } else {
                r9 = r21;
            }
            if (r9 != 0) {
                j16 = jX;
            } else {
                j16 = this.f4042R.d;
            }
            if (r11.b(obj) == -1) {
                r10 = f5;
            } else {
                r10 = 3;
            }
            this.f4042R = y(b7, jX, r23, j16, r9, r10);
        }
        P();
        R(r11, this.f4042R.f4197a);
        this.f4042R = this.f4042R.j(r11);
        if (!r11.p()) {
            this.f4056f0 = r12;
        }
        u(false);
        this.f4073r.e(2);
        throw th;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, r0.e0] */
    public final void v0() {
        S s4 = this.f4027B.f4119l;
        boolean z4 = this.f4049Y || (s4 != null && s4.f4089a.c());
        e0 e0Var = this.f4042R;
        if (z4 != e0Var.g) {
            this.f4042R = e0Var.b(z4);
        }
    }

    public final void w(InterfaceC0338z interfaceC0338z) {
        S s4;
        U u = this.f4027B;
        S s5 = u.f4119l;
        h hVar = this.x;
        if (s5 != null && s5.f4089a == interfaceC0338z) {
            s5.getClass();
            if (!s5.f4092e) {
                float f3 = hVar.d().f2082a;
                e0 e0Var = this.f4042R;
                s5.f(f3, e0Var.f4197a, e0Var.f4206l);
            }
            w0(s5.g.f4102a, s5.f4100o);
            if (s5 == u.f4116i) {
                Q(s5.g.f4103b, true);
                k(new boolean[this.f4061k.length], u.f4117j.e());
                s5.f4094h = true;
                e0 e0Var2 = this.f4042R;
                p072r0.B b5 = e0Var2.f4198b;
                long j4 = s5.g.f4103b;
                this.f4042R = y(b5, j4, e0Var2.f4199c, j4, false, 5);
            }
            C();
            return;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= u.f4123q.size()) {
                s4 = null;
                break;
            }
            s4 = (S) u.f4123q.get(i4);
            if (s4.f4089a == interfaceC0338z) {
                break;
            } else {
                i4++;
            }
        }
        if (s4 != null) {
            a.u(true ^ s4.f4092e);
            float f5 = hVar.d().f2082a;
            e0 e0Var3 = this.f4042R;
            s4.f(f5, e0Var3.f4197a, e0Var3.f4206l);
            S s6 = u.f4120m;
            if (s6 == null || s6.f4089a != interfaceC0338z) {
                return;
            }
            D();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x007b  */
    public final void w0(p072r0.B b5, v vVar) {
        boolean z4;
        S s4 = this.f4027B.f4119l;
        s4.getClass();
        o(s4.d());
        if (r0(this.f4042R.f4197a, s4.g.f4102a)) {
            long j4 = this.f4029D.f4191h;
        }
        T t4 = this.f4042R.f4197a;
        float f3 = this.x.d().f2082a;
        boolean z5 = this.f4042R.f4206l;
        r[] rVarArr = vVar.f8643c;
        C0172g c0172g = (C0172g) this.f4070p;
        c0172g.getClass();
        p091v2.f0 f0Var = c0172g.f4234o;
        m mVar = this.f4031F;
        Integer num = (Integer) f0Var.get(mVar.f4467a);
        int iIntValue = (num == null || num.intValue() == -1) ? c0172g.f4232l : num.intValue();
        C0171f c0171f = (C0171f) c0172g.f4235p.get(mVar);
        c0171f.getClass();
        if (iIntValue == -1) {
            C0098x c0098x = t4.m(t4.g(b5.f8058a, c0172g.f4224b).f2098c, c0172g.f4223a, 0L).f2105c.f2026b;
            if (c0098x == null) {
                z4 = false;
            } else {
                String scheme = c0098x.f2288a.getScheme();
                if (TextUtils.isEmpty(scheme) || C0172g.f4222r.contains(scheme)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            int length = rVarArr.length;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int i6 = 13107200;
                if (i4 < length) {
                    r rVar = rVarArr[i4];
                    if (rVar != null) {
                        switch (rVar.j().f2119c) {
                            case -2:
                                i6 = 0;
                                i5 += i6;
                                break;
                            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                            case 1:
                                i5 += i6;
                                break;
                            case 0:
                                i6 = 144310272;
                                i5 += i6;
                                break;
                            case 2:
                                i6 = z4 ? 19660800 : 131072000;
                                i5 += i6;
                                break;
                            case 3:
                            case M.j.STRING_FIELD_NUMBER /* 5 */:
                            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                i6 = 131072;
                                i5 += i6;
                                break;
                            case 4:
                                i6 = 26214400;
                                i5 += i6;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    }
                    i4++;
                } else {
                    iIntValue = G.j(i5, 13107200, 210239488);
                }
            }
        }
        c0171f.f4216c = iIntValue;
        c0172g.c();
    }

    public final void x(J j4, float f3, boolean z4, boolean z5) {
        int i4;
        if (z4) {
            if (z5) {
                this.f4043S.c(1);
            }
            this.f4042R = this.f4042R.g(j4);
        }
        float f5 = j4.f2082a;
        S s4 = this.f4027B.f4116i;
        while (true) {
            i4 = 0;
            if (s4 == null) {
                break;
            }
            r[] rVarArr = s4.f4100o.f8643c;
            int length = rVarArr.length;
            while (i4 < length) {
                r rVar = rVarArr[i4];
                if (rVar != null) {
                    rVar.n(f5);
                }
                i4++;
            }
            s4 = s4.f4099m;
        }
        m0[] m0VarArr = this.f4061k;
        int length2 = m0VarArr.length;
        while (i4 < length2) {
            m0 m0Var = m0VarArr[i4];
            float f6 = j4.f2082a;
            m0Var.f4284a.C(f3, f6);
            AbstractC0166a abstractC0166a = m0Var.f4286c;
            if (abstractC0166a != null) {
                abstractC0166a.C(f3, f6);
            }
            i4++;
        }
    }

    public final void x0(int i4, int i5, List list) throws Throwable {
        this.f4043S.c(1);
        d0 d0Var = this.f4028C;
        d0Var.getClass();
        ArrayList arrayList = d0Var.f4177b;
        a.i(i4 >= 0 && i4 <= i5 && i5 <= arrayList.size());
        a.i(list.size() == i5 - i4);
        for (int i6 = i4; i6 < i5; i6++) {
            ((c0) arrayList.get(i6)).f4168a.v((U.A) list.get(i6 - i4));
        }
        v(d0Var.b(), false);
    }

    public final e0 y(p072r0.B b5, long j4, long j5, long j6, boolean z4, int i4) {
        a0 a0VarF;
        boolean z5;
        this.f4060j0 = (!this.f4060j0 && j4 == this.f4042R.f4212s && b5.equals(this.f4042R.f4198b)) ? false : true;
        P();
        e0 e0Var = this.f4042R;
        k0 k0Var = e0Var.f4202h;
        v vVar = e0Var.f4203i;
        List list = e0Var.f4204j;
        if (this.f4028C.f4184k) {
            S s4 = this.f4027B.f4116i;
            k0Var = s4 == null ? k0.d : s4.n;
            vVar = s4 == null ? this.f4068o : s4.f4100o;
            r[] rVarArr = vVar.f8643c;
            F f3 = new F(4);
            boolean z6 = false;
            for (r rVar : rVarArr) {
                if (rVar != null) {
                    U.F f5 = rVar.c(0).f2264l;
                    if (f5 == null) {
                        f3.b(new U.F(new E[0]));
                    } else {
                        f3.b(f5);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                a0VarF = f3.f();
            } else {
                p091v2.G g = I.f8912l;
                a0VarF = a0.f8942o;
            }
            list = a0VarF;
            if (s4 != null) {
                T t4 = s4.g;
                if (t4.f4104c != j5) {
                    s4.g = t4.a(j5);
                }
            }
            m0[] m0VarArr = this.f4061k;
            U u = this.f4027B;
            S s5 = u.f4116i;
            if (s5 == u.f4117j && s5 != null) {
                v vVar2 = s5.f4100o;
                int i5 = 0;
                boolean z7 = false;
                while (true) {
                    if (i5 >= m0VarArr.length) {
                        z5 = true;
                        break;
                    }
                    if (vVar2.b(i5)) {
                        if (m0VarArr[i5].f4284a.f4140l != 1) {
                            z5 = false;
                            break;
                        }
                        if (vVar2.f8642b[i5].f4263a != 0) {
                            z7 = true;
                        }
                    }
                    i5++;
                }
                boolean z8 = z7 && z5;
                if (z8 != this.f4054d0) {
                    this.f4054d0 = z8;
                    if (!z8 && this.f4042R.f4209p) {
                        this.f4073r.e(2);
                    }
                }
            }
        } else if (!b5.equals(e0Var.f4198b)) {
            k0Var = k0.d;
            vVar = this.f4068o;
            list = a0.f8942o;
        }
        k0 k0Var2 = k0Var;
        v vVar3 = vVar;
        List list2 = list;
        if (z4) {
            I i6 = this.f4043S;
            if (!i6.f4015c || i6.d == 5) {
                i6.f4014b = true;
                i6.f4015c = true;
                i6.d = i4;
            } else {
                a.i(i4 == 5);
            }
        }
        e0 e0Var2 = this.f4042R;
        return e0Var2.d(b5, j4, j5, j6, o(e0Var2.f4210q), k0Var2, vVar3, list2);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x029c  */
    /* JADX WARN: Code duplicated, block: B:152:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:206:0x038c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0390  */
    /* JADX WARN: Code duplicated, block: B:210:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:215:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:217:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:231:0x03de  */
    /* JADX WARN: Code duplicated, block: B:244:0x0400  */
    /* JADX WARN: Code duplicated, block: B:324:0x052d  */
    /* JADX WARN: Type inference failed for: r1v49, types: [java.lang.Object, r0.z] */
    /* JADX WARN: Type inference failed for: r2v58, types: [java.lang.Object, r0.z] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, r0.z] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void y0() {
        S s4;
        S s5;
        S s6;
        boolean z4;
        boolean z5;
        v vVar;
        S s7;
        S s8;
        S s9;
        v vVar2;
        int length;
        int i4;
        AbstractC0166a abstractC0166a;
        boolean zB;
        AbstractC0166a abstractC0166a2;
        byte b5;
        int i5;
        int i6;
        S s10;
        S s11;
        boolean z6;
        int i7;
        if (this.f4042R.f4197a.p() || !this.f4028C.f4184k) {
            return;
        }
        this.f4027B.m(this.f4057g0);
        U u = this.f4027B;
        S s12 = u.f4119l;
        long j4 = -9223372036854775807L;
        if (s12 == null || (!s12.g.f4109j && s12.g() && u.f4119l.g.f4105e != -9223372036854775807L && u.n < 100)) {
            U u4 = this.f4027B;
            long j5 = this.f4057g0;
            e0 e0Var = this.f4042R;
            S s13 = u4.f4119l;
            T tD = s13 == null ? u4.d(e0Var.f4197a, e0Var.f4198b, e0Var.f4199c, e0Var.f4212s) : u4.c(e0Var.f4197a, s13, j5);
            if (tD != null) {
                U u5 = this.f4027B;
                S s14 = u5.f4119l;
                long j6 = s14 == null ? 1000000000000L : (s14.f4101p + s14.g.f4105e) - tD.f4103b;
                int i8 = 0;
                while (true) {
                    if (i8 >= u5.f4123q.size()) {
                        s4 = null;
                        break;
                    }
                    T t4 = ((S) u5.f4123q.get(i8)).g;
                    long j7 = t4.f4105e;
                    long j8 = tD.f4105e;
                    if ((j7 == -9223372036854775807L || j7 == j8) && t4.f4103b == tD.f4103b && t4.f4102a.equals(tD.f4102a)) {
                        s4 = (S) u5.f4123q.remove(i8);
                        break;
                    }
                    i8++;
                }
                if (s4 == null) {
                    L l3 = (L) u5.f4113e.f326l;
                    AbstractC0166a[] abstractC0166aArr = l3.f4063l;
                    u uVar = l3.n;
                    N n = l3.f4070p;
                    m mVar = l3.f4031F;
                    C0172g c0172g = (C0172g) n;
                    c0172g.getClass();
                    C1.i iVar = new C1.i(c0172g, mVar);
                    d0 d0Var = l3.f4028C;
                    v vVar3 = l3.f4068o;
                    l3.f4066m0.getClass();
                    s4 = new S(abstractC0166aArr, j6, uVar, iVar, d0Var, tD, vVar3);
                } else {
                    s4.g = tD;
                    s4.f4101p = j6;
                }
                S s15 = u5.f4119l;
                if (s15 == null) {
                    u5.f4116i = s4;
                    u5.f4117j = s4;
                    u5.f4118k = s4;
                } else if (s4 != s15.f4099m) {
                    s15.b();
                    s15.f4099m = s4;
                    s15.c();
                }
                u5.f4121o = null;
                u5.f4119l = s4;
                u5.n++;
                u5.l();
                if (!s4.d) {
                    long j9 = tD.f4103b;
                    s4.d = true;
                    s4.f4089a.m(this, j9);
                } else if (s4.f4092e) {
                    this.f4073r.a(8, s4.f4089a).b();
                }
                if (this.f4027B.f4116i == s4) {
                    Q(tD.f4103b, true);
                }
                u(false);
            } else {
                j4 = -9223372036854775807L;
            }
        } else {
            j4 = -9223372036854775807L;
        }
        if (this.f4049Y) {
            this.f4049Y = z(this.f4027B.f4119l);
            v0();
        } else {
            C();
        }
        U u6 = this.f4027B;
        if (!this.f4046V && this.f4034I && !this.f4069o0 && !d() && (s10 = u6.f4118k) != null && s10 == u6.f4117j && (s11 = s10.f4099m) != null && (z6 = s11.f4092e)) {
            a.u(z6);
            if (((long) ((s11.e() - this.f4057g0) / this.x.d().f2082a)) <= 10000000) {
                S s16 = u6.f4118k;
                s16.getClass();
                u6.f4118k = s16.f4099m;
                u6.l();
                u6.f4118k.getClass();
                m0[] m0VarArr = this.f4061k;
                S s17 = u6.f4118k;
                if (s17 != null) {
                    v vVar4 = s17.f4100o;
                    for (int i9 = 0; i9 < m0VarArr.length; i9++) {
                        if (vVar4.b(i9)) {
                            m0 m0Var = m0VarArr[i9];
                            if (m0Var.f4286c != null && !m0Var.f()) {
                                m0 m0Var2 = m0VarArr[i9];
                                a.u(!m0Var2.f());
                                if (m0.h(m0Var2.f4284a)) {
                                    i7 = 3;
                                } else {
                                    AbstractC0166a abstractC0166a3 = m0Var2.f4286c;
                                    i7 = (abstractC0166a3 == null || abstractC0166a3.f4145r == 0) ? 2 : 4;
                                }
                                m0Var2.d = i7;
                                j(s17, i9, false, s17.e());
                            }
                        }
                    }
                    if (d()) {
                        this.f4067n0 = s17.f4089a.j();
                        if (!s17.g()) {
                            u6.n(s17);
                            u(false);
                            C();
                        }
                    }
                }
            }
        }
        boolean z7 = this.f4034I;
        m0[] m0VarArr2 = this.f4061k;
        U u7 = this.f4027B;
        S s18 = u7.f4117j;
        if (s18 != null) {
            if (s18.f4099m == null || this.f4046V) {
                if (s18.g.f4109j || this.f4046V) {
                    for (m0 m0Var3 : m0VarArr2) {
                        if (m0Var3.d(s18) != null) {
                            AbstractC0166a abstractC0166aD = m0Var3.d(s18);
                            abstractC0166aD.getClass();
                            if (abstractC0166aD.l()) {
                                long j10 = s18.g.f4105e;
                                long j11 = (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? -9223372036854775807L : j10 + s18.f4101p;
                                AbstractC0166a abstractC0166aD2 = m0Var3.d(s18);
                                abstractC0166aD2.getClass();
                                m0.l(abstractC0166aD2, j11);
                            }
                        }
                    }
                }
            } else if (s18.f4092e) {
                int i10 = 0;
                while (true) {
                    if (i10 >= m0VarArr2.length) {
                        if (!d() || u7.f4118k != u7.f4117j) {
                            S s19 = s18.f4099m;
                            if (!s19.f4092e && this.f4057g0 < s19.e()) {
                                break;
                            }
                            S s20 = s18.f4099m;
                            boolean z8 = s20.f4092e;
                            if (!z8) {
                                vVar = s18.f4100o;
                                s7 = u7.f4118k;
                                s8 = u7.f4117j;
                                if (s7 == s8) {
                                    s8.getClass();
                                    u7.f4118k = s8.f4099m;
                                }
                                S s21 = u7.f4117j;
                                s21.getClass();
                                u7.f4117j = s21.f4099m;
                                u7.l();
                                s9 = u7.f4117j;
                                s9.getClass();
                                vVar2 = s9.f4100o;
                                T t5 = this.f4042R.f4197a;
                                B0(t5, s9.g.f4102a, t5, s18.g.f4102a, -9223372036854775807L, false);
                                if (s9.f4092e) {
                                    length = m0VarArr2.length;
                                    for (i4 = 0; i4 < length; i4++) {
                                        m0 m0Var4 = m0VarArr2[i4];
                                        long jE = s9.e();
                                        abstractC0166a = m0Var4.f4284a;
                                        int i11 = m0Var4.f4285b;
                                        zB = vVar.b(i11);
                                        boolean zB2 = vVar2.b(i11);
                                        abstractC0166a2 = m0Var4.f4286c;
                                        if (abstractC0166a2 != null) {
                                            abstractC0166a2 = abstractC0166a;
                                        } else {
                                            abstractC0166a2 = abstractC0166a;
                                        }
                                        if (zB) {
                                            b5 = -2;
                                        } else {
                                            b5 = -2;
                                        }
                                    }
                                    break;
                                    break;
                                }
                                length = m0VarArr2.length;
                                while (i4 < length) {
                                    m0 m0Var5 = m0VarArr2[i4];
                                    long jE2 = s9.e();
                                    abstractC0166a = m0Var5.f4284a;
                                    int i12 = m0Var5.f4285b;
                                    zB = vVar.b(i12);
                                    boolean zB3 = vVar2.b(i12);
                                    abstractC0166a2 = m0Var5.f4286c;
                                    if (abstractC0166a2 != null) {
                                        abstractC0166a2 = abstractC0166a;
                                    } else {
                                        abstractC0166a2 = abstractC0166a;
                                    }
                                    if (zB) {
                                        b5 = -2;
                                    } else {
                                        b5 = -2;
                                    }
                                }
                                break;
                                break;
                            }
                            a.u(z8);
                            if (((long) ((s20.e() - this.f4057g0) / this.x.d().f2082a)) > 10000000) {
                                break;
                            }
                            vVar = s18.f4100o;
                            s7 = u7.f4118k;
                            s8 = u7.f4117j;
                            if (s7 == s8) {
                                s8.getClass();
                                u7.f4118k = s8.f4099m;
                            }
                            S s22 = u7.f4117j;
                            s22.getClass();
                            u7.f4117j = s22.f4099m;
                            u7.l();
                            s9 = u7.f4117j;
                            s9.getClass();
                            vVar2 = s9.f4100o;
                            T t6 = this.f4042R.f4197a;
                            B0(t6, s9.g.f4102a, t6, s18.g.f4102a, -9223372036854775807L, false);
                            if (s9.f4092e && ((z7 && this.f4067n0 != j4) || s9.f4089a.j() != j4)) {
                                this.f4067n0 = j4;
                                boolean z9 = z7 && !this.f4069o0;
                                if (z9) {
                                    for (int i13 = 0; i13 < m0VarArr2.length; i13++) {
                                        boolean zB4 = vVar2.b(i13);
                                        r[] rVarArr = vVar2.f8643c;
                                        if (zB4 && m0VarArr2[i13].f4284a.f4140l != -2 && !U.G.a(rVarArr[i13].k().n, rVarArr[i13].k().f2263k) && !m0VarArr2[i13].f()) {
                                            z9 = false;
                                            break;
                                        }
                                    }
                                }
                                if (!z9) {
                                    long jE3 = s9.e();
                                    for (m0 m0Var6 : m0VarArr2) {
                                        AbstractC0166a abstractC0166a4 = m0Var6.f4286c;
                                        AbstractC0166a abstractC0166a5 = m0Var6.f4284a;
                                        if (m0.h(abstractC0166a5) && (i6 = m0Var6.d) != 4 && i6 != 2) {
                                            m0.l(abstractC0166a5, jE3);
                                        }
                                        if (abstractC0166a4 != null) {
                                            if ((abstractC0166a4.f4145r != 0) && m0Var6.d != 3) {
                                                m0.l(abstractC0166a4, jE3);
                                            }
                                        }
                                    }
                                    if (!s9.g()) {
                                        u7.n(s9);
                                        u(false);
                                        C();
                                        break;
                                    }
                                    break;
                                }
                                length = m0VarArr2.length;
                                while (i4 < length) {
                                    m0 m0Var7 = m0VarArr2[i4];
                                    long jE4 = s9.e();
                                    abstractC0166a = m0Var7.f4284a;
                                    int i14 = m0Var7.f4285b;
                                    zB = vVar.b(i14);
                                    boolean zB5 = vVar2.b(i14);
                                    abstractC0166a2 = m0Var7.f4286c;
                                    if (abstractC0166a2 != null) {
                                        abstractC0166a2 = abstractC0166a;
                                    } else {
                                        abstractC0166a2 = abstractC0166a;
                                    }
                                    if (zB) {
                                        b5 = -2;
                                    } else {
                                        b5 = -2;
                                    }
                                }
                                break;
                                break;
                            }
                            length = m0VarArr2.length;
                            while (i4 < length) {
                                m0 m0Var8 = m0VarArr2[i4];
                                long jE5 = s9.e();
                                abstractC0166a = m0Var8.f4284a;
                                int i15 = m0Var8.f4285b;
                                zB = vVar.b(i15);
                                boolean zB6 = vVar2.b(i15);
                                abstractC0166a2 = m0Var8.f4286c;
                                if (abstractC0166a2 != null || (i5 = m0Var8.d) == 3 || (i5 == 0 && m0.h(abstractC0166a))) {
                                    abstractC0166a2 = abstractC0166a;
                                }
                                if (zB || abstractC0166a2.x) {
                                    b5 = -2;
                                } else {
                                    int i16 = abstractC0166a.f4140l;
                                    b5 = -2;
                                    boolean z10 = i16 == -2;
                                    l0 l0Var = vVar.f8642b[i15];
                                    l0 l0Var2 = vVar2.f8642b[i15];
                                    if (!zB6 || !Objects.equals(l0Var2, l0Var) || z10 || m0Var8.f()) {
                                        m0.l(abstractC0166a2, jE5);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    }
                    m0 m0Var9 = m0VarArr2[i10];
                    if (!m0Var9.e(s18, m0Var9.f4284a) || !m0Var9.e(s18, m0Var9.f4286c)) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        U u8 = this.f4027B;
        S s23 = u8.f4117j;
        if (s23 != null && u8.f4116i != s23 && !s23.f4094h) {
            m0[] m0VarArr3 = this.f4061k;
            v vVar5 = s23.f4100o;
            boolean z11 = true;
            for (int i17 = 0; i17 < m0VarArr3.length; i17++) {
                int iC = m0VarArr3[i17].c();
                m0 m0Var10 = m0VarArr3[i17];
                h hVar = this.x;
                int iJ = m0Var10.j(m0Var10.f4284a, s23, vVar5, hVar);
                int iJ2 = m0Var10.j(m0Var10.f4286c, s23, vVar5, hVar);
                if (iJ == 1) {
                    iJ = iJ2;
                }
                if ((iJ & 2) != 0 && (z5 = this.f4054d0) && z5) {
                    this.f4054d0 = false;
                    if (this.f4042R.f4209p) {
                        this.f4073r.e(2);
                    }
                }
                this.f4055e0 -= iC - m0VarArr3[i17].c();
                z11 &= (iJ & 1) != 0;
            }
            if (z11) {
                for (int i18 = 0; i18 < m0VarArr3.length; i18++) {
                    if (vVar5.b(i18)) {
                        if (!(m0VarArr3[i18].d(s23) != null)) {
                            j(s23, i18, false, s23.e());
                        }
                    }
                }
            }
            if (z11) {
                u8.f4117j.f4094h = true;
            }
        }
        m0[] m0VarArr4 = this.f4061k;
        U u9 = this.f4027B;
        boolean z12 = false;
        while (q0() && !this.f4046V && (s5 = u9.f4116i) != null && (s6 = s5.f4099m) != null && this.f4057g0 >= s6.e() && s6.f4094h) {
            if (z12) {
                E();
            }
            this.f4069o0 = false;
            S sA = u9.a();
            sA.getClass();
            if (this.f4042R.f4198b.f8058a.equals(sA.g.f4102a.f8058a)) {
                p072r0.B b6 = this.f4042R.f4198b;
                if (b6.f8059b == -1) {
                    p072r0.B b7 = sA.g.f4102a;
                    if (b7.f8059b != -1 || b6.f8061e == b7.f8061e) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            T t7 = sA.g;
            boolean z13 = z4;
            p072r0.B b8 = t7.f4102a;
            long j12 = t7.f4103b;
            this.f4042R = y(b8, j12, t7.f4104c, j12, !z13, 0);
            P();
            A0();
            if (d() && sA == u9.f4118k) {
                for (m0 m0Var11 : m0VarArr4) {
                    int i19 = m0Var11.d;
                    if (i19 == 3 || i19 == 4) {
                        boolean z14 = i19 == 4;
                        AbstractC0166a abstractC0166a6 = m0Var11.f4284a;
                        AbstractC0166a abstractC0166a7 = m0Var11.f4286c;
                        if (z14) {
                            abstractC0166a7.getClass();
                            abstractC0166a7.b(17, abstractC0166a6);
                        } else {
                            abstractC0166a7.getClass();
                            abstractC0166a6.b(17, abstractC0166a7);
                        }
                        m0Var11.d = m0Var11.d == 4 ? 0 : 1;
                    } else if (i19 == 2) {
                        m0Var11.d = 0;
                    }
                }
            }
            if (this.f4042R.f4200e == 3) {
                s0();
            }
            v vVar6 = u9.f4116i.f4100o;
            for (int i20 = 0; i20 < m0VarArr4.length; i20++) {
                if (vVar6.b(i20)) {
                    m0 m0Var12 = m0VarArr4[i20];
                    AbstractC0166a abstractC0166a8 = m0Var12.f4286c;
                    AbstractC0166a abstractC0166a9 = m0Var12.f4284a;
                    if (m0.h(abstractC0166a9)) {
                        abstractC0166a9.h();
                    } else if (abstractC0166a8 != null) {
                        if (abstractC0166a8.f4145r != 0) {
                            abstractC0166a8.h();
                        }
                    }
                }
            }
            z12 = true;
        }
        this.f4066m0.getClass();
    }

    public final void z0(int i4, int i5, int i6, boolean z4) {
        boolean z5 = z4 && i4 != -1;
        if (i4 == -1) {
            i6 = 2;
        } else if (i6 == 2) {
            i6 = 1;
        }
        boolean z6 = this.f4038N;
        if (i4 == 0) {
            i5 = 1;
        } else if (i5 == 1) {
            i5 = z6 ? 4 : 0;
        }
        e0 e0Var = this.f4042R;
        if (e0Var.f4206l == z5 && e0Var.n == i5 && e0Var.f4207m == i6) {
            return;
        }
        this.f4042R = e0Var.e(i6, i5, z5);
        C0(false, false);
        U u = this.f4027B;
        for (S s4 = u.f4116i; s4 != null; s4 = s4.f4099m) {
            for (r rVar : s4.f4100o.f8643c) {
                if (rVar != null) {
                    rVar.a(z5);
                }
            }
        }
        if (!q0()) {
            u0();
            A0();
            e0 e0Var2 = this.f4042R;
            if (e0Var2.f4209p) {
                this.f4042R = e0Var2.i(false);
            }
            u.m(this.f4057g0);
            return;
        }
        int i7 = this.f4042R.f4200e;
        D d = this.f4073r;
        if (i7 != 3) {
            if (i7 == 2) {
                d.e(2);
            }
        } else {
            h hVar = this.x;
            hVar.f2952l = true;
            ((p0) hVar.f2953m).f();
            s0();
            d.e(2);
        }
    }
}
