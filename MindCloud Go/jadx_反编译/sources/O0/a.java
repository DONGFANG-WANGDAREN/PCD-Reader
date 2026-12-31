package O0;

import X.G;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1357c;

    public a(int i4, long j4, long j5) {
        p000a.a.i(j4 < j5);
        this.f1355a = j4;
        this.f1356b = j5;
        this.f1357c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f1355a == aVar.f1355a && this.f1356b == aVar.f1356b && this.f1357c == aVar.f1357c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f1355a), Long.valueOf(this.f1356b), Integer.valueOf(this.f1357c));
    }

    public final String toString() {
        String str = G.f2730a;
        Locale locale = Locale.US;
        return "Segment: startTimeMs=" + this.f1355a + ", endTimeMs=" + this.f1356b + ", speedDivisor=" + this.f1357c;
    }
}
