package Q3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Iterator, L3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f1419k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f1420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1421m;
    public long n;

    public e(long j4, long j5, long j6) {
        this.f1419k = j6;
        this.f1420l = j5;
        boolean z4 = false;
        if (j6 <= 0 ? j4 >= j5 : j4 <= j5) {
            z4 = true;
        }
        this.f1421m = z4;
        this.n = z4 ? j4 : j5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1421m;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j4 = this.n;
        if (j4 != this.f1420l) {
            this.n = this.f1419k + j4;
        } else {
            if (!this.f1421m) {
                throw new NoSuchElementException();
            }
            this.f1421m = false;
        }
        return Long.valueOf(j4);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
