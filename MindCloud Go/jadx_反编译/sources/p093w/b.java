package p093w;

import android.graphics.Insets;
import p076s.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f9021e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9024c;
    public final int d;

    public b(int i4, int i5, int i6, int i7) {
        this.f9022a = i4;
        this.f9023b = i5;
        this.f9024c = i6;
        this.d = i7;
    }

    public static b a(b bVar, b bVar2) {
        return b(Math.max(bVar.f9022a, bVar2.f9022a), Math.max(bVar.f9023b, bVar2.f9023b), Math.max(bVar.f9024c, bVar2.f9024c), Math.max(bVar.d, bVar2.d));
    }

    public static b b(int i4, int i5, int i6, int i7) {
        return (i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0) ? f9021e : new b(i4, i5, i6, i7);
    }

    public static b c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return d.a(this.f9022a, this.f9023b, this.f9024c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.d == bVar.d && this.f9022a == bVar.f9022a && this.f9024c == bVar.f9024c && this.f9023b == bVar.f9023b;
    }

    public final int hashCode() {
        return (((((this.f9022a * 31) + this.f9023b) * 31) + this.f9024c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.f9022a + ", top=" + this.f9023b + ", right=" + this.f9024c + ", bottom=" + this.d + '}';
    }
}
