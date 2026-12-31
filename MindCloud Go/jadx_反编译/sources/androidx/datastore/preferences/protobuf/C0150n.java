package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0150n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C0150n f3749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0150n f3750b;

    static {
        C0150n c0150n = new C0150n();
        Map map = Collections.EMPTY_MAP;
        f3750b = c0150n;
    }

    public static C0150n a() {
        C0150n c0150n;
        S s4 = S.f3677c;
        C0150n c0150n2 = f3749a;
        if (c0150n2 != null) {
            return c0150n2;
        }
        synchronized (C0150n.class) {
            try {
                c0150n = f3749a;
                if (c0150n == null) {
                    Class cls = AbstractC0149m.f3748a;
                    C0150n c0150n3 = null;
                    if (cls != null) {
                        try {
                            c0150n3 = (C0150n) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    c0150n = c0150n3 != null ? c0150n3 : f3750b;
                    f3749a = c0150n;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0150n;
    }
}
