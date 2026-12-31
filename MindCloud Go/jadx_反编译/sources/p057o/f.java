package p057o;

import K3.i;
import L3.b;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import p062p.a;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Collection, Set, b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f7662k = a.f7799a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object[] f7663l = a.f7800b;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7664m;

    public f(int i4) {
        if (i4 > 0) {
            h.a(this, i4);
        }
    }

    public final Object a(int i4) {
        int i5 = this.f7664m;
        Object[] objArr = this.f7663l;
        Object obj = objArr[i4];
        if (i5 <= 1) {
            clear();
            return obj;
        }
        int i6 = i5 - 1;
        int[] iArr = this.f7662k;
        if (iArr.length <= 8 || i5 >= iArr.length / 3) {
            if (i4 < i6) {
                int i7 = i4 + 1;
                p100x3.f.r(i4, i7, i5, iArr, iArr);
                Object[] objArr2 = this.f7663l;
                p100x3.f.s(i4, i7, i5, objArr2, objArr2);
            }
            this.f7663l[i6] = null;
        } else {
            int i8 = i5 > 8 ? i5 + (i5 >> 1) : 8;
            int[] iArr2 = new int[i8];
            this.f7662k = iArr2;
            this.f7663l = new Object[i8];
            if (i4 > 0) {
                p100x3.f.r(0, 0, i4, iArr, iArr2);
                p100x3.f.t(0, i4, 6, objArr, this.f7663l);
            }
            if (i4 < i6) {
                int i9 = i4 + 1;
                p100x3.f.r(i4, i9, i5, iArr, this.f7662k);
                p100x3.f.s(i4, i9, i5, objArr, this.f7663l);
            }
        }
        if (i5 != this.f7664m) {
            throw new ConcurrentModificationException();
        }
        this.f7664m = i6;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i4;
        int iB;
        int i5 = this.f7664m;
        if (obj == null) {
            iB = h.b(this, null, 0);
            i4 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i4 = iHashCode;
            iB = h.b(this, obj, iHashCode);
        }
        if (iB >= 0) {
            return false;
        }
        int i6 = ~iB;
        int[] iArr = this.f7662k;
        if (i5 >= iArr.length) {
            int i7 = 8;
            if (i5 >= 8) {
                i7 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i7 = 4;
            }
            Object[] objArr = this.f7663l;
            int[] iArr2 = new int[i7];
            this.f7662k = iArr2;
            this.f7663l = new Object[i7];
            if (i5 != this.f7664m) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                p100x3.f.r(0, 0, iArr.length, iArr, iArr2);
                p100x3.f.t(0, objArr.length, 6, objArr, this.f7663l);
            }
        }
        if (i6 < i5) {
            int[] iArr3 = this.f7662k;
            int i8 = i6 + 1;
            p100x3.f.r(i8, i6, i5, iArr3, iArr3);
            Object[] objArr2 = this.f7663l;
            p100x3.f.s(i8, i6, i5, objArr2, objArr2);
        }
        int i9 = this.f7664m;
        if (i5 == i9) {
            int[] iArr4 = this.f7662k;
            if (i6 < iArr4.length) {
                iArr4[i6] = i4;
                this.f7663l[i6] = obj;
                this.f7664m = i9 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        i.e(collection, "elements");
        int size = collection.size() + this.f7664m;
        int i4 = this.f7664m;
        int[] iArr = this.f7662k;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f7663l;
            int[] iArr2 = new int[size];
            this.f7662k = iArr2;
            this.f7663l = new Object[size];
            if (i4 > 0) {
                p100x3.f.r(0, 0, i4, iArr, iArr2);
                p100x3.f.t(0, this.f7664m, 6, objArr, this.f7663l);
            }
        }
        if (this.f7664m != i4) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f7664m != 0) {
            this.f7662k = a.f7799a;
            this.f7663l = a.f7800b;
            this.f7664m = 0;
        }
        if (this.f7664m != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? h.b(this, null, 0) : h.b(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        i.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f7664m != ((Set) obj).size()) {
            return false;
        }
        try {
            int i4 = this.f7664m;
            for (int i5 = 0; i5 < i4; i5++) {
                if (!((Set) obj).contains(this.f7663l[i5])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f7662k;
        int i4 = this.f7664m;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 += iArr[i6];
        }
        return i5;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f7664m <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iB = obj == null ? h.b(this, null, 0) : h.b(this, obj, obj.hashCode());
        if (iB < 0) {
            return false;
        }
        a(iB);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        i.e(collection, "elements");
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        i.e(collection, "elements");
        boolean z4 = false;
        for (int i4 = this.f7664m - 1; -1 < i4; i4--) {
            if (!collection.contains(this.f7663l[i4])) {
                a(i4);
                z4 = true;
            }
        }
        return z4;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f7664m;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Object[] objArr = this.f7663l;
        int i4 = this.f7664m;
        i.e(objArr, "<this>");
        int length = objArr.length;
        if (i4 <= length) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, 0, i4);
            i.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i4 + ") is greater than size (" + length + ").");
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f7664m * 14);
        sb.append('{');
        int i4 = this.f7664m;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            Object obj = this.f7663l[i5];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        i.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        i.e(objArr, "array");
        int i4 = this.f7664m;
        if (objArr.length < i4) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i4);
        } else if (objArr.length > i4) {
            objArr[i4] = null;
        }
        p100x3.f.s(0, 0, this.f7664m, this.f7663l, objArr);
        return objArr;
    }
}
