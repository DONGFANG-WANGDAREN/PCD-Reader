package p006b0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4088c;

    public P(O o4) {
        this.f4086a = o4.f4083a;
        this.f4087b = o4.f4084b;
        this.f4088c = o4.f4085c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p2 = (P) obj;
        return this.f4086a == p2.f4086a && this.f4087b == p2.f4087b && this.f4088c == p2.f4088c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f4086a), Float.valueOf(this.f4087b), Long.valueOf(this.f4088c));
    }
}
