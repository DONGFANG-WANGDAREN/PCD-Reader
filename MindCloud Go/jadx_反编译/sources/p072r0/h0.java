package p072r0;

import T2.d;
import p001a0.f;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements c0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c0 f8246k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f8247l;

    public h0(c0 c0Var, long j4) {
        this.f8246k = c0Var;
        this.f8247l = j4;
    }

    @Override // p072r0.c0
    public final void a() {
        this.f8246k.a();
    }

    @Override // p072r0.c0
    public final int f(d dVar, f fVar, int i4) {
        int iF = this.f8246k.f(dVar, fVar, i4);
        if (iF == -4) {
            fVar.f3328q += this.f8247l;
        }
        return iF;
    }

    @Override // p072r0.c0
    public final boolean k() {
        return this.f8246k.k();
    }

    @Override // p072r0.c0
    public final int o(long j4) {
        return this.f8246k.o(j4 - this.f8247l);
    }
}
