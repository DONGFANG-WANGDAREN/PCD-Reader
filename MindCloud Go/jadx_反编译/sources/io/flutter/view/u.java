package io.flutter.view;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class u extends L1.g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f6539m;

    public u(String str) {
        this.f6539m = str;
    }

    @Override // L1.g
    public final void f(AccessibilityNodeInfo accessibilityNodeInfo, n nVar) {
        accessibilityNodeInfo.setClassName(this.f6539m);
    }
}
