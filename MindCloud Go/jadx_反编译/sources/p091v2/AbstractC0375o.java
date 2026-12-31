package p091v2;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: v2.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0375o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient Set f8988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient Collection f8989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public transient Map f8990m;

    public Map a() {
        Map map = this.f8990m;
        if (map != null) {
            return map;
        }
        Map mapC = c();
        this.f8990m = mapC;
        return mapC;
    }

    public boolean b(Object obj) {
        Iterator it = a().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map c();

    public abstract Set d();

    public Set e() {
        Set set = this.f8988k;
        if (set != null) {
            return set;
        }
        Set setD = d();
        this.f8988k = setD;
        return setD;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0375o) {
            return a().equals(((AbstractC0375o) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
