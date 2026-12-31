package X;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2729c;
    public final ThreadLocal d = new ThreadLocal();

    public E(long j4) {
        f(j4);
    }

    public final synchronized long a(long j4) {
        if (j4 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!e()) {
                long jLongValue = this.f2727a;
                if (jLongValue == 9223372036854775806L) {
                    Long l3 = (Long) this.d.get();
                    l3.getClass();
                    jLongValue = l3.longValue();
                }
                this.f2728b = jLongValue - j4;
                notifyAll();
            }
            this.f2729c = j4;
            return j4 + this.f2728b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long b(long j4) {
        if (j4 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j5 = this.f2729c;
            if (j5 != -9223372036854775807L) {
                String str = G.f2730a;
                long jU = G.U(j5, 90000L, 1000000L, RoundingMode.DOWN);
                long j6 = (4294967296L + jU) / 8589934592L;
                long j7 = ((j6 - 1) * 8589934592L) + j4;
                long j8 = (j6 * 8589934592L) + j4;
                j4 = Math.abs(j7 - jU) < Math.abs(j8 - jU) ? j7 : j8;
            }
            long j9 = j4;
            String str2 = G.f2730a;
            return a(G.U(j9, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long c(long j4) {
        if (j4 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j5 = this.f2729c;
            if (j5 != -9223372036854775807L) {
                String str = G.f2730a;
                long jU = G.U(j5, 90000L, 1000000L, RoundingMode.DOWN);
                long j6 = jU / 8589934592L;
                long j7 = (j6 * 8589934592L) + j4;
                j4 = j7 >= jU ? j7 : ((j6 + 1) * 8589934592L) + j4;
            }
            long j8 = j4;
            String str2 = G.f2730a;
            return a(G.U(j8, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long d() {
        long j4;
        j4 = this.f2727a;
        if (j4 == Long.MAX_VALUE || j4 == 9223372036854775806L) {
            j4 = -9223372036854775807L;
        }
        return j4;
    }

    public final synchronized boolean e() {
        return this.f2728b != -9223372036854775807L;
    }

    public final synchronized void f(long j4) {
        this.f2727a = j4;
        this.f2728b = j4 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f2729c = -9223372036854775807L;
    }

    public final synchronized void g(long j4, boolean z4) {
        try {
            p000a.a.u(this.f2727a == 9223372036854775806L);
            if (e()) {
                return;
            }
            if (z4) {
                this.d.set(Long.valueOf(j4));
            } else {
                while (!e()) {
                    wait();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
