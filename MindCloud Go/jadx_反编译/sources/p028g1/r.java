package p028g1;

import U.C0082g;
import U.C0090o;
import U.C0091p;
import U.G;
import X.AbstractC0129d;
import X.C0128c;
import X.s;
import Y.j;
import Y.m;
import Y.q;
import java.util.Collections;
import p000a.a;
import p006b0.I;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class r implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f5567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F f5569c;
    public q d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5570e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5576l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f5571f = new boolean[3];
    public final I g = new I(32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I f5572h = new I(33);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final I f5573i = new I(34);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final I f5574j = new I(39);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final I f5575k = new I(40);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f5577m = -9223372036854775807L;
    public final s n = new s();

    public r(B b5) {
        this.f5567a = b5;
    }

    @Override // p028g1.h
    public final void a() {
        this.f5576l = 0L;
        this.f5577m = -9223372036854775807L;
        q.a(this.f5571f);
        this.g.d();
        this.f5572h.d();
        this.f5573i.d();
        this.f5574j.d();
        this.f5575k.d();
        this.f5567a.d.c(0);
        q qVar = this.d;
        if (qVar != null) {
            qVar.f5560f = false;
            qVar.g = false;
            qVar.f5561h = false;
            qVar.f5562i = false;
            qVar.f5563j = false;
        }
    }

    public final void b(int i4, int i5, long j4, long j5) {
        C0128c c0128c = this.f5567a.d;
        q qVar = this.d;
        boolean z4 = this.f5570e;
        if (qVar.f5563j && qVar.g) {
            qVar.f5566m = qVar.f5558c;
            qVar.f5563j = false;
        } else if (qVar.f5561h || qVar.g) {
            if (z4 && qVar.f5562i) {
                qVar.a(i4 + ((int) (j4 - qVar.f5557b)));
            }
            qVar.f5564k = qVar.f5557b;
            qVar.f5565l = qVar.f5559e;
            qVar.f5566m = qVar.f5558c;
            qVar.f5562i = true;
        }
        if (!this.f5570e) {
            I i6 = this.g;
            i6.b(i5);
            I i7 = this.f5572h;
            i7.b(i5);
            I i8 = this.f5573i;
            i8.b(i5);
            if (i6.f4015c && i7.f4015c && i8.f4015c) {
                String str = this.f5568b;
                int i9 = i6.d;
                byte[] bArr = new byte[i7.d + i9 + i8.d];
                System.arraycopy((byte[]) i6.f4016e, 0, bArr, 0, i9);
                System.arraycopy((byte[]) i7.f4016e, 0, bArr, i6.d, i7.d);
                System.arraycopy((byte[]) i8.f4016e, 0, bArr, i6.d + i7.d, i8.d);
                m mVarI = q.i((byte[]) i7.f4016e, 3, i7.d, null);
                j jVar = mVarI.f3044b;
                String strB = jVar != null ? AbstractC0129d.b(jVar.f3032a, jVar.f3033b, jVar.f3034c, jVar.d, jVar.f3035e, jVar.f3036f) : null;
                C0090o c0090o = new C0090o();
                c0090o.f2220a = str;
                c0090o.f2229l = G.n("video/mp2t");
                c0090o.f2230m = G.n("video/hevc");
                c0090o.f2227j = strB;
                c0090o.f2236t = mVarI.f3046e;
                c0090o.u = mVarI.f3047f;
                c0090o.f2237v = mVarI.g;
                c0090o.f2238w = mVarI.f3048h;
                c0090o.f2209C = new C0082g(mVarI.f3051k, mVarI.f3052l, mVarI.f3053m, null, mVarI.f3045c + 8, mVarI.d + 8);
                c0090o.f2239z = mVarI.f3049i;
                c0090o.f2231o = mVarI.f3050j;
                c0090o.f2210D = mVarI.f3043a + 1;
                c0090o.f2232p = Collections.singletonList(bArr);
                C0091p c0091p = new C0091p(c0090o);
                this.f5569c.a(c0091p);
                int i10 = c0091p.f2267p;
                a.u(i10 != -1);
                c0128c.h(i10);
                this.f5570e = true;
            }
        }
        I i11 = this.f5574j;
        boolean zB = i11.b(i5);
        s sVar = this.n;
        if (zB) {
            sVar.K((byte[]) i11.f4016e, q.n((byte[]) i11.f4016e, i11.d));
            sVar.N(5);
            c0128c.a(j5, sVar);
        }
        I i12 = this.f5575k;
        if (i12.b(i5)) {
            sVar.K((byte[]) i12.f4016e, q.n((byte[]) i12.f4016e, i12.d));
            sVar.N(5);
            c0128c.a(j5, sVar);
        }
    }

    public final void c(byte[] bArr, int i4, int i5) {
        q qVar = this.d;
        if (qVar.f5560f) {
            int i6 = qVar.d;
            int i7 = (i4 + 2) - i6;
            if (i7 < i5) {
                qVar.g = (bArr[i7] & 128) != 0;
                qVar.f5560f = false;
            } else {
                qVar.d = (i5 - i4) + i6;
            }
        }
        if (!this.f5570e) {
            this.g.a(bArr, i4, i5);
            this.f5572h.a(bArr, i4, i5);
            this.f5573i.a(bArr, i4, i5);
        }
        this.f5574j.a(bArr, i4, i5);
        this.f5575k.a(bArr, i4, i5);
    }

    public final void d(int i4, int i5, long j4, long j5) {
        q qVar = this.d;
        boolean z4 = this.f5570e;
        qVar.g = false;
        qVar.f5561h = false;
        qVar.f5559e = j5;
        qVar.d = 0;
        qVar.f5557b = j4;
        if (i5 >= 32 && i5 != 40) {
            if (qVar.f5562i && !qVar.f5563j) {
                if (z4) {
                    qVar.a(i4);
                }
                qVar.f5562i = false;
            }
            if ((32 <= i5 && i5 <= 35) || i5 == 39) {
                qVar.f5561h = !qVar.f5563j;
                qVar.f5563j = true;
            }
        }
        boolean z5 = i5 >= 16 && i5 <= 21;
        qVar.f5558c = z5;
        qVar.f5560f = z5 || i5 <= 9;
        if (!this.f5570e) {
            this.g.e(i5);
            this.f5572h.e(i5);
            this.f5573i.e(i5);
        }
        this.f5574j.e(i5);
        this.f5575k.e(i5);
    }

    @Override // p028g1.h
    public final void e(s sVar) {
        int i4;
        this.f5569c.getClass();
        String str = X.G.f2730a;
        while (sVar.a() > 0) {
            int i5 = sVar.f2799b;
            int i6 = sVar.f2800c;
            byte[] bArr = sVar.f2798a;
            this.f5576l += (long) sVar.a();
            this.f5569c.e(sVar.a(), sVar);
            while (i5 < i6) {
                int iB = q.b(bArr, i5, i6, this.f5571f);
                if (iB == i6) {
                    c(bArr, i5, i6);
                    return;
                }
                int i7 = (bArr[iB + 3] & 126) >> 1;
                if (iB <= 0 || bArr[iB - 1] != 0) {
                    i4 = 3;
                } else {
                    iB--;
                    i4 = 4;
                }
                int i8 = iB;
                int i9 = i4;
                int i10 = i8 - i5;
                if (i10 > 0) {
                    c(bArr, i5, i8);
                }
                int i11 = i6 - i8;
                long j4 = this.f5576l - ((long) i11);
                b(i11, i10 < 0 ? -i10 : 0, j4, this.f5577m);
                d(i11, i7, j4, this.f5577m);
                i5 = i8 + i9;
            }
        }
    }

    @Override // p028g1.h
    public final void f(boolean z4) {
        this.f5569c.getClass();
        String str = X.G.f2730a;
        if (z4) {
            this.f5567a.d.c(0);
            b(0, 0, this.f5576l, this.f5577m);
            d(0, 48, this.f5576l, this.f5577m);
        }
    }

    @Override // p028g1.h
    public final void g(p104z0.q qVar, E e5) {
        e5.a();
        e5.c();
        this.f5568b = (String) e5.f5411e;
        e5.c();
        F fU = qVar.u(e5.f5410c, 2);
        this.f5569c = fU;
        this.d = new q(fU);
        this.f5567a.b(qVar, e5);
    }

    @Override // p028g1.h
    public final void h(long j4, int i4) {
        this.f5577m = j4;
    }
}
