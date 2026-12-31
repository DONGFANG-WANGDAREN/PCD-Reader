package p035i0;

import U.C0090o;
import U.C0091p;
import U.H;
import X.G;
import Z.r;
import Z.y;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import io.sentry.TransactionOptions;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p011c0.d;
import p027g0.e;
import p030g3.n;
import p032h0.m;
import p053n0.K;
import p072r0.C0332t;
import v0.i;
import v0.k;
import v0.q;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i {
    public static final d y = new d(21);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n f6035k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final s f6036l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final K f6037m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e f6039p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public v0.n f6040q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Handler f6041r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public m f6042s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public o f6043t;
    public Uri u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public l f6044v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f6045w;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList f6038o = new CopyOnWriteArrayList();
    public final HashMap n = new HashMap();
    public long x = -9223372036854775807L;

    public c(n nVar, K k4, s sVar) {
        this.f6035k = nVar;
        this.f6036l = sVar;
        this.f6037m = k4;
    }

    public final l a(boolean z4, Uri uri) {
        HashMap map = this.n;
        l lVar = ((b) map.get(uri)).n;
        if (lVar != null && z4) {
            if (!uri.equals(this.u)) {
                List list = this.f6043t.f6128e;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    if (uri.equals(((n) list.get(i4)).f6122a)) {
                        l lVar2 = this.f6044v;
                        if (lVar2 != null && lVar2.f6111o) {
                            break;
                        }
                        this.u = uri;
                        b bVar = (b) map.get(uri);
                        l lVar3 = bVar.n;
                        if (lVar3 != null && lVar3.f6111o) {
                            this.f6044v = lVar3;
                            this.f6042s.y(lVar3);
                            break;
                        }
                        bVar.h(b(uri));
                        break;
                    }
                }
            }
            b bVar2 = (b) map.get(uri);
            l lVar4 = bVar2.n;
            if (!bVar2.u) {
                bVar2.u = true;
                if (lVar4 != null && !lVar4.f6111o) {
                    bVar2.c(true);
                }
            }
        }
        return lVar;
    }

    public final Uri b(Uri uri) {
        h hVar;
        l lVar = this.f6044v;
        if (lVar == null || !lVar.f6117v.f6102e || (hVar = (h) lVar.f6116t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(hVar.f6086b));
        int i4 = hVar.f6087c;
        if (i4 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i4));
        }
        return builderBuildUpon.build();
    }

    public final boolean c(Uri uri) {
        int i4;
        b bVar = (b) this.n.get(uri);
        if (bVar.n == null) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jMax = Math.max(TransactionOptions.DEFAULT_DEADLINE_TIMEOUT_AUTO_TRANSACTION, G.Z(bVar.n.u));
        l lVar = bVar.n;
        return lVar.f6111o || (i4 = lVar.d) == 2 || i4 == 1 || bVar.f6028o + jMax > jElapsedRealtime;
    }

    @Override // v0.i
    public final h1.e d(k kVar, long j4, long j5, IOException iOException, int i4) {
        long jMin;
        q qVar = (q) kVar;
        long j6 = qVar.f8882k;
        Z.k kVar2 = qVar.f8883l;
        y yVar = qVar.n;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        int i5 = qVar.f8884m;
        this.f6037m.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i4 - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof H) || (cause instanceof FileNotFoundException) || (cause instanceof r) || (cause instanceof v0.m) || ((cause instanceof Z.i) && ((Z.i) cause).f3223k == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        boolean z4 = jMin == -9223372036854775807L;
        this.f6039p.g(c0332t, i5, iOException, z4);
        return z4 ? v0.n.f8878p : new h1.e(0, jMin, false);
    }

    @Override // v0.i
    public final void e(k kVar, long j4, long j5, int i4) {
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
        this.f6039p.h(c0332t, qVar.f8884m, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i4);
    }

    @Override // v0.i
    public final void g(k kVar, long j4, long j5, boolean z4) {
        q qVar = (q) kVar;
        long j6 = qVar.f8882k;
        Z.k kVar2 = qVar.f8883l;
        y yVar = qVar.n;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        this.f6037m.getClass();
        this.f6039p.c(c0332t, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // v0.i
    public final void w(k kVar, long j4, long j5) {
        o oVar;
        q qVar = (q) kVar;
        p pVar = (p) qVar.f8886p;
        boolean z4 = pVar instanceof l;
        if (z4) {
            String str = pVar.f6134a;
            o oVar2 = o.f6127l;
            Uri uri = Uri.parse(str);
            C0090o c0090o = new C0090o();
            c0090o.f2220a = "0";
            c0090o.f2229l = U.G.n("application/x-mpegURL");
            List listSingletonList = Collections.singletonList(new n(uri, new C0091p(c0090o), null, null, null, null));
            List list = Collections.EMPTY_LIST;
            oVar = new o("", list, listSingletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
        } else {
            oVar = (o) pVar;
        }
        this.f6043t = oVar;
        this.u = ((n) oVar.f6128e.get(0)).f6122a;
        this.f6038o.add(new a(this));
        List list2 = oVar.d;
        int size = list2.size();
        for (int i4 = 0; i4 < size; i4++) {
            Uri uri2 = (Uri) list2.get(i4);
            this.n.put(uri2, new b(this, uri2));
        }
        Z.k kVar2 = qVar.f8883l;
        y yVar = qVar.n;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        b bVar = (b) this.n.get(this.u);
        if (z4) {
            bVar.i((l) pVar, c0332t);
        } else {
            bVar.c(false);
        }
        this.f6037m.getClass();
        this.f6039p.d(c0332t, 4);
    }
}
