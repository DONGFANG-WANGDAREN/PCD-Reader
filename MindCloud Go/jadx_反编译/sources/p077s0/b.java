package p077s0;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f8409k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f8410l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f8411m;

    public b(long j4, long j5) {
        this.f8409k = j4;
        this.f8410l = j5;
        this.f8411m = j4 - 1;
    }

    public final void b() {
        long j4 = this.f8411m;
        if (j4 < this.f8409k || j4 > this.f8410l) {
            throw new NoSuchElementException();
        }
    }

    @Override // p077s0.n
    public final boolean next() {
        long j4 = this.f8411m + 1;
        this.f8411m = j4;
        return !(j4 > this.f8410l);
    }
}
