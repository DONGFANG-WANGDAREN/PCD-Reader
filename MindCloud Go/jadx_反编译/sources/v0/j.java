package v0;

import X.AbstractC0126a;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends Handler implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f8869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f8870m;
    public i n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public IOException f8871o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8872p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Thread f8873q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f8874r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f8875s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ n f8876t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, Looper looper, k kVar, i iVar, int i4, long j4) {
        super(looper);
        this.f8876t = nVar;
        this.f8869l = kVar;
        this.n = iVar;
        this.f8868k = i4;
        this.f8870m = j4;
    }

    public final void a(boolean z4) {
        this.f8875s = z4;
        this.f8871o = null;
        if (hasMessages(1)) {
            this.f8874r = true;
            removeMessages(1);
            if (!z4) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.f8874r = true;
                    this.f8869l.e();
                    Thread thread = this.f8873q;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z4) {
            this.f8876t.f8880l = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            i iVar = this.n;
            iVar.getClass();
            iVar.g(this.f8869l, jElapsedRealtime, jElapsedRealtime - this.f8870m, true);
            this.n = null;
        }
    }

    public final void b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j4 = jElapsedRealtime - this.f8870m;
        i iVar = this.n;
        iVar.getClass();
        iVar.e(this.f8869l, jElapsedRealtime, j4, this.f8872p);
        this.f8871o = null;
        n nVar = this.f8876t;
        p094w0.a aVar = nVar.f8879k;
        j jVar = nVar.f8880l;
        jVar.getClass();
        aVar.execute(jVar);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f8875s) {
            return;
        }
        int i4 = message.what;
        if (i4 == 1) {
            b();
            return;
        }
        if (i4 == 4) {
            throw ((Error) message.obj);
        }
        this.f8876t.f8880l = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j4 = jElapsedRealtime - this.f8870m;
        i iVar = this.n;
        iVar.getClass();
        if (this.f8874r) {
            iVar.g(this.f8869l, jElapsedRealtime, j4, false);
            return;
        }
        int i5 = message.what;
        if (i5 == 2) {
            try {
                iVar.w(this.f8869l, jElapsedRealtime, j4);
                return;
            } catch (RuntimeException e5) {
                AbstractC0126a.f("LoadTask", "Unexpected exception handling load completed", e5);
                this.f8876t.f8881m = new m(e5);
                return;
            }
        }
        if (i5 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f8871o = iOException;
        int i6 = this.f8872p + 1;
        this.f8872p = i6;
        h1.e eVarD = iVar.d(this.f8869l, jElapsedRealtime, j4, iOException, i6);
        int i7 = eVarD.f5957a;
        if (i7 == 3) {
            this.f8876t.f8881m = this.f8871o;
            return;
        }
        if (i7 != 2) {
            if (i7 == 1) {
                this.f8872p = 1;
            }
            long jMin = eVarD.f5958b;
            if (jMin == -9223372036854775807L) {
                jMin = Math.min((this.f8872p - 1) * 1000, 5000);
            }
            n nVar = this.f8876t;
            p000a.a.u(nVar.f8880l == null);
            nVar.f8880l = this;
            if (jMin > 0) {
                sendEmptyMessageDelayed(1, jMin);
            } else {
                b();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z4;
        try {
            synchronized (this) {
                z4 = this.f8874r;
                this.f8873q = Thread.currentThread();
            }
            if (!z4) {
                Trace.beginSection("load:".concat(this.f8869l.getClass().getSimpleName()));
                try {
                    this.f8869l.load();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.f8873q = null;
                Thread.interrupted();
            }
            if (this.f8875s) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e5) {
            if (this.f8875s) {
                return;
            }
            obtainMessage(3, e5).sendToTarget();
        } catch (Exception e6) {
            if (this.f8875s) {
                return;
            }
            AbstractC0126a.f("LoadTask", "Unexpected exception loading stream", e6);
            obtainMessage(3, new m(e6)).sendToTarget();
        } catch (OutOfMemoryError e7) {
            if (this.f8875s) {
                return;
            }
            AbstractC0126a.f("LoadTask", "OutOfMemory error loading stream", e7);
            obtainMessage(3, new m(e7)).sendToTarget();
        } catch (Error e8) {
            if (!this.f8875s) {
                AbstractC0126a.f("LoadTask", "Unexpected error loading stream", e8);
                obtainMessage(4, e8).sendToTarget();
            }
            throw e8;
        }
    }
}
