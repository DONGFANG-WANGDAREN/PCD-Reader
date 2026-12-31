package p102y2;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import p000a.a;
import p095w1.g;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f9267k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9268l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f9269m;

    public b(int i4, int i5, int[] iArr) {
        this.f9267k = iArr;
        this.f9268l = i4;
        this.f9269m = i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return (obj instanceof Integer) && g.i(((Integer) obj).intValue(), this.f9268l, this.f9269m, this.f9267k) != -1;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return super.equals(obj);
        }
        b bVar = (b) obj;
        int size = size();
        if (bVar.size() != size) {
            return false;
        }
        for (int i4 = 0; i4 < size; i4++) {
            if (this.f9267k[this.f9268l + i4] != bVar.f9267k[bVar.f9268l + i4]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        a.o(i4, size());
        return Integer.valueOf(this.f9267k[this.f9268l + i4]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i4 = 1;
        for (int i5 = this.f9268l; i5 < this.f9269m; i5++) {
            i4 = (i4 * 31) + this.f9267k[i5];
        }
        return i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i4 = this.f9269m;
        int i5 = this.f9268l;
        int i6 = g.i(iIntValue, i5, i4, this.f9267k);
        if (i6 >= 0) {
            return i6 - i5;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i4;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i5 = this.f9269m;
            do {
                i5--;
                i4 = this.f9268l;
                if (i5 < i4) {
                    i5 = -1;
                    break;
                }
            } while (this.f9267k[i5] != iIntValue);
            if (i5 >= 0) {
                return i5 - i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        Integer num = (Integer) obj;
        a.o(i4, size());
        int i5 = this.f9268l + i4;
        int[] iArr = this.f9267k;
        int i6 = iArr[i5];
        num.getClass();
        iArr[i5] = num.intValue();
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9269m - this.f9268l;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i4, int i5) {
        a.s(i4, i5, size());
        if (i4 == i5) {
            return Collections.EMPTY_LIST;
        }
        int i6 = this.f9268l;
        return new b(i4 + i6, i6 + i5, this.f9267k);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
        sb.append('[');
        int[] iArr = this.f9267k;
        int i4 = this.f9268l;
        sb.append(iArr[i4]);
        while (true) {
            i4++;
            if (i4 >= this.f9269m) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i4]);
        }
    }
}
