package p028g1;

import B0.b;
import U.C0093s;
import U.H;
import X.r;
import X.s;
import p104z0.l;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: renamed from: g1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0211d implements o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f5432c;
    public final r d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f5433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5434f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5436i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0212e f5430a = new C0212e(0, null, "audio/mp4a-latm", true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f5431b = new s(2048);
    public long g = -1;

    public C0211d(int i4) {
        s sVar = new s(10);
        this.f5432c = sVar;
        byte[] bArr = sVar.f2798a;
        this.d = new r(bArr, bArr.length);
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        this.f5435h = false;
        this.f5430a.a();
        this.f5434f = j5;
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        int i4 = 0;
        while (true) {
            s sVar = this.f5432c;
            pVar.D(sVar.f2798a, 0, 10);
            sVar.M(0);
            if (sVar.C() != 4801587) {
                break;
            }
            sVar.N(3);
            int iY = sVar.y();
            i4 += iY + 10;
            pVar.E(iY);
        }
        pVar.p();
        pVar.E(i4);
        if (this.g == -1) {
            this.g = i4;
        }
        int i5 = i4;
        int i6 = 0;
        int i7 = 0;
        do {
            s sVar2 = this.f5432c;
            l lVar = (l) pVar;
            lVar.y(sVar2.f2798a, 0, 2, false);
            sVar2.M(0);
            if ((sVar2.G() & 65526) == 65520) {
                i6++;
                if (i6 >= 4 && i7 > 188) {
                    return true;
                }
                lVar.y(sVar2.f2798a, 0, 4, false);
                r rVar = this.d;
                rVar.q(14);
                int i8 = rVar.i(13);
                if (i8 <= 6) {
                    i5++;
                    lVar.f9355p = 0;
                    lVar.a(i5, false);
                } else {
                    lVar.a(i8 - 6, false);
                    i7 += i8;
                }
            } else {
                i5++;
                lVar.f9355p = 0;
                lVar.a(i5, false);
            }
            i6 = 0;
            i7 = 0;
        } while (i5 - i4 < 8192);
        return false;
    }

    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        this.f5433e.getClass();
        pVar.getLength();
        s sVar = this.f5431b;
        int i4 = pVar.read(sVar.f2798a, 0, 2048);
        boolean z4 = i4 == -1;
        if (!this.f5436i) {
            this.f5433e.o(new b(-9223372036854775807L));
            this.f5436i = true;
        }
        if (z4) {
            return -1;
        }
        sVar.M(0);
        sVar.L(i4);
        boolean z5 = this.f5435h;
        C0212e c0212e = this.f5430a;
        if (!z5) {
            c0212e.u = this.f5434f;
            this.f5435h = true;
        }
        c0212e.e(sVar);
        return 0;
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f5433e = qVar;
        this.f5430a.g(qVar, new E(0, 1));
        qVar.f();
    }

    @Override // p104z0.o
    public final void release() {
    }
}
