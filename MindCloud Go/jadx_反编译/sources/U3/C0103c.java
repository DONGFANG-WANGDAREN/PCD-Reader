package U3;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: U3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0103c extends AbstractC0101a {
    public final Thread n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final H f2370o;

    public C0103c(p106z3.h hVar, Thread thread, H h5) {
        super(hVar, true);
        this.n = thread;
        this.f2370o = h5;
    }

    @Override // U3.X
    public final void m(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.n;
        if (K3.i.a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
