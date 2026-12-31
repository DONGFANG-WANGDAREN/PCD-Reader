package U3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class Q extends X {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f2357m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q() {
        super(true);
        boolean z4 = true;
        C(null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X.f2366l;
        InterfaceC0110j interfaceC0110j = (InterfaceC0110j) atomicReferenceFieldUpdater.get(this);
        C0111k c0111k = interfaceC0110j instanceof C0111k ? (C0111k) interfaceC0110j : null;
        if (c0111k == null) {
            z4 = false;
            break;
        }
        X xJ = c0111k.j();
        while (!xJ.x()) {
            InterfaceC0110j interfaceC0110j2 = (InterfaceC0110j) atomicReferenceFieldUpdater.get(xJ);
            C0111k c0111k2 = interfaceC0110j2 instanceof C0111k ? (C0111k) interfaceC0110j2 : null;
            if (c0111k2 == null) {
                z4 = false;
                break;
            }
            xJ = c0111k2.j();
        }
        this.f2357m = z4;
    }

    @Override // U3.X
    public final boolean x() {
        return this.f2357m;
    }

    @Override // U3.X
    public final boolean y() {
        return true;
    }
}
