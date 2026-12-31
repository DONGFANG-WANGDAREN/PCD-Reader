package p087u2;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f8660k;

    public f(List list) {
        this.f8660k = list;
    }

    @Override // p087u2.e
    public final boolean apply(Object obj) {
        int i4 = 0;
        while (true) {
            List list = this.f8660k;
            if (i4 >= list.size()) {
                return true;
            }
            if (!((e) list.get(i4)).apply(obj)) {
                return false;
            }
            i4++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f8660k.equals(((f) obj).f8660k);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8660k.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z4 = true;
        for (Object obj : this.f8660k) {
            if (!z4) {
                sb.append(',');
            }
            sb.append(obj);
            z4 = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
