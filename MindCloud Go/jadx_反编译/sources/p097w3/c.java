package p097w3;

import K3.i;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f9080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f9081l;

    public c(Object obj, Object obj2) {
        this.f9080k = obj;
        this.f9081l = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.f9080k, cVar.f9080k) && i.a(this.f9081l, cVar.f9081l);
    }

    public final int hashCode() {
        Object obj = this.f9080k;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f9081l;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f9080k + ", " + this.f9081l + ')';
    }
}
