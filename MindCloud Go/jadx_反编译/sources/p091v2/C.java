package p091v2;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f8901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8903c;

    public C(int i4) {
        r.d(i4, "initialCapacity");
        this.f8901a = new Object[i4];
        this.f8902b = 0;
    }

    public static int e(int i4, int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
        }
        if (i5 <= i4) {
            return i4;
        }
        int iHighestOneBit = i4 + (i4 >> 1) + 1;
        if (iHighestOneBit < i5) {
            iHighestOneBit = Integer.highestOneBit(i5 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public abstract C a(Object obj);

    public final void b(Object obj) {
        obj.getClass();
        d(1);
        Object[] objArr = this.f8901a;
        int i4 = this.f8902b;
        this.f8902b = i4 + 1;
        objArr[i4] = obj;
    }

    public final void c(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            d(collection.size());
            if (collection instanceof D) {
                this.f8902b = ((D) collection).b(this.f8902b, this.f8901a);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    public final void d(int i4) {
        Object[] objArr = this.f8901a;
        int iE = e(objArr.length, this.f8902b + i4);
        if (iE > objArr.length || this.f8903c) {
            this.f8901a = Arrays.copyOf(this.f8901a, iE);
            this.f8903c = false;
        }
    }
}
