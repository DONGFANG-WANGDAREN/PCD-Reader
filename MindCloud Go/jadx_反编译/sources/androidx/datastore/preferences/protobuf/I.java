package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class I {
    public static H a(Object obj, Object obj2) {
        H hB = (H) obj;
        H h5 = (H) obj2;
        if (!h5.isEmpty()) {
            if (!hB.f3656k) {
                hB = hB.b();
            }
            hB.a();
            if (!h5.isEmpty()) {
                hB.putAll(h5);
            }
        }
        return hB;
    }
}
