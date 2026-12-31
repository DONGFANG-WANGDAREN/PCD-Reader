package p006b0;

import U.C0078c;
import U.Q;
import U.S;
import U.T;
import p072r0.r;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S f4250c;

    public j0(T t4) {
        super(t4);
        this.f4250c = new S();
    }

    @Override // p072r0.r, U.T
    public final Q f(int i4, Q q4, boolean z4) {
        T t4 = this.f8281b;
        Q qF = t4.f(i4, q4, z4);
        if (t4.m(qF.f2098c, this.f4250c, 0L).a()) {
            qF.h(q4.f2096a, q4.f2097b, q4.f2098c, q4.d, q4.f2099e, C0078c.f2173c, true);
            return qF;
        }
        qF.f2100f = true;
        return qF;
    }
}
