package p028g1;

import A2.j;
import U.C0090o;
import U.G;
import X.AbstractC0126a;
import X.r;
import X.s;
import Y.q;
import java.util.Arrays;
import java.util.Collections;
import p006b0.I;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class m implements h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f5505l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f5506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f5507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f5508c = new boolean[4];
    public final k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I f5509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f5510f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f5511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public F f5512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f5514k;

    public m(B b5) {
        this.f5506a = b5;
        k kVar = new k();
        kVar.f5498e = new byte[128];
        this.d = kVar;
        this.f5514k = -9223372036854775807L;
        this.f5509e = new I(178);
        this.f5507b = new s();
    }

    @Override // p028g1.h
    public final void a() {
        q.a(this.f5508c);
        k kVar = this.d;
        kVar.f5495a = false;
        kVar.f5497c = 0;
        kVar.f5496b = 0;
        l lVar = this.f5510f;
        if (lVar != null) {
            lVar.f5500b = false;
            lVar.f5501c = false;
            lVar.d = false;
            lVar.f5502e = -1;
        }
        I i4 = this.f5509e;
        if (i4 != null) {
            i4.d();
        }
        this.g = 0L;
        this.f5514k = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x0236  */
    @Override // p028g1.h
    public final void e(s sVar) {
        int i4;
        int i5;
        boolean z4;
        int i6;
        int i7;
        float f3;
        this.f5510f.getClass();
        this.f5512i.getClass();
        int i8 = sVar.f2799b;
        int i9 = sVar.f2800c;
        byte[] bArr = sVar.f2798a;
        this.g += (long) sVar.a();
        this.f5512i.e(sVar.a(), sVar);
        while (true) {
            int iB = q.b(bArr, i8, i9, this.f5508c);
            k kVar = this.d;
            I i10 = this.f5509e;
            if (iB == i9) {
                if (!this.f5513j) {
                    kVar.a(bArr, i8, i9);
                }
                this.f5510f.a(bArr, i8, i9);
                if (i10 != null) {
                    i10.a(bArr, i8, i9);
                    return;
                }
                return;
            }
            int i11 = iB + 3;
            byte b5 = sVar.f2798a[i11];
            int i12 = b5 & 255;
            int i13 = iB - i8;
            if (this.f5513j) {
                i4 = i9;
                i5 = i11;
            } else {
                if (i13 > 0) {
                    kVar.a(bArr, i8, iB);
                }
                int i14 = i13 < 0 ? -i13 : 0;
                int i15 = kVar.f5496b;
                if (i15 != 0) {
                    i4 = i9;
                    if (i15 == 1) {
                        i5 = i11;
                        i7 = 0;
                        if (i12 != 181) {
                            AbstractC0126a.s("H263Reader", "Unexpected start code value");
                            kVar.f5495a = false;
                            kVar.f5497c = 0;
                            kVar.f5496b = 0;
                        } else {
                            kVar.f5496b = 2;
                        }
                    } else if (i15 != 2) {
                        i5 = i11;
                        if (i15 != 3) {
                            if (i15 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i12 == 179 || i12 == 181) {
                                kVar.f5497c -= i14;
                                kVar.f5495a = false;
                                F f5 = this.f5512i;
                                int i16 = kVar.d;
                                String str = this.f5511h;
                                str.getClass();
                                byte[] bArrCopyOf = Arrays.copyOf(kVar.f5498e, kVar.f5497c);
                                r rVar = new r(bArrCopyOf, bArrCopyOf.length);
                                rVar.u(i16);
                                rVar.u(4);
                                rVar.s();
                                rVar.t(8);
                                if (rVar.h()) {
                                    rVar.t(4);
                                    rVar.t(3);
                                }
                                int i17 = rVar.i(4);
                                if (i17 == 15) {
                                    int i18 = rVar.i(8);
                                    int i19 = rVar.i(8);
                                    if (i19 == 0) {
                                        AbstractC0126a.s("H263Reader", "Invalid aspect ratio");
                                        f3 = 1.0f;
                                    } else {
                                        f3 = i18 / i19;
                                    }
                                } else if (i17 < 7) {
                                    f3 = f5505l[i17];
                                } else {
                                    AbstractC0126a.s("H263Reader", "Invalid aspect ratio");
                                    f3 = 1.0f;
                                }
                                if (rVar.h()) {
                                    rVar.t(2);
                                    rVar.t(1);
                                    if (rVar.h()) {
                                        rVar.t(15);
                                        rVar.s();
                                        rVar.t(15);
                                        rVar.s();
                                        rVar.t(15);
                                        rVar.s();
                                        rVar.t(3);
                                        rVar.t(11);
                                        rVar.s();
                                        rVar.t(15);
                                        rVar.s();
                                    }
                                }
                                if (rVar.i(2) != 0) {
                                    AbstractC0126a.s("H263Reader", "Unhandled video object layer shape");
                                }
                                rVar.s();
                                int i20 = rVar.i(16);
                                rVar.s();
                                if (rVar.h()) {
                                    if (i20 == 0) {
                                        AbstractC0126a.s("H263Reader", "Invalid vop_increment_time_resolution");
                                    } else {
                                        int i21 = 0;
                                        for (int i22 = i20 - 1; i22 > 0; i22 >>= 1) {
                                            i21++;
                                        }
                                        rVar.t(i21);
                                    }
                                }
                                rVar.s();
                                int i23 = rVar.i(13);
                                rVar.s();
                                int i24 = rVar.i(13);
                                rVar.s();
                                rVar.s();
                                C0090o c0090o = new C0090o();
                                c0090o.f2220a = str;
                                c0090o.f2229l = G.n("video/mp2t");
                                c0090o.f2230m = G.n("video/mp4v-es");
                                c0090o.f2236t = i23;
                                c0090o.u = i24;
                                c0090o.f2239z = f3;
                                c0090o.f2232p = Collections.singletonList(bArrCopyOf);
                                j.p(c0090o, f5);
                                this.f5513j = true;
                            } else {
                                i7 = 0;
                            }
                        } else if ((b5 & 240) != 32) {
                            AbstractC0126a.s("H263Reader", "Unexpected start code value");
                            i7 = 0;
                            kVar.f5495a = false;
                            kVar.f5497c = 0;
                            kVar.f5496b = 0;
                        } else {
                            i7 = 0;
                            kVar.d = kVar.f5497c;
                            kVar.f5496b = 4;
                        }
                    } else {
                        i5 = i11;
                        i7 = 0;
                        if (i12 > 31) {
                            AbstractC0126a.s("H263Reader", "Unexpected start code value");
                            kVar.f5495a = false;
                            kVar.f5497c = 0;
                            kVar.f5496b = 0;
                        } else {
                            kVar.f5496b = 3;
                        }
                    }
                } else {
                    i4 = i9;
                    i5 = i11;
                    i7 = 0;
                    if (i12 == 176) {
                        kVar.f5496b = 1;
                        kVar.f5495a = true;
                    }
                }
                kVar.a(k.f5494f, i7, 3);
            }
            this.f5510f.a(bArr, i8, iB);
            if (i10 == null) {
                z4 = true;
            } else {
                if (i13 > 0) {
                    i10.a(bArr, i8, iB);
                    i6 = 0;
                } else {
                    i6 = -i13;
                }
                if (i10.b(i6)) {
                    int iN = q.n((byte[]) i10.f4016e, i10.d);
                    String str2 = X.G.f2730a;
                    byte[] bArr2 = (byte[]) i10.f4016e;
                    s sVar2 = this.f5507b;
                    sVar2.K(bArr2, iN);
                    this.f5506a.a(this.f5514k, sVar2);
                }
                if (i12 == 178) {
                    z4 = true;
                    if (sVar.f2798a[iB + 2] == 1) {
                        i10.e(i12);
                    }
                } else {
                    z4 = true;
                }
            }
            int i25 = i4 - iB;
            this.f5510f.b(i25, this.g - ((long) i25), this.f5513j);
            l lVar = this.f5510f;
            long j4 = this.f5514k;
            lVar.f5502e = i12;
            lVar.d = false;
            lVar.f5500b = (i12 == 182 || i12 == 179) ? z4 : false;
            lVar.f5501c = i12 == 182 ? z4 : false;
            lVar.f5503f = 0;
            lVar.f5504h = j4;
            i9 = i4;
            i8 = i5;
        }
    }

    @Override // p028g1.h
    public final void f(boolean z4) {
        this.f5510f.getClass();
        if (z4) {
            this.f5510f.b(0, this.g, this.f5513j);
            l lVar = this.f5510f;
            lVar.f5500b = false;
            lVar.f5501c = false;
            lVar.d = false;
            lVar.f5502e = -1;
        }
    }

    @Override // p028g1.h
    public final void g(p104z0.q qVar, E e5) {
        e5.a();
        e5.c();
        this.f5511h = (String) e5.f5411e;
        e5.c();
        F fU = qVar.u(e5.f5410c, 2);
        this.f5512i = fU;
        this.f5510f = new l(fU);
        this.f5506a.b(qVar, e5);
    }

    @Override // p028g1.h
    public final void h(long j4, int i4) {
        this.f5514k = j4;
    }
}
