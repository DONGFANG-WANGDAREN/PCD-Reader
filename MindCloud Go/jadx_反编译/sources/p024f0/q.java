package p024f0;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5306b;

    public q(long j4, long j5) {
        this.f5305a = j4;
        this.f5306b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q.class == obj.getClass()) {
            q qVar = (q) obj;
            if (this.f5305a == qVar.f5305a && this.f5306b == qVar.f5306b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f5305a) * 31) + ((int) this.f5306b);
    }
}
