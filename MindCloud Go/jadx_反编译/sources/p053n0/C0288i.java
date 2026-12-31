package p053n0;

import X.G;
import java.util.Locale;
import p095w1.g;

/* JADX INFO: renamed from: n0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0288i {
    public static final byte[] g = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f7426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7427c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f7429f;

    public C0288i(C0287h c0287h) {
        this.f7425a = c0287h.f7420a;
        this.f7426b = c0287h.f7421b;
        this.f7427c = c0287h.f7422c;
        this.d = c0287h.d;
        this.f7428e = c0287h.f7423e;
        this.f7429f = c0287h.f7424f;
    }

    public static int a(int i4) {
        return g.k(i4 + 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0288i.class == obj.getClass()) {
            C0288i c0288i = (C0288i) obj;
            if (this.f7426b == c0288i.f7426b && this.f7427c == c0288i.f7427c && this.f7425a == c0288i.f7425a && this.d == c0288i.d && this.f7428e == c0288i.f7428e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = (((((527 + this.f7426b) * 31) + this.f7427c) * 31) + (this.f7425a ? 1 : 0)) * 31;
        long j4 = this.d;
        return ((i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.f7428e;
    }

    public final String toString() {
        Object[] objArr = {Byte.valueOf(this.f7426b), Integer.valueOf(this.f7427c), Long.valueOf(this.d), Integer.valueOf(this.f7428e), Boolean.valueOf(this.f7425a)};
        String str = G.f2730a;
        return String.format(Locale.US, "RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)", objArr);
    }
}
