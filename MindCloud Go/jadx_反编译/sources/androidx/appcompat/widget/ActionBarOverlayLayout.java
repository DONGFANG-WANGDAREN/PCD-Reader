package androidx.appcompat.widget;

import E.AbstractC0024z;
import E.B;
import E.C0013n;
import E.G;
import E.H;
import E.InterfaceC0011l;
import E.InterfaceC0012m;
import E.M;
import E.N;
import E.O;
import E.P;
import E.Q;
import E.S;
import E.T;
import E.d0;
import E.h0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.mindcloudgo.go.R;
import java.lang.reflect.Field;
import p042k.C0231b;
import p042k.C0237e;
import p042k.InterfaceC0235d;
import p042k.K;
import p042k.RunnableC0233c;
import p042k.S0;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0011l, InterfaceC0012m {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final int[] f3424I = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public h0 f3425A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public h0 f3426B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public OverScroller f3427C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public ViewPropertyAnimator f3428D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final C0231b f3429E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final RunnableC0233c f3430F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final RunnableC0233c f3431G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C0013n f3432H;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3433k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ContentFrameLayout f3434l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ActionBarContainer f3435m;
    public K n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f3436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3437p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3438q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3440s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3441t;
    public int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Rect f3442v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f3443w;
    public final Rect x;
    public h0 y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public h0 f3444z;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3442v = new Rect();
        this.f3443w = new Rect();
        this.x = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        h0 h0Var = h0.f297b;
        this.y = h0Var;
        this.f3444z = h0Var;
        this.f3425A = h0Var;
        this.f3426B = h0Var;
        this.f3429E = new C0231b(this);
        this.f3430F = new RunnableC0233c(this, 0);
        this.f3431G = new RunnableC0233c(this, 1);
        i(context);
        this.f3432H = new C0013n(0);
    }

    public static boolean g(View view, Rect rect, boolean z4) {
        boolean z5;
        C0237e c0237e = (C0237e) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) c0237e).leftMargin;
        int i5 = rect.left;
        if (i4 != i5) {
            ((ViewGroup.MarginLayoutParams) c0237e).leftMargin = i5;
            z5 = true;
        } else {
            z5 = false;
        }
        int i6 = ((ViewGroup.MarginLayoutParams) c0237e).topMargin;
        int i7 = rect.top;
        if (i6 != i7) {
            ((ViewGroup.MarginLayoutParams) c0237e).topMargin = i7;
            z5 = true;
        }
        int i8 = ((ViewGroup.MarginLayoutParams) c0237e).rightMargin;
        int i9 = rect.right;
        if (i8 != i9) {
            ((ViewGroup.MarginLayoutParams) c0237e).rightMargin = i9;
            z5 = true;
        }
        if (z4) {
            int i10 = ((ViewGroup.MarginLayoutParams) c0237e).bottomMargin;
            int i11 = rect.bottom;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) c0237e).bottomMargin = i11;
                return true;
            }
        }
        return z5;
    }

    @Override // E.InterfaceC0011l
    public final void a(View view, View view2, int i4, int i5) {
        if (i5 == 0) {
            onNestedScrollAccepted(view, view2, i4);
        }
    }

    @Override // E.InterfaceC0011l
    public final void b(ViewGroup viewGroup, int i4, int i5, int i6, int i7, int i8) {
        if (i8 == 0) {
            onNestedScroll(viewGroup, i4, i5, i6, i7);
        }
    }

    @Override // E.InterfaceC0011l
    public final void c(View view, int i4) {
        if (i4 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0237e;
    }

    @Override // E.InterfaceC0012m
    public final void d(ViewGroup viewGroup, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
        b(viewGroup, i4, i5, i6, i7, i8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f3436o == null || this.f3437p) {
            return;
        }
        if (this.f3435m.getVisibility() == 0) {
            translationY = (int) (this.f3435m.getTranslationY() + this.f3435m.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f3436o.setBounds(0, translationY, getWidth(), this.f3436o.getIntrinsicHeight() + translationY);
        this.f3436o.draw(canvas);
    }

    @Override // E.InterfaceC0011l
    public final boolean f(View view, View view2, int i4, int i5) {
        return i5 == 0 && onStartNestedScroll(view, view2, i4);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0237e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0237e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f3435m;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0013n c0013n = this.f3432H;
        return c0013n.f309c | c0013n.f308b;
    }

    public CharSequence getTitle() {
        j();
        return ((S0) this.n).f6967a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.f3430F);
        removeCallbacks(this.f3431G);
        ViewPropertyAnimator viewPropertyAnimator = this.f3428D;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f3424I);
        this.f3433k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f3436o = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f3437p = context.getApplicationInfo().targetSdkVersion < 19;
        this.f3427C = new OverScroller(context);
    }

    public final void j() {
        K wrapper;
        if (this.f3434l == null) {
            this.f3434l = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f3435m = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof K) {
                wrapper = (K) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.n = wrapper;
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        j();
        h0 h0VarC = h0.c(windowInsets, this);
        d0 d0Var = h0VarC.f298a;
        boolean zG = g(this.f3435m, new Rect(d0Var.l().f9022a, d0Var.l().f9023b, d0Var.l().f9024c, d0Var.l().d), false);
        Field field = H.f249a;
        Rect rect = this.f3442v;
        B.b(this, h0VarC, rect);
        h0 h0VarP = d0Var.p(rect.left, rect.top, rect.right, rect.bottom);
        this.y = h0VarP;
        boolean z4 = true;
        if (!this.f3444z.equals(h0VarP)) {
            this.f3444z = this.y;
            zG = true;
        }
        Rect rect2 = this.f3443w;
        if (rect2.equals(rect)) {
            z4 = zG;
        } else {
            rect2.set(rect);
        }
        if (z4) {
            requestLayout();
        }
        return d0Var.a().f298a.c().f298a.b().b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        Field field = H.f249a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C0237e c0237e = (C0237e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i9 = ((ViewGroup.MarginLayoutParams) c0237e).leftMargin + paddingLeft;
                int i10 = ((ViewGroup.MarginLayoutParams) c0237e).topMargin + paddingTop;
                childAt.layout(i9, i10, measuredWidth + i9, measuredHeight + i10);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        int measuredHeight;
        T m4;
        j();
        measureChildWithMargins(this.f3435m, i4, 0, i5, 0);
        C0237e c0237e = (C0237e) this.f3435m.getLayoutParams();
        int iMax = Math.max(0, this.f3435m.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0237e).leftMargin + ((ViewGroup.MarginLayoutParams) c0237e).rightMargin);
        int iMax2 = Math.max(0, this.f3435m.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0237e).topMargin + ((ViewGroup.MarginLayoutParams) c0237e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f3435m.getMeasuredState());
        Field field = H.f249a;
        boolean z4 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z4) {
            measuredHeight = this.f3433k;
            if (this.f3439r && this.f3435m.getTabContainer() != null) {
                measuredHeight += this.f3433k;
            }
        } else {
            measuredHeight = this.f3435m.getVisibility() != 8 ? this.f3435m.getMeasuredHeight() : 0;
        }
        Rect rect = this.f3442v;
        Rect rect2 = this.x;
        rect2.set(rect);
        h0 h0Var = this.y;
        this.f3425A = h0Var;
        if (this.f3438q || z4) {
            p093w.b bVarB = p093w.b.b(h0Var.f298a.l().f9022a, this.f3425A.f298a.l().f9023b + measuredHeight, this.f3425A.f298a.l().f9024c, this.f3425A.f298a.l().d);
            h0 h0Var2 = this.f3425A;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 36) {
                m4 = new S(h0Var2);
            } else if (i6 >= 35) {
                m4 = new Q(h0Var2);
            } else if (i6 >= 34) {
                m4 = new P(h0Var2);
            } else if (i6 >= 31) {
                m4 = new O(h0Var2);
            } else if (i6 >= 30) {
                m4 = new N(h0Var2);
            } else {
                m4 = i6 >= 29 ? new M(h0Var2) : new E.K(h0Var2);
            }
            m4.h(bVarB);
            this.f3425A = m4.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.f3425A = h0Var.f298a.p(0, measuredHeight, 0, 0);
        }
        g(this.f3434l, rect2, true);
        if (!this.f3426B.equals(this.f3425A)) {
            h0 h0Var3 = this.f3425A;
            this.f3426B = h0Var3;
            ContentFrameLayout contentFrameLayout = this.f3434l;
            WindowInsets windowInsetsB = h0Var3.b();
            if (windowInsetsB != null) {
                WindowInsets windowInsetsA = Build.VERSION.SDK_INT >= 30 ? G.a(contentFrameLayout, windowInsetsB) : AbstractC0024z.a(contentFrameLayout, windowInsetsB);
                if (!windowInsetsA.equals(windowInsetsB)) {
                    h0.c(windowInsetsA, contentFrameLayout);
                }
            }
        }
        measureChildWithMargins(this.f3434l, i4, 0, i5, 0);
        C0237e c0237e2 = (C0237e) this.f3434l.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f3434l.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0237e2).leftMargin + ((ViewGroup.MarginLayoutParams) c0237e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f3434l.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0237e2).topMargin + ((ViewGroup.MarginLayoutParams) c0237e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f3434l.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i4, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i5, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f3, float f5, boolean z4) {
        if (!this.f3440s || !z4) {
            return false;
        }
        this.f3427C.fling(0, 0, 0, (int) f5, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f3427C.getFinalY() > this.f3435m.getHeight()) {
            h();
            this.f3431G.run();
        } else {
            h();
            this.f3430F.run();
        }
        this.f3441t = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f3, float f5) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i4, int i5, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i4, int i5, int i6, int i7) {
        int i8 = this.u + i5;
        this.u = i8;
        setActionBarHideOffset(i8);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i4) {
        this.f3432H.f308b = i4;
        this.u = getActionBarHideOffset();
        h();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i4) {
        if ((i4 & 2) == 0 || this.f3435m.getVisibility() != 0) {
            return false;
        }
        return this.f3440s;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f3440s || this.f3441t) {
            return;
        }
        if (this.u <= this.f3435m.getHeight()) {
            h();
            postDelayed(this.f3430F, 600L);
        } else {
            h();
            postDelayed(this.f3431G, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i4) {
        super.onWindowSystemUiVisibilityChanged(i4);
        j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i4) {
        super.onWindowVisibilityChanged(i4);
    }

    public void setActionBarHideOffset(int i4) {
        h();
        this.f3435m.setTranslationY(-Math.max(0, Math.min(i4, this.f3435m.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC0235d interfaceC0235d) {
        if (getWindowToken() != null) {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z4) {
        this.f3439r = z4;
    }

    public void setHideOnContentScrollEnabled(boolean z4) {
        if (z4 != this.f3440s) {
            this.f3440s = z4;
            if (z4) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i4) {
        j();
        S0 s4 = (S0) this.n;
        s4.d = i4 != 0 ? d4.a.u(s4.f6967a.getContext(), i4) : null;
        s4.c();
    }

    public void setLogo(int i4) {
        j();
        S0 s4 = (S0) this.n;
        s4.f6970e = i4 != 0 ? d4.a.u(s4.f6967a.getContext(), i4) : null;
        s4.c();
    }

    public void setOverlayMode(boolean z4) {
        this.f3438q = z4;
        this.f3437p = z4 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z4) {
    }

    public void setUiOptions(int i4) {
    }

    public void setWindowCallback(Window.Callback callback) {
        j();
        ((S0) this.n).f6975k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        j();
        S0 s4 = (S0) this.n;
        if (s4.g) {
            return;
        }
        Toolbar toolbar = s4.f6967a;
        s4.f6972h = charSequence;
        if ((s4.f6968b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (s4.g) {
                H.e(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0237e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        j();
        S0 s4 = (S0) this.n;
        s4.d = drawable;
        s4.c();
    }

    @Override // E.InterfaceC0011l
    public final void e(int i4, int i5, int i6, int[] iArr) {
    }
}
