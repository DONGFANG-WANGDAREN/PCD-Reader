package p035i0;

import G3.c;
import U.H;
import X.G;
import Z.g;
import Z.h;
import Z.u;
import Z.y;
import android.net.Uri;
import android.os.SystemClock;
import h1.e;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import p000a.a;
import p053n0.K;
import p072r0.C0332t;
import p091v2.I;
import p091v2.r;
import v0.i;
import v0.k;
import v0.n;
import v0.p;
import v0.q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f6025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f6026l = new n("DefaultHlsPlaylistTracker:MediaPlaylist");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h f6027m;
    public l n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f6028o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f6029p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f6030q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f6031r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6032s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public IOException f6033t;
    public boolean u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ c f6034v;

    public b(c cVar, Uri uri) {
        this.f6034v = cVar;
        this.f6025k = uri;
        this.f6027m = ((g) cVar.f6035k.f5707l).b();
    }

    public static boolean a(b bVar, long j4) {
        bVar.f6031r = SystemClock.elapsedRealtime() + j4;
        Uri uri = bVar.f6025k;
        c cVar = bVar.f6034v;
        if (!uri.equals(cVar.u)) {
            return true;
        }
        List list = cVar.f6043t.f6128e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i4 = 0; i4 < size; i4++) {
            b bVar2 = (b) cVar.n.get(((n) list.get(i4)).f6122a);
            bVar2.getClass();
            if (jElapsedRealtime > bVar2.f6031r) {
                Uri uri2 = bVar2.f6025k;
                cVar.u = uri2;
                bVar2.h(cVar.b(uri2));
                return true;
            }
        }
        return false;
    }

    public final Uri b() {
        l lVar = this.n;
        Uri uri = this.f6025k;
        if (lVar != null) {
            k kVar = lVar.f6117v;
            if (kVar.f6099a != -9223372036854775807L || kVar.f6102e) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                l lVar2 = this.n;
                if (lVar2.f6117v.f6102e) {
                    builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(lVar2.f6108k + ((long) lVar2.f6114r.size())));
                    l lVar3 = this.n;
                    if (lVar3.n != -9223372036854775807L) {
                        I i4 = lVar3.f6115s;
                        int size = i4.size();
                        if (!i4.isEmpty() && ((g) r.j(i4)).f6084w) {
                            size--;
                        }
                        builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                k kVar2 = this.n.f6117v;
                if (kVar2.f6099a != -9223372036854775807L) {
                    builderBuildUpon.appendQueryParameter("_HLS_skip", kVar2.f6100b ? "v2" : "YES");
                }
                return builderBuildUpon.build();
            }
        }
        return uri;
    }

    public final void c(boolean z4) {
        h(z4 ? b() : this.f6025k);
    }

    @Override // v0.i
    public final e d(k kVar, long j4, long j5, IOException iOException, int i4) {
        q qVar = (q) kVar;
        long j6 = qVar.f8882k;
        int i5 = qVar.f8884m;
        Z.k kVar2 = qVar.f8883l;
        y yVar = qVar.n;
        Uri uri = yVar.f3272m;
        C0332t c0332t = new C0332t(kVar2, uri, yVar.n, j4, j5, yVar.f3271l);
        boolean z4 = uri.getQueryParameter("_HLS_msn") != null;
        boolean z5 = iOException instanceof q;
        e eVar = n.f8877o;
        c cVar = this.f6034v;
        if (z4 || z5) {
            int i6 = iOException instanceof u ? ((u) iOException).f3261m : Integer.MAX_VALUE;
            if (z5 || i6 == 400 || i6 == 503) {
                this.f6030q = SystemClock.elapsedRealtime();
                c(false);
                p027g0.e eVar2 = cVar.f6039p;
                String str = G.f2730a;
                eVar2.g(c0332t, i5, iOException, true);
                return eVar;
            }
        }
        D.b bVar = new D.b(i4, 8, iOException);
        Iterator it = cVar.f6038o.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            z6 |= !((t) it.next()).d(this.f6025k, bVar, false);
        }
        K k4 = cVar.f6037m;
        if (z6) {
            k4.getClass();
            long jK = K.k(bVar);
            eVar = jK != -9223372036854775807L ? new e(0, jK, false) : n.f8878p;
        }
        boolean zA = eVar.a();
        cVar.f6039p.g(c0332t, i5, iOException, !zA);
        if (!zA) {
            k4.getClass();
        }
        return eVar;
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
        this.f6034v.f6039p.h(c0332t, qVar.f8884m, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i4);
    }

    public final void f(Uri uri) {
        c cVar = this.f6034v;
        p pVarX = cVar.f6036l.x(cVar.f6043t, this.n);
        Map map = Collections.EMPTY_MAP;
        a.q(uri, "The uri must be set.");
        q qVar = new q(this.f6027m, new Z.k(uri, 1, null, map, 0L, -1L, null, 1), 4, pVarX);
        this.f6026l.f(qVar, this, cVar.f6037m.j(qVar.f8884m));
    }

    @Override // v0.i
    public final void g(k kVar, long j4, long j5, boolean z4) {
        q qVar = (q) kVar;
        long j6 = qVar.f8882k;
        Z.k kVar2 = qVar.f8883l;
        y yVar = qVar.n;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        c cVar = this.f6034v;
        cVar.f6037m.getClass();
        cVar.f6039p.c(c0332t, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void h(Uri uri) {
        this.f6031r = 0L;
        if (this.f6032s) {
            return;
        }
        n nVar = this.f6026l;
        if (nVar.d() || nVar.c()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j4 = this.f6030q;
        if (jElapsedRealtime >= j4) {
            f(uri);
        } else {
            this.f6032s = true;
            this.f6034v.f6041r.postDelayed(new G2.b(27, this, uri), j4 - jElapsedRealtime);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0259  */
    /* JADX WARN: Code duplicated, block: B:101:0x025b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x025d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0268  */
    /* JADX WARN: Code duplicated, block: B:105:0x026c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0280  */
    /* JADX WARN: Code duplicated, block: B:110:0x0288  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX WARN: Code duplicated, block: B:45:0x0107  */
    /* JADX WARN: Code duplicated, block: B:47:0x010a  */
    /* JADX WARN: Code duplicated, block: B:49:0x010f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x011d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0125  */
    /* JADX WARN: Code duplicated, block: B:57:0x0129  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:60:0x012f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0131  */
    /* JADX WARN: Code duplicated, block: B:63:0x013e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0145  */
    /* JADX WARN: Code duplicated, block: B:66:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e4 A[LOOP:0: B:78:0x01de->B:80:0x01e4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x0203  */
    /* JADX WARN: Code duplicated, block: B:86:0x020b  */
    /* JADX WARN: Code duplicated, block: B:88:0x021e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0225  */
    /* JADX WARN: Code duplicated, block: B:92:0x0229  */
    /* JADX WARN: Code duplicated, block: B:95:0x023e A[LOOP:1: B:93:0x0238->B:95:0x023e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0254 A[DONT_INVERT] */
    public final void i(l lVar, C0332t c0332t) {
        boolean z4;
        I i4;
        long j4;
        long j5;
        boolean z5;
        l lVar2;
        long j6;
        long j7;
        I i5;
        long j8;
        int size;
        int i6;
        i iVar;
        long j9;
        l lVar3;
        int i7;
        int i8;
        I i9;
        i iVar2;
        int i10;
        l lVar4;
        c cVar;
        Uri uri;
        long size2;
        l lVar5;
        c cVar2;
        boolean z6;
        D.b bVar;
        Iterator it;
        l lVar6;
        k kVar;
        long j10;
        long j11;
        Iterator it2;
        int size3;
        int size4;
        int size5;
        l lVar7 = this.n;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f6028o = jElapsedRealtime;
        c cVar3 = this.f6034v;
        CopyOnWriteArrayList copyOnWriteArrayList = cVar3.f6038o;
        if (lVar7 != null) {
            long j12 = lVar.f6108k;
            long j13 = lVar7.f6108k;
            z4 = j12 > j13 || (j12 >= j13 && ((size3 = lVar.f6114r.size() - lVar7.f6114r.size()) == 0 ? (size4 = lVar.f6115s.size()) > (size5 = lVar7.f6115s.size()) || (size4 == size5 && lVar.f6111o && !lVar7.f6111o) : size3 > 0));
            i4 = lVar.f6114r;
            j4 = lVar.f6108k;
            j5 = 0;
            if (z4) {
                copyOnWriteArrayList = copyOnWriteArrayList;
                z5 = true;
                if (lVar.f6112p) {
                    j6 = lVar.f6105h;
                } else {
                    lVar2 = cVar3.f6044v;
                    if (lVar2 != null) {
                        j6 = lVar2.f6105h;
                    } else {
                        j6 = 0;
                    }
                    if (lVar7 == null) {
                        long j14 = lVar7.f6105h;
                        j7 = lVar7.f6108k;
                        i5 = lVar7.f6114r;
                        j8 = j6;
                        size = i5.size();
                        i6 = (int) (j4 - j7);
                        if (i6 < i5.size()) {
                            iVar = (i) i5.get(i6);
                        } else {
                            iVar = null;
                        }
                        if (iVar != null) {
                            j9 = iVar.f6093o;
                        } else if (size == j4 - j7) {
                            j9 = lVar7.u;
                        }
                        j6 = j14 + j9;
                    }
                    if (lVar.f6106i) {
                        i10 = lVar.f6107j;
                    } else {
                        lVar3 = cVar3.f6044v;
                        if (lVar3 != null) {
                            i7 = lVar3.f6107j;
                        } else {
                            i7 = 0;
                        }
                        if (lVar7 == null) {
                            i8 = (int) (j4 - lVar7.f6108k);
                            i9 = lVar7.f6114r;
                            if (i8 < i9.size()) {
                                iVar2 = (i) i9.get(i8);
                            } else {
                                iVar2 = null;
                            }
                            if (iVar2 != null) {
                                i7 = (lVar7.f6107j + iVar2.n) - ((i) i4.get(0)).n;
                            }
                        }
                        i10 = i7;
                    }
                    cVar = null;
                    j4 = j4;
                    lVar4 = new l(lVar.d, lVar.f6134a, lVar.f6135b, lVar.f6103e, lVar.g, j8, true, i10, lVar.f6108k, lVar.f6109l, lVar.f6110m, lVar.n, lVar.f6136c, lVar.f6111o, lVar.f6112p, lVar.f6113q, i4, lVar.f6115s, lVar.f6117v, lVar.f6116t, lVar.f6118w);
                }
                j8 = j6;
                if (lVar.f6106i) {
                    i10 = lVar.f6107j;
                } else {
                    lVar3 = cVar3.f6044v;
                    if (lVar3 != null) {
                        i7 = lVar3.f6107j;
                    } else {
                        i7 = 0;
                    }
                    if (lVar7 == null) {
                        i8 = (int) (j4 - lVar7.f6108k);
                        i9 = lVar7.f6114r;
                        if (i8 < i9.size()) {
                            iVar2 = (i) i9.get(i8);
                        } else {
                            iVar2 = null;
                        }
                        if (iVar2 != null) {
                            i7 = (lVar7.f6107j + iVar2.n) - ((i) i4.get(0)).n;
                        }
                    }
                    i10 = i7;
                }
                cVar = null;
                j4 = j4;
                lVar4 = new l(lVar.d, lVar.f6134a, lVar.f6135b, lVar.f6103e, lVar.g, j8, true, i10, lVar.f6108k, lVar.f6109l, lVar.f6110m, lVar.n, lVar.f6136c, lVar.f6111o, lVar.f6112p, lVar.f6113q, i4, lVar.f6115s, lVar.f6117v, lVar.f6116t, lVar.f6118w);
            } else {
                if (lVar.f6111o) {
                    z5 = true;
                    lVar4 = lVar7;
                } else if (lVar7.f6111o) {
                    lVar4 = lVar7;
                    copyOnWriteArrayList = copyOnWriteArrayList;
                    j4 = j4;
                    cVar = null;
                    z5 = true;
                } else {
                    z5 = true;
                    lVar4 = new l(lVar7.d, lVar7.f6134a, lVar7.f6135b, lVar7.f6103e, lVar7.g, lVar7.f6105h, lVar7.f6106i, lVar7.f6107j, lVar7.f6108k, lVar7.f6109l, lVar7.f6110m, lVar7.n, lVar7.f6136c, true, lVar7.f6112p, lVar7.f6113q, lVar7.f6114r, lVar7.f6115s, lVar7.f6117v, lVar7.f6116t, lVar7.f6118w);
                }
                cVar = null;
            }
            this.n = lVar4;
            uri = this.f6025k;
            if (lVar4 != lVar7) {
                this.f6033t = cVar;
                this.f6029p = jElapsedRealtime;
                if (uri.equals(cVar3.u)) {
                    if (cVar3.f6044v == null) {
                        cVar3.f6045w = !lVar4.f6111o;
                        cVar3.x = lVar4.f6105h;
                    }
                    cVar3.f6044v = lVar4;
                    cVar3.f6042s.y(lVar4);
                }
                it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    ((t) it2.next()).a();
                }
            } else if (!lVar4.f6111o) {
                size2 = j4 + ((long) lVar.f6114r.size());
                lVar5 = this.n;
                if (size2 < lVar5.f6108k) {
                    cVar2 = new c();
                    z6 = z5;
                } else {
                    if (jElapsedRealtime - this.f6029p > G.Z(lVar5.f6110m) * 3.5d) {
                        cVar2 = new c();
                    } else {
                        cVar2 = cVar;
                    }
                    z6 = false;
                }
                if (cVar2 != null) {
                    this.f6033t = cVar2;
                    bVar = new D.b(z5 ? 1 : 0, 8, cVar2);
                    it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((t) it.next()).d(uri, bVar, z6);
                    }
                }
            }
            lVar6 = this.n;
            kVar = lVar6.f6117v;
            j10 = lVar6.f6110m;
            if (!kVar.f6102e) {
                if (lVar6 == lVar7) {
                    j11 = lVar6.n;
                    if (j11 != -9223372036854775807L) {
                        j5 = j11 / 2;
                    } else {
                        j10 /= 2;
                    }
                }
                this.f6030q = (G.Z(j5) + jElapsedRealtime) - c0332t.f8287a;
                if (this.n.f6111o) {
                }
                if (!uri.equals(cVar3.u) || this.u) {
                    h(b());
                }
                return;
            }
            if (lVar6 == lVar7) {
                j10 /= 2;
            }
            j5 = j10;
            this.f6030q = (G.Z(j5) + jElapsedRealtime) - c0332t.f8287a;
            if (this.n.f6111o) {
                if (uri.equals(cVar3.u)) {
                }
                h(b());
            }
        }
        lVar.getClass();
        i4 = lVar.f6114r;
        j4 = lVar.f6108k;
        j5 = 0;
        if (z4) {
            if (lVar.f6111o) {
                z5 = true;
                lVar4 = lVar7;
            } else if (lVar7.f6111o) {
                lVar4 = lVar7;
                copyOnWriteArrayList = copyOnWriteArrayList;
                j4 = j4;
                cVar = null;
                z5 = true;
            } else {
                z5 = true;
                lVar4 = new l(lVar7.d, lVar7.f6134a, lVar7.f6135b, lVar7.f6103e, lVar7.g, lVar7.f6105h, lVar7.f6106i, lVar7.f6107j, lVar7.f6108k, lVar7.f6109l, lVar7.f6110m, lVar7.n, lVar7.f6136c, true, lVar7.f6112p, lVar7.f6113q, lVar7.f6114r, lVar7.f6115s, lVar7.f6117v, lVar7.f6116t, lVar7.f6118w);
            }
            cVar = null;
        } else {
            copyOnWriteArrayList = copyOnWriteArrayList;
            z5 = true;
            if (lVar.f6112p) {
                j6 = lVar.f6105h;
            } else {
                lVar2 = cVar3.f6044v;
                if (lVar2 != null) {
                    j6 = lVar2.f6105h;
                } else {
                    j6 = 0;
                }
                if (lVar7 == null) {
                    long j15 = lVar7.f6105h;
                    j7 = lVar7.f6108k;
                    i5 = lVar7.f6114r;
                    j8 = j6;
                    size = i5.size();
                    i6 = (int) (j4 - j7);
                    if (i6 < i5.size()) {
                        iVar = (i) i5.get(i6);
                    } else {
                        iVar = null;
                    }
                    if (iVar != null) {
                        j9 = iVar.f6093o;
                    } else if (size == j4 - j7) {
                        j9 = lVar7.u;
                    }
                    j6 = j15 + j9;
                }
                if (lVar.f6106i) {
                    i10 = lVar.f6107j;
                } else {
                    lVar3 = cVar3.f6044v;
                    if (lVar3 != null) {
                        i7 = lVar3.f6107j;
                    } else {
                        i7 = 0;
                    }
                    if (lVar7 == null) {
                        i8 = (int) (j4 - lVar7.f6108k);
                        i9 = lVar7.f6114r;
                        if (i8 < i9.size()) {
                            iVar2 = (i) i9.get(i8);
                        } else {
                            iVar2 = null;
                        }
                        if (iVar2 != null) {
                            i7 = (lVar7.f6107j + iVar2.n) - ((i) i4.get(0)).n;
                        }
                    }
                    i10 = i7;
                }
                cVar = null;
                j4 = j4;
                lVar4 = new l(lVar.d, lVar.f6134a, lVar.f6135b, lVar.f6103e, lVar.g, j8, true, i10, lVar.f6108k, lVar.f6109l, lVar.f6110m, lVar.n, lVar.f6136c, lVar.f6111o, lVar.f6112p, lVar.f6113q, i4, lVar.f6115s, lVar.f6117v, lVar.f6116t, lVar.f6118w);
            }
            j8 = j6;
            if (lVar.f6106i) {
                i10 = lVar.f6107j;
            } else {
                lVar3 = cVar3.f6044v;
                if (lVar3 != null) {
                    i7 = lVar3.f6107j;
                } else {
                    i7 = 0;
                }
                if (lVar7 == null) {
                    i8 = (int) (j4 - lVar7.f6108k);
                    i9 = lVar7.f6114r;
                    if (i8 < i9.size()) {
                        iVar2 = (i) i9.get(i8);
                    } else {
                        iVar2 = null;
                    }
                    if (iVar2 != null) {
                        i7 = (lVar7.f6107j + iVar2.n) - ((i) i4.get(0)).n;
                    }
                }
                i10 = i7;
            }
            cVar = null;
            j4 = j4;
            lVar4 = new l(lVar.d, lVar.f6134a, lVar.f6135b, lVar.f6103e, lVar.g, j8, true, i10, lVar.f6108k, lVar.f6109l, lVar.f6110m, lVar.n, lVar.f6136c, lVar.f6111o, lVar.f6112p, lVar.f6113q, i4, lVar.f6115s, lVar.f6117v, lVar.f6116t, lVar.f6118w);
        }
        this.n = lVar4;
        uri = this.f6025k;
        if (lVar4 != lVar7) {
            this.f6033t = cVar;
            this.f6029p = jElapsedRealtime;
            if (uri.equals(cVar3.u)) {
                if (cVar3.f6044v == null) {
                    cVar3.f6045w = !lVar4.f6111o;
                    cVar3.x = lVar4.f6105h;
                }
                cVar3.f6044v = lVar4;
                cVar3.f6042s.y(lVar4);
            }
            it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                ((t) it2.next()).a();
            }
        } else if (!lVar4.f6111o) {
            size2 = j4 + ((long) lVar.f6114r.size());
            lVar5 = this.n;
            if (size2 < lVar5.f6108k) {
                cVar2 = new c();
                z6 = z5;
            } else {
                if (jElapsedRealtime - this.f6029p > G.Z(lVar5.f6110m) * 3.5d) {
                    cVar2 = new c();
                } else {
                    cVar2 = cVar;
                }
                z6 = false;
            }
            if (cVar2 != null) {
                this.f6033t = cVar2;
                bVar = new D.b(z5 ? 1 : 0, 8, cVar2);
                it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((t) it.next()).d(uri, bVar, z6);
                }
            }
        }
        lVar6 = this.n;
        kVar = lVar6.f6117v;
        j10 = lVar6.f6110m;
        if (!kVar.f6102e) {
            if (lVar6 == lVar7) {
                j11 = lVar6.n;
                if (j11 != -9223372036854775807L) {
                    j5 = j11 / 2;
                } else {
                    j10 /= 2;
                }
            }
            this.f6030q = (G.Z(j5) + jElapsedRealtime) - c0332t.f8287a;
            if (this.n.f6111o) {
                if (uri.equals(cVar3.u)) {
                }
                h(b());
            }
        }
        if (lVar6 == lVar7) {
            j10 /= 2;
        }
        j5 = j10;
        this.f6030q = (G.Z(j5) + jElapsedRealtime) - c0332t.f8287a;
        if (this.n.f6111o) {
            if (uri.equals(cVar3.u)) {
            }
            h(b());
        }
    }

    @Override // v0.i
    public final void w(k kVar, long j4, long j5) {
        q qVar = (q) kVar;
        p pVar = (p) qVar.f8886p;
        Z.k kVar2 = qVar.f8883l;
        y yVar = qVar.n;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        if (pVar instanceof l) {
            i((l) pVar, c0332t);
            this.f6034v.f6039p.d(c0332t, 4);
        } else {
            H hB = H.b("Loaded playlist has unexpected type.", null);
            this.f6033t = hB;
            this.f6034v.f6039p.g(c0332t, 4, hB, true);
        }
        this.f6034v.f6037m.getClass();
    }
}
