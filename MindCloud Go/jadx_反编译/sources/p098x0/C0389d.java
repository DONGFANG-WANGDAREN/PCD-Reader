package p098x0;

import java.util.Arrays;

/* JADX INFO: renamed from: x0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0389d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9107c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9109f;
    public final boolean[] g = new boolean[15];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9110h;

    public final boolean a() {
        return this.d > 15 && this.f9110h == 0;
    }

    public final void b(long j4) {
        long j5 = this.d;
        if (j5 == 0) {
            this.f9105a = j4;
        } else if (j5 == 1) {
            long j6 = j4 - this.f9105a;
            this.f9106b = j6;
            this.f9109f = j6;
            this.f9108e = 1L;
        } else {
            long j7 = j4 - this.f9107c;
            int i4 = (int) (j5 % 15);
            long jAbs = Math.abs(j7 - this.f9106b);
            boolean[] zArr = this.g;
            if (jAbs <= 1000000) {
                this.f9108e++;
                this.f9109f += j7;
                if (zArr[i4]) {
                    zArr[i4] = false;
                    this.f9110h--;
                }
            } else if (!zArr[i4]) {
                zArr[i4] = true;
                this.f9110h++;
            }
        }
        this.d++;
        this.f9107c = j4;
    }

    public final void c() {
        this.d = 0L;
        this.f9108e = 0L;
        this.f9109f = 0L;
        this.f9110h = 0;
        Arrays.fill(this.g, false);
    }
}
