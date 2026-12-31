package N0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1283c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f1284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f1285f;

    public l(int i4, int i5, int i6, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f1282b = i4;
        this.f1283c = i5;
        this.d = i6;
        this.f1284e = iArr;
        this.f1285f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f1282b == lVar.f1282b && this.f1283c == lVar.f1283c && this.d == lVar.d && Arrays.equals(this.f1284e, lVar.f1284e) && Arrays.equals(this.f1285f, lVar.f1285f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1285f) + ((Arrays.hashCode(this.f1284e) + ((((((527 + this.f1282b) * 31) + this.f1283c) * 31) + this.d) * 31)) * 31);
    }
}
