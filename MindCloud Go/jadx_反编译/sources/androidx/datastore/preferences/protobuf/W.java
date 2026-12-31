package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f3685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f3686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f3687c;

    static {
        Class<?> cls;
        Class<?> cls2;
        S s4 = S.f3677c;
        d0 d0Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f3685a = cls;
        try {
            S s5 = S.f3677c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                d0Var = (d0) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f3686b = d0Var;
        f3687c = new d0();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iL0 += C0148l.l0(((Integer) list.get(i4)).intValue());
        }
        return iL0;
    }

    public static int b(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0148l.j0(i4) + 4) * size;
    }

    public static int c(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0148l.j0(i4) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iL0 += C0148l.l0(((Integer) list.get(i4)).intValue());
        }
        return iL0;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iL0 += C0148l.l0(((Long) list.get(i4)).longValue());
        }
        return iL0;
    }

    public static int f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iK0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            int iIntValue = ((Integer) list.get(i4)).intValue();
            iK0 += C0148l.k0((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iK0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            long jLongValue = ((Long) list.get(i4)).longValue();
            iL0 += C0148l.l0((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iL0;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iK0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iK0 += C0148l.k0(((Integer) list.get(i4)).intValue());
        }
        return iK0;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iL0 += C0148l.l0(((Long) list.get(i4)).longValue());
        }
        return iL0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void k(d0 d0Var, Object obj, Object obj2) {
        d0Var.getClass();
        AbstractC0157v abstractC0157v = (AbstractC0157v) obj;
        c0 c0Var = abstractC0157v.unknownFields;
        c0 c0Var2 = ((AbstractC0157v) obj2).unknownFields;
        c0 c0Var3 = c0.f3704f;
        if (!c0Var3.equals(c0Var2)) {
            if (c0Var3.equals(c0Var)) {
                int i4 = c0Var.f3705a + c0Var2.f3705a;
                int[] iArrCopyOf = Arrays.copyOf(c0Var.f3706b, i4);
                System.arraycopy(c0Var2.f3706b, 0, iArrCopyOf, c0Var.f3705a, c0Var2.f3705a);
                Object[] objArrCopyOf = Arrays.copyOf(c0Var.f3707c, i4);
                System.arraycopy(c0Var2.f3707c, 0, objArrCopyOf, c0Var.f3705a, c0Var2.f3705a);
                c0Var = new c0(i4, iArrCopyOf, objArrCopyOf, true);
            } else {
                c0Var.getClass();
                if (!c0Var2.equals(c0Var3)) {
                    if (!c0Var.f3708e) {
                        throw new UnsupportedOperationException();
                    }
                    int i5 = c0Var.f3705a + c0Var2.f3705a;
                    c0Var.a(i5);
                    System.arraycopy(c0Var2.f3706b, 0, c0Var.f3706b, c0Var.f3705a, c0Var2.f3705a);
                    System.arraycopy(c0Var2.f3707c, 0, c0Var.f3707c, c0Var.f3705a, c0Var2.f3705a);
                    c0Var.f3705a = i5;
                }
            }
        }
        abstractC0157v.unknownFields = c0Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c0148l.q0(i4, ((Boolean) list.get(i5)).booleanValue());
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            Logger logger = C0148l.g;
            i6++;
        }
        c0148l.E0(i6);
        while (i5 < list.size()) {
            c0148l.o0(((Boolean) list.get(i5)).booleanValue() ? (byte) 1 : (byte) 0);
            i5++;
        }
    }

    public static void n(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                double dDoubleValue = ((Double) list.get(i5)).doubleValue();
                c0148l.getClass();
                c0148l.v0(Double.doubleToRawLongBits(dDoubleValue), i4);
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Double) list.get(i7)).getClass();
            Logger logger = C0148l.g;
            i6 += 8;
        }
        c0148l.E0(i6);
        while (i5 < list.size()) {
            c0148l.w0(Double.doubleToRawLongBits(((Double) list.get(i5)).doubleValue()));
            i5++;
        }
    }

    public static void o(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c0148l.x0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int iL0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iL0 += C0148l.l0(((Integer) list.get(i6)).intValue());
        }
        c0148l.E0(iL0);
        while (i5 < list.size()) {
            c0148l.y0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    public static void p(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c0148l.t0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Integer) list.get(i7)).getClass();
            Logger logger = C0148l.g;
            i6 += 4;
        }
        c0148l.E0(i6);
        while (i5 < list.size()) {
            c0148l.u0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    public static void q(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c0148l.v0(((Long) list.get(i5)).longValue(), i4);
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Long) list.get(i7)).getClass();
            Logger logger = C0148l.g;
            i6 += 8;
        }
        c0148l.E0(i6);
        while (i5 < list.size()) {
            c0148l.w0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    public static void r(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                float fFloatValue = ((Float) list.get(i5)).floatValue();
                c0148l.getClass();
                c0148l.t0(i4, Float.floatToRawIntBits(fFloatValue));
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Float) list.get(i7)).getClass();
            Logger logger = C0148l.g;
            i6 += 4;
        }
        c0148l.E0(i6);
        while (i5 < list.size()) {
            c0148l.u0(Float.floatToRawIntBits(((Float) list.get(i5)).floatValue()));
            i5++;
        }
    }

    public static void s(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c0148l.x0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int iL0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iL0 += C0148l.l0(((Integer) list.get(i6)).intValue());
        }
        c0148l.E0(iL0);
        while (i5 < list.size()) {
            c0148l.y0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    public static void t(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c0148l.F0(((Long) list.get(i5)).longValue(), i4);
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int iL0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iL0 += C0148l.l0(((Long) list.get(i6)).longValue());
        }
        c0148l.E0(iL0);
        while (i5 < list.size()) {
            c0148l.G0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    public static void u(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c0148l.t0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Integer) list.get(i7)).getClass();
            Logger logger = C0148l.g;
            i6 += 4;
        }
        c0148l.E0(i6);
        while (i5 < list.size()) {
            c0148l.u0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    public static void v(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c0148l.v0(((Long) list.get(i5)).longValue(), i4);
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Long) list.get(i7)).getClass();
            Logger logger = C0148l.g;
            i6 += 8;
        }
        c0148l.E0(i6);
        while (i5 < list.size()) {
            c0148l.w0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    public static void w(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                int iIntValue = ((Integer) list.get(i5)).intValue();
                c0148l.D0(i4, (iIntValue >> 31) ^ (iIntValue << 1));
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int iK0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int iIntValue2 = ((Integer) list.get(i6)).intValue();
            iK0 += C0148l.k0((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c0148l.E0(iK0);
        while (i5 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i5)).intValue();
            c0148l.E0((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i5++;
        }
    }

    public static void x(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                long jLongValue = ((Long) list.get(i5)).longValue();
                c0148l.F0((jLongValue >> 63) ^ (jLongValue << 1), i4);
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int iL0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            long jLongValue2 = ((Long) list.get(i6)).longValue();
            iL0 += C0148l.l0((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c0148l.E0(iL0);
        while (i5 < list.size()) {
            long jLongValue3 = ((Long) list.get(i5)).longValue();
            c0148l.G0((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i5++;
        }
    }

    public static void y(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c0148l.D0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int iK0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iK0 += C0148l.k0(((Integer) list.get(i6)).intValue());
        }
        c0148l.E0(iK0);
        while (i5 < list.size()) {
            c0148l.E0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    public static void z(int i4, List list, E e5, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e5.f3649a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c0148l.F0(((Long) list.get(i5)).longValue(), i4);
                i5++;
            }
            return;
        }
        c0148l.C0(i4, 2);
        int iL0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iL0 += C0148l.l0(((Long) list.get(i6)).longValue());
        }
        c0148l.E0(iL0);
        while (i5 < list.size()) {
            c0148l.G0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    public static Object j(Object obj, int i4, InterfaceC0158w interfaceC0158w, Object obj2, d0 d0Var) {
        return obj2;
    }
}
