package p004a3;

import java.io.Serializable;
import p104z0.AbstractC0392b;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Serializable f3380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3381c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3383f;
    public int g;

    public boolean a(int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        if ((i4 & (-2097152)) != -2097152 || (i5 = (i4 >>> 19) & 3) == 1 || (i6 = (i4 >>> 17) & 3) == 0 || (i7 = (i4 >>> 12) & 15) == 0 || i7 == 15 || (i8 = (i4 >>> 10) & 3) == 3) {
            return false;
        }
        this.f3379a = i5;
        this.f3380b = AbstractC0392b.f9308s[3 - i6];
        int i9 = AbstractC0392b.f9309t[i8];
        this.d = i9;
        if (i5 == 2) {
            this.d = i9 / 2;
        } else if (i5 == 0) {
            this.d = i9 / 4;
        }
        int i10 = (i4 >>> 9) & 1;
        int i11 = 1152;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    throw new IllegalArgumentException();
                }
                i11 = 384;
            }
        } else if (i5 != 3) {
            i11 = 576;
        }
        this.g = i11;
        if (i6 == 3) {
            int i12 = i5 == 3 ? AbstractC0392b.u[i7 - 1] : AbstractC0392b.f9310v[i7 - 1];
            this.f3383f = i12;
            this.f3381c = (((i12 * 12) / this.d) + i10) * 4;
        } else {
            if (i5 == 3) {
                int i13 = i6 == 2 ? AbstractC0392b.f9311w[i7 - 1] : AbstractC0392b.x[i7 - 1];
                this.f3383f = i13;
                this.f3381c = ((i13 * 144) / this.d) + i10;
            } else {
                int i14 = AbstractC0392b.y[i7 - 1];
                this.f3383f = i14;
                this.f3381c = (((i6 == 1 ? 72 : 144) * i14) / this.d) + i10;
            }
        }
        this.f3382e = ((i4 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
