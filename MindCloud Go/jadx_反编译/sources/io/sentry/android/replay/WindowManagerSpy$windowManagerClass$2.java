package io.sentry.android.replay;

import K3.j;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerSpy$windowManagerClass$2 extends j implements J3.a {
    public static final WindowManagerSpy$windowManagerClass$2 INSTANCE = new WindowManagerSpy$windowManagerClass$2();

    public WindowManagerSpy$windowManagerClass$2() {
        super(0);
    }

    @Override // J3.a
    public final Class<?> invoke() {
        try {
            return Class.forName("android.view.WindowManagerGlobal");
        } catch (Throwable th) {
            Log.w("WindowManagerSpy", th);
            return null;
        }
    }
}
