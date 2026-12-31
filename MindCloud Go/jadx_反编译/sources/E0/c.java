package E0;

import U.C0093s;
import p104z0.C0396f;
import p104z0.C0397g;
import p104z0.h;
import p104z0.i;
import p104z0.j;
import p104z0.p;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0396f f330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0397g f332c;
    public final int d;

    public c(h hVar, j jVar, long j4, long j5, long j6, long j7, long j8, int i4) {
        this.f331b = jVar;
        this.d = i4;
        this.f330a = new C0396f(hVar, j4, j5, j6, j7, j8);
    }

    public static int a(byte[] bArr, int i4) {
        return (bArr[i4 + 3] & 255) | ((bArr[i4] & 255) << 24) | ((bArr[i4 + 1] & 255) << 16) | ((bArr[i4 + 2] & 255) << 8);
    }

    public static int c(p pVar, long j4, C0093s c0093s) {
        if (j4 == pVar.getPosition()) {
            return 0;
        }
        c0093s.f2278a = j4;
        return 1;
    }

    public final int b(p pVar, C0093s c0093s) {
        while (true) {
            C0397g c0397g = this.f332c;
            c0397g.getClass();
            long j4 = c0397g.f9341f;
            long j5 = c0397g.g;
            long j6 = c0397g.f9342h;
            long j7 = j5 - j4;
            long j8 = this.d;
            j jVar = this.f331b;
            if (j7 <= j8) {
                this.f332c = null;
                jVar.U();
                return c(pVar, j4, c0093s);
            }
            long position = j6 - pVar.getPosition();
            if (position < 0 || position > 262144) {
                return c(pVar, j6, c0093s);
            }
            pVar.q((int) position);
            pVar.p();
            i iVarI = jVar.I(pVar, c0397g.f9338b);
            int i4 = iVarI.f9343a;
            long j9 = iVarI.f9344b;
            long j10 = iVarI.f9345c;
            if (i4 == -3) {
                this.f332c = null;
                jVar.U();
                return c(pVar, j6, c0093s);
            }
            if (i4 == -2) {
                c0397g.d = j9;
                c0397g.f9341f = j10;
                c0397g.f9342h = C0397g.a(c0397g.f9338b, j9, c0397g.f9340e, j10, c0397g.g, c0397g.f9339c);
            } else {
                if (i4 != -1) {
                    if (i4 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long position2 = j10 - pVar.getPosition();
                    if (position2 >= 0 && position2 <= 262144) {
                        pVar.q((int) position2);
                    }
                    this.f332c = null;
                    jVar.U();
                    return c(pVar, j10, c0093s);
                }
                c0397g.f9340e = j9;
                c0397g.g = j10;
                c0397g.f9342h = C0397g.a(c0397g.f9338b, c0397g.d, j9, c0397g.f9341f, j10, c0397g.f9339c);
            }
        }
    }

    public final void d(long j4) {
        C0397g c0397g = this.f332c;
        if (c0397g == null || c0397g.f9337a != j4) {
            C0396f c0396f = this.f330a;
            this.f332c = new C0397g(j4, c0396f.f9332a.b(j4), c0396f.f9334c, c0396f.d, c0396f.f9335e, c0396f.f9336f);
        }
    }
}
