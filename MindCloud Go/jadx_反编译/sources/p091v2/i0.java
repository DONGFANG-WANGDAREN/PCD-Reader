package p091v2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends Z implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Z f8974k;

    public i0(Z z4) {
        this.f8974k = z4;
    }

    @Override // p091v2.Z
    public final Z a() {
        return this.f8974k;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f8974k.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i0) {
            return this.f8974k.equals(((i0) obj).f8974k);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f8974k.hashCode();
    }

    public final String toString() {
        return this.f8974k + ".reverse()";
    }
}
