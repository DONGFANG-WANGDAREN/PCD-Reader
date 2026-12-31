package p100x3;

import K3.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import p093w.j;
import p097w3.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends j {
    public static Object m(String str, Map map) {
        i.e(map, "<this>");
        Object obj = map.get(str);
        if (obj != null || map.containsKey(str)) {
            return obj;
        }
        throw new NoSuchElementException("Key " + ((Object) str) + " is missing in the map.");
    }

    public static HashMap n(c... cVarArr) {
        HashMap map = new HashMap(o(cVarArr.length));
        r(map, cVarArr);
        return map;
    }

    public static int o(int i4) {
        if (i4 < 0) {
            return i4;
        }
        if (i4 < 3) {
            return i4 + 1;
        }
        if (i4 < 1073741824) {
            return (int) ((i4 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map p(c cVar) {
        i.e(cVar, "pair");
        Map mapSingletonMap = Collections.singletonMap(cVar.f9080k, cVar.f9081l);
        i.d(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static Map q(c... cVarArr) {
        if (cVarArr.length <= 0) {
            return p.f9258k;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(o(cVarArr.length));
        r(linkedHashMap, cVarArr);
        return linkedHashMap;
    }

    public static final void r(HashMap map, c[] cVarArr) {
        for (c cVar : cVarArr) {
            map.put(cVar.f9080k, cVar.f9081l);
        }
    }

    public static Map s(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return p.f9258k;
        }
        if (size == 1) {
            return p((c) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(o(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            linkedHashMap.put(cVar.f9080k, cVar.f9081l);
        }
        return linkedHashMap;
    }
}
