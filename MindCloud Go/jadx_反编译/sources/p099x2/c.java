package p099x2;

import java.math.RoundingMode;
import p000a.a;
import p093w.j;
import p093w.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9245a = 0;

    static {
        Math.log(2.0d);
    }

    public static boolean a(double d) {
        if (k.f(d)) {
            return d == 0.0d || 52 - Long.numberOfTrailingZeros(k.d(d)) <= Math.getExponent(d);
        }
        return false;
    }

    public static boolean b(double d) {
        if (d > 0.0d && k.f(d)) {
            long jD = k.d(d);
            if ((jD & (jD - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public static int c(double d) {
        boolean zB;
        RoundingMode roundingMode = RoundingMode.CEILING;
        boolean z4 = false;
        a.h("x must be positive and finite", d > 0.0d && k.f(d));
        int exponent = Math.getExponent(d);
        if (Math.getExponent(d) < -1022) {
            return c(d * 4.503599627370496E15d) - 52;
        }
        switch (b.f9244a[roundingMode.ordinal()]) {
            case 1:
                j.c(b(d));
                if (z4) {
                    return exponent + 1;
                }
                return exponent;
            case 2:
                if (z4) {
                    return exponent + 1;
                }
                return exponent;
            case 3:
                z4 = !b(d);
                if (z4) {
                    return exponent + 1;
                }
                return exponent;
            case 4:
                z4 = exponent < 0;
                zB = b(d);
                z4 &= !zB;
                if (z4) {
                    return exponent + 1;
                }
                return exponent;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                z4 = exponent >= 0;
                zB = b(d);
                z4 &= !zB;
                if (z4) {
                    return exponent + 1;
                }
                return exponent;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
            case 8:
                double dLongBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d) & 4503599627370495L) | 4607182418800017408L);
                if (dLongBitsToDouble * dLongBitsToDouble > 2.0d) {
                    z4 = true;
                }
                if (z4) {
                    return exponent + 1;
                }
                return exponent;
            default:
                throw new AssertionError();
        }
    }
}
