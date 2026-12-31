package p063p0;

import L2.b0;
import U.A;
import U.B;
import U.C0098x;
import U.H;
import X.G;
import Z.g;
import Z.h;
import Z.r;
import Z.y;
import Z.z;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Matcher;
import p000a.a;
import p027g0.e;
import p032h0.f;
import p053n0.K;
import p054n1.k;
import p067q0.b;
import p072r0.AbstractC0314a;
import p072r0.C0332t;
import p072r0.InterfaceC0337y;
import p072r0.InterfaceC0338z;
import p072r0.g0;
import v0.i;
import v0.m;
import v0.n;
import v0.o;
import v0.p;
import v0.q;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC0314a implements i {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final p f7819A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ArrayList f7820B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public h f7821C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public n f7822D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public o f7823E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public z f7824F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f7825G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p067q0.c f7826H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public Handler f7827I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public A f7828J;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f7829r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Uri f7830s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final g f7831t;
    public final f u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final k f7832v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final p027g0.i f7833w;
    public final K x;
    public final long y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final e f7834z;

    static {
        B.a("media3.exoplayer.smoothstreaming");
    }

    public c(A a4, g gVar, p pVar, f fVar, k kVar, p027g0.i iVar, K k4, long j4) {
        this.f7828J = a4;
        C0098x c0098x = a4.f2026b;
        c0098x.getClass();
        Uri uriWithAppendedPath = c0098x.f2288a;
        this.f7826H = null;
        if (uriWithAppendedPath.equals(Uri.EMPTY)) {
            uriWithAppendedPath = null;
        } else {
            String path = uriWithAppendedPath.getPath();
            if (path != null) {
                Matcher matcher = G.f2734f.matcher(path);
                if (matcher.matches() && matcher.group(1) == null) {
                    uriWithAppendedPath = Uri.withAppendedPath(uriWithAppendedPath, "Manifest");
                }
            }
        }
        this.f7830s = uriWithAppendedPath;
        this.f7831t = gVar;
        this.f7819A = pVar;
        this.u = fVar;
        this.f7832v = kVar;
        this.f7833w = iVar;
        this.x = k4;
        this.y = j4;
        this.f7834z = a(null);
        this.f7829r = false;
        this.f7820B = new ArrayList();
    }

    @Override // p072r0.AbstractC0314a
    public final InterfaceC0338z b(p072r0.B b5, C1.i iVar, long j4) {
        e eVarA = a(b5);
        e eVar = new e(this.n.f5377c, 0, b5);
        b bVar = new b(this.f7826H, this.u, this.f7824F, this.f7832v, this.f7833w, eVar, this.x, eVarA, this.f7823E, iVar);
        this.f7820B.add(bVar);
        return bVar;
    }

    @Override // v0.i
    public final h1.e d(v0.k kVar, long j4, long j5, IOException iOException, int i4) {
        long jMin;
        q qVar = (q) kVar;
        long j6 = qVar.f8882k;
        Z.k kVar2 = qVar.f8883l;
        y yVar = qVar.n;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        int i5 = qVar.f8884m;
        this.x.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i4 - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof H) || (cause instanceof FileNotFoundException) || (cause instanceof r) || (cause instanceof m) || ((cause instanceof Z.i) && ((Z.i) cause).f3223k == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        h1.e eVar = jMin == -9223372036854775807L ? n.f8878p : new h1.e(0, jMin, false);
        this.f7834z.g(c0332t, i5, iOException, !eVar.a());
        return eVar;
    }

    @Override // v0.i
    public final void e(v0.k kVar, long j4, long j5, int i4) {
        C0332t c0332t;
        q qVar = (q) kVar;
        if (i4 == 0) {
            long j6 = qVar.f8882k;
            c0332t = new C0332t(qVar.f8883l, j4);
        } else {
            long j7 = qVar.f8882k;
            Z.k kVar2 = qVar.f8883l;
            y yVar = qVar.n;
            c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        }
        this.f7834z.h(c0332t, qVar.f8884m, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i4);
    }

    @Override // v0.i
    public final void g(v0.k kVar, long j4, long j5, boolean z4) {
        q qVar = (q) kVar;
        long j6 = qVar.f8882k;
        Z.k kVar2 = qVar.f8883l;
        y yVar = qVar.n;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        this.x.getClass();
        this.f7834z.c(c0332t, qVar.f8884m, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // p072r0.AbstractC0314a
    public final synchronized A k() {
        return this.f7828J;
    }

    @Override // p072r0.AbstractC0314a
    public final void m() {
        this.f7823E.a();
    }

    @Override // p072r0.AbstractC0314a
    public final void o(z zVar) {
        this.f7824F = zVar;
        Looper looperMyLooper = Looper.myLooper();
        p011c0.m mVar = this.f8183q;
        mVar.getClass();
        p027g0.i iVar = this.f7833w;
        iVar.d(looperMyLooper, mVar);
        iVar.a();
        if (this.f7829r) {
            this.f7823E = new k();
            x();
            return;
        }
        this.f7821C = this.f7831t.b();
        n nVar = new n("SsMediaSource");
        this.f7822D = nVar;
        this.f7823E = nVar;
        this.f7827I = G.o(null);
        y();
    }

    @Override // p072r0.AbstractC0314a
    public final void q(InterfaceC0338z interfaceC0338z) {
        b bVar = (b) interfaceC0338z;
        for (p077s0.i iVar : bVar.f7818w) {
            iVar.C(null);
        }
        bVar.u = null;
        this.f7820B.remove(interfaceC0338z);
    }

    @Override // p072r0.AbstractC0314a
    public final void s() {
        this.f7826H = this.f7829r ? this.f7826H : null;
        this.f7821C = null;
        this.f7825G = 0L;
        n nVar = this.f7822D;
        if (nVar != null) {
            nVar.e(null);
            this.f7822D = null;
        }
        Handler handler = this.f7827I;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f7827I = null;
        }
        this.f7833w.release();
    }

    @Override // p072r0.AbstractC0314a
    public final synchronized void v(A a4) {
        this.f7828J = a4;
    }

    @Override // v0.i
    public final void w(v0.k kVar, long j4, long j5) {
        q qVar = (q) kVar;
        long j6 = qVar.f8882k;
        Z.k kVar2 = qVar.f8883l;
        y yVar = qVar.n;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        this.x.getClass();
        this.f7834z.d(c0332t, qVar.f8884m);
        this.f7826H = (p067q0.c) qVar.f8886p;
        this.f7825G = j4 - j5;
        x();
        if (this.f7826H.d) {
            this.f7827I.postDelayed(new b0(28, this), Math.max(0L, (this.f7825G + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    public final void x() {
        g0 g0Var;
        char c5;
        char c6 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f7820B;
            if (i4 >= arrayList.size()) {
                break;
            }
            b bVar = (b) arrayList.get(i4);
            p067q0.c cVar = this.f7826H;
            bVar.f7817v = cVar;
            for (p077s0.i iVar : bVar.f7818w) {
                a aVar = (a) iVar.f8451o;
                b[] bVarArr = aVar.f7806f.f7994f;
                int i5 = aVar.f7803b;
                b bVar2 = bVarArr[i5];
                int i6 = bVar2.f7985k;
                long[] jArr = bVar2.f7988o;
                b bVar3 = cVar.f7994f[i5];
                if (i6 == 0 || bVar3.f7985k == 0) {
                    aVar.g += i6;
                } else {
                    int i7 = i6 - 1;
                    long jB = bVar2.b(i7) + jArr[i7];
                    long j4 = bVar3.f7988o[0];
                    if (jB <= j4) {
                        aVar.g += i6;
                    } else {
                        aVar.g = G.f(jArr, j4, true) + aVar.g;
                    }
                }
                aVar.f7806f = cVar;
            }
            InterfaceC0337y interfaceC0337y = bVar.u;
            interfaceC0337y.getClass();
            interfaceC0337y.p(bVar);
            i4++;
        }
        b[] bVarArr2 = this.f7826H.f7994f;
        int length = bVarArr2.length;
        long jMax = Long.MIN_VALUE;
        int i8 = 0;
        long jMax2 = Long.MAX_VALUE;
        while (i8 < length) {
            b bVar4 = bVarArr2[i8];
            int i9 = bVar4.f7985k;
            long[] jArr2 = bVar4.f7988o;
            if (i9 > 0) {
                c5 = c6;
                jMax2 = Math.min(jMax2, jArr2[c5]);
                int i10 = bVar4.f7985k - 1;
                jMax = Math.max(jMax, bVar4.b(i10) + jArr2[i10]);
            } else {
                c5 = c6;
            }
            i8++;
            c6 = c5;
            bVarArr2 = bVarArr2;
        }
        if (jMax2 == Long.MAX_VALUE) {
            long j5 = this.f7826H.d ? -9223372036854775807L : 0L;
            p067q0.c cVar2 = this.f7826H;
            boolean z4 = cVar2.d;
            g0Var = new g0(j5, 0L, 0L, 0L, true, z4, z4, cVar2, k());
        } else {
            p067q0.c cVar3 = this.f7826H;
            if (cVar3.d) {
                long j6 = cVar3.f7995h;
                if (j6 != -9223372036854775807L && j6 > 0) {
                    jMax2 = Math.max(jMax2, jMax - j6);
                }
                long j7 = jMax2;
                long j8 = jMax - j7;
                long jM = j8 - G.M(this.y);
                if (jM < 5000000) {
                    jM = Math.min(5000000L, j8 / 2);
                }
                g0Var = new g0(-9223372036854775807L, j8, j7, jM, true, true, true, this.f7826H, k());
            } else {
                long j9 = cVar3.g;
                if (j9 == -9223372036854775807L) {
                    j9 = jMax - jMax2;
                }
                long j10 = j9;
                long j11 = jMax2;
                g0Var = new g0(-9223372036854775807L, -9223372036854775807L, j11 + j10, j10, j11, 0L, true, false, false, this.f7826H, k(), null);
            }
        }
        p(g0Var);
    }

    public final void y() {
        if (this.f7822D.c()) {
            return;
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = this.f7830s;
        a.q(uri, "The uri must be set.");
        q qVar = new q(this.f7821C, new Z.k(uri, 1, null, map, 0L, -1L, null, 1), 4, this.f7819A);
        this.f7822D.f(qVar, this, this.x.j(qVar.f8884m));
    }
}
