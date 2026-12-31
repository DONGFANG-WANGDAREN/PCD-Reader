package p006b0;

/* JADX INFO: renamed from: b0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0170e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4188c = -9223372036854775807L;
    public long d = -9223372036854775807L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4190f = -9223372036854775807L;
    public long g = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4193j = 0.97f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4192i = 1.03f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4194k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f4195l = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4189e = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4191h = -9223372036854775807L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4196m = -9223372036854775807L;
    public long n = -9223372036854775807L;

    public C0170e(long j4, long j5) {
        this.f4186a = j4;
        this.f4187b = j5;
    }

    public final void a() {
        long j4;
        long j5 = this.f4188c;
        if (j5 != -9223372036854775807L) {
            j4 = this.d;
            if (j4 == -9223372036854775807L) {
                long j6 = this.f4190f;
                if (j6 != -9223372036854775807L && j5 < j6) {
                    j5 = j6;
                }
                j4 = this.g;
                if (j4 == -9223372036854775807L || j5 <= j4) {
                    j4 = j5;
                }
            }
        } else {
            j4 = -9223372036854775807L;
        }
        if (this.f4189e == j4) {
            return;
        }
        this.f4189e = j4;
        this.f4191h = j4;
        this.f4196m = -9223372036854775807L;
        this.n = -9223372036854775807L;
        this.f4195l = -9223372036854775807L;
    }
}
