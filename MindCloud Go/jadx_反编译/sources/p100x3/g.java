package p100x3;

import K3.i;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends m {
    public static final void A(Iterable iterable, AbstractCollection abstractCollection) {
        i.e(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static List B(Iterable iterable) {
        ArrayList arrayListC;
        i.e(iterable, "<this>");
        boolean z4 = iterable instanceof Collection;
        o oVar = o.f9257k;
        if (z4) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return oVar;
            }
            if (size != 1) {
                return C(collection);
            }
            return d.h(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
        }
        if (z4) {
            arrayListC = C((Collection) iterable);
        } else {
            ArrayList arrayList = new ArrayList();
            A(iterable, arrayList);
            arrayListC = arrayList;
        }
        int size2 = arrayListC.size();
        if (size2 != 0) {
            return size2 != 1 ? arrayListC : d.h(arrayListC.get(0));
        }
        return oVar;
    }

    public static ArrayList C(Collection collection) {
        i.e(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set D(Collection collection) {
        i.e(collection, "<this>");
        int size = collection.size();
        if (size == 0) {
            return q.f9259k;
        }
        if (size != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(r.o(collection.size()));
            A(collection, linkedHashSet);
            return linkedHashSet;
        }
        Set setSingleton = Collections.singleton(collection instanceof List ? ((List) collection).get(0) : collection.iterator().next());
        i.d(setSingleton, "singleton(...)");
        return setSingleton;
    }

    public static Object r(List list) {
        i.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object s(Collection collection) {
        if (collection instanceof List) {
            List list = (List) collection;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = collection.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object t(List list) {
        i.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static final void u(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function1 function1) {
        i.e(iterable, "<this>");
        sb.append(charSequence2);
        Iterator it = iterable.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i4++;
            if (i4 > 1) {
                sb.append(charSequence);
            }
            if (function1 != null) {
                sb.append((CharSequence) function1.invoke(next));
            } else {
                if (next != null ? next instanceof CharSequence : true) {
                    sb.append((CharSequence) next);
                } else if (next instanceof Character) {
                    sb.append(((Character) next).charValue());
                } else {
                    sb.append((CharSequence) next.toString());
                }
            }
        }
        sb.append(charSequence3);
    }

    public static String w(Collection collection, String str, String str2, String str3, Function1 function1, int i4) {
        String str4 = (i4 & 2) != 0 ? "" : str2;
        String str5 = (i4 & 4) != 0 ? "" : str3;
        if ((i4 & 32) != 0) {
            function1 = null;
        }
        i.e(collection, "<this>");
        StringBuilder sb = new StringBuilder();
        u(collection, sb, str, str4, str5, "...", function1);
        return sb.toString();
    }

    public static Object x(List list) {
        i.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(h.n(list));
    }

    public static Object y(List list) {
        i.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static List z(Iterable iterable, Comparator comparator) {
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return B(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        i.e(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return f.q(array);
    }
}
