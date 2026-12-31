package U0;

import U.C0090o;
import U.C0091p;
import U.G;
import java.util.Arrays;
import p053n0.n;
import p104z0.AbstractC0392b;
import p104z0.s;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i {
    public s n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public T0.d f2304o;

    @Override // U0.i
    public final long b(X.s sVar) {
        byte[] bArr = sVar.f2798a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i4 = (bArr[2] & 255) >> 4;
        if (i4 == 6 || i4 == 7) {
            sVar.N(4);
            sVar.H();
        }
        int iX = AbstractC0392b.x(i4, sVar);
        sVar.M(0);
        return iX;
    }

    @Override // U0.i
    public final boolean c(X.s sVar, long j4, T2.d dVar) {
        byte[] bArr = sVar.f2798a;
        s sVar2 = this.n;
        if (sVar2 == null) {
            s sVar3 = new s(bArr, 17);
            this.n = sVar3;
            C0090o c0090oA = sVar3.c(Arrays.copyOfRange(bArr, 9, sVar.f2800c), null).a();
            c0090oA.f2229l = G.n("audio/ogg");
            dVar.f2005l = new C0091p(c0090oA);
            return true;
        }
        byte b5 = bArr[0];
        if ((b5 & 127) != 3) {
            if (b5 != -1) {
                return true;
            }
            T0.d dVar2 = this.f2304o;
            if (dVar2 != null) {
                dVar2.f1847k = j4;
                dVar.f2006m = dVar2;
            }
            ((C0091p) dVar.f2005l).getClass();
            return false;
        }
        n nVarY = AbstractC0392b.y(sVar);
        s sVar4 = new s(sVar2.f9366a, sVar2.f9367b, sVar2.f9368c, sVar2.d, sVar2.f9369e, sVar2.g, sVar2.f9371h, sVar2.f9373j, nVarY, sVar2.f9375l);
        this.n = sVar4;
        T0.d dVar3 = new T0.d();
        dVar3.f1849m = sVar4;
        dVar3.n = nVarY;
        dVar3.f1847k = -1L;
        dVar3.f1848l = -1L;
        this.f2304o = dVar3;
        return true;
    }

    @Override // U0.i
    public final void d(boolean z4) {
        super.d(z4);
        if (z4) {
            this.n = null;
            this.f2304o = null;
        }
    }
}
