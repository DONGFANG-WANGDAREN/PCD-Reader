package V;

import X.G;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f2444e = new k(-1, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2447c;
    public final int d;

    public k(int i4, int i5, int i6) {
        this.f2445a = i4;
        this.f2446b = i5;
        this.f2447c = i6;
        this.d = G.H(i6) ? G.s(i6) * i5 : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f2445a == kVar.f2445a && this.f2446b == kVar.f2446b && this.f2447c == kVar.f2447c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f2445a), Integer.valueOf(this.f2446b), Integer.valueOf(this.f2447c));
    }

    public final String toString() {
        return "AudioFormat[sampleRate=" + this.f2445a + ", channelCount=" + this.f2446b + ", encoding=" + this.f2447c + ']';
    }
}
