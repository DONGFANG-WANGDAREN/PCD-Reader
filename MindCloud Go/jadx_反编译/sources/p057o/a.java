package p057o;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Iterator, L3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7651k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7652l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7653m;
    public final /* synthetic */ int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f7654o;

    public a(int i4) {
        this.f7651k = i4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7652l < this.f7651k;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objE;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f7652l;
        switch (this.n) {
            case 0:
                objE = ((e) this.f7654o).e(i4);
                break;
            case 1:
                objE = ((e) this.f7654o).h(i4);
                break;
            default:
                objE = ((f) this.f7654o).f7663l[i4];
                break;
        }
        this.f7652l++;
        this.f7653m = true;
        return objE;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f7653m) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i4 = this.f7652l - 1;
        this.f7652l = i4;
        switch (this.n) {
            case 0:
                ((e) this.f7654o).f(i4);
                break;
            case 1:
                ((e) this.f7654o).f(i4);
                break;
            default:
                ((f) this.f7654o).a(i4);
                break;
        }
        this.f7651k--;
        this.f7653m = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(f fVar) {
        this(fVar.f7664m);
        this.n = 2;
        this.f7654o = fVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(e eVar, int i4) {
        this(eVar.f7677m);
        this.n = i4;
        switch (i4) {
            case 1:
                this.f7654o = eVar;
                this(eVar.f7677m);
                break;
            default:
                this.f7654o = eVar;
                break;
        }
    }
}
