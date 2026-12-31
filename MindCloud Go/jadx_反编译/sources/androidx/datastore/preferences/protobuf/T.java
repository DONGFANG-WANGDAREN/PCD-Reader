package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class T extends AbstractC0138b implements RandomAccess {
    public static final T n = new T(new Object[0], 0, false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object[] f3680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3681m;

    public T(Object[] objArr, int i4, boolean z4) {
        this.f3701k = z4;
        this.f3680l = objArr;
        this.f3681m = i4;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i4 = this.f3681m;
        Object[] objArr = this.f3680l;
        if (i4 == objArr.length) {
            this.f3680l = Arrays.copyOf(objArr, ((i4 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f3680l;
        int i5 = this.f3681m;
        this.f3681m = i5 + 1;
        objArr2[i5] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(int i4) {
        if (i4 < 0 || i4 >= this.f3681m) {
            throw new IndexOutOfBoundsException("Index:" + i4 + ", Size:" + this.f3681m);
        }
    }

    public final T c(int i4) {
        if (i4 >= this.f3681m) {
            return new T(Arrays.copyOf(this.f3680l, i4), this.f3681m, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        b(i4);
        return this.f3680l[i4];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0138b, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        a();
        b(i4);
        Object[] objArr = this.f3680l;
        Object obj = objArr[i4];
        int i5 = this.f3681m;
        if (i4 < i5 - 1) {
            System.arraycopy(objArr, i4 + 1, objArr, i4, (i5 - i4) - 1);
        }
        this.f3681m--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        a();
        b(i4);
        Object[] objArr = this.f3680l;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3681m;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i5;
        a();
        if (i4 >= 0 && i4 <= (i5 = this.f3681m)) {
            Object[] objArr = this.f3680l;
            if (i5 < objArr.length) {
                System.arraycopy(objArr, i4, objArr, i4 + 1, i5 - i4);
            } else {
                Object[] objArr2 = new Object[((i5 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i4);
                System.arraycopy(this.f3680l, i4, objArr2, i4 + 1, this.f3681m - i4);
                this.f3680l = objArr2;
            }
            this.f3680l[i4] = obj;
            this.f3681m++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("Index:" + i4 + ", Size:" + this.f3681m);
    }
}
