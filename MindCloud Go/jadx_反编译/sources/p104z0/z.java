package p104z0;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f9397c = new z(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9399b;

    public z(long j4, long j5) {
        this.f9398a = j4;
        this.f9399b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z.class == obj.getClass()) {
            z zVar = (z) obj;
            if (this.f9398a == zVar.f9398a && this.f9399b == zVar.f9399b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f9398a) * 31) + ((int) this.f9399b);
    }

    public final String toString() {
        return "[timeUs=" + this.f9398a + ", position=" + this.f9399b + "]";
    }
}
