package p100x3;

import K3.i;
import L2.j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import p092v3.d;
import p095w1.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends g {
    public static List q(Object[] objArr) {
        i.e(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        i.d(listAsList, "asList(...)");
        return listAsList;
    }

    public static void r(int i4, int i5, int i6, int[] iArr, int[] iArr2) {
        i.e(iArr, "<this>");
        i.e(iArr2, "destination");
        System.arraycopy(iArr, i5, iArr2, i4, i6 - i5);
    }

    public static void s(int i4, int i5, int i6, Object[] objArr, Object[] objArr2) {
        i.e(objArr, "<this>");
        i.e(objArr2, "destination");
        System.arraycopy(objArr, i5, objArr2, i4, i6 - i5);
    }

    public static /* synthetic */ void t(int i4, int i5, int i6, Object[] objArr, Object[] objArr2) {
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        s(0, i4, i5, objArr, objArr2);
    }

    public static Object u(Object[] objArr) {
        i.e(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static String v(byte[] bArr, String str, j0 j0Var, int i4) {
        String str2 = (i4 & 2) != 0 ? "" : "[";
        String str3 = (i4 & 4) == 0 ? "]" : "";
        if ((i4 & 32) != 0) {
            j0Var = null;
        }
        i.e(bArr, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i5 = 0;
        for (byte b5 : bArr) {
            i5++;
            if (i5 > 1) {
                sb.append((CharSequence) str);
            }
            if (j0Var != null) {
                sb.append((CharSequence) j0Var.invoke(Byte.valueOf(b5)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b5));
            }
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    public static List w(double[] dArr) {
        i.e(dArr, "<this>");
        int length = dArr.length;
        if (length == 0) {
            return o.f9257k;
        }
        if (length == 1) {
            return d.h(Double.valueOf(dArr[0]));
        }
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d : dArr) {
            arrayList.add(Double.valueOf(d));
        }
        return arrayList;
    }

    public static List x(float[] fArr) {
        int length = fArr.length;
        if (length == 0) {
            return o.f9257k;
        }
        if (length == 1) {
            return d.h(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f3 : fArr) {
            arrayList.add(Float.valueOf(f3));
        }
        return arrayList;
    }

    public static List y(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return o.f9257k;
        }
        if (length == 1) {
            return d.h(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i4 : iArr) {
            arrayList.add(Integer.valueOf(i4));
        }
        return arrayList;
    }

    public static List z(long[] jArr) {
        i.e(jArr, "<this>");
        int length = jArr.length;
        if (length == 0) {
            return o.f9257k;
        }
        if (length == 1) {
            return d.h(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j4 : jArr) {
            arrayList.add(Long.valueOf(j4));
        }
        return arrayList;
    }
}
