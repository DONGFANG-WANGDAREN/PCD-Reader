package io.flutter.plugin.platform;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class u extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0214a f6390k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f6391l;

    public u(Context context, C0214a c0214a, View view) {
        super(context);
        this.f6390k = c0214a;
        this.f6391l = view;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        io.flutter.view.o oVar = this.f6390k.f6323a;
        if (oVar == null) {
            return false;
        }
        return oVar.a(this.f6391l, view, accessibilityEvent);
    }
}
