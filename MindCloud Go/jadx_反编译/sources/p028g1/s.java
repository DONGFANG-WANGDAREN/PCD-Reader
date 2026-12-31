package p028g1;

import U.C0090o;
import U.C0091p;
import U.G;
import U.H;
import X.r;
import java.util.Collections;
import p000a.a;
import p104z0.AbstractC0392b;
import p104z0.C0391a;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class s implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X.s f5580c;
    public final r d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F f5581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5582f;
    public C0091p g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5587l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5588m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5589o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5590p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5591q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f5592r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5593s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f5594t;
    public int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f5595v;

    public s(String str, int i4) {
        this.f5578a = str;
        this.f5579b = i4;
        X.s sVar = new X.s(1024);
        this.f5580c = sVar;
        byte[] bArr = sVar.f2798a;
        this.d = new r(bArr, bArr.length);
        this.f5587l = -9223372036854775807L;
    }

    @Override // p028g1.h
    public final void a() {
        this.f5583h = 0;
        this.f5587l = -9223372036854775807L;
        this.f5588m = false;
    }

    @Override // p028g1.h
    public final void e(X.s sVar) throws H {
        int i4;
        boolean zH;
        this.f5581e.getClass();
        while (sVar.a() > 0) {
            int i5 = this.f5583h;
            if (i5 != 0) {
                if (i5 != 1) {
                    X.s sVar2 = this.f5580c;
                    r rVar = this.d;
                    if (i5 == 2) {
                        int iZ = ((this.f5586k & (-225)) << 8) | sVar.z();
                        this.f5585j = iZ;
                        if (iZ > sVar2.f2798a.length) {
                            sVar2.J(iZ);
                            byte[] bArr = sVar2.f2798a;
                            rVar.getClass();
                            rVar.p(bArr, bArr.length);
                        }
                        this.f5584i = 0;
                        this.f5583h = 3;
                    } else {
                        if (i5 != 3) {
                            throw new IllegalStateException();
                        }
                        int iMin = Math.min(sVar.a(), this.f5585j - this.f5584i);
                        sVar.k(rVar.d, this.f5584i, iMin);
                        int i6 = this.f5584i + iMin;
                        this.f5584i = i6;
                        if (i6 == this.f5585j) {
                            rVar.q(0);
                            if (rVar.h()) {
                                if (this.f5588m) {
                                }
                                this.f5583h = 0;
                            } else {
                                this.f5588m = true;
                                int i7 = rVar.i(1);
                                int i8 = i7 == 1 ? rVar.i(1) : 0;
                                this.n = i8;
                                if (i8 != 0) {
                                    throw H.a(null, null);
                                }
                                if (i7 == 1) {
                                    rVar.i((rVar.i(2) + 1) * 8);
                                }
                                if (!rVar.h()) {
                                    throw H.a(null, null);
                                }
                                this.f5589o = rVar.i(6);
                                int i9 = rVar.i(4);
                                int i10 = rVar.i(3);
                                if (i9 != 0 || i10 != 0) {
                                    throw H.a(null, null);
                                }
                                if (i7 == 0) {
                                    int iG = rVar.g();
                                    int iB = rVar.b();
                                    C0391a c0391aS = AbstractC0392b.s(rVar, true);
                                    this.f5595v = c0391aS.f9290a;
                                    this.f5593s = c0391aS.f9291b;
                                    this.u = c0391aS.f9292c;
                                    int iB2 = iB - rVar.b();
                                    rVar.q(iG);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    rVar.j(bArr2, iB2);
                                    C0090o c0090o = new C0090o();
                                    c0090o.f2220a = this.f5582f;
                                    c0090o.f2229l = G.n("video/mp2t");
                                    c0090o.f2230m = G.n("audio/mp4a-latm");
                                    c0090o.f2227j = this.f5595v;
                                    c0090o.f2211E = this.u;
                                    c0090o.f2212F = this.f5593s;
                                    c0090o.f2232p = Collections.singletonList(bArr2);
                                    c0090o.d = this.f5578a;
                                    c0090o.f2224f = this.f5579b;
                                    C0091p c0091p = new C0091p(c0090o);
                                    if (!c0091p.equals(this.g)) {
                                        this.g = c0091p;
                                        this.f5594t = 1024000000 / ((long) c0091p.f2246G);
                                        this.f5581e.a(c0091p);
                                    }
                                } else {
                                    int i11 = rVar.i((rVar.i(2) + 1) * 8);
                                    int iB3 = rVar.b();
                                    C0391a c0391aS2 = AbstractC0392b.s(rVar, true);
                                    this.f5595v = c0391aS2.f9290a;
                                    this.f5593s = c0391aS2.f9291b;
                                    this.u = c0391aS2.f9292c;
                                    rVar.t(i11 - (iB3 - rVar.b()));
                                }
                                int i12 = rVar.i(3);
                                this.f5590p = i12;
                                if (i12 == 0) {
                                    rVar.t(8);
                                } else if (i12 == 1) {
                                    rVar.t(9);
                                } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                                    rVar.t(6);
                                } else {
                                    if (i12 != 6 && i12 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    rVar.t(1);
                                }
                                boolean zH2 = rVar.h();
                                this.f5591q = zH2;
                                this.f5592r = 0L;
                                if (zH2) {
                                    if (i7 == 1) {
                                        this.f5592r = rVar.i((rVar.i(2) + 1) * 8);
                                    } else {
                                        do {
                                            zH = rVar.h();
                                            this.f5592r = (this.f5592r << 8) + ((long) rVar.i(8));
                                        } while (zH);
                                    }
                                }
                                if (rVar.h()) {
                                    rVar.t(8);
                                }
                            }
                            if (this.n != 0) {
                                throw H.a(null, null);
                            }
                            if (this.f5589o != 0) {
                                throw H.a(null, null);
                            }
                            if (this.f5590p != 0) {
                                throw H.a(null, null);
                            }
                            int i13 = 0;
                            do {
                                i4 = rVar.i(8);
                                i13 += i4;
                            } while (i4 == 255);
                            int iG2 = rVar.g();
                            if ((iG2 & 7) == 0) {
                                sVar2.M(iG2 >> 3);
                            } else {
                                rVar.j(sVar2.f2798a, i13 * 8);
                                sVar2.M(0);
                            }
                            this.f5581e.e(i13, sVar2);
                            a.u(this.f5587l != -9223372036854775807L);
                            this.f5581e.g(this.f5587l, 1, i13, 0, null);
                            this.f5587l += this.f5594t;
                            if (this.f5591q) {
                                rVar.t((int) this.f5592r);
                            }
                            this.f5583h = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iZ2 = sVar.z();
                    if ((iZ2 & 224) == 224) {
                        this.f5586k = iZ2;
                        this.f5583h = 2;
                    } else if (iZ2 != 86) {
                        this.f5583h = 0;
                    }
                }
            } else if (sVar.z() == 86) {
                this.f5583h = 1;
            }
        }
    }

    @Override // p028g1.h
    public final void g(q qVar, E e5) {
        e5.a();
        e5.c();
        this.f5581e = qVar.u(e5.f5410c, 1);
        e5.c();
        this.f5582f = (String) e5.f5411e;
    }

    @Override // p028g1.h
    public final void h(long j4, int i4) {
        this.f5587l = j4;
    }

    @Override // p028g1.h
    public final void f(boolean z4) {
    }
}
