package G0;

import A2.j;
import H0.c;
import T0.s;
import U.C0090o;
import U.C0093s;
import U.G;
import U.H;
import p104z0.F;
import p104z0.l;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f438c;
    public c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s f439e;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f442i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X.s f436a = new X.s(16);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f443j = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f440f = 0;

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        if (j4 != 0) {
            if (this.f440f == 3) {
                s sVar = this.f439e;
                sVar.getClass();
                sVar.a(j4, j5);
                return;
            }
            return;
        }
        this.f440f = 0;
        this.f442i = 0;
        this.f443j = -1L;
        if (this.f439e != null) {
            this.f439e = null;
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        return d4.a.S((l) pVar, true);
    }

    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        while (true) {
            int i4 = this.f440f;
            if (i4 == 0) {
                int i5 = this.f442i;
                X.s sVar = this.f436a;
                if (i5 == 0) {
                    if (!pVar.h(sVar.f2798a, 0, 8, true)) {
                        q qVar = this.f437b;
                        qVar.getClass();
                        qVar.f();
                        this.f437b.o(new B0.b(-9223372036854775807L));
                        this.f440f = 4;
                        return -1;
                    }
                    this.f442i = 8;
                    sVar.M(0);
                    this.f441h = sVar.B();
                    this.g = sVar.m();
                }
                if (this.f441h == 1) {
                    pVar.readFully(sVar.f2798a, 8, 8);
                    this.f442i += 8;
                    this.f441h = sVar.F();
                }
                if (this.g == 1836086884) {
                    long position = pVar.getPosition();
                    this.f443j = position;
                    long j4 = this.f442i;
                    I0.b bVar = new I0.b(0L, position - j4, -9223372036854775807L, position, this.f441h - j4);
                    q qVar2 = this.f437b;
                    qVar2.getClass();
                    F fU = qVar2.u(1024, 4);
                    C0090o c0090o = new C0090o();
                    c0090o.f2229l = G.n("image/heic");
                    c0090o.f2228k = new U.F(bVar);
                    j.p(c0090o, fU);
                    this.f440f = 2;
                } else {
                    this.f440f = 1;
                }
            } else if (i4 == 1) {
                pVar.q((int) (this.f441h - ((long) this.f442i)));
                this.f442i = 0;
                this.f440f = 0;
            } else {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 == 4) {
                            return -1;
                        }
                        throw new IllegalStateException();
                    }
                    if (this.d == null || pVar != this.f438c) {
                        this.f438c = pVar;
                        this.d = new c(pVar, this.f443j);
                    }
                    s sVar2 = this.f439e;
                    sVar2.getClass();
                    int iD = sVar2.d(this.d, c0093s);
                    if (iD == 1) {
                        c0093s.f2278a += this.f443j;
                    }
                    return iD;
                }
                if (this.f439e == null) {
                    this.f439e = new s(W0.j.f2583a, 8);
                }
                c cVar = new c(pVar, this.f443j);
                this.d = cVar;
                if (this.f439e.c(cVar)) {
                    s sVar3 = this.f439e;
                    long j5 = this.f443j;
                    q qVar3 = this.f437b;
                    qVar3.getClass();
                    sVar3.e(new c(j5, qVar3, 5));
                    this.f440f = 3;
                } else {
                    q qVar4 = this.f437b;
                    qVar4.getClass();
                    qVar4.f();
                    this.f437b.o(new B0.b(-9223372036854775807L));
                    this.f440f = 4;
                }
            }
        }
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f437b = qVar;
    }

    @Override // p104z0.o
    public final void release() {
        s sVar = this.f439e;
        if (sVar != null) {
            sVar.getClass();
            this.f439e = null;
        }
    }
}
