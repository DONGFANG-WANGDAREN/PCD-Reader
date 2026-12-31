package E0;

import U.C0093s;
import java.nio.ByteOrder;
import p104z0.AbstractC0392b;
import p104z0.i;
import p104z0.j;
import p104z0.p;
import p104z0.s;

/* JADX INFO: loaded from: classes.dex */
public final class b implements j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s f327k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f328l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0093s f329m = new C0093s();

    public b(s sVar, int i4) {
        this.f327k = sVar;
        this.f328l = i4;
    }

    @Override // p104z0.j
    public final i I(p pVar, long j4) {
        long position = pVar.getPosition();
        long jA = a(pVar);
        long jB = pVar.B();
        pVar.E(Math.max(6, this.f327k.f9368c));
        long jA2 = a(pVar);
        long jB2 = pVar.B();
        if (jA > j4 || jA2 <= j4) {
            return jA2 <= j4 ? new i(-2, jA2, jB2) : new i(-1, jA, position);
        }
        return new i(0, -9223372036854775807L, jB);
    }

    public final long a(p pVar) {
        C0093s c0093s;
        s sVar;
        int iK;
        while (true) {
            long jB = pVar.B();
            long length = pVar.getLength() - 6;
            c0093s = this.f329m;
            sVar = this.f327k;
            if (jB >= length) {
                break;
            }
            long jB2 = pVar.B();
            X.s sVar2 = new X.s(17);
            int i4 = 0;
            boolean zD = false;
            pVar.D(sVar2.f2798a, 0, 2);
            char cG = sVar2.g(0, ByteOrder.BIG_ENDIAN);
            int i5 = this.f328l;
            if (cG != i5) {
                pVar.p();
                pVar.E((int) (jB2 - pVar.getPosition()));
            } else {
                byte[] bArr = sVar2.f2798a;
                while (i4 < 15 && (iK = pVar.k(bArr, 2 + i4, 15 - i4)) != -1) {
                    i4 += iK;
                }
                sVar2.L(i4 + 2);
                pVar.p();
                pVar.E((int) (jB2 - pVar.getPosition()));
                zD = AbstractC0392b.d(sVar2, sVar, i5, c0093s);
            }
            if (zD) {
                break;
            }
            pVar.E(1);
        }
        if (pVar.B() < pVar.getLength() - 6) {
            return c0093s.f2278a;
        }
        pVar.E((int) (pVar.getLength() - pVar.B()));
        return sVar.f9373j;
    }
}
