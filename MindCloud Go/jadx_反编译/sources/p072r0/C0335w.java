package p072r0;

import U.A;
import U.C0078c;
import U.Q;
import U.S;
import U.T;

/* JADX INFO: renamed from: r0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0335w extends T {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f8296b;

    public C0335w(A a4) {
        this.f8296b = a4;
    }

    @Override // U.T
    public final int b(Object obj) {
        return obj == C0334v.f8294e ? 0 : -1;
    }

    @Override // U.T
    public final Q f(int i4, Q q4, boolean z4) {
        q4.h(z4 ? 0 : null, z4 ? C0334v.f8294e : null, 0, -9223372036854775807L, 0L, C0078c.f2173c, true);
        return q4;
    }

    @Override // U.T
    public final int h() {
        return 1;
    }

    @Override // U.T
    public final Object l(int i4) {
        return C0334v.f8294e;
    }

    @Override // U.T
    public final S m(int i4, S s4, long j4) {
        Object obj = S.f2101q;
        s4.b(this.f8296b, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0L);
        s4.f2111k = true;
        return s4;
    }

    @Override // U.T
    public final int o() {
        return 1;
    }
}
