package androidx.recyclerview.widget;

import A2.j;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import p015d0.D;
import p030g3.n;
import p054n1.B;
import p054n1.C0299i;
import p054n1.t;
import p054n1.u;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3861p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final n f3862q;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        super(context, attributeSet, i4, i5);
        this.f3861p = -1;
        new SparseIntArray();
        new SparseIntArray();
        n nVar = new n(18);
        this.f3862q = nVar;
        new Rect();
        int i6 = t.w(context, attributeSet, i4, i5).f7572c;
        if (i6 == this.f3861p) {
            return;
        }
        if (i6 < 1) {
            throw new IllegalArgumentException(j.i(i6, "Span count should be at least 1. Provided "));
        }
        this.f3861p = i6;
        ((SparseIntArray) nVar.f5707l).clear();
        H();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q(boolean z4) {
        if (z4) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.Q(false);
    }

    public final int R(D d, B b5, int i4) {
        boolean z4 = b5.f7509c;
        n nVar = this.f3862q;
        if (!z4) {
            nVar.getClass();
            return n.v(i4, this.f3861p);
        }
        RecyclerView recyclerView = (RecyclerView) d.f4716p;
        B b6 = recyclerView.f3903h0;
        if (i4 < 0 || i4 >= b6.a()) {
            throw new IndexOutOfBoundsException("invalid position " + i4 + ". State item count is " + b6.a() + recyclerView.h());
        }
        int iE = !b6.f7509c ? i4 : recyclerView.f3910m.E(i4, 0);
        if (iE != -1) {
            nVar.getClass();
            return n.v(iE, this.f3861p);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i4);
        return 0;
    }

    @Override // p054n1.t
    public final boolean d(u uVar) {
        return uVar instanceof C0299i;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p054n1.t
    public final u l() {
        return this.f3863h == 0 ? new C0299i(-2, -1) : new C0299i(-1, -2);
    }

    @Override // p054n1.t
    public final u m(Context context, AttributeSet attributeSet) {
        return new C0299i(context, attributeSet);
    }

    @Override // p054n1.t
    public final u n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0299i((ViewGroup.MarginLayoutParams) layoutParams) : new C0299i(layoutParams);
    }

    @Override // p054n1.t
    public final int q(D d, B b5) {
        if (this.f3863h == 1) {
            return this.f3861p;
        }
        if (b5.a() < 1) {
            return 0;
        }
        return R(d, b5, b5.a() - 1) + 1;
    }

    @Override // p054n1.t
    public final int x(D d, B b5) {
        if (this.f3863h == 0) {
            return this.f3861p;
        }
        if (b5.a() < 1) {
            return 0;
        }
        return R(d, b5, b5.a() - 1) + 1;
    }
}
