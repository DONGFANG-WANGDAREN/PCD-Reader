package p006b0;

import A2.c;
import E0.a;
import U.Q;
import U.S;
import U.T;
import X.D;
import android.util.Pair;
import java.util.ArrayList;
import p011c0.f;
import p072r0.B;
import p091v2.F;
import p091v2.I;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f4112c;
    public final D d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f4113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4114f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public S f4116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public S f4117j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public S f4118k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public S f4119l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public S f4120m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f4121o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f4122p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f4110a = new Q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f4111b = new S();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f4123q = new ArrayList();

    public U(f fVar, D d, a aVar, C0179n c0179n) {
        this.f4112c = fVar;
        this.d = d;
        this.f4113e = aVar;
    }

    public static B o(T t4, Object obj, long j4, long j5, S s4, Q q4) {
        t4.g(obj, q4);
        t4.n(q4.f2098c, s4);
        t4.b(obj);
        int i4 = q4.g.f2174a;
        if (i4 != 0) {
            if (i4 == 1) {
                q4.f(0);
            }
            q4.g.getClass();
            q4.g(0);
        }
        t4.g(obj, q4);
        int iC = q4.c(j4);
        return iC == -1 ? new B(obj, j5, q4.b(j4)) : new B(obj, iC, q4.e(iC), j5, -1);
    }

    public final S a() {
        S s4 = this.f4116i;
        if (s4 == null) {
            return null;
        }
        if (s4 == this.f4117j) {
            this.f4117j = s4.f4099m;
        }
        if (s4 == this.f4118k) {
            this.f4118k = s4.f4099m;
        }
        s4.i();
        int i4 = this.n - 1;
        this.n = i4;
        if (i4 == 0) {
            this.f4119l = null;
            S s5 = this.f4116i;
            this.f4121o = s5.f4090b;
            this.f4122p = s5.g.f4102a.d;
        }
        this.f4116i = this.f4116i.f4099m;
        l();
        return this.f4116i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        S s4 = this.f4116i;
        s4.getClass();
        this.f4121o = s4.f4090b;
        this.f4122p = s4.g.f4102a.d;
        while (s4 != null) {
            s4.i();
            s4 = s4.f4099m;
        }
        this.f4116i = null;
        this.f4119l = null;
        this.f4117j = null;
        this.f4118k = null;
        this.n = 0;
        l();
    }

    public final T c(T t4, S s4, long j4) {
        T t5;
        Object obj;
        long j5;
        long j6;
        long j7;
        long jQ;
        T t6 = s4.g;
        long j8 = (s4.f4101p + t6.f4105e) - j4;
        if (!t6.f4107h) {
            B b5 = t6.f4102a;
            Object obj2 = b5.f8058a;
            int i4 = b5.f8061e;
            Q q4 = this.f4110a;
            t4.g(obj2, q4);
            boolean z4 = t6.g;
            if (!b5.b()) {
                if (i4 != -1) {
                    q4.f(i4);
                }
                int iE = q4.e(i4);
                q4.g(i4);
                if (iE != q4.g.a(i4).f2164a) {
                    return e(t4, b5.f8058a, b5.f8061e, iE, t6.f4105e, b5.d, z4);
                }
                t4.g(obj2, q4);
                q4.d(i4);
                q4.g.a(i4).getClass();
                return f(t4, b5.f8058a, 0L, t6.f4105e, b5.d, false);
            }
            int i5 = b5.f8059b;
            int i6 = q4.g.a(i5).f2164a;
            if (i6 == -1) {
                return null;
            }
            int iA = q4.g.a(i5).a(b5.f8060c);
            if (iA < i6) {
                return e(t4, b5.f8058a, i5, iA, t6.f4104c, b5.d, z4);
            }
            long jLongValue = t6.f4104c;
            if (jLongValue == -9223372036854775807L) {
                Pair pairJ = t4.j(this.f4111b, q4, q4.f2098c, -9223372036854775807L, Math.max(0L, j8));
                t5 = t4;
                if (pairJ == null) {
                    return null;
                }
                jLongValue = ((Long) pairJ.second).longValue();
            } else {
                t5 = t4;
            }
            int i7 = b5.f8059b;
            t5.g(obj2, q4);
            q4.d(i7);
            q4.g.a(i7).getClass();
            return f(t4, b5.f8058a, Math.max(0L, jLongValue), t6.f4104c, b5.d, z4);
        }
        T t7 = s4.g;
        B b6 = t7.f4102a;
        long j9 = t7.f4104c;
        int iD = t4.d(t4.b(b6.f8058a), this.f4110a, this.f4111b, this.g, this.f4115h);
        if (iD != -1) {
            Q q5 = this.f4110a;
            int i8 = t4.f(iD, q5, true).f2098c;
            Object obj3 = q5.f2097b;
            obj3.getClass();
            long j10 = b6.d;
            if (t4.m(i8, this.f4111b, 0L).n == iD) {
                Pair pairJ2 = t4.j(this.f4111b, this.f4110a, i8, -9223372036854775807L, Math.max(0L, j8));
                if (pairJ2 != null) {
                    Object obj4 = pairJ2.first;
                    long jLongValue2 = ((Long) pairJ2.second).longValue();
                    S s5 = s4.f4099m;
                    if (s5 == null || !s5.f4090b.equals(obj4)) {
                        jQ = q(obj4);
                        if (jQ == -1) {
                            jQ = this.f4114f;
                            this.f4114f = 1 + jQ;
                        }
                    } else {
                        jQ = s5.g.f4102a.d;
                    }
                    obj = obj4;
                    j5 = jLongValue2;
                    j7 = jQ;
                    j6 = -9223372036854775807L;
                }
            } else {
                obj = obj3;
                j5 = 0;
                j6 = 0;
                j7 = j10;
            }
            B bO = o(t4, obj, j5, j7, this.f4111b, this.f4110a);
            if (j6 != -9223372036854775807L && j9 != -9223372036854775807L) {
                int i9 = t4.g(b6.f8058a, q5).g.f2174a;
                q5.g.getClass();
                if (i9 > 0) {
                    q5.g(0);
                }
            }
            return d(t4, bO, j6, j5);
        }
        return null;
    }

    public final T d(T t4, B b5, long j4, long j5) {
        t4.g(b5.f8058a, this.f4110a);
        return b5.b() ? e(t4, b5.f8058a, b5.f8059b, b5.f8060c, j4, b5.d, false) : f(t4, b5.f8058a, j5, j4, b5.d, false);
    }

    public final T e(T t4, Object obj, int i4, int i5, long j4, long j5, boolean z4) {
        B b5 = new B(obj, i4, i5, j5, -1);
        Q q4 = this.f4110a;
        long jA = t4.g(obj, q4).a(i4, i5);
        if (i5 == q4.e(i4)) {
            q4.g.getClass();
        }
        q4.g(i4);
        long jMax = 0;
        if (jA != -9223372036854775807L && 0 >= jA) {
            jMax = Math.max(0L, jA - 1);
        }
        return new T(b5, jMax, j4, -9223372036854775807L, jA, z4, false, false, false, false);
    }

    public final T f(T t4, Object obj, long j4, long j5, long j6, boolean z4) {
        long j7;
        Q q4 = this.f4110a;
        t4.g(obj, q4);
        int iB = q4.b(j4);
        boolean z5 = false;
        if (iB != -1) {
            q4.g(iB);
        } else if (q4.g.f2174a > 0) {
            q4.g(0);
        }
        B b5 = new B(obj, j6, iB);
        if (!b5.b() && iB == -1) {
            z5 = true;
        }
        boolean zJ = j(t4, b5);
        boolean zI = i(t4, b5, z5);
        if (iB != -1) {
            q4.g(iB);
        }
        if (iB != -1) {
            q4.f(iB);
        }
        if (iB != -1) {
            q4.d(iB);
            j7 = 0;
        } else {
            j7 = -9223372036854775807L;
        }
        long j8 = (j7 == -9223372036854775807L || j7 == Long.MIN_VALUE) ? q4.d : j7;
        return new T(b5, (j8 == -9223372036854775807L || j4 < j8) ? j4 : Math.max(0L, j8 - ((long) 1)), j5, j7, j8, z4, false, z5, zJ, zI);
    }

    public final S g() {
        return this.f4118k;
    }

    public final T h(T t4, T t5) {
        long j4;
        long jA;
        B b5 = t5.f4102a;
        boolean zB = b5.b();
        int i4 = b5.f8061e;
        boolean z4 = !zB && i4 == -1;
        int i5 = b5.f8059b;
        boolean zJ = j(t4, b5);
        boolean zI = i(t4, b5, z4);
        Object obj = b5.f8058a;
        Q q4 = this.f4110a;
        t4.g(obj, q4);
        if (b5.b() || i4 == -1) {
            j4 = -9223372036854775807L;
        } else {
            q4.d(i4);
            j4 = 0;
        }
        if (b5.b()) {
            jA = q4.a(i5, b5.f8060c);
        } else {
            jA = (j4 == -9223372036854775807L || j4 == Long.MIN_VALUE) ? q4.d : j4;
        }
        if (b5.b()) {
            q4.g(i5);
        } else if (i4 != -1) {
            q4.g(i4);
        }
        return new T(b5, t5.f4103b, t5.f4104c, j4, jA, t5.f4106f, false, z4, zJ, zI);
    }

    public final boolean i(T t4, B b5, boolean z4) {
        int iB = t4.b(b5.f8058a);
        if (!t4.m(t4.f(iB, this.f4110a, false).f2098c, this.f4111b, 0L).f2109i) {
            if (t4.d(iB, this.f4110a, this.f4111b, this.g, this.f4115h) == -1 && z4) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(T t4, B b5) {
        boolean z4 = !b5.b() && b5.f8061e == -1;
        Object obj = b5.f8058a;
        if (z4) {
            if (t4.m(t4.g(obj, this.f4110a).f2098c, this.f4111b, 0L).f2114o == t4.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void k() {
        S s4 = this.f4120m;
        if (s4 == null || s4.h()) {
            this.f4120m = null;
            for (int i4 = 0; i4 < this.f4123q.size(); i4++) {
                S s5 = (S) this.f4123q.get(i4);
                if (!s5.h()) {
                    this.f4120m = s5;
                    return;
                }
            }
        }
    }

    public final void l() {
        F fI = I.i();
        for (S s4 = this.f4116i; s4 != null; s4 = s4.f4099m) {
            fI.b(s4.g.f4102a);
        }
        S s5 = this.f4117j;
        this.d.c(new c(this, fI, s5 == null ? null : s5.g.f4102a, 3));
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, r0.e0] */
    public final void m(long j4) {
        S s4 = this.f4119l;
        if (s4 != null) {
            p000a.a.u(s4.f4099m == null);
            if (s4.f4092e) {
                s4.f4089a.x(j4 - s4.f4101p);
            }
        }
    }

    public final int n(S s4) {
        s4.getClass();
        int i4 = 0;
        if (s4.equals(this.f4119l)) {
            return 0;
        }
        this.f4119l = s4;
        while (true) {
            s4 = s4.f4099m;
            if (s4 == null) {
                break;
            }
            if (s4 == this.f4117j) {
                S s5 = this.f4116i;
                this.f4117j = s5;
                this.f4118k = s5;
                i4 = 3;
            }
            if (s4 == this.f4118k) {
                this.f4118k = this.f4117j;
                i4 |= 2;
            }
            s4.i();
            this.n--;
        }
        S s6 = this.f4119l;
        s6.getClass();
        if (s6.f4099m != null) {
            s6.b();
            s6.f4099m = null;
            s6.c();
        }
        l();
        return i4;
    }

    public final B p(T t4, Object obj, long j4) {
        long jQ;
        int iB;
        Object obj2 = obj;
        Q q4 = this.f4110a;
        int i4 = t4.g(obj2, q4).f2098c;
        Object obj3 = this.f4121o;
        if (obj3 == null || (iB = t4.b(obj3)) == -1 || t4.f(iB, q4, false).f2098c != i4) {
            S s4 = this.f4116i;
            while (true) {
                if (s4 == null) {
                    S s5 = this.f4116i;
                    while (true) {
                        if (s5 == null) {
                            jQ = q(obj2);
                            if (jQ != -1) {
                                break;
                            }
                            jQ = this.f4114f;
                            this.f4114f = 1 + jQ;
                            if (this.f4116i != null) {
                                break;
                            }
                            this.f4121o = obj2;
                            this.f4122p = jQ;
                            break;
                        }
                        int iB2 = t4.b(s5.f4090b);
                        if (iB2 != -1 && t4.f(iB2, q4, false).f2098c == i4) {
                            jQ = s5.g.f4102a.d;
                            break;
                        }
                        s5 = s5.f4099m;
                    }
                } else {
                    if (s4.f4090b.equals(obj2)) {
                        jQ = s4.g.f4102a.d;
                        break;
                    }
                    s4 = s4.f4099m;
                }
            }
        } else {
            jQ = this.f4122p;
        }
        t4.g(obj2, q4);
        int i5 = q4.f2098c;
        S s6 = this.f4111b;
        t4.n(i5, s6);
        boolean z4 = false;
        for (int iB3 = t4.b(obj); iB3 >= s6.n; iB3--) {
            t4.f(iB3, q4, true);
            boolean z5 = q4.g.f2174a > 0;
            z4 |= z5;
            if (q4.c(q4.d) != -1) {
                obj2 = q4.f2097b;
                obj2.getClass();
            }
            if (z4 && (!z5 || q4.d != 0)) {
                break;
            }
        }
        return o(t4, obj2, j4, jQ, this.f4111b, this.f4110a);
    }

    public final long q(Object obj) {
        for (int i4 = 0; i4 < this.f4123q.size(); i4++) {
            S s4 = (S) this.f4123q.get(i4);
            if (s4.f4090b.equals(obj)) {
                return s4.g.f4102a.d;
            }
        }
        return -1L;
    }

    public final int r(T t4) {
        T t5;
        S s4;
        S s5 = this.f4116i;
        if (s5 == null) {
            return 0;
        }
        int iB = t4.b(s5.f4090b);
        while (true) {
            t5 = t4;
            iB = t5.d(iB, this.f4110a, this.f4111b, this.g, this.f4115h);
            while (true) {
                s5.getClass();
                s4 = s5.f4099m;
                if (s4 == null || s5.g.f4107h) {
                    break;
                }
                s5 = s4;
            }
            if (iB == -1 || s4 == null || t5.b(s4.f4090b) != iB) {
                break;
            }
            s5 = s4;
            t4 = t5;
        }
        int iN = n(s5);
        s5.g = h(t5, s5.g);
        return iN;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    public final int s(T t4, long j4, long j5, long j6) {
        T tH;
        boolean z4;
        S s4 = this.f4116i;
        S s5 = null;
        while (true) {
            int i4 = 0;
            if (s4 == null) {
                return 0;
            }
            T t5 = s4.g;
            if (s5 == null) {
                tH = h(t4, t5);
            } else {
                T tC = c(t4, s5, j4);
                if (tC == null || t5.f4103b != tC.f4103b || !t5.f4102a.equals(tC.f4102a)) {
                    return n(s5);
                }
                tH = tC;
            }
            long j7 = tH.f4105e;
            long j8 = t5.f4104c;
            long j9 = t5.f4105e;
            s4.g = tH.a(j8);
            if (j9 != j7) {
                s4.k();
                long j10 = j7 == -9223372036854775807L ? Long.MAX_VALUE : j7 + s4.f4101p;
                boolean z5 = s4 == this.f4117j && !s4.g.g && (j5 == Long.MIN_VALUE || j5 >= j10);
                boolean z6 = s4 == this.f4118k && (j6 == Long.MIN_VALUE || j6 >= j10);
                int iN = n(s4);
                if (iN != 0) {
                    return iN;
                }
                if (j9 == -9223372036854775807L && t5.d == Long.MIN_VALUE) {
                    long j11 = tH.d;
                    if (j11 == -9223372036854775807L || j11 == Long.MIN_VALUE) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                } else {
                    z4 = false;
                }
                if (z5 && (j9 != -9223372036854775807L || z4)) {
                    i4 = 1;
                }
                return z6 ? i4 | 2 : i4;
            }
            s5 = s4;
            s4 = s4.f4099m;
        }
    }
}
