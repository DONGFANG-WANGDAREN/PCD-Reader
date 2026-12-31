package U;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class J {
    public static final J d = new J(1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2084c;

    static {
        X.G.G(0);
        X.G.G(1);
    }

    public J(float f3) {
        this(f3, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && J.class == obj.getClass()) {
            J j4 = (J) obj;
            if (this.f2082a == j4.f2082a && this.f2083b == j4.f2083b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f2083b) + ((Float.floatToRawIntBits(this.f2082a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f2082a), Float.valueOf(this.f2083b)};
        String str = X.G.f2730a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }

    public J(float f3, float f5) {
        p000a.a.i(f3 > 0.0f);
        p000a.a.i(f5 > 0.0f);
        this.f2082a = f3;
        this.f2083b = f5;
        this.f2084c = Math.round(f3 * 1000.0f);
    }
}
