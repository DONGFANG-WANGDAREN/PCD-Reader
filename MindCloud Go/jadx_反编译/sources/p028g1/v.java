package p028g1;

import A2.j;
import X.AbstractC0126a;
import X.E;
import X.r;
import X.s;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class v implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f5624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f5625b = new r(new byte[10], 10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5626c = 0;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E f5627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5628f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5631j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5632k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5633l;

    public v(h hVar) {
        this.f5624a = hVar;
    }

    @Override // p028g1.F
    public final void a() {
        this.f5626c = 0;
        this.d = 0;
        this.f5629h = false;
        this.f5624a.a();
    }

    @Override // p028g1.F
    public final void b(E e5, q qVar, E e6) {
        this.f5627e = e5;
        this.f5624a.g(qVar, e6);
    }

    @Override // p028g1.F
    public final void c(int i4, s sVar) {
        this.f5627e.getClass();
        int i5 = i4 & 1;
        int i6 = -1;
        int i7 = 2;
        h hVar = this.f5624a;
        if (i5 != 0) {
            int i8 = this.f5626c;
            if (i8 != 0 && i8 != 1) {
                if (i8 == 2) {
                    AbstractC0126a.s("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i8 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f5631j != -1) {
                        AbstractC0126a.s("PesReader", "Unexpected start indicator: expected " + this.f5631j + " more bytes");
                    }
                    hVar.f(sVar.f2800c == 0);
                }
            }
            this.f5626c = 1;
            this.d = 0;
        }
        int i9 = i4;
        while (sVar.a() > 0) {
            int i10 = this.f5626c;
            if (i10 != 0) {
                r rVar = this.f5625b;
                if (i10 != 1) {
                    if (i10 == i7) {
                        if (d(sVar, rVar.d, Math.min(10, this.f5630i)) && d(sVar, null, this.f5630i)) {
                            rVar.q(0);
                            this.f5633l = -9223372036854775807L;
                            if (this.f5628f) {
                                rVar.t(4);
                                long jI = ((long) rVar.i(3)) << 30;
                                rVar.t(1);
                                long jI2 = ((long) (rVar.i(15) << 15)) | jI;
                                rVar.t(1);
                                long jI3 = jI2 | ((long) rVar.i(15));
                                rVar.t(1);
                                if (!this.f5629h && this.g) {
                                    rVar.t(4);
                                    long jI4 = ((long) rVar.i(3)) << 30;
                                    rVar.t(1);
                                    long jI5 = jI4 | ((long) (rVar.i(15) << 15));
                                    rVar.t(1);
                                    long jI6 = jI5 | ((long) rVar.i(15));
                                    rVar.t(1);
                                    this.f5627e.b(jI6);
                                    this.f5629h = true;
                                }
                                this.f5633l = this.f5627e.b(jI3);
                            }
                            i9 |= this.f5632k ? 4 : 0;
                            hVar.h(this.f5633l, i9);
                            this.f5626c = 3;
                            this.d = 0;
                        }
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException();
                        }
                        int iA = sVar.a();
                        int i11 = this.f5631j;
                        int i12 = i11 == i6 ? 0 : iA - i11;
                        if (i12 > 0) {
                            iA -= i12;
                            sVar.L(sVar.f2799b + iA);
                        }
                        hVar.e(sVar);
                        int i13 = this.f5631j;
                        if (i13 != i6) {
                            int i14 = i13 - iA;
                            this.f5631j = i14;
                            if (i14 == 0) {
                                hVar.f(false);
                                this.f5626c = 1;
                                this.d = 0;
                            }
                        }
                    }
                } else if (d(sVar, rVar.d, 9)) {
                    this.f5626c = e() ? 2 : 0;
                    this.d = 0;
                }
            } else {
                sVar.N(sVar.a());
            }
            i6 = -1;
            i7 = 2;
        }
    }

    public final boolean d(s sVar, byte[] bArr, int i4) {
        int iMin = Math.min(sVar.a(), i4 - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            sVar.N(iMin);
        } else {
            sVar.k(bArr, this.d, iMin);
        }
        int i5 = this.d + iMin;
        this.d = i5;
        return i5 == i4;
    }

    public final boolean e() {
        r rVar = this.f5625b;
        rVar.q(0);
        int i4 = rVar.i(24);
        if (i4 != 1) {
            j.s("Unexpected start code prefix: ", i4, "PesReader");
            this.f5631j = -1;
            return false;
        }
        rVar.t(8);
        int i5 = rVar.i(16);
        rVar.t(5);
        this.f5632k = rVar.h();
        rVar.t(2);
        this.f5628f = rVar.h();
        this.g = rVar.h();
        rVar.t(6);
        int i6 = rVar.i(8);
        this.f5630i = i6;
        if (i5 == 0) {
            this.f5631j = -1;
        } else {
            int i7 = (i5 - 3) - i6;
            this.f5631j = i7;
            if (i7 < 0) {
                AbstractC0126a.s("PesReader", "Found negative packet payload size: " + this.f5631j);
                this.f5631j = -1;
            }
        }
        return true;
    }
}
