package K3;

/* JADX INFO: loaded from: classes.dex */
public final class l implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f895a;

    public l(Class cls) {
        this.f895a = cls;
    }

    @Override // K3.d
    public final Class a() {
        return this.f895a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return i.a(this.f895a, ((l) obj).f895a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f895a.hashCode();
    }

    public final String toString() {
        return this.f895a.toString() + " (Kotlin reflection is not available)";
    }
}
