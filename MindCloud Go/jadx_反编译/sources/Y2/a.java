package Y2;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3132c;

    public a(String str, String str2) {
        this.f3130a = str;
        this.f3131b = null;
        this.f3132c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f3130a.equals(aVar.f3130a)) {
            return this.f3132c.equals(aVar.f3132c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3132c.hashCode() + (this.f3130a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DartEntrypoint( bundle path: ");
        sb.append(this.f3130a);
        sb.append(", function: ");
        return p066q.a.f(sb, this.f3132c, " )");
    }

    public a(String str, String str2, String str3) {
        this.f3130a = str;
        this.f3131b = str2;
        this.f3132c = str3;
    }
}
