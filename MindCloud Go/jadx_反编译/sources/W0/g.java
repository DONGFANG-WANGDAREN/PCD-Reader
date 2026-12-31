package W0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f2572k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte[] f2573l;

    public g(long j4, byte[] bArr) {
        this.f2572k = j4;
        this.f2573l = bArr;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f2572k, ((g) obj).f2572k);
    }
}
