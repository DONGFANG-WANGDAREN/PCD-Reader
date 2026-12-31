package p072r0;

import C1.i;
import U.A;
import U.Q;
import U.S;
import U.T;
import android.util.Pair;
import p000a.a;

/* JADX INFO: renamed from: r0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0336x extends m0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f8297A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f8298B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f8299C;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f8300v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final S f8301w;
    public final Q x;
    public C0334v y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C0333u f8302z;

    public C0336x(AbstractC0314a abstractC0314a, boolean z4) {
        super(abstractC0314a);
        this.f8300v = z4 && abstractC0314a.l();
        this.f8301w = new S();
        this.x = new Q();
        T tJ = abstractC0314a.j();
        if (tJ == null) {
            this.y = new C0334v(new C0335w(abstractC0314a.k()), S.f2101q, C0334v.f8294e);
        } else {
            this.y = new C0334v(tJ, null, null);
            this.f8299C = true;
        }
    }

    @Override // p072r0.m0
    public final B C(B b5) {
        Object obj = b5.f8058a;
        Object obj2 = this.y.d;
        if (obj2 != null && obj2.equals(obj)) {
            obj = C0334v.f8294e;
        }
        return b5.a(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // p072r0.m0
    public final void D(T t4) {
        long j4;
        C0334v c0334v;
        B bA;
        C0334v c0334v2;
        if (this.f8298B) {
            C0334v c0334v3 = this.y;
            this.y = new C0334v(t4, c0334v3.f8295c, c0334v3.d);
            C0333u c0333u = this.f8302z;
            if (c0333u != null) {
                H(c0333u.f8293q);
            }
        } else {
            if (!t4.p()) {
                S s4 = this.f8301w;
                t4.n(0, s4);
                long j5 = s4.f2112l;
                Object obj = s4.f2103a;
                C0333u c0333u2 = this.f8302z;
                if (c0333u2 != null) {
                    long j6 = c0333u2.f8289l;
                    C0334v c0334v4 = this.y;
                    Object obj2 = c0333u2.f8288k.f8058a;
                    Q q4 = this.x;
                    c0334v4.g(obj2, q4);
                    long j7 = q4.f2099e + j6;
                    this.y.m(0, s4, 0L);
                    if (j7 != s4.f2112l) {
                        j4 = j7;
                    } else {
                        j4 = j5;
                    }
                } else {
                    j4 = j5;
                }
                Pair pairI = t4.i(this.f8301w, this.x, 0, j4);
                Object obj3 = pairI.first;
                long jLongValue = ((Long) pairI.second).longValue();
                if (this.f8299C) {
                    C0334v c0334v5 = this.y;
                    c0334v = new C0334v(t4, c0334v5.f8295c, c0334v5.d);
                } else {
                    c0334v = new C0334v(t4, obj, obj3);
                }
                this.y = c0334v;
                C0333u c0333u3 = this.f8302z;
                if (c0333u3 != null && H(jLongValue)) {
                    B b5 = c0333u3.f8288k;
                    Object obj4 = b5.f8058a;
                    if (this.y.d != null && obj4.equals(C0334v.f8294e)) {
                        obj4 = this.y.d;
                    }
                    bA = b5.a(obj4);
                }
                this.f8299C = true;
                this.f8298B = true;
                p(this.y);
                if (bA != null) {
                    C0333u c0333u4 = this.f8302z;
                    c0333u4.getClass();
                    c0333u4.a(bA);
                }
            }
            if (this.f8299C) {
                C0334v c0334v6 = this.y;
                c0334v2 = new C0334v(t4, c0334v6.f8295c, c0334v6.d);
            } else {
                c0334v2 = new C0334v(t4, S.f2101q, C0334v.f8294e);
            }
            this.y = c0334v2;
        }
        bA = null;
        this.f8299C = true;
        this.f8298B = true;
        p(this.y);
        if (bA != null) {
            C0333u c0333u5 = this.f8302z;
            c0333u5.getClass();
            c0333u5.a(bA);
        }
    }

    @Override // p072r0.m0
    public final void F() {
        if (this.f8300v) {
            return;
        }
        this.f8297A = true;
        E();
    }

    @Override // p072r0.AbstractC0314a
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final C0333u b(B b5, i iVar, long j4) {
        C0333u c0333u = new C0333u(b5, iVar, j4);
        a.u(c0333u.n == null);
        c0333u.n = this.u;
        if (!this.f8298B) {
            this.f8302z = c0333u;
            if (!this.f8297A) {
                this.f8297A = true;
                E();
            }
            return c0333u;
        }
        Object obj = b5.f8058a;
        if (this.y.d != null && obj.equals(C0334v.f8294e)) {
            obj = this.y.d;
        }
        c0333u.a(b5.a(obj));
        return c0333u;
    }

    public final boolean H(long j4) {
        C0333u c0333u = this.f8302z;
        int iB = this.y.b(c0333u.f8288k.f8058a);
        if (iB == -1) {
            return false;
        }
        C0334v c0334v = this.y;
        Q q4 = this.x;
        c0334v.f(iB, q4, false);
        long j5 = q4.d;
        if (j5 != -9223372036854775807L && j4 >= j5) {
            j4 = Math.max(0L, j5 - 1);
        }
        c0333u.f8293q = j4;
        return true;
    }

    @Override // p072r0.AbstractC0314a
    public final void q(InterfaceC0338z interfaceC0338z) {
        C0333u c0333u = (C0333u) interfaceC0338z;
        if (c0333u.f8291o != null) {
            AbstractC0314a abstractC0314a = c0333u.n;
            abstractC0314a.getClass();
            abstractC0314a.q(c0333u.f8291o);
        }
        if (interfaceC0338z == this.f8302z) {
            this.f8302z = null;
        }
    }

    @Override // p072r0.AbstractC0325l, p072r0.AbstractC0314a
    public final void s() {
        this.f8298B = false;
        this.f8297A = false;
        super.s();
    }

    @Override // p072r0.m0, p072r0.AbstractC0314a
    public final void v(A a4) {
        if (this.f8299C) {
            C0334v c0334v = this.y;
            T t4 = c0334v.f8281b;
            this.y = new C0334v(t4 instanceof j0 ? new j0(((j0) t4).f8281b, a4) : new j0(t4, a4), c0334v.f8295c, c0334v.d);
        } else {
            this.y = new C0334v(new C0335w(a4), S.f2101q, C0334v.f8294e);
        }
        this.u.v(a4);
    }
}
