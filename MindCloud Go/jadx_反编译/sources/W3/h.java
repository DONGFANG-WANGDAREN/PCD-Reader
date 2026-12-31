package W3;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f2713a;

    public h(Throwable th) {
        this.f2713a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return K3.i.a(this.f2713a, ((h) obj).f2713a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f2713a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // W3.i
    public final String toString() {
        return "Closed(" + this.f2713a + ')';
    }
}
