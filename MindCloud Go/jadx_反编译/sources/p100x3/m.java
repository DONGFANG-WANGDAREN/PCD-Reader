package p100x3;

import K3.i;
import K3.u;
import L3.a;
import L3.b;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends l {
    public static void q(List list, Function1 function1) {
        int iN;
        i.e(list, "<this>");
        if (!(list instanceof RandomAccess)) {
            if ((list instanceof a) && !(list instanceof b)) {
                u.e(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                    it.remove();
                }
            }
            return;
        }
        int iN2 = h.n(list);
        int i4 = 0;
        if (iN2 >= 0) {
            int i5 = 0;
            while (true) {
                Object obj = list.get(i4);
                if (!((Boolean) function1.invoke(obj)).booleanValue()) {
                    if (i5 != i4) {
                        list.set(i5, obj);
                    }
                    i5++;
                }
                if (i4 == iN2) {
                    break;
                } else {
                    i4++;
                }
            }
            i4 = i5;
        }
        if (i4 >= list.size() || i4 > (iN = h.n(list))) {
            return;
        }
        while (true) {
            list.remove(iN);
            if (iN == i4) {
                return;
            } else {
                iN--;
            }
        }
    }
}
