package p095w1;

import A2.j;
import K3.i;
import android.graphics.Rect;
import p066q.a;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9049c;
    public final int d;

    public b(Rect rect) {
        int i4 = rect.left;
        int i5 = rect.top;
        int i6 = rect.right;
        int i7 = rect.bottom;
        this.f9047a = i4;
        this.f9048b = i5;
        this.f9049c = i6;
        this.d = i7;
        if (i4 > i6) {
            throw new IllegalArgumentException(j.h(i4, i6, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
        if (i5 > i7) {
            throw new IllegalArgumentException(j.h(i5, i7, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
    }

    public final Rect a() {
        return new Rect(this.f9047a, this.f9048b, this.f9049c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        i.c(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        b bVar = (b) obj;
        return this.f9047a == bVar.f9047a && this.f9048b == bVar.f9048b && this.f9049c == bVar.f9049c && this.d == bVar.d;
    }

    public final int hashCode() {
        return (((((this.f9047a * 31) + this.f9048b) * 31) + this.f9049c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(b.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.f9047a);
        sb.append(',');
        sb.append(this.f9048b);
        sb.append(',');
        sb.append(this.f9049c);
        sb.append(',');
        return a.e(sb, this.d, "] }");
    }
}
