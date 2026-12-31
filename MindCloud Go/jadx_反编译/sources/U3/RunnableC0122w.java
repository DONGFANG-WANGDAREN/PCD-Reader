package U3;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: U3.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0122w extends G implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final RunnableC0122w f2408t;
    public static final long u;

    static {
        Long l3;
        RunnableC0122w runnableC0122w = new RunnableC0122w();
        f2408t = runnableC0122w;
        runnableC0122w.k(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l3 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l3 = 1000L;
        }
        u = timeUnit.toNanos(l3.longValue());
    }

    @Override // U3.H
    public final Thread j() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f2408t.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // U3.G
    public final void o(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.o(runnable);
    }

    public final synchronized void q() {
        int i4 = debugStatus;
        if (i4 == 2 || i4 == 3) {
            debugStatus = 3;
            G.f2345q.set(this, null);
            G.f2346r.set(this, null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0.f2374a.set(this);
        try {
            synchronized (this) {
                int i4 = debugStatus;
                if (i4 == 2 || i4 == 3) {
                    _thread = null;
                    q();
                    if (p()) {
                        return;
                    }
                    j();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j4 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jM = m();
                    if (jM == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j4 == Long.MAX_VALUE) {
                            j4 = u + jNanoTime;
                        }
                        long j5 = j4 - jNanoTime;
                        if (j5 <= 0) {
                            _thread = null;
                            q();
                            if (p()) {
                                return;
                            }
                            j();
                            return;
                        }
                        if (jM > j5) {
                            jM = j5;
                        }
                    } else {
                        j4 = Long.MAX_VALUE;
                    }
                    if (jM > 0) {
                        int i5 = debugStatus;
                        if (i5 == 2 || i5 == 3) {
                            _thread = null;
                            q();
                            if (p()) {
                                return;
                            }
                            j();
                            return;
                        }
                        LockSupport.parkNanos(this, jM);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            q();
            if (!p()) {
                j();
            }
            throw th;
        }
    }

    @Override // U3.G, U3.H
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // U3.r
    public final String toString() {
        return "DefaultExecutor";
    }
}
