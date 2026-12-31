package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p008b2.g;
import p030g3.n;
import p038j.h;
import p038j.i;
import p038j.j;
import p042k.C0239f;
import p042k.C0243h;
import p042k.C0245i;
import p042k.C0249k;
import p042k.InterfaceC0247j;
import p042k.InterfaceC0251l;
import p042k.L0;
import p042k.X;
import p042k.Y;
import p042k.Z0;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends Y implements h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Context f3445A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f3446B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C0245i f3447C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public L0 f3448D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f3449E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f3450F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final int f3451G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int f3452H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public InterfaceC0251l f3453I;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public i f3454z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.f3451G = (int) (56.0f * f3);
        this.f3452H = (int) (f3 * 4.0f);
        this.f3445A = context;
        this.f3446B = 0;
    }

    public static C0249k h() {
        C0249k c0249k = new C0249k(-2, -2);
        c0249k.f7073a = false;
        ((LinearLayout.LayoutParams) c0249k).gravity = 16;
        return c0249k;
    }

    public static C0249k i(ViewGroup.LayoutParams layoutParams) {
        C0249k c0249k;
        if (layoutParams == null) {
            return h();
        }
        if (layoutParams instanceof C0249k) {
            C0249k c0249k2 = (C0249k) layoutParams;
            c0249k = new C0249k(c0249k2);
            c0249k.f7073a = c0249k2.f7073a;
        } else {
            c0249k = new C0249k(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c0249k).gravity <= 0) {
            ((LinearLayout.LayoutParams) c0249k).gravity = 16;
        }
        return c0249k;
    }

    @Override // p038j.h
    public final boolean a(j jVar) {
        return this.f3454z.p(jVar, null, 0);
    }

    @Override // p042k.Y, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0249k;
    }

    @Override // p042k.Y
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ X generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // p042k.Y
    /* JADX INFO: renamed from: e */
    public final X generateLayoutParams(AttributeSet attributeSet) {
        return new C0249k(getContext(), attributeSet);
    }

    @Override // p042k.Y
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ X generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    @Override // p042k.Y, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // p042k.Y, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public Menu getMenu() {
        if (this.f3454z == null) {
            Context context = getContext();
            i iVar = new i(context);
            this.f3454z = iVar;
            iVar.f6798e = new n(10, this);
            C0245i c0245i = new C0245i(context);
            this.f3447C = c0245i;
            c0245i.u = true;
            c0245i.f7070v = true;
            c0245i.f7064o = new g(25);
            this.f3454z.b(c0245i, this.f3445A);
            C0245i c0245i2 = this.f3447C;
            c0245i2.f7066q = this;
            this.f3454z = c0245i2.f7063m;
        }
        return this.f3454z;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C0245i c0245i = this.f3447C;
        C0243h c0243h = c0245i.f7067r;
        if (c0243h != null) {
            return c0243h.getDrawable();
        }
        if (c0245i.f7069t) {
            return c0245i.f7068s;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f3446B;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean j(int i4) {
        boolean zB = false;
        if (i4 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i4 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i4);
        if (i4 < getChildCount() && (childAt instanceof InterfaceC0247j)) {
            zB = ((InterfaceC0247j) childAt).b();
        }
        return (i4 <= 0 || !(childAt2 instanceof InterfaceC0247j)) ? zB : ((InterfaceC0247j) childAt2).c() | zB;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0245i c0245i = this.f3447C;
        if (c0245i != null) {
            c0245i.d();
            C0239f c0239f = this.f3447C.f7056B;
            if (c0239f == null || !c0239f.b()) {
                return;
            }
            this.f3447C.e();
            this.f3447C.h();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0245i c0245i = this.f3447C;
        if (c0245i != null) {
            c0245i.e();
            C0239f c0239f = c0245i.f7057C;
            if (c0239f == null || !c0239f.b()) {
                return;
            }
            c0239f.f6842i.dismiss();
        }
    }

    @Override // p042k.Y, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int width;
        int paddingLeft;
        if (!this.f3449E) {
            super.onLayout(z4, i4, i5, i6, i7);
            return;
        }
        int childCount = getChildCount();
        int i8 = (i7 - i5) / 2;
        int dividerWidth = getDividerWidth();
        int i9 = i6 - i4;
        int paddingRight = (i9 - getPaddingRight()) - getPaddingLeft();
        boolean zA = Z0.a(this);
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C0249k c0249k = (C0249k) childAt.getLayoutParams();
                if (c0249k.f7073a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (j(i12)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c0249k).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c0249k).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i13 = i8 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i13, width, measuredHeight + i13);
                    paddingRight -= measuredWidth;
                    i10 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0249k).leftMargin) + ((LinearLayout.LayoutParams) c0249k).rightMargin;
                    j(i12);
                    i11++;
                }
            }
        }
        if (childCount == 1 && i10 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i14 = (i9 / 2) - (measuredWidth2 / 2);
            int i15 = i8 - (measuredHeight2 / 2);
            childAt2.layout(i14, i15, measuredWidth2 + i14, measuredHeight2 + i15);
            return;
        }
        int i16 = i11 - (i10 ^ 1);
        int iMax = Math.max(0, i16 > 0 ? paddingRight / i16 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt3 = getChildAt(i17);
                C0249k c0249k2 = (C0249k) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0249k2.f7073a) {
                    int i18 = width2 - ((LinearLayout.LayoutParams) c0249k2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i19 = i8 - (measuredHeight3 / 2);
                    childAt3.layout(i18 - measuredWidth3, i19, i18, measuredHeight3 + i19);
                    width2 = i18 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c0249k2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt4 = getChildAt(i20);
            C0249k c0249k3 = (C0249k) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0249k3.f7073a) {
                int i21 = paddingLeft2 + ((LinearLayout.LayoutParams) c0249k3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i22 = i8 - (measuredHeight4 / 2);
                childAt4.layout(i21, i22, i21 + measuredWidth4, measuredHeight4 + i22);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) c0249k3).rightMargin + iMax + i21;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // p042k.Y, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        int i7;
        ?? r11;
        int i8;
        int i9;
        i iVar;
        boolean z4 = this.f3449E;
        boolean z5 = View.MeasureSpec.getMode(i4) == 1073741824;
        this.f3449E = z5;
        if (z4 != z5) {
            this.f3450F = 0;
        }
        int size = View.MeasureSpec.getSize(i4);
        if (this.f3449E && (iVar = this.f3454z) != null && size != this.f3450F) {
            this.f3450F = size;
            iVar.o(true);
        }
        int childCount = getChildCount();
        if (!this.f3449E || childCount <= 0) {
            for (int i10 = 0; i10 < childCount; i10++) {
                C0249k c0249k = (C0249k) getChildAt(i10).getLayoutParams();
                ((LinearLayout.LayoutParams) c0249k).rightMargin = 0;
                ((LinearLayout.LayoutParams) c0249k).leftMargin = 0;
            }
            super.onMeasure(i4, i5);
            return;
        }
        int mode = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i4);
        int size3 = View.MeasureSpec.getSize(i5);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, paddingBottom, -2);
        int i11 = size2 - paddingRight;
        int i12 = this.f3451G;
        int i13 = i11 / i12;
        int i14 = i11 % i12;
        if (i13 == 0) {
            setMeasuredDimension(i11, 0);
            return;
        }
        int i15 = (i14 / i13) + i12;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i16 = 0;
        int iMax2 = 0;
        int i17 = 0;
        boolean z6 = false;
        int i18 = 0;
        long j4 = 0;
        while (true) {
            i6 = this.f3452H;
            if (i17 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i17);
            int i19 = size3;
            int i20 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i8 = i15;
            } else {
                boolean z7 = childAt instanceof ActionMenuItemView;
                i16++;
                if (z7) {
                    childAt.setPadding(i6, 0, i6, 0);
                }
                C0249k c0249k2 = (C0249k) childAt.getLayoutParams();
                c0249k2.f7077f = false;
                c0249k2.f7075c = 0;
                c0249k2.f7074b = 0;
                c0249k2.d = false;
                ((LinearLayout.LayoutParams) c0249k2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c0249k2).rightMargin = 0;
                c0249k2.f7076e = z7 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i21 = c0249k2.f7073a ? 1 : i13;
                C0249k c0249k3 = (C0249k) childAt.getLayoutParams();
                int i22 = i13;
                i8 = i15;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i20, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z7 ? (ActionMenuItemView) childAt : null;
                boolean z8 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z9 = z8;
                if (i21 <= 0 || (z8 && i21 < 2)) {
                    i9 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8 * i21, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i9 = measuredWidth / i8;
                    if (measuredWidth % i8 != 0) {
                        i9++;
                    }
                    if (z9 && i9 < 2) {
                        i9 = 2;
                    }
                }
                c0249k3.d = !c0249k3.f7073a && z9;
                c0249k3.f7074b = i9;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i9 * i8, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i9);
                if (c0249k2.d) {
                    i18++;
                }
                if (c0249k2.f7073a) {
                    z6 = true;
                }
                i13 = i22 - i9;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i9 == 1) {
                    j4 |= (long) (1 << i17);
                }
            }
            i17++;
            size3 = i19;
            paddingBottom = i20;
            i15 = i8;
        }
        int i23 = size3;
        int i24 = i13;
        int i25 = i15;
        boolean z10 = z6 && i16 == 2;
        int i26 = i24;
        boolean z11 = false;
        while (true) {
            if (i18 <= 0 || i26 <= 0) {
                i7 = iMax;
                break;
            }
            int i27 = Integer.MAX_VALUE;
            long j5 = 0;
            int i28 = 0;
            int i29 = 0;
            while (i29 < childCount2) {
                int i30 = iMax;
                C0249k c0249k4 = (C0249k) getChildAt(i29).getLayoutParams();
                boolean z12 = z10;
                if (c0249k4.d) {
                    int i31 = c0249k4.f7074b;
                    if (i31 < i27) {
                        j5 = 1 << i29;
                        i27 = i31;
                        i28 = 1;
                    } else if (i31 == i27) {
                        j5 |= 1 << i29;
                        i28++;
                    }
                }
                i29++;
                z10 = z12;
                iMax = i30;
            }
            i7 = iMax;
            boolean z13 = z10;
            j4 |= j5;
            if (i28 > i26) {
                break;
            }
            int i32 = i27 + 1;
            int i33 = 0;
            while (i33 < childCount2) {
                View childAt2 = getChildAt(i33);
                C0249k c0249k5 = (C0249k) childAt2.getLayoutParams();
                boolean z14 = z6;
                long j6 = 1 << i33;
                if ((j5 & j6) != 0) {
                    if (z13 && c0249k5.f7076e) {
                        r11 = 1;
                        r11 = 1;
                        if (i26 == 1) {
                            childAt2.setPadding(i6 + i25, 0, i6, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c0249k5.f7074b += r11;
                    c0249k5.f7077f = r11;
                    i26--;
                } else if (c0249k5.f7074b == i32) {
                    j4 |= j6;
                }
                i33++;
                z6 = z14;
            }
            z10 = z13;
            iMax = i7;
            z11 = true;
        }
        boolean z15 = !z6 && i16 == 1;
        if (i26 > 0 && j4 != 0 && (i26 < i16 - 1 || z15 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j4);
            if (!z15) {
                if ((j4 & 1) != 0 && !((C0249k) getChildAt(0).getLayoutParams()).f7076e) {
                    fBitCount -= 0.5f;
                }
                int i34 = childCount2 - 1;
                if ((j4 & ((long) (1 << i34))) != 0 && !((C0249k) getChildAt(i34).getLayoutParams()).f7076e) {
                    fBitCount -= 0.5f;
                }
            }
            int i35 = fBitCount > 0.0f ? (int) ((i26 * i25) / fBitCount) : 0;
            boolean z16 = z11;
            for (int i36 = 0; i36 < childCount2; i36++) {
                if ((j4 & ((long) (1 << i36))) != 0) {
                    View childAt3 = getChildAt(i36);
                    C0249k c0249k6 = (C0249k) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0249k6.f7075c = i35;
                        c0249k6.f7077f = true;
                        if (i36 == 0 && !c0249k6.f7076e) {
                            ((LinearLayout.LayoutParams) c0249k6).leftMargin = (-i35) / 2;
                        }
                        z16 = true;
                    } else if (c0249k6.f7073a) {
                        c0249k6.f7075c = i35;
                        c0249k6.f7077f = true;
                        ((LinearLayout.LayoutParams) c0249k6).rightMargin = (-i35) / 2;
                        z16 = true;
                    } else {
                        if (i36 != 0) {
                            ((LinearLayout.LayoutParams) c0249k6).leftMargin = i35 / 2;
                        }
                        if (i36 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c0249k6).rightMargin = i35 / 2;
                        }
                    }
                }
            }
            z11 = z16;
        }
        if (z11) {
            for (int i37 = 0; i37 < childCount2; i37++) {
                View childAt4 = getChildAt(i37);
                C0249k c0249k7 = (C0249k) childAt4.getLayoutParams();
                if (c0249k7.f7077f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0249k7.f7074b * i25) + c0249k7.f7075c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i11, mode != 1073741824 ? i7 : i23);
    }

    public void setExpandedActionViewsExclusive(boolean z4) {
        this.f3447C.f7072z = z4;
    }

    public void setOnMenuItemClickListener(InterfaceC0251l interfaceC0251l) {
        this.f3453I = interfaceC0251l;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C0245i c0245i = this.f3447C;
        C0243h c0243h = c0245i.f7067r;
        if (c0243h != null) {
            c0243h.setImageDrawable(drawable);
        } else {
            c0245i.f7069t = true;
            c0245i.f7068s = drawable;
        }
    }

    public void setOverflowReserved(boolean z4) {
    }

    public void setPopupTheme(int i4) {
        if (this.f3446B != i4) {
            this.f3446B = i4;
            if (i4 == 0) {
                this.f3445A = getContext();
            } else {
                this.f3445A = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setPresenter(C0245i c0245i) {
        this.f3447C = c0245i;
        c0245i.f7066q = this;
        this.f3454z = c0245i.f7063m;
    }

    @Override // p042k.Y, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0249k(getContext(), attributeSet);
    }
}
