package B3;

import K3.i;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements p106z3.c, d, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p106z3.c f182k;

    public a(p106z3.c cVar) {
        this.f182k = cVar;
    }

    public p106z3.c c(Object obj, p106z3.c cVar) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    @Override // B3.d
    public d d() {
        p106z3.c cVar = this.f182k;
        if (cVar instanceof d) {
            return (d) cVar;
        }
        return null;
    }

    public StackTraceElement e() {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str = null;
        if (eVar == null || eVar.v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i4 = iIntValue >= 0 ? eVar.l()[iIntValue] : -1;
        f fVar = g.f190b;
        f fVar2 = g.f189a;
        if (fVar == null) {
            try {
                f fVar3 = new f(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                g.f190b = fVar3;
                fVar = fVar3;
            } catch (Exception unused2) {
                g.f190b = fVar2;
                fVar = fVar2;
            }
        }
        if (fVar != fVar2 && (method = fVar.f186a) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = fVar.f187b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = fVar.f188c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = eVar.c();
        } else {
            strC = str + '/' + eVar.c();
        }
        return new StackTraceElement(strC, eVar.m(), eVar.f(), i4);
    }

    public abstract Object f(Object obj);

    @Override // p106z3.c
    public final void resumeWith(Object obj) {
        p106z3.c cVar = this;
        while (true) {
            a aVar = (a) cVar;
            p106z3.c cVar2 = aVar.f182k;
            i.b(cVar2);
            try {
                obj = aVar.f(obj);
                if (obj == A3.a.f67k) {
                    return;
                }
            } catch (Throwable th) {
                obj = p095w1.g.e(th);
            }
            aVar.g();
            if (!(cVar2 instanceof a)) {
                cVar2.resumeWith(obj);
                return;
            }
            cVar = cVar2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objE = e();
        if (objE == null) {
            objE = getClass().getName();
        }
        sb.append(objE);
        return sb.toString();
    }

    public void g() {
    }
}
