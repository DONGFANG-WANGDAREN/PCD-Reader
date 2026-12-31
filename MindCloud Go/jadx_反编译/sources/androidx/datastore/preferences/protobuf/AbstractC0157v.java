package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0157v extends AbstractC0137a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0157v> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected c0 unknownFields;

    public AbstractC0157v() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = c0.f3704f;
    }

    public static AbstractC0157v d(Class cls) {
        AbstractC0157v abstractC0157v = defaultInstanceMap.get(cls);
        if (abstractC0157v == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0157v = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException("Class initialization cannot fail.", e5);
            }
        }
        if (abstractC0157v != null) {
            return abstractC0157v;
        }
        AbstractC0157v abstractC0157v2 = (AbstractC0157v) ((AbstractC0157v) i0.d(cls)).c(6);
        if (abstractC0157v2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC0157v2);
        return abstractC0157v2;
    }

    public static Object e(Method method, AbstractC0157v abstractC0157v, Object... objArr) {
        try {
            return method.invoke(abstractC0157v, objArr);
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e5);
        } catch (InvocationTargetException e6) {
            Throwable cause = e6.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static final boolean f(AbstractC0157v abstractC0157v, boolean z4) {
        byte bByteValue = ((Byte) abstractC0157v.c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        S s4 = S.f3677c;
        s4.getClass();
        boolean zE = s4.a(abstractC0157v.getClass()).e(abstractC0157v);
        if (z4) {
            abstractC0157v.c(2);
        }
        return zE;
    }

    public static void j(Class cls, AbstractC0157v abstractC0157v) {
        abstractC0157v.h();
        defaultInstanceMap.put(cls, abstractC0157v);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0137a
    public final int a(V v4) {
        int iH;
        int iH2;
        if (g()) {
            if (v4 == null) {
                S s4 = S.f3677c;
                s4.getClass();
                iH2 = s4.a(getClass()).h(this);
            } else {
                iH2 = v4.h(this);
            }
            if (iH2 >= 0) {
                return iH2;
            }
            throw new IllegalStateException(A2.j.i(iH2, "serialized size must be non-negative, was "));
        }
        int i4 = this.memoizedSerializedSize;
        if ((i4 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i4 & Integer.MAX_VALUE;
        }
        if (v4 == null) {
            S s5 = S.f3677c;
            s5.getClass();
            iH = s5.a(getClass()).h(this);
        } else {
            iH = v4.h(this);
        }
        k(iH);
        return iH;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0137a
    public final void b(C0148l c0148l) {
        S s4 = S.f3677c;
        s4.getClass();
        V vA = s4.a(getClass());
        E e5 = c0148l.f3743b;
        if (e5 == null) {
            e5 = new E(c0148l);
        }
        vA.b(this, e5);
    }

    public abstract Object c(int i4);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        S s4 = S.f3677c;
        s4.getClass();
        return s4.a(getClass()).f(this, (AbstractC0157v) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            S s4 = S.f3677c;
            s4.getClass();
            return s4.a(getClass()).c(this);
        }
        if (this.memoizedHashCode == 0) {
            S s5 = S.f3677c;
            s5.getClass();
            this.memoizedHashCode = s5.a(getClass()).c(this);
        }
        return this.memoizedHashCode;
    }

    public final AbstractC0157v i() {
        return (AbstractC0157v) c(4);
    }

    public final void k(int i4) {
        if (i4 < 0) {
            throw new IllegalStateException(A2.j.i(i4, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i4 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = L.f3659a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        L.c(this, sb, 0);
        return sb.toString();
    }
}
