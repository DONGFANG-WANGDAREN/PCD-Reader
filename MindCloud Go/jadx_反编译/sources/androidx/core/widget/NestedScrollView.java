package androidx.core.widget;

import C1.l;
import E.AbstractC0018t;
import E.AbstractC0019u;
import E.C0002c;
import E.C0010k;
import E.C0013n;
import E.C0017s;
import E.C0020v;
import E.H;
import E.I;
import E.InterfaceC0012m;
import H.b;
import H.d;
import H.e;
import H.g;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.ScrollingView;
import d4.a;
import io.sentry.ProfileChunk;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC0012m, ScrollingView {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final float f3609M = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final d f3610N = new d();

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final int[] f3611O = {R.attr.fillViewport};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f3612A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f3613B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f3614C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int[] f3615D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final int[] f3616E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f3617F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f3618G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public g f3619H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final C0013n f3620I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final C0010k f3621J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public float f3622K;
    public final C0002c L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f3623k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3624l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f3625m;
    public final OverScroller n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final EdgeEffect f3626o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final EdgeEffect f3627p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0017s f3628q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3629r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3630s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3631t;
    public View u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3632v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public VelocityTracker f3633w;
    public boolean x;
    public boolean y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3634z;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.mindcloudgo.go.R.attr.nestedScrollViewStyle);
        this.f3625m = new Rect();
        this.f3630s = true;
        this.f3631t = false;
        this.u = null;
        this.f3632v = false;
        this.y = true;
        this.f3614C = -1;
        this.f3615D = new int[2];
        this.f3616E = new int[2];
        this.L = new C0002c(getContext(), new l(3, this));
        int i4 = Build.VERSION.SDK_INT;
        this.f3626o = i4 >= 31 ? b.a(context, attributeSet) : new EdgeEffect(context);
        this.f3627p = i4 >= 31 ? b.a(context, attributeSet) : new EdgeEffect(context);
        this.f3623k = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.n = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f3634z = viewConfiguration.getScaledTouchSlop();
        this.f3612A = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3613B = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3611O, com.mindcloudgo.go.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f3620I = new C0013n(0);
        this.f3621J = new C0010k(this);
        setNestedScrollingEnabled(true);
        H.d(this, f3610N);
    }

    private C0017s getScrollFeedbackProvider() {
        if (this.f3628q == null) {
            this.f3628q = new C0017s(this);
        }
        return this.f3628q;
    }

    public static boolean k(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && k((View) parent, nestedScrollView);
    }

    @Override // E.InterfaceC0011l
    public final void a(View view, View view2, int i4, int i5) {
        C0013n c0013n = this.f3620I;
        if (i5 == 1) {
            c0013n.f309c = i4;
        } else {
            c0013n.f308b = i4;
        }
        this.f3621J.g(2, i5);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // E.InterfaceC0011l
    public final void b(ViewGroup viewGroup, int i4, int i5, int i6, int i7, int i8) {
        m(i7, i8, null);
    }

    @Override // E.InterfaceC0011l
    public final void c(View view, int i4) {
        C0013n c0013n = this.f3620I;
        if (i4 == 1) {
            c0013n.f309c = 0;
        } else {
            c0013n.f308b = 0;
        }
        v(i4);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0087  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00de  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i4;
        int scrollRange;
        int overScrollMode;
        if (this.n.isFinished()) {
            return;
        }
        this.n.computeScrollOffset();
        int currY = this.n.getCurrY();
        int i5 = currY - this.f3618G;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f3626o;
        EdgeEffect edgeEffect2 = this.f3627p;
        if (i5 <= 0 || a.t(edgeEffect) == 0.0f) {
            if (i5 < 0 && a.t(edgeEffect2) != 0.0f) {
                float f3 = height;
                iRound = Math.round(a.D(edgeEffect2, (i5 * 4.0f) / f3, 0.5f) * (f3 / 4.0f));
                if (iRound != i5) {
                    edgeEffect2.finish();
                }
            }
            int i6 = i5;
            this.f3618G = currY;
            iArr = this.f3616E;
            iArr[1] = 0;
            this.f3621J.c(0, i6, 1, iArr, null);
            i4 = i6 - iArr[1];
            scrollRange = getScrollRange();
            if (Build.VERSION.SDK_INT >= 35) {
                G.b.a(this, Math.abs(this.n.getCurrVelocity()));
            }
            if (i4 != 0) {
                int scrollY = getScrollY();
                o(i4, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i7 = i4 - scrollY2;
                iArr[1] = 0;
                this.f3621J.d(0, scrollY2, 0, i7, this.f3615D, 1, iArr);
                i4 = i7 - iArr[1];
            }
            if (i4 != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i4 < 0) {
                        if (edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb((int) this.n.getCurrVelocity());
                        }
                    } else if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) this.n.getCurrVelocity());
                    }
                }
                this.n.abortAnimation();
                v(1);
            }
            if (this.n.isFinished()) {
                v(1);
            } else {
                postInvalidateOnAnimation();
            }
        }
        iRound = Math.round(a.D(edgeEffect, ((-i5) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i5) {
            edgeEffect.finish();
        }
        i5 -= iRound;
        int i8 = i5;
        this.f3618G = currY;
        iArr = this.f3616E;
        iArr[1] = 0;
        this.f3621J.c(0, i8, 1, iArr, null);
        i4 = i8 - iArr[1];
        scrollRange = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
            G.b.a(this, Math.abs(this.n.getCurrVelocity()));
        }
        if (i4 != 0) {
            int scrollY3 = getScrollY();
            o(i4, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i9 = i4 - scrollY4;
            iArr[1] = 0;
            this.f3621J.d(0, scrollY4, 0, i9, this.f3615D, 1, iArr);
            i4 = i9 - iArr[1];
        }
        if (i4 != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i4 < 0) {
                    if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.n.getCurrVelocity());
                    }
                } else if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) this.n.getCurrVelocity());
                }
            } else if (i4 < 0) {
                if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) this.n.getCurrVelocity());
                }
            } else if (edgeEffect2.isFinished()) {
                edgeEffect2.onAbsorb((int) this.n.getCurrVelocity());
            }
            this.n.abortAnimation();
            v(1);
        }
        if (this.n.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            v(1);
        }
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    @Override // E.InterfaceC0012m
    public final void d(ViewGroup viewGroup, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
        m(i7, i8, iArr);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zJ;
        if (!super.dispatchKeyEvent(keyEvent)) {
            this.f3625m.setEmpty();
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                    if (keyEvent.getAction() != 0) {
                        zJ = false;
                    } else {
                        int keyCode = keyEvent.getKeyCode();
                        if (keyCode == 19) {
                            zJ = keyEvent.isAltPressed() ? j(33) : g(33);
                        } else if (keyCode != 20) {
                            if (keyCode == 62) {
                                p(keyEvent.isShiftPressed() ? 33 : 130);
                            } else if (keyCode == 92) {
                                zJ = j(33);
                            } else if (keyCode == 93) {
                                zJ = j(130);
                            } else if (keyCode == 122) {
                                p(33);
                            } else if (keyCode == 123) {
                                p(130);
                            }
                            zJ = false;
                        } else {
                            zJ = keyEvent.isAltPressed() ? j(130) : g(130);
                        }
                    }
                } else if (isFocused() || keyEvent.getKeyCode() == 4) {
                    zJ = false;
                } else {
                    View viewFindFocus = findFocus();
                    if (viewFindFocus == this) {
                        viewFindFocus = null;
                    }
                    View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                    if (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) {
                        zJ = false;
                    } else {
                        zJ = true;
                    }
                }
            } else if (isFocused()) {
                zJ = false;
            } else {
                zJ = false;
            }
            if (!zJ) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f3, float f5, boolean z4) {
        return this.f3621J.a(f3, f5, z4);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f3, float f5) {
        return this.f3621J.b(f3, f5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i4, int i5, int[] iArr, int[] iArr2) {
        return this.f3621J.c(i4, i5, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i4, int i5, int i6, int i7, int[] iArr) {
        return this.f3621J.d(i4, i5, i6, i7, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f3626o;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            } else {
                paddingLeft = 0;
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f3627p;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // E.InterfaceC0011l
    public final void e(int i4, int i5, int i6, int[] iArr) {
        this.f3621J.c(i4, i5, i6, iArr, null);
    }

    @Override // E.InterfaceC0011l
    public final boolean f(View view, View view2, int i4, int i5) {
        return (i4 & 2) != 0;
    }

    public final boolean g(int i4) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View view = viewFindFocus;
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i4);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !l(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i4 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i4 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i4 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            r(maxScrollAmount, -1, null, 0, 1, true);
        } else {
            Rect rect = this.f3625m;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            r(h(rect), -1, null, 0, 1, true);
            viewFindNextFocus.requestFocus(i4);
        }
        if (view != null && view.isFocused() && !l(view, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0013n c0013n = this.f3620I;
        return c0013n.f309c | c0013n.f308b;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f3622K == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f3622K = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f3622K;
    }

    public final int h(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i5 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i4 - verticalFadingEdgeLength : i4;
        int i6 = rect.bottom;
        if (i6 > i5 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i5, (childAt.getBottom() + layoutParams.bottomMargin) - i4);
        }
        if (rect.top >= scrollY || i6 >= i5) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i5 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f3621J.f(0);
    }

    public final void i(int i4) {
        if (getChildCount() > 0) {
            this.n.fling(getScrollX(), getScrollY(), 0, i4, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            this.f3621J.g(2, 1);
            this.f3618G = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                G.b.a(this, Math.abs(this.n.getCurrVelocity()));
            }
        }
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f3621J.d;
    }

    public final boolean j(int i4) {
        int childCount;
        boolean z4 = i4 == 130;
        int height = getHeight();
        Rect rect = this.f3625m;
        rect.top = 0;
        rect.bottom = height;
        if (z4 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return q(i4, rect.top, rect.bottom);
    }

    public final boolean l(View view, int i4, int i5) {
        Rect rect = this.f3625m;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i4 >= getScrollY() && rect.top - i4 <= getScrollY() + i5;
    }

    public final void m(int i4, int i5, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i4);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f3621J.d(0, scrollY2, 0, i4 - scrollY2, null, i5, iArr);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i4, int i5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i4, int i5, int i6, int i7) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3614C) {
            int i4 = actionIndex == 0 ? 1 : 0;
            this.f3629r = (int) motionEvent.getY(i4);
            this.f3614C = motionEvent.getPointerId(i4);
            VelocityTracker velocityTracker = this.f3633w;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean o(int i4, int i5, int i6, int i7) {
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i10 = i6 + i4;
        if (i5 <= 0 && i5 >= 0) {
            i8 = i5;
            z4 = false;
        } else {
            i8 = 0;
            z4 = true;
        }
        if (i10 <= i7) {
            if (i10 < 0) {
                i9 = 0;
            } else {
                i9 = i10;
                z5 = false;
            }
            if (z5 && !this.f3621J.f(1)) {
                this.n.springBack(i8, i9, 0, 0, 0, getScrollRange());
            }
            super.scrollTo(i8, i9);
            return !z4 || z5;
        }
        i9 = i7;
        z5 = true;
        if (z5) {
            this.n.springBack(i8, i9, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i8, i9);
        if (z4) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3631t = false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00df  */
    /* JADX WARN: Code duplicated, block: B:70:0x012a  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f3;
        int i4;
        int width;
        int i5;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        boolean z4;
        NestedScrollView nestedScrollView;
        float yVelocity;
        NestedScrollView nestedScrollView2;
        float f5;
        long j4;
        float fSqrt;
        int i6;
        if (motionEvent.getAction() != 8 || this.f3632v) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            float axisValue = motionEvent.getAxisValue(9);
            width = (int) motionEvent.getX();
            i4 = 9;
            f3 = axisValue;
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            float axisValue2 = motionEvent.getAxisValue(26);
            width = getWidth() / 2;
            f3 = axisValue2;
            i4 = 26;
        } else {
            f3 = 0.0f;
            i4 = 0;
            width = 0;
        }
        if (f3 == 0.0f) {
            return false;
        }
        r(-((int) (getVerticalScrollFactorCompat() * f3)), i4, motionEvent, width, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i4 != 0) {
            C0002c c0002c = this.L;
            NestedScrollView nestedScrollView3 = (NestedScrollView) c0002c.f285b.f215l;
            int[] iArr = c0002c.f289h;
            int source = motionEvent.getSource();
            int deviceId = motionEvent.getDeviceId();
            int i7 = 1;
            if (c0002c.f288f == source && c0002c.g == deviceId && c0002c.f287e == i4) {
                z4 = false;
                i5 = 0;
            } else {
                Context context = c0002c.f284a;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int deviceId2 = motionEvent.getDeviceId();
                i5 = 0;
                int source2 = motionEvent.getSource();
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 34) {
                    Method method = I.f252a;
                    scaledMinimumFlingVelocity = AbstractC0018t.f(viewConfiguration, deviceId2, i4, source2);
                } else {
                    Method method2 = I.f252a;
                    InputDevice device = InputDevice.getDevice(deviceId2);
                    if (device == null || device.getMotionRange(i4, source2) == null) {
                        scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                    } else {
                        Resources resources = context.getResources();
                        int identifier = (source2 == 4194304 && i4 == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", ProfileChunk.PLATFORM_ANDROID) : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier == -1) {
                            scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                        } else if (identifier == 0 || (scaledMinimumFlingVelocity = resources.getDimensionPixelSize(identifier)) < 0) {
                            scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                        }
                    }
                }
                iArr[0] = scaledMinimumFlingVelocity;
                int deviceId3 = motionEvent.getDeviceId();
                int source3 = motionEvent.getSource();
                if (i8 >= 34) {
                    scaledMaximumFlingVelocity = AbstractC0018t.e(viewConfiguration, deviceId3, i4, source3);
                } else {
                    InputDevice device2 = InputDevice.getDevice(deviceId3);
                    if (device2 == null || device2.getMotionRange(i4, source3) == null) {
                        scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                    } else {
                        Resources resources2 = context.getResources();
                        int identifier2 = (source3 == 4194304 && i4 == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", ProfileChunk.PLATFORM_ANDROID) : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier2 == -1) {
                            scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                        } else if (identifier2 == 0 || (scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(identifier2)) < 0) {
                            scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                        }
                    }
                }
                iArr[1] = scaledMaximumFlingVelocity;
                c0002c.f288f = source;
                c0002c.g = deviceId;
                c0002c.f287e = i4;
                z4 = true;
            }
            if (iArr[i5] == Integer.MAX_VALUE) {
                VelocityTracker velocityTracker = c0002c.f286c;
                if (velocityTracker == null) {
                    return true;
                }
                velocityTracker.recycle();
                c0002c.f286c = null;
                return true;
            }
            if (c0002c.f286c == null) {
                c0002c.f286c = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = c0002c.f286c;
            Map map = AbstractC0019u.f315a;
            velocityTracker2.addMovement(motionEvent);
            int i9 = 20;
            if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                Map map2 = AbstractC0019u.f315a;
                if (!map2.containsKey(velocityTracker2)) {
                    map2.put(velocityTracker2, new C0020v());
                }
                C0020v c0020v = (C0020v) map2.get(velocityTracker2);
                long[] jArr = c0020v.f317b;
                long eventTime = motionEvent.getEventTime();
                if (c0020v.d != 0 && eventTime - jArr[c0020v.f319e] > 40) {
                    c0020v.d = i5;
                    c0020v.f318c = 0.0f;
                }
                int i10 = (c0020v.f319e + 1) % 20;
                c0020v.f319e = i10;
                int i11 = c0020v.d;
                if (i11 != 20) {
                    c0020v.d = i11 + 1;
                }
                c0020v.f316a[i10] = motionEvent.getAxisValue(26);
                jArr[c0020v.f319e] = eventTime;
            }
            velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
            C0020v c0020v2 = (C0020v) AbstractC0019u.f315a.get(velocityTracker2);
            if (c0020v2 != null) {
                float[] fArr = c0020v2.f316a;
                long[] jArr2 = c0020v2.f317b;
                int i12 = c0020v2.d;
                if (i12 < 2) {
                    nestedScrollView = nestedScrollView3;
                    i6 = 1000;
                    fSqrt = 0.0f;
                } else {
                    int i13 = c0020v2.f319e;
                    int i14 = ((i13 + 20) - (i12 - 1)) % 20;
                    long j5 = jArr2[i13];
                    while (true) {
                        j4 = jArr2[i14];
                        if (j5 - j4 <= 100) {
                            break;
                        }
                        c0020v2.d--;
                        i14 = (i14 + 1) % 20;
                    }
                    int i15 = c0020v2.d;
                    if (i15 < 2) {
                        nestedScrollView = nestedScrollView3;
                        i6 = 1000;
                        fSqrt = 0.0f;
                    } else if (i15 == 2) {
                        int i16 = (i14 + 1) % 20;
                        long j6 = jArr2[i16];
                        if (j4 == j6) {
                            nestedScrollView = nestedScrollView3;
                            i6 = 1000;
                            fSqrt = 0.0f;
                        } else {
                            nestedScrollView = nestedScrollView3;
                            i6 = 1000;
                            fSqrt = fArr[i16] / (j6 - j4);
                        }
                    } else {
                        float f6 = 0.0f;
                        int i17 = 0;
                        int i18 = 0;
                        while (true) {
                            if (i17 >= c0020v2.d - 1) {
                                break;
                            }
                            int i19 = i17 + i14;
                            long j7 = jArr2[i19 % 20];
                            int i20 = (i19 + 1) % i9;
                            if (jArr2[i20] != j7) {
                                i18++;
                                float fSqrt2 = (f6 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f6) * 2.0f));
                                float f7 = fArr[i20] / (jArr2[i20] - j7);
                                float fAbs = (Math.abs(f7) * (f7 - fSqrt2)) + f6;
                                if (i18 == i7) {
                                    fAbs *= 0.5f;
                                }
                                f6 = fAbs;
                            }
                            i17++;
                            nestedScrollView3 = nestedScrollView3;
                            i9 = 20;
                            i7 = 1;
                        }
                        nestedScrollView = nestedScrollView3;
                        fSqrt = ((float) Math.sqrt(Math.abs(f6) * 2.0f)) * (f6 < 0.0f ? -1.0f : 1.0f);
                        i6 = 1000;
                    }
                }
                float f8 = fSqrt * i6;
                c0020v2.f318c = f8;
                if (f8 < (-Math.abs((float) r6))) {
                    c0020v2.f318c = -Math.abs(Float.MAX_VALUE);
                } else if (c0020v2.f318c > Math.abs((float) r6)) {
                    c0020v2.f318c = Math.abs((float) r6);
                }
            } else {
                nestedScrollView = nestedScrollView3;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                yVelocity = AbstractC0018t.b(velocityTracker2, i4);
            } else if (i4 == 0) {
                yVelocity = velocityTracker2.getXVelocity();
            } else if (i4 == 1) {
                yVelocity = velocityTracker2.getYVelocity();
            } else {
                C0020v c0020v3 = (C0020v) AbstractC0019u.f315a.get(velocityTracker2);
                yVelocity = (c0020v3 == null || i4 != 26) ? 0.0f : c0020v3.f318c;
            }
            float f9 = yVelocity * (-nestedScrollView.getVerticalScrollFactorCompat());
            float fSignum = Math.signum(f9);
            if (z4 || !(fSignum == Math.signum(c0002c.d) || fSignum == 0.0f)) {
                nestedScrollView2 = nestedScrollView;
                nestedScrollView2.n.abortAnimation();
            } else {
                nestedScrollView2 = nestedScrollView;
            }
            if (Math.abs(f9) >= iArr[0]) {
                int i21 = iArr[1];
                float fMax = Math.max(-i21, Math.min(f9, i21));
                if (fMax == 0.0f) {
                    f5 = 0.0f;
                } else {
                    nestedScrollView2.n.abortAnimation();
                    nestedScrollView2.i((int) fMax);
                    f5 = fMax;
                }
                c0002c.d = f5;
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0119  */
    /* JADX WARN: Code duplicated, block: B:70:0x012f  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z4 = true;
        if (action == 2 && this.f3632v) {
            return true;
        }
        int i4 = action & 255;
        if (i4 == 0) {
            int y = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y < childAt.getTop() - scrollY || y >= childAt.getBottom() - scrollY || x < childAt.getLeft() || x >= childAt.getRight()) {
                    if (!u(motionEvent) && this.n.isFinished()) {
                        z4 = false;
                    }
                    this.f3632v = z4;
                    velocityTracker = this.f3633w;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f3633w = null;
                    }
                } else {
                    this.f3629r = y;
                    this.f3614C = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f3633w;
                    if (velocityTracker3 == null) {
                        this.f3633w = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f3633w.addMovement(motionEvent);
                    this.n.computeScrollOffset();
                    if (!u(motionEvent) && this.n.isFinished()) {
                        z4 = false;
                    }
                    this.f3632v = z4;
                    this.f3621J.g(2, 0);
                }
            } else {
                if (!u(motionEvent)) {
                    z4 = false;
                }
                this.f3632v = z4;
                velocityTracker = this.f3633w;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f3633w = null;
                }
            }
        } else if (i4 == 1) {
            this.f3632v = false;
            this.f3614C = -1;
            velocityTracker2 = this.f3633w;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f3633w = null;
            }
            if (this.n.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            v(0);
        } else if (i4 == 2) {
            int i5 = this.f3614C;
            if (i5 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i5);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i5 + " in onInterceptTouchEvent");
                } else {
                    int y3 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y3 - this.f3629r) > this.f3634z && (2 & getNestedScrollAxes()) == 0) {
                        this.f3632v = true;
                        this.f3629r = y3;
                        if (this.f3633w == null) {
                            this.f3633w = VelocityTracker.obtain();
                        }
                        this.f3633w.addMovement(motionEvent);
                        this.f3617F = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i4 == 3) {
            this.f3632v = false;
            this.f3614C = -1;
            velocityTracker2 = this.f3633w;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f3633w = null;
            }
            if (this.n.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            v(0);
        } else if (i4 == 6) {
            n(motionEvent);
        }
        return this.f3632v;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int measuredHeight;
        super.onLayout(z4, i4, i5, i6, i7);
        int i8 = 0;
        this.f3630s = false;
        View view = this.u;
        if (view != null && k(view, this)) {
            View view2 = this.u;
            Rect rect = this.f3625m;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iH = h(rect);
            if (iH != 0) {
                scrollBy(0, iH);
            }
        }
        this.u = null;
        if (!this.f3631t) {
            if (this.f3619H != null) {
                scrollTo(getScrollX(), this.f3619H.f523k);
                this.f3619H = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i7 - i5) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i8 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i8 != scrollY) {
                scrollTo(getScrollX(), i8);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f3631t = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
        if (this.x && View.MeasureSpec.getMode(i5) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f3, float f5, boolean z4) {
        if (z4) {
            return false;
        }
        dispatchNestedFling(0.0f, f5, true);
        i((int) f5);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f3, float f5) {
        return this.f3621J.b(f3, f5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i4, int i5, int[] iArr) {
        this.f3621J.c(i4, i5, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i4, int i5, int i6, int i7) {
        m(i7, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i4) {
        a(view, view2, i4, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i4, int i5, boolean z4, boolean z5) {
        super.scrollTo(i4, i5);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i4, Rect rect) {
        if (i4 == 2) {
            i4 = 130;
        } else if (i4 == 1) {
            i4 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i4) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i4);
        if (viewFindNextFocus != null && l(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i4, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        this.f3619H = gVar;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        gVar.f523k = getScrollY();
        return gVar;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i4, int i5, int i6, int i7) {
        super.onScrollChanged(i4, i5, i6, i7);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        super.onSizeChanged(i4, i5, i6, i7);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !l(viewFindFocus, 0, i7)) {
            return;
        }
        Rect rect = this.f3625m;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iH = h(rect);
        if (iH != 0) {
            if (this.y) {
                t(0, iH, false);
            } else {
                scrollBy(0, iH);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i4) {
        return f(view, view2, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        c(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0122  */
    /* JADX WARN: Code duplicated, block: B:56:0x0138  */
    /* JADX WARN: Code duplicated, block: B:59:0x013f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0143  */
    /* JADX WARN: Code duplicated, block: B:63:0x014a  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float fD;
        int iRound;
        int i4;
        ViewParent parent2;
        if (this.f3633w == null) {
            this.f3633w = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3617F = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f3 = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.f3617F);
        C0010k c0010k = this.f3621J;
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f3626o;
            EdgeEffect edgeEffect2 = this.f3627p;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f3633w;
                velocityTracker.computeCurrentVelocity(1000, this.f3613B);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f3614C);
                if (Math.abs(yVelocity) >= this.f3612A) {
                    if (a.t(edgeEffect) != 0.0f) {
                        if (s(edgeEffect, yVelocity)) {
                            edgeEffect.onAbsorb(yVelocity);
                        } else {
                            i(-yVelocity);
                        }
                    } else if (a.t(edgeEffect2) != 0.0f) {
                        int i5 = -yVelocity;
                        if (s(edgeEffect2, i5)) {
                            edgeEffect2.onAbsorb(i5);
                        } else {
                            i(i5);
                        }
                    } else {
                        int i6 = -yVelocity;
                        float f5 = i6;
                        if (!c0010k.b(0.0f, f5)) {
                            dispatchNestedFling(0.0f, f5, true);
                            i(i6);
                        }
                    }
                } else if (this.n.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f3614C = -1;
                this.f3632v = false;
                VelocityTracker velocityTracker2 = this.f3633w;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f3633w = null;
                }
                v(0);
                this.f3626o.onRelease();
                this.f3627p.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f3614C);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f3614C + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i7 = this.f3629r - y;
                    float x = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i7 / getHeight();
                    if (a.t(edgeEffect) != 0.0f) {
                        fD = -a.D(edgeEffect, -height, x);
                        if (a.t(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                    } else if (a.t(edgeEffect2) != 0.0f) {
                        fD = a.D(edgeEffect2, height, 1.0f - x);
                        if (a.t(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                    } else {
                        iRound = Math.round(f3 * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i4 = i7 - iRound;
                        if (!this.f3632v && Math.abs(i4) > this.f3634z) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f3632v = true;
                            if (i4 > 0) {
                                i4 -= this.f3634z;
                            } else {
                                i4 += this.f3634z;
                            }
                        }
                        if (this.f3632v) {
                            int iR = r(i4, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                            this.f3629r = y - iR;
                            this.f3617F += iR;
                        }
                    }
                    f3 = fD;
                    iRound = Math.round(f3 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i4 = i7 - iRound;
                    if (!this.f3632v) {
                        parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f3632v = true;
                        if (i4 > 0) {
                            i4 -= this.f3634z;
                        } else {
                            i4 += this.f3634z;
                        }
                    }
                    if (this.f3632v) {
                        int iR2 = r(i4, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f3629r = y - iR2;
                        this.f3617F += iR2;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f3632v && getChildCount() > 0) {
                    if (this.n.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
                this.f3614C = -1;
                this.f3632v = false;
                VelocityTracker velocityTracker3 = this.f3633w;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f3633w = null;
                }
                v(0);
                this.f3626o.onRelease();
                this.f3627p.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f3629r = (int) motionEvent.getY(actionIndex);
                this.f3614C = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                n(motionEvent);
                this.f3629r = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f3614C));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f3632v && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.n.isFinished()) {
                this.n.abortAnimation();
                v(1);
            }
            int y3 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f3629r = y3;
            this.f3614C = pointerId;
            c0010k.g(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f3633w;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final void p(int i4) {
        boolean z4 = i4 == 130;
        int height = getHeight();
        Rect rect = this.f3625m;
        if (z4) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i5 = rect.top;
        int i6 = height + i5;
        rect.bottom = i6;
        q(i4, i5, i6);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean q(int i4, int i5, int i6) {
        boolean z4;
        int height = getHeight();
        int scrollY = getScrollY();
        int i7 = height + scrollY;
        boolean z5 = i4 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z6 = false;
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = focusables.get(i8);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i5 < bottom && top < i6) {
                boolean z7 = i5 < top && bottom < i6;
                if (view == null) {
                    view = view2;
                    z6 = z7;
                } else {
                    boolean z8 = (z5 && top < view.getTop()) || (!z5 && bottom > view.getBottom());
                    if (z6) {
                        if (z7 && z8) {
                            view = view2;
                        }
                    } else if (z7) {
                        view = view2;
                        z6 = true;
                    } else if (z8) {
                        view = view2;
                    }
                }
            }
        }
        View view3 = view == null ? this : view;
        if (i5 < scrollY || i6 > i7) {
            r(z5 ? i5 - scrollY : i6 - i7, -1, null, 0, 1, true);
            z4 = true;
        } else {
            z4 = false;
        }
        if (view3 != findFocus()) {
            view3.requestFocus(i4);
        }
        return z4;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0118  */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    public final int r(int i4, int i5, MotionEvent motionEvent, int i6, int i7, boolean z4) {
        int i8;
        int i9;
        boolean z5;
        boolean z6;
        VelocityTracker velocityTracker;
        C0010k c0010k = this.f3621J;
        if (i7 == 1) {
            c0010k.g(2, i7);
        }
        boolean zC = this.f3621J.c(0, i4, i7, this.f3616E, this.f3615D);
        int[] iArr = this.f3615D;
        int[] iArr2 = this.f3616E;
        if (zC) {
            i8 = i4 - iArr2[1];
            i9 = iArr[1];
        } else {
            i8 = i4;
            i9 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z7 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z4;
        boolean z8 = o(i8, 0, scrollY, scrollRange) && !c0010k.f(i7);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().f314a.onScrollProgress(motionEvent.getDeviceId(), motionEvent.getSource(), i5, scrollY2);
        }
        iArr2[1] = 0;
        this.f3621J.d(0, scrollY2, 0, i8 - scrollY2, this.f3615D, i7, iArr2);
        int i10 = i9 + iArr[1];
        int i11 = i8 - iArr2[1];
        int i12 = scrollY + i11;
        EdgeEffect edgeEffect = this.f3627p;
        EdgeEffect edgeEffect2 = this.f3626o;
        if (i12 >= 0) {
            if (i12 > scrollRange && z7) {
                a.D(edgeEffect, i11 / getHeight(), 1.0f - (i6 / getWidth()));
                if (motionEvent != null) {
                    z5 = false;
                    getScrollFeedbackProvider().f314a.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i5, false);
                } else {
                    z5 = false;
                }
                if (!edgeEffect2.isFinished()) {
                    edgeEffect2.onRelease();
                }
            }
            if (edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
                postInvalidateOnAnimation();
                z6 = z5;
            } else {
                z6 = z8;
            }
            if (z6 && i7 == 0 && (velocityTracker = this.f3633w) != null) {
                velocityTracker.clear();
            }
            if (i7 == 1) {
                v(i7);
                edgeEffect2.onRelease();
                edgeEffect.onRelease();
            }
            return i10;
        }
        if (z7) {
            a.D(edgeEffect2, (-i11) / getHeight(), i6 / getWidth());
            if (motionEvent != null) {
                getScrollFeedbackProvider().f314a.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i5, true);
            }
            if (!edgeEffect.isFinished()) {
                edgeEffect.onRelease();
            }
        }
        z5 = false;
        if (edgeEffect2.isFinished()) {
            postInvalidateOnAnimation();
            z6 = z5;
        } else {
            postInvalidateOnAnimation();
            z6 = z5;
        }
        if (z6) {
            velocityTracker.clear();
        }
        if (i7 == 1) {
            v(i7);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i10;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f3630s) {
            this.u = view2;
        } else {
            Rect rect = this.f3625m;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iH = h(rect);
            if (iH != 0) {
                scrollBy(0, iH);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iH = h(rect);
        boolean z5 = iH != 0;
        if (z5) {
            if (z4) {
                scrollBy(0, iH);
                return z5;
            }
            t(0, iH, false);
        }
        return z5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
        VelocityTracker velocityTracker;
        if (z4 && (velocityTracker = this.f3633w) != null) {
            velocityTracker.recycle();
            this.f3633w = null;
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f3630s = true;
        super.requestLayout();
    }

    public final boolean s(EdgeEffect edgeEffect, int i4) {
        if (i4 > 0) {
            return true;
        }
        float fT = a.t(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i4) * 0.35f;
        float f3 = this.f3623k * 0.015f;
        double dLog = Math.log(fAbs / f3);
        double d = f3609M;
        return ((float) (Math.exp((d / (d - 1.0d)) * dLog) * ((double) f3))) < fT;
    }

    @Override // android.view.View
    public final void scrollTo(int i4, int i5) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i4 < 0) {
                i4 = 0;
            } else if (width + i4 > width2) {
                i4 = width2 - width;
            }
            if (height >= height2 || i5 < 0) {
                i5 = 0;
            } else if (height + i5 > height2) {
                i5 = height2 - height;
            }
            if (i4 == getScrollX() && i5 == getScrollY()) {
                return;
            }
            super.scrollTo(i4, i5);
        }
    }

    public void setFillViewport(boolean z4) {
        if (z4 != this.x) {
            this.x = z4;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z4) {
        C0010k c0010k = this.f3621J;
        if (c0010k.d) {
            ViewGroup viewGroup = c0010k.f303c;
            Field field = H.f249a;
            viewGroup.stopNestedScroll();
        }
        c0010k.d = z4;
    }

    public void setSmoothScrollingEnabled(boolean z4) {
        this.y = z4;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i4) {
        return this.f3621J.g(i4, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        v(0);
    }

    public final void t(int i4, int i5, boolean z4) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f3624l > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iMax = Math.max(0, Math.min(i5 + scrollY, Math.max(0, height - height2))) - scrollY;
            this.n.startScroll(getScrollX(), scrollY, 0, iMax, 250);
            if (z4) {
                this.f3621J.g(2, 1);
            } else {
                v(1);
            }
            this.f3618G = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.n.isFinished()) {
                this.n.abortAnimation();
                v(1);
            }
            scrollBy(i4, i5);
        }
        this.f3624l = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean u(MotionEvent motionEvent) {
        boolean z4;
        EdgeEffect edgeEffect = this.f3626o;
        if (a.t(edgeEffect) != 0.0f) {
            a.D(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z4 = true;
        } else {
            z4 = false;
        }
        EdgeEffect edgeEffect2 = this.f3627p;
        if (a.t(edgeEffect2) == 0.0f) {
            return z4;
        }
        a.D(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public final void v(int i4) {
        this.f3621J.h(i4);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4) {
        if (getChildCount() <= 0) {
            super.addView(view, i4);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i4, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(e eVar) {
    }
}
