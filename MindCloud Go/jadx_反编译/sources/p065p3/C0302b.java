package p065p3;

import K3.i;
import h3.t;
import h3.u;
import java.nio.ByteBuffer;
import java.util.List;
import p100x3.h;

/* JADX INFO: renamed from: p3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0302b extends u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0302b f7883e = new C0302b(0);
    public final /* synthetic */ int d;

    public /* synthetic */ C0302b(int i4) {
        this.d = i4;
    }

    @Override // h3.u
    public Object f(byte b5, ByteBuffer byteBuffer) {
        switch (this.d) {
            case 1:
                i.e(byteBuffer, "buffer");
                if (b5 == -127) {
                    Long l3 = (Long) e(byteBuffer);
                    if (l3 == null) {
                        return null;
                    }
                    int iLongValue = (int) l3.longValue();
                    K.f7874l.getClass();
                    for (K k4 : K.values()) {
                        if (k4.f7878k == iLongValue) {
                            return k4;
                        }
                    }
                    return null;
                }
                if (b5 == -126) {
                    Object objE = e(byteBuffer);
                    List list = objE instanceof List ? (List) objE : null;
                    if (list == null) {
                        return null;
                    }
                    String str = (String) list.get(0);
                    Object obj = list.get(1);
                    i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    return new C0307g(str, ((Boolean) obj).booleanValue());
                }
                if (b5 != -125) {
                    return super.f(b5, byteBuffer);
                }
                Object objE2 = e(byteBuffer);
                List list2 = objE2 instanceof List ? (List) objE2 : null;
                if (list2 == null) {
                    return null;
                }
                String str2 = (String) list2.get(0);
                Object obj2 = list2.get(1);
                i.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.StringListLookupResultType");
                return new M(str2, (K) obj2);
            default:
                return super.f(b5, byteBuffer);
        }
    }

    @Override // h3.u
    public void k(t tVar, Object obj) {
        switch (this.d) {
            case 1:
                if (obj instanceof K) {
                    tVar.write(129);
                    k(tVar, Long.valueOf(((K) obj).f7878k));
                } else if (obj instanceof C0307g) {
                    tVar.write(130);
                    k(tVar, ((C0307g) obj).a());
                } else if (!(obj instanceof M)) {
                    super.k(tVar, obj);
                } else {
                    tVar.write(131);
                    M m4 = (M) obj;
                    k(tVar, h.o(m4.f7879a, m4.f7880b));
                }
                break;
            default:
                super.k(tVar, obj);
                break;
        }
    }
}
