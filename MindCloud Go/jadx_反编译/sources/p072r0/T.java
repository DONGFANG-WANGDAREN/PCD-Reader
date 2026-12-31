package p072r0;

/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8116b;

    public T(int i4, boolean z4) {
        this.f8115a = i4;
        this.f8116b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || T.class != obj.getClass()) {
            return false;
        }
        T t4 = (T) obj;
        return this.f8115a == t4.f8115a && this.f8116b == t4.f8116b;
    }

    public final int hashCode() {
        return (this.f8115a * 31) + (this.f8116b ? 1 : 0);
    }
}
