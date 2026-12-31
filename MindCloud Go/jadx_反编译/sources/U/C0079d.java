package U;

import android.media.AudioAttributes;
import android.os.Build;

/* JADX INFO: renamed from: U.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0079d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0079d f2176c = new C0079d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AudioAttributes f2178b;

    static {
        A2.j.m(0, 1, 2, 3, 4);
        X.G.G(5);
        X.G.G(6);
    }

    public C0079d(int i4) {
        this.f2177a = i4;
    }

    public final AudioAttributes a() {
        if (this.f2178b == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f2177a).setFlags(0).setUsage(1);
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 29) {
                usage.setAllowedCapturePolicy(1);
                usage.setHapticChannelsMuted(true);
            }
            if (i4 >= 32) {
                usage.setSpatializationBehavior(0);
                usage.setIsContentSpatialized(false);
            }
            this.f2178b = usage.build();
        }
        return this.f2178b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C0079d.class == obj.getClass() && this.f2177a == ((C0079d) obj).f2177a;
    }

    public final int hashCode() {
        return ((((((527 + this.f2177a) * 961) + 1) * 31) + 1) * 29791) + 1;
    }
}
