package X2;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2937c;

    public e(String str, int i4, String str2) {
        this(str, str2, "io.flutter.embedding.android.", false);
    }

    public e(String str, String str2) {
        this(str, str2, "io.flutter.embedding.android.", true);
    }

    public e(String str, String str2, String str3, boolean z4) {
        this.f2935a = str;
        this.f2936b = str3.concat(str2);
        this.f2937c = z4;
    }
}
