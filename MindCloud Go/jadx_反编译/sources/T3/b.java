package T3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, L3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2008k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2009l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2010m;
    public Q3.c n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2011o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ c f2012p;

    public b(c cVar) {
        this.f2012p = cVar;
        int length = cVar.f2013a.length();
        if (length < 0) {
            throw new IllegalArgumentException(A2.j.j("Cannot coerce value to an empty range: maximum ", length, " is less than minimum 0."));
        }
        length = length >= 0 ? 0 : length;
        this.f2009l = length;
        this.f2010m = length;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x0068  */
    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    public final void a() {
        p097w3.c cVar;
        int iIntValue;
        int i4;
        Q3.c cVar2;
        c cVar3 = this.f2012p;
        CharSequence charSequence = cVar3.f2013a;
        int i5 = this.f2010m;
        if (i5 < 0) {
            this.f2008k = 0;
            this.n = null;
            return;
        }
        int i6 = cVar3.f2014b;
        if (i6 > 0) {
            int i7 = this.f2011o + 1;
            this.f2011o = i7;
            if (i7 >= i6) {
                this.n = new Q3.c(this.f2009l, o.V(charSequence), 1);
                this.f2010m = -1;
            } else if (i5 > charSequence.length() && (cVar = (p097w3.c) cVar3.f2015c.invoke(charSequence, Integer.valueOf(this.f2010m))) != null) {
                iIntValue = ((Number) cVar.f9080k).intValue();
                int iIntValue2 = ((Number) cVar.f9081l).intValue();
                i4 = this.f2009l;
                if (iIntValue <= Integer.MIN_VALUE) {
                    cVar2 = Q3.c.n;
                } else {
                    cVar2 = new Q3.c(i4, iIntValue - 1, 1);
                }
                this.n = cVar2;
                int i8 = iIntValue + iIntValue2;
                this.f2009l = i8;
                this.f2010m = i8 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.n = new Q3.c(this.f2009l, o.V(charSequence), 1);
                this.f2010m = -1;
            }
        } else if (i5 > charSequence.length()) {
            this.n = new Q3.c(this.f2009l, o.V(charSequence), 1);
            this.f2010m = -1;
        } else {
            iIntValue = ((Number) cVar.f9080k).intValue();
            int iIntValue3 = ((Number) cVar.f9081l).intValue();
            i4 = this.f2009l;
            if (iIntValue <= Integer.MIN_VALUE) {
                cVar2 = Q3.c.n;
            } else {
                cVar2 = new Q3.c(i4, iIntValue - 1, 1);
            }
            this.n = cVar2;
            int i9 = iIntValue + iIntValue3;
            this.f2009l = i9;
            this.f2010m = i9 + (iIntValue3 == 0 ? 1 : 0);
        }
        this.f2008k = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2008k == -1) {
            a();
        }
        return this.f2008k == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2008k == -1) {
            a();
        }
        if (this.f2008k == 0) {
            throw new NoSuchElementException();
        }
        Q3.c cVar = this.n;
        K3.i.c(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.n = null;
        this.f2008k = -1;
        return cVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
