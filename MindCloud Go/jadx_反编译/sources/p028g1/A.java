package p028g1;

import X.E;
import X.G;
import X.s;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class A implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f5381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f5382b = new s(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5383c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5385f;

    public A(z zVar) {
        this.f5381a = zVar;
    }

    @Override // p028g1.F
    public final void a() {
        this.f5385f = true;
    }

    @Override // p028g1.F
    public final void b(E e5, q qVar, E e6) {
        this.f5381a.b(e5, qVar, e6);
        this.f5385f = true;
    }

    @Override // p028g1.F
    public final void c(int i4, s sVar) {
        int iZ;
        boolean z4 = (i4 & 1) != 0;
        if (z4) {
            iZ = sVar.f2799b + sVar.z();
        } else {
            iZ = -1;
        }
        if (this.f5385f) {
            if (!z4) {
                return;
            }
            this.f5385f = false;
            sVar.M(iZ);
            this.d = 0;
        }
        while (sVar.a() > 0) {
            int i5 = this.d;
            s sVar2 = this.f5382b;
            if (i5 < 3) {
                if (i5 == 0) {
                    int iZ2 = sVar.z();
                    sVar.M(sVar.f2799b - 1);
                    if (iZ2 == 255) {
                        this.f5385f = true;
                        return;
                    }
                }
                int iMin = Math.min(sVar.a(), 3 - this.d);
                sVar.k(sVar2.f2798a, this.d, iMin);
                int i6 = this.d + iMin;
                this.d = i6;
                if (i6 == 3) {
                    sVar2.M(0);
                    sVar2.L(3);
                    sVar2.N(1);
                    int iZ3 = sVar2.z();
                    int iZ4 = sVar2.z();
                    this.f5384e = (iZ3 & 128) != 0;
                    int i7 = (((iZ3 & 15) << 8) | iZ4) + 3;
                    this.f5383c = i7;
                    byte[] bArr = sVar2.f2798a;
                    if (bArr.length < i7) {
                        sVar2.c(Math.min(4098, Math.max(i7, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(sVar.a(), this.f5383c - this.d);
                sVar.k(sVar2.f2798a, this.d, iMin2);
                int i8 = this.d + iMin2;
                this.d = i8;
                int i9 = this.f5383c;
                if (i8 != i9) {
                    continue;
                } else {
                    if (!this.f5384e) {
                        sVar2.L(i9);
                    } else {
                        if (G.n(sVar2.f2798a, 0, i9, -1) != 0) {
                            this.f5385f = true;
                            return;
                        }
                        sVar2.L(this.f5383c - 4);
                    }
                    sVar2.M(0);
                    this.f5381a.e(sVar2);
                    this.d = 0;
                }
            }
        }
    }
}
