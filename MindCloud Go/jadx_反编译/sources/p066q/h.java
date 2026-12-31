package p066q;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import k2.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements Future {
    public static final boolean n = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Logger f7968o = Logger.getLogger(h.class.getName());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f7969p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Object f7970q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile Object f7971k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile d f7972l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile g f7973m;

    static {
        a fVar;
        try {
            fVar = new e(AtomicReferenceFieldUpdater.newUpdater(g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(g.class, g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, g.class, "m"), AtomicReferenceFieldUpdater.newUpdater(h.class, d.class, "l"), AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "k"));
            th = null;
        } catch (Throwable th) {
            th = th;
            fVar = new f();
        }
        f7969p = fVar;
        if (th != null) {
            f7968o.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f7970q = new Object();
    }

    public static void b(h hVar) {
        g gVar;
        d dVar;
        do {
            gVar = hVar.f7973m;
        } while (!f7969p.f(hVar, gVar, g.f7965c));
        while (gVar != null) {
            Thread thread = gVar.f7966a;
            if (thread != null) {
                gVar.f7966a = null;
                LockSupport.unpark(thread);
            }
            gVar = gVar.f7967b;
        }
        do {
            dVar = hVar.f7972l;
        } while (!f7969p.d(hVar, dVar, d.f7957c));
        d dVar2 = null;
        while (dVar != null) {
            d dVar3 = dVar.f7959b;
            dVar.f7959b = dVar2;
            dVar2 = dVar;
            dVar = dVar3;
        }
        while (dVar2 != null) {
            d dVar4 = dVar2.f7959b;
            Runnable runnable = dVar2.f7958a;
            try {
                throw null;
            } catch (RuntimeException e5) {
                f7968o.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor null", (Throwable) e5);
                dVar2 = dVar4;
            }
        }
    }

    public static Object c(Object obj) throws ExecutionException {
        if (obj instanceof b) {
            Throwable th = ((b) obj).f7956a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof c) {
            ((c) obj).getClass();
            throw new ExecutionException((Throwable) null);
        }
        if (obj == f7970q) {
            return null;
        }
        return obj;
    }

    public static Object d(h hVar) {
        Object obj;
        boolean z4 = false;
        while (true) {
            try {
                obj = hVar.get();
                break;
            } catch (InterruptedException unused) {
                z4 = true;
            } catch (Throwable th) {
                if (z4) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object objD = d(this);
            sb.append("SUCCESS, result=[");
            sb.append(objD == this ? "this future" : String.valueOf(objD));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e5) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e5.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e6) {
            sb.append("FAILURE, cause=[");
            sb.append(e6.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z4) {
        b bVar;
        Object obj = this.f7971k;
        if (obj != null) {
            return false;
        }
        if (n) {
            bVar = new b(new CancellationException("Future.cancel() was called."), z4);
        } else {
            bVar = z4 ? b.f7954b : b.f7955c;
        }
        if (!f7969p.e(this, obj, bVar)) {
            return false;
        }
        b(this);
        return true;
    }

    public final void e(g gVar) {
        gVar.f7966a = null;
        while (true) {
            g gVar2 = this.f7973m;
            if (gVar2 == g.f7965c) {
                return;
            }
            g gVar3 = null;
            while (gVar2 != null) {
                g gVar4 = gVar2.f7967b;
                if (gVar2.f7966a != null) {
                    gVar3 = gVar2;
                } else if (gVar3 != null) {
                    gVar3.f7967b = gVar4;
                    if (gVar3.f7966a == null) {
                    }
                } else if (!f7969p.f(this, gVar2, gVar4)) {
                }
                gVar2 = gVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j4, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        g gVar = g.f7965c;
        long nanos = timeUnit.toNanos(j4);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f7971k;
        if (obj != null) {
            return c(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            g gVar2 = this.f7973m;
            if (gVar2 != gVar) {
                g gVar3 = new g();
                while (true) {
                    a aVar = f7969p;
                    aVar.y(gVar3, gVar2);
                    if (aVar.f(this, gVar2, gVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                e(gVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f7971k;
                            if (obj2 != null) {
                                return c(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        e(gVar3);
                        break;
                    }
                    gVar2 = this.f7973m;
                    if (gVar2 == gVar) {
                    }
                }
            }
            return c(this.f7971k);
        }
        while (nanos > 0) {
            Object obj3 = this.f7971k;
            if (obj3 != null) {
                return c(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strC = "Waited " + j4 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strC2 = a.c(strC, " (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z4 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strC3 = strC2 + jConvert + " " + lowerCase;
                if (z4) {
                    strC3 = a.c(strC3, ",");
                }
                strC2 = a.c(strC3, " ");
            }
            if (z4) {
                strC2 = strC2 + nanos2 + " nanoseconds ";
            }
            strC = a.c(strC2, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(a.c(strC, " but future completed as timeout expired"));
        }
        throw new TimeoutException(strC + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f7971k instanceof b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f7971k != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f7971k instanceof b) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e5) {
                str = "Exception thrown from implementation: " + e5.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        g gVar = g.f7965c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f7971k;
            if (obj2 != null) {
                return c(obj2);
            }
            g gVar2 = this.f7973m;
            if (gVar2 != gVar) {
                g gVar3 = new g();
                do {
                    a aVar = f7969p;
                    aVar.y(gVar3, gVar2);
                    if (aVar.f(this, gVar2, gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f7971k;
                            } else {
                                e(gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return c(obj);
                    }
                    gVar2 = this.f7973m;
                } while (gVar2 != gVar);
            }
            return c(this.f7971k);
        }
        throw new InterruptedException();
    }
}
