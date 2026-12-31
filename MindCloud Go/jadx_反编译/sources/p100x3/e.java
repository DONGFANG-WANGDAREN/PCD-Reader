package p100x3;

import A2.j;
import K3.i;
import L3.b;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p093w.k;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractList implements List, b {
    public static final Object[] n = new Object[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9253k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object[] f9254l = n;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9255m;

    public final void a(int i4, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f9254l.length;
        while (i4 < length && it.hasNext()) {
            this.f9254l[i4] = it.next();
            i4++;
        }
        int i5 = this.f9253k;
        for (int i6 = 0; i6 < i5 && it.hasNext(); i6++) {
            this.f9254l[i6] = it.next();
        }
        this.f9255m = collection.size() + this.f9255m;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int length;
        int i5 = this.f9255m;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(j.h(i4, i5, "index: ", ", size: "));
        }
        if (i4 == i5) {
            addLast(obj);
            return;
        }
        if (i4 == 0) {
            addFirst(obj);
            return;
        }
        h();
        b(this.f9255m + 1);
        int iG = g(this.f9253k + i4);
        int i6 = this.f9255m;
        if (i4 < ((i6 + 1) >> 1)) {
            if (iG == 0) {
                Object[] objArr = this.f9254l;
                i.e(objArr, "<this>");
                iG = objArr.length;
            }
            int i7 = iG - 1;
            int i8 = this.f9253k;
            if (i8 == 0) {
                Object[] objArr2 = this.f9254l;
                i.e(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i8 - 1;
            }
            int i9 = this.f9253k;
            if (i7 >= i9) {
                Object[] objArr3 = this.f9254l;
                objArr3[length] = objArr3[i9];
                f.s(i9, i9 + 1, i7 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f9254l;
                f.s(i9 - 1, i9, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f9254l;
                objArr5[objArr5.length - 1] = objArr5[0];
                f.s(0, 1, i7 + 1, objArr5, objArr5);
            }
            this.f9254l[i7] = obj;
            this.f9253k = length;
        } else {
            int iG2 = g(i6 + this.f9253k);
            if (iG < iG2) {
                Object[] objArr6 = this.f9254l;
                f.s(iG + 1, iG, iG2, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f9254l;
                f.s(1, 0, iG2, objArr7, objArr7);
                Object[] objArr8 = this.f9254l;
                objArr8[0] = objArr8[objArr8.length - 1];
                f.s(iG + 1, iG, objArr8.length - 1, objArr8, objArr8);
            }
            this.f9254l[iG] = obj;
        }
        this.f9255m++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        i.e(collection, "elements");
        int i5 = this.f9255m;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(j.h(i4, i5, "index: ", ", size: "));
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i4 == this.f9255m) {
            return addAll(collection);
        }
        h();
        b(collection.size() + this.f9255m);
        int iG = g(this.f9255m + this.f9253k);
        int iG2 = g(this.f9253k + i4);
        int size = collection.size();
        if (i4 >= ((this.f9255m + 1) >> 1)) {
            int i6 = iG2 + size;
            if (iG2 < iG) {
                int i7 = size + iG;
                Object[] objArr = this.f9254l;
                if (i7 <= objArr.length) {
                    f.s(i6, iG2, iG, objArr, objArr);
                } else if (i6 >= objArr.length) {
                    f.s(i6 - objArr.length, iG2, iG, objArr, objArr);
                } else {
                    int length = iG - (i7 - objArr.length);
                    f.s(0, length, iG, objArr, objArr);
                    Object[] objArr2 = this.f9254l;
                    f.s(i6, iG2, length, objArr2, objArr2);
                }
            } else {
                Object[] objArr3 = this.f9254l;
                f.s(size, 0, iG, objArr3, objArr3);
                Object[] objArr4 = this.f9254l;
                if (i6 >= objArr4.length) {
                    f.s(i6 - objArr4.length, iG2, objArr4.length, objArr4, objArr4);
                } else {
                    f.s(0, objArr4.length - size, objArr4.length, objArr4, objArr4);
                    Object[] objArr5 = this.f9254l;
                    f.s(i6, iG2, objArr5.length - size, objArr5, objArr5);
                }
            }
            a(iG2, collection);
            return true;
        }
        int i8 = this.f9253k;
        int length2 = i8 - size;
        if (iG2 < i8) {
            Object[] objArr6 = this.f9254l;
            f.s(length2, i8, objArr6.length, objArr6, objArr6);
            if (size >= iG2) {
                Object[] objArr7 = this.f9254l;
                f.s(objArr7.length - size, 0, iG2, objArr7, objArr7);
            } else {
                Object[] objArr8 = this.f9254l;
                f.s(objArr8.length - size, 0, size, objArr8, objArr8);
                Object[] objArr9 = this.f9254l;
                f.s(0, size, iG2, objArr9, objArr9);
            }
        } else if (length2 >= 0) {
            Object[] objArr10 = this.f9254l;
            f.s(length2, i8, iG2, objArr10, objArr10);
        } else {
            Object[] objArr11 = this.f9254l;
            length2 += objArr11.length;
            int i9 = iG2 - i8;
            int length3 = objArr11.length - length2;
            if (length3 >= i9) {
                f.s(length2, i8, iG2, objArr11, objArr11);
            } else {
                f.s(length2, i8, i8 + length3, objArr11, objArr11);
                Object[] objArr12 = this.f9254l;
                f.s(0, this.f9253k + length3, iG2, objArr12, objArr12);
            }
        }
        this.f9253k = length2;
        a(e(iG2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        h();
        b(this.f9255m + 1);
        int length = this.f9253k;
        if (length == 0) {
            Object[] objArr = this.f9254l;
            i.e(objArr, "<this>");
            length = objArr.length;
        }
        int i4 = length - 1;
        this.f9253k = i4;
        this.f9254l[i4] = obj;
        this.f9255m++;
    }

    public final void addLast(Object obj) {
        h();
        b(c() + 1);
        this.f9254l[g(c() + this.f9253k)] = obj;
        this.f9255m = c() + 1;
    }

    public final void b(int i4) {
        if (i4 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f9254l;
        if (i4 <= objArr.length) {
            return;
        }
        if (objArr == n) {
            if (i4 < 10) {
                i4 = 10;
            }
            this.f9254l = new Object[i4];
            return;
        }
        int length = objArr.length;
        int i5 = length + (length >> 1);
        if (i5 - i4 < 0) {
            i5 = i4;
        }
        if (i5 - 2147483639 > 0) {
            i5 = i4 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i5];
        f.s(0, this.f9253k, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f9254l;
        int length2 = objArr3.length;
        int i6 = this.f9253k;
        f.s(length2 - i6, 0, i6, objArr3, objArr2);
        this.f9253k = 0;
        this.f9254l = objArr2;
    }

    public final int c() {
        return this.f9255m;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            h();
            f(this.f9253k, g(c() + this.f9253k));
        }
        this.f9253k = 0;
        this.f9255m = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i4) {
        Object[] objArr = this.f9254l;
        i.e(objArr, "<this>");
        if (i4 == objArr.length - 1) {
            return 0;
        }
        return i4 + 1;
    }

    public final int e(int i4) {
        return i4 < 0 ? i4 + this.f9254l.length : i4;
    }

    public final void f(int i4, int i5) {
        if (i4 < i5) {
            Object[] objArr = this.f9254l;
            i.e(objArr, "<this>");
            Arrays.fill(objArr, i4, i5, (Object) null);
        } else {
            Object[] objArr2 = this.f9254l;
            Arrays.fill(objArr2, i4, objArr2.length, (Object) null);
            Object[] objArr3 = this.f9254l;
            i.e(objArr3, "<this>");
            Arrays.fill(objArr3, 0, i5, (Object) null);
        }
    }

    public final int g(int i4) {
        Object[] objArr = this.f9254l;
        return i4 >= objArr.length ? i4 - objArr.length : i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        int iC = c();
        if (i4 < 0 || i4 >= iC) {
            throw new IndexOutOfBoundsException(j.h(i4, iC, "index: ", ", size: "));
        }
        return this.f9254l[g(this.f9253k + i4)];
    }

    public final void h() {
        ((AbstractList) this).modCount++;
    }

    public final Object i(int i4) {
        int i5 = this.f9255m;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(j.h(i4, i5, "index: ", ", size: "));
        }
        if (i4 == h.n(this)) {
            return removeLast();
        }
        if (i4 == 0) {
            return removeFirst();
        }
        h();
        int iG = g(this.f9253k + i4);
        Object[] objArr = this.f9254l;
        Object obj = objArr[iG];
        if (i4 < (this.f9255m >> 1)) {
            int i6 = this.f9253k;
            if (iG >= i6) {
                f.s(i6 + 1, i6, iG, objArr, objArr);
            } else {
                f.s(1, 0, iG, objArr, objArr);
                Object[] objArr2 = this.f9254l;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i7 = this.f9253k;
                f.s(i7 + 1, i7, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f9254l;
            int i8 = this.f9253k;
            objArr3[i8] = null;
            this.f9253k = d(i8);
        } else {
            int iG2 = g(h.n(this) + this.f9253k);
            if (iG <= iG2) {
                Object[] objArr4 = this.f9254l;
                f.s(iG, iG + 1, iG2 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f9254l;
                f.s(iG, iG + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f9254l;
                objArr6[objArr6.length - 1] = objArr6[0];
                f.s(0, 1, iG2 + 1, objArr6, objArr6);
            }
            this.f9254l[iG2] = null;
        }
        this.f9255m--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i4;
        int iG = g(c() + this.f9253k);
        int length = this.f9253k;
        if (length < iG) {
            while (length < iG) {
                if (i.a(obj, this.f9254l[length])) {
                    i4 = this.f9253k;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iG) {
            return -1;
        }
        int length2 = this.f9254l.length;
        while (length < length2) {
            if (i.a(obj, this.f9254l[length])) {
                i4 = this.f9253k;
            } else {
                length++;
            }
        }
        for (int i5 = 0; i5 < iG; i5++) {
            if (i.a(obj, this.f9254l[i5])) {
                length = i5 + this.f9254l.length;
                i4 = this.f9253k;
            }
        }
        return -1;
        return length - i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return c() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i4;
        int iG = g(this.f9255m + this.f9253k);
        int i5 = this.f9253k;
        if (i5 < iG) {
            length = iG - 1;
            if (i5 <= length) {
                while (!i.a(obj, this.f9254l[length])) {
                    if (length != i5) {
                        length--;
                    }
                }
                i4 = this.f9253k;
                return length - i4;
            }
            return -1;
        }
        if (i5 > iG) {
            for (int i6 = iG - 1; -1 < i6; i6--) {
                if (i.a(obj, this.f9254l[i6])) {
                    length = i6 + this.f9254l.length;
                    i4 = this.f9253k;
                    return length - i4;
                }
            }
            Object[] objArr = this.f9254l;
            i.e(objArr, "<this>");
            length = objArr.length - 1;
            int i7 = this.f9253k;
            if (i7 <= length) {
                while (!i.a(obj, this.f9254l[length])) {
                    if (length != i7) {
                        length--;
                    }
                }
                i4 = this.f9253k;
                return length - i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i4) {
        return i(i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iG;
        i.e(collection, "elements");
        boolean z4 = false;
        z4 = false;
        z4 = false;
        if (!isEmpty() && this.f9254l.length != 0) {
            int iG2 = g(this.f9255m + this.f9253k);
            int i4 = this.f9253k;
            if (i4 < iG2) {
                iG = i4;
                while (i4 < iG2) {
                    Object obj = this.f9254l[i4];
                    if (collection.contains(obj)) {
                        z4 = true;
                    } else {
                        this.f9254l[iG] = obj;
                        iG++;
                    }
                    i4++;
                }
                Object[] objArr = this.f9254l;
                i.e(objArr, "<this>");
                Arrays.fill(objArr, iG, iG2, (Object) null);
            } else {
                int length = this.f9254l.length;
                boolean z5 = false;
                int i5 = i4;
                while (i4 < length) {
                    Object[] objArr2 = this.f9254l;
                    Object obj2 = objArr2[i4];
                    objArr2[i4] = null;
                    if (collection.contains(obj2)) {
                        z5 = true;
                    } else {
                        this.f9254l[i5] = obj2;
                        i5++;
                    }
                    i4++;
                }
                iG = g(i5);
                for (int i6 = 0; i6 < iG2; i6++) {
                    Object[] objArr3 = this.f9254l;
                    Object obj3 = objArr3[i6];
                    objArr3[i6] = null;
                    if (collection.contains(obj3)) {
                        z5 = true;
                    } else {
                        this.f9254l[iG] = obj3;
                        iG = d(iG);
                    }
                }
                z4 = z5;
            }
            if (z4) {
                h();
                this.f9255m = e(iG - this.f9253k);
            }
        }
        return z4;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        h();
        Object[] objArr = this.f9254l;
        int i4 = this.f9253k;
        Object obj = objArr[i4];
        objArr[i4] = null;
        this.f9253k = d(i4);
        this.f9255m = c() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        h();
        int iG = g(h.n(this) + this.f9253k);
        Object[] objArr = this.f9254l;
        Object obj = objArr[iG];
        objArr[iG] = null;
        this.f9255m = c() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i5) {
        k.a(i4, i5, this.f9255m);
        int i6 = i5 - i4;
        if (i6 == 0) {
            return;
        }
        if (i6 == this.f9255m) {
            clear();
            return;
        }
        if (i6 == 1) {
            i(i4);
            return;
        }
        h();
        if (i4 < this.f9255m - i5) {
            int iG = g(this.f9253k + (i4 - 1));
            int iG2 = g(this.f9253k + (i5 - 1));
            while (i4 > 0) {
                int i7 = iG + 1;
                int iMin = Math.min(i4, Math.min(i7, iG2 + 1));
                Object[] objArr = this.f9254l;
                int i8 = iG2 - iMin;
                int i9 = iG - iMin;
                f.s(i8 + 1, i9 + 1, i7, objArr, objArr);
                iG = e(i9);
                iG2 = e(i8);
                i4 -= iMin;
            }
            int iG3 = g(this.f9253k + i6);
            f(this.f9253k, iG3);
            this.f9253k = iG3;
        } else {
            int iG4 = g(this.f9253k + i5);
            int iG5 = g(this.f9253k + i4);
            int i10 = this.f9255m;
            while (true) {
                i10 -= i5;
                if (i10 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f9254l;
                i5 = Math.min(i10, Math.min(objArr2.length - iG4, objArr2.length - iG5));
                Object[] objArr3 = this.f9254l;
                int i11 = iG4 + i5;
                f.s(iG5, iG4, i11, objArr3, objArr3);
                iG4 = g(i11);
                iG5 = g(iG5 + i5);
            }
            int iG6 = g(this.f9255m + this.f9253k);
            f(e(iG6 - i6), iG6);
        }
        this.f9255m -= i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iG;
        i.e(collection, "elements");
        boolean z4 = false;
        z4 = false;
        z4 = false;
        if (!isEmpty() && this.f9254l.length != 0) {
            int iG2 = g(this.f9255m + this.f9253k);
            int i4 = this.f9253k;
            if (i4 < iG2) {
                iG = i4;
                while (i4 < iG2) {
                    Object obj = this.f9254l[i4];
                    if (collection.contains(obj)) {
                        this.f9254l[iG] = obj;
                        iG++;
                    } else {
                        z4 = true;
                    }
                    i4++;
                }
                Object[] objArr = this.f9254l;
                i.e(objArr, "<this>");
                Arrays.fill(objArr, iG, iG2, (Object) null);
            } else {
                int length = this.f9254l.length;
                boolean z5 = false;
                int i5 = i4;
                while (i4 < length) {
                    Object[] objArr2 = this.f9254l;
                    Object obj2 = objArr2[i4];
                    objArr2[i4] = null;
                    if (collection.contains(obj2)) {
                        this.f9254l[i5] = obj2;
                        i5++;
                    } else {
                        z5 = true;
                    }
                    i4++;
                }
                iG = g(i5);
                for (int i6 = 0; i6 < iG2; i6++) {
                    Object[] objArr3 = this.f9254l;
                    Object obj3 = objArr3[i6];
                    objArr3[i6] = null;
                    if (collection.contains(obj3)) {
                        this.f9254l[iG] = obj3;
                        iG = d(iG);
                    } else {
                        z5 = true;
                    }
                }
                z4 = z5;
            }
            if (z4) {
                h();
                this.f9255m = e(iG - this.f9253k);
            }
        }
        return z4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        int iC = c();
        if (i4 < 0 || i4 >= iC) {
            throw new IndexOutOfBoundsException(j.h(i4, iC, "index: ", ", size: "));
        }
        int iG = g(this.f9253k + i4);
        Object[] objArr = this.f9254l;
        Object obj2 = objArr[iG];
        objArr[iG] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[c()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        i(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        i.e(objArr, "array");
        int length = objArr.length;
        int i4 = this.f9255m;
        if (length < i4) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i4);
            i.c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iG = g(this.f9255m + this.f9253k);
        int i5 = this.f9253k;
        if (i5 < iG) {
            f.t(i5, iG, 2, this.f9254l, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f9254l;
            f.s(0, this.f9253k, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f9254l;
            f.s(objArr3.length - this.f9253k, 0, iG, objArr3, objArr);
        }
        int i6 = this.f9255m;
        if (i6 < objArr.length) {
            objArr[i6] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        i.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        h();
        b(collection.size() + c());
        a(g(c() + this.f9253k), collection);
        return true;
    }
}
