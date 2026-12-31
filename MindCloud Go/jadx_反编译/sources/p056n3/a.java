package p056n3;

import K3.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7594b;

    public a(String str, String str2) {
        i.e(str, "code");
        this.f7593a = str;
        this.f7594b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(a.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        a aVar = (a) obj;
        return k2.a.k(this.f7593a, aVar.f7593a) && k2.a.k(this.f7594b, aVar.f7594b);
    }

    public final int hashCode() {
        return k2.a.l(this.f7594b) + ((k2.a.l(this.f7593a) + (a.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CacheRetrievalError(code=" + this.f7593a + ", message=" + this.f7594b + ")";
    }
}
