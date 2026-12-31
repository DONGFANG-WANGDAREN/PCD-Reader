package p077s0;

import U.C0091p;
import U.G;
import X.s;
import Z.h;
import Z.y;
import p000a.a;
import p053n0.n;
import p072r0.b0;
import p104z0.F;
import p104z0.l;

/* JADX INFO: loaded from: classes.dex */
public final class k extends a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final e f8460A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f8461B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public volatile boolean f8462C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f8463D;
    public final int y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final long f8464z;

    public k(h hVar, Z.k kVar, C0091p c0091p, int i4, Object obj, long j4, long j5, long j6, long j7, long j8, int i5, long j9, e eVar) {
        super(hVar, kVar, c0091p, i4, obj, j4, j5, j6, j7, j8);
        this.y = i5;
        this.f8464z = j9;
        this.f8460A = eVar;
    }

    @Override // p077s0.m
    public final long a() {
        return this.f8468t + ((long) this.y);
    }

    @Override // p077s0.m
    public final boolean b() {
        return this.f8463D;
    }

    @Override // v0.k
    public final void e() {
        this.f8462C = true;
    }

    @Override // v0.k
    public final void load() {
        n nVar = this.f8408w;
        nVar.getClass();
        if (this.f8461B == 0) {
            long j4 = this.f8464z;
            for (b0 b0Var : (b0[]) nVar.f7455l) {
                if (b0Var.f8189F != j4) {
                    b0Var.f8189F = j4;
                    b0Var.f8210z = true;
                }
            }
            e eVar = this.f8460A;
            long j5 = this.u;
            long j6 = j5 == -9223372036854775807L ? -9223372036854775807L : j5 - this.f8464z;
            long j7 = this.f8407v;
            eVar.b(nVar, j6, j7 != -9223372036854775807L ? j7 - this.f8464z : -9223372036854775807L);
        }
        try {
            Z.k kVarA = this.f8428l.a(this.f8461B);
            y yVar = this.f8434s;
            l lVar = new l(yVar, kVarA.f3232e, yVar.g(kVarA));
            while (!this.f8462C) {
                try {
                    int iD = this.f8460A.f8418k.d(lVar, e.u);
                    a.u(iD != 1);
                    if (!(iD == 0)) {
                        break;
                    }
                } catch (Throwable th) {
                    this.f8461B = lVar.n - this.f8428l.f3232e;
                    throw th;
                }
            }
            C0091p c0091p = this.n;
            String str = c0091p.f2265m;
            int i4 = c0091p.f2251M;
            int i5 = c0091p.f2252N;
            if (G.k(str) && ((i4 > 1 || i5 > 1) && i4 != -1 && i5 != -1)) {
                F fD = nVar.d(4);
                int i6 = i4 * i5;
                long j8 = (this.f8433r - this.f8432q) / ((long) i6);
                for (int i7 = 1; i7 < i6; i7++) {
                    fD.e(0, new s());
                    fD.g(((long) i7) * j8, 0, 0, 0, null);
                }
            }
            this.f8461B = lVar.n - this.f8428l.f3232e;
            d4.a.c(this.f8434s);
            this.f8463D = !this.f8462C;
        } catch (Throwable th2) {
            d4.a.c(this.f8434s);
            throw th2;
        }
    }
}
