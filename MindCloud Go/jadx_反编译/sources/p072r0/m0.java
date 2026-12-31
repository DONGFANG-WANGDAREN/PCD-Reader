package p072r0;

import U.A;
import U.T;
import X.G;
import Z.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 extends AbstractC0325l {
    public final AbstractC0314a u;

    public m0(AbstractC0314a abstractC0314a) {
        this.u = abstractC0314a;
    }

    @Override // p072r0.AbstractC0325l
    public final void A(Object obj, AbstractC0314a abstractC0314a, T t4) {
        D(t4);
    }

    public abstract void D(T t4);

    public final void E() {
        B(null, this.u);
    }

    public void F() {
        E();
    }

    @Override // p072r0.AbstractC0314a
    public final T j() {
        return this.u.j();
    }

    @Override // p072r0.AbstractC0314a
    public final A k() {
        return this.u.k();
    }

    @Override // p072r0.AbstractC0314a
    public final boolean l() {
        return this.u.l();
    }

    @Override // p072r0.AbstractC0314a
    public final void o(z zVar) {
        this.f8265t = zVar;
        this.f8264s = G.o(null);
        F();
    }

    @Override // p072r0.AbstractC0314a
    public void v(A a4) {
        this.u.v(a4);
    }

    @Override // p072r0.AbstractC0325l
    public final B x(Object obj, B b5) {
        return C(b5);
    }

    @Override // p072r0.AbstractC0325l
    public final long y(long j4, Object obj) {
        return j4;
    }

    @Override // p072r0.AbstractC0325l
    public final int z(int i4, Object obj) {
        return i4;
    }

    public B C(B b5) {
        return b5;
    }
}
