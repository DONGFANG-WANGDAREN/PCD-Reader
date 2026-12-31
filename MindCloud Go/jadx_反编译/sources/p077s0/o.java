package p077s0;

import U.C0091p;
import Z.h;
import Z.k;
import Z.y;
import d4.a;
import p053n0.n;
import p072r0.b0;
import p104z0.F;
import p104z0.l;

/* JADX INFO: loaded from: classes.dex */
public final class o extends a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f8469A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f8470B;
    public final int y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C0091p f8471z;

    public o(h hVar, k kVar, C0091p c0091p, int i4, Object obj, long j4, long j5, long j6, int i5, C0091p c0091p2) {
        super(hVar, kVar, c0091p, i4, obj, j4, j5, -9223372036854775807L, -9223372036854775807L, j6);
        this.y = i5;
        this.f8471z = c0091p2;
    }

    @Override // p077s0.m
    public final boolean b() {
        return this.f8470B;
    }

    @Override // v0.k
    public final void load() {
        y yVar = this.f8434s;
        n nVar = this.f8408w;
        nVar.getClass();
        for (b0 b0Var : (b0[]) nVar.f7455l) {
            if (b0Var.f8189F != 0) {
                b0Var.f8189F = 0L;
                b0Var.f8210z = true;
            }
        }
        F fD = nVar.d(this.y);
        fD.a(this.f8471z);
        try {
            long jG = yVar.g(this.f8428l.a(this.f8469A));
            if (jG != -1) {
                jG += this.f8469A;
            }
            l lVar = new l(this.f8434s, this.f8469A, jG);
            for (int iB = 0; iB != -1; iB = fD.b(lVar, Integer.MAX_VALUE, true)) {
                this.f8469A += (long) iB;
            }
            fD.g(this.f8432q, 1, (int) this.f8469A, 0, null);
            a.c(yVar);
            this.f8470B = true;
        } catch (Throwable th) {
            a.c(yVar);
            throw th;
        }
    }

    @Override // v0.k
    public final void e() {
    }
}
