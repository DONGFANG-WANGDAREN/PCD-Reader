package p036i2;

import android.os.Build;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import io.sentry.rrweb.RRWebVideoEvent;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f6209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f6210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f6211c;
    public static final Method d;

    static {
        Method method;
        Method method2;
        Method method3;
        Class cls = Integer.TYPE;
        Process.myUid();
        Method method4 = null;
        try {
            method = WorkSource.class.getMethod("add", cls);
        } catch (Exception unused) {
            method = null;
        }
        f6209a = method;
        try {
            method2 = WorkSource.class.getMethod("add", cls, String.class);
        } catch (Exception unused2) {
            method2 = null;
        }
        f6210b = method2;
        try {
            method3 = WorkSource.class.getMethod(RRWebVideoEvent.JsonKeys.SIZE, null);
        } catch (Exception unused3) {
            method3 = null;
        }
        f6211c = method3;
        try {
            WorkSource.class.getMethod("get", cls);
        } catch (Exception unused4) {
        }
        try {
            WorkSource.class.getMethod("getName", cls);
        } catch (Exception unused5) {
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                WorkSource.class.getMethod("createWorkChain", null);
            } catch (Exception e5) {
                Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e5);
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", cls, String.class);
            } catch (Exception e6) {
                Log.w("WorkSourceUtil", "Missing WorkChain class", e6);
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                method4 = WorkSource.class.getMethod("isEmpty", null);
                method4.setAccessible(true);
            } catch (Exception unused6) {
            }
        }
        d = method4;
    }
}
