package p098x0;

import T0.g;
import U.C0082g;
import U.C0090o;
import U.C0091p;
import X.AbstractC0126a;
import X.B;
import X.C0134i;
import X.D;
import X.G;
import X.t;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import p000a.a;
import p043k0.k;
import p089v.j;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class n implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f9175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0091p f9176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9177c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Executor f9179f;
    public final /* synthetic */ r g;

    public n(r rVar, Context context) {
        this.g = rVar;
        G.I(context);
        p091v2.G g = I.f8912l;
        this.f9175a = a0.f8942o;
        this.d = -9223372036854775807L;
        this.f9179f = r.f9181r;
    }

    @Override // p098x0.E
    public final boolean a() {
        return false;
    }

    @Override // p098x0.E
    public final boolean b() {
        return false;
    }

    @Override // p098x0.E
    public final void c() {
        int i4 = t.f2801c.f2802a;
        this.g.f9191l = null;
    }

    @Override // p098x0.E
    public final Surface d() {
        a.u(false);
        throw null;
    }

    @Override // p098x0.E
    public final void e(boolean z4) {
        this.d = -9223372036854775807L;
        r rVar = this.g;
        C0388c c0388c = rVar.f9185e;
        if (rVar.n == 1) {
            rVar.f9192m++;
            c0388c.e(z4);
            while (rVar.f9189j.h() > 1) {
                rVar.f9189j.e();
            }
            if (rVar.f9189j.h() == 1) {
                ((q) rVar.f9189j.e()).getClass();
                throw null;
            }
            rVar.f9193o = -9223372036854775807L;
            if (z4) {
                rVar.f9194p = false;
            }
            D d = rVar.f9190k;
            d.getClass();
            d.c(new j(2, rVar));
        }
    }

    @Override // p098x0.E
    public final void f(List list) {
        if (this.f9175a.equals(list)) {
            return;
        }
        this.f9175a = I.j(list);
        C0091p c0091p = this.f9176b;
        if (c0091p == null) {
            return;
        }
        C0090o c0090oA = c0091p.a();
        C0082g c0082g = c0091p.f2243D;
        if (c0082g == null || !c0082g.d()) {
            c0082g = C0082g.f2187h;
        }
        c0090oA.f2209C = c0082g;
        c0090oA.a();
        throw null;
    }

    @Override // p098x0.E
    public final void g() {
        r rVar = this.g;
        if (rVar.d) {
            rVar.f9185e.g();
        }
    }

    @Override // p098x0.E
    public final void h(long j4, long j5) throws D {
        this.g.f9185e.h(j4 + this.f9177c, j5);
    }

    @Override // p098x0.E
    public final void i(s sVar) {
        this.g.f9185e.f9104j = sVar;
    }

    @Override // p098x0.E
    public final void j(boolean z4) {
        r rVar = this.g;
        if (rVar.d) {
            rVar.f9185e.j(z4);
        }
    }

    @Override // p098x0.E
    public final boolean k(boolean z4) {
        return this.g.f9185e.f9097a.b(false);
    }

    @Override // p098x0.E
    public final void l(Surface surface, t tVar) {
        r rVar = this.g;
        Pair pair = rVar.f9191l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((t) rVar.f9191l.second).equals(tVar)) {
            return;
        }
        rVar.f9191l = Pair.create(surface, tVar);
        int i4 = tVar.f2802a;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042 A[Catch: i -> 0x003d, TryCatch #0 {i -> 0x003d, blocks: (B:14:0x002b, B:17:0x0033, B:20:0x003a, B:25:0x0042, B:27:0x0046, B:34:0x0059, B:37:0x0060, B:42:0x0082, B:32:0x0051), top: B:47:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:31:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0051 A[Catch: i -> 0x003d, TryCatch #0 {i -> 0x003d, blocks: (B:14:0x002b, B:17:0x0033, B:20:0x003a, B:25:0x0042, B:27:0x0046, B:34:0x0059, B:37:0x0060, B:42:0x0082, B:32:0x0051), top: B:47:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082 A[Catch: i -> 0x003d, TRY_LEAVE, TryCatch #0 {i -> 0x003d, blocks: (B:14:0x002b, B:17:0x0033, B:20:0x003a, B:25:0x0042, B:27:0x0046, B:34:0x0059, B:37:0x0060, B:42:0x0082, B:32:0x0051), top: B:47:0x002b }] */
    @Override // p098x0.E
    public final boolean m(C0091p c0091p) throws D {
        boolean zL = true;
        a.u(!false);
        r rVar = this.g;
        a.u(rVar.n == 0);
        C0082g c0082g = c0091p.f2243D;
        if (c0082g == null || !c0082g.d()) {
            c0082g = C0082g.f2187h;
        }
        int i4 = c0082g.f2190c;
        if (i4 == 7) {
            try {
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 34 || i5 < 33 || !AbstractC0126a.l("EGL_EXT_gl_colorspace_bt2020_pq")) {
                    if (i4 == 6) {
                        if (Build.VERSION.SDK_INT >= 33 || !AbstractC0126a.l("EGL_EXT_gl_colorspace_bt2020_pq")) {
                            zL = false;
                        }
                    } else if (i4 == 7) {
                        zL = AbstractC0126a.l("EGL_EXT_gl_colorspace_bt2020_hlg");
                    }
                    if (zL && Build.VERSION.SDK_INT >= 29) {
                        Locale locale = Locale.US;
                        AbstractC0126a.s("PlaybackVidGraphWrapper", "Color transfer " + i4 + " is not supported. Falling back to OpenGl tone mapping.");
                        C0082g c0082g2 = C0082g.f2187h;
                    } else if (i4 != 2 || i4 == 10) {
                        C0082g c0082g3 = C0082g.f2187h;
                    }
                }
            } catch (C0134i e5) {
                throw new D(e5, c0091p);
            }
        } else {
            if (i4 == 6) {
                if (Build.VERSION.SDK_INT >= 33) {
                    zL = false;
                } else {
                    zL = false;
                }
            } else if (i4 == 7) {
                zL = AbstractC0126a.l("EGL_EXT_gl_colorspace_bt2020_hlg");
            }
            if (zL) {
                if (i4 != 2) {
                    C0082g c0082g4 = C0082g.f2187h;
                } else {
                    C0082g c0082g5 = C0082g.f2187h;
                }
            } else if (i4 != 2) {
                C0082g c0082g6 = C0082g.f2187h;
            } else {
                C0082g c0082g7 = C0082g.f2187h;
            }
        }
        B b5 = rVar.f9186f;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        rVar.f9190k = b5.a(looperMyLooper, null);
        rVar.f9183b.a();
        throw null;
    }

    @Override // p098x0.E
    public final void n() {
        r rVar = this.g;
        if (rVar.d) {
            rVar.f9185e.n();
        }
    }

    @Override // p098x0.E
    public final void o(g gVar) {
        this.f9179f = p105z2.a.f9433k;
    }

    @Override // p098x0.E
    public final boolean q(long j4, h hVar) {
        int i4;
        a.u(false);
        long j5 = j4 + this.f9177c;
        r rVar = this.g;
        u uVar = rVar.f9188i;
        long j6 = uVar.f9207a;
        long j7 = j6 == -9223372036854775807L ? -9223372036854775807L : (long) (((j5 - j6) * uVar.f9209c) + uVar.f9208b);
        if (j7 != -9223372036854775807L) {
            long j8 = rVar.f9187h;
            if (j8 != -9223372036854775807L && j7 < j8 && (i4 = this.f9178e) < 2) {
                this.f9178e = i4 + 1;
                k kVar = hVar.f9118c;
                k kVar2 = hVar.f9116a;
                int i5 = hVar.f9117b;
                Trace.beginSection("dropVideoBuffer");
                kVar2.l(i5);
                Trace.endSection();
                kVar.R0(0, 1);
                return true;
            }
        }
        int i6 = rVar.f9195q;
        if (i6 == -1 || i6 != 0) {
            return false;
        }
        throw null;
    }

    @Override // p098x0.E
    public final void r(long j4) {
        this.f9177c = j4;
    }

    @Override // p098x0.E
    public final void release() {
        r rVar = this.g;
        if (rVar.n == 2) {
            return;
        }
        D d = rVar.f9190k;
        if (d != null) {
            d.f2726a.removeCallbacksAndMessages(null);
        }
        rVar.f9191l = null;
        rVar.n = 2;
    }

    @Override // p098x0.E
    public final void s(C0091p c0091p, long j4, int i4, List list) {
        a.u(false);
        this.f9175a = I.j(list);
        this.f9176b = c0091p;
        this.g.f9194p = false;
        C0090o c0090oA = c0091p.a();
        C0082g c0082g = c0091p.f2243D;
        if (c0082g == null || !c0082g.d()) {
            c0082g = C0082g.f2187h;
        }
        c0090oA.f2209C = c0082g;
        c0090oA.a();
        throw null;
    }

    @Override // p098x0.E
    public final void t() {
        long j4 = this.d;
        r rVar = this.g;
        if (rVar.f9193o >= j4) {
            rVar.f9185e.t();
            rVar.f9194p = true;
        }
    }

    @Override // p098x0.E
    public final void u() {
        r rVar = this.g;
        if (rVar.f9189j.h() == 0) {
            rVar.f9185e.u();
            return;
        }
        g gVar = new g();
        if (rVar.f9189j.h() <= 0) {
            rVar.f9189j = gVar;
        } else {
            ((q) rVar.f9189j.e()).getClass();
            throw null;
        }
    }

    @Override // p098x0.E
    public final void v(int i4) {
        this.g.f9185e.v(i4);
    }

    @Override // p098x0.E
    public final void w(float f3) {
        r rVar = this.g;
        rVar.f9188i.c(f3);
        rVar.f9185e.w(f3);
    }

    @Override // p098x0.E
    public final void p() {
    }
}
