package p066q;

import A2.j;
import M.i;
import p088u3.C0342a;
import p088u3.C0348g;
import p095w1.g;
import p097w3.e;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static int a(int i4) {
        for (int i5 : i.b(4)) {
            if (b(i5) == i4) {
                return i5;
            }
        }
        throw new IllegalArgumentException(j.i(i4, "Invalid rotation degrees specified: "));
    }

    public static /* synthetic */ int b(int i4) {
        if (i4 == 1) {
            return 0;
        }
        if (i4 == 2) {
            return 90;
        }
        if (i4 == 3) {
            return 180;
        }
        if (i4 == 4) {
            return 270;
        }
        throw null;
    }

    public static String c(String str, String str2) {
        return str + str2;
    }

    public static String d(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String e(StringBuilder sb, int i4, String str) {
        sb.append(i4);
        sb.append(str);
        return sb.toString();
    }

    public static String f(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static void g(Object obj, String str, String str2, String str3, String str4) {
        C0348g.l(str4, obj, e.a(g.e(new C0342a(str, str2, str3))));
    }

    public static void h(String str, String str2, String str3) {
        g.e(new C0342a(str, str2, str3));
    }

    public static void i(C0342a c0342a, String str, Object obj) {
        C0348g.l(str, obj, e.a(g.e(c0342a)));
    }
}
