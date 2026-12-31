package p006b0;

import U.C0091p;
import X2.h;
import p000a.a;
import p046l0.b;
import p072r0.c0;
import p082t0.e;
import p086u0.r;
import p086u0.v;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0166a f4284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0166a f4286c;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4287e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4288f = false;

    public m0(AbstractC0166a abstractC0166a, AbstractC0166a abstractC0166a2, int i4) {
        this.f4284a = abstractC0166a;
        this.f4285b = i4;
        this.f4286c = abstractC0166a2;
    }

    public static void b(AbstractC0166a abstractC0166a) {
        int i4 = abstractC0166a.f4145r;
        if (i4 == 2) {
            a.u(i4 == 2);
            abstractC0166a.f4145r = 1;
            abstractC0166a.v();
        }
    }

    public static boolean h(AbstractC0166a abstractC0166a) {
        return abstractC0166a.f4145r != 0;
    }

    public static void l(AbstractC0166a abstractC0166a, long j4) {
        abstractC0166a.x = true;
        if (abstractC0166a instanceof e) {
            e eVar = (e) abstractC0166a;
            a.u(eVar.x);
            eVar.f8523U = j4;
        }
    }

    public final void a(AbstractC0166a abstractC0166a, h hVar) {
        a.u(this.f4284a == abstractC0166a || this.f4286c == abstractC0166a);
        if (h(abstractC0166a)) {
            if (abstractC0166a == ((AbstractC0166a) hVar.f2954o)) {
                hVar.f2955p = null;
                hVar.f2954o = null;
                hVar.f2951k = true;
            }
            b(abstractC0166a);
            a.u(abstractC0166a.f4145r == 1);
            abstractC0166a.f4141m.e();
            abstractC0166a.f4145r = 0;
            abstractC0166a.f4146s = null;
            abstractC0166a.f4147t = null;
            abstractC0166a.x = false;
            abstractC0166a.p();
            abstractC0166a.f4137A = null;
        }
    }

    public final int c() {
        boolean zH = h(this.f4284a);
        AbstractC0166a abstractC0166a = this.f4286c;
        return (zH ? 1 : 0) + ((abstractC0166a == null || !h(abstractC0166a)) ? 0 : 1);
    }

    public final AbstractC0166a d(S s4) {
        c0 c0Var;
        if (s4 != null && (c0Var = s4.f4091c[this.f4285b]) != null) {
            AbstractC0166a abstractC0166a = this.f4284a;
            if (abstractC0166a.f4146s == c0Var) {
                return abstractC0166a;
            }
            AbstractC0166a abstractC0166a2 = this.f4286c;
            if (abstractC0166a2 != null && abstractC0166a2.f4146s == c0Var) {
                return abstractC0166a2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    public final boolean e(S s4, AbstractC0166a abstractC0166a) {
        S s5;
        if (abstractC0166a != null) {
            c0[] c0VarArr = s4.f4091c;
            int i4 = this.f4285b;
            c0 c0Var = c0VarArr[i4];
            c0 c0Var2 = abstractC0166a.f4146s;
            if (c0Var2 != null) {
                if (c0Var2 != c0Var) {
                    s5 = s4.f4099m;
                    if (s5 != null || s5.f4091c[i4] != abstractC0166a.f4146s) {
                    }
                } else if (c0Var != null && !abstractC0166a.l()) {
                    S s6 = s4.f4099m;
                    if (!s4.g.g || s6 == null || !s6.f4092e || (!(abstractC0166a instanceof e) && !(abstractC0166a instanceof b) && abstractC0166a.f4149w < s6.e())) {
                        s5 = s4.f4099m;
                        return s5 != null ? false : false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean f() {
        int i4 = this.d;
        return i4 == 2 || i4 == 4 || i4 == 3;
    }

    public final boolean g() {
        int i4 = this.d;
        if (i4 == 0 || i4 == 2 || i4 == 4) {
            return h(this.f4284a);
        }
        AbstractC0166a abstractC0166a = this.f4286c;
        abstractC0166a.getClass();
        return abstractC0166a.f4145r != 0;
    }

    public final void i(boolean z4) {
        if (z4) {
            if (this.f4287e) {
                AbstractC0166a abstractC0166a = this.f4284a;
                a.u(abstractC0166a.f4145r == 0);
                abstractC0166a.f4141m.e();
                abstractC0166a.t();
                this.f4287e = false;
                return;
            }
            return;
        }
        if (this.f4288f) {
            AbstractC0166a abstractC0166a2 = this.f4286c;
            abstractC0166a2.getClass();
            a.u(abstractC0166a2.f4145r == 0);
            abstractC0166a2.f4141m.e();
            abstractC0166a2.t();
            this.f4288f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int j(AbstractC0166a abstractC0166a, S s4, v vVar, h hVar) {
        AbstractC0166a abstractC0166a2;
        int i4;
        if (abstractC0166a == null || abstractC0166a.f4145r == 0 || (abstractC0166a == (abstractC0166a2 = this.f4284a) && ((i4 = this.d) == 2 || i4 == 4))) {
            return 1;
        }
        if (abstractC0166a == this.f4286c && this.d == 3) {
            return 1;
        }
        c0 c0Var = abstractC0166a.f4146s;
        c0[] c0VarArr = s4.f4091c;
        int i5 = this.f4285b;
        Object[] objArr = c0Var != c0VarArr[i5];
        boolean zB = vVar.b(i5);
        if (!zB || objArr != false) {
            if (!abstractC0166a.x) {
                r rVar = vVar.f8643c[i5];
                int length = rVar != null ? rVar.length() : 0;
                C0091p[] c0091pArr = new C0091p[length];
                for (int i6 = 0; i6 < length; i6++) {
                    rVar.getClass();
                    c0091pArr[i6] = rVar.c(i6);
                }
                c0 c0Var2 = s4.f4091c[i5];
                c0Var2.getClass();
                abstractC0166a.A(c0091pArr, c0Var2, s4.e(), s4.f4101p, s4.g.f4102a);
                return 3;
            }
            if (!abstractC0166a.m()) {
                return 0;
            }
            a(abstractC0166a, hVar);
            if (!zB || f()) {
                i(abstractC0166a == abstractC0166a2);
                return 1;
            }
        }
        return 1;
    }

    public final void k() {
        if (!h(this.f4284a)) {
            i(true);
        }
        AbstractC0166a abstractC0166a = this.f4286c;
        if (abstractC0166a == null || abstractC0166a.f4145r != 0) {
            return;
        }
        i(false);
    }

    public final void m() {
        int i4;
        AbstractC0166a abstractC0166a = this.f4284a;
        int i5 = abstractC0166a.f4145r;
        if (i5 == 1 && this.d != 4) {
            a.u(i5 == 1);
            abstractC0166a.f4145r = 2;
            abstractC0166a.u();
            return;
        }
        AbstractC0166a abstractC0166a2 = this.f4286c;
        if (abstractC0166a2 == null || (i4 = abstractC0166a2.f4145r) != 1 || this.d == 3) {
            return;
        }
        a.u(i4 == 1);
        abstractC0166a2.f4145r = 2;
        abstractC0166a2.u();
    }
}
