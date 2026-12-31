package p006b0;

import X.G;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o0 f4293c;
    public static final o0 d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4295b;

    static {
        o0 o0Var = new o0(0L, 0L);
        new o0(Long.MAX_VALUE, Long.MAX_VALUE);
        f4293c = new o0(Long.MAX_VALUE, 0L);
        new o0(0L, Long.MAX_VALUE);
        d = o0Var;
    }

    public o0(long j4, long j5) {
        a.i(j4 >= 0);
        a.i(j5 >= 0);
        this.f4294a = j4;
        this.f4295b = j5;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0082 A[RETURN] */
    public final long a(long j4, long j5, long j6) {
        long j7 = this.f4294a;
        long j8 = this.f4295b;
        if (j7 == 0 && j8 == 0) {
            return j4;
        }
        String str = G.f2730a;
        long j9 = j4 - j7;
        long j10 = (((j7 ^ j4) > 0L ? 1 : ((j7 ^ j4) == 0L ? 0 : -1)) >= 0) | (((j4 ^ j9) > 0L ? 1 : ((j4 ^ j9) == 0L ? 0 : -1)) >= 0) ? j9 : ((j9 >>> 63) ^ 1) + Long.MAX_VALUE;
        if ((j10 == Long.MIN_VALUE && j9 != Long.MIN_VALUE) || (j10 == Long.MAX_VALUE && j9 != Long.MAX_VALUE)) {
            j10 = Long.MIN_VALUE;
        }
        long jA = G.a(j4, j8);
        boolean z4 = j10 <= j5 && j5 <= jA;
        boolean z5 = j10 <= j6 && j6 <= jA;
        if (z4 && z5) {
            if (Math.abs(j5 - j4) <= Math.abs(j6 - j4)) {
                return j5;
            }
            return j6;
        }
        if (!z4) {
            if (z5) {
                return j6;
            }
            return j10;
        }
        return j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o0.class == obj.getClass()) {
            o0 o0Var = (o0) obj;
            if (this.f4294a == o0Var.f4294a && this.f4295b == o0Var.f4295b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f4294a) * 31) + ((int) this.f4295b);
    }
}
