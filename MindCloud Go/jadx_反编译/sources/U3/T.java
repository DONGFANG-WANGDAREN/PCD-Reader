package U3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class T extends Z3.j implements C, L {
    public X d;

    @Override // U3.L
    public final boolean a() {
        return true;
    }

    @Override // U3.C
    public final void b() {
        X xJ = j();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X.f2365k;
            Object obj = atomicReferenceFieldUpdater.get(xJ);
            if (obj instanceof T) {
                if (obj != this) {
                    return;
                }
                E e5 = AbstractC0121v.f2407i;
                while (!atomicReferenceFieldUpdater.compareAndSet(xJ, obj, e5)) {
                    if (atomicReferenceFieldUpdater.get(xJ) != obj) {
                    }
                }
                return;
            }
            if (!(obj instanceof L) || ((L) obj).d() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = Z3.j.f3298a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof Z3.o) {
                    Z3.j jVar = ((Z3.o) obj2).f3309a;
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                K3.i.c(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                Z3.j jVar2 = (Z3.j) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = Z3.j.f3300c;
                Z3.o oVar = (Z3.o) atomicReferenceFieldUpdater3.get(jVar2);
                if (oVar == null) {
                    oVar = new Z3.o(jVar2);
                    atomicReferenceFieldUpdater3.set(jVar2, oVar);
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, oVar)) {
                        jVar2.f();
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj2);
            }
        }
    }

    @Override // U3.L
    public final Y d() {
        return null;
    }

    public O getParent() {
        return j();
    }

    public final X j() {
        X x = this.d;
        if (x != null) {
            return x;
        }
        K3.i.g("job");
        throw null;
    }

    public abstract boolean k();

    public abstract void l(Throwable th);

    @Override // Z3.j
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0121v.c(this) + "[job@" + AbstractC0121v.c(j()) + ']';
    }
}
