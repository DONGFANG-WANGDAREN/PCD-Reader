package N;

import K3.j;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f1243k = new a(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        K3.i.e(entry, "entry");
        Object value = entry.getValue();
        return "  " + ((e) entry.getKey()).f1250a + " = " + (value instanceof byte[] ? p100x3.f.v((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
    }
}
