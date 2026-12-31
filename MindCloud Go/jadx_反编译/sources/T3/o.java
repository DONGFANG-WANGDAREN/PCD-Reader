package T3;

import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class o extends m {
    public static boolean R(CharSequence charSequence, CharSequence charSequence2, boolean z4) {
        K3.i.e(charSequence, "<this>");
        K3.i.e(charSequence2, Request.JsonKeys.OTHER);
        if (charSequence2 instanceof String) {
            if (Y(charSequence, (String) charSequence2, 0, z4, 2) >= 0) {
                return true;
            }
        } else if (X(charSequence, charSequence2, 0, charSequence.length(), z4, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean S(String str, char c5) {
        return Z(str, c5, 0, 2) >= 0;
    }

    public static boolean T(String str, char c5) {
        return str.length() > 0 && k2.a.o(str.charAt(V(str)), c5, false);
    }

    public static boolean U(String str, String str2) {
        if (str == null) {
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final int V(CharSequence charSequence) {
        K3.i.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int W(CharSequence charSequence, String str, int i4, boolean z4) {
        K3.i.e(charSequence, "<this>");
        K3.i.e(str, "string");
        return (z4 || !(charSequence instanceof String)) ? X(charSequence, str, i4, charSequence.length(), z4, false) : ((String) charSequence).indexOf(str, i4);
    }

    public static final int X(CharSequence charSequence, CharSequence charSequence2, int i4, int i5, boolean z4, boolean z5) {
        Q3.a aVar;
        if (z5) {
            int iV = V(charSequence);
            if (i4 > iV) {
                i4 = iV;
            }
            if (i5 < 0) {
                i5 = 0;
            }
            aVar = new Q3.a(i4, i5, -1);
        } else {
            if (i4 < 0) {
                i4 = 0;
            }
            int length = charSequence.length();
            if (i5 > length) {
                i5 = length;
            }
            aVar = new Q3.c(i4, i5, 1);
        }
        boolean z6 = charSequence instanceof String;
        int i6 = aVar.f1412m;
        int i7 = aVar.f1411l;
        int i8 = aVar.f1410k;
        if (z6 && (charSequence2 instanceof String)) {
            if ((i6 > 0 && i8 <= i7) || (i6 < 0 && i7 <= i8)) {
                int i9 = i8;
                while (true) {
                    String str = (String) charSequence2;
                    boolean z7 = z4;
                    if (b0(0, i9, str.length(), str, (String) charSequence, z7)) {
                        return i9;
                    }
                    if (i9 != i7) {
                        i9 += i6;
                        z4 = z7;
                    }
                }
            }
        } else if ((i6 > 0 && i8 <= i7) || (i6 < 0 && i7 <= i8)) {
            while (!c0(charSequence2, charSequence, i8, charSequence2.length(), z4)) {
                if (i8 != i7) {
                    i8 += i6;
                }
            }
            return i8;
        }
        return -1;
    }

    public static /* synthetic */ int Y(CharSequence charSequence, String str, int i4, boolean z4, int i5) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        return W(charSequence, str, i4, z4);
    }

    public static int Z(String str, char c5, int i4, int i5) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        return str.indexOf(c5, i4);
    }

    public static boolean a0(CharSequence charSequence) {
        K3.i.e(charSequence, "<this>");
        for (int i4 = 0; i4 < charSequence.length(); i4++) {
            char cCharAt = charSequence.charAt(i4);
            if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean b0(int i4, int i5, int i6, String str, String str2, boolean z4) {
        K3.i.e(str, "<this>");
        K3.i.e(str2, Request.JsonKeys.OTHER);
        return !z4 ? str.regionMatches(i4, str2, i5, i6) : str.regionMatches(z4, i4, str2, i5, i6);
    }

    public static final boolean c0(CharSequence charSequence, CharSequence charSequence2, int i4, int i5, boolean z4) {
        K3.i.e(charSequence, "<this>");
        K3.i.e(charSequence2, Request.JsonKeys.OTHER);
        if (i4 >= 0 && charSequence.length() - i5 >= 0 && i4 <= charSequence2.length() - i5) {
            for (int i6 = 0; i6 < i5; i6++) {
                if (k2.a.o(charSequence.charAt(i6), charSequence2.charAt(i4 + i6), z4)) {
                }
            }
            return true;
        }
        return false;
    }

    public static String d0(String str, String str2, String str3) {
        int iW = W(str, str2, 0, false);
        if (iW < 0) {
            return str;
        }
        int length = str2.length();
        int i4 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i5 = 0;
        do {
            sb.append((CharSequence) str, i5, iW);
            sb.append(str3);
            i5 = iW + length;
            if (iW >= str.length()) {
                break;
            }
            iW = W(str, str2, iW + i4, false);
        } while (iW > 0);
        sb.append((CharSequence) str, i5, str.length());
        String string = sb.toString();
        K3.i.d(string, "toString(...)");
        return string;
    }

    public static final void e0(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(A2.j.i(i4, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List f0(CharSequence charSequence, String str, int i4) {
        e0(i4);
        int iW = W(charSequence, str, 0, false);
        if (iW == -1 || i4 == 1) {
            return p092v3.d.h(charSequence.toString());
        }
        boolean z4 = i4 > 0;
        int i5 = 10;
        if (z4 && i4 <= 10) {
            i5 = i4;
        }
        ArrayList arrayList = new ArrayList(i5);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iW).toString());
            length = str.length() + iW;
            if (z4 && arrayList.size() == i4 - 1) {
                break;
            }
            iW = W(charSequence, str, length, false);
        } while (iW != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List g0(String str, char[] cArr) {
        if (cArr.length == 1) {
            return f0(str, String.valueOf(cArr[0]), 0);
        }
        e0(0);
        S3.e eVar = new S3.e(new c(str, 0, new n(1, cArr)));
        ArrayList arrayList = new ArrayList(p100x3.i.p(eVar));
        Iterator it = eVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            Q3.c cVar = (Q3.c) bVar.next();
            K3.i.e(cVar, "range");
            arrayList.add(str.subSequence(cVar.f1410k, cVar.f1411l + 1).toString());
        }
    }

    public static List h0(String str, String[] strArr, int i4) {
        int i5 = (i4 & 4) != 0 ? 0 : 2;
        K3.i.e(str, "<this>");
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                return f0(str, str2, i5);
            }
        }
        e0(i5);
        S3.e eVar = new S3.e(new c(str, i5, new n(0, p100x3.f.q(strArr))));
        ArrayList arrayList = new ArrayList(p100x3.i.p(eVar));
        Iterator it = eVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            Q3.c cVar = (Q3.c) bVar.next();
            K3.i.e(cVar, "range");
            arrayList.add(str.subSequence(cVar.f1410k, cVar.f1411l + 1).toString());
        }
    }

    public static boolean i0(String str, String str2) {
        K3.i.e(str, "<this>");
        K3.i.e(str2, "prefix");
        return str.startsWith(str2);
    }

    public static String j0(String str, String str2) {
        K3.i.e(str2, "delimiter");
        int iY = Y(str, str2, 0, false, 6);
        if (iY == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iY, str.length());
        K3.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String k0(String str, String str2) {
        int iLastIndexOf = str.lastIndexOf(46, V(str));
        if (iLastIndexOf == -1) {
            return str2;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        K3.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static Integer l0(String str) {
        boolean z4;
        int i4;
        int i5;
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i6 = 0;
        char cCharAt = str.charAt(0);
        int i7 = -2147483647;
        if (cCharAt < '0') {
            i4 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z4 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i7 = Integer.MIN_VALUE;
                z4 = true;
            }
        } else {
            z4 = false;
            i4 = 0;
        }
        int i8 = -59652323;
        while (i4 < length) {
            int iDigit = Character.digit((int) str.charAt(i4), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i6 < i8 && (i8 != -59652323 || i6 < (i8 = i7 / 10))) || (i5 = i6 * 10) < i7 + iDigit) {
                return null;
            }
            i6 = i5 - iDigit;
            i4++;
        }
        return z4 ? Integer.valueOf(i6) : Integer.valueOf(-i6);
    }

    public static Long m0(String str) {
        boolean z4;
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i4 = 0;
        char cCharAt = str.charAt(0);
        long j4 = -9223372036854775807L;
        if (cCharAt < '0') {
            z4 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z4 = false;
                i4 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j4 = Long.MIN_VALUE;
                i4 = 1;
            }
        } else {
            z4 = false;
        }
        long j5 = 0;
        long j6 = -256204778801521550L;
        while (i4 < length) {
            int iDigit = Character.digit((int) str.charAt(i4), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j5 < j6) {
                if (j6 != -256204778801521550L) {
                    return null;
                }
                j6 = j4 / ((long) 10);
                if (j5 < j6) {
                    return null;
                }
            }
            long j7 = j5 * ((long) 10);
            long j8 = iDigit;
            if (j7 < j4 + j8) {
                return null;
            }
            j5 = j7 - j8;
            i4++;
        }
        return z4 ? Long.valueOf(j5) : Long.valueOf(-j5);
    }
}
