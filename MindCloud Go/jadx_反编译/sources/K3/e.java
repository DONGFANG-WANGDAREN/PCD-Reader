package K3;

import L2.C0073y;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class e implements R3.b, d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f890b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f891a;

    static {
        List listQ = p100x3.f.q(new Class[]{J3.a.class, Function1.class, Function2.class, J3.o.class, C0073y.class, J3.p.class, J3.q.class, J3.r.class, J3.s.class, J3.t.class, J3.b.class, J3.c.class, J3.d.class, J3.e.class, J3.f.class, J3.g.class, J3.h.class, J3.i.class, J3.j.class, J3.k.class, J3.l.class, J3.m.class, J3.n.class});
        ArrayList arrayList = new ArrayList(p100x3.i.p(listQ));
        int i4 = 0;
        for (Object obj : listQ) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new p097w3.c((Class) obj, Integer.valueOf(i4)));
            i4 = i5;
        }
        f890b = p100x3.r.s(arrayList);
    }

    public e(Class cls) {
        i.e(cls, "jClass");
        this.f891a = cls;
    }

    @Override // K3.d
    public final Class a() {
        return this.f891a;
    }

    public final String b() {
        String strD;
        Class cls = this.f891a;
        i.e(cls, "jClass");
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strD2 = u.d(cls.getName());
                return strD2 == null ? cls.getSimpleName() : strD2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strD = u.d(componentType.getName())) != null) {
                strConcat = strD.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return T3.o.j0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return T3.o.j0(simpleName, enclosingConstructor.getName() + '$');
        }
        int iZ = T3.o.Z(simpleName, '$', 0, 6);
        if (iZ == -1) {
            return simpleName;
        }
        String strSubstring = simpleName.substring(iZ + 1, simpleName.length());
        i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e) && V.i.m(this).equals(V.i.m((R3.b) obj));
    }

    public final int hashCode() {
        return V.i.m(this).hashCode();
    }

    public final String toString() {
        return this.f891a.toString() + " (Kotlin reflection is not available)";
    }
}
