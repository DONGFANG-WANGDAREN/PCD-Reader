package p015d0;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Exception f4720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4721b = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4722c = -9223372036854775807L;

    public final void a(Exception exc) throws Exception {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f4720a == null) {
            this.f4720a = exc;
        }
        if (this.f4721b == -9223372036854775807L && G.f4723c0.get() <= 0) {
            this.f4721b = 200 + jElapsedRealtime;
        }
        long j4 = this.f4721b;
        if (j4 == -9223372036854775807L || jElapsedRealtime < j4) {
            this.f4722c = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = this.f4720a;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = this.f4720a;
        this.f4720a = null;
        this.f4721b = -9223372036854775807L;
        this.f4722c = -9223372036854775807L;
        throw exc3;
    }
}
