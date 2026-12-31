package p011c0;

import U.T;
import java.util.Objects;
import p072r0.B;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f4406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4407c;
    public final B d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final T f4409f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final B f4410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f4411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f4412j;

    public a(long j4, T t4, int i4, B b5, long j5, T t5, int i5, B b6, long j6, long j7) {
        this.f4405a = j4;
        this.f4406b = t4;
        this.f4407c = i4;
        this.d = b5;
        this.f4408e = j5;
        this.f4409f = t5;
        this.g = i5;
        this.f4410h = b6;
        this.f4411i = j6;
        this.f4412j = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f4405a == aVar.f4405a && this.f4407c == aVar.f4407c && this.f4408e == aVar.f4408e && this.g == aVar.g && this.f4411i == aVar.f4411i && this.f4412j == aVar.f4412j && Objects.equals(this.f4406b, aVar.f4406b) && Objects.equals(this.d, aVar.d) && Objects.equals(this.f4409f, aVar.f4409f) && Objects.equals(this.f4410h, aVar.f4410h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f4405a), this.f4406b, Integer.valueOf(this.f4407c), this.d, Long.valueOf(this.f4408e), this.f4409f, Integer.valueOf(this.g), this.f4410h, Long.valueOf(this.f4411i), Long.valueOf(this.f4412j));
    }
}
