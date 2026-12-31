package D;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f228a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static char[] f229b = new char[24];

    public static void a(String str, float f3) {
        if (Float.isNaN(f3)) {
            throw new IllegalArgumentException(str.concat(" must not be NaN"));
        }
        if (Float.isInfinite(f3)) {
            throw new IllegalArgumentException(str.concat(" must not be infinite"));
        }
    }

    public static void b(long j4, String str) {
        if (j4 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str.concat(" is out of range of [0, 9223372036854775807] (too low)"));
        }
        if (j4 <= Long.MAX_VALUE) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str.concat(" is out of range of [0, 9223372036854775807] (too high)"));
    }

    public static void c(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void d(long j4, StringBuilder sb) {
        synchronized (f228a) {
            sb.append(f229b, 0, e(j4));
        }
    }

    public static int e(long j4) {
        char c5;
        int i4;
        int i5;
        int i6;
        if (f229b.length < 0) {
            f229b = new char[0];
        }
        char[] cArr = f229b;
        if (j4 == 0) {
            cArr[0] = '0';
            return 1;
        }
        if (j4 > 0) {
            c5 = '+';
        } else {
            j4 = -j4;
            c5 = '-';
        }
        int i7 = (int) (j4 % 1000);
        int iFloor = (int) Math.floor(j4 / 1000);
        if (iFloor > 86400) {
            i4 = iFloor / 86400;
            iFloor -= 86400 * i4;
        } else {
            i4 = 0;
        }
        if (iFloor > 3600) {
            i5 = iFloor / 3600;
            iFloor -= i5 * 3600;
        } else {
            i5 = 0;
        }
        if (iFloor > 60) {
            int i8 = iFloor / 60;
            iFloor -= i8 * 60;
            i6 = i8;
        } else {
            i6 = 0;
        }
        cArr[0] = c5;
        int iF = f(cArr, i4, 'd', 1, false, 0);
        int iF2 = f(cArr, i5, 'h', iF, iF != 1, 0);
        int iF3 = f(cArr, i6, 'm', iF2, iF2 != 1, 0);
        int iF4 = f(cArr, i7, 'm', f(cArr, iFloor, 's', iF3, iF3 != 1, 0), true, 0);
        cArr[iF4] = 's';
        return iF4 + 1;
    }

    public static int f(char[] cArr, int i4, char c5, int i5, boolean z4, int i6) {
        int i7;
        if (!z4 && i4 <= 0) {
            return i5;
        }
        if ((!z4 || i6 < 3) && i4 <= 99) {
            i7 = i5;
        } else {
            int i8 = i4 / 100;
            cArr[i5] = (char) (i8 + 48);
            i7 = i5 + 1;
            i4 -= i8 * 100;
        }
        if ((z4 && i6 >= 2) || i4 > 9 || i5 != i7) {
            int i9 = i4 / 10;
            cArr[i7] = (char) (i9 + 48);
            i7++;
            i4 -= i9 * 10;
        }
        cArr[i7] = (char) (i4 + 48);
        cArr[i7 + 1] = c5;
        return i7 + 2;
    }
}
