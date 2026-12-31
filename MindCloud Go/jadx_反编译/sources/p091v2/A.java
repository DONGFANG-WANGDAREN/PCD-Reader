package p091v2;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import p066q.a;

/* JADX INFO: loaded from: classes.dex */
public final class A extends Z implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Comparator[] f8899k;

    public A(C0377q c0377q, C0377q c0377q2) {
        this.f8899k = new Comparator[]{c0377q, c0377q2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i4 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f8899k;
            if (i4 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i4].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i4++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A) {
            return Arrays.equals(this.f8899k, ((A) obj).f8899k);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8899k);
    }

    public final String toString() {
        return a.f(new StringBuilder("Ordering.compound("), Arrays.toString(this.f8899k), ")");
    }
}
