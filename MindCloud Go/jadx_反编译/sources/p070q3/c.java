package p070q3;

import h3.t;
import h3.u;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c extends u {
    public static final c d = new c();

    @Override // h3.u
    public final Object f(byte b5, ByteBuffer byteBuffer) {
        if (b5 != -127) {
            if (b5 != -126) {
                return super.f(b5, byteBuffer);
            }
            ArrayList arrayList = (ArrayList) e(byteBuffer);
            a aVar = new a();
            Boolean bool = (Boolean) arrayList.get(0);
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"showTitle\" is null.");
            }
            aVar.f8045a = bool;
            return aVar;
        }
        ArrayList arrayList2 = (ArrayList) e(byteBuffer);
        e eVar = new e();
        Boolean bool2 = (Boolean) arrayList2.get(0);
        if (bool2 == null) {
            throw new IllegalStateException("Nonnull field \"enableJavaScript\" is null.");
        }
        eVar.f8049a = bool2;
        Boolean bool3 = (Boolean) arrayList2.get(1);
        if (bool3 == null) {
            throw new IllegalStateException("Nonnull field \"enableDomStorage\" is null.");
        }
        eVar.f8050b = bool3;
        Map map = (Map) arrayList2.get(2);
        if (map == null) {
            throw new IllegalStateException("Nonnull field \"headers\" is null.");
        }
        eVar.f8051c = map;
        return eVar;
    }

    @Override // h3.u
    public final void k(t tVar, Object obj) {
        if (obj instanceof e) {
            tVar.write(129);
            e eVar = (e) obj;
            eVar.getClass();
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(eVar.f8049a);
            arrayList.add(eVar.f8050b);
            arrayList.add(eVar.f8051c);
            k(tVar, arrayList);
            return;
        }
        if (!(obj instanceof a)) {
            super.k(tVar, obj);
            return;
        }
        tVar.write(130);
        a aVar = (a) obj;
        aVar.getClass();
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(aVar.f8045a);
        k(tVar, arrayList2);
    }
}
