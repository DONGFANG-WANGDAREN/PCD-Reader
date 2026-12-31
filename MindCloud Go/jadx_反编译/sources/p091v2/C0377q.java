package p091v2;

import java.io.Serializable;
import java.util.Arrays;
import p087u2.d;

/* JADX INFO: renamed from: v2.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0377q extends Z implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f8992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Z f8993l;

    public C0377q(d dVar, Z z4) {
        this.f8992k = dVar;
        this.f8993l = z4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        d dVar = this.f8992k;
        return this.f8993l.compare(dVar.apply(obj), dVar.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0377q) {
            C0377q c0377q = (C0377q) obj;
            if (this.f8992k.equals(c0377q.f8992k) && this.f8993l.equals(c0377q.f8993l)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8992k, this.f8993l});
    }

    public final String toString() {
        return this.f8993l + ".onResultOf(" + this.f8992k + ")";
    }
}
