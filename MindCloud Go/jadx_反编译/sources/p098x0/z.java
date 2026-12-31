package p098x0;

import T0.b;
import T0.g;
import T0.h;
import U.C0090o;
import U.C0091p;
import U.G;
import U.e0;
import android.os.SystemClock;
import android.os.Trace;
import io.sentry.android.ndk.a;
import java.util.NoSuchElementException;
import p043k0.k;
import p053n0.n;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f9230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f9231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f9232c = new b();
    public final g d = new g();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f9233e = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f9234f;
    public final u g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9236i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f9237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e0 f9238k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9239l;

    public z(n nVar, t tVar, u uVar) {
        this.f9230a = nVar;
        this.f9231b = tVar;
        this.g = uVar;
        h hVar = new h();
        int iHighestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        hVar.f1856a = 0;
        hVar.f1857b = -1;
        hVar.f1858c = 0;
        hVar.f1859e = new long[iHighestOneBit];
        hVar.d = iHighestOneBit - 1;
        this.f9234f = hVar;
        this.f9235h = -9223372036854775807L;
        this.f9238k = e0.d;
        this.f9236i = -9223372036854775807L;
        this.f9237j = -9223372036854775807L;
    }

    public final void a(long j4, long j5) {
        final n nVar = this.f9230a;
        C0388c c0388c = (C0388c) nVar.f7455l;
        while (true) {
            h hVar = this.f9234f;
            int i4 = hVar.f1858c;
            if (i4 == 0) {
                return;
            }
            if (i4 == 0) {
                throw new NoSuchElementException();
            }
            long j6 = ((long[]) hVar.f1859e)[hVar.f1856a];
            Long l3 = (Long) this.f9233e.f(j6);
            t tVar = this.f9231b;
            if (l3 != null && l3.longValue() != this.f9239l) {
                this.f9239l = l3.longValue();
                tVar.e(2);
            }
            long j7 = this.f9239l;
            t tVar2 = this.f9231b;
            b bVar = this.f9232c;
            int iA = tVar2.a(j6, j4, j5, j7, false, false, bVar);
            if (iA != 5 && iA != 4) {
                this.g.a(j6, bVar.f1838a);
            }
            if (iA == 0 || iA == 1) {
                this.f9236i = j6;
                boolean z4 = iA == 0;
                long jD = hVar.d();
                e0 e0Var = (e0) this.d.f(jD);
                if (e0Var != null && !e0Var.equals(e0.d) && !e0Var.equals(this.f9238k)) {
                    this.f9238k = e0Var;
                    C0090o c0090o = new C0090o();
                    c0090o.f2236t = e0Var.f2180a;
                    c0090o.u = e0Var.f2181b;
                    c0090o.f2230m = G.n("video/raw");
                    nVar.f7454k = new C0091p(c0090o);
                    c0388c.f9103i.execute(new a(23, nVar, e0Var));
                }
                long jNanoTime = z4 ? System.nanoTime() : bVar.f1839b;
                boolean z5 = tVar.f9199e != 3;
                tVar.f9199e = 3;
                tVar.f9205l.getClass();
                tVar.g = X.G.M(SystemClock.elapsedRealtime());
                if (z5 && c0388c.f9100e != null) {
                    final int i5 = 0;
                    c0388c.f9103i.execute(new Runnable() { // from class: x0.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i5) {
                                case 0:
                                    ((C0388c) nVar.f7455l).f9102h.b();
                                    break;
                                default:
                                    ((C0388c) nVar.f7455l).f9102h.c();
                                    break;
                            }
                        }
                    });
                }
                C0091p c0091p = (C0091p) nVar.f7454k;
                c0388c.f9104j.a(jD, jNanoTime, c0091p == null ? new C0091p(new C0090o()) : c0091p, null);
                h hVar2 = (h) c0388c.d.remove();
                hVar2.f9118c.M0(hVar2.f9116a, hVar2.f9117b, jNanoTime);
            } else if (iA == 2 || iA == 3) {
                this.f9236i = j6;
                hVar.d();
                final int i6 = 1;
                c0388c.f9103i.execute(new Runnable() { // from class: x0.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                ((C0388c) nVar.f7455l).f9102h.b();
                                break;
                            default:
                                ((C0388c) nVar.f7455l).f9102h.c();
                                break;
                        }
                    }
                });
                h hVar3 = (h) c0388c.d.remove();
                k kVar = hVar3.f9118c;
                k kVar2 = hVar3.f9116a;
                int i7 = hVar3.f9117b;
                Trace.beginSection("dropVideoBuffer");
                kVar2.l(i7);
                Trace.endSection();
                kVar.R0(0, 1);
            } else {
                if (iA != 4) {
                    if (iA != 5) {
                        throw new IllegalStateException(String.valueOf(iA));
                    }
                    return;
                }
                this.f9236i = j6;
            }
        }
    }
}
