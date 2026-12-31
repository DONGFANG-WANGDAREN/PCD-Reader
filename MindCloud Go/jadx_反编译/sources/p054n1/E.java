package p054n1;

import E.C0001b;
import F.g;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import p015d0.D;

/* JADX INFO: loaded from: classes.dex */
public final class E extends C0001b {
    public final F d;

    public E(F f3) {
        this.d = f3;
    }

    @Override // E.C0001b
    public final void b(View view, g gVar) {
        this.f282a.onInitializeAccessibilityNodeInfo(view, gVar.f362a);
        F f3 = this.d;
        RecyclerView recyclerView = f3.d;
        RecyclerView recyclerView2 = f3.d;
        if (recyclerView.l() || recyclerView2.getLayoutManager() == null) {
            return;
        }
        recyclerView2.getLayoutManager().getClass();
        RecyclerView.j(view);
    }

    @Override // E.C0001b
    public final boolean c(View view, int i4, Bundle bundle) {
        if (super.c(view, i4, bundle)) {
            return true;
        }
        F f3 = this.d;
        RecyclerView recyclerView = f3.d;
        RecyclerView recyclerView2 = f3.d;
        if (!recyclerView.l() && recyclerView2.getLayoutManager() != null) {
            D d = recyclerView2.getLayoutManager().f7584b.f3906k;
        }
        return false;
    }
}
