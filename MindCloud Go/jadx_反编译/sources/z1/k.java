package z1;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9428a;

    public k(List list) {
        this.f9428a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !k.class.equals(obj.getClass())) {
            return false;
        }
        return this.f9428a.equals(((k) obj).f9428a);
    }

    public final int hashCode() {
        return this.f9428a.hashCode();
    }

    public final String toString() {
        return p100x3.g.w((Collection) this.f9428a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
