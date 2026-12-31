package p091v2;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p000a.a;

/* JADX INFO: renamed from: v2.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0378s implements Iterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8994k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8995l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8996m;
    public final /* synthetic */ C0381v n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f8997o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0381v f8998p;

    public C0378s(C0381v c0381v, int i4) {
        this.f8997o = i4;
        this.f8998p = c0381v;
        this.n = c0381v;
        this.f8994k = c0381v.f9008o;
        this.f8995l = c0381v.isEmpty() ? -1 : 0;
        this.f8996m = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8995l >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object c0380u;
        C0381v c0381v = this.n;
        if (c0381v.f9008o != this.f8994k) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f8995l;
        this.f8996m = i4;
        switch (this.f8997o) {
            case 0:
                c0380u = this.f8998p.j()[i4];
                break;
            case 1:
                c0380u = new C0380u(this.f8998p, i4);
                break;
            default:
                c0380u = this.f8998p.k()[i4];
                break;
        }
        int i5 = this.f8995l + 1;
        if (i5 >= c0381v.f9009p) {
            i5 = -1;
        }
        this.f8995l = i5;
        return c0380u;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C0381v c0381v = this.n;
        if (c0381v.f9008o != this.f8994k) {
            throw new ConcurrentModificationException();
        }
        a.t("no calls to next() since the last call to remove()", this.f8996m >= 0);
        this.f8994k += 32;
        c0381v.remove(c0381v.j()[this.f8996m]);
        this.f8995l--;
        this.f8996m = -1;
    }
}
