package T3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends V.i {
    public static String Q(String str) {
        List listH;
        int length;
        Comparable comparable;
        String strSubstring;
        K3.i.e(str, "<this>");
        d dVar = new d(str);
        if (dVar.hasNext()) {
            Object next = dVar.next();
            if (dVar.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (dVar.hasNext()) {
                    arrayList.add(dVar.next());
                }
                listH = arrayList;
            } else {
                listH = p092v3.d.h(next);
            }
        } else {
            listH = p100x3.o.f9257k;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listH) {
            if (!o.a0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(p100x3.i.p(arrayList2));
        Iterator it = arrayList2.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                char cCharAt = str2.charAt(length);
                if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList3.add(Integer.valueOf(length));
        }
        Iterator it2 = arrayList3.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listH.size();
        int iN = p100x3.h.n(listH);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listH) {
            int i4 = length + 1;
            if (length < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            String str3 = (String) obj2;
            if ((length == 0 || length == iN) && o.a0(str3)) {
                strSubstring = null;
            } else {
                K3.i.e(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(A2.j.j("Requested character count ", iIntValue, " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
                K3.i.d(strSubstring, "substring(...)");
            }
            if (strSubstring != null) {
                arrayList4.add(strSubstring);
            }
            length = i4;
        }
        StringBuilder sb = new StringBuilder(length3);
        p100x3.g.u(arrayList4, sb, "\n", "", "", "...", null);
        return sb.toString();
    }
}
