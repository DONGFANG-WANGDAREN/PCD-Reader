package U3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public abstract class G extends H implements InterfaceC0124y {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2345q = AtomicReferenceFieldUpdater.newUpdater(G.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2346r = AtomicReferenceFieldUpdater.newUpdater(G.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2347s = AtomicIntegerFieldUpdater.newUpdater(G.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // U3.r
    public final void d(p106z3.h hVar, Runnable runnable) {
        o(runnable);
    }

    @Override // U3.H
    public final long m() {
        Runnable runnable;
        if (!n()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2345q;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                runnable = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Z3.m) {
                    Z3.m mVar = (Z3.m) obj;
                    Object objD = mVar.d();
                    if (objD != Z3.m.g) {
                        runnable = (Runnable) objD;
                        break;
                    }
                    Z3.m mVarC = mVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                } else {
                    if (obj == AbstractC0121v.f2402b) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            runnable = (Runnable) obj;
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                }
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            p100x3.e eVar = this.f2350o;
            if (((eVar == null || eVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = f2345q.get(this);
                if (obj2 == null) {
                } else if (obj2 instanceof Z3.m) {
                    long j4 = Z3.m.f3304f.get((Z3.m) obj2);
                    if (((int) (1073741823 & j4)) != ((int) ((j4 & 1152921503533105152L) >> 30))) {
                        return 0L;
                    }
                } else if (obj2 == AbstractC0121v.f2402b) {
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void o(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2345q;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f2347s.get(this) == 0) {
                if (obj == null) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == null);
                } else if (obj instanceof Z3.m) {
                    Z3.m mVar = (Z3.m) obj;
                    int iA = mVar.a(runnable);
                    if (iA == 0) {
                        break;
                    }
                    if (iA == 1) {
                        Z3.m mVarC = mVar.c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (iA != 2) {
                    }
                } else if (obj != AbstractC0121v.f2402b) {
                    Z3.m mVar2 = new Z3.m(8, true);
                    mVar2.a((Runnable) obj);
                    mVar2.a(runnable);
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, mVar2)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                }
            }
            RunnableC0122w.f2408t.o(runnable);
            return;
        }
        Thread threadJ = j();
        if (Thread.currentThread() != threadJ) {
            LockSupport.unpark(threadJ);
        }
    }

    public final boolean p() {
        p100x3.e eVar = this.f2350o;
        if (eVar != null ? eVar.isEmpty() : true) {
            Object obj = f2345q.get(this);
            if (obj != null) {
                if (obj instanceof Z3.m) {
                    long j4 = Z3.m.f3304f.get((Z3.m) obj);
                    return ((int) (1073741823 & j4)) == ((int) ((j4 & 1152921503533105152L) >> 30));
                }
                if (obj == AbstractC0121v.f2402b) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // U3.H
    public void shutdown() {
        f0.f2374a.set(null);
        f2347s.set(this, 1);
        Y.a aVar = AbstractC0121v.f2402b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2345q;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, aVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof Z3.m) {
                ((Z3.m) obj).b();
                break;
            } else {
                if (obj == aVar) {
                    break;
                }
                Z3.m mVar = new Z3.m(8, true);
                mVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, mVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (m() <= 0) {
        }
        System.nanoTime();
    }
}
