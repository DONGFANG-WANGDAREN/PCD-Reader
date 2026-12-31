package U;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0089n f2085a;

    static {
        new SparseBooleanArray();
        p000a.a.u(!false);
        X.G.G(0);
    }

    public K(C0089n c0089n) {
        this.f2085a = c0089n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof K) {
            return this.f2085a.equals(((K) obj).f2085a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2085a.f2206a.hashCode();
    }
}
