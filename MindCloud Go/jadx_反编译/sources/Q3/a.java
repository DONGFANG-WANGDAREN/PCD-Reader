package Q3;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class a implements Iterable, L3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1410k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1411l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f1412m;

    public a(int i4, int i5, int i6) {
        if (i6 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i6 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f1410k = i4;
        if (i6 > 0) {
            if (i4 < i5) {
                int i7 = i5 % i6;
                int i8 = i4 % i6;
                int i9 = ((i7 < 0 ? i7 + i6 : i7) - (i8 < 0 ? i8 + i6 : i8)) % i6;
                i5 -= i9 < 0 ? i9 + i6 : i9;
            }
        } else {
            if (i6 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i4 > i5) {
                int i10 = -i6;
                int i11 = i4 % i10;
                int i12 = i5 % i10;
                int i13 = ((i11 < 0 ? i11 + i10 : i11) - (i12 < 0 ? i12 + i10 : i12)) % i10;
                i5 += i13 < 0 ? i13 + i10 : i13;
            }
        }
        this.f1411l = i5;
        this.f1412m = i6;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (isEmpty() && ((a) obj).isEmpty()) {
            return true;
        }
        a aVar = (a) obj;
        return this.f1410k == aVar.f1410k && this.f1411l == aVar.f1411l && this.f1412m == aVar.f1412m;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f1410k * 31) + this.f1411l) * 31) + this.f1412m;
    }

    public boolean isEmpty() {
        int i4 = this.f1412m;
        int i5 = this.f1411l;
        int i6 = this.f1410k;
        if (i4 > 0) {
            return i6 > i5;
        }
        return i6 < i5;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f1410k, this.f1411l, this.f1412m);
    }

    public String toString() {
        StringBuilder sb;
        int i4 = this.f1411l;
        int i5 = this.f1410k;
        int i6 = this.f1412m;
        if (i6 > 0) {
            sb = new StringBuilder();
            sb.append(i5);
            sb.append("..");
            sb.append(i4);
            sb.append(" step ");
            sb.append(i6);
        } else {
            sb = new StringBuilder();
            sb.append(i5);
            sb.append(" downTo ");
            sb.append(i4);
            sb.append(" step ");
            sb.append(-i6);
        }
        return sb.toString();
    }
}
