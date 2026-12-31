package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0162a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f3795a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f3796b;

    public C0162a(HashMap map) {
        this.f3796b = map;
        for (Map.Entry entry : map.entrySet()) {
            j jVar = (j) entry.getValue();
            List arrayList = (List) this.f3795a.get(jVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f3795a.put(jVar, arrayList);
            }
            arrayList.add((C0163b) entry.getKey());
        }
    }

    public static void a(List list, q qVar, j jVar, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0163b c0163b = (C0163b) list.get(size);
                Method method = c0163b.f3798b;
                try {
                    int i4 = c0163b.f3797a;
                    if (i4 == 0) {
                        method.invoke(obj, null);
                    } else if (i4 == 1) {
                        method.invoke(obj, qVar);
                    } else if (i4 == 2) {
                        method.invoke(obj, qVar, jVar);
                    }
                } catch (IllegalAccessException e5) {
                    throw new RuntimeException(e5);
                } catch (InvocationTargetException e6) {
                    throw new RuntimeException("Failed to call observer method", e6.getCause());
                }
            }
        }
    }
}
