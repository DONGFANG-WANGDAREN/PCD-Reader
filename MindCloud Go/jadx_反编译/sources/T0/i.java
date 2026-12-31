package T0;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1862c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1863e;

    public boolean a() {
        int i4;
        int i5;
        int i6;
        int i7 = this.f1860a;
        int i8 = 2;
        if ((i7 & 7) != 0) {
            int i9 = this.d;
            int i10 = this.f1861b;
            if (i9 > i10) {
                i6 = 1;
            } else {
                i6 = i9 == i10 ? 2 : 4;
            }
            if ((i6 & i7) == 0) {
                return false;
            }
        }
        if ((i7 & 112) != 0) {
            int i11 = this.d;
            int i12 = this.f1862c;
            if (i11 > i12) {
                i5 = 1;
            } else {
                i5 = i11 == i12 ? 2 : 4;
            }
            if (((i5 << 4) & i7) == 0) {
                return false;
            }
        }
        if ((i7 & 1792) != 0) {
            int i13 = this.f1863e;
            int i14 = this.f1861b;
            if (i13 > i14) {
                i4 = 1;
            } else {
                i4 = i13 == i14 ? 2 : 4;
            }
            if (((i4 << 8) & i7) == 0) {
                return false;
            }
        }
        if ((i7 & 28672) != 0) {
            int i15 = this.f1863e;
            int i16 = this.f1862c;
            if (i15 > i16) {
                i8 = 1;
            } else if (i15 != i16) {
                i8 = 4;
            }
            if ((i7 & (i8 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}
