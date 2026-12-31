package p072r0;

import C1.i;
import M0.b;
import S0.d;
import U.C0093s;
import X.C0131f;
import Z.h;
import Z.y;
import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p000a.a;
import p104z0.F;
import p104z0.l;
import p104z0.o;
import v0.k;

/* JADX INFO: loaded from: classes.dex */
public final class Q implements k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f8102k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y f8103l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f8104m;
    public final U n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0131f f8105o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f8107q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f8109s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Z.k f8110t;
    public F u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f8111v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ U f8112w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0093s f8106p = new C0093s();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f8108r = true;

    public Q(U u, Uri uri, h hVar, i iVar, U u4, C0131f c0131f) {
        this.f8112w = u;
        this.f8102k = uri;
        this.f8103l = new y(hVar);
        this.f8104m = iVar;
        this.n = u4;
        this.f8105o = c0131f;
        C0332t.f8286b.getAndIncrement();
        this.f8110t = a(0L, null);
    }

    public final Z.k a(long j4, String str) {
        Map mapB = U.f8117a0;
        if (str != null && !str.startsWith("W/")) {
            p011c0.k kVar = new p011c0.k(4);
            kVar.h(mapB.entrySet());
            kVar.g("If-Range", str);
            mapB = kVar.b(false);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = this.f8102k;
        a.q(uri, "The uri must be set.");
        return new Z.k(uri, 1, null, mapB, j4, -1L, null, 6);
    }

    @Override // v0.k
    public final void e() {
        this.f8107q = true;
    }

    @Override // v0.k
    public final void load() {
        h c0331s;
        o oVar;
        int i4;
        int iD = 0;
        String str = null;
        while (iD == 0 && !this.f8107q) {
            try {
                long j4 = this.f8106p.f2278a;
                Z.k kVarA = a(j4, str);
                this.f8110t = kVarA;
                long jG = this.f8103l.g(kVarA);
                if (this.f8107q) {
                    if (iD != 1 && this.f8104m.G() != -1) {
                        this.f8106p.f2278a = this.f8104m.G();
                    }
                    d4.a.c(this.f8103l);
                    return;
                }
                List list = (List) this.f8103l.f3270k.l().get("ETag");
                str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                if (jG != -1) {
                    jG += j4;
                    U u = this.f8112w;
                    u.f8119A.post(new M(u, 0));
                }
                long j5 = jG;
                this.f8112w.f8121C = b.d(this.f8103l.f3270k.l());
                y yVar = this.f8103l;
                b bVar = this.f8112w.f8121C;
                if (bVar == null || (i4 = bVar.f1201f) == -1) {
                    c0331s = yVar;
                } else {
                    c0331s = new C0331s(yVar, i4, this);
                    F fD = this.f8112w.D(new T(0, true));
                    this.u = fD;
                    fD.a(U.f8118b0);
                }
                this.f8104m.N(c0331s, this.f8102k, this.f8103l.f3270k.l(), j4, j5, this.n);
                if (this.f8112w.f8121C != null && (oVar = (o) this.f8104m.f206m) != null && (oVar instanceof d)) {
                    ((d) oVar).f1784s = true;
                }
                if (this.f8108r) {
                    i iVar = this.f8104m;
                    long j6 = this.f8109s;
                    o oVar2 = (o) iVar.f206m;
                    oVar2.getClass();
                    oVar2.a(j4, j6);
                    this.f8108r = false;
                }
                while (iD == 0 && !this.f8107q) {
                    try {
                        C0131f c0131f = this.f8105o;
                        synchronized (c0131f) {
                            while (!c0131f.f2764b) {
                                try {
                                    c0131f.f2763a.getClass();
                                    c0131f.wait();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        i iVar2 = this.f8104m;
                        C0093s c0093s = this.f8106p;
                        o oVar3 = (o) iVar2.f206m;
                        oVar3.getClass();
                        l lVar = (l) iVar2.n;
                        lVar.getClass();
                        iD = oVar3.d(lVar, c0093s);
                        long jG2 = this.f8104m.G();
                        if (jG2 > this.f8112w.f8151s + j4) {
                            C0131f c0131f2 = this.f8105o;
                            synchronized (c0131f2) {
                                c0131f2.f2764b = false;
                            }
                            U u4 = this.f8112w;
                            u4.f8119A.post(u4.f8155z);
                            j4 = jG2;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (iD == 1) {
                    iD = 0;
                } else if (this.f8104m.G() != -1) {
                    this.f8106p.f2278a = this.f8104m.G();
                }
                d4.a.c(this.f8103l);
            } catch (Throwable th2) {
                if (iD != 1 && this.f8104m.G() != -1) {
                    this.f8106p.f2278a = this.f8104m.G();
                }
                d4.a.c(this.f8103l);
                throw th2;
            }
        }
    }
}
