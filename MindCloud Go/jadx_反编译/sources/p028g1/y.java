package p028g1;

import B0.b;
import E0.c;
import U.C0093s;
import X.E;
import X.r;
import X.s;
import android.util.SparseArray;
import io.sentry.SentryOptions;
import p017d2.j;
import p054n1.k;
import p104z0.l;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class y implements o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5650f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f5652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q f5653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5654k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f5646a = new E(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f5648c = new s(4096);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f5647b = new SparseArray();
    public final w d = new w(0);

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        long j6;
        SparseArray sparseArray = this.f5647b;
        E e5 = this.f5646a;
        synchronized (e5) {
            j6 = e5.f2728b;
        }
        boolean z4 = j6 == -9223372036854775807L;
        if (!z4) {
            long jD = e5.d();
            z4 = (jD == -9223372036854775807L || jD == 0 || jD == j5) ? false : true;
        }
        if (z4) {
            e5.f(j5);
        }
        c cVar = this.f5652i;
        if (cVar != null) {
            cVar.d(j5);
        }
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            x xVar = (x) sparseArray.valueAt(i4);
            xVar.f5645f = false;
            xVar.f5641a.a();
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        byte[] bArr = new byte[14];
        l lVar = (l) pVar;
        lVar.y(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            lVar.a(bArr[13] & 7, false);
            lVar.y(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) {
        long j4;
        h jVar;
        long j5;
        this.f5653j.getClass();
        long length = pVar.getLength();
        long j6 = -9223372036854775807L;
        w wVar = this.d;
        if (length != -1 && !wVar.d) {
            E e5 = wVar.f5635b;
            s sVar = wVar.f5636c;
            if (!wVar.f5638f) {
                long length2 = pVar.getLength();
                int iMin = (int) Math.min(20000L, length2);
                long j7 = length2 - ((long) iMin);
                if (pVar.getPosition() != j7) {
                    c0093s.f2278a = j7;
                    return 1;
                }
                sVar.J(iMin);
                pVar.p();
                pVar.D(sVar.f2798a, 0, iMin);
                int i4 = sVar.f2799b;
                for (int i5 = sVar.f2800c - 4; i5 >= i4; i5--) {
                    if (w.b(sVar.f2798a, i5) == 442) {
                        sVar.M(i5 + 4);
                        long jC = w.c(sVar);
                        if (jC != -9223372036854775807L) {
                            j6 = jC;
                            break;
                        }
                    }
                }
                wVar.f5639h = j6;
                wVar.f5638f = true;
                return 0;
            }
            if (wVar.f5639h == -9223372036854775807L) {
                wVar.a(pVar);
                return 0;
            }
            if (wVar.f5637e) {
                long j8 = wVar.g;
                if (j8 == -9223372036854775807L) {
                    wVar.a(pVar);
                    return 0;
                }
                wVar.f5640i = e5.c(wVar.f5639h) - e5.b(j8);
                wVar.a(pVar);
                return 0;
            }
            int iMin2 = (int) Math.min(20000L, pVar.getLength());
            long j9 = 0;
            if (pVar.getPosition() != j9) {
                c0093s.f2278a = j9;
                return 1;
            }
            sVar.J(iMin2);
            pVar.p();
            pVar.D(sVar.f2798a, 0, iMin2);
            int i6 = sVar.f2800c;
            for (int i7 = sVar.f2799b; i7 < i6 - 3; i7++) {
                if (w.b(sVar.f2798a, i7) == 442) {
                    sVar.M(i7 + 4);
                    long jC2 = w.c(sVar);
                    if (jC2 != -9223372036854775807L) {
                        j5 = jC2;
                        wVar.g = j5;
                        wVar.f5637e = true;
                        return 0;
                    }
                }
            }
            j5 = -9223372036854775807L;
            wVar.g = j5;
            wVar.f5637e = true;
            return 0;
        }
        if (!this.f5654k) {
            this.f5654k = true;
            long j10 = wVar.f5640i;
            if (j10 != -9223372036854775807L) {
                c cVar = new c(new k(), new j(wVar.f5635b), j10, j10 + 1, 0L, length, 188L, 1000);
                this.f5652i = cVar;
                this.f5653j.o(cVar.f330a);
            } else {
                this.f5653j.o(new b(j10));
            }
        }
        c cVar2 = this.f5652i;
        if (cVar2 != null && cVar2.f332c != null) {
            return cVar2.b(pVar, c0093s);
        }
        pVar.p();
        long jB = length != -1 ? length - pVar.B() : -1L;
        if (jB != -1 && jB < 4) {
            return -1;
        }
        s sVar2 = this.f5648c;
        if (!pVar.y(sVar2.f2798a, 0, 4, true)) {
            return -1;
        }
        sVar2.M(0);
        int iM = sVar2.m();
        if (iM == 441) {
            return -1;
        }
        if (iM == 442) {
            pVar.D(sVar2.f2798a, 0, 10);
            sVar2.M(9);
            pVar.q((sVar2.z() & 7) + 14);
            return 0;
        }
        if (iM == 443) {
            pVar.D(sVar2.f2798a, 0, 2);
            sVar2.M(0);
            pVar.q(sVar2.G() + 6);
            return 0;
        }
        if (((iM & (-256)) >> 8) != 1) {
            pVar.q(1);
            return 0;
        }
        int i8 = iM & 255;
        SparseArray sparseArray = this.f5647b;
        x xVar = (x) sparseArray.get(i8);
        if (!this.f5649e) {
            if (xVar == null) {
                if (i8 == 189) {
                    jVar = new C0209b("video/mp2p");
                    this.f5650f = true;
                    this.f5651h = pVar.getPosition();
                } else if ((iM & 224) == 192) {
                    jVar = new t(null, 0, "video/mp2p");
                    this.f5650f = true;
                    this.f5651h = pVar.getPosition();
                } else if ((iM & 240) == 224) {
                    jVar = new j(null, "video/mp2p");
                    this.g = true;
                    this.f5651h = pVar.getPosition();
                } else {
                    jVar = null;
                }
                if (jVar != null) {
                    jVar.g(this.f5653j, new E(i8, 256));
                    xVar = new x(jVar, this.f5646a);
                    sparseArray.put(i8, xVar);
                }
            }
            if (pVar.getPosition() > ((this.f5650f && this.g) ? this.f5651h + 8192 : SentryOptions.MAX_EVENT_SIZE_BYTES)) {
                this.f5649e = true;
                this.f5653j.f();
            }
        }
        pVar.D(sVar2.f2798a, 0, 2);
        sVar2.M(0);
        int iG = sVar2.G() + 6;
        if (xVar == null) {
            pVar.q(iG);
            return 0;
        }
        sVar2.J(iG);
        pVar.readFully(sVar2.f2798a, 0, iG);
        sVar2.M(6);
        h hVar = xVar.f5641a;
        r rVar = xVar.f5643c;
        sVar2.k(rVar.d, 0, 3);
        rVar.q(0);
        rVar.t(8);
        xVar.d = rVar.h();
        xVar.f5644e = rVar.h();
        rVar.t(6);
        sVar2.k(rVar.d, 0, rVar.i(8));
        rVar.q(0);
        E e6 = xVar.f5642b;
        xVar.g = 0L;
        if (xVar.d) {
            rVar.t(4);
            long jI = ((long) rVar.i(3)) << 30;
            rVar.t(1);
            long jI2 = jI | ((long) (rVar.i(15) << 15));
            rVar.t(1);
            long jI3 = jI2 | ((long) rVar.i(15));
            rVar.t(1);
            if (xVar.f5645f || !xVar.f5644e) {
                j4 = jI3;
            } else {
                rVar.t(4);
                long jI4 = ((long) rVar.i(3)) << 30;
                rVar.t(1);
                long jI5 = ((long) (rVar.i(15) << 15)) | jI4;
                rVar.t(1);
                long jI6 = jI5 | ((long) rVar.i(15));
                rVar.t(1);
                e6.b(jI6);
                xVar.f5645f = true;
                j4 = jI3;
            }
            xVar.g = e6.b(j4);
        }
        hVar.h(xVar.g, 4);
        hVar.e(sVar2);
        hVar.f(false);
        sVar2.L(sVar2.f2798a.length);
        return 0;
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f5653j = qVar;
    }

    @Override // p104z0.o
    public final void release() {
    }
}
