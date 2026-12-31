package p057o;

import K3.i;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p062p.a;
import p100x3.f;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f7675k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object[] f7676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7677m;

    public j(int i4) {
        this.f7675k = i4 == 0 ? a.f7799a : new int[i4];
        this.f7676l = i4 == 0 ? a.f7800b : new Object[i4 << 1];
    }

    public final int a(Object obj) {
        int i4 = this.f7677m * 2;
        Object[] objArr = this.f7676l;
        if (obj == null) {
            for (int i5 = 1; i5 < i4; i5 += 2) {
                if (objArr[i5] == null) {
                    return i5 >> 1;
                }
            }
            return -1;
        }
        for (int i6 = 1; i6 < i4; i6 += 2) {
            if (obj.equals(objArr[i6])) {
                return i6 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i4, Object obj) {
        int i5 = this.f7677m;
        if (i5 == 0) {
            return -1;
        }
        int iA = a.a(i5, i4, this.f7675k);
        if (iA < 0 || i.a(obj, this.f7676l[iA << 1])) {
            return iA;
        }
        int i6 = iA + 1;
        while (i6 < i5 && this.f7675k[i6] == i4) {
            if (i.a(obj, this.f7676l[i6 << 1])) {
                return i6;
            }
            i6++;
        }
        for (int i7 = iA - 1; i7 >= 0 && this.f7675k[i7] == i4; i7--) {
            if (i.a(obj, this.f7676l[i7 << 1])) {
                return i7;
            }
        }
        return ~i6;
    }

    public final int c(Object obj) {
        return obj == null ? d() : b(obj.hashCode(), obj);
    }

    public final void clear() {
        if (this.f7677m > 0) {
            this.f7675k = a.f7799a;
            this.f7676l = a.f7800b;
            this.f7677m = 0;
        }
        if (this.f7677m > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d() {
        int i4 = this.f7677m;
        if (i4 == 0) {
            return -1;
        }
        int iA = a.a(i4, 0, this.f7675k);
        if (iA < 0 || this.f7676l[iA << 1] == null) {
            return iA;
        }
        int i5 = iA + 1;
        while (i5 < i4 && this.f7675k[i5] == 0) {
            if (this.f7676l[i5 << 1] == null) {
                return i5;
            }
            i5++;
        }
        for (int i6 = iA - 1; i6 >= 0 && this.f7675k[i6] == 0; i6--) {
            if (this.f7676l[i6 << 1] == null) {
                return i6;
            }
        }
        return ~i5;
    }

    public final Object e(int i4) {
        if (i4 < 0 || i4 >= this.f7677m) {
            throw new IllegalArgumentException(A2.j.i(i4, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return this.f7676l[i4 << 1];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof j) {
                int i4 = this.f7677m;
                if (i4 != ((j) obj).f7677m) {
                    return false;
                }
                j jVar = (j) obj;
                for (int i5 = 0; i5 < i4; i5++) {
                    Object objE = e(i5);
                    Object objH = h(i5);
                    Object obj2 = jVar.get(objE);
                    if (objH == null) {
                        if (obj2 != null || !jVar.containsKey(objE)) {
                            return false;
                        }
                    } else if (!objH.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f7677m != ((Map) obj).size()) {
                return false;
            }
            int i6 = this.f7677m;
            for (int i7 = 0; i7 < i6; i7++) {
                Object objE2 = e(i7);
                Object objH2 = h(i7);
                Object obj3 = ((Map) obj).get(objE2);
                if (objH2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objE2)) {
                        return false;
                    }
                } else if (!objH2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.f7677m)) {
            throw new IllegalArgumentException(A2.j.i(i4, "Expected index to be within 0..size()-1, but was ").toString());
        }
        Object[] objArr = this.f7676l;
        int i6 = i4 << 1;
        Object obj = objArr[i6 + 1];
        if (i5 <= 1) {
            clear();
            return obj;
        }
        int i7 = i5 - 1;
        int[] iArr = this.f7675k;
        if (iArr.length <= 8 || i5 >= iArr.length / 3) {
            if (i4 < i7) {
                int i8 = i4 + 1;
                f.r(i4, i8, i5, iArr, iArr);
                Object[] objArr2 = this.f7676l;
                f.s(i6, i8 << 1, i5 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f7676l;
            int i9 = i7 << 1;
            objArr3[i9] = null;
            objArr3[i9 + 1] = null;
        } else {
            int i10 = i5 > 8 ? i5 + (i5 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            i.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f7675k = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f7676l, i10 << 1);
            i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f7676l = objArrCopyOf;
            if (i5 != this.f7677m) {
                throw new ConcurrentModificationException();
            }
            if (i4 > 0) {
                f.r(0, 0, i4, iArr, this.f7675k);
                f.s(0, 0, i6, objArr, this.f7676l);
            }
            if (i4 < i7) {
                int i11 = i4 + 1;
                f.r(i4, i11, i5, iArr, this.f7675k);
                f.s(i6, i11 << 1, i5 << 1, objArr, this.f7676l);
            }
        }
        if (i5 != this.f7677m) {
            throw new ConcurrentModificationException();
        }
        this.f7677m = i7;
        return obj;
    }

    public final Object g(int i4, Object obj) {
        if (i4 < 0 || i4 >= this.f7677m) {
            throw new IllegalArgumentException(A2.j.i(i4, "Expected index to be within 0..size()-1, but was ").toString());
        }
        int i5 = (i4 << 1) + 1;
        Object[] objArr = this.f7676l;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }

    public Object get(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return this.f7676l[(iC << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iC = c(obj);
        return iC >= 0 ? this.f7676l[(iC << 1) + 1] : obj2;
    }

    public final Object h(int i4) {
        if (i4 < 0 || i4 >= this.f7677m) {
            throw new IllegalArgumentException(A2.j.i(i4, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return this.f7676l[(i4 << 1) + 1];
    }

    public final int hashCode() {
        int[] iArr = this.f7675k;
        Object[] objArr = this.f7676l;
        int i4 = this.f7677m;
        int i5 = 1;
        int i6 = 0;
        int iHashCode = 0;
        while (i6 < i4) {
            Object obj = objArr[i5];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i6];
            i6++;
            i5 += 2;
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.f7677m <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i4 = this.f7677m;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iB = obj != null ? b(iHashCode, obj) : d();
        if (iB >= 0) {
            int i5 = (iB << 1) + 1;
            Object[] objArr = this.f7676l;
            Object obj3 = objArr[i5];
            objArr[i5] = obj2;
            return obj3;
        }
        int i6 = ~iB;
        int[] iArr = this.f7675k;
        if (i4 >= iArr.length) {
            int i7 = 8;
            if (i4 >= 8) {
                i7 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i7 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
            i.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f7675k = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f7676l, i7 << 1);
            i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f7676l = objArrCopyOf;
            if (i4 != this.f7677m) {
                throw new ConcurrentModificationException();
            }
        }
        if (i6 < i4) {
            int[] iArr2 = this.f7675k;
            int i8 = i6 + 1;
            f.r(i8, i6, i4, iArr2, iArr2);
            Object[] objArr2 = this.f7676l;
            f.s(i8 << 1, i6 << 1, this.f7677m << 1, objArr2, objArr2);
        }
        int i9 = this.f7677m;
        if (i4 == i9) {
            int[] iArr3 = this.f7675k;
            if (i6 < iArr3.length) {
                iArr3[i6] = iHashCode;
                Object[] objArr3 = this.f7676l;
                int i10 = i6 << 1;
                objArr3[i10] = obj;
                objArr3[i10 + 1] = obj2;
                this.f7677m = i9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return f(iC);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC >= 0) {
            return g(iC, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f7677m;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f7677m * 28);
        sb.append('{');
        int i4 = this.f7677m;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            Object objE = e(i5);
            if (objE != sb) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objH = h(i5);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        i.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC < 0 || !i.a(obj2, h(iC))) {
            return false;
        }
        f(iC);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iC = c(obj);
        if (iC < 0 || !i.a(obj2, h(iC))) {
            return false;
        }
        g(iC, obj3);
        return true;
    }
}
