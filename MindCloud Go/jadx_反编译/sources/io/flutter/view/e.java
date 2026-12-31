package io.flutter.view;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes.dex */
public final class e implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccessibilityManager f6422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f6423b;

    public e(o oVar, AccessibilityManager accessibilityManager) {
        this.f6423b = oVar;
        this.f6422a = accessibilityManager;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z4) {
        o oVar = this.f6423b;
        if (oVar.u) {
            return;
        }
        boolean z5 = false;
        if (!z4) {
            oVar.k(false);
            n nVar = oVar.f6521p;
            if (nVar != null) {
                oVar.h(nVar.f6482b, 256);
                oVar.f6521p = null;
            }
        }
        C1.l lVar = oVar.f6524s;
        if (lVar != null) {
            boolean zIsEnabled = this.f6422a.isEnabled();
            W2.n nVar2 = (W2.n) lVar.f215l;
            if (nVar2.f2651q.f2911b.f6252a.getIsSoftwareRenderingEnabled()) {
                nVar2.setWillNotDraw(false);
                return;
            }
            if (!zIsEnabled && !z4) {
                z5 = true;
            }
            nVar2.setWillNotDraw(z5);
        }
    }
}
