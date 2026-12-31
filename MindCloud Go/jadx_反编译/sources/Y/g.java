package Y;

import U.E;

/* JADX INFO: loaded from: classes.dex */
public final class g implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3026b;

    public g(float f3, float f5) {
        p000a.a.h("Invalid latitude or longitude", f3 >= -90.0f && f3 <= 90.0f && f5 >= -180.0f && f5 <= 180.0f);
        this.f3025a = f3;
        this.f3026b = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (this.f3025a == gVar.f3025a && this.f3026b == gVar.f3026b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.valueOf(this.f3026b).hashCode() + ((Float.valueOf(this.f3025a).hashCode() + 527) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.f3025a + ", longitude=" + this.f3026b;
    }
}
