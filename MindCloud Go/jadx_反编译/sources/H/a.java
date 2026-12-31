package H;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f503c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f505f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f507i;

    public final float a(long j4) {
        long j5 = this.f504e;
        if (j4 < j5) {
            return 0.0f;
        }
        long j6 = this.g;
        if (j6 < 0 || j4 < j6) {
            return c.b((j4 - j5) / this.f501a, 0.0f, 1.0f) * 0.5f;
        }
        float f3 = this.f506h;
        return (c.b((j4 - j6) / this.f507i, 0.0f, 1.0f) * f3) + (1.0f - f3);
    }
}
