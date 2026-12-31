package p020e0;

import p024f0.b;
import p024f0.m;
import p072r0.C0315b;
import p077s0.e;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f5096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f5097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f5098c;
    public final i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5100f;

    public j(long j4, m mVar, b bVar, e eVar, long j5, i iVar) {
        this.f5099e = j4;
        this.f5097b = mVar;
        this.f5098c = bVar;
        this.f5100f = j5;
        this.f5096a = eVar;
        this.d = iVar;
    }

    public final j a(long j4, m mVar) throws C0315b {
        long jB;
        long jB2;
        i iVarD = this.f5097b.d();
        i iVarD2 = mVar.d();
        if (iVarD == null) {
            return new j(j4, mVar, this.f5098c, this.f5096a, this.f5100f, iVarD);
        }
        if (!iVarD.s()) {
            return new j(j4, mVar, this.f5098c, this.f5096a, this.f5100f, iVarD2);
        }
        long jZ = iVarD.z(j4);
        if (jZ == 0) {
            return new j(j4, mVar, this.f5098c, this.f5096a, this.f5100f, iVarD2);
        }
        iVarD2.getClass();
        long jV = iVarD.v();
        long jA = iVarD.a(jV);
        long j5 = jZ + jV;
        long j6 = j5 - 1;
        long jE = iVarD.e(j6, j4) + iVarD.a(j6);
        long jV2 = iVarD2.v();
        long jA2 = iVarD2.a(jV2);
        long j7 = this.f5100f;
        if (jE != jA2) {
            if (jE < jA2) {
                throw new C0315b();
            }
            if (jA2 < jA) {
                jB2 = j7 - (iVarD2.b(jA, j4) - jV);
            } else {
                jB = iVarD.b(jA2, j4) - jV2;
            }
            return new j(j4, mVar, this.f5098c, this.f5096a, jB2, iVarD2);
        }
        jB = j5 - jV2;
        jB2 = jB + j7;
        return new j(j4, mVar, this.f5098c, this.f5096a, jB2, iVarD2);
    }

    public final long b(long j4) {
        i iVar = this.d;
        iVar.getClass();
        long j5 = this.f5099e;
        long j6 = iVar.j(j5, j4) + this.f5100f;
        iVar.getClass();
        return (iVar.A(j5, j4) + j6) - 1;
    }

    public final long c() {
        i iVar = this.d;
        iVar.getClass();
        return iVar.z(this.f5099e);
    }

    public final long d(long j4) {
        long jE = e(j4);
        i iVar = this.d;
        iVar.getClass();
        return iVar.e(j4 - this.f5100f, this.f5099e) + jE;
    }

    public final long e(long j4) {
        i iVar = this.d;
        iVar.getClass();
        return iVar.a(j4 - this.f5100f);
    }

    public final boolean f(long j4, long j5) {
        i iVar = this.d;
        iVar.getClass();
        return iVar.s() || j5 == -9223372036854775807L || d(j4) <= j5;
    }
}
