package p091v2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractC0373m implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f8905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f8906l;

    public E(Object obj, Object obj2) {
        this.f8905k = obj;
        this.f8906l = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f8905k;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f8906l;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
