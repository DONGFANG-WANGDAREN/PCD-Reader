package p091v2;

import B.c;
import java.io.Serializable;

/* JADX INFO: renamed from: v2.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0382w extends Z implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f9013k;

    public C0382w(c cVar) {
        this.f9013k = cVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f9013k.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0382w) {
            return this.f9013k.equals(((C0382w) obj).f9013k);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9013k.hashCode();
    }

    public final String toString() {
        return this.f9013k.toString();
    }
}
