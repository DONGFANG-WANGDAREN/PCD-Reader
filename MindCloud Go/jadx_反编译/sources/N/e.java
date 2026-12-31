package N;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1250a;

    public e(String str) {
        K3.i.e(str, "name");
        this.f1250a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        return K3.i.a(this.f1250a, ((e) obj).f1250a);
    }

    public final int hashCode() {
        return this.f1250a.hashCode();
    }

    public final String toString() {
        return this.f1250a;
    }
}
