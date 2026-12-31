package p006b0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: b0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0167b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0167b f4153b = new C0167b(new HashMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f4154a;

    public C0167b(HashMap map) {
        this.f4154a = Collections.unmodifiableMap(map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0167b) {
            return this.f4154a.equals(((C0167b) obj).f4154a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4154a.hashCode();
    }
}
