package p095w1;

import B1.b;
import K3.e;
import K3.i;
import K3.s;
import K3.u;
import io.sentry.protocol.Request;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Map;
import p097w3.h;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f9050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9051b;

    public c(e eVar, b bVar) {
        this.f9050a = eVar;
        this.f9051b = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        boolean zIsInstance;
        String strB;
        i.e(obj, "obj");
        i.e(method, Request.JsonKeys.METHOD);
        boolean zA = i.a(method.getName(), "accept");
        b bVar = this.f9051b;
        strB = null;
        strB = null;
        strB = null;
        String strB2 = null;
        boolean z4 = false;
        if (!zA || objArr == null || objArr.length != 1) {
            if ((i.a(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) == true) {
                return Boolean.valueOf(obj == (objArr != null ? objArr[0] : null));
            }
            if ((i.a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) == true) {
                return Integer.valueOf(bVar.hashCode());
            }
            if (i.a(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                z4 = true;
            }
            if (z4) {
                return bVar.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
        Object obj2 = objArr[0];
        Class cls = this.f9050a.f891a;
        i.e(cls, "jClass");
        Map map = e.f890b;
        i.c(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            zIsInstance = u.c(num.intValue(), obj2);
        } else {
            zIsInstance = (cls.isPrimitive() ? V.i.m(s.a(cls)) : cls).isInstance(obj2);
        }
        if (zIsInstance) {
            i.c(obj2, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            bVar.invoke(obj2);
            return h.f9088a;
        }
        StringBuilder sb = new StringBuilder("Value cannot be cast to ");
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            if (cls.isArray()) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (strB = u.b(componentType.getName())) != null) {
                    strB2 = strB.concat("Array");
                }
                if (strB2 == null) {
                    strB2 = "kotlin.Array";
                }
            } else {
                strB2 = u.b(cls.getName());
                if (strB2 == null) {
                    strB2 = cls.getCanonicalName();
                }
            }
        }
        sb.append(strB2);
        throw new ClassCastException(sb.toString());
    }
}
