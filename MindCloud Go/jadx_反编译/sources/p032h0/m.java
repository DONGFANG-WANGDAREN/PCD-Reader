package p032h0;

import U.A;
import U.B;
import U.C0096v;
import U.C0097w;
import U.C0098x;
import X.G;
import Z.z;
import android.net.Uri;
import android.os.Looper;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000a.a;
import p027g0.e;
import p027g0.i;
import p030g3.n;
import p035i0.b;
import p035i0.c;
import p035i0.g;
import p035i0.l;
import p053n0.K;
import p054n1.k;
import p072r0.AbstractC0314a;
import p072r0.InterfaceC0338z;
import p072r0.g0;
import p091v2.I;
import v0.q;

/* JADX INFO: loaded from: classes.dex */
public final class m extends AbstractC0314a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public C0097w f5852A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public z f5853B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public A f5854C;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final c f5855r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final n f5856s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final k f5857t;
    public final i u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final K f5858v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f5859w;
    public final int x;
    public final c y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final long f5860z;

    static {
        B.a("media3.exoplayer.hls");
    }

    public m(A a4, n nVar, c cVar, k kVar, i iVar, K k4, c cVar2, long j4, boolean z4, int i4) {
        this.f5854C = a4;
        this.f5852A = a4.f2027c;
        this.f5856s = nVar;
        this.f5855r = cVar;
        this.f5857t = kVar;
        this.u = iVar;
        this.f5858v = k4;
        this.y = cVar2;
        this.f5860z = j4;
        this.f5859w = z4;
        this.x = i4;
    }

    public static g x(List list, long j4) {
        g gVar = null;
        for (int i4 = 0; i4 < list.size(); i4++) {
            g gVar2 = (g) list.get(i4);
            long j5 = gVar2.f6093o;
            if (j5 > j4 || !gVar2.f6083v) {
                if (j5 > j4) {
                    break;
                }
            } else {
                gVar = gVar2;
            }
        }
        return gVar;
    }

    @Override // p072r0.AbstractC0314a
    public final InterfaceC0338z b(p072r0.B b5, C1.i iVar, long j4) {
        e eVarA = a(b5);
        e eVar = new e(this.n.f5377c, 0, b5);
        z zVar = this.f5853B;
        p011c0.m mVar = this.f8183q;
        mVar.getClass();
        return new l(this.f5855r, this.y, this.f5856s, zVar, this.u, eVar, this.f5858v, eVarA, iVar, this.f5857t, this.f5859w, this.x, mVar);
    }

    @Override // p072r0.AbstractC0314a
    public final synchronized A k() {
        return this.f5854C;
    }

    @Override // p072r0.AbstractC0314a
    public final void m() throws IOException {
        c cVar = this.y;
        v0.n nVar = cVar.f6040q;
        if (nVar != null) {
            nVar.a();
        }
        Uri uri = cVar.u;
        if (uri != null) {
            b bVar = (b) cVar.n.get(uri);
            bVar.f6026l.a();
            IOException iOException = bVar.f6033t;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // p072r0.AbstractC0314a
    public final void o(z zVar) {
        this.f5853B = zVar;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        p011c0.m mVar = this.f8183q;
        mVar.getClass();
        i iVar = this.u;
        iVar.d(looperMyLooper, mVar);
        iVar.a();
        e eVarA = a(null);
        C0098x c0098x = k().f2026b;
        c0098x.getClass();
        Uri uri = c0098x.f2288a;
        c cVar = this.y;
        cVar.getClass();
        cVar.f6041r = G.o(null);
        cVar.f6039p = eVarA;
        cVar.f6042s = this;
        Map map = Collections.EMPTY_MAP;
        a.q(uri, "The uri must be set.");
        q qVar = new q(((Z.g) cVar.f6035k.f5707l).b(), new Z.k(uri, 1, null, map, 0L, -1L, null, 1), 4, cVar.f6036l.M());
        a.u(cVar.f6040q == null);
        v0.n nVar = new v0.n("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        cVar.f6040q = nVar;
        nVar.f(qVar, cVar, cVar.f6037m.j(qVar.f8884m));
    }

    @Override // p072r0.AbstractC0314a
    public final void q(InterfaceC0338z interfaceC0338z) {
        l lVar = (l) interfaceC0338z;
        lVar.f5841l.f6038o.remove(lVar);
        for (r rVar : lVar.f5836D) {
            if (rVar.f5886N) {
                for (q qVar : rVar.f5879F) {
                    qVar.k();
                    p004a3.b bVar = qVar.f8196h;
                    if (bVar != null) {
                        bVar.w(qVar.f8194e);
                        qVar.f8196h = null;
                        qVar.g = null;
                    }
                }
            }
            j jVar = rVar.n;
            b bVar2 = (b) jVar.g.n.get(jVar.f5795e[jVar.f5806r.i()]);
            if (bVar2 != null) {
                bVar2.u = false;
            }
            jVar.n = null;
            rVar.f5915t.e(rVar);
            rVar.f5875B.removeCallbacksAndMessages(null);
            rVar.f5890R = true;
            rVar.f5876C.clear();
        }
        lVar.f5833A = null;
    }

    @Override // p072r0.AbstractC0314a
    public final void s() {
        c cVar = this.y;
        cVar.u = null;
        cVar.f6044v = null;
        cVar.f6043t = null;
        cVar.x = -9223372036854775807L;
        cVar.f6040q.e(null);
        cVar.f6040q = null;
        HashMap map = cVar.n;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).f6026l.e(null);
        }
        cVar.f6041r.removeCallbacksAndMessages(null);
        cVar.f6041r = null;
        map.clear();
        this.u.release();
    }

    @Override // p072r0.AbstractC0314a
    public final synchronized void v(A a4) {
        this.f5854C = a4;
    }

    public final void y(l lVar) {
        long j4;
        g0 g0Var;
        long j5;
        long jM;
        long j6;
        boolean z4 = lVar.f6112p;
        boolean z5 = lVar.g;
        I i4 = lVar.f6114r;
        long j7 = lVar.u;
        long jM2 = lVar.f6103e;
        int i5 = lVar.d;
        long j8 = lVar.f6105h;
        long jZ = z4 ? G.Z(j8) : -9223372036854775807L;
        long j9 = (i5 == 2 || i5 == 1) ? jZ : -9223372036854775807L;
        c cVar = this.y;
        cVar.f6043t.getClass();
        L1.g gVar = new L1.g();
        long j10 = 0;
        if (cVar.f6045w) {
            p035i0.k kVar = lVar.f6117v;
            long j11 = j8 - cVar.x;
            boolean z6 = lVar.f6111o;
            long j12 = z6 ? j11 + j7 : -9223372036854775807L;
            long jM3 = lVar.f6112p ? G.M(G.A(this.f5860z)) - (j8 + j7) : 0L;
            long j13 = this.f5852A.f2284a;
            if (j13 != -9223372036854775807L) {
                jM = G.M(j13);
            } else {
                if (jM2 != -9223372036854775807L) {
                    j5 = j7 - jM2;
                } else {
                    j5 = kVar.d;
                    if (j5 == -9223372036854775807L || lVar.n == -9223372036854775807L) {
                        j5 = kVar.f6101c;
                        if (j5 == -9223372036854775807L) {
                            j5 = 3 * lVar.f6110m;
                        }
                    }
                }
                jM = j5 + jM3;
            }
            long j14 = j7 + jM3;
            long jK = G.k(jM, jM3, j14);
            C0097w c0097w = k().f2027c;
            boolean z7 = c0097w.d == -3.4028235E38f && c0097w.f2287e == -3.4028235E38f && kVar.f6101c == -9223372036854775807L && kVar.d == -9223372036854775807L;
            C0096v c0096vA = this.f5852A.a();
            c0096vA.f2280a = G.Z(jK);
            c0096vA.d = z7 ? 1.0f : this.f5852A.d;
            c0096vA.f2283e = z7 ? 1.0f : this.f5852A.f2287e;
            C0097w c0097w2 = new C0097w(c0096vA);
            this.f5852A = c0097w2;
            if (jM2 == -9223372036854775807L) {
                jM2 = j14 - G.M(c0097w2.f2284a);
            }
            if (z5) {
                j10 = jM2;
            } else {
                g gVarX = x(lVar.f6115s, jM2);
                if (gVarX != null) {
                    j6 = gVarX.f6093o;
                } else if (!i4.isEmpty()) {
                    p035i0.i iVar = (p035i0.i) i4.get(G.d(i4, Long.valueOf(jM2), true));
                    g gVarX2 = x(iVar.f6089w, jM2);
                    j6 = gVarX2 != null ? gVarX2.f6093o : iVar.f6093o;
                }
                j10 = j6;
            }
            g0Var = new g0(j9, jZ, j12, lVar.u, j11, j10, true, !z6, i5 == 2 && lVar.f6104f, gVar, k(), this.f5852A);
        } else {
            if (jM2 == -9223372036854775807L || i4.isEmpty()) {
                j4 = 0;
            } else {
                if (!z5 && jM2 != j7) {
                    jM2 = ((p035i0.i) i4.get(G.d(i4, Long.valueOf(jM2), true))).f6093o;
                }
                j4 = jM2;
            }
            long j15 = lVar.u;
            g0Var = new g0(j9, jZ, j15, j15, 0L, j4, true, false, true, gVar, k(), null);
        }
        p(g0Var);
    }
}
