package p006b0;

import U.J;
import X.B;
import X.G;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements Q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final B f4299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4301m;
    public long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public J f4302o = J.d;

    public p0(B b5) {
        this.f4299k = b5;
    }

    public final void b(long j4) {
        this.f4301m = j4;
        if (this.f4300l) {
            this.f4299k.getClass();
            this.n = SystemClock.elapsedRealtime();
        }
    }

    @Override // p006b0.Q
    public final void c(J j4) {
        if (this.f4300l) {
            b(e());
        }
        this.f4302o = j4;
    }

    @Override // p006b0.Q
    public final J d() {
        return this.f4302o;
    }

    @Override // p006b0.Q
    public final long e() {
        long j4 = this.f4301m;
        if (!this.f4300l) {
            return j4;
        }
        this.f4299k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.n;
        J j5 = this.f4302o;
        return (j5.f2082a == 1.0f ? G.M(jElapsedRealtime) : jElapsedRealtime * ((long) j5.f2084c)) + j4;
    }

    public final void f() {
        if (this.f4300l) {
            return;
        }
        this.f4299k.getClass();
        this.n = SystemClock.elapsedRealtime();
        this.f4300l = true;
    }
}
