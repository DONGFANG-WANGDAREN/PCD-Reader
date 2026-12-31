package p056n3;

import java.util.List;
import k2.a;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f7595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f7596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f7597c;

    public b(c cVar, a aVar, List list) {
        this.f7595a = cVar;
        this.f7596b = aVar;
        this.f7597c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(b.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        b bVar = (b) obj;
        return a.k(this.f7595a, bVar.f7595a) && a.k(this.f7596b, bVar.f7596b) && a.k(this.f7597c, bVar.f7597c);
    }

    public final int hashCode() {
        return a.l(this.f7597c) + ((a.l(this.f7596b) + ((a.l(this.f7595a) + (b.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CacheRetrievalResult(type=" + this.f7595a + ", error=" + this.f7596b + ", paths=" + this.f7597c + ")";
    }
}
