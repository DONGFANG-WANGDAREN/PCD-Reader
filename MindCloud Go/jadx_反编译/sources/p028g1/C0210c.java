package p028g1;

import B0.b;
import U.C0093s;
import X.s;
import p104z0.l;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: renamed from: g1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0210c implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0209b f5427a = new C0209b(0, 1, null, "audio/ac4");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f5428b = new s(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5429c;

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        this.f5429c = false;
        this.f5427a.a();
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        l lVar;
        int i4;
        s sVar = new s(10);
        int i5 = 0;
        while (true) {
            lVar = (l) pVar;
            lVar.y(sVar.f2798a, 0, 10, false);
            sVar.M(0);
            if (sVar.C() != 4801587) {
                break;
            }
            sVar.N(3);
            int iY = sVar.y();
            i5 += iY + 10;
            lVar.a(iY, false);
        }
        lVar.f9355p = 0;
        lVar.a(i5, false);
        int i6 = 0;
        int i7 = i5;
        while (true) {
            int i8 = 7;
            lVar.y(sVar.f2798a, 0, 7, false);
            sVar.M(0);
            int iG = sVar.G();
            if (iG == 44096 || iG == 44097) {
                i6++;
                if (i6 >= 4) {
                    return true;
                }
                byte[] bArr = sVar.f2798a;
                if (bArr.length < 7) {
                    i4 = -1;
                } else {
                    int i9 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i9 == 65535) {
                        i9 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i8 = 4;
                    }
                    if (iG == 44097) {
                        i8 += 2;
                    }
                    i4 = i9 + i8;
                }
                if (i4 == -1) {
                    break;
                }
                lVar.a(i4 - 7, false);
            } else {
                lVar.f9355p = 0;
                i7++;
                if (i7 - i5 >= 8192) {
                    break;
                }
                lVar.a(i7, false);
                i6 = 0;
            }
        }
        return false;
    }

    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) {
        s sVar = this.f5428b;
        int i4 = pVar.read(sVar.f2798a, 0, 16384);
        if (i4 == -1) {
            return -1;
        }
        sVar.M(0);
        sVar.L(i4);
        boolean z4 = this.f5429c;
        C0209b c0209b = this.f5427a;
        if (!z4) {
            c0209b.f5426o = 0L;
            this.f5429c = true;
        }
        c0209b.e(sVar);
        return 0;
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f5427a.g(qVar, new E(0, 1));
        qVar.f();
        qVar.o(new b(-9223372036854775807L));
    }

    @Override // p104z0.o
    public final void release() {
    }
}
