package U;

import android.util.SparseBooleanArray;

/* JADX INFO: renamed from: U.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0089n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f2206a;

    public C0089n(SparseBooleanArray sparseBooleanArray) {
        this.f2206a = sparseBooleanArray;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0089n) {
            return this.f2206a.equals(((C0089n) obj).f2206a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2206a.hashCode();
    }
}
