package io.flutter.view;

import android.view.accessibility.AccessibilityManager;
import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class d implements AccessibilityManager.AccessibilityStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f6421a;

    public d(o oVar) {
        this.f6421a = oVar;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z4) {
        o oVar = this.f6421a;
        C1.i iVar = oVar.f6510b;
        if (oVar.u) {
            return;
        }
        if (z4) {
            ((FlutterJNI) iVar.f206m).setSemanticsEnabled(true);
        } else {
            oVar.k(false);
            ((FlutterJNI) iVar.f206m).setSemanticsEnabled(false);
        }
        C1.l lVar = oVar.f6524s;
        if (lVar != null) {
            boolean zIsTouchExplorationEnabled = oVar.f6511c.isTouchExplorationEnabled();
            W2.n nVar = (W2.n) lVar.f215l;
            if (nVar.f2651q.f2911b.f6252a.getIsSoftwareRenderingEnabled()) {
                nVar.setWillNotDraw(false);
            } else {
                nVar.setWillNotDraw((z4 || zIsTouchExplorationEnabled) ? false : true);
            }
        }
    }
}
