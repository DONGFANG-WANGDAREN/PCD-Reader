package U;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2098c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2100f;
    public C0078c g = C0078c.f2173c;

    static {
        A2.j.m(0, 1, 2, 3, 4);
    }

    public final long a(int i4, int i5) {
        C0076a c0076aA = this.g.a(i4);
        if (c0076aA.f2164a != -1) {
            return c0076aA.f2168f[i5];
        }
        return -9223372036854775807L;
    }

    public final int b(long j4) {
        C0076a c0076aA;
        int i4;
        C0078c c0078c = this.g;
        long j5 = this.d;
        int i5 = c0078c.f2174a;
        if (j4 != Long.MIN_VALUE && (j5 == -9223372036854775807L || j4 < j5)) {
            int i6 = 0;
            while (i6 < i5) {
                c0078c.a(i6).getClass();
                c0078c.a(i6).getClass();
                if (0 > j4 && ((i4 = (c0076aA = c0078c.a(i6)).f2164a) == -1 || c0076aA.a(-1) < i4)) {
                    break;
                }
                i6++;
            }
            if (i6 < i5) {
                if (j5 != -9223372036854775807L) {
                    c0078c.a(i6).getClass();
                    if (0 <= j5) {
                    }
                }
                return i6;
            }
        }
        return -1;
    }

    public final int c(long j4) {
        C0078c c0078c = this.g;
        int i4 = c0078c.f2174a;
        int i5 = i4 - 1;
        if (i5 == i4 - 1) {
            c0078c.a(i5).getClass();
        }
        while (i5 >= 0 && j4 != Long.MIN_VALUE) {
            c0078c.a(i5).getClass();
            if (j4 >= 0) {
                break;
            }
            i5--;
        }
        if (i5 >= 0) {
            C0076a c0076aA = c0078c.a(i5);
            int i6 = c0076aA.f2164a;
            if (i6 != -1) {
                for (int i7 = 0; i7 < i6; i7++) {
                    int i8 = c0076aA.f2167e[i7];
                    if (i8 != 0 && i8 != 1) {
                    }
                }
            }
            return i5;
        }
        return -1;
    }

    public final long d(int i4) {
        this.g.a(i4).getClass();
        return 0L;
    }

    public final int e(int i4) {
        return this.g.a(i4).a(-1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Q.class.equals(obj.getClass())) {
            return false;
        }
        Q q4 = (Q) obj;
        return Objects.equals(this.f2096a, q4.f2096a) && Objects.equals(this.f2097b, q4.f2097b) && this.f2098c == q4.f2098c && this.d == q4.d && this.f2099e == q4.f2099e && this.f2100f == q4.f2100f && Objects.equals(this.g, q4.g);
    }

    public final boolean f(int i4) {
        C0078c c0078c = this.g;
        int i5 = c0078c.f2174a;
        if (i4 != i5 - 1 || i4 != i5 - 1) {
            return false;
        }
        c0078c.a(i4).getClass();
        return false;
    }

    public final boolean g(int i4) {
        this.g.a(i4).getClass();
        return false;
    }

    public final void h(Object obj, Object obj2, int i4, long j4, long j5, C0078c c0078c, boolean z4) {
        this.f2096a = obj;
        this.f2097b = obj2;
        this.f2098c = i4;
        this.d = j4;
        this.f2099e = j5;
        this.g = c0078c;
        this.f2100f = z4;
    }

    public final int hashCode() {
        Object obj = this.f2096a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f2097b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f2098c) * 31;
        long j4 = this.d;
        int i4 = (iHashCode2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f2099e;
        return this.g.hashCode() + ((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.f2100f ? 1 : 0)) * 31);
    }
}
