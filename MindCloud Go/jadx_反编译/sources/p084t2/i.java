package p084t2;

import U.C0092q;
import java.util.concurrent.CancellationException;
import p021e2.s;
import p032h0.f;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8531a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f8532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8533c;
    public volatile boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Exception f8535f;

    public i() {
        f fVar = new f();
        fVar.f5786l = new Object();
        this.f8532b = fVar;
    }

    public final Object a() {
        Object obj;
        synchronized (this.f8531a) {
            try {
                if (!this.f8533c) {
                    throw new IllegalStateException("Task is not yet complete");
                }
                if (this.d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f8535f;
                if (exc != null) {
                    throw new c(exc);
                }
                obj = this.f8534e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final boolean b() {
        boolean z4;
        synchronized (this.f8531a) {
            try {
                z4 = false;
                if (this.f8533c && !this.d && this.f8535f == null) {
                    z4 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    public final void c(Exception exc) {
        s.e(exc, "Exception must not be null");
        synchronized (this.f8531a) {
            e();
            this.f8533c = true;
            this.f8535f = exc;
        }
        this.f8532b.g(this);
    }

    public final void d(Object obj) {
        synchronized (this.f8531a) {
            e();
            this.f8533c = true;
            this.f8534e = obj;
        }
        this.f8532b.g(this);
    }

    public final void e() {
        boolean z4;
        Exception exc;
        String strConcat;
        if (this.f8533c) {
            int i4 = C0092q.f2275k;
            synchronized (this.f8531a) {
                z4 = this.f8533c;
            }
            if (!z4) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            synchronized (this.f8531a) {
                exc = this.f8535f;
            }
            if (exc != null) {
                strConcat = "failure";
            } else if (b()) {
                strConcat = "result ".concat(String.valueOf(a()));
            } else {
                strConcat = this.d ? "cancellation" : "unknown issue";
            }
        }
    }

    public final void f() {
        synchronized (this.f8531a) {
            try {
                if (this.f8533c) {
                    this.f8532b.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
