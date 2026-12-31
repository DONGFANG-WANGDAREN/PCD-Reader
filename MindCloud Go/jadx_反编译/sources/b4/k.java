package b4;

import Z3.t;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f4393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f4394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4395c;
    public static final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f4396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f4397f;

    static {
        String property;
        int i4 = t.f3312a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f4393a = property;
        f4394b = Z3.a.i("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i5 = t.f3312a;
        if (i5 < 2) {
            i5 = 2;
        }
        f4395c = Z3.a.j(i5, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        d = Z3.a.j(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f4396e = TimeUnit.SECONDS.toNanos(Z3.a.i("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f4397f = g.f4388a;
    }
}
