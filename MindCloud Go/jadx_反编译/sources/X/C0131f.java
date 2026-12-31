package X;

import android.os.SystemClock;

/* JADX INFO: renamed from: X.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0131f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f2763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2764b;

    public C0131f() {
        this(B.f2723a);
    }

    public final synchronized void a() {
        boolean z4 = false;
        while (!this.f2764b) {
            try {
                this.f2763a.getClass();
                wait();
            } catch (InterruptedException unused) {
                z4 = true;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
    }

    public final synchronized boolean b(long j4) {
        try {
            if (j4 <= 0) {
                return this.f2764b;
            }
            this.f2763a.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = j4 + jElapsedRealtime;
            if (j5 < jElapsedRealtime) {
                a();
            } else {
                boolean z4 = false;
                while (!this.f2764b && jElapsedRealtime < j5) {
                    try {
                        this.f2763a.getClass();
                        wait(j5 - jElapsedRealtime);
                    } catch (InterruptedException unused) {
                        z4 = true;
                    }
                    this.f2763a.getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                }
                if (z4) {
                    Thread.currentThread().interrupt();
                }
            }
            return this.f2764b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean c() {
        if (this.f2764b) {
            return false;
        }
        this.f2764b = true;
        notifyAll();
        return true;
    }

    public C0131f(B b5) {
        this.f2763a = b5;
    }
}
