package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f3645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B f3646b;

    static {
        S s4 = S.f3677c;
        B b5 = null;
        try {
            b5 = (B) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f3645a = b5;
        f3646b = new B();
    }
}
