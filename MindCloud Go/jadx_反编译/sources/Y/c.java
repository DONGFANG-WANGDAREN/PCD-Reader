package Y;

import U.E;

/* JADX INFO: loaded from: classes.dex */
public final class c implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3019a;

    public c(int i4) {
        this.f3019a = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f3019a == ((c) obj).f3019a;
    }

    public final int hashCode() {
        return this.f3019a;
    }

    public final String toString() {
        return "Mp4AlternateGroup: " + this.f3019a;
    }
}
