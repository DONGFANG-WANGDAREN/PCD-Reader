package E;

import java.util.Objects;

/* JADX INFO: renamed from: E.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0006g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f295c;

    public C0006g(String str, int i4, int i5) {
        this.f293a = str;
        this.f294b = i4;
        this.f295c = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0006g)) {
            return false;
        }
        C0006g c0006g = (C0006g) obj;
        return Objects.equals(this.f293a, c0006g.f293a) && this.f294b == c0006g.f294b && this.f295c == c0006g.f295c;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f294b);
        Integer numValueOf2 = Integer.valueOf(this.f295c);
        Float fValueOf = Float.valueOf(1.0f);
        return Objects.hash(this.f293a, numValueOf, numValueOf2, fValueOf, 0, 0, 0, fValueOf);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisplayShapeCompat{ spec=");
        String str = this.f293a;
        sb.append(str != null ? Integer.valueOf(str.hashCode()) : "null");
        sb.append(" displayWidth=");
        sb.append(this.f294b);
        sb.append(" displayHeight=");
        return p066q.a.e(sb, this.f295c, " physicalPixelDisplaySizeRatio=1.0 rotation=0 offsetX=0 offsetY=0 scale=1.0}");
    }
}
