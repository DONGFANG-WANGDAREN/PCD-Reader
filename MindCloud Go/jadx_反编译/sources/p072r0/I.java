package p072r0;

import U.C0091p;
import U.U;
import java.util.List;
import p077s0.f;
import p077s0.n;
import p086u0.r;

/* JADX INFO: loaded from: classes.dex */
public final class I implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f8074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f8075b;

    public I(r rVar, U u) {
        this.f8074a = rVar;
        this.f8075b = u;
    }

    @Override // p086u0.r
    public final void a(boolean z4) {
        this.f8074a.a(z4);
    }

    @Override // p086u0.r
    public final void b(long j4, long j5, long j6, List list, n[] nVarArr) {
        this.f8074a.b(j4, j5, j6, list, nVarArr);
    }

    @Override // p086u0.r
    public final C0091p c(int i4) {
        return this.f8075b.d[this.f8074a.e(i4)];
    }

    @Override // p086u0.r
    public final void d() {
        this.f8074a.d();
    }

    @Override // p086u0.r
    public final int e(int i4) {
        return this.f8074a.e(i4);
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof I)) {
            return this.f8075b.equals(((I) obj).f8075b);
        }
        return false;
    }

    @Override // p086u0.r
    public final boolean f(long j4, int i4) {
        return this.f8074a.f(j4, i4);
    }

    @Override // p086u0.r
    public final void g() {
        this.f8074a.g();
    }

    @Override // p086u0.r
    public final boolean h(long j4, f fVar, List list) {
        return this.f8074a.h(j4, fVar, list);
    }

    public final int hashCode() {
        return this.f8075b.hashCode() + (this.f8074a.hashCode() * 31);
    }

    @Override // p086u0.r
    public final int i() {
        return this.f8074a.i();
    }

    @Override // p086u0.r
    public final U j() {
        return this.f8075b;
    }

    @Override // p086u0.r
    public final C0091p k() {
        return this.f8075b.d[this.f8074a.i()];
    }

    @Override // p086u0.r
    public final int l() {
        return this.f8074a.l();
    }

    @Override // p086u0.r
    public final int length() {
        return this.f8074a.length();
    }

    @Override // p086u0.r
    public final int m() {
        return this.f8074a.m();
    }

    @Override // p086u0.r
    public final void n(float f3) {
        this.f8074a.n(f3);
    }

    @Override // p086u0.r
    public final Object o() {
        return this.f8074a.o();
    }

    @Override // p086u0.r
    public final void p() {
        this.f8074a.p();
    }

    @Override // p086u0.r
    public final boolean q(long j4, int i4) {
        return this.f8074a.q(j4, i4);
    }

    @Override // p086u0.r
    public final int r(C0091p c0091p) {
        return this.f8074a.u(this.f8075b.a(c0091p));
    }

    @Override // p086u0.r
    public final void s() {
        this.f8074a.s();
    }

    @Override // p086u0.r
    public final int t(List list, long j4) {
        return this.f8074a.t(list, j4);
    }

    @Override // p086u0.r
    public final int u(int i4) {
        return this.f8074a.u(i4);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof I) {
            return this.f8074a.equals(((I) obj).f8074a);
        }
        return false;
    }
}
