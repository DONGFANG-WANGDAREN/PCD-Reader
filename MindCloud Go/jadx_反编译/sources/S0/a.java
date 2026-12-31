package S0;

import p104z0.x;
import p104z0.y;
import p104z0.z;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h, y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1757c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f1759f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f1761i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1762j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1763k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f1764l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f1765m;

    public a(long j4, long j5, int i4, int i5, boolean z4, boolean z5) {
        this.f1755a = j4;
        this.f1756b = j5;
        this.f1757c = i5 == -1 ? 1 : i5;
        this.f1758e = i4;
        this.g = z4;
        this.f1760h = z5;
        if (j4 == -1) {
            this.d = -1L;
            this.f1759f = -9223372036854775807L;
        } else {
            long j6 = j4 - j5;
            this.d = j6;
            this.f1759f = (Math.max(0L, j6) * 8000000) / ((long) i4);
        }
        this.f1761i = j5;
        this.f1762j = i4;
        this.f1763k = i5;
        this.f1764l = z4;
        this.f1765m = j4 == -1 ? -1L : j4;
    }

    @Override // S0.h
    public final long a(long j4) {
        return (Math.max(0L, j4 - this.f1756b) * 8000000) / ((long) this.f1758e);
    }

    @Override // S0.h
    public final long b() {
        return this.f1765m;
    }

    @Override // p104z0.y
    public final boolean c() {
        return this.f1760h;
    }

    @Override // p104z0.y
    public final boolean d() {
        return this.d != -1 || this.g;
    }

    @Override // p104z0.y
    public final x e(long j4) {
        long j5 = this.d;
        long j6 = this.f1756b;
        if (j5 == -1 && !this.g) {
            z zVar = new z(0L, j6);
            return new x(zVar, zVar);
        }
        int i4 = this.f1758e;
        long j7 = this.f1757c;
        long jMin = (((((long) i4) * j4) / 8000000) / j7) * j7;
        if (j5 != -1) {
            jMin = Math.min(jMin, j5 - j7);
        }
        long jMax = Math.max(jMin, 0L) + j6;
        long jMax2 = (Math.max(0L, jMax - j6) * 8000000) / ((long) i4);
        z zVar2 = new z(jMax2, jMax);
        if (j5 != -1 && jMax2 < j4) {
            long j8 = jMax + j7;
            if (j8 < this.f1755a) {
                return new x(zVar2, new z((Math.max(0L, j8 - j6) * 8000000) / ((long) i4), j8));
            }
        }
        return new x(zVar2, zVar2);
    }

    @Override // S0.h
    public final int f() {
        return this.f1762j;
    }

    @Override // p104z0.y
    public final long g() {
        return this.f1759f;
    }
}
