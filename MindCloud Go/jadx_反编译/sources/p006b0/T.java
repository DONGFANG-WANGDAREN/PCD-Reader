package p006b0;

import java.util.Objects;
import p000a.a;
import p072r0.B;

/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f4102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4104c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4106f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4108i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4109j;

    public T(B b5, long j4, long j5, long j6, long j7, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        boolean z9 = true;
        a.i(!z8 || z6);
        a.i(!z7 || z6);
        if (z5 && (z6 || z7 || z8)) {
            z9 = false;
        }
        a.i(z9);
        this.f4102a = b5;
        this.f4103b = j4;
        this.f4104c = j5;
        this.d = j6;
        this.f4105e = j7;
        this.f4106f = z4;
        this.g = z5;
        this.f4107h = z6;
        this.f4108i = z7;
        this.f4109j = z8;
    }

    public final T a(long j4) {
        if (j4 == this.f4104c) {
            return this;
        }
        return new T(this.f4102a, this.f4103b, j4, this.d, this.f4105e, this.f4106f, this.g, this.f4107h, this.f4108i, this.f4109j);
    }

    public final T b(long j4) {
        if (j4 == this.f4103b) {
            return this;
        }
        return new T(this.f4102a, j4, this.f4104c, this.d, this.f4105e, this.f4106f, this.g, this.f4107h, this.f4108i, this.f4109j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && T.class == obj.getClass()) {
            T t4 = (T) obj;
            if (this.f4103b == t4.f4103b && this.f4104c == t4.f4104c && this.d == t4.d && this.f4105e == t4.f4105e && this.f4106f == t4.f4106f && this.g == t4.g && this.f4107h == t4.f4107h && this.f4108i == t4.f4108i && this.f4109j == t4.f4109j && Objects.equals(this.f4102a, t4.f4102a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.f4102a.hashCode() + 527) * 31) + ((int) this.f4103b)) * 31) + ((int) this.f4104c)) * 31) + ((int) this.d)) * 31) + ((int) this.f4105e)) * 31) + (this.f4106f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.f4107h ? 1 : 0)) * 31) + (this.f4108i ? 1 : 0)) * 31) + (this.f4109j ? 1 : 0);
    }
}
