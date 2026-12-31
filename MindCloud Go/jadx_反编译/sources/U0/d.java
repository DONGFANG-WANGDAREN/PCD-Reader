package U0;

import U.C0091p;
import U.C0093s;
import U.H;
import X.G;
import X.s;
import java.util.Arrays;
import p104z0.AbstractC0392b;
import p104z0.F;
import p104z0.o;
import p104z0.p;
import p104z0.q;
import p104z0.y;

/* JADX INFO: loaded from: classes.dex */
public final class d implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f2305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f2306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2307c;

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        i iVar = this.f2306b;
        if (iVar != null) {
            e eVar = iVar.f2319a;
            f fVar = (f) eVar.n;
            fVar.f2312a = 0;
            fVar.f2313b = 0L;
            fVar.f2314c = 0;
            fVar.d = 0;
            fVar.f2315e = 0;
            ((s) eVar.f2311o).J(0);
            eVar.f2308k = -1;
            eVar.f2310m = false;
            if (j4 == 0) {
                iVar.d(!iVar.f2328l);
                return;
            }
            if (iVar.f2324h != 0) {
                long j6 = (((long) iVar.f2325i) * j5) / 1000000;
                iVar.f2322e = j6;
                g gVar = iVar.d;
                String str = G.f2730a;
                gVar.n(j6);
                iVar.f2324h = 2;
            }
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        try {
            return f(pVar);
        } catch (H unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0180 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0181  */
    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        byte[] bArr;
        this.f2305a.getClass();
        if (this.f2306b == null) {
            if (!f(pVar)) {
                throw H.a(null, "Failed to determine bitstream type");
            }
            pVar.p();
        }
        if (!this.f2307c) {
            F fU = this.f2305a.u(0, 1);
            this.f2305a.f();
            i iVar = this.f2306b;
            iVar.f2321c = this.f2305a;
            iVar.f2320b = fU;
            iVar.d(true);
            this.f2307c = true;
        }
        i iVar2 = this.f2306b;
        e eVar = iVar2.f2319a;
        iVar2.f2320b.getClass();
        String str = G.f2730a;
        int i4 = iVar2.f2324h;
        int i5 = -1;
        int i6 = 3;
        if (i4 != 0) {
            if (i4 == 1) {
                pVar.q((int) iVar2.f2323f);
                iVar2.f2324h = 2;
                return 0;
            }
            if (i4 != 2) {
                if (i4 == 3) {
                    return -1;
                }
                throw new IllegalStateException();
            }
            long j4 = iVar2.d.j(pVar);
            if (j4 >= 0) {
                c0093s.f2278a = j4;
                return 1;
            }
            if (j4 < -1) {
                iVar2.a(-(j4 + 2));
            }
            if (!iVar2.f2328l) {
                y yVarF = iVar2.d.f();
                yVarF.getClass();
                iVar2.f2321c.o(yVarF);
                iVar2.f2320b.f(yVarF.g());
                iVar2.f2328l = true;
            }
            if (iVar2.f2327k <= 0 && !eVar.c(pVar)) {
                iVar2.f2324h = 3;
                return -1;
            }
            iVar2.f2327k = 0L;
            s sVar = (s) eVar.f2311o;
            long jB = iVar2.b(sVar);
            if (jB >= 0) {
                long j5 = iVar2.g;
                if (j5 + jB >= iVar2.f2322e) {
                    long j6 = (j5 * 1000000) / ((long) iVar2.f2325i);
                    iVar2.f2320b.e(sVar.f2800c, sVar);
                    iVar2.f2320b.g(j6, 1, sVar.f2800c, 0, null);
                    iVar2.f2322e = -1L;
                }
            }
            iVar2.g += jB;
            return 0;
        }
        while (true) {
            boolean zC = eVar.c(pVar);
            s sVar2 = (s) eVar.f2311o;
            if (!zC) {
                iVar2.f2324h = i6;
                return i5;
            }
            long position = pVar.getPosition();
            long j7 = iVar2.f2323f;
            iVar2.f2327k = position - j7;
            if (!iVar2.c(sVar2, j7, iVar2.f2326j)) {
                C0091p c0091p = (C0091p) iVar2.f2326j.f2005l;
                iVar2.f2325i = c0091p.f2246G;
                if (!iVar2.f2329m) {
                    iVar2.f2320b.a(c0091p);
                    iVar2.f2329m = true;
                }
                T0.d dVar = (T0.d) iVar2.f2326j.f2006m;
                if (dVar == null) {
                    if (pVar.getLength() == -1) {
                        iVar2.d = new p008b2.g(15);
                    } else {
                        f fVar = (f) eVar.n;
                        iVar2.d = new b(iVar2, iVar2.f2323f, pVar.getLength(), fVar.d + fVar.f2315e, fVar.f2313b, (fVar.f2312a & 4) != 0);
                    }
                    iVar2.f2324h = 2;
                    bArr = sVar2.f2798a;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    sVar2.K(Arrays.copyOf(bArr, Math.max(65025, sVar2.f2800c)), sVar2.f2800c);
                    return 0;
                }
                iVar2.d = dVar;
                iVar2.f2324h = 2;
                bArr = sVar2.f2798a;
                if (bArr.length == 65025) {
                    return 0;
                }
                sVar2.K(Arrays.copyOf(bArr, Math.max(65025, sVar2.f2800c)), sVar2.f2800c);
                return 0;
            }
            iVar2.f2323f = pVar.getPosition();
            i5 = -1;
            i6 = 3;
        }
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f2305a = qVar;
    }

    public final boolean f(p pVar) {
        boolean zB;
        f fVar = new f();
        if (fVar.a(pVar, true) && (fVar.f2312a & 2) == 2) {
            int iMin = Math.min(fVar.f2315e, 8);
            s sVar = new s(iMin);
            pVar.D(sVar.f2798a, 0, iMin);
            sVar.M(0);
            if (sVar.a() >= 5 && sVar.z() == 127 && sVar.B() == 1179402563) {
                this.f2306b = new c();
                return true;
            }
            sVar.M(0);
            try {
                zB = AbstractC0392b.B(1, sVar, true);
            } catch (H unused) {
                zB = false;
            }
            if (zB) {
                this.f2306b = new j();
            } else {
                sVar.M(0);
                if (h.e(sVar, h.f2317o)) {
                    this.f2306b = new h();
                }
            }
            return true;
        }
        return false;
    }

    @Override // p104z0.o
    public final void release() {
    }
}
