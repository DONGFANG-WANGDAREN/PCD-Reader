package U3;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class P extends CancellationException {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final transient X f2356k;

    public P(String str, Throwable th, X x) {
        super(str);
        this.f2356k = x;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p2 = (P) obj;
        return K3.i.a(p2.getMessage(), getMessage()) && K3.i.a(p2.f2356k, this.f2356k) && K3.i.a(p2.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        K3.i.b(message);
        int iHashCode = (this.f2356k.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f2356k;
    }
}
