package Z3;

import U3.AbstractC0123x;
import U3.InterfaceC0124y;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class g extends U3.r implements InterfaceC0124y {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3294q = AtomicIntegerFieldUpdater.newUpdater(g.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final U3.r f3295m;
    public final int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final k f3296o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f3297p;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public g(U3.r rVar, int i4) {
        if ((rVar instanceof InterfaceC0124y ? (InterfaceC0124y) rVar : null) == null) {
            int i5 = AbstractC0123x.f2409a;
        }
        this.f3295m = rVar;
        this.n = i4;
        this.f3296o = new k();
        this.f3297p = new Object();
    }

    @Override // U3.r
    public final void d(p106z3.h hVar, Runnable runnable) {
        this.f3296o.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3294q;
        if (atomicIntegerFieldUpdater.get(this) < this.n) {
            synchronized (this.f3297p) {
                if (atomicIntegerFieldUpdater.get(this) >= this.n) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable runnableH = h();
                if (runnableH == null) {
                    return;
                }
                this.f3295m.d(this, new B.a(this, runnableH, 7, false));
            }
        }
    }

    public final Runnable h() {
        while (true) {
            Runnable runnable = (Runnable) this.f3296o.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f3297p) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3294q;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f3296o.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // U3.r
    public final String toString() {
        return this.f3295m + ".limitedParallelism(" + this.n + ')';
    }
}
