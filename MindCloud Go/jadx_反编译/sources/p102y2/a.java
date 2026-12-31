package p102y2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f9264m = new a(new int[0]);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f9265k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9266l;

    public a(int[] iArr) {
        int length = iArr.length;
        this.f9265k = iArr;
        this.f9266l = length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            int i4 = aVar.f9266l;
            int i5 = this.f9266l;
            if (i5 == i4) {
                for (int i6 = 0; i6 < i5; i6++) {
                    p000a.a.o(i6, i5);
                    int i7 = this.f9265k[i6];
                    p000a.a.o(i6, aVar.f9266l);
                    if (i7 == aVar.f9265k[i6]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = 1;
        for (int i5 = 0; i5 < this.f9266l; i5++) {
            i4 = (i4 * 31) + this.f9265k[i5];
        }
        return i4;
    }

    public final String toString() {
        int i4 = this.f9266l;
        if (i4 == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i4 * 5);
        sb.append('[');
        int[] iArr = this.f9265k;
        sb.append(iArr[0]);
        for (int i5 = 1; i5 < i4; i5++) {
            sb.append(", ");
            sb.append(iArr[i5]);
        }
        sb.append(']');
        return sb.toString();
    }
}
