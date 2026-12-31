package U;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f2161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2162c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean[] f2163e;

    static {
        X.G.G(0);
        X.G.G(1);
        X.G.G(3);
        X.G.G(4);
    }

    public Z(U u, boolean z4, int[] iArr, boolean[] zArr) {
        int i4 = u.f2117a;
        this.f2160a = i4;
        boolean z5 = false;
        p000a.a.i(i4 == iArr.length && i4 == zArr.length);
        this.f2161b = u;
        if (z4 && i4 > 1) {
            z5 = true;
        }
        this.f2162c = z5;
        this.d = (int[]) iArr.clone();
        this.f2163e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Z.class == obj.getClass()) {
            Z z4 = (Z) obj;
            if (this.f2162c == z4.f2162c && this.f2161b.equals(z4.f2161b) && Arrays.equals(this.d, z4.d) && Arrays.equals(this.f2163e, z4.f2163e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2163e) + ((Arrays.hashCode(this.d) + (((this.f2161b.hashCode() * 31) + (this.f2162c ? 1 : 0)) * 31)) * 31);
    }
}
