package p097w3;

import K3.i;
import io.sentry.SentryEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Throwable f9082k;

    public d(Throwable th) {
        i.e(th, SentryEvent.JsonKeys.EXCEPTION);
        this.f9082k = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return i.a(this.f9082k, ((d) obj).f9082k);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9082k.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f9082k + ')';
    }
}
