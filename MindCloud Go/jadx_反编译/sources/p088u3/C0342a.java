package p088u3;

/* JADX INFO: renamed from: u3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0342a extends Throwable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f8730k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f8731l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f8732m;

    public C0342a(String str, String str2, String str3) {
        this.f8730k = str;
        this.f8731l = str2;
        this.f8732m = str3;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f8731l;
    }
}
