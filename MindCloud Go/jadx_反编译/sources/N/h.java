package N;

import K.C0026b;
import K.m0;
import M.j;
import androidx.datastore.preferences.protobuf.AbstractC0157v;
import androidx.datastore.preferences.protobuf.AbstractC0159x;
import androidx.datastore.preferences.protobuf.C0143g;
import androidx.datastore.preferences.protobuf.C0148l;
import androidx.datastore.preferences.protobuf.C0161z;
import androidx.datastore.preferences.protobuf.InterfaceC0158w;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f1252a = new h();

    public final b a(FileInputStream fileInputStream) throws C0026b {
        byte[] bArr;
        try {
            M.e eVarO = M.e.o(fileInputStream);
            b bVar = new b(false);
            f[] fVarArr = (f[]) Arrays.copyOf(new f[0], 0);
            K3.i.e(fVarArr, "pairs");
            bVar.b();
            if (fVarArr.length > 0) {
                f fVar = fVarArr[0];
                throw null;
            }
            Map mapM = eVarO.m();
            K3.i.d(mapM, "preferencesProto.preferencesMap");
            for (Map.Entry entry : mapM.entrySet()) {
                String str = (String) entry.getKey();
                j jVar = (j) entry.getValue();
                K3.i.d(str, "name");
                K3.i.d(jVar, "value");
                int iC = jVar.C();
                switch (iC == 0 ? -1 : g.f1251a[M.i.a(iC)]) {
                    case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                        throw new C0026b("Value case is null.", null);
                    case 0:
                    default:
                        throw new Q1.a();
                    case 1:
                        bVar.d(new e(str), Boolean.valueOf(jVar.t()));
                        break;
                    case 2:
                        bVar.d(new e(str), Float.valueOf(jVar.x()));
                        break;
                    case 3:
                        bVar.d(new e(str), Double.valueOf(jVar.w()));
                        break;
                    case 4:
                        bVar.d(new e(str), Integer.valueOf(jVar.y()));
                        break;
                    case j.STRING_FIELD_NUMBER /* 5 */:
                        bVar.d(new e(str), Long.valueOf(jVar.z()));
                        break;
                    case j.STRING_SET_FIELD_NUMBER /* 6 */:
                        e eVar = new e(str);
                        String strA = jVar.A();
                        K3.i.d(strA, "value.string");
                        bVar.d(eVar, strA);
                        break;
                    case j.DOUBLE_FIELD_NUMBER /* 7 */:
                        e eVar2 = new e(str);
                        InterfaceC0158w interfaceC0158wN = jVar.B().n();
                        K3.i.d(interfaceC0158wN, "value.stringSet.stringsList");
                        bVar.d(eVar2, p100x3.g.D(interfaceC0158wN));
                        break;
                    case 8:
                        e eVar3 = new e(str);
                        C0143g c0143gU = jVar.u();
                        int size = c0143gU.size();
                        if (size == 0) {
                            bArr = AbstractC0159x.f3779b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            c0143gU.d(bArr2, size);
                            bArr = bArr2;
                        }
                        K3.i.d(bArr, "value.bytes.toByteArray()");
                        bVar.d(eVar3, bArr);
                        break;
                    case 9:
                        throw new C0026b("Value not set.", null);
                }
            }
            return new b(new LinkedHashMap(bVar.a()), true);
        } catch (C0161z e5) {
            throw new C0026b("Unable to parse preferences proto.", e5);
        }
    }

    public final void b(Object obj, m0 m0Var) throws IOException {
        AbstractC0157v abstractC0157vA;
        Map mapA = ((b) obj).a();
        M.c cVarN = M.e.n();
        for (Map.Entry entry : mapA.entrySet()) {
            e eVar = (e) entry.getKey();
            Object value = entry.getValue();
            String str = eVar.f1250a;
            if (value instanceof Boolean) {
                M.h hVarD = j.D();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                hVarD.c();
                j.q((j) hVarD.f3777l, zBooleanValue);
                abstractC0157vA = hVarD.a();
            } else if (value instanceof Float) {
                M.h hVarD2 = j.D();
                float fFloatValue = ((Number) value).floatValue();
                hVarD2.c();
                j.r((j) hVarD2.f3777l, fFloatValue);
                abstractC0157vA = hVarD2.a();
            } else if (value instanceof Double) {
                M.h hVarD3 = j.D();
                double dDoubleValue = ((Number) value).doubleValue();
                hVarD3.c();
                j.o((j) hVarD3.f3777l, dDoubleValue);
                abstractC0157vA = hVarD3.a();
            } else if (value instanceof Integer) {
                M.h hVarD4 = j.D();
                int iIntValue = ((Number) value).intValue();
                hVarD4.c();
                j.s((j) hVarD4.f3777l, iIntValue);
                abstractC0157vA = hVarD4.a();
            } else if (value instanceof Long) {
                M.h hVarD5 = j.D();
                long jLongValue = ((Number) value).longValue();
                hVarD5.c();
                j.l((j) hVarD5.f3777l, jLongValue);
                abstractC0157vA = hVarD5.a();
            } else if (value instanceof String) {
                M.h hVarD6 = j.D();
                hVarD6.c();
                j.m((j) hVarD6.f3777l, (String) value);
                abstractC0157vA = hVarD6.a();
            } else if (value instanceof Set) {
                M.h hVarD7 = j.D();
                M.f fVarO = M.g.o();
                K3.i.c(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                fVarO.c();
                M.g.l((M.g) fVarO.f3777l, (Set) value);
                hVarD7.c();
                j.n((j) hVarD7.f3777l, (M.g) fVarO.a());
                abstractC0157vA = hVarD7.a();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                M.h hVarD8 = j.D();
                byte[] bArr = (byte[]) value;
                C0143g c0143g = C0143g.f3716m;
                C0143g c0143gC = C0143g.c(bArr, 0, bArr.length);
                hVarD8.c();
                j.p((j) hVarD8.f3777l, c0143gC);
                abstractC0157vA = hVarD8.a();
            }
            cVarN.getClass();
            str.getClass();
            cVarN.c();
            M.e.l((M.e) cVarN.f3777l).put(str, (j) abstractC0157vA);
        }
        M.e eVar2 = (M.e) cVarN.a();
        int iA = eVar2.a(null);
        Logger logger = C0148l.g;
        if (iA > 4096) {
            iA = 4096;
        }
        C0148l c0148l = new C0148l(m0Var, iA);
        eVar2.b(c0148l);
        if (c0148l.f3745e > 0) {
            c0148l.m0();
        }
    }
}
