package p024f0;

import U.C0091p;
import java.util.ArrayList;
import p020e0.i;
import p091v2.I;

/* JADX INFO: loaded from: classes.dex */
public final class k extends m implements i {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final n f5290p;

    public k(C0091p c0091p, I i4, n nVar, ArrayList arrayList) {
        super(c0091p, i4, nVar, arrayList);
        this.f5290p = nVar;
    }

    @Override // p020e0.i
    public final long A(long j4, long j5) {
        return this.f5290p.b(j4, j5);
    }

    @Override // p020e0.i
    public final long a(long j4) {
        return this.f5290p.g(j4);
    }

    @Override // p020e0.i
    public final long b(long j4, long j5) {
        return this.f5290p.f(j4, j5);
    }

    @Override // p024f0.m
    public final String c() {
        return null;
    }

    @Override // p020e0.i
    public final long e(long j4, long j5) {
        return this.f5290p.e(j4, j5);
    }

    @Override // p024f0.m
    public final j f() {
        return null;
    }

    @Override // p020e0.i
    public final long j(long j4, long j5) {
        return this.f5290p.c(j4, j5);
    }

    @Override // p020e0.i
    public final long m(long j4, long j5) {
        n nVar = this.f5290p;
        if (nVar.f5298f != null) {
            return -9223372036854775807L;
        }
        long jB = nVar.b(j4, j5) + nVar.c(j4, j5);
        return (nVar.e(jB, j4) + nVar.g(jB)) - nVar.f5300i;
    }

    @Override // p020e0.i
    public final j n(long j4) {
        return this.f5290p.h(this, j4);
    }

    @Override // p020e0.i
    public final boolean s() {
        return this.f5290p.i();
    }

    @Override // p020e0.i
    public final long v() {
        return this.f5290p.d;
    }

    @Override // p020e0.i
    public final long z(long j4) {
        return this.f5290p.d(j4);
    }

    @Override // p024f0.m
    public final i d() {
        return this;
    }
}
