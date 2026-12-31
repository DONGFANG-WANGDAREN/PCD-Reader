package p104z0;

import p066q.a;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f9395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f9396b;

    public x(z zVar, z zVar2) {
        this.f9395a = zVar;
        this.f9396b = zVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x.class == obj.getClass()) {
            x xVar = (x) obj;
            if (this.f9395a.equals(xVar.f9395a) && this.f9396b.equals(xVar.f9396b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f9396b.hashCode() + (this.f9395a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        z zVar = this.f9395a;
        sb.append(zVar);
        z zVar2 = this.f9396b;
        if (zVar.equals(zVar2)) {
            str = "";
        } else {
            str = ", " + zVar2;
        }
        return a.f(sb, str, "]");
    }
}
