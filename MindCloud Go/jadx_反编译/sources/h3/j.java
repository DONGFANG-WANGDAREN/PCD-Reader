package h3;

import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
public final class j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f5974a = new j();

    @Override // h3.l
    public final ByteBuffer a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objW = d4.a.W(obj);
        if (objW instanceof String) {
            w wVar = w.f5987b;
            String strQuote = JSONObject.quote((String) objW);
            wVar.getClass();
            return w.d(strQuote);
        }
        w wVar2 = w.f5987b;
        String string = objW.toString();
        wVar2.getClass();
        return w.d(string);
    }

    @Override // h3.l
    public final Object b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            w.f5987b.getClass();
            JSONTokener jSONTokener = new JSONTokener(w.c(byteBuffer));
            Object objNextValue = jSONTokener.nextValue();
            if (jSONTokener.more()) {
                throw new IllegalArgumentException("Invalid JSON");
            }
            return objNextValue;
        } catch (JSONException e5) {
            throw new IllegalArgumentException("Invalid JSON", e5);
        }
    }
}
