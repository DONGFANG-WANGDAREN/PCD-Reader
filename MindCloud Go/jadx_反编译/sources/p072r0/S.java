package p072r0;

import T2.d;
import java.io.IOException;
import p001a0.f;
import v0.j;
import v0.n;

/* JADX INFO: loaded from: classes.dex */
public final class S implements c0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8113k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ U f8114l;

    public S(U u, int i4) {
        this.f8114l = u;
        this.f8113k = i4;
    }

    @Override // p072r0.c0
    public final void a() throws IOException {
        int i4 = this.f8113k;
        U u = this.f8114l;
        u.f8123E[i4].z();
        n nVar = u.f8153v;
        int iJ = u.n.j(u.f8132O);
        IOException iOException = nVar.f8881m;
        if (iOException != null) {
            throw iOException;
        }
        j jVar = nVar.f8880l;
        if (jVar != null) {
            if (iJ == Integer.MIN_VALUE) {
                iJ = jVar.f8868k;
            }
            IOException iOException2 = jVar.f8871o;
            if (iOException2 != null && jVar.f8872p > iJ) {
                throw iOException2;
            }
        }
    }

    @Override // p072r0.c0
    public final int f(d dVar, f fVar, int i4) {
        U u = this.f8114l;
        if (u.G()) {
            return -3;
        }
        int i5 = this.f8113k;
        u.B(i5);
        int iC = u.f8123E[i5].C(dVar, fVar, i4, u.f8142Y);
        if (iC == -3) {
            u.C(i5);
        }
        return iC;
    }

    @Override // p072r0.c0
    public final boolean k() {
        U u = this.f8114l;
        return !u.G() && u.f8123E[this.f8113k].x(u.f8142Y);
    }

    @Override // p072r0.c0
    public final int o(long j4) {
        U u = this.f8114l;
        if (u.G()) {
            return 0;
        }
        int i4 = this.f8113k;
        u.B(i4);
        b0 b0Var = u.f8123E[i4];
        int iV = b0Var.v(j4, u.f8142Y);
        b0Var.H(iV);
        if (iV == 0) {
            u.C(i4);
        }
        return iV;
    }
}
