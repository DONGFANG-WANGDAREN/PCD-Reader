package p104z0;

import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9285a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9287c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9289f;
    public int g;

    public final void a(F f3, E e5) {
        if (this.f9287c > 0) {
            f3.g(this.d, this.f9288e, this.f9289f, this.g, e5);
            this.f9287c = 0;
        }
    }

    public final void b(F f3, long j4, int i4, int i5, int i6, E e5) {
        a.t("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i5 + i6);
        if (this.f9286b) {
            int i7 = this.f9287c;
            int i8 = i7 + 1;
            this.f9287c = i8;
            if (i7 == 0) {
                this.d = j4;
                this.f9288e = i4;
                this.f9289f = 0;
            }
            this.f9289f += i5;
            this.g = i6;
            if (i8 >= 16) {
                a(f3, e5);
            }
        }
    }

    public final void c(p pVar) {
        if (this.f9286b) {
            return;
        }
        byte[] bArr = this.f9285a;
        int i4 = 0;
        pVar.D(bArr, 0, 10);
        pVar.p();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b5 = bArr[7];
            if ((b5 & 254) == 186) {
                i4 = 40 << ((bArr[((b5 & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i4 == 0) {
            return;
        }
        this.f9286b = true;
    }
}
