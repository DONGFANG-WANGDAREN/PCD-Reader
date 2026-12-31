package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O f3675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O f3676b;

    static {
        S s4 = S.f3677c;
        O o4 = null;
        try {
            o4 = (O) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f3675a = o4;
        f3676b = new O();
    }
}
