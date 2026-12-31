package p054n1;

import E.C0001b;
import F.g;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import p015d0.D;

/* JADX INFO: loaded from: classes.dex */
public final class F extends C0001b {
    public final RecyclerView d;

    public F(RecyclerView recyclerView) {
        this.d = recyclerView;
        new E(this);
    }

    @Override // E.C0001b
    public final void a(View view, AccessibilityEvent accessibilityEvent) {
        super.a(view, accessibilityEvent);
        accessibilityEvent.setClassName(RecyclerView.class.getName());
        if (!(view instanceof RecyclerView) || this.d.l()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().A(accessibilityEvent);
        }
    }

    @Override // E.C0001b
    public final void b(View view, g gVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f362a;
        this.f282a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = this.d;
        if (recyclerView.l() || recyclerView.getLayoutManager() == null) {
            return;
        }
        t layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f7584b;
        D d = recyclerView2.f3906k;
        B b5 = recyclerView2.f3903h0;
        if (recyclerView2.canScrollVertically(-1) || layoutManager.f7584b.canScrollHorizontally(-1)) {
            accessibilityNodeInfo.addAction(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (layoutManager.f7584b.canScrollVertically(1) || layoutManager.f7584b.canScrollHorizontally(1)) {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(layoutManager.x(d, b5), layoutManager.q(d, b5), false, 0));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[PHI: r0
      0x0056: PHI (r0v8 int) = (r0v4 int), (r0v12 int) binds: [B:27:0x0073, B:19:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // E.C0001b
    public final boolean c(View view, int i4, Bundle bundle) {
        int iU;
        int iS;
        if (super.c(view, i4, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.d;
        if (!recyclerView.l() && recyclerView.getLayoutManager() != null) {
            t layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.f7584b;
            D d = recyclerView2.f3906k;
            if (i4 == 4096) {
                iU = recyclerView2.canScrollVertically(1) ? (layoutManager.g - layoutManager.u()) - layoutManager.r() : 0;
                if (layoutManager.f7584b.canScrollHorizontally(1)) {
                    iS = (layoutManager.f7587f - layoutManager.s()) - layoutManager.t();
                } else {
                    iS = 0;
                }
            } else if (i4 != 8192) {
                iS = 0;
                iU = 0;
            } else {
                iU = recyclerView2.canScrollVertically(-1) ? -((layoutManager.g - layoutManager.u()) - layoutManager.r()) : 0;
                if (layoutManager.f7584b.canScrollHorizontally(-1)) {
                    iS = -((layoutManager.f7587f - layoutManager.s()) - layoutManager.t());
                } else {
                    iS = 0;
                }
            }
            if (iU != 0 || iS != 0) {
                layoutManager.f7584b.r(iS, iU);
                return true;
            }
        }
        return false;
    }
}
