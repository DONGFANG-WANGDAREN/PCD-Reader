package U0;

import X.s;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F f2320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f2321c;
    public g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2323f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2325i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f2327k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2328l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2329m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f2319a = new e(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public T2.d f2326j = new T2.d(14, false);

    public void a(long j4) {
        this.g = j4;
    }

    public abstract long b(s sVar);

    public abstract boolean c(s sVar, long j4, T2.d dVar);

    public void d(boolean z4) {
        if (z4) {
            this.f2326j = new T2.d(14, false);
            this.f2323f = 0L;
            this.f2324h = 0;
        } else {
            this.f2324h = 1;
        }
        this.f2322e = -1L;
        this.g = 0L;
    }
}
