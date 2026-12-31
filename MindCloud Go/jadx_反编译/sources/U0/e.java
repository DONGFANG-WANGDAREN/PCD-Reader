package U0;

import X.s;
import Z.o;
import java.io.EOFException;
import p104z0.p;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Z.g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2308k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2309l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2310m;
    public final Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f2311o;

    public e(int i4) {
        switch (i4) {
            case 1:
                this.n = new T2.d(23);
                this.f2308k = 8000;
                this.f2309l = 8000;
                break;
            default:
                this.n = new f();
                this.f2311o = new s(new byte[65025], 0);
                this.f2308k = -1;
                break;
        }
    }

    public int a(int i4) {
        int i5;
        int i6 = 0;
        this.f2309l = 0;
        do {
            int i7 = this.f2309l;
            int i8 = i4 + i7;
            f fVar = (f) this.n;
            if (i8 >= fVar.f2314c) {
                break;
            }
            int[] iArr = fVar.f2316f;
            this.f2309l = i7 + 1;
            i5 = iArr[i8];
            i6 += i5;
        } while (i5 == 255);
        return i6;
    }

    @Override // Z.g
    public Z.h b() {
        return new o((String) this.f2311o, this.f2308k, this.f2309l, this.f2310m, (T2.d) this.n);
    }

    public boolean c(p pVar) {
        int i4;
        f fVar = (f) this.n;
        s sVar = (s) this.f2311o;
        p000a.a.u(pVar != null);
        if (this.f2310m) {
            this.f2310m = false;
            sVar.J(0);
        }
        while (!this.f2310m) {
            if (this.f2308k < 0) {
                if (fVar.b(pVar, -1L) && fVar.a(pVar, true)) {
                    int iA = fVar.d;
                    if ((fVar.f2312a & 1) == 1 && sVar.f2800c == 0) {
                        iA += a(0);
                        i4 = this.f2309l;
                    } else {
                        i4 = 0;
                    }
                    try {
                        pVar.q(iA);
                        this.f2308k = i4;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.f2308k);
            int i5 = this.f2308k + this.f2309l;
            if (iA2 > 0) {
                sVar.c(sVar.f2800c + iA2);
                try {
                    pVar.readFully(sVar.f2798a, sVar.f2800c, iA2);
                    sVar.L(sVar.f2800c + iA2);
                    this.f2310m = fVar.f2316f[i5 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i5 == fVar.f2314c) {
                i5 = -1;
            }
            this.f2308k = i5;
        }
        return true;
    }
}
