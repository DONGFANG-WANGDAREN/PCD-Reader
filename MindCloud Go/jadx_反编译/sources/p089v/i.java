package p089v;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f8817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f8818b;

    public i(Resources resources, Resources.Theme theme) {
        this.f8817a = resources;
        this.f8818b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f8817a.equals(iVar.f8817a) && Objects.equals(this.f8818b, iVar.f8818b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8817a, this.f8818b);
    }
}
