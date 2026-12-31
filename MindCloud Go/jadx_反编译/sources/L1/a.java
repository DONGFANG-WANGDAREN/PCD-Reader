package L1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f910c;

    public /* synthetic */ a(String str, int i4, String str2) {
        this.f908a = i4;
        this.f909b = str;
        this.f910c = str2;
    }

    public String toString() {
        switch (this.f908a) {
            case 1:
                return this.f909b + ", " + this.f910c;
            default:
                return super.toString();
        }
    }
}
