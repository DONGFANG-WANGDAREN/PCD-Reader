package B3;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Method f186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Method f187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Method f188c;

    public f(Method method, Method method2, Method method3) {
        this.f186a = method;
        this.f187b = method2;
        this.f188c = method3;
    }

    public static void a() {
        if (Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }
}
