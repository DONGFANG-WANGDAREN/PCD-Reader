package U;

/* JADX INFO: renamed from: U.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0097w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2286c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2287e;

    static {
        new C0096v().a();
        X.G.G(0);
        X.G.G(1);
        X.G.G(2);
        X.G.G(3);
        X.G.G(4);
    }

    public C0097w(C0096v c0096v) {
        long j4 = c0096v.f2280a;
        long j5 = c0096v.f2281b;
        long j6 = c0096v.f2282c;
        float f3 = c0096v.d;
        float f5 = c0096v.f2283e;
        this.f2284a = j4;
        this.f2285b = j5;
        this.f2286c = j6;
        this.d = f3;
        this.f2287e = f5;
    }

    public final C0096v a() {
        C0096v c0096v = new C0096v();
        c0096v.f2280a = this.f2284a;
        c0096v.f2281b = this.f2285b;
        c0096v.f2282c = this.f2286c;
        c0096v.d = this.d;
        c0096v.f2283e = this.f2287e;
        return c0096v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0097w)) {
            return false;
        }
        C0097w c0097w = (C0097w) obj;
        return this.f2284a == c0097w.f2284a && this.f2285b == c0097w.f2285b && this.f2286c == c0097w.f2286c && this.d == c0097w.d && this.f2287e == c0097w.f2287e;
    }

    public final int hashCode() {
        long j4 = this.f2284a;
        long j5 = this.f2285b;
        int i4 = ((((int) (j4 ^ (j4 >>> 32))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f2286c;
        int i5 = (i4 + ((int) ((j6 >>> 32) ^ j6))) * 31;
        float f3 = this.d;
        int iFloatToIntBits = (i5 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
        float f5 = this.f2287e;
        return iFloatToIntBits + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0);
    }
}
