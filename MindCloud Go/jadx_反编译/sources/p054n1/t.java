package p054n1;

import C1.i;
import E.H;
import H0.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import p015d0.D;
import p051m1.a;
import p053n0.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f7583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f7584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f7585c;
    public final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7587f;
    public int g;

    public t() {
        s sVar = new s(this, 0);
        s sVar2 = new s(this, 1);
        this.f7585c = new n(sVar);
        this.d = new n(sVar2);
        this.f7586e = false;
    }

    public static int e(int i4, int i5, int i6) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i5, i6) : size;
        }
        return Math.min(size, Math.max(i5, i6));
    }

    public static void v(View view) {
        ((u) view.getLayoutParams()).getClass();
        throw null;
    }

    public static C0300j w(Context context, AttributeSet attributeSet, int i4, int i5) {
        C0300j c0300j = new C0300j(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f7328a, i4, i5);
        c0300j.f7571b = typedArrayObtainStyledAttributes.getInt(0, 1);
        c0300j.f7572c = typedArrayObtainStyledAttributes.getInt(9, 1);
        c0300j.d = typedArrayObtainStyledAttributes.getBoolean(8, false);
        c0300j.f7573e = typedArrayObtainStyledAttributes.getBoolean(10, false);
        typedArrayObtainStyledAttributes.recycle();
        return c0300j;
    }

    public void A(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f7584b;
        D d = recyclerView.f3906k;
        B b5 = recyclerView.f3903h0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z4 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f7584b.canScrollVertically(-1) && !this.f7584b.canScrollHorizontally(-1) && !this.f7584b.canScrollHorizontally(1)) {
            z4 = false;
        }
        accessibilityEvent.setScrollable(z4);
        this.f7584b.getClass();
    }

    public abstract void B(Parcelable parcelable);

    public abstract Parcelable C();

    public final void E() {
        int iP = p() - 1;
        if (iP < 0) {
            return;
        }
        RecyclerView.j(o(iP));
        throw null;
    }

    public final void F(D d) {
        ArrayList arrayList = (ArrayList) d.f4714m;
        int size = arrayList.size();
        int i4 = size - 1;
        if (i4 >= 0) {
            arrayList.get(i4).getClass();
            throw new ClassCastException();
        }
        arrayList.clear();
        if (size > 0) {
            this.f7584b.invalidate();
        }
    }

    public final boolean G(RecyclerView recyclerView, View view, Rect rect, boolean z4, boolean z5) {
        boolean z6;
        int iS = s();
        int iU = u();
        int iT = this.f7587f - t();
        int iR = this.g - r();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i4 = left - iS;
        int iMin = Math.min(0, i4);
        int i5 = top - iU;
        int iMin2 = Math.min(0, i5);
        int i6 = iWidth - iT;
        int iMax = Math.max(0, i6);
        int iMax2 = Math.max(0, iHeight - iR);
        RecyclerView recyclerView2 = this.f7584b;
        Field field = H.f249a;
        if (recyclerView2.getLayoutDirection() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i4, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i6);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i5, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i7 = iArr[0];
        int i8 = iArr[1];
        if (z5) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iS2 = s();
            int iU2 = u();
            int iT2 = this.f7587f - t();
            int iR2 = this.g - r();
            Rect rect2 = this.f7584b.f3917q;
            int[] iArr2 = RecyclerView.f3870r0;
            u uVar = (u) focusedChild.getLayoutParams();
            Rect rect3 = uVar.f7588a;
            z6 = false;
            rect2.set((focusedChild.getLeft() - rect3.left) - ((ViewGroup.MarginLayoutParams) uVar).leftMargin, (focusedChild.getTop() - rect3.top) - ((ViewGroup.MarginLayoutParams) uVar).topMargin, focusedChild.getRight() + rect3.right + ((ViewGroup.MarginLayoutParams) uVar).rightMargin, focusedChild.getBottom() + rect3.bottom + ((ViewGroup.MarginLayoutParams) uVar).bottomMargin);
            if (rect2.left - i7 >= iT2 || rect2.right - i7 <= iS2 || rect2.top - i8 >= iR2 || rect2.bottom - i8 <= iU2) {
                return false;
            }
        } else {
            z6 = false;
        }
        if (i7 == 0 && i8 == 0) {
            return z6;
        }
        if (z4) {
            recyclerView.scrollBy(i7, i8);
            return 1;
        }
        recyclerView.r(i7, i8);
        return r11;
    }

    public final void H() {
        RecyclerView recyclerView = this.f7584b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public final void I(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f7584b = null;
            this.f7583a = null;
            this.f7587f = 0;
            this.g = 0;
            return;
        }
        this.f7584b = recyclerView;
        this.f7583a = recyclerView.n;
        this.f7587f = recyclerView.getWidth();
        this.g = recyclerView.getHeight();
    }

    public abstract void a(String str);

    public abstract boolean b();

    public abstract boolean c();

    public boolean d(u uVar) {
        return uVar != null;
    }

    public abstract int f(B b5);

    public abstract void g(B b5);

    public abstract int h(B b5);

    public abstract int i(B b5);

    public abstract void j(B b5);

    public abstract int k(B b5);

    public abstract u l();

    public u m(Context context, AttributeSet attributeSet) {
        return new u(context, attributeSet);
    }

    public u n(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof u) {
            return new u((u) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new u((ViewGroup.MarginLayoutParams) layoutParams) : new u(layoutParams);
    }

    public final View o(int i4) {
        i iVar = this.f7583a;
        if (iVar == null) {
            return null;
        }
        c cVar = (c) iVar.f206m;
        int i5 = -1;
        if (i4 >= 0) {
            int childCount = ((RecyclerView) ((p030g3.n) iVar.f205l).f5707l).getChildCount();
            int i6 = i4;
            while (i6 < childCount) {
                int iF = i4 - (i6 - cVar.F(i6));
                if (iF == 0) {
                    i5 = i6;
                    while (cVar.G(i5)) {
                        i5++;
                    }
                    break;
                }
                i6 += iF;
            }
        }
        return ((RecyclerView) ((p030g3.n) iVar.f205l).f5707l).getChildAt(i5);
    }

    public final int p() {
        i iVar = this.f7583a;
        if (iVar != null) {
            return ((RecyclerView) ((p030g3.n) iVar.f205l).f5707l).getChildCount() - ((ArrayList) iVar.n).size();
        }
        return 0;
    }

    public int q(D d, B b5) {
        RecyclerView recyclerView = this.f7584b;
        if (recyclerView == null) {
            return 1;
        }
        recyclerView.getClass();
        return 1;
    }

    public final int r() {
        RecyclerView recyclerView = this.f7584b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int s() {
        RecyclerView recyclerView = this.f7584b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int t() {
        RecyclerView recyclerView = this.f7584b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int u() {
        RecyclerView recyclerView = this.f7584b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int x(D d, B b5) {
        RecyclerView recyclerView = this.f7584b;
        if (recyclerView == null) {
            return 1;
        }
        recyclerView.getClass();
        return 1;
    }

    public abstract boolean y();

    public abstract void z(RecyclerView recyclerView);

    public void D(int i4) {
    }
}
