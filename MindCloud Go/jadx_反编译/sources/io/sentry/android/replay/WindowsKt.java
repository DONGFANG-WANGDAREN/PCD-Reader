package io.sentry.android.replay;

import K3.i;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class WindowsKt {
    public static final Window getPhoneWindow(View view) {
        i.e(view, "<this>");
        WindowSpy windowSpy = WindowSpy.INSTANCE;
        View rootView = view.getRootView();
        i.d(rootView, "getRootView(...)");
        return windowSpy.pullWindow(rootView);
    }
}
