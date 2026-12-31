package androidx.recyclerview.widget;

import B.b;
import E.H;
import F0.e;
import S.j;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.BitSet;
import p000a.a;
import p015d0.D;
import p028g1.E;
import p054n1.B;
import p054n1.C0300j;
import p054n1.G;
import p054n1.I;
import p054n1.k;
import p054n1.t;
import p054n1.u;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final E[] f3926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f3927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f3928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3929l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f3930m;
    public final boolean n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final j f3931o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3932p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public I f3933q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f3934r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f3935s;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        this.f3925h = -1;
        this.f3930m = false;
        j jVar = new j();
        this.f3931o = jVar;
        this.f3932p = 2;
        new Rect();
        new k(this);
        this.f3934r = true;
        this.f3935s = new b(12, this);
        C0300j c0300jW = t.w(context, attributeSet, i4, i5);
        int i6 = c0300jW.f7571b;
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        a(null);
        if (i6 != this.f3929l) {
            this.f3929l = i6;
            e eVar = this.f3927j;
            this.f3927j = this.f3928k;
            this.f3928k = eVar;
            H();
        }
        int i7 = c0300jW.f7572c;
        a(null);
        if (i7 != this.f3925h) {
            jVar.f1747a = null;
            H();
            this.f3925h = i7;
            new BitSet(this.f3925h);
            this.f3926i = new E[this.f3925h];
            for (int i8 = 0; i8 < this.f3925h; i8++) {
                this.f3926i[i8] = new E(this, i8);
            }
            H();
        }
        boolean z4 = c0300jW.d;
        a(null);
        I i9 = this.f3933q;
        if (i9 != null && i9.f7526r != z4) {
            i9.f7526r = z4;
        }
        this.f3930m = z4;
        H();
        this.f3927j = e.a(this, this.f3929l);
        this.f3928k = e.a(this, 1 - this.f3929l);
    }

    @Override // p054n1.t
    public final void A(AccessibilityEvent accessibilityEvent) {
        super.A(accessibilityEvent);
        if (p() > 0) {
            View viewM = M(false);
            View viewL = L(false);
            if (viewM == null || viewL == null) {
                return;
            }
            ((u) viewM.getLayoutParams()).getClass();
            throw null;
        }
    }

    @Override // p054n1.t
    public final void B(Parcelable parcelable) {
        if (parcelable instanceof I) {
            this.f3933q = (I) parcelable;
            H();
        }
    }

    @Override // p054n1.t
    public final Parcelable C() {
        I i4 = this.f3933q;
        if (i4 != null) {
            I i5 = new I();
            i5.f7522m = i4.f7522m;
            i5.f7520k = i4.f7520k;
            i5.f7521l = i4.f7521l;
            i5.n = i4.n;
            i5.f7523o = i4.f7523o;
            i5.f7524p = i4.f7524p;
            i5.f7526r = i4.f7526r;
            i5.f7527s = i4.f7527s;
            i5.f7528t = i4.f7528t;
            i5.f7525q = i4.f7525q;
            return i5;
        }
        I i6 = new I();
        i6.f7526r = this.f3930m;
        i6.f7527s = false;
        i6.f7528t = false;
        i6.f7523o = 0;
        if (p() <= 0) {
            i6.f7520k = -1;
            i6.f7521l = -1;
            i6.f7522m = 0;
            return i6;
        }
        N();
        i6.f7520k = 0;
        View viewL = this.n ? L(true) : M(true);
        if (viewL != null) {
            ((u) viewL.getLayoutParams()).getClass();
            throw null;
        }
        i6.f7521l = -1;
        int i7 = this.f3925h;
        i6.f7522m = i7;
        i6.n = new int[i7];
        for (int i8 = 0; i8 < this.f3925h; i8++) {
            E e5 = this.f3926i[i8];
            int iG = e5.f5408a;
            if (iG == Integer.MIN_VALUE) {
                if (((ArrayList) e5.d).size() == 0) {
                    iG = Integer.MIN_VALUE;
                } else {
                    View view = (View) ((ArrayList) e5.d).get(0);
                    G g = (G) view.getLayoutParams();
                    e5.f5408a = ((StaggeredGridLayoutManager) e5.f5411e).f3927j.c(view);
                    g.getClass();
                    iG = e5.f5408a;
                }
            }
            if (iG != Integer.MIN_VALUE) {
                iG -= this.f3927j.g();
            }
            i6.n[i8] = iG;
        }
        return i6;
    }

    @Override // p054n1.t
    public final void D(int i4) {
        if (i4 == 0) {
            J();
        }
    }

    public final boolean J() {
        if (p() == 0 || this.f3932p == 0 || !this.f7586e) {
            return false;
        }
        boolean z4 = this.n;
        if (z4) {
            O();
            N();
        } else {
            N();
            O();
        }
        int iP = p();
        int i4 = iP - 1;
        int i5 = this.f3925h;
        new BitSet(i5).set(0, i5, true);
        if (this.f3929l == 1) {
            RecyclerView recyclerView = this.f7584b;
            Field field = H.f249a;
            if (recyclerView.getLayoutDirection() != 1) {
            }
        }
        if (z4) {
            iP = -1;
        } else {
            i4 = 0;
        }
        if (i4 == iP) {
            return false;
        }
        ((G) o(i4).getLayoutParams()).getClass();
        throw null;
    }

    public final void K(B b5) {
        if (p() == 0) {
            return;
        }
        boolean z4 = !this.f3934r;
        View viewM = M(z4);
        View viewL = L(z4);
        if (p() == 0 || b5.a() == 0 || viewM == null || viewL == null) {
            return;
        }
        ((u) viewM.getLayoutParams()).getClass();
        throw null;
    }

    public final View L(boolean z4) {
        int iG = this.f3927j.g();
        int iD = this.f3927j.d();
        View view = null;
        for (int iP = p() - 1; iP >= 0; iP--) {
            View viewO = o(iP);
            int iC = this.f3927j.c(viewO);
            int iB = this.f3927j.b(viewO);
            if (iB > iG && iC < iD) {
                if (iB <= iD || !z4) {
                    return viewO;
                }
                if (view == null) {
                    view = viewO;
                }
            }
        }
        return view;
    }

    public final View M(boolean z4) {
        int iG = this.f3927j.g();
        int iD = this.f3927j.d();
        int iP = p();
        View view = null;
        for (int i4 = 0; i4 < iP; i4++) {
            View viewO = o(i4);
            int iC = this.f3927j.c(viewO);
            if (this.f3927j.b(viewO) > iG && iC < iD) {
                if (iC >= iG || !z4) {
                    return viewO;
                }
                if (view == null) {
                    view = viewO;
                }
            }
        }
        return view;
    }

    public final void N() {
        if (p() == 0) {
            return;
        }
        t.v(o(0));
        throw null;
    }

    public final void O() {
        int iP = p();
        if (iP == 0) {
            return;
        }
        t.v(o(iP - 1));
        throw null;
    }

    @Override // p054n1.t
    public final void a(String str) {
        RecyclerView recyclerView;
        if (this.f3933q != null || (recyclerView = this.f7584b) == null) {
            return;
        }
        recyclerView.b(str);
    }

    @Override // p054n1.t
    public final boolean b() {
        return this.f3929l == 0;
    }

    @Override // p054n1.t
    public final boolean c() {
        return this.f3929l == 1;
    }

    @Override // p054n1.t
    public final boolean d(u uVar) {
        return uVar instanceof G;
    }

    @Override // p054n1.t
    public final int f(B b5) {
        if (p() == 0) {
            return 0;
        }
        boolean z4 = !this.f3934r;
        return a.x(b5, this.f3927j, M(z4), L(z4), this, this.f3934r);
    }

    @Override // p054n1.t
    public final void g(B b5) {
        K(b5);
    }

    @Override // p054n1.t
    public final int h(B b5) {
        if (p() == 0) {
            return 0;
        }
        boolean z4 = !this.f3934r;
        return a.y(b5, this.f3927j, M(z4), L(z4), this, this.f3934r);
    }

    @Override // p054n1.t
    public final int i(B b5) {
        if (p() == 0) {
            return 0;
        }
        boolean z4 = !this.f3934r;
        return a.x(b5, this.f3927j, M(z4), L(z4), this, this.f3934r);
    }

    @Override // p054n1.t
    public final void j(B b5) {
        K(b5);
    }

    @Override // p054n1.t
    public final int k(B b5) {
        if (p() == 0) {
            return 0;
        }
        boolean z4 = !this.f3934r;
        return a.y(b5, this.f3927j, M(z4), L(z4), this, this.f3934r);
    }

    @Override // p054n1.t
    public final u l() {
        return this.f3929l == 0 ? new G(-2, -1) : new G(-1, -2);
    }

    @Override // p054n1.t
    public final u m(Context context, AttributeSet attributeSet) {
        return new G(context, attributeSet);
    }

    @Override // p054n1.t
    public final u n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new G((ViewGroup.MarginLayoutParams) layoutParams) : new G(layoutParams);
    }

    @Override // p054n1.t
    public final int q(D d, B b5) {
        if (this.f3929l == 1) {
            return this.f3925h;
        }
        super.q(d, b5);
        return 1;
    }

    @Override // p054n1.t
    public final int x(D d, B b5) {
        if (this.f3929l == 0) {
            return this.f3925h;
        }
        super.x(d, b5);
        return 1;
    }

    @Override // p054n1.t
    public final boolean y() {
        return this.f3932p != 0;
    }

    @Override // p054n1.t
    public final void z(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f7584b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f3935s);
        }
        for (int i4 = 0; i4 < this.f3925h; i4++) {
            E e5 = this.f3926i[i4];
            ((ArrayList) e5.d).clear();
            e5.f5408a = Integer.MIN_VALUE;
            e5.f5409b = Integer.MIN_VALUE;
        }
        recyclerView.requestLayout();
    }
}
