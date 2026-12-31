package p049m;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f7319k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f7320l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f7321m;
    public c n;

    public c(Object obj, Object obj2) {
        this.f7319k = obj;
        this.f7320l = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f7319k.equals(cVar.f7319k) && this.f7320l.equals(cVar.f7320l);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f7319k;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f7320l;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f7319k.hashCode() ^ this.f7320l.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f7319k + "=" + this.f7320l;
    }
}
