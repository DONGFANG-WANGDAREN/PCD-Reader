package U3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: U3.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0125z extends Z3.q {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2410o = AtomicIntegerFieldUpdater.newUpdater(C0125z.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // Z3.q, U3.X
    public final void m(Object obj) {
        n(obj);
    }

    @Override // Z3.q, U3.X
    public final void n(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f2410o;
            int i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                Z3.a.h(AbstractC0121v.h(obj), p000a.a.U(this.n));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
