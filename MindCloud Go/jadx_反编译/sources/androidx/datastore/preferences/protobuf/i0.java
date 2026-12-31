package androidx.datastore.preferences.protobuf;

import io.sentry.SentryLockReason;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f3731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f3732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h0 f3733c;
    public static final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f3734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f3735f;
    public static final boolean g;

    static {
        Unsafe unsafeI = i();
        f3731a = unsafeI;
        f3732b = AbstractC0139c.f3702a;
        boolean zH = h(Long.TYPE);
        boolean zH2 = h(Integer.TYPE);
        h0 g0Var = null;
        if (unsafeI != null) {
            if (!AbstractC0139c.a()) {
                g0Var = new g0(unsafeI);
            } else if (zH) {
                g0Var = new f0(unsafeI, 1);
            } else if (zH2) {
                g0Var = new f0(unsafeI, 0);
            }
        }
        f3733c = g0Var;
        d = g0Var == null ? false : g0Var.r();
        f3734e = g0Var == null ? false : g0Var.q();
        f3735f = e(byte[].class);
        e(boolean[].class);
        f(boolean[].class);
        e(int[].class);
        f(int[].class);
        e(long[].class);
        f(long[].class);
        e(float[].class);
        f(float[].class);
        e(double[].class);
        f(double[].class);
        e(Object[].class);
        f(Object[].class);
        Field fieldG = g();
        if (fieldG != null && g0Var != null) {
            g0Var.i(fieldG);
        }
        g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th) {
        Logger.getLogger(i0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static boolean b(long j4, Object obj) {
        return ((byte) ((f3733c.f((-4) & j4, obj) >>> ((int) (((~j4) & 3) << 3))) & 255)) != 0;
    }

    public static boolean c(long j4, Object obj) {
        return ((byte) ((f3733c.f((-4) & j4, obj) >>> ((int) ((j4 & 3) << 3))) & 255)) != 0;
    }

    public static Object d(Class cls) {
        try {
            return f3731a.allocateInstance(cls);
        } catch (InstantiationException e5) {
            throw new IllegalStateException(e5);
        }
    }

    public static int e(Class cls) {
        if (f3734e) {
            return f3733c.a(cls);
        }
        return -1;
    }

    public static void f(Class cls) {
        if (f3734e) {
            f3733c.b(cls);
        }
    }

    public static Field g() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC0139c.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField(SentryLockReason.JsonKeys.ADDRESS);
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static boolean h(Class cls) {
        if (!AbstractC0139c.a()) {
            return false;
        }
        try {
            Class cls2 = f3732b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Unsafe i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new e0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(byte[] bArr, long j4, byte b5) {
        f3733c.k(bArr, f3735f + j4, b5);
    }

    public static void k(Object obj, long j4, byte b5) {
        long j5 = (-4) & j4;
        int iF = f3733c.f(j5, obj);
        int i4 = ((~((int) j4)) & 3) << 3;
        m(j5, obj, ((255 & b5) << i4) | (iF & (~(255 << i4))));
    }

    public static void l(Object obj, long j4, byte b5) {
        long j5 = (-4) & j4;
        int i4 = (((int) j4) & 3) << 3;
        m(j5, obj, ((255 & b5) << i4) | (f3733c.f(j5, obj) & (~(255 << i4))));
    }

    public static void m(long j4, Object obj, int i4) {
        f3733c.n(j4, obj, i4);
    }

    public static void n(Object obj, long j4, long j5) {
        f3733c.o(obj, j4, j5);
    }

    public static void o(Object obj, long j4, Object obj2) {
        f3733c.p(obj, j4, obj2);
    }
}
