package g4;

import android.os.Build;
import p100x3.r;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f4.d f5758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p017d2.j f5759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f4.a f5760c;
    public final p017d2.j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f5761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h4.c f5762f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5764i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f4.f f5765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f4.e f5766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5767l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5768m;
    public boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5769o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p000a.a f5770p;

    public m(f4.d dVar, p017d2.j jVar, f4.a aVar, p017d2.j jVar2) {
        K3.i.e(dVar, "ref");
        K3.i.e(jVar2, "soundPoolManager");
        this.f5758a = dVar;
        this.f5759b = jVar;
        this.f5760c = aVar;
        this.d = jVar2;
        this.g = 1.0f;
        this.f5764i = 1.0f;
        this.f5765j = f4.f.f5370k;
        this.f5766k = f4.e.f5368k;
        this.f5767l = true;
        this.f5769o = -1;
        J2.a aVar2 = new J2.a(4, this);
        B2.d dVar2 = new B2.d(3, this);
        this.f5770p = Build.VERSION.SDK_INT >= 26 ? new a(this, aVar2, dVar2, 1) : new a(this, aVar2, dVar2, 0);
    }

    public static void j(g gVar, float f3, float f5) {
        gVar.W(Math.min(1.0f, 1.0f - f5) * f3, Math.min(1.0f, f5 + 1.0f) * f3);
    }

    public final void a(g gVar) {
        j(gVar, this.g, this.f5763h);
        gVar.h(this.f5765j == f4.f.f5371l);
        gVar.a();
    }

    public final g b() {
        int iOrdinal = this.f5766k.ordinal();
        if (iOrdinal == 0) {
            return new p017d2.j(this);
        }
        if (iOrdinal == 1) {
            return new k(this, this.d);
        }
        throw new Q1.a();
    }

    public final void c(String str) {
        K3.i.e(str, "message");
        this.f5758a.getClass();
        this.f5759b.k0("audio.onLog", r.n(new p097w3.c("value", str)));
    }

    public final void d() {
        g gVar;
        if (this.n) {
            this.n = false;
            if (!this.f5768m || (gVar = this.f5761e) == null) {
                return;
            }
            gVar.pause();
        }
    }

    public final void e() {
        g gVar;
        this.f5770p.O();
        if (this.f5767l) {
            return;
        }
        if (this.n && (gVar = this.f5761e) != null) {
            gVar.stop();
        }
        i(null);
        this.f5761e = null;
    }

    public final void f() {
        p000a.a aVar = this.f5770p;
        if (!K3.i.a(aVar.J(), aVar.M().f5760c)) {
            aVar.Y(aVar.M().f5760c);
            aVar.h0();
        }
        if (aVar.P()) {
            aVar.X();
        } else {
            aVar.K().invoke();
        }
    }

    public final void g(f4.e eVar) {
        Object objE;
        if (this.f5766k != eVar) {
            this.f5766k = eVar;
            g gVar = this.f5761e;
            if (gVar != null) {
                try {
                    Integer numX = gVar.X();
                    if (numX == null) {
                        objE = numX;
                    } else {
                        int iIntValue = numX.intValue();
                        objE = numX;
                        if (iIntValue == 0) {
                            objE = null;
                        }
                    }
                } catch (Throwable th) {
                    objE = p095w1.g.e(th);
                }
                Integer num = (Integer) (objE instanceof p097w3.d ? null : objE);
                this.f5769o = num != null ? num.intValue() : -1;
                h(false);
                gVar.release();
            }
            g gVarB = b();
            this.f5761e = gVarB;
            h4.c cVar = this.f5762f;
            if (cVar != null) {
                gVarB.C(cVar);
                a(gVarB);
            }
        }
    }

    public final void h(boolean z4) {
        if (this.f5768m != z4) {
            this.f5768m = z4;
            this.f5758a.getClass();
            f4.d.c(this, z4);
        }
    }

    public final void i(h4.c cVar) {
        if (K3.i.a(this.f5762f, cVar)) {
            this.f5758a.getClass();
            f4.d.c(this, true);
            return;
        }
        if (cVar != null) {
            g gVarB = this.f5761e;
            if (this.f5767l || gVarB == null) {
                gVarB = b();
                this.f5761e = gVarB;
                this.f5767l = false;
            } else if (this.f5768m) {
                gVarB.reset();
                h(false);
            }
            gVarB.C(cVar);
            a(gVarB);
        } else {
            this.f5767l = true;
            h(false);
            this.n = false;
            g gVar = this.f5761e;
            if (gVar != null) {
                gVar.release();
            }
        }
        this.f5762f = cVar;
    }

    public final void k() {
        g gVar;
        this.f5770p.O();
        if (this.f5767l) {
            return;
        }
        if (this.f5765j == f4.f.f5370k) {
            e();
            return;
        }
        d();
        if (this.f5768m) {
            g gVar2 = this.f5761e;
            int i4 = 0;
            if (gVar2 == null || !gVar2.N()) {
                if (this.f5768m && ((gVar = this.f5761e) == null || !gVar.N())) {
                    g gVar3 = this.f5761e;
                    if (gVar3 != null) {
                        gVar3.Q(0);
                    }
                    i4 = -1;
                }
                this.f5769o = i4;
                return;
            }
            g gVar4 = this.f5761e;
            if (gVar4 != null) {
                gVar4.stop();
            }
            h(false);
            g gVar5 = this.f5761e;
            if (gVar5 != null) {
                gVar5.a();
            }
        }
    }

    public final void l(f4.a aVar) {
        if (this.f5760c.equals(aVar)) {
            return;
        }
        if (this.f5760c.f5358e != 0 && aVar.f5358e == 0) {
            this.f5770p.O();
        }
        this.f5760c = f4.a.b(aVar);
        f4.d dVar = this.f5758a;
        dVar.a().setMode(this.f5760c.f5359f);
        dVar.a().setSpeakerphoneOn(this.f5760c.f5355a);
        g gVar = this.f5761e;
        if (gVar != null) {
            gVar.stop();
            h(false);
            gVar.v(this.f5760c);
            h4.c cVar = this.f5762f;
            if (cVar != null) {
                gVar.C(cVar);
                a(gVar);
            }
        }
    }
}
