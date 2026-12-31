package io.sentry.android.replay;

import K3.j;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerSpy$windowManagerInstance$2 extends j implements J3.a {
    public static final WindowManagerSpy$windowManagerInstance$2 INSTANCE = new WindowManagerSpy$windowManagerInstance$2();

    public WindowManagerSpy$windowManagerInstance$2() {
        super(0);
    }

    @Override // J3.a
    public final Object invoke() {
        Method method;
        Class windowManagerClass = WindowManagerSpy.INSTANCE.getWindowManagerClass();
        if (windowManagerClass == null || (method = windowManagerClass.getMethod("getInstance", null)) == null) {
            return null;
        }
        return method.invoke(null, null);
    }
}
