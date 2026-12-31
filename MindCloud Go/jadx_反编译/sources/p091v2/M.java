package p091v2;

import A2.j;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class M extends D implements Set {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f8916m = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient I f8917l;

    public static int h(int i4) {
        int iMax = Math.max(i4, 2);
        if (iMax >= 751619276) {
            a.h("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static M i(int i4, Object... objArr) {
        if (i4 == 0) {
            return h0.f8967t;
        }
        if (i4 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new n0(obj);
        }
        int iH = h(i4);
        Object[] objArr2 = new Object[iH];
        int i5 = iH - 1;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i4; i8++) {
            Object obj2 = objArr[i8];
            if (obj2 == null) {
                throw new NullPointerException(j.i(i8, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iQ = r.q(iHashCode);
            while (true) {
                int i9 = iQ & i5;
                Object obj3 = objArr2[i9];
                if (obj3 == null) {
                    objArr[i7] = obj2;
                    objArr2[i9] = obj2;
                    i6 += iHashCode;
                    i7++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iQ++;
            }
        }
        Arrays.fill(objArr, i7, i4, (Object) null);
        if (i7 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new n0(obj4);
        }
        if (h(i7) < iH / 2) {
            return i(i7, objArr);
        }
        int length = objArr.length;
        if (i7 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i7);
        }
        return new h0(i6, i5, i7, objArr, objArr2);
    }

    public static M j(Collection collection) {
        if ((collection instanceof M) && !(collection instanceof SortedSet)) {
            M m4 = (M) collection;
            if (!m4.f()) {
                return m4;
            }
        }
        Object[] array = collection.toArray();
        return i(array.length, array);
    }

    @Override // p091v2.D
    public I a() {
        I i4 = this.f8917l;
        if (i4 != null) {
            return i4;
        }
        I iK = k();
        this.f8917l = iK;
        return iK;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof M) && (this instanceof h0)) {
            M m4 = (M) obj;
            m4.getClass();
            if ((m4 instanceof h0) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return r.g(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return r.k(this);
    }

    public I k() {
        Object[] array = toArray(D.f8904k);
        G g = I.f8912l;
        return I.h(array.length, array);
    }
}
