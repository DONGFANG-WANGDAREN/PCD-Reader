package p100x3;

import K3.i;
import Q3.c;
import java.util.Collection;
import java.util.List;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends d {
    public static c m(Collection collection) {
        i.e(collection, "<this>");
        return new c(0, collection.size() - 1, 1);
    }

    public static int n(List list) {
        i.e(list, "<this>");
        return list.size() - 1;
    }

    public static List o(Object... objArr) {
        return objArr.length > 0 ? f.q(objArr) : o.f9257k;
    }
}
