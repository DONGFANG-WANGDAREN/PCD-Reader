package U;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2277b;

    static {
        X.G.G(0);
        X.G.G(1);
    }

    public r(String str, String str2) {
        this.f2276a = X.G.N(str);
        this.f2277b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (Objects.equals(this.f2276a, rVar.f2276a) && Objects.equals(this.f2277b, rVar.f2277b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f2277b.hashCode() * 31;
        String str = this.f2276a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
