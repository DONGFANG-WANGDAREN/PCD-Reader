package io.flutter.plugin.platform;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class y implements io.flutter.view.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f6399a;

    public y(z zVar) {
        this.f6399a = zVar;
    }

    @Override // io.flutter.view.y
    public final void onTrimMemory(int i4) {
        if (i4 != 80 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.f6399a.f6404p = true;
    }
}
