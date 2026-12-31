package io.sentry.android.replay;

import K3.j;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerSpy$mViewsField$2 extends j implements J3.a {
    public static final WindowManagerSpy$mViewsField$2 INSTANCE = new WindowManagerSpy$mViewsField$2();

    public WindowManagerSpy$mViewsField$2() {
        super(0);
    }

    @Override // J3.a
    public final Field invoke() throws NoSuchFieldException {
        Class windowManagerClass = WindowManagerSpy.INSTANCE.getWindowManagerClass();
        if (windowManagerClass == null) {
            return null;
        }
        Field declaredField = windowManagerClass.getDeclaredField("mViews");
        declaredField.setAccessible(true);
        return declaredField;
    }
}
