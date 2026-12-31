package U;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f2088c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2090f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2092i;

    static {
        A2.j.m(0, 1, 2, 3, 4);
        X.G.G(5);
        X.G.G(6);
    }

    public M(Object obj, int i4, A a4, Object obj2, int i5, long j4, long j5, int i6, int i7) {
        p000a.a.i(i4 >= 0);
        p000a.a.i(i5 >= 0);
        this.f2086a = obj;
        this.f2087b = i4;
        this.f2088c = a4;
        this.d = obj2;
        this.f2089e = i5;
        this.f2090f = j4;
        this.g = j5;
        this.f2091h = i6;
        this.f2092i = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && M.class == obj.getClass()) {
            M m4 = (M) obj;
            if (this.f2087b == m4.f2087b && this.f2089e == m4.f2089e && this.f2090f == m4.f2090f && this.g == m4.g && this.f2091h == m4.f2091h && this.f2092i == m4.f2092i && Objects.equals(this.f2088c, m4.f2088c) && Objects.equals(this.f2086a, m4.f2086a) && Objects.equals(this.d, m4.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2086a, Integer.valueOf(this.f2087b), this.f2088c, this.d, Integer.valueOf(this.f2089e), Long.valueOf(this.f2090f), Long.valueOf(this.g), Integer.valueOf(this.f2091h), Integer.valueOf(this.f2092i));
    }

    public final String toString() {
        String str = "mediaItem=" + this.f2087b + ", period=" + this.f2089e + ", pos=" + this.f2090f;
        int i4 = this.f2091h;
        if (i4 == -1) {
            return str;
        }
        return str + ", contentPos=" + this.g + ", adGroup=" + i4 + ", ad=" + this.f2092i;
    }
}
