package androidx.recyclerview.widget;

import A2.j;
import F0.e;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import p000a.a;
import p054n1.B;
import p054n1.C0300j;
import p054n1.k;
import p054n1.l;
import p054n1.t;
import p054n1.u;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f3864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f3865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f3867l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3868m = false;
    public final boolean n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public l f3869o = null;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        this.f3863h = 1;
        this.f3866k = false;
        C0300j c0300j = new C0300j(0);
        c0300j.f7571b = -1;
        c0300j.f7572c = Integer.MIN_VALUE;
        c0300j.d = false;
        c0300j.f7573e = false;
        C0300j c0300jW = t.w(context, attributeSet, i4, i5);
        int i6 = c0300jW.f7571b;
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException(j.i(i6, "invalid orientation:"));
        }
        a(null);
        if (i6 != this.f3863h || this.f3865j == null) {
            this.f3865j = e.a(this, i6);
            this.f3863h = i6;
            H();
        }
        boolean z4 = c0300jW.d;
        a(null);
        if (z4 != this.f3866k) {
            this.f3866k = z4;
            H();
        }
        Q(c0300jW.f7573e);
    }

    @Override // p054n1.t
    public final void A(AccessibilityEvent accessibilityEvent) {
        super.A(accessibilityEvent);
        if (p() > 0) {
            View viewP = P(0, p(), false);
            if (viewP != null) {
                ((u) viewP.getLayoutParams()).getClass();
                throw null;
            }
            accessibilityEvent.setFromIndex(-1);
            View viewP2 = P(p() - 1, -1, false);
            if (viewP2 == null) {
                accessibilityEvent.setToIndex(-1);
            } else {
                ((u) viewP2.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    @Override // p054n1.t
    public final void B(Parcelable parcelable) {
        if (parcelable instanceof l) {
            this.f3869o = (l) parcelable;
            H();
        }
    }

    @Override // p054n1.t
    public final Parcelable C() {
        l lVar = this.f3869o;
        if (lVar != null) {
            l lVar2 = new l();
            lVar2.f7574k = lVar.f7574k;
            lVar2.f7575l = lVar.f7575l;
            lVar2.f7576m = lVar.f7576m;
            return lVar2;
        }
        l lVar3 = new l();
        if (p() <= 0) {
            lVar3.f7574k = -1;
            return lVar3;
        }
        M();
        boolean z4 = this.f3867l;
        lVar3.f7576m = z4;
        if (!z4) {
            t.v(o(z4 ? p() - 1 : 0));
            throw null;
        }
        View viewO = o(z4 ? 0 : p() - 1);
        lVar3.f7575l = this.f3865j.d() - this.f3865j.b(viewO);
        t.v(viewO);
        throw null;
    }

    public final int J(B b5) {
        if (p() == 0) {
            return 0;
        }
        M();
        boolean z4 = !this.n;
        return a.x(b5, this.f3865j, O(z4), N(z4), this, this.n);
    }

    public final void K(B b5) {
        if (p() == 0) {
            return;
        }
        M();
        boolean z4 = !this.n;
        View viewO = O(z4);
        View viewN = N(z4);
        if (p() == 0 || b5.a() == 0 || viewO == null || viewN == null) {
            return;
        }
        ((u) viewO.getLayoutParams()).getClass();
        throw null;
    }

    public final int L(B b5) {
        if (p() == 0) {
            return 0;
        }
        M();
        boolean z4 = !this.n;
        return a.y(b5, this.f3865j, O(z4), N(z4), this, this.n);
    }

    public final void M() {
        if (this.f3864i == null) {
            this.f3864i = new k();
        }
    }

    public final View N(boolean z4) {
        return this.f3867l ? P(0, p(), z4) : P(p() - 1, -1, z4);
    }

    public final View O(boolean z4) {
        return this.f3867l ? P(p() - 1, -1, z4) : P(0, p(), z4);
    }

    public final View P(int i4, int i5, boolean z4) {
        M();
        int i6 = z4 ? 24579 : 320;
        return this.f3863h == 0 ? this.f7585c.a(i4, i5, i6, 320) : this.d.a(i4, i5, i6, 320);
    }

    public void Q(boolean z4) {
        a(null);
        if (this.f3868m == z4) {
            return;
        }
        this.f3868m = z4;
        H();
    }

    @Override // p054n1.t
    public final void a(String str) {
        RecyclerView recyclerView;
        if (this.f3869o != null || (recyclerView = this.f7584b) == null) {
            return;
        }
        recyclerView.b(str);
    }

    @Override // p054n1.t
    public final boolean b() {
        return this.f3863h == 0;
    }

    @Override // p054n1.t
    public final boolean c() {
        return this.f3863h == 1;
    }

    @Override // p054n1.t
    public final int f(B b5) {
        return J(b5);
    }

    @Override // p054n1.t
    public final void g(B b5) {
        K(b5);
    }

    @Override // p054n1.t
    public final int h(B b5) {
        return L(b5);
    }

    @Override // p054n1.t
    public final int i(B b5) {
        return J(b5);
    }

    @Override // p054n1.t
    public final void j(B b5) {
        K(b5);
    }

    @Override // p054n1.t
    public final int k(B b5) {
        return L(b5);
    }

    @Override // p054n1.t
    public u l() {
        return new u(-2, -2);
    }

    @Override // p054n1.t
    public final boolean y() {
        return true;
    }

    @Override // p054n1.t
    public final void z(RecyclerView recyclerView) {
    }
}
