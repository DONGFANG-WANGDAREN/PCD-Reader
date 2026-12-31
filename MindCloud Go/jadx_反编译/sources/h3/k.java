package h3;

import io.sentry.protocol.Request;
import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
public final class k implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f5975a = new k();

    @Override // h3.q
    public ByteBuffer a(Object obj) {
        JSONArray jSONArrayPut = new JSONArray().put(d4.a.W(obj));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objW = d4.a.W(jSONArrayPut);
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

    @Override // h3.q
    public ByteBuffer b(String str, String str2) {
        JSONArray jSONArrayPut = new JSONArray().put("error").put(d4.a.W(str)).put(JSONObject.NULL).put(d4.a.W(str2));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objW = d4.a.W(jSONArrayPut);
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

    @Override // h3.q
    public ByteBuffer c(String str, String str2, Object obj) {
        JSONArray jSONArrayPut = new JSONArray().put(str).put(d4.a.W(str2)).put(d4.a.W(obj));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objW = d4.a.W(jSONArrayPut);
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

    @Override // h3.q
    public ByteBuffer d(m mVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Request.JsonKeys.METHOD, mVar.f5976a);
            jSONObject.put("args", d4.a.W(mVar.f5977b));
            Object objW = d4.a.W(jSONObject);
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
        } catch (JSONException e5) {
            throw new IllegalArgumentException("Invalid JSON", e5);
        }
    }

    @Override // h3.q
    public m e(ByteBuffer byteBuffer) {
        Object objNextValue;
        Object obj = null;
        try {
            if (byteBuffer == null) {
                objNextValue = null;
            } else {
                try {
                    w.f5987b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(w.c(byteBuffer));
                    objNextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e5) {
                    throw new IllegalArgumentException("Invalid JSON", e5);
                }
            }
            if (objNextValue instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) objNextValue;
                Object obj2 = jSONObject.get(Request.JsonKeys.METHOD);
                Object objOpt = jSONObject.opt("args");
                if (objOpt != JSONObject.NULL) {
                    obj = objOpt;
                }
                if (obj2 instanceof String) {
                    return new m((String) obj2, obj);
                }
            }
            throw new IllegalArgumentException("Invalid method call: " + objNextValue);
        } catch (JSONException e6) {
            throw new IllegalArgumentException("Invalid JSON", e6);
        }
    }

    @Override // h3.q
    public Object f(ByteBuffer byteBuffer) {
        try {
            try {
                w.f5987b.getClass();
                JSONTokener jSONTokener = new JSONTokener(w.c(byteBuffer));
                Object objNextValue = jSONTokener.nextValue();
                if (jSONTokener.more()) {
                    throw new IllegalArgumentException("Invalid JSON");
                }
                if (objNextValue instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objNextValue;
                    Object obj = null;
                    if (jSONArray.length() == 1) {
                        Object objOpt = jSONArray.opt(0);
                        if (objOpt == JSONObject.NULL) {
                            return null;
                        }
                        return objOpt;
                    }
                    if (jSONArray.length() == 3) {
                        Object obj2 = jSONArray.get(0);
                        Object objOpt2 = jSONArray.opt(1);
                        Object obj3 = JSONObject.NULL;
                        if (objOpt2 == obj3) {
                            objOpt2 = null;
                        }
                        Object objOpt3 = jSONArray.opt(2);
                        if (objOpt3 != obj3) {
                            obj = objOpt3;
                        }
                        if ((obj2 instanceof String) && (objOpt2 == null || (objOpt2 instanceof String))) {
                            throw new i((String) obj2, (String) objOpt2, obj);
                        }
                    }
                }
                throw new IllegalArgumentException("Invalid envelope: " + objNextValue);
            } catch (JSONException e5) {
                throw new IllegalArgumentException("Invalid JSON", e5);
            }
        } catch (JSONException e6) {
            throw new IllegalArgumentException("Invalid JSON", e6);
        }
    }
}
