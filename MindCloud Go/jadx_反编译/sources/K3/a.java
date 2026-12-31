package K3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class a implements Iterator, L3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f883m;

    public /* synthetic */ a(int i4, Object obj) {
        this.f881k = i4;
        this.f883m = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f881k) {
            case 0:
                return this.f882l < ((Object[]) this.f883m).length;
            default:
                return this.f882l < ((p100x3.c) this.f883m).a();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f881k) {
            case 0:
                try {
                    Object[] objArr = (Object[]) this.f883m;
                    int i4 = this.f882l;
                    this.f882l = i4 + 1;
                    return objArr[i4];
                } catch (ArrayIndexOutOfBoundsException e5) {
                    this.f882l--;
                    throw new NoSuchElementException(e5.getMessage());
                }
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                p100x3.c cVar = (p100x3.c) this.f883m;
                int i5 = this.f882l;
                this.f882l = i5 + 1;
                return cVar.get(i5);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f881k) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
