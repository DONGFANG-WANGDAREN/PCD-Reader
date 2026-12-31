package p091v2;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: v2.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0371k extends C0363c implements ListIterator {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0372l f8978o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0371k(C0372l c0372l) {
        super(c0372l);
        this.f8978o = c0372l;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C0372l c0372l = this.f8978o;
        boolean zIsEmpty = c0372l.isEmpty();
        b().add(obj);
        c0372l.f8985p.f8933o++;
        if (zIsEmpty) {
            c0372l.a();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.f8947l;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0371k(C0372l c0372l, int i4) {
        super(c0372l, ((List) c0372l.f8982l).listIterator(i4));
        this.f8978o = c0372l;
    }
}
