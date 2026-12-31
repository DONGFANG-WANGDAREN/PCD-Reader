package p070q3;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f8045a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        return this.f8045a.equals(((a) obj).f8045a);
    }

    public final int hashCode() {
        return Objects.hash(this.f8045a);
    }
}
