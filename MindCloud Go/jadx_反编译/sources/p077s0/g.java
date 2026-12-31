package p077s0;

import T2.d;
import p001a0.f;
import p027g0.e;
import p072r0.b0;
import p072r0.c0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f8435k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b0 f8436l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f8437m;
    public boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ i f8438o;

    public g(i iVar, i iVar2, b0 b0Var, int i4) {
        this.f8438o = iVar;
        this.f8435k = iVar2;
        this.f8436l = b0Var;
        this.f8437m = i4;
    }

    public final void b() {
        if (this.n) {
            return;
        }
        i iVar = this.f8438o;
        e eVar = iVar.f8453q;
        int[] iArr = iVar.f8449l;
        int i4 = this.f8437m;
        eVar.b(iArr[i4], iVar.f8450m[i4], 0, null, iVar.f8442D);
        this.n = true;
    }

    @Override // p072r0.c0
    public final int f(d dVar, f fVar, int i4) {
        i iVar = this.f8438o;
        if (iVar.z()) {
            return -3;
        }
        a aVar = iVar.f8444F;
        b0 b0Var = this.f8436l;
        if (aVar != null && aVar.c(this.f8437m + 1) <= b0Var.t()) {
            return -3;
        }
        b();
        return b0Var.C(dVar, fVar, i4, iVar.f8447I);
    }

    @Override // p072r0.c0
    public final boolean k() {
        i iVar = this.f8438o;
        return !iVar.z() && this.f8436l.x(iVar.f8447I);
    }

    @Override // p072r0.c0
    public final int o(long j4) {
        i iVar = this.f8438o;
        if (iVar.z()) {
            return 0;
        }
        boolean z4 = iVar.f8447I;
        b0 b0Var = this.f8436l;
        int iV = b0Var.v(j4, z4);
        a aVar = iVar.f8444F;
        if (aVar != null) {
            iV = Math.min(iV, aVar.c(this.f8437m + 1) - b0Var.t());
        }
        b0Var.H(iV);
        if (iV > 0) {
            b();
        }
        return iV;
    }

    @Override // p072r0.c0
    public final void a() {
    }
}
