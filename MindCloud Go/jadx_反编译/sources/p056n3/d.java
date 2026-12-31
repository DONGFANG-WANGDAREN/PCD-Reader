package p056n3;

/* JADX INFO: loaded from: classes.dex */
public final class d extends RuntimeException {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f7602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f7603l;

    public d(String str, String str2) {
        this.f7602k = str;
        this.f7603l = str2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f7603l;
    }
}
