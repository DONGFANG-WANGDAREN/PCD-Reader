package p063p0;

import L1.g;
import T0.x;
import T0.y;
import U.C0088m;
import U.C0091p;
import X.AbstractC0126a;
import X.G;
import Z.h;
import android.net.Uri;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p006b0.P;
import p006b0.o0;
import p020e0.k;
import p053n0.K;
import p067q0.b;
import p067q0.c;
import p072r0.C0315b;
import p077s0.e;
import p077s0.f;
import p077s0.j;
import p077s0.m;
import p077s0.n;
import p086u0.r;
import p091v2.a0;
import v0.o;

/* JADX INFO: loaded from: classes.dex */
public final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f7802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e[] f7804c;
    public final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r f7805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f7806f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0315b f7807h;

    public a(o oVar, c cVar, int i4, r rVar, h hVar, g gVar, boolean z4) {
        y[] yVarArr;
        this.f7802a = oVar;
        this.f7806f = cVar;
        this.f7803b = i4;
        this.f7805e = rVar;
        this.d = hVar;
        b bVar = cVar.f7994f[i4];
        this.f7804c = new e[rVar.length()];
        for (int i5 = 0; i5 < this.f7804c.length; i5++) {
            int iE = rVar.e(i5);
            C0091p c0091p = bVar.f7984j[iE];
            if (c0091p.f2269r != null) {
                p067q0.a aVar = cVar.f7993e;
                aVar.getClass();
                yVarArr = aVar.f7976c;
            } else {
                yVarArr = null;
            }
            y[] yVarArr2 = yVarArr;
            int i6 = bVar.f7977a;
            int i7 = i6 == 2 ? 4 : 0;
            long j4 = bVar.f7979c;
            long j5 = cVar.g;
            this.f7804c[i5] = new e(new T0.o(gVar, !z4 ? 35 : 3, null, new x(iE, i6, j4, -9223372036854775807L, j5, j5, c0091p, 0, yVarArr2, i7, null, null), a0.f8942o, null), bVar.f7977a, c0091p);
        }
    }

    @Override // p077s0.j
    public final void a() throws C0315b {
        C0315b c0315b = this.f7807h;
        if (c0315b != null) {
            throw c0315b;
        }
        this.f7802a.a();
    }

    @Override // p077s0.j
    public final long b(long j4, o0 o0Var) {
        b bVar = this.f7806f.f7994f[this.f7803b];
        int iF = G.f(bVar.f7988o, j4, true);
        long[] jArr = bVar.f7988o;
        long j5 = jArr[iF];
        return o0Var.a(j4, j5, (j5 >= j4 || iF >= bVar.f7985k - 1) ? j5 : jArr[iF + 1]);
    }

    @Override // p077s0.j
    public final boolean c(long j4, f fVar, List list) {
        if (this.f7807h != null) {
            return false;
        }
        return this.f7805e.h(j4, fVar, list);
    }

    @Override // p077s0.j
    public final boolean e(f fVar, boolean z4, D.b bVar, K k4) {
        v0.h hVarE = p000a.a.E(this.f7805e);
        k4.getClass();
        h1.e eVarI = K.i(hVarE, bVar);
        if (!z4 || eVarI == null || eVarI.f5957a != 2) {
            return false;
        }
        r rVar = this.f7805e;
        return rVar.f(eVarI.f5958b, rVar.r(fVar.n));
    }

    @Override // p077s0.j
    public final void f(P p2, long j4, List list, C0088m c0088m) {
        List list2;
        int iA;
        long jB;
        if (this.f7807h != null) {
            return;
        }
        c cVar = this.f7806f;
        b[] bVarArr = cVar.f7994f;
        int i4 = this.f7803b;
        b bVar = bVarArr[i4];
        int i5 = bVar.f7985k;
        long[] jArr = bVar.f7988o;
        if (i5 == 0) {
            c0088m.f2204a = !cVar.d;
            return;
        }
        if (list.isEmpty()) {
            iA = G.f(jArr, j4, true);
            list2 = list;
        } else {
            list2 = list;
            iA = (int) (((m) list2.get(list.size() - 1)).a() - ((long) this.g));
            if (iA < 0) {
                this.f7807h = new C0315b();
                return;
            }
        }
        if (iA >= bVar.f7985k) {
            c0088m.f2204a = !this.f7806f.d;
            return;
        }
        long j5 = p2.f4086a;
        long j6 = j4 - j5;
        c cVar2 = this.f7806f;
        if (cVar2.d) {
            b bVar2 = cVar2.f7994f[i4];
            int i6 = bVar2.f7985k - 1;
            jB = (bVar2.b(i6) + bVar2.f7988o[i6]) - j5;
        } else {
            jB = -9223372036854775807L;
        }
        int length = this.f7805e.length();
        n[] nVarArr = new n[length];
        for (int i7 = 0; i7 < length; i7++) {
            this.f7805e.e(i7);
            nVarArr[i7] = new k(bVar, iA);
        }
        this.f7805e.b(j5, j6, jB, list2, nVarArr);
        long j7 = jArr[iA];
        long jB2 = bVar.b(iA) + j7;
        long j8 = list.isEmpty() ? j4 : -9223372036854775807L;
        int i8 = this.g + iA;
        int iM = this.f7805e.m();
        e eVar = this.f7804c[iM];
        int iE = this.f7805e.e(iM);
        List list3 = bVar.n;
        C0091p[] c0091pArr = bVar.f7984j;
        p000a.a.u(c0091pArr != null);
        p000a.a.u(list3 != null);
        p000a.a.u(iA < list3.size());
        String string = Integer.toString(c0091pArr[iE].f2262j);
        String string2 = ((Long) list3.get(iA)).toString();
        Uri uriQ = AbstractC0126a.q(bVar.f7986l, bVar.f7987m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        SystemClock.elapsedRealtime();
        C0091p c0091pK = this.f7805e.k();
        int iL = this.f7805e.l();
        Object objO = this.f7805e.o();
        Map map = Collections.EMPTY_MAP;
        p000a.a.q(uriQ, "The uri must be set.");
        c0088m.f2205b = new p077s0.k(this.d, new Z.k(uriQ, 1, null, map, 0L, -1L, null, 0), c0091pK, iL, objO, j7, jB2, j8, -9223372036854775807L, i8, 1, j7, eVar);
    }

    @Override // p077s0.j
    public final int g(List list, long j4) {
        return (this.f7807h != null || this.f7805e.length() < 2) ? list.size() : this.f7805e.t(list, j4);
    }

    @Override // p077s0.j
    public final void release() {
        for (e eVar : this.f7804c) {
            eVar.f8418k.release();
        }
    }

    @Override // p077s0.j
    public final void d(f fVar) {
    }
}
