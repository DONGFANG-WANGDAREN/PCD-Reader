package p092v3;

import A2.j;
import D1.b;
import E.K;
import E.M;
import E.N;
import E.O;
import E.P;
import E.Q;
import E.S;
import E.T;
import E.h0;
import K3.i;
import T3.o;
import X2.c;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000a.a;
import p099x2.e;
import z1.m;
import z1.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Class f9017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f9018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f9019c;
    public static Method d;

    public static void a(Context context, b bVar) {
        Rect rect;
        T m4;
        h0 h0VarB;
        Activity activityF = f(context);
        if (activityF != null) {
            m.f9431a.getClass();
            int i4 = n.f9432b;
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 30) {
                rect = ((WindowManager) activityF.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
                i.d(rect, "wm.maximumWindowMetrics.bounds");
            } else {
                Object systemService = activityF.getSystemService("window");
                i.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                i.d(defaultDisplay, "display");
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i5 < 30) {
                if (i5 >= 36) {
                    m4 = new S();
                } else if (i5 >= 35) {
                    m4 = new Q();
                } else if (i5 >= 34) {
                    m4 = new P();
                } else if (i5 >= 31) {
                    m4 = new O();
                } else if (i5 >= 30) {
                    m4 = new N();
                } else {
                    m4 = i5 >= 29 ? new M() : new K();
                }
                h0VarB = m4.b();
                i.d(h0VarB, "{\n            WindowInse…ilder().build()\n        }");
            } else {
                if (i5 < 30) {
                    throw new Exception("Incompatible SDK version");
                }
                h0VarB = b.f232a.a(activityF);
            }
            int i6 = rect.left;
            int i7 = rect.top;
            int i8 = rect.right;
            int i9 = rect.bottom;
            if (i6 > i8) {
                throw new IllegalArgumentException(j.h(i6, i8, "Left must be less than or equal to right, left: ", ", right: ").toString());
            }
            if (i7 > i9) {
                throw new IllegalArgumentException(j.h(i7, i9, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
            }
            i.e(h0VarB, "_windowInsetsCompat");
            ((c) bVar).f2910a.updateDisplayMetrics(0, new Rect(i6, i7, i8, i9).width(), new Rect(i6, i7, i8, i9).height(), context.getResources().getDisplayMetrics().density);
        }
    }

    public static long b(long j4, long j5) {
        long j6 = j4 + j5;
        if (((j4 ^ j5) < 0) || ((j4 ^ j6) >= 0)) {
            return j6;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + j4 + ", " + j5 + ")");
    }

    public static long[] c(long[]... jArr) {
        long length = 0;
        for (long[] jArr2 : jArr) {
            length += (long) jArr2.length;
        }
        int i4 = (int) length;
        a.k(length == ((long) i4), "the total number of elements (%s) in the arrays must fit in an int", length);
        long[] jArr3 = new long[i4];
        int length2 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, length2, jArr4.length);
            length2 += jArr4.length;
        }
        return jArr3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static long d(long j4, long j5, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j6 = j4 / j5;
        long j7 = j4 - (j5 * j6);
        if (j7 == 0) {
            return j6;
        }
        int i4 = ((int) ((j4 ^ j5) >> 63)) | 1;
        switch (e.f9247a[roundingMode.ordinal()]) {
            case 1:
                p093w.j.c(j7 == 0);
                return j6;
            case 2:
                return j6;
            case 3:
                if (i4 >= 0) {
                    return j6;
                }
                return j6 + ((long) i4);
            case 4:
                return j6 + ((long) i4);
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                if (i4 <= 0) {
                    return j6;
                }
                return j6 + ((long) i4);
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
            case 8:
                long jAbs = Math.abs(j7);
                long jAbs2 = jAbs - (Math.abs(j5) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j6) == 0)) {
                        return j6;
                    }
                } else if (jAbs2 <= 0) {
                    return j6;
                }
                return j6 + ((long) i4);
            default:
                throw new AssertionError();
        }
    }

    public static long e(long j4, long j5) {
        p093w.j.b(j4, "a");
        p093w.j.b(j5, "b");
        if (j4 == 0) {
            return j5;
        }
        if (j5 == 0) {
            return j4;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
        long jNumberOfTrailingZeros = j4 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j5);
        long j6 = j5 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j6) {
            long j7 = jNumberOfTrailingZeros - j6;
            long j8 = (j7 >> 63) & j7;
            long j9 = (j7 - j8) - j8;
            j6 += j8;
            jNumberOfTrailingZeros = j9 >> Long.numberOfTrailingZeros(j9);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static Activity f(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return f(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static int g(long j4) {
        return (int) (j4 ^ (j4 >>> 32));
    }

    public static List h(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        i.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static p095w1.i i(String str) {
        String strGroup;
        if (str == null || o.a0(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
        if (!matcher.matches() || (strGroup = matcher.group(1)) == null) {
            return null;
        }
        int i4 = Integer.parseInt(strGroup);
        String strGroup2 = matcher.group(2);
        if (strGroup2 == null) {
            return null;
        }
        int i5 = Integer.parseInt(strGroup2);
        String strGroup3 = matcher.group(3);
        if (strGroup3 == null) {
            return null;
        }
        int i6 = Integer.parseInt(strGroup3);
        String strGroup4 = matcher.group(4) != null ? matcher.group(4) : "";
        i.d(strGroup4, "description");
        return new p095w1.i(i4, i5, i6, strGroup4);
    }

    public static long j(long j4, long j5) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j5) + Long.numberOfLeadingZeros(j5) + Long.numberOfLeadingZeros(~j4) + Long.numberOfLeadingZeros(j4);
        if (iNumberOfLeadingZeros > 65) {
            return j4 * j5;
        }
        long j6 = ((j4 ^ j5) >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j5 == Long.MIN_VALUE) & (j4 < 0)))) {
            long j7 = j4 * j5;
            if (j4 == 0 || j7 / j4 == j5) {
                return j7;
            }
        }
        return j6;
    }

    public static boolean k(View view, c cVar) {
        if (view != null) {
            if (cVar.a(view)) {
                return true;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                    if (k(viewGroup.getChildAt(i4), cVar)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public abstract void l(ArrayList arrayList);
}
