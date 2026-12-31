package p028g1;

import B0.b;
import U.C0093s;
import X.s;
import p104z0.AbstractC0392b;
import p104z0.l;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: renamed from: g1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0208a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0209b f5412a = new C0209b("audio/ac3");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f5413b = new s(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5414c;

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        this.f5414c = false;
        this.f5412a.a();
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        l lVar;
        int iH;
        s sVar = new s(10);
        int i4 = 0;
        while (true) {
            lVar = (l) pVar;
            lVar.y(sVar.f2798a, 0, 10, false);
            sVar.M(0);
            if (sVar.C() != 4801587) {
                break;
            }
            sVar.N(3);
            int iY = sVar.y();
            i4 += iY + 10;
            lVar.a(iY, false);
        }
        lVar.f9355p = 0;
        lVar.a(i4, false);
        int i5 = 0;
        int i6 = i4;
        while (true) {
            lVar.y(sVar.f2798a, 0, 6, false);
            sVar.M(0);
            if (sVar.G() != 2935) {
                lVar.f9355p = 0;
                i6++;
                if (i6 - i4 >= 8192) {
                    break;
                }
                lVar.a(i6, false);
                i5 = 0;
            } else {
                i5++;
                if (i5 >= 4) {
                    return true;
                }
                byte[] bArr = sVar.f2798a;
                if (bArr.length < 6) {
                    iH = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iH = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b5 = bArr[4];
                    iH = AbstractC0392b.h((b5 & 192) >> 6, b5 & 63);
                }
                if (iH == -1) {
                    break;
                }
                lVar.a(iH - 6, false);
            }
        }
        return false;
    }

    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) {
        s sVar = this.f5413b;
        int i4 = pVar.read(sVar.f2798a, 0, 2786);
        if (i4 == -1) {
            return -1;
        }
        sVar.M(0);
        sVar.L(i4);
        boolean z4 = this.f5414c;
        C0209b c0209b = this.f5412a;
        if (!z4) {
            c0209b.f5426o = 0L;
            this.f5414c = true;
        }
        c0209b.e(sVar);
        return 0;
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f5412a.g(qVar, new E(0, 1));
        qVar.f();
        qVar.o(new b(-9223372036854775807L));
    }

    @Override // p104z0.o
    public final void release() {
    }
}
