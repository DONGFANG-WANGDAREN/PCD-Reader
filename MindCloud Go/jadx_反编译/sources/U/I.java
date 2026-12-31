package U;

/* JADX INFO: loaded from: classes.dex */
public abstract class I extends Exception {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f2081l;

    static {
        A2.j.m(0, 1, 2, 3, 4);
        X.G.G(5);
    }

    public I(String str, Throwable th, int i4, long j4) {
        super(str, th);
        this.f2080k = i4;
        this.f2081l = j4;
    }
}
