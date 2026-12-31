package p072r0;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8060c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8061e;

    public B(Object obj) {
        this(-1L, obj);
    }

    public final B a(Object obj) {
        if (this.f8058a.equals(obj)) {
            return this;
        }
        return new B(obj, this.f8059b, this.f8060c, this.d, this.f8061e);
    }

    public final boolean b() {
        return this.f8059b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b5 = (B) obj;
        return this.f8058a.equals(b5.f8058a) && this.f8059b == b5.f8059b && this.f8060c == b5.f8060c && this.d == b5.d && this.f8061e == b5.f8061e;
    }

    public final int hashCode() {
        return ((((((((this.f8058a.hashCode() + 527) * 31) + this.f8059b) * 31) + this.f8060c) * 31) + ((int) this.d)) * 31) + this.f8061e;
    }

    public B(long j4, Object obj) {
        this(obj, -1, -1, j4, -1);
    }

    public B(Object obj, long j4, int i4) {
        this(obj, -1, -1, j4, i4);
    }

    public B(Object obj, int i4, int i5, long j4, int i6) {
        this.f8058a = obj;
        this.f8059b = i4;
        this.f8060c = i5;
        this.d = j4;
        this.f8061e = i6;
    }
}
