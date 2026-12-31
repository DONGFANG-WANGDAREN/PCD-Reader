package R;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1437b;

    public f(long j4, long j5) {
        if (j5 == 0) {
            this.f1436a = 0L;
            this.f1437b = 1L;
        } else {
            this.f1436a = j4;
            this.f1437b = j5;
        }
    }

    public final String toString() {
        return this.f1436a + "/" + this.f1437b;
    }
}
