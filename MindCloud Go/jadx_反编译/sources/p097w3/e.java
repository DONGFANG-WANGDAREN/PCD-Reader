package p097w3;

import K3.i;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f9083k;

    public /* synthetic */ e(Object obj) {
        this.f9083k = obj;
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof d) {
            return ((d) obj).f9082k;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return i.a(this.f9083k, ((e) obj).f9083k);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f9083k;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f9083k;
        if (obj instanceof d) {
            return ((d) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
