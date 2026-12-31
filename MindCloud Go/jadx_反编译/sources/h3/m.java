package h3;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5977b;

    public m(String str, Object obj) {
        this.f5976a = str;
        this.f5977b = obj;
    }

    public final Object a(String str) {
        Object obj = this.f5977b;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            return ((Map) obj).get(str);
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).opt(str);
        }
        throw new ClassCastException();
    }

    public final Object b() {
        return this.f5977b;
    }
}
