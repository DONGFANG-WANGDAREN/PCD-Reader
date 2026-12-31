package p098x0;

import T0.g;
import T0.h;
import U.C0090o;
import U.C0091p;
import U.e0;
import X.B;
import X.t;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import p000a.a;
import p006b0.C0175j;
import p047l1.b;
import p053n0.n;
import p089v.j;

/* JADX INFO: renamed from: x0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0388c implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f9097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f9098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f9099c;
    public final ArrayDeque d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f9100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0091p f9101f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C f9102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Executor f9103i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s f9104j;

    public C0388c(t tVar, u uVar, B b5) {
        this.f9097a = tVar;
        this.f9098b = uVar;
        tVar.f9205l = b5;
        n nVar = new n();
        nVar.f7455l = this;
        this.f9099c = new z(nVar, tVar, uVar);
        this.d = new ArrayDeque();
        this.f9101f = new C0091p(new C0090o());
        this.g = -9223372036854775807L;
        this.f9102h = C.f9093a;
        this.f9103i = new b(1);
        this.f9104j = new C0386a();
    }

    @Override // p098x0.E
    public final boolean a() {
        return true;
    }

    @Override // p098x0.E
    public final boolean b() {
        z zVar = this.f9099c;
        long j4 = zVar.f9237j;
        return j4 != -9223372036854775807L && zVar.f9236i == j4;
    }

    @Override // p098x0.E
    public final void c() {
        this.f9100e = null;
        this.f9097a.g(null);
    }

    @Override // p098x0.E
    public final Surface d() {
        Surface surface = this.f9100e;
        surface.getClass();
        return surface;
    }

    @Override // p098x0.E
    public final void e(boolean z4) {
        if (z4) {
            t tVar = this.f9097a;
            tVar.f9197b.b();
            tVar.f9201h = -9223372036854775807L;
            tVar.f9200f = -9223372036854775807L;
            tVar.f9199e = Math.min(tVar.f9199e, 1);
            tVar.f9202i = -9223372036854775807L;
        }
        this.f9098b.b();
        z zVar = this.f9099c;
        g gVar = zVar.d;
        h hVar = zVar.f9234f;
        hVar.f1856a = 0;
        hVar.f1857b = -1;
        hVar.f1858c = 0;
        zVar.f9235h = -9223372036854775807L;
        zVar.f9236i = -9223372036854775807L;
        zVar.f9237j = -9223372036854775807L;
        g gVar2 = zVar.f9233e;
        if (gVar2.h() > 0) {
            a.i(gVar2.h() > 0);
            while (gVar2.h() > 1) {
                gVar2.e();
            }
            Object objE = gVar2.e();
            objE.getClass();
            zVar.f9239l = ((Long) objE).longValue();
        }
        if (gVar.h() > 0) {
            a.i(gVar.h() > 0);
            while (gVar.h() > 1) {
                gVar.e();
            }
            Object objE2 = gVar.e();
            objE2.getClass();
            gVar.a(0L, (e0) objE2);
        }
        this.d.clear();
    }

    @Override // p098x0.E
    public final void f(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // p098x0.E
    public final void g() {
        this.f9098b.b();
        t tVar = this.f9097a;
        tVar.d = false;
        tVar.f9202i = -9223372036854775807L;
        y yVar = tVar.f9197b;
        yVar.d = false;
        v vVar = yVar.f9216c;
        if (vVar != null) {
            vVar.b();
        }
        yVar.a();
    }

    @Override // p098x0.E
    public final void h(long j4, long j5) throws D {
        try {
            this.f9099c.a(j4, j5);
        } catch (C0175j e5) {
            throw new D(e5, this.f9101f);
        }
    }

    @Override // p098x0.E
    public final void i(s sVar) {
        this.f9104j = sVar;
    }

    @Override // p098x0.E
    public final void j(boolean z4) {
        this.f9097a.c(z4);
    }

    @Override // p098x0.E
    public final boolean k(boolean z4) {
        return this.f9097a.b(z4);
    }

    @Override // p098x0.E
    public final void l(Surface surface, t tVar) {
        this.f9100e = surface;
        this.f9097a.g(surface);
    }

    @Override // p098x0.E
    public final boolean m(C0091p c0091p) {
        return true;
    }

    @Override // p098x0.E
    public final void n() {
        this.f9098b.b();
        this.f9097a.d();
    }

    @Override // p098x0.E
    public final void o(g gVar) {
        this.f9102h = gVar;
        this.f9103i = p105z2.a.f9433k;
    }

    @Override // p098x0.E
    public final void p() {
        throw new UnsupportedOperationException();
    }

    @Override // p098x0.E
    public final boolean q(long j4, h hVar) {
        this.d.add(hVar);
        z zVar = this.f9099c;
        h hVar2 = zVar.f9234f;
        int i4 = hVar2.f1858c;
        long[] jArr = (long[]) hVar2.f1859e;
        if (i4 == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                throw new IllegalStateException();
            }
            long[] jArr2 = new long[length];
            int length2 = jArr.length;
            int i5 = hVar2.f1856a;
            int i6 = length2 - i5;
            System.arraycopy(jArr, i5, jArr2, 0, i6);
            System.arraycopy((long[]) hVar2.f1859e, 0, jArr2, i6, i5);
            hVar2.f1856a = 0;
            hVar2.f1857b = hVar2.f1858c - 1;
            hVar2.f1859e = jArr2;
            hVar2.d = length - 1;
        }
        int i7 = (hVar2.f1857b + 1) & hVar2.d;
        hVar2.f1857b = i7;
        ((long[]) hVar2.f1859e)[i7] = j4;
        hVar2.f1858c++;
        zVar.f9235h = j4;
        zVar.f9237j = -9223372036854775807L;
        this.f9103i.execute(new j(1, this));
        return true;
    }

    @Override // p098x0.E
    public final void r(long j4) {
        throw new UnsupportedOperationException();
    }

    @Override // p098x0.E
    public final void s(C0091p c0091p, long j4, int i4, List list) {
        a.u(list.isEmpty());
        int i5 = c0091p.u;
        int i6 = c0091p.f2272v;
        C0091p c0091p2 = this.f9101f;
        int i7 = c0091p2.u;
        z zVar = this.f9099c;
        if (i5 != i7 || i6 != c0091p2.f2272v) {
            g gVar = zVar.d;
            long j5 = zVar.f9235h;
            gVar.a(j5 == -9223372036854775807L ? 0L : j5 + 1, new e0(i5, i6));
        }
        float f3 = c0091p.y;
        if (f3 != this.f9101f.y) {
            this.f9097a.f(f3);
        }
        this.f9101f = c0091p;
        if (j4 != this.g) {
            if (zVar.f9234f.f1858c == 0) {
                zVar.f9231b.e(i4);
                zVar.f9239l = j4;
            } else {
                g gVar2 = zVar.f9233e;
                long j6 = zVar.f9235h;
                gVar2.a(j6 == -9223372036854775807L ? -4611686018427387904L : j6 + 1, Long.valueOf(j4));
            }
            this.g = j4;
        }
    }

    @Override // p098x0.E
    public final void t() {
        z zVar = this.f9099c;
        if (zVar.f9235h == -9223372036854775807L) {
            zVar.f9235h = Long.MIN_VALUE;
            zVar.f9236i = Long.MIN_VALUE;
        }
        zVar.f9237j = zVar.f9235h;
    }

    @Override // p098x0.E
    public final void u() {
        t tVar = this.f9097a;
        if (tVar.f9199e == 0) {
            tVar.f9199e = 1;
        }
    }

    @Override // p098x0.E
    public final void v(int i4) {
        y yVar = this.f9097a.f9197b;
        if (yVar.f9221j == i4) {
            return;
        }
        yVar.f9221j = i4;
        yVar.d(true);
    }

    @Override // p098x0.E
    public final void w(float f3) {
        this.f9097a.h(f3);
    }

    @Override // p098x0.E
    public final void release() {
    }
}
