package E;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: renamed from: E.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0005f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f292a;

    public C0005f(DisplayCutout displayCutout) {
        this.f292a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0005f.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f292a, ((C0005f) obj).f292a);
    }

    public final int hashCode() {
        return this.f292a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f292a + "}";
    }
}
