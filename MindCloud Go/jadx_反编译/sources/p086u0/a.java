package p086u0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8537b;

    public a(long j4, long j5) {
        this.f8536a = j4;
        this.f8537b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8536a == aVar.f8536a && this.f8537b == aVar.f8537b;
    }

    public final int hashCode() {
        return (((int) this.f8536a) * 31) + ((int) this.f8537b);
    }
}
