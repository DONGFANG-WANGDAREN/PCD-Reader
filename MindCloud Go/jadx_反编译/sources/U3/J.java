package U3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class J extends I implements InterfaceC0124y {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Executor f2351m;

    public J(Executor executor) {
        this.f2351m = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f2351m;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // U3.r
    public final void d(p106z3.h hVar, Runnable runnable) {
        try {
            this.f2351m.execute(runnable);
        } catch (RejectedExecutionException e5) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e5);
            O o4 = (O) hVar.c(C0118s.f2397l);
            if (o4 != null) {
                o4.b(cancellationException);
            }
            b4.e eVar = B.f2342a;
            b4.d.f4387m.d(hVar, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof J) && ((J) obj).f2351m == this.f2351m;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f2351m);
    }

    @Override // U3.r
    public final String toString() {
        return this.f2351m.toString();
    }
}
