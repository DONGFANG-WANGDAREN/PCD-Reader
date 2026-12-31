package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I f3657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I f3658b;

    static {
        S s4 = S.f3677c;
        I i4 = null;
        try {
            i4 = (I) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f3657a = i4;
        f3658b = new I();
    }
}
