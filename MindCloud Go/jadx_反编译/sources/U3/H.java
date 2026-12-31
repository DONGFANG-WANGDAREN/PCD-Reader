package U3;

/* JADX INFO: loaded from: classes.dex */
public abstract class H extends r {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f2348p = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f2349m;
    public boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p100x3.e f2350o;

    public final void h(boolean z4) {
        long j4 = this.f2349m - (z4 ? 4294967296L : 1L);
        this.f2349m = j4;
        if (j4 <= 0 && this.n) {
            shutdown();
        }
    }

    public abstract Thread j();

    public final void k(boolean z4) {
        this.f2349m = (z4 ? 4294967296L : 1L) + this.f2349m;
        if (z4) {
            return;
        }
        this.n = true;
    }

    public abstract long m();

    public final boolean n() {
        p100x3.e eVar = this.f2350o;
        if (eVar == null) {
            return false;
        }
        A a4 = (A) (eVar.isEmpty() ? null : eVar.removeFirst());
        if (a4 == null) {
            return false;
        }
        a4.run();
        return true;
    }

    public abstract void shutdown();
}
