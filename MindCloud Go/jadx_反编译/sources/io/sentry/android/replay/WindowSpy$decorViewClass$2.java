package io.sentry.android.replay;

import K3.j;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class WindowSpy$decorViewClass$2 extends j implements J3.a {
    public static final WindowSpy$decorViewClass$2 INSTANCE = new WindowSpy$decorViewClass$2();

    public WindowSpy$decorViewClass$2() {
        super(0);
    }

    @Override // J3.a
    public final Class<?> invoke() {
        try {
            return Class.forName("com.android.internal.policy.DecorView");
        } catch (Throwable th) {
            Log.d("WindowSpy", "Unexpected exception loading DecorView on API " + Build.VERSION.SDK_INT, th);
            return null;
        }
    }
}
