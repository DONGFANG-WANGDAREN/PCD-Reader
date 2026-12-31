package E;

import android.graphics.Point;

/* JADX INFO: renamed from: E.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0015p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Point f312c;

    public C0015p(int i4, int i5, Point point) {
        int i6 = point.x;
        int i7 = point.y;
        this.f310a = i4;
        this.f311b = i5;
        this.f312c = new Point(i6, i7);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0015p) {
            C0015p c0015p = (C0015p) obj;
            if (this.f310a == c0015p.f310a && this.f311b == c0015p.f311b && this.f312c.equals(c0015p.f312c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f312c.hashCode() + (((this.f310a * 31) + this.f311b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("RoundedCornerCompat{position=");
        int i4 = this.f310a;
        if (i4 == 0) {
            str = "TopLeft";
        } else if (i4 == 1) {
            str = "TopRight";
        } else if (i4 != 2) {
            str = i4 != 3 ? "Invalid" : "BottomLeft";
        } else {
            str = "BottomRight";
        }
        sb.append(str);
        sb.append(", radius=");
        sb.append(this.f311b);
        sb.append(", center=");
        sb.append(this.f312c);
        sb.append('}');
        return sb.toString();
    }
}
