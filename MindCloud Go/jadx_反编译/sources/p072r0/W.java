package p072r0;

import U.A;
import U.C0091p;
import U.C0098x;
import U.T;
import X.G;
import Z.g;
import Z.h;
import Z.z;
import android.net.Uri;
import android.os.Looper;
import io.sentry.util.b;
import p011c0.m;
import p027g0.e;
import p027g0.i;
import p053n0.K;
import p053n0.t;
import p104z0.r;
import p104z0.y;

/* JADX INFO: loaded from: classes.dex */
public final class W extends AbstractC0314a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f8160A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f8161B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public z f8162C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public A f8163D;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final g f8164r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f8165s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final i f8166t;
    public final K u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f8167v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C0091p f8168w;
    public boolean x = true;
    public long y = -9223372036854775807L;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f8169z;

    public W(A a4, g gVar, b bVar, i iVar, K k4, int i4, C0091p c0091p) {
        this.f8163D = a4;
        this.f8164r = gVar;
        this.f8165s = bVar;
        this.f8166t = iVar;
        this.u = k4;
        this.f8167v = i4;
        this.f8168w = c0091p;
    }

    @Override // p072r0.AbstractC0314a
    public final InterfaceC0338z b(B b5, C1.i iVar, long j4) {
        h hVarB = this.f8164r.b();
        z zVar = this.f8162C;
        if (zVar != null) {
            hVarB.r(zVar);
        }
        C0098x c0098x = k().f2026b;
        c0098x.getClass();
        Uri uri = c0098x.f2288a;
        this.f8183q.getClass();
        return new U(uri, hVarB, new C1.i((r) this.f8165s.f6746l), this.f8166t, new e(this.n.f5377c, 0, b5), this.u, a(b5), this, iVar, this.f8167v, this.f8168w, G.M(c0098x.f2291e), null);
    }

    @Override // p072r0.AbstractC0314a
    public final synchronized A k() {
        return this.f8163D;
    }

    @Override // p072r0.AbstractC0314a
    public final void o(z zVar) {
        this.f8162C = zVar;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        m mVar = this.f8183q;
        mVar.getClass();
        i iVar = this.f8166t;
        iVar.d(looperMyLooper, mVar);
        iVar.a();
        x();
    }

    @Override // p072r0.AbstractC0314a
    public final void q(InterfaceC0338z interfaceC0338z) {
        U u = (U) interfaceC0338z;
        if (u.f8126H) {
            for (b0 b0Var : u.f8123E) {
                b0Var.k();
                p004a3.b bVar = b0Var.f8196h;
                if (bVar != null) {
                    bVar.w(b0Var.f8194e);
                    b0Var.f8196h = null;
                    b0Var.g = null;
                }
            }
        }
        u.f8153v.e(u);
        u.f8119A.removeCallbacksAndMessages(null);
        u.f8120B = null;
        u.f8143Z = true;
    }

    @Override // p072r0.AbstractC0314a
    public final void s() {
        this.f8166t.release();
    }

    @Override // p072r0.AbstractC0314a
    public final synchronized void v(A a4) {
        this.f8163D = a4;
    }

    public final void x() {
        T g0Var = new g0(this.y, this.f8169z, this.f8160A, k());
        if (this.x) {
            g0Var = new t(g0Var, 1);
        }
        p(g0Var);
    }

    public final void y(long j4, y yVar, boolean z4) {
        if (this.f8161B && yVar.c()) {
            return;
        }
        this.f8161B = !yVar.c();
        if (j4 == -9223372036854775807L) {
            j4 = this.y;
        }
        boolean zD = yVar.d();
        if (!this.x && this.y == j4 && this.f8169z == zD && this.f8160A == z4) {
            return;
        }
        this.y = j4;
        this.f8169z = zD;
        this.f8160A = z4;
        this.x = false;
        x();
    }

    @Override // p072r0.AbstractC0314a
    public final void m() {
    }
}
