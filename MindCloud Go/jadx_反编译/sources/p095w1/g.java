package p095w1;

import K3.i;
import io.sentry.SentryEvent;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p000a.a;
import p093w.j;
import p097w3.d;
import p102y2.b;
import p102y2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Class f9058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f9059b;

    public static List a(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new b(0, iArr.length, iArr);
    }

    public static int b(int i4, int i5) {
        long j4 = ((long) i4) + ((long) i5);
        int i6 = (int) j4;
        if (j4 == ((long) i6)) {
            return i6;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + i4 + ", " + i5 + ")");
    }

    public static int c(long j4) {
        int i4 = (int) j4;
        a.k(((long) i4) == j4, "Out of range: %s", j4);
        return i4;
    }

    public static final d e(Throwable th) {
        i.e(th, SentryEvent.JsonKeys.EXCEPTION);
        return new d(th);
    }

    public static String f(Object obj, String str) {
        i.e(obj, "value");
        return str + " value: " + obj;
    }

    public static int g(int i4, int i5) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i5 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i6 = i4 / i5;
        int i7 = i4 - (i5 * i6);
        if (i7 == 0) {
            return i6;
        }
        int i8 = ((i4 ^ i5) >> 31) | 1;
        switch (p099x2.d.f9246a[roundingMode.ordinal()]) {
            case 1:
                j.c(i7 == 0);
                return i6;
            case 2:
                return i6;
            case 3:
                if (i8 >= 0) {
                    return i6;
                }
                break;
            case 4:
                break;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                if (i8 <= 0) {
                    return i6;
                }
                break;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
            case 8:
                int iAbs = Math.abs(i7);
                int iAbs2 = iAbs - (Math.abs(i5) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i6;
                }
                if (iAbs2 <= 0) {
                    return i6;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i6 + i8;
    }

    public static int h(byte b5, byte b6, byte b7, byte b8) {
        return (b5 << 24) | ((b6 & 255) << 16) | ((b7 & 255) << 8) | (b8 & 255);
    }

    public static int i(int i4, int i5, int i6, int[] iArr) {
        while (i5 < i6) {
            if (iArr[i5] == i4) {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    public static int j(int i4) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i4 <= 0) {
            throw new IllegalArgumentException(A2.j.j("x (", i4, ") must be > 0"));
        }
        switch (p099x2.d.f9246a[roundingMode.ordinal()]) {
            case 1:
                j.c((i4 > 0) & (((i4 + (-1)) & i4) == 0));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return 32 - Integer.numberOfLeadingZeros(i4 - 1);
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i4);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i4))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i4);
    }

    public static int k(int i4) {
        int i5 = i4 % 65536;
        return i5 >= 0 ? i5 : i5 + 65536;
    }

    public static int m(long j4) {
        if (j4 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j4 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j4;
    }

    public static final void n(Object obj) {
        if (obj instanceof d) {
            throw ((d) obj).f9082k;
        }
    }

    public static int[] o(Collection collection) {
        if (collection instanceof b) {
            b bVar = (b) collection;
            return Arrays.copyOfRange(bVar.f9267k, bVar.f9268l, bVar.f9269m);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            Object obj = array[i4];
            obj.getClass();
            iArr[i4] = ((Number) obj).intValue();
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Integer p(String str) {
        byte b5;
        Integer num;
        Long lValueOf;
        byte b6;
        str.getClass();
        if (str.isEmpty()) {
            lValueOf = 0;
            num = null;
        } else {
            int i4 = str.charAt(0) == '-' ? 1 : 0;
            if (i4 == str.length()) {
                lValueOf = 0;
                num = null;
            } else {
                int i5 = i4 + 1;
                char cCharAt = str.charAt(i4);
                if (cCharAt < 128) {
                    b5 = c.f9270a[cCharAt];
                } else {
                    byte[] bArr = c.f9270a;
                    b5 = -1;
                }
                if (b5 < 0 || b5 >= 10) {
                    num = null;
                    lValueOf = num;
                } else {
                    long j4 = -b5;
                    long j5 = 10;
                    long j6 = Long.MIN_VALUE / j5;
                    while (true) {
                        if (i5 < str.length()) {
                            int i6 = i5 + 1;
                            char cCharAt2 = str.charAt(i5);
                            if (cCharAt2 < 128) {
                                b6 = c.f9270a[cCharAt2];
                            } else {
                                byte[] bArr2 = c.f9270a;
                                b6 = -1;
                            }
                            if (b6 < 0 || b6 >= 10 || j4 < j6) {
                                num = null;
                            } else {
                                long j7 = j4 * j5;
                                num = null;
                                long j8 = b6;
                                if (j7 >= j8 - Long.MIN_VALUE) {
                                    j4 = j7 - j8;
                                    i5 = i6;
                                }
                            }
                        } else {
                            num = null;
                            if (i4 != 0) {
                                lValueOf = Long.valueOf(j4);
                            } else if (j4 != Long.MIN_VALUE) {
                                lValueOf = Long.valueOf(-j4);
                            }
                        }
                        lValueOf = num;
                    }
                }
            }
        }
        return (lValueOf == 0 || lValueOf.longValue() != ((long) lValueOf.intValue())) ? num : Integer.valueOf(lValueOf.intValue());
    }

    public abstract Object d();

    public abstract g l(String str, Function1 function1);
}
