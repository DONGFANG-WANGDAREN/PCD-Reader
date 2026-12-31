package io.flutter.plugin.platform;

import android.view.MotionEvent;

/* JADX INFO: renamed from: io.flutter.plugin.platform.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0217d extends W2.h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0214a f6325r;

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C0214a c0214a = this.f6325r;
        if (c0214a != null) {
            io.flutter.view.o oVar = c0214a.f6323a;
            if (oVar == null ? false : oVar.f(motionEvent, true)) {
                return true;
            }
        }
        return super.onHoverEvent(motionEvent);
    }
}
