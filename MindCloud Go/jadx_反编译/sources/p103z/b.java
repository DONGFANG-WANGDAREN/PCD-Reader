package p103z;

import D.c;
import android.location.LocationRequest;
import android.os.Build;
import io.flutter.view.h;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p076s.e;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9274c;
    public final float d;

    public b(long j4, int i4, long j5, float f3) {
        this.f9273b = j4;
        this.f9272a = i4;
        this.f9274c = j5;
        this.d = f3;
    }

    public final LocationRequest a(String str) {
        long j4 = this.f9273b;
        if (Build.VERSION.SDK_INT >= 31) {
            return e.d(this);
        }
        Class cls = Integer.TYPE;
        Object obj = null;
        try {
            if (d.f9017a == null) {
                d.f9017a = Class.forName("android.location.LocationRequest");
            }
            Method method = d.f9018b;
            Class cls2 = Long.TYPE;
            if (method == null) {
                Method declaredMethod = d.f9017a.getDeclaredMethod("createFromDeprecatedProvider", String.class, cls2, Float.TYPE, Boolean.TYPE);
                d.f9018b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Object objInvoke = d.f9018b.invoke(null, str, Long.valueOf(j4), Float.valueOf(this.d), Boolean.FALSE);
            if (objInvoke != null) {
                if (d.f9019c == null) {
                    Method declaredMethod2 = d.f9017a.getDeclaredMethod("setQuality", cls);
                    d.f9019c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                d.f9019c.invoke(objInvoke, Integer.valueOf(this.f9272a));
                if (d.d == null) {
                    Method declaredMethod3 = d.f9017a.getDeclaredMethod("setFastestInterval", cls2);
                    d.d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                Method method2 = d.d;
                long j5 = this.f9274c;
                if (j5 != -1) {
                    j4 = j5;
                }
                method2.invoke(objInvoke, Long.valueOf(j4));
                obj = objInvoke;
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return h.g(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9272a == bVar.f9272a && this.f9273b == bVar.f9273b && this.f9274c == bVar.f9274c && Float.compare(bVar.d, this.d) == 0;
    }

    public final int hashCode() {
        int i4 = this.f9272a * 31;
        long j4 = this.f9273b;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f9274c;
        return i5 + ((int) (j5 ^ (j5 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        long j4 = this.f9273b;
        if (j4 != Long.MAX_VALUE) {
            sb.append("@");
            c.d(j4, sb);
            int i4 = this.f9272a;
            if (i4 == 100) {
                sb.append(" HIGH_ACCURACY");
            } else if (i4 == 102) {
                sb.append(" BALANCED");
            } else if (i4 == 104) {
                sb.append(" LOW_POWER");
            }
        } else {
            sb.append("PASSIVE");
        }
        long j5 = this.f9274c;
        if (j5 != -1 && j5 < j4) {
            sb.append(", minUpdateInterval=");
            c.d(j5, sb);
        }
        float f3 = this.d;
        if (f3 > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(f3);
        }
        if (0 > j4) {
            sb.append(", maxUpdateDelay=");
            c.d(0L, sb);
        }
        sb.append(']');
        return sb.toString();
    }
}
