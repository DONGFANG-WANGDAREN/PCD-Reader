package L2;

/* JADX INFO: renamed from: L2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0053d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1054c;
    public final String d;

    public C0053d(int i4, String str, String str2, boolean z4) {
        this.f1052a = z4;
        this.f1053b = i4;
        this.f1054c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0053d)) {
            return false;
        }
        C0053d c0053d = (C0053d) obj;
        return this.f1052a == c0053d.f1052a && this.f1053b == c0053d.f1053b && K3.i.a(this.f1054c, c0053d.f1054c) && K3.i.a(this.d, c0053d.d);
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.f1053b) + (Boolean.hashCode(this.f1052a) * 31)) * 31;
        String str = this.f1054c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "HttpResult(success=" + this.f1052a + ", statusCode=" + this.f1053b + ", body=" + this.f1054c + ", error=" + this.d + ")";
    }
}
