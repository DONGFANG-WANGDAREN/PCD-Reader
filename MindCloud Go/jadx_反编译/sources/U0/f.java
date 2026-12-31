package U0;

import U.H;
import X.s;
import java.io.EOFException;
import p104z0.p;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2314c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f2316f = new int[255];
    public final s g = new s(255);

    public final boolean a(p pVar, boolean z4) throws EOFException, H {
        boolean zY;
        boolean zY2;
        this.f2312a = 0;
        this.f2313b = 0L;
        this.f2314c = 0;
        this.d = 0;
        this.f2315e = 0;
        s sVar = this.g;
        sVar.J(27);
        try {
            zY = pVar.y(sVar.f2798a, 0, 27, z4);
        } catch (EOFException e5) {
            if (!z4) {
                throw e5;
            }
            zY = false;
        }
        if (zY && sVar.B() == 1332176723) {
            if (sVar.z() == 0) {
                this.f2312a = sVar.z();
                this.f2313b = sVar.p();
                sVar.q();
                sVar.q();
                sVar.q();
                int iZ = sVar.z();
                this.f2314c = iZ;
                this.d = iZ + 27;
                sVar.J(iZ);
                try {
                    zY2 = pVar.y(sVar.f2798a, 0, this.f2314c, z4);
                } catch (EOFException e6) {
                    if (!z4) {
                        throw e6;
                    }
                    zY2 = false;
                }
                if (zY2) {
                    for (int i4 = 0; i4 < this.f2314c; i4++) {
                        int iZ2 = sVar.z();
                        this.f2316f[i4] = iZ2;
                        this.f2315e += iZ2;
                    }
                    return true;
                }
            } else if (!z4) {
                throw H.c("unsupported bit stream revision");
            }
        }
        return false;
    }

    public final boolean b(p pVar, long j4) {
        boolean zY;
        p000a.a.i(pVar.getPosition() == pVar.B());
        s sVar = this.g;
        sVar.J(4);
        while (true) {
            if (j4 != -1 && pVar.getPosition() + 4 >= j4) {
                break;
            }
            try {
                zY = pVar.y(sVar.f2798a, 0, 4, true);
            } catch (EOFException unused) {
                zY = false;
            }
            if (!zY) {
                break;
            }
            sVar.M(0);
            if (sVar.B() == 1332176723) {
                pVar.p();
                return true;
            }
            pVar.q(1);
        }
        do {
            if (j4 != -1 && pVar.getPosition() >= j4) {
                break;
            }
        } while (pVar.d(1) != -1);
        return false;
    }
}
