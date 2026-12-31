package U3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class N extends T {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2354f = AtomicIntegerFieldUpdater.newUpdater(N.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final S f2355e;

    public N(S s4) {
        this.f2355e = s4;
    }

    @Override // U3.T
    public final boolean k() {
        return true;
    }

    @Override // U3.T
    public final void l(Throwable th) {
        if (f2354f.compareAndSet(this, 0, 1)) {
            this.f2355e.invoke(th);
        }
    }
}
