package p091v2;

import V.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class I extends D implements List, RandomAccess {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final G f8912l = new G(a0.f8942o, 0);

    public static a0 h(int i4, Object[] objArr) {
        return i4 == 0 ? a0.f8942o : new a0(i4, objArr);
    }

    public static F i() {
        return new F(4);
    }

    public static I j(Collection collection) {
        if (!(collection instanceof D)) {
            Object[] array = collection.toArray();
            r.b(array.length, array);
            return h(array.length, array);
        }
        I iA = ((D) collection).a();
        if (!iA.f()) {
            return iA;
        }
        Object[] array2 = iA.toArray(D.f8904k);
        return h(array2.length, array2);
    }

    public static a0 k(Object[] objArr) {
        if (objArr.length == 0) {
            return a0.f8942o;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        r.b(objArr2.length, objArr2);
        return h(objArr2.length, objArr2);
    }

    public static a0 m(Long l3, Long l4, Long l5, Long l6, Long l7) {
        Object[] objArr = {l3, l4, l5, l6, l7};
        r.b(5, objArr);
        return h(5, objArr);
    }

    public static a0 n(Object obj) {
        Object[] objArr = {obj};
        r.b(1, objArr);
        return h(1, objArr);
    }

    public static a0 o(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        r.b(2, objArr);
        return h(2, objArr);
    }

    public static a0 p(Comparator comparator, List list) {
        comparator.getClass();
        if (list == null) {
            Iterator it = list.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            list = arrayList;
        }
        Object[] array = list.toArray();
        r.b(array.length, array);
        Arrays.sort(array, comparator);
        return h(array.length, array);
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p091v2.D
    public int b(int i4, Object[] objArr) {
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            objArr[i4 + i5] = get(i5);
        }
        return i4 + size;
    }

    @Override // p091v2.D, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && i.h(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i4 = 0; i4 < size; i4++) {
                        if (i.h(get(i4), list.get(i4))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p091v2.D
    /* JADX INFO: renamed from: g */
    public final p0 iterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i4 = 1;
        for (int i5 = 0; i5 < size; i5++) {
            i4 = ~(~(get(i5).hashCode() + (i4 * 31)));
        }
        return i4;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            if (obj.equals(get(i4))) {
                return i4;
            }
        }
        return -1;
    }

    @Override // p091v2.D, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final G listIterator(int i4) {
        a.r(i4, size());
        return isEmpty() ? f8912l : new G(this, i4);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public I subList(int i4, int i5) {
        a.s(i4, i5, size());
        int i6 = i5 - i4;
        if (i6 == size()) {
            return this;
        }
        return i6 == 0 ? a0.f8942o : new H(this, i4, i6);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        throw new UnsupportedOperationException();
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p091v2.D
    public final I a() {
        return this;
    }
}
