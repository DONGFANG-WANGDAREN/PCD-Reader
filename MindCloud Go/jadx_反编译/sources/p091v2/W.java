package p091v2;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class W extends AbstractC0375o implements Serializable {
    public final transient Map n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public transient int f8933o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public transient V f8934p;

    public W(Map map) {
        a.i(map.isEmpty());
        this.n = map;
    }

    @Override // p091v2.AbstractC0375o
    public final Map c() {
        Map map = this.n;
        if (map instanceof NavigableMap) {
            return new C0366f(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new C0369i(this, (SortedMap) map) : new C0364d(this, map);
    }

    @Override // p091v2.AbstractC0375o
    public final Set d() {
        Map map = this.n;
        if (map instanceof NavigableMap) {
            return new C0367g(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new C0370j(this, (SortedMap) map) : new C0365e(this, map);
    }

    public final void f() {
        Map map = this.n;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f8933o = 0;
    }

    public final Collection g() {
        return (List) this.f8934p.get();
    }
}
