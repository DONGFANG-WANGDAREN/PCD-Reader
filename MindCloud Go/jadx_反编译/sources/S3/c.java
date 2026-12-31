package S3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p100x3.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d {
    public static List c0(b bVar) {
        Iterator it = bVar.iterator();
        if (!it.hasNext()) {
            return o.f9257k;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return p092v3.d.h(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
